package com.self.max.mall.util;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Security;

public class AESUtil {

    /**
     * 加密解密
     * @param buffer 明文
     * @param appSecret 密钥
     * @param mode 模式：1-加密，2-解密
     * @return
     */
    public static byte[] encryptAndDecrypt(byte[] buffer,String appSecret,Integer mode) throws NoSuchPaddingException, NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        //加载加密算法处理对象
        Security.addProvider(new BouncyCastleProvider());
        //创建密钥
        SecretKeySpec key =new SecretKeySpec(appSecret.getBytes(StandardCharsets.UTF_8),"AES");
        //设置加密模式
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding","BC");
        //初始化
        cipher.init(mode,key);
        //执行操作
        return cipher.doFinal(buffer);
    }

}
