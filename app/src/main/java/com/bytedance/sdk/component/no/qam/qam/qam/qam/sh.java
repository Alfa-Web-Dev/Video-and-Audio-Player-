package com.bytedance.sdk.component.no.qam.qam.qam.qam;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class sh extends qam {
    public sh(Context r3, com.bytedance.sdk.component.no.qam.sh.nf.qam r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.qam.qam
    public byte lej() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.qam.qam, com.bytedance.sdk.component.no.qam.qam.qam.qam.lej
    public String nf() {
        com.bytedance.sdk.component.no.qam.qam.jdl r3 = com.bytedance.sdk.component.no.qam.no.wc().lej();
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.qam();
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.qam.qam
    public byte sh() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.qam.lej
    protected long wc() {
        return com.bytedance.sdk.component.no.qam.no.qam.nf();
    }

    public static String lej(String r3) {
        return "CREATE TABLE IF NOT EXISTS " + r3 + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
