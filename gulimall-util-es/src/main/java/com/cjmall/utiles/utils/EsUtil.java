package com.cjmall.utiles.utils;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.mapping.Property;
import co.elastic.clients.elasticsearch.core.DeleteResponse;
import co.elastic.clients.elasticsearch.core.GetResponse;
import co.elastic.clients.elasticsearch.core.IndexResponse;
import co.elastic.clients.elasticsearch.indices.CreateIndexResponse;
import co.elastic.clients.elasticsearch.indices.DeleteIndexResponse;
import co.elastic.clients.transport.endpoints.BooleanResponse;
import com.cjmall.commonutils.constant.ResponseCode;
import com.cjmall.commonutils.exception.BaseException;
import com.cjmall.utiles.entity.dto.EsDto;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;

/**
 * @description TODO
 * @author cj180
 * @date 2024年4月30日 10:31
 */
@Slf4j
@Component
public class EsUtil {

    @Resource
    private ElasticsearchClient client;

    /**
     *  判断索引是否存在
     *
 	 * @param indexName 索引
     * @return boolean
     */
    public boolean hasIndex(String indexName) throws IOException {
        BooleanResponse exists = client.indices().exists(d -> d.index(indexName));
        return exists.value();
    }

    /**
     *  删除索引
     *
 	 * @param indexName 索引
     * @return boolean
     */
    public boolean deleteIndex(String indexName) throws IOException {
        DeleteIndexResponse response = client.indices().delete(d -> d.index(indexName));
        return true;
    }

    /**
     *  创建索引
     *
 	 * @param indexName 索引
     * @return boolean
     */
    public boolean createIndex(String indexName) {
        try {
            CreateIndexResponse indexResponse = client.indices().create(c -> c.index(indexName));
        } catch (IOException e) {
            log.error("ES索引创建失败：{}", e.getMessage());
            throw new BaseException(ResponseCode.ES_INDEX_CREATE_EXCEPTION);
        }
        return true;
    }

//    public Map<String, Property> buildMapping( Map<String, String> propertyKeys) {
//        Map<String, Property> documentMap = new HashMap<>();
//        for (Map.Entry<String, String> propertyKey : propertyKeys.entrySet()) {
//            String type = getIndxPropType(propertyKey.getValue());
//            String key = propertyKey.getKey();
//            log.info("属性：{}类型：{}", key, type);
//            if (type.equals("text")) {
//                documentMap.put(key, Property.of(property ->
//                                property.keyword(KeywordProperty.of(p ->
//                                                p.index(true)
//                                        )
//                                )
//                        )
//                );
//            } else if (type.equals("date")) {
//                documentMap.put(key, Property.of(property ->
//                                property.date(DateProperty.of(p ->
//                                                p.index(true).format("yyyy-MM-dd HH:mm:ss.SSS")
//                                        )
//                                )
//                        )
//                );
//            } else if (type.equals("long")) {
//                documentMap.put(key, Property.of(property ->
//                                property.long_(LongNumberProperty.of(p ->
//                                                p.index(true)
//                                        )
//                                )
//                        )
//                );
//            } else if (type.equals("integer")) {
//                documentMap.put(key, Property.of(property ->
//                                property.integer(
//                                        IntegerNumberProperty.of(p ->
//                                                p.index(false)
//                                        )
//                                )
//                        )
//                );
//            } else {
//                documentMap.put(key, Property.of(property ->
//                                property.object(
//                                        ObjectProperty.of(p ->
//                                                p.enabled(true)
//                                        )
//                                )
//                        )
//                );
//            }
//        }
//        return documentMap;
//    }

    /**
     * 重新创建索引,如果已存在先删除
     *
     * @param indexName 索引
     * @param mapping
      * @return void
     */
    public void reCreateIndex(String indexName, Map<String, Property> mapping) {
        try {
            if (this.hasIndex(indexName)) {
                this.deleteIndex(indexName);
            }
        } catch (IOException e) {
            log.error("ES重新创建索引时删除异常：{}",e.getMessage());
            throw new BaseException(ResponseCode.ES_INDEX_DELETE_EXCEPTION);
        }

        try {
            this.createIndex(indexName, mapping);
        } catch (IOException e) {
            log.error("ES重新创建索引时创建异常：{}",e.getMessage());
            throw new BaseException(ResponseCode.ES_INDEX_RE_CREATE_EXCEPTION);
        }
    }

    /**
     *  创建索引，不允许外部直接调用
     *
     * @param indexName 索引
     * @param mapping
     * @return boolean
     */
    private boolean createIndex(String indexName, Map<String, Property> mapping) throws IOException {
        CreateIndexResponse createIndexResponse = client.indices().create(c -> {
            c.index(indexName).mappings(mappings -> mappings.properties(mapping));
            return c;
        });
        return createIndexResponse.acknowledged();
    }

    /**
     *  新增数据
     *
 	 * @param indexName 索引
 	 * @param obj
 	 * @param id
     * @return boolean
     */
    public boolean insertDocument(String indexName, Object obj, String id) {
        try {
            IndexResponse indexResponse = client.index(i -> i.index(indexName).id(id).document(obj));
            return true;
        } catch (IOException e) {
            log.error("ES插入数据异常：{}", e.getMessage());
            throw new BaseException(ResponseCode.ES_ADD_EXCEPTION);
        }
    }

    /**
     * 查询数据
     *
     * @param indexName 索引
     * @param id
     * @return GetResponse<EsDto>
     */
    public GetResponse<EsDto> search(String indexName, String id) {

        try {
            return client.get(g -> g.index(indexName).id(id), EsDto.class);
        } catch (IOException e) {
            log.error("ES查询数据异常：{}", e.getMessage());
            throw new BaseException(ResponseCode.ES_QUERY_EXCEPTION);
        }
    }

    /**
     * 删除数据
     *
     * @param indexName 索引
     * @param id
     * @return boolean
     */
    public boolean deleteDocument(String indexName, String id) {
        try {
            DeleteResponse deleteResponse = client.delete(d -> d.index(indexName).id(id));
        } catch (IOException e) {
            log.error("Es删除数据异常：{}", e.getMessage());
            throw new BaseException(ResponseCode.ES_DELETE_EXCEPTION);
        }
        return true;
    }

}
