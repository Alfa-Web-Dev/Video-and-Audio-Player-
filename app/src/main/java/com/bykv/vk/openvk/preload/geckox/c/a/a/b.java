package com.bykv.vk.openvk.preload.geckox.c.a.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.openvk.preload.a.d;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class b extends d<Pair<Uri, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.b f25740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f25741e;

    public b() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* bridge */ /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r3, Pair<Uri, UpdatePackage> r4) throws Throwable {
        return a2(r3, r4);
    }

    public static String a(UpdatePackage r3, String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L14;
        int r5 = r4.lastIndexOf("/");
        if (r5 == (-1)) goto L12;
        String r6 = r4.substring(r5 + 1);
        if (TextUtils.isEmpty(r6) == true) goto L10;
        return r6;
    L10:
        throw new RuntimeException("url path illegal, url:".concat(r4));
    L12:
        throw new RuntimeException("url path illegal, url:".concat(r4));
    L14:
        throw new RuntimeException("url empty, channel:" + r3.getChannel());
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    protected final void a(Object... r3) {
        super.a(r3);
        this.f25740d = (com.bykv.vk.openvk.preload.geckox.b) r3[0];
        this.f25741e = (File) r3[1];
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private Object a2(com.bykv.vk.openvk.preload.a.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> r13, Pair<Uri, UpdatePackage> r14) throws Throwable {
        UpdatePackage r3 = (UpdatePackage) r14.second;
        String r4 = r3.getChannel();
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start download full single file channel:", r4});
        String r15 = ((Uri) r14.first).toString();
        long r5 = r3.getFullPackage().getLength();
        File r7 = this.f25741e;
        StringBuilder r8 = new StringBuilder();
        r8.append(r3.getAccessKey());
        String r9 = File.separator;
        r8.append(r9);
        r8.append(r4);
        r8.append(r9);
        r8.append(r3.getVersion());
        r8.append("--updating");
        File r6 = new File(r7, r8.toString());
        r6.mkdirs();
        File r10 = new File(r6, "res" + r9 + a(r3, r15));
        this.f25740d.a();
        com.bykv.vk.openvk.preload.geckox.buffer.a r11 = com.bykv.vk.openvk.preload.geckox.buffer.a.a.a(r10, r5);
        this.f25740d.i().downloadFile(r15, r5, new BufferOutputStream(r11));     // Catch: Throwable -> L19
        Object r16 = r13.a(new Pair(r11, r3));     // Catch: Throwable -> L10 Exception -> L12
    L27:
        r11.e();     // Catch: Exception -> L7
        return r16;
    L7:
        e = move-exception;
        GeckoLogger.w("gecko-debug-tag", "DownloadFullSingleFile-release:", e);
        return r16;
    L12:
        e = move-exception;
        throw e;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r11.e();     // Catch: Exception -> L16
    L18:
        throw th;
    L16:
        e = move-exception;
        GeckoLogger.w("gecko-debug-tag", "DownloadFullSingleFile-release:", e);
    L19:
        th = move-exception;
        r11.e();
        throw new com.bykv.vk.openvk.preload.geckox.b.a("download full single file failed! url:" + r15 + ", channel:" + r3.getChannel() + ", pkg id:" + r3.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
    }
}
