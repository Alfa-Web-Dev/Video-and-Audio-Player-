package com.google.android.play.core.review;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class ReviewManagerFactory {
    public static ReviewManager a(Context r3) {
        Context r4 = r3.getApplicationContext();
        if (r4 == null) goto L6;
        r3 = r4;
    L6:
        return new zzd(new zzi(r3));
    }
}
