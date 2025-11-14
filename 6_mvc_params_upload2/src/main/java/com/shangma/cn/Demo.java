package com.shangma.cn;

import org.springframework.util.StringUtils;

import java.io.File;

public class Demo {


    public static void main(String[] args) {
        String str = "abngbdsaigs";
        System.out.println(getPath(str));
    }
    public static String getPath(String name) {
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
