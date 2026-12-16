package com.google.firebase.concurrent;

import android.os.StrictMode;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class n {
    public static /* bridge */ /* synthetic */ StrictMode.ThreadPolicy.Builder a(StrictMode.ThreadPolicy.Builder r3) {
        return r3.detectUnbufferedIo();
    }
}
