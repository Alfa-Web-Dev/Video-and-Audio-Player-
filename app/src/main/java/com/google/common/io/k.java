package com.google.common.io;

import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class k {
    public static /* bridge */ /* synthetic */ Path a(Path r3, String r4, String r5, FileAttribute[] r6) {
        return java.nio.file.Files.createTempFile(r3, r4, r5, r6);
    }
}
