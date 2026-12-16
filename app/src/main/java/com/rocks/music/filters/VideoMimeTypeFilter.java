package com.rocks.music.filters;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes5.dex */
public class VideoMimeTypeFilter implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f63067a = null;

    static {
        f63067a = new String[]{"mp4", "avi", "dav", "arf", "ts", "mov", "trc", "dv4", "dv4", "mpg", "vob", "3gp", "riff", "m2ts", "m3u", "avc", "mkv", "wav", "flv", "wmv", "divx"};
    }

    @Override // java.io.FileFilter
    public boolean accept(File r7) {
        int r3 = 0;
    L3:
        String[] r4 = f63067a;
        if (r3 >= r4.length) goto L10;
        if (r7.getName().endsWith("." + r4[r3]) == true) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return true;
    L10:
        return false;
    }
}
