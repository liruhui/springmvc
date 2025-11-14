package com.shangma.cn.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Controller
public class UploadQuestionController {


    /**
     * 文件上传问题一：
     *          重名会发生覆盖  要防止重名   
     *          
     *  问题二： 很多文件放到同一个目录下  导致很凌乱  不利于维护  
     *  
     *  
     *  问题三： 文件放到项目中  导致项目越来越大   项目发布新版本时  需要注意target目录中的文件   
     *          文件服务器中
     *
     *  问题四： 文件相关限制
     *              1： 格式限制
     *              2： 大小限制
     *              3： 宽高限制
     *              4： 内容检测
     *  
     * 
     * 
     * 
     * 
     * @param request
     * @param avatar
     * @return
     * @throws IOException
     */

    @PostMapping("upload_question")
    public ModelAndView mvc_upload(HttpServletRequest request, @RequestParam(name = "avatar") MultipartFile avatar) throws IOException {
        //获取文件名
        String originalFilename = avatar.getOriginalFilename();
        //获得后缀名
        String ext = StringUtils.getFilenameExtension(originalFilename);

        /////解决文件名的问题
        String uuid = UUID.randomUUID().toString();
        long l = System.currentTimeMillis();
        long l1 = System.nanoTime();
        String newFileName = uuid+"."+ext;

        /**
         * 解决目录的问题：
         *  1： 使用日期当做目录
         *  2： hashcode目录分离算法
         *  3： 其他思想 比如从字符和随机树中随机组合
         */
        String path = getPath(originalFilename);
        String realPath = request.getServletContext().getRealPath("/WEB-INF")+path;
        File file = new File(realPath);
        if(!file.exists()){
            file.mkdirs();
        }
        System.out.println(realPath);


        avatar.transferTo(new File(realPath + File.separator+newFileName));
        ModelAndView mav = new ModelAndView();
        mav.setViewName("success");
        return mav;
    }


    public  String getPath(String name) {
        int hash = name.hashCode();
        StringBuilder path = new StringBuilder();
        for (int i=0; i<2; i++) {
            // hash & 0xf 后,得到0-15中的一个整数
            int dir = hash & 0xf;
            // 将 hash 码无符号右移 4 位(一个整数最多右移8次就归0)
            hash = hash >>> 4;
            // 字符串拼接
            path.append(File.separator + dir);
        }
        return path.toString();
    }

}
