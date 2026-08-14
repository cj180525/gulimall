package com.cjmall.product.exception;

import com.cjmall.commonutils.constant.ResponseCode;
import com.cjmall.commonutils.rest.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * 集中处理所有异常
 *
 * @author cj180
 */
@Slf4j
@RestControllerAdvice(basePackages = "com.cjmall.product.controller")
public class ExceptionAdvice {

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public R handleValidException(MethodArgumentNotValidException e) {
        log.error("数据校验出现异常{}，异常类型{}",e.getMessage(), e.getClass());

        Map<String, String> errorMap = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(item -> {
            errorMap.put(item.getField(), item.getDefaultMessage());
        });
        return R.error(ResponseCode.VALID_EXCEPTION.getCode(), ResponseCode.VALID_EXCEPTION.getMsg()).put("data", errorMap);
    }

    @ExceptionHandler(value = Throwable.class)
    public R handleException(Throwable throwable) {
        return R.error(ResponseCode.UNKNOWN_EXCEPTION.getCode(), ResponseCode.UNKNOWN_EXCEPTION.getMsg());
    }


}
