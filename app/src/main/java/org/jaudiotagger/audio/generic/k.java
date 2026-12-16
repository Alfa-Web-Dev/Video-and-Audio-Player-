package org.jaudiotagger.audio.generic;

import java.nio.file.attribute.GroupPrincipal;
import java.nio.file.attribute.PosixFileAttributes;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class k {
    public static /* bridge */ /* synthetic */ GroupPrincipal a(PosixFileAttributes r3) {
        return r3.group();
    }
}
