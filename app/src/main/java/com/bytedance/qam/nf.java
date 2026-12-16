package com.bytedance.qam;

import com.bytedance.qam.qam;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nf<T extends qam<?>> {
    public nf() {
    }

    public abstract long dvi();

    public abstract String jdl();

    public abstract int lej();

    public abstract long nf();

    public abstract int nih();

    public abstract boolean no();

    public abstract long qam();

    public abstract qam qam(String r3, byte[] r4, int r5, int r6);

    public abstract void qam(ArrayList r3, lej.nf r4);

    public abstract lej.InterfaceC0051lej qgq();

    public final String sh() {
        return "CREATE TABLE IF NOT EXISTS " + jdl() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data_id TEXT UNIQUE, data BLOB, priority INTEGER DEFAULT 0, upload_retry_count INTEGER DEFAULT 0, create_time INTEGER, cypher_type INTEGER DEFAULT 0);";
    }

    public abstract long wc();

    public abstract int xi();
}
