package com.google.firebase.sessions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ Path a(Path r3, FileAttribute[] r4) {
        return Files.createDirectories(r3, r4);
    }
}
