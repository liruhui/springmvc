package com.shangma.cn.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HuigeController {


//    @PostMapping
//    @PutMapping
//    @DeleteMapping
//    @RequestMapping(method = RequestMethod.POST)

    @GetMapping("huige")
    public ModelAndView abc(){
        ModelAndView mv = new ModelAndView();
        mv.setViewName("login");
        System.out.println("郑州市");
        mv.addObject("aaaa","黑暗就是我的面纱");
        return mv;
    }
}
