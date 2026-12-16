package com.bykv.vk.openvk.preload.geckox.c.b.a;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.bykv.vk.openvk.preload.a.d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {
    public a() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r3, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r4) throws Throwable {
        return a2(r3, r4);
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r4, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r5) throws Throwable {
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start check full zip file, channel:", ((UpdatePackage) r5.second).getChannel()});
        com.bykv.vk.openvk.preload.geckox.buffer.a r3 = (com.bykv.vk.openvk.preload.geckox.buffer.a) r5.first;
        UpdatePackage r6 = (UpdatePackage) r5.second;
        r3.b(0);
        com.bykv.vk.openvk.preload.geckox.utils.d.a(new com.bykv.vk.openvk.preload.geckox.buffer.stream.a(r3), r6.getFullPackage().getMd5());     // Catch: Throwable -> L6
        return r4.a(r5);
    L6:
        th = move-exception;
        throw new com.bykv.vk.openvk.preload.geckox.b.b("check full zip file failed, channel:" + r6.getChannel() + ", pkg id:" + r6.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
    }
}
