package com.bykv.vk.openvk.preload.geckox.e.a;

import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a {
    public b(File r3) {
        super(r3);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.e.a.a
    protected final InputStream a(File r3, String r4) throws IOException {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"MyArchiveFileLoader, file:", new File(r4).getCanonicalPath()});
        return null;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.e.a.a
    protected final boolean b(File r3, String r4) throws IOException {
        new File(r4).getCanonicalPath();
        return false;
    }
}
