package com.bytedance.sdk.openadsdk.sh;

import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class wc extends qam {
    public static final SimpleDateFormat lej = null;

    static {
        lej = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    }

    public wc(String r3, JSONObject r4, int r5) {
        super(r3, r4, r5);
    }

    @Override // com.bytedance.sdk.openadsdk.sh.qam
    public JSONObject sh() {
        return this.nf;
    }
}
