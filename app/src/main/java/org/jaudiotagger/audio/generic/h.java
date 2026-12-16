package org.jaudiotagger.audio.generic;

import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFileAttributes;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ PosixFileAttributes a(PosixFileAttributeView r3) {
        return r3.readAttributes();
    }
}
