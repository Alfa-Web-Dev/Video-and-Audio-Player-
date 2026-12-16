package com.rocks.music.filters;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes5.dex */
public class DirectoryFilter implements FileFilter {
    @Override // java.io.FileFilter
    public boolean accept(File r3) {
        return r3.isDirectory();
    }
}
