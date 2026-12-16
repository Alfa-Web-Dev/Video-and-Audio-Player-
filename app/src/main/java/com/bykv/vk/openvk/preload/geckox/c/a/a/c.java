package com.bykv.vk.openvk.preload.geckox.c.a.a;

import android.util.Pair;
import com.bykv.vk.openvk.preload.a.d;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class c extends d<Pair<File, UpdatePackage>, Pair<String, Long>> {
    public c() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<Pair<String, Long>> r7, Pair<File, UpdatePackage> r8) throws Throwable {
        Pair<File, UpdatePackage> r9 = r8;
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start active full single file, channel:", ((UpdatePackage) r9.second).getChannel()});
        File r3 = ((File) r9.first).getParentFile().getParentFile();
        long r4 = ((UpdatePackage) r9.second).getVersion();
        File r5 = new File(r3.getParentFile(), String.valueOf(r4));
        com.bykv.vk.openvk.preload.geckox.utils.b.a(r5);
        if (r3.renameTo(r5) == false) goto L7;
        return r7.a(new Pair(((UpdatePackage) r9.second).getChannel(), Long.valueOf(r4)));
    L7:
        throw new RuntimeException("active full single file failed: " + r3.getAbsolutePath());
    }
}
