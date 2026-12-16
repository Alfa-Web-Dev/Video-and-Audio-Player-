package com.google.common.io;

import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class p {
    public static /* bridge */ /* synthetic */ FileAttribute a(Set r3) {
        return PosixFilePermissions.asFileAttribute(r3);
    }
}
