package com.self.max.mall.util;

import org.apache.commons.codec.digest.DigestUtils;

public class MD5 {

    public static String md5(String text){
        return DigestUtils.md5Hex(text);
    }

    public static String md5(String key,String text){
        return DigestUtils.md5Hex(text+key);
    }

    public static boolean verify(String text,String key,String md5){
        text = text+key;
        return md5(text).equals(md5);
    }
}
