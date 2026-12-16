package com.bykv.vk.openvk.preload.geckox.c.a.b;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.bykv.vk.openvk.preload.a.d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {
    public b() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r3, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r4) throws Throwable {
        return a2(r3, r4);
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r3, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r4) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start check patch single file, channel:", ((UpdatePackage) r4.second).getChannel()});
        com.bykv.vk.openvk.preload.geckox.buffer.a r5 = (com.bykv.vk.openvk.preload.geckox.buffer.a) r4.first;
        r5.b(0);
        UpdatePackage r6 = (UpdatePackage) r4.second;
        com.bykv.vk.openvk.preload.geckox.utils.d.a(new com.bykv.vk.openvk.preload.geckox.buffer.stream.a(r5), r6.getPatch().getMd5());     // Catch: Throwable -> L6
        return r3.a(r4);
    L6:
        th = move-exception;
        throw new com.bykv.vk.openvk.preload.geckox.b.b("check patch single file failed, channel:" + r6.getChannel() + ", pkg id:" + r6.getPatch().getId() + ", caused by:" + th.getMessage(), th);
    }
}
