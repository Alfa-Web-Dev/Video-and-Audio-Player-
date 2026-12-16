package com.bykv.vk.openvk.preload.geckox.c.b.a;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.bykv.vk.openvk.preload.a.d<Pair<Uri, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.b f25745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f25746e;

    public b() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r3, Pair<Uri, UpdatePackage> r4) throws Throwable {
        return a2(r3, r4);
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    protected final void a(Object... r3) {
        super.a(r3);
        this.f25745d = (com.bykv.vk.openvk.preload.geckox.b) r3[0];
        this.f25746e = (File) r3[1];
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private Object a2(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r9, Pair<Uri, UpdatePackage> r10) throws Throwable {
        UpdatePackage r3 = (UpdatePackage) r10.second;
        String r11 = ((Uri) r10.first).toString();
        long r4 = r3.getFullPackage().getLength();
        File r5 = this.f25746e;
        StringBuilder r6 = new StringBuilder();
        r6.append(r3.getAccessKey());
        String r7 = File.separator;
        r6.append(r7);
        r6.append(r3.getChannel());
        r6.append(r7);
        r6.append(r3.getVersion());
        r6.append("--updating");
        File r8 = new File(r5, r6.toString());
        r8.mkdirs();
        File r12 = new File(r8, "res.zip");
        this.f25745d.a();
        com.bykv.vk.openvk.preload.geckox.buffer.a r13 = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(r12, r4);
        this.f25745d.i().downloadFile(r11, r4, new BufferOutputStream(r13));     // Catch: Throwable -> L10
        Object r14 = r9.a(new Pair(r13, r3));     // Catch: Throwable -> L7
        r13.e();
        return r14;
    L7:
        th = move-exception;
        r13.e();
        throw th;
    L10:
        th = move-exception;
        r13.e();
        throw new com.bykv.vk.openvk.preload.geckox.b.a("download full zip file failed, url:" + r11 + ", channel:" + r3.getChannel() + ", pkg id:" + r3.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
    }
}
