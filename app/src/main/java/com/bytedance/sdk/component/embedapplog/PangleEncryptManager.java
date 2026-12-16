package com.bytedance.sdk.component.embedapplog;

import android.util.Pair;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PangleEncryptManager {
    public static final int CYPHER_VERSION_V4 = 4;
    public static final String KEY_CYPHER = "cypher";

    public PangleEncryptManager() {
    }

    public static Pair<Integer, String> decryptType4(String r3) {
        return PangleEncryptUtilsType4.decrypt(r3);
    }

    public static JSONObject encryptType4(JSONObject r3, IDefaultEncrypt r4) {
        return PangleEncryptUtilsType4.encrypt(r3, r4);
    }

    public static JSONObject encryptType4WithNoWrapBase64(JSONObject r3, IDefaultEncrypt r4) {
        return PangleEncryptUtilsType4.encryptType4WithNoWrapBase64(r3, r4);
    }

    public static Pair<Integer, byte[]> encryptType4WithoutBase64(byte[] r3) {
        return PangleEncryptUtilsType4.encryptWithoutBase64(r3);
    }
}
