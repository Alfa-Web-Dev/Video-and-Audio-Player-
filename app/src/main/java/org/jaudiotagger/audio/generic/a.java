package org.jaudiotagger.audio.generic;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ Path a(Path r3, String r4, Object r5, LinkOption[] r6) {
        return Files.setAttribute(r3, r4, r5, r6);
    }
}
