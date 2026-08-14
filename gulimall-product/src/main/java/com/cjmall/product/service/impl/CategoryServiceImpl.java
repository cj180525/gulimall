package com.cjmall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.product.entity.Category;
import com.cjmall.product.mapper.CategoryMapper;
import com.cjmall.product.service.CategoryService;
import com.cjmall.product.utils.RedisUtil;
import com.cjmall.product.vo.CategoryVO;
import jakarta.annotation.Resource;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 商品三级分类
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {

    @Resource
    RedisUtil redisUtil;

    @Resource
    RedissonClient redisson;

    @Cacheable(value = {"category"}, key = "#root.method.name") // 代表当前方法的结果需要缓存，如果缓存中有，方法不调用
//    @Cacheable(value = {"category"}, key = "#root.methodName")
    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        System.out.println("queryPage");
        IPage<Category> page = this.page(
                new Query<Category>().getPage(params),
                new QueryWrapper<>()
        );
        return new PageUtil(page);
    }

    @Override
    public List<CategoryVO> listWithTree() {
        List<CategoryVO> list = redisUtil.lGet("category");
        if (list.isEmpty()) {
            System.out.println("缓存不命中，查询数据库");
//            list = this.getCategoryVOS();
            list = this.getCategoryVOSWithRedisLock();
        }
        return list;
    }

    /**
     * 1.缓存穿透，查询数据库没有的数据，空结果缓存
     * 2.缓存雪崩，不同key缓存同时失效，设置过期时间（加随机值）
     * 3.缓存击穿，同一key大量同时请求，加锁
     */
//    private List<CategoryVO> getCategoryVOS() {
//        synchronized (this) {
//            List<CategoryVO> list = redisUtil.lGet("category");
//            if (list.isEmpty()) {
//                System.out.println("缓存不命中，查询数据库");
//                List<Category> entities = baseMapper.selectList(null);
//                list = entities.stream()
//                        .filter(entity -> Objects.equals(entity.getCatLevel(), 1))
//                        .map(data -> getCategoryVO(data, entities))
//                        .sorted(Comparator.comparingInt(anEnum ->
//                                Optional.ofNullable(anEnum.getSort()).orElse(0)))
//                        .toList();
//                redisUtil.lSet("category", list, 60*30L);
//            }
//            return list;
//        }
//    }
//
//    // 分布式锁
//    private List<CategoryVO> getCategoryVOSWithRedisLock() {
//        String uuid = UUID.randomUUID().toString();
//        Boolean lock = redisUtil.setNx("lockCategory", uuid, 30);
//        if (lock) {
//            System.out.println("获取分布式锁成功");
//            List<CategoryVO> list;
//            try {
//                list = redisUtil.lGet("category");
//                if (list.isEmpty()) {
//                    System.out.println("缓存不命中，查询数据库");
//                    List<Category> entities = baseMapper.selectList(null);
//                    list = entities.stream()
//                            .filter(entity -> Objects.equals(entity.getCatLevel(), 1))
//                            .map(data -> getCategoryVO(data, entities))
//                            .sorted(Comparator.comparingInt(anEnum ->
//                                    Optional.ofNullable(anEnum.getSort()).orElse(0)))
//                            .toList();
//                    redisUtil.lSet("category", list, 60 * 30L);
//                }
//            } finally {
//                System.out.println("获取分布式失败");
//                // 获取值+对比成功删除 = 原子操作 使用lua脚本解锁
//                String script = "";
//                // 执行脚本 ，，，redisTemplate.execute(new DefaultRedisScript<>(script, Long.class), Arrays.asList("lockCategory"), uuid);
//
////            if (uuid.equals(redisUtil.get("lockCategory"))) {
////                redisUtil.del("lockCategory"); // 删锁
////            }
//            }
//            return list;
//        } else {
//            return this.getCategoryVOSWithRedisLock();
//        }
//
//    }

    // 分布式锁redisson

    /**
     * 缓存与数据库保持一致
     *
     */
    private List<CategoryVO> getCategoryVOSWithRedisLock() {
        // 1.锁的名字。锁的粒度，越细越快
        RLock lock = redisson.getLock("lock-category");
        lock.lock();

        List<CategoryVO> list;
        try {
            list = redisUtil.lGet("category");
            if (list.isEmpty()) {
                System.out.println("缓存不命中，查询数据库");
                List<Category> entities = baseMapper.selectList(null);
                list = entities.stream()
                        .filter(entity -> Objects.equals(entity.getCatLevel(), 1))
                        .map(data -> getCategoryVO(data, entities))
                        .sorted(Comparator.comparingInt(anEnum ->
                                Optional.ofNullable(anEnum.getSort()).orElse(0)))
                        .toList();
                redisUtil.lSet("category", list, 60 * 30L);
            }
        } finally {
            lock.unlock();
            System.out.println("释放分布式锁");
        }
        return list;


    }

    private CategoryVO getCategoryVO(Category data, List<Category> entities) {
        CategoryVO categoryVO = new CategoryVO();
        BeanUtils.copyProperties(data, categoryVO);
        categoryVO.setChildren(this.getChildren(data.getCatId(), entities));
        return categoryVO;
    }

    private List<CategoryVO> getChildren(Long catId, List<Category> entities) {
        List<Category> list = entities.stream()
                .filter(entity -> Objects.equals(entity.getParentCid(), catId))
                .toList();
        if (list.isEmpty()) {
            return null;
        }
        return list.stream().map(data -> getCategoryVO(data, entities))
                .sorted(Comparator.comparingInt(anEnum ->
                        Optional.ofNullable(anEnum.getSort()).orElse(0)))
                .toList();

    }

    @Override
    public void removeMenuByIds(List<Long> list) {
        //TODO 1.检查当前删除的菜单，是否被别的地方引用
        baseMapper.deleteBatchIds(list);
    }

}
