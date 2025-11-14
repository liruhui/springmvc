package com.shangma.cn;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class DemoServlet extends HttpServlet {

    /**
     * httpServletRequest 用于接受用户请求
     *      1：接收参数
     *      2：页面转发
     *
     * HttpServletResponse： 用于用户的响应
     *      1: 用户响应 返回数据
     *      2：请求重定向
     *
     *  Servlet面临的问题
     *    1: 这种写法 针对不同请求方式 需要重写不同的方法
     *
     *    2：一个Servlet只能处理同请求方式的 一个逻辑  100个逻辑 需要定义100个Serlvet
     *
     *    3: 我们获取参数 需要抵用request.get方法   返回数据需要调用response.getWrite()方法 每次都得调用
     *       如果接口比较多 重复的代码 需要写遍
     *
     *
     *    4： 当我们返回json时 需要手动把对象转换json  然后指定Content-Type 比较麻烦
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

//        resp.setContentType("text/html;charset=utf-8");
//        resp.getWriter().write("黑暗就是我的面纱");

          req.getRequestDispatcher("/WEB-INF/pages/login.jsp").forward(req,resp);
//          resp.sendRedirect();
    }
}
