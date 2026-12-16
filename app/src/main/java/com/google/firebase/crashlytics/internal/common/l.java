package com.google.firebase.crashlytics.internal.common;

import android.app.ApplicationExitInfo;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class l {
    public static /* bridge */ /* synthetic */ InputStream a(ApplicationExitInfo r3) {
        return r3.getTraceInputStream();
    }
}
