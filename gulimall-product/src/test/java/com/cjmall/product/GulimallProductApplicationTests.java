package com.cjmall.product;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cjmall.product.entity.Brand;
import com.cjmall.product.service.BrandService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.redisson.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
class GulimallProductApplicationTests {

    @Resource
    BrandService brandService;

    @Test
    void contextLoads() {
        Brand brand = new Brand();
//        brand.setName("xiaomi");
//        brandService.save(brand);

//        brand.setBrandId(1L);
//        brand.setDescript("小米");
//        brandService.updateById(brand);

        System.out.println(brandService.list(new QueryWrapper<Brand>().eq("brand_id", 4L)));
        System.out.println("success");
    }


    @Test
    void save(){
        RedisTemplate redisTemplate = new RedisTemplate();
        redisTemplate.opsForValue().set("key", "value");
        System.out.println(redisTemplate.opsForValue().get("key"));
    }

    @Resource
    RedissonClient redisson;

    @Test
    void redisson() throws InterruptedException {
        RLock lock = redisson.getLock("myLock");
        lock.lock();
        try {
            System.out.println("加锁成功，执行业务。。。" + Thread.currentThread());
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("释放锁。。。" + Thread.currentThread());
            lock.unlock();
        }

        System.out.println(redisson);

        // 公平锁 不会强锁，按照顺序执行
        RLock lock2 = redisson.getFairLock("lock2");


        // 读写锁 写：独享锁 读：共享锁 有写时会阻塞
        RReadWriteLock lock3 = redisson.getReadWriteLock("lock3");
        RLock writeLock = lock3.writeLock();
        RLock readLock = lock3.readLock();

        // 闭锁
        RCountDownLatch lock4 = redisson.getCountDownLatch("lock4");
        lock4.trySetCount(5); // 设置闭锁数目
        lock4.countDown(); // 计数减一
        lock4.await(); // 等待所有闭锁都完成

        // 信号锁
        RSemaphore lock5 = redisson.getSemaphore("lock5");
        lock5.acquire(); // 获取一个信号
        lock5.release(); // 释放一个信号

    }

}
