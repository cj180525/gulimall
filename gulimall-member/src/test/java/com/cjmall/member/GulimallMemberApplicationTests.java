package com.cjmall.member;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@RefreshScope
@SpringBootTest
class GulimallMemberApplicationTests {

    @Value("${logging.level.root}")
    private String root;

    @Test
    void contextLoads() {
        System.out.println("我是provider，已成功获取nacos配置中心的数据：root:" + root);
    }

}
