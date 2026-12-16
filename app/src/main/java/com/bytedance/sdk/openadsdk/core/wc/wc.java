package com.bytedance.sdk.openadsdk.core.wc;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.openadsdk.core.xp;

/* JADX INFO: loaded from: classes3.dex */
public class wc extends com.bytedance.sdk.component.sh.qam {
    private static volatile wc qam;

    static {
    }

    private wc(Context r3) {
        super(r3);
    }

    @Override // com.bytedance.sdk.component.sh.qam
    protected String nf() {
        return "pag_business";
    }

    @Override // com.bytedance.sdk.component.sh.qam
    protected void qam(SQLiteDatabase r3, int r4, int r5) {
    }

    @Override // com.bytedance.sdk.component.sh.qam
    protected int sh() {
        return 2;
    }

    public static wc qam(Context r3) {
        if (qam != null) goto L21;
        monitor-enter(wc.class);
    L10:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L16;
        if (r3 != null) goto L12;
        r3 = xp.qam();     // Catch: Throwable -> L10
    L12:
        Context r4 = xp.qam(r3);     // Catch: Throwable -> L10
        if (r4 == null) goto L15;
        r3 = r4;
    L15:
        qam = new wc(r3);     // Catch: Throwable -> L10
    L16:
        monitor-exit(wc.class);     // Catch: Throwable -> L10
    L21:
        return qam;
    }

    @Override // com.bytedance.sdk.component.sh.qam
    protected void nf(SQLiteDatabase r3) {
        r3.execSQL(com.bytedance.sdk.openadsdk.cd.qam.qam.nf.qgq());
        r3.execSQL(com.bytedance.sdk.openadsdk.cd.qam.qam.nf.xi());
    }

    @Override // com.bytedance.sdk.component.sh.qam
    protected String qam() {
        return "TTDBHelper";
    }
}
