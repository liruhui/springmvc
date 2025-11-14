package com.shangma.cn.controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.File;
import java.io.IOException;
import java.util.Base64;
import java.util.Collection;

@Controller
public class HuigeController {


    /**
     * 文件上传
     *  文件上传的方式有很多 ：
     *         表单提交的方式
     *              基于Servlet的表单提交
     *              基于fileupload的表单提交
     *
     *             表单提交上传需要满足几个要求
     *
     *              1：页面得有一个input type=file
     *              2: 请求方式post
     *              3: enctype content-type = multipart/form-data
     *         Base64的方式：
     */


    /**
     * part的方式 文件上传
     * 需要配置Multipart_config
     */

    @PostMapping("upload_part")
    public ModelAndView upload_part(HttpServletRequest request) throws ServletException, IOException {

        Part avatar = request.getPart("avatar");
        String realPath = request.getServletContext().getRealPath("/WEB-INF/");

        String submittedFileName = avatar.getSubmittedFileName();
        long size = avatar.getSize();//获得文件大小
        System.out.println(size);
        avatar.write(realPath + submittedFileName);
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }


    /**
     * part的方式 多文件上传
     * 需要配置Multipart_config
     */

    @PostMapping("multiupload_part")
    public ModelAndView multiupload_part(HttpServletRequest request) throws ServletException, IOException {
        String realPath = request.getServletContext().getRealPath("/WEB-INF/");
        Collection<Part> parts = request.getParts();
        parts.forEach(part -> {
            String submittedFileName = part.getSubmittedFileName();
            long size = part.getSize();//获得文件大小
            System.out.println(size);
            try {
                part.write(realPath + submittedFileName);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }

    /**
     *  文件上传
     *
     *  注意 当使用MultipartFile 接收参数时 将会报错
     */
    @PostMapping("mvc_upload")
    public ModelAndView mvc_upload(HttpServletRequest request,@RequestParam(name = "avatar") MultipartFile avatar) throws IOException {
        //获取文件名
        String originalFilename = avatar.getOriginalFilename();
        String realPath = request.getServletContext().getRealPath("/WEB-INF/");
        System.out.println(realPath);
        avatar.transferTo(new File(realPath + originalFilename));
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }



    /**
     *  多文件上传
     */
    @PostMapping("multi_mvc_upload")
    public ModelAndView multi_mvc_upload(@RequestParam(name = "avatar") MultipartFile[] avatar) {
        for (int i = 0; i <avatar.length ; i++) {
          MultipartFile  item = avatar[i];
            System.out.println(item.getOriginalFilename());
        }
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }


    /**
     * Base64的文件上传  实际上传递的参数就是一个字符串 只不过这个字符串比较大 一般用Post请求
     * 和是否有表单  有input type=file无关
     * base64可以针对于任何文件 但是往往在开发中 都是针对头像 图片上传
     */

    @PostMapping("base_upload")
    public ModelAndView base_upload(@RequestBody String content) {
        System.out.println(content);
        System.out.println(content.length());

        ModelAndView mav = new ModelAndView();
        mav.addObject("content", content);
        mav.setViewName("success");
        return mav;
    }





}































