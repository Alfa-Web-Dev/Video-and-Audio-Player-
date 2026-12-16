package org.jaudiotagger.audio.generic;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttributeView;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class o {
    public static /* bridge */ /* synthetic */ FileAttributeView a(Path r3, Class r4, LinkOption[] r5) {
        return Files.getFileAttributeView(r3, r4, r5);
    }
}
