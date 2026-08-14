package com.cjmall.utiles;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.query_dsl.QueryBuilders;
import co.elastic.clients.elasticsearch._types.query_dsl.TermQuery;
import co.elastic.clients.elasticsearch.core.IndexRequest;
import co.elastic.clients.elasticsearch.core.SearchRequest;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;
import com.cjmall.utiles.entity.dto.Product;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

@SpringBootTest
class GulimallUtilEsApplicationTests {


    @Resource
    private ElasticsearchClient client;

    @Test
    void contextLoads() throws IOException {
        Product product = new Product("abc", "Bag", 42);

        IndexRequest<Object> indexRequest = new IndexRequest.Builder<>()
                .index("products")
                .id("abc")
                .document(product)
                .build();

        client.index(indexRequest);

        Product product1 = new Product("hjk", "Bear", 16);

        client.index(builder -> builder
                .index("products")
                .id(product1.getId())
                .document(product1));

        // Search for a data
        TermQuery query = QueryBuilders.term()
                .field("name")
                .value("bag")
                .build();

        SearchRequest request = new SearchRequest.Builder()
                .index("products")
                .query(query._toQuery())
                .build();

        SearchResponse<Product> search = client.search(request, Product.class);

        for (Hit<Product> hit : search.hits().hits()) {
            Product pd = hit.source();
            System.out.println(pd);
        }
        System.out.println("========1=========");

        SearchResponse<Product> search1 = client.search(s ->
                s.index("products").query(q ->
                        q.term(t -> t.field("name").value(v -> v.stringValue("bag")))), Product.class);

        for (Hit<Product> hit : search1.hits().hits()) {
            Product pd = hit.source();
            System.out.println(pd);
        }
        System.out.println("========2=========");

        // Splitting complex DSL
        TermQuery termQuery = TermQuery.of(t -> t.field("name").value("bag"));

        SearchResponse<Product> search2 =
                client.search(s -> s.index("products").query(termQuery._toQuery()), Product.class);

        for (Hit<Product> hit : search2.hits().hits()) {
            Product pd = hit.source();
            System.out.println(pd);
        }

        System.out.println("========3=========");

        TermQuery termQuery2 = TermQuery.of(t -> t.field("name").value("bear"));

        SearchResponse<Product> search22 =
                client.search(s -> s.index("products").query(termQuery2._toQuery()), Product.class);

        for (Hit<Product> hit : search22.hits().hits()) {
            Product pd = hit.source();
            System.out.println(pd);
        }
        System.out.println("========4=========");

        // Creating aggregations
        SearchResponse<Void> search3 = client.search(b ->
                b.index("products").size(0).aggregations("price-histo", a ->
                        a.histogram(h ->
                                h.field("price").interval(20.0))), Void.class);

        long firstBucketCount = search3.aggregations()
                .get("price-histo")
                .histogram()
                .buckets()
                .array()
                .get(0)
                .docCount();

        System.out.println("doc count: " + firstBucketCount);
    }


}
