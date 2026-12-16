package com.rocks.photosgallery.photo;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes6.dex */
public class ImageFileFilter implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f72850a;

    public ImageFileFilter() {
        this.f72850a = PhotoHelper.f72851a;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File r7, String r8) {
        String[] r9 = this.f72850a;
        int r3 = r9.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (r8.endsWith("." + r9[r4]) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}
