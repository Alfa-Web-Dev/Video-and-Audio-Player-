package com.bumptech.glide.load.resource.file;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class FileDecoder implements ResourceDecoder<File, File> {
    public FileDecoder() {
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, Options r4) {
        return d((File) r3, r4);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ Resource b(Object r3, int r4, int r5, Options r6) {
        return c((File) r3, r4, r5, r6);
    }

    public Resource c(File r3, int r4, int r5, Options r6) {
        return new FileResource(r3);
    }

    public boolean d(File r3, Options r4) {
        return true;
    }
}
