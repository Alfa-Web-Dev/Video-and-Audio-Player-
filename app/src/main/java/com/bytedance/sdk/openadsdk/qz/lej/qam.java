package com.bytedance.sdk.openadsdk.qz.lej;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.sdk.component.utils.jgs;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private final SharedPreferences qam;

    public qam(Context r4) {
        if (jgs.qam(r4) == false) goto L6;
        this.qam = r4.getSharedPreferences("pag_monitor_record", 0);
        return;
    L6:
        this.qam = r4.getSharedPreferences("pag_monitor_record_" + jgs.lej(r4), 0);
    }

    public long nf() {
        return this.qam.getLong("last_high_upload_time", 0);
    }

    public long qam() {
        return this.qam.getLong("last_upload_time", 0);
    }

    public void nf(long r3) {
        SharedPreferences.Editor r4 = this.qam.edit();
        r4.putLong("last_high_upload_time", r3);
        r4.apply();
    }

    public void qam(long r3) {
        SharedPreferences.Editor r4 = this.qam.edit();
        r4.putLong("last_upload_time", r3);
        r4.apply();
    }
}
