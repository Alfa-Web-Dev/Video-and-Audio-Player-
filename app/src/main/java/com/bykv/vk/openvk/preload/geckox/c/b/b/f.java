package com.bykv.vk.openvk.preload.geckox.c.b.b;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.h;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class f extends com.bykv.vk.openvk.preload.a.d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<File, UpdatePackage>> {
    public f() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<Pair<File, UpdatePackage>> r3, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r4) throws Throwable {
        return a2(r3, r4);
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(com.bykv.vk.openvk.preload.a.b<Pair<File, UpdatePackage>> r5, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r6) throws Throwable {
        UpdatePackage r3 = (UpdatePackage) r6.second;
        String r4 = r3.getChannel();
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start unzip merged zip file, channel:", r4});
        com.bykv.vk.openvk.preload.geckox.buffer.a r7 = (com.bykv.vk.openvk.preload.geckox.buffer.a) r6.first;
        r7.b(0);
        File r8 = r7.f().getParentFile();
        h.a(new com.bykv.vk.openvk.preload.geckox.buffer.stream.a(r7), r8.getAbsolutePath(), r4);     // Catch: Exception -> L10
        r7.a();     // Catch: Exception -> L10
        File r9 = new File(r8, "res");
        com.bykv.vk.openvk.preload.geckox.utils.b.a(r9);
        if (new File(r8, r4).renameTo(r9) == false) goto L9;
        return r5.a(new Pair(r7.f(), r3));
    L9:
        throw new RuntimeException("rename unzip merged zip file failed:" + r8.getAbsolutePath());
    L10:
        e = move-exception;
        throw new RuntimeException("unzip merged zip file failed, channel:" + r4 + ", pkg id:" + r3.getPatch().getId() + e.getMessage(), e);
    }
}
