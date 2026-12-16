package com.malmstein.fenster.videodata;

import com.rocks.themelibrary.ConstantFileFilters;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes5.dex */
public class VideoFileFilter2 implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f51241a;

    public VideoFileFilter2() {
        this.f51241a = ConstantFileFilters.f74327a;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File r7, String r8) {
        String[] r9 = this.f51241a;
        int r3 = r9.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L11;
        if (r8.endsWith("." + r9[r4]) == false) goto L10;
        if (r8.startsWith(".") == true) goto L10;
        return true;
    L10:
        r4 = r4 + 1;
        goto L3
    L11:
        return false;
    }
}
