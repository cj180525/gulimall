//package com.cjmall.product.config;
//
//import lombok.extern.slf4j.Slf4j;
//import org.apache.ibatis.cache.Cache;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.data.redis.serializer.StringRedisSerializer;
//import org.springframework.util.CollectionUtils;
//
//import java.util.Set;
//
///**
// * redis作为mybatis二级缓存的配置
// *
// * @author cj180
// * @date 2024年4月29日 17:00
// */
//@Slf4j
//public class MybatisRedisCache implements Cache {
//
//    //封装获取redisTemplate的方法
//    public RedisTemplate getRedisTemplate(){
//        RedisTemplate redisTemplate = (RedisTemplate) ApplicationContextHolder.getBeanByName("redisTemplate");
////        redisTemplate.setKeySerializer(new StringRedisSerializer());
////        redisTemplate.setHashKeySerializer(new StringRedisSerializer());
//        return redisTemplate;
//    }
//
//    private String id;
//
//    public MybatisRedisCache(String id) {
//        if (id == null) {
//            throw new IllegalArgumentException("Cache instances require an ID");
//        }
//        log.info("当前的缓存id: [{}]",id);
//        this.id = id;
//    }
//
//    @Override
//    public String getId() {
//        return this.id;
//    }
//
//    @Override//放入redis缓存
//    public void putObject(Object key, Object value) {
//        log.info("放入缓存key:[{}] 放入缓存的value:[{}]",key,value);
//        getRedisTemplate().opsForHash().put(id,key.toString(),value);
//    }
//
//    @Override//从redis缓存获取
//    public Object getObject(Object key) {
//        try {
//            log.info("获取缓存的key:[{}]",key.toString());
//            return getRedisTemplate().opsForHash().get(id,key.toString());
//        } catch (Exception e) {
//            e.printStackTrace();
//            log.error("缓存出错 ");
//        }
//        return null;
//    }
//
//    @Override//删除指定缓存信息
//    public Object removeObject(Object key) {
////        if (key != null) {
////            getRedisTemplate().delete(key.toString());
////        }
//        return null;
//    }
//
//    @Override//清除缓存
//    public void clear() {
//        log.info("清除所有缓存信息...");
////        Set<String> keys = getRedisTemplate().keys("*:" + this.id + "*");
////        if (!CollectionUtils.isEmpty(keys)) {
////            getRedisTemplate().delete(keys);
////        }
//        getRedisTemplate().delete(id);
//    }
//
//    @Override
//    public int getSize() {
////        Long size = (Long) getRedisTemplate().execute((RedisCallback<Long>) RedisServerCommands::dbSize);
////        return size.intValue();
//        return getRedisTemplate().opsForHash().size(id).intValue();
//    }
//
//}
//
