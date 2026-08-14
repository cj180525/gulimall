//package com.cjmall.gateway.utils;
//
//import lombok.Getter;
//import org.springframework.beans.BeansException;
//import org.springframework.context.ApplicationContext;
//
///**
// * @author cj180
// * @description TODO
// * @date 2024年5月15日 14:38
// */
//public class AutowiredBean{
//
//    @Getter
//    private static ApplicationContext applicationContext;
//
//    public static void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
//        if (AutowiredBean.applicationContext == null) {
//            AutowiredBean.applicationContext = applicationContext;
//        }
//    }
//
//    public static Object getBean(String name) {
//        return getApplicationContext().getBean(name);
//    }
//
//    public static <T> T getBean(Class<T> clazz) {
//        return getApplicationContext().getBean(clazz);
//    }
//
//    public static <T> T getBean(String name, Class<T> clazz) {
//        return getApplicationContext().getBean(name, clazz);
//    }
//}