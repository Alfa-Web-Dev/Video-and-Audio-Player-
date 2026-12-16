package com.bytedance.adsdk.nf.sh;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements wc {
    public nf() {
    }

    @Override // com.bytedance.adsdk.nf.sh.wc
    public sh qam(String r3) throws IOException {
        HttpURLConnection r4 = (HttpURLConnection) new URL(r3).openConnection();
        r4.setRequestMethod("GET");
        r4.connect();
        return new qam(r4);
    }
}
