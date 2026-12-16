package com.google.android.play.core.splitcompat;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class SplitCompatApplication extends Application {
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context r3) {
        super.attachBaseContext(r3);
        SplitCompat.a(this);
    }
}
