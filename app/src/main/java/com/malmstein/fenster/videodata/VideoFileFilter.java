package com.malmstein.fenster.videodata;

import com.rocks.themelibrary.ConstantFileFilters;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes5.dex */
public class VideoFileFilter implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f51240a;

    public VideoFileFilter() {
        this.f51240a = ConstantFileFilters.f74327a;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File r7, String r8) {
        String r9 = r8.toLowerCase();
        String[] r10 = this.f51240a;
        int r3 = r10.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (r9.endsWith("." + r10[r4].toLowerCase()) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}
