package com.rocks.photosgallery.photo;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes6.dex */
public class VideoFileFilter implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f72990a;

    public VideoFileFilter() {
        this.f72990a = PhotoHelper.f72852b;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File r4, String r5) {
        int r3 = 0;
    L4:
        if (r3 >= this.f72990a.length) goto L10;
        if (r5.endsWith("." + this.f72990a[r3]) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }
}
