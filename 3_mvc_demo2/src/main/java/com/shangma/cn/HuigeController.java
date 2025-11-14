package com.shangma.cn;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HuigeController {

    @GetMapping("huige")
    public ModelAndView  abc(){
        ModelAndView mv = new ModelAndView();
        mv.setViewName("login");
        System.out.println("郑州市");
        mv.addObject("aaaa","黑暗就是我的面纱");
        return mv;
    }

    @GetMapping("huige1")
    public ModelAndView  abc1(){
        ModelAndView mv = new ModelAndView();
        mv.setViewName("login");
        mv.addObject("aaaa","黑暗就是我的面纱1111");
        return mv;
    }
}
