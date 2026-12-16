package com.bykv.vk.openvk.preload.geckox.c.a.b;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.bykv.vk.openvk.preload.a.d<Pair<Uri, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.b f25742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f25743e;

    public c() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r3, Pair<Uri, UpdatePackage> r4) throws Throwable {
        return a2(r3, r4);
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    protected final void a(Object... r3) {
        super.a(r3);
        this.f25742d = (com.bykv.vk.openvk.preload.geckox.b) r3[0];
        this.f25743e = (File) r3[1];
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private Object a2(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r10, Pair<Uri, UpdatePackage> r11) throws Throwable {
        UpdatePackage r3 = (UpdatePackage) r11.second;
        String r4 = r3.getChannel();
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start download patch single file, channel:", r4});
        String r12 = ((Uri) r11.first).toString();
        long r5 = r3.getPatch().getLength();
        File r6 = this.f25743e;
        StringBuilder r7 = new StringBuilder();
        r7.append(r3.getAccessKey());
        String r8 = File.separator;
        r7.append(r8);
        r7.append(r4);
        r7.append(r8);
        r7.append(r3.getVersion());
        r7.append("--updating");
        File r9 = new File(r6, r7.toString());
        r9.mkdirs();
        File r13 = new File(r9, "patch.tmp");
        this.f25742d.a();
        com.bykv.vk.openvk.preload.geckox.buffer.a r14 = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(r13, r5);
        this.f25742d.i().downloadFile(r12, r5, new BufferOutputStream(r14));     // Catch: Throwable -> L10
        Object r15 = r10.a(new Pair(r14, r3));     // Catch: Throwable -> L7
        r14.e();
        return r15;
    L7:
        th = move-exception;
        r14.e();
        throw th;
    L10:
        th = move-exception;
        r14.e();
        throw new com.bykv.vk.openvk.preload.geckox.b.a("download patch single file failed, url:" + r12 + ", channel:" + r3.getChannel() + ", pkg id:" + r3.getPatch().getId() + ", caused by:" + th.getMessage(), th);
    }
}
