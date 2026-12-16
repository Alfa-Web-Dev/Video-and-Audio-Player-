package org.jaudiotagger.audio.generic;

import java.nio.file.attribute.PosixFileAttributes;
import java.nio.file.attribute.UserPrincipal;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class i {
    public static /* bridge */ /* synthetic */ UserPrincipal a(PosixFileAttributes r3) {
        return r3.owner();
    }
}
