package com.bytedance.sdk.openadsdk.sh.qam;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes3.dex */
public class jdl implements com.bytedance.sdk.component.no.qam.qam.jdl {
    public static final jdl qam = null;
    private volatile SQLiteDatabase nf;

    static {
        qam = new jdl();
    }

    public jdl() {
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.jdl
    public String jdl() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.jdl
    public String lej() {
        return null;
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.jdl
    public String nf() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.jdl
    public SQLiteDatabase qam(Context r3) {
        if (this.nf != null) goto L15;
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L6:
        if (this.nf != null) goto L10;
        this.nf = com.bytedance.sdk.openadsdk.core.wc.nf.qam(r3).wc();     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
    L15:
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.jdl
    public String sh() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.jdl
    public String wc() {
        return null;
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.jdl
    public String qam() {
        return "loghighpriority";
    }
}
