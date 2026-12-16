package com.bykv.vk.openvk.preload.geckox.c.b.b;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.BsPatch;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.bykv.vk.openvk.preload.a.d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.b f25749d;

    public d() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r3, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r4) throws Throwable {
        return a2(r3, r4);
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    protected final void a(Object... r3) {
        super.a(r3);
        this.f25749d = (com.bykv.vk.openvk.preload.geckox.b) r3[0];
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private Object a2(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r8, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> r9) throws Throwable {
        UpdatePackage r3 = (UpdatePackage) r9.second;
        String r4 = r3.getChannel();
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start merge patch zip file, channel:", r4});
        com.bykv.vk.openvk.preload.geckox.buffer.a r10 = (com.bykv.vk.openvk.preload.geckox.buffer.a) r9.first;
        File r5 = r10.f();
        r10.a();
        r10.e();
        File r6 = new File(r5.getParentFile().getParentFile(), r3.getLocalVersion() + File.separator + "res.zip");
        File r11 = new File(r5.getParentFile(), "res.zip");
        com.bykv.vk.openvk.preload.geckox.utils.b.a(r11);
        BsPatch.a(r6, r5, r11.getParentFile(), r11.getName());     // Catch: Throwable -> L11 Exception -> L13
        com.bykv.vk.openvk.preload.geckox.utils.b.a(r5);
        this.f25749d.a();
        com.bykv.vk.openvk.preload.geckox.buffer.a r12 = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(r11, r11.length());
        Object r13 = r8.a(new Pair(r12, r3));     // Catch: Throwable -> L8
        r12.e();
        return r13;
    L8:
        th = move-exception;
        r12.e();
        throw th;
    L11:
        th = move-exception;
        com.bykv.vk.openvk.preload.geckox.utils.b.a(r5);
        throw th;
    L13:
        e = move-exception;
        throw new RuntimeException("merged patch zip file failed, channel：" + r4 + ", pkg id:" + r3.getPatch().getId() + ", caused by:" + e.getMessage(), e);     // Catch: Throwable -> L11
    }
}
