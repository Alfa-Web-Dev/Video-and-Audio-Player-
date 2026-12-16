package com.bumptech.glide.load.data.mediastore;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
class FileService {
    FileService() {
    }

    public boolean a(File r3) {
        return r3.exists();
    }

    public File b(String r3) {
        return new File(r3);
    }

    public long c(File r3) {
        return r3.length();
    }
}
