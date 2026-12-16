package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f54998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Object f54999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected WindVaneWebView f55000c;

    public g() {
    }

    public void initialize(Context r3, WindVaneWebView r4) {
        this.f54998a = r3;
        this.f55000c = r4;
    }

    public void initialize(Object r3, WindVaneWebView r4) {
        this.f54999b = r3;
        this.f55000c = r4;
    }
}
