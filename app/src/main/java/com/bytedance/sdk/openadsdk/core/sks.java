package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class sks implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene qam;

    public sks(PangleEncryptConstant.CryptDataScene r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.sdk.component.embedapplog.IDefaultEncrypt
    public JSONObject encrypt(JSONObject r3, int r4) {
        gow.qam(1, this.qam, r4);
        return com.bytedance.sdk.component.utils.qam.qam(r3);
    }
}
