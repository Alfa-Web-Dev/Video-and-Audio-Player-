package com.bytedance.sdk.component.utils;

import android.content.pm.Signature;
import android.content.pm.SigningInfo;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ Signature[] a(SigningInfo r3) {
        return r3.getApkContentsSigners();
    }
}
