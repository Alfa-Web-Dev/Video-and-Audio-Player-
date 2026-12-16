package com.bykv.vk.openvk.qam.qam.nf.qam.qam;

import android.text.TextUtils;
import androidx.media3.muxer.WebmConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class qam implements com.bykv.vk.openvk.qam.qam.qam.qam.nf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f25925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f25926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f25927i;

    public qam() {
        this.f25919a = "video_reward_full";
        this.f25920b = "video_brand";
        this.f25921c = "video_splash";
        this.f25922d = "video_default";
        this.f25923e = null;
        this.f25924f = null;
        this.f25925g = null;
        this.f25926h = null;
        this.f25927i = null;
    }

    private Set c() {
        HashSet r3 = new HashSet();
        Iterator r4 = com.bykv.vk.openvk.qam.qam.nf.qam.qam.f25900e.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        com.bykv.vk.openvk.qam.qam.nf.qam.qam r5 = (com.bykv.vk.openvk.qam.qam.nf.qam.qam) r4.next();
        if (r5 == null) goto L4;
        if (r5.d() == null) goto L4;
        com.bykv.vk.openvk.qam.qam.qam.lej.lej r6 = r5.d();
        r3.add(com.bykv.vk.openvk.qam.qam.nf.sh.nf.b(r6.jdl(), r6.xp()).getAbsolutePath());
        r3.add(com.bykv.vk.openvk.qam.qam.nf.sh.nf.a(r6.jdl(), r6.xp()).getAbsolutePath());
        goto L4
    L10:
        Iterator r7 = com.bykv.vk.openvk.qam.qam.nf.qam.nf.lej.f25889a.values().iterator();
    L12:
        if (r7.hasNext() == false) goto L18;
        com.bykv.vk.openvk.qam.qam.nf.qam.nf.nf r8 = (com.bykv.vk.openvk.qam.qam.nf.qam.nf.nf) r7.next();
        if (r8 == null) goto L12;
        if (r8.i() == null) goto L12;
        com.bykv.vk.openvk.qam.qam.qam.lej.lej r9 = r8.i();
        r3.add(com.bykv.vk.openvk.qam.qam.nf.sh.nf.b(r9.jdl(), r9.xp()).getAbsolutePath());
        r3.add(com.bykv.vk.openvk.qam.qam.nf.sh.nf.a(r9.jdl(), r9.xp()).getAbsolutePath());
        goto L12
    L18:
        return r3;
    }

    private static void d(File[] r3, int r4, Set r5) {
        if (r4 < 0) goto L27;
        if (r3 == null) goto L25;
    L16:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKfaMSIT/NUnjitOFc=", "WOIolBGfaMSITw==", WebmConstants.MkvEbmlElement.CUE_POINT);
        return;
    L6:
        if (r3.length <= r4) goto L26;
        List r6 = Arrays.asList(r3);     // Catch: Throwable -> L16
        Collections.sort(r6, new AnonymousClass1());     // Catch: Throwable -> L16
    L9:
        if (r4 >= r6.size()) goto L28;
        File r7 = (File) r6.get(r4);     // Catch: Throwable -> L16
        if (r5 == null) goto L15;
        if (r5.contains(r7.getAbsolutePath()) == true) goto L15;
        ((File) r6.get(r4)).delete();     // Catch: Throwable -> L16
    L15:
        r4 = r4 + 1;
        goto L9
    L28:
        return;
    L26:
        return;
    L25:
        return;
    }

    private List e() {
        ArrayList r3 = new ArrayList();
        r3.add(new com.bykv.vk.openvk.qam.qam.qam.qam.qam(new File(qam()).listFiles(), com.bykv.vk.openvk.qam.qam.nf.qam.b()));
        r3.add(new com.bykv.vk.openvk.qam.qam.qam.qam.qam(new File(nf()).listFiles(), com.bykv.vk.openvk.qam.qam.nf.qam.c()));
        r3.add(new com.bykv.vk.openvk.qam.qam.qam.qam.qam(new File(b()).listFiles(), com.bykv.vk.openvk.qam.qam.nf.qam.k()));
        r3.add(new com.bykv.vk.openvk.qam.qam.qam.qam.qam(new File(lej()).listFiles(), com.bykv.vk.openvk.qam.qam.nf.qam.a()));
        return r3;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam.nf
    public long a(com.bykv.vk.openvk.qam.qam.qam.lej.lej r3) {
        if (TextUtils.isEmpty(r3.jdl()) == false) goto L5;
        return 0;
    L5:
        if (TextUtils.isEmpty(r3.xp()) == false) goto L8;
        return 0;
    L8:
        return com.bykv.vk.openvk.qam.qam.nf.sh.nf.c(r3.jdl(), r3.xp());
    }

    public String b() {
        if (this.f25925g != null) goto L8;
        this.f25925g = this.f25923e + File.separator + this.f25920b;
        File r3 = new File(this.f25925g);
        if (r3.exists() == true) goto L8;
        r3.mkdirs();
    L8:
        return this.f25925g;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam.nf
    public String lej() {
        if (this.f25927i != null) goto L8;
        this.f25927i = this.f25923e + File.separator + this.f25922d;
        File r3 = new File(this.f25927i);
        if (r3.exists() == true) goto L8;
        r3.mkdirs();
    L8:
        return this.f25927i;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam.nf
    public String nf() {
        if (this.f25926h != null) goto L8;
        this.f25926h = this.f25923e + File.separator + this.f25921c;
        File r3 = new File(this.f25926h);
        if (r3.exists() == true) goto L8;
        r3.mkdirs();
    L8:
        return this.f25926h;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam.nf
    public void qam(String r3) {
        this.f25923e = r3;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam.nf
    public synchronized void sh() {
        monitor-enter(this);
        Iterator r3 = e().iterator();     // Catch: Throwable -> L12
        Set r4 = null;
    L4:
        if (r3.hasNext() == false) goto L19;
        com.bykv.vk.openvk.qam.qam.qam.qam.qam r5 = (com.bykv.vk.openvk.qam.qam.qam.qam.qam) r3.next();     // Catch: Throwable -> L12
        File[] r6 = r5.b();     // Catch: Throwable -> L12
        if (r6 == null) goto L4;
        if (r6.length < r5.a()) goto L4;
        if (r4 != null) goto L14;
        r4 = c();     // Catch: Throwable -> L12
    L14:
        int r7 = r5.a() - 2;     // Catch: Throwable -> L12
        if (r7 >= 0) goto L17;
        r7 = 0;
    L17:
        d(r5.b(), r7, r4);     // Catch: Throwable -> L12
        goto L4
    L19:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam.nf
    public String qam() {
        if (this.f25924f != null) goto L8;
        this.f25924f = this.f25923e + File.separator + this.f25919a;
        File r3 = new File(this.f25924f);
        if (r3.exists() == true) goto L8;
        r3.mkdirs();
    L8:
        return this.f25924f;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam.nf
    public boolean qam(com.bykv.vk.openvk.qam.qam.qam.lej.lej r3) {
        if (TextUtils.isEmpty(r3.jdl()) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3.xp()) == false) goto L8;
        return false;
    L8:
        return new File(r3.jdl(), r3.xp()).exists();
    }
}
