package com.cjmall.utiles.controller;

//import com.xunqi.gulimall.search.service.MallSearchService;
//import com.xunqi.gulimall.search.vo.SearchParam;
//import com.xunqi.gulimall.search.vo.SearchResult;
import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;
import com.alibaba.nacos.shaded.com.google.common.collect.Lists;
import com.cjmall.commonutils.constant.ResponseCode;
import com.cjmall.commonutils.exception.BaseException;
import com.cjmall.utiles.entity.dto.EsDto;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;


/**
 * @description TODO
 * @author cj180
 * @date 2024年4月30日 15:04
 */
@Slf4j
@RestController
@RequestMapping("search/es")
public class EsController {

    @GetMapping("/hello")
    public String hello() {
        log.info("value");
        return "Hello, DevTools!" + 123;
    }

//    @Autowired
//    private MallSearchService mallSearchService;
//
//    /**
//     * 自动将页面提交过来的所有请求参数封装成我们指定的对象
//     * @param param
//     * @return
//     */
//    @GetMapping(value = "/list.html")
//    public String listPage(SearchParam param, Model model, HttpServletRequest request) {
//
//        param.set_queryString(request.getQueryString());
//
//        //1、根据传递来的页面的查询参数，去es中检索商品
//        SearchResult result = mallSearchService.search(param);
//
//        model.addAttribute("result",result);
//
//        return "list";
//    }


    @Resource
    private ElasticsearchClient client;

    public List<EsDto> search(String indexName, String query, int top) throws IOException {
        List<EsDto> EsDtos = Lists.newArrayList();
        try {
            SearchResponse<EsDto> search = client.search(s -> s
                            .index(indexName)
                            .query(q -> q
                                    .match(t -> t
                                            .field("content")
                                            .query(query)
                                    ))
                            .from(0)
                            .size(top)
//                    .sort(f -> f.field(o -> o.field("docId").order(SortOrder.Desc)))
                    , EsDto.class
            );
            for (Hit<EsDto> hit : search.hits().hits()) {
                EsDto pd = hit.source();
                EsDtos.add(pd);
            }
        } catch (IOException e) {
            log.error("查询ES异常：{}", e.getMessage());
            throw new BaseException(ResponseCode.ES_QUERY_EXCEPTION);
        }
        return EsDtos;
    }

}
