package com.shangma.cn.controller;

import com.shangma.cn.entity.Animal;
import com.shangma.cn.entity.Person;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.Collection;
import java.util.Map;

@Controller

public class HuigeController {

    /**
     * 接收参数的方式：
     *   1 key=value的形式  即key=value&key=value
     *
     *   2：json的形式
     *
     *   3：二进制(文件上传)
     */


    /**
     * 注解不加name可以  加上name也可以
     * @param aaaaaa
     * @param bbbbb
     * @return
     */
    @GetMapping("params_1")
//    public ModelAndView keyValueparams(@RequestParam String username, @RequestParam int age){
    public ModelAndView keyValueparams(@RequestParam(name="username") String aaaaaa, @RequestParam(name="age") int bbbbb){
        System.out.println(aaaaaa);
        System.out.println(bbbbb);
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }
    /**
     * 注解不加name报错 加了name可以
     * @param hobby
     * @return
     */

    @GetMapping("params_2")
    public ModelAndView keyValueparams_array(@RequestParam(name = "hobby") String [] hobby){
        System.out.println(hobby);
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }

    /**
     * 不加注解正常  加了注解报错
     * @param person
     * @return
     */
    @GetMapping("params_3")
    public ModelAndView keyValueparams_obj(Person person){
        System.out.println(person);
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }


    /**
     * 包装类
     * @param animal
     * @return
     */
    @GetMapping("params_4")
    public ModelAndView keyValueparams_baozhuang(Animal animal){
        System.out.println(animal);
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }


    @GetMapping("params_5")
    public ModelAndView keyValueparams_List(Animal animal){
        System.out.println(animal);
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }


    @GetMapping("params_6")
    public ModelAndView keyValueparams_Map(Animal animal){
        System.out.println(animal);
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }


    /**
     * Rest参数获取  参数在请求路径中
     * 语法：/xxx/{}/yyy/{}
     *
     * 需要添加@PathVariable注解 并且添加name属性  不添加报错
     */
    @GetMapping("xxx/{name}/yyyy/{age}")
    public ModelAndView restparams(@PathVariable(name = "name") String name, @PathVariable(name = "age") int age){
        System.out.println(name);
        System.out.println(age);
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }


    /**
     * Post请求接收参数
     */

    @PostMapping("post_params")
    public ModelAndView postparams(@RequestParam("username") String username, @RequestParam(name = "age")  String age){
        System.out.println(username);
        System.out.println(age);
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }



    /**
     * 传递json 传递json一般是post或者put请求 允许携带方法方法体的请求方式
     *
     *
     */

    @PostMapping("json_params")
//    public ModelAndView json_params(@RequestBody String content){
//    public ModelAndView json_params(@RequestBody Map<String,String> map){
    public ModelAndView json_params(@RequestBody Person person){
        System.out.println(person);
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }


    /**
     * 使用Request 和 response
     */

    @GetMapping("servlet_api")
    public void servlet_api(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        System.out.println(name);
        System.out.println(age);
        response.sendRedirect("http://www.baidu.com");

    }


}
