package com.google.common.io;

import java.nio.file.FileSystem;
import java.nio.file.attribute.UserPrincipalLookupService;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ UserPrincipalLookupService a(FileSystem r3) {
        return r3.getUserPrincipalLookupService();
    }
}
