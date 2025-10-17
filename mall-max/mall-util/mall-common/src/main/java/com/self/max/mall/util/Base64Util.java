package com.self.max.mall.util;

import java.util.Base64;

public class Base64Util {

    public static String encodeURL(byte[] bytes) {
        final Base64.Encoder encoder = Base64.getUrlEncoder();
        return encoder.encodeToString(bytes);
    }

    public static byte[] decodeURL(String str) {
        final Base64.Decoder decoder = Base64.getUrlDecoder();
        return decoder.decode(str);
    }
}
