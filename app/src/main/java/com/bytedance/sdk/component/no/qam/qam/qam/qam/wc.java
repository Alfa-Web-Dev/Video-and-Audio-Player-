package com.bytedance.sdk.component.no.qam.qam.qam.qam;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class wc extends no {
    public wc(Context r3, com.bytedance.sdk.component.no.qam.sh.nf.qam r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.qam.no
    public byte lej() {
        return 3;
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.qam.no, com.bytedance.sdk.component.no.qam.qam.qam.qam.lej
    public String nf() {
        return com.bytedance.sdk.component.no.qam.no.wc().lej().jdl();
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.qam.no
    public byte qam() {
        return 1;
    }

    public static String qam(String r3) {
        return "CREATE TABLE IF NOT EXISTS " + r3 + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
