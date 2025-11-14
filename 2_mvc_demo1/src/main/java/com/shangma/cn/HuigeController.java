package com.shangma.cn;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

public class HuigeController implements Controller {

    @Override
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String address = request.getParameter("address");
        System.out.println(address);
        ModelAndView  modelAndView = new ModelAndView();
        modelAndView.addObject("aaaa","我是辉哥");
        modelAndView.setViewName("login");
        return modelAndView ;
    }
}
