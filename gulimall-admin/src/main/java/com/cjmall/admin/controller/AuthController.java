package com.cjmall.admin.controller;

import com.cjmall.commonutils.rest.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("admin/auth")
public class AuthController {

//    @GetMapping("/checkToken")
//    public Boolean checkToken(@RequestParam("token") String token) {
//        return jwtUtil.checkToken(token);
//    }

    @GetMapping("/test")
    public String test(@RequestParam("token") String token) {
        return "111";
    }
//
//    @GetMapping("/login")
//    public String login(@RequestParam("token") String token) {
//        return "222";
//    }

    @GetMapping("/logout")
    public R logout() {
        return R.ok();
    }
}
