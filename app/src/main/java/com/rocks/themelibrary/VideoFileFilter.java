package com.rocks.themelibrary;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes6.dex */
public class VideoFileFilter implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f75247a;

    public VideoFileFilter() {
        this.f75247a = ConstantFileFilters.f74327a;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File r4, String r5) {
        int r3 = 0;
    L4:
        if (r3 >= this.f75247a.length) goto L10;
        if (r5.endsWith("." + this.f75247a[r3]) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }
}
