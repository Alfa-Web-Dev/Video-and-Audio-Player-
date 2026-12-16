package com.google.android.material.color;

import android.system.Os;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ FileDescriptor a(String r3, int r4) {
        return Os.memfd_create(r3, r4);
    }
}
