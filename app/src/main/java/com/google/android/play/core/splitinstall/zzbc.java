package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.splitinstall.internal.zzbr;
import com.google.android.play.core.splitinstall.internal.zzbu;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes4.dex */
final class zzbc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.play.core.splitinstall.internal.zzu f34890c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Intent f34891d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.google.android.play.core.splitinstall.internal.zzaf f34893b;

    static {
        f34890c = new com.google.android.play.core.splitinstall.internal.zzu("SplitInstallService");
        f34891d = new Intent("com.google.android.play.core.splitinstall.BIND_SPLIT_INSTALL_SERVICE").setPackage("com.android.vending");
    }

    zzbc(Context r8, String r9) {
        this.f34892a = r9;
        if (zzbu.a(r8) == false) goto L6;
        this.f34893b = new com.google.android.play.core.splitinstall.internal.zzaf(zzbr.a(r8), f34890c, "SplitInstallService", f34891d, zzak.f34862a, null);
        return;
    }

    static /* bridge */ /* synthetic */ Bundle a() {
        return h();
    }

    static /* bridge */ /* synthetic */ Bundle b(com.google.android.play.core.splitinstall.internal.zzn r3) {
        Bundle r4 = h();
        r4.putParcelableArrayList("event_timestamps", new ArrayList(r3.a()));
        return r4;
    }

    static /* bridge */ /* synthetic */ com.google.android.play.core.splitinstall.internal.zzu d() {
        return f34890c;
    }

    static /* bridge */ /* synthetic */ String e(zzbc r3) {
        return r3.f34892a;
    }

    static /* bridge */ /* synthetic */ ArrayList f(Collection r4) {
        ArrayList r3 = new ArrayList(r4.size());
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = (String) r5.next();
        Bundle r7 = new Bundle();
        r7.putString(IjkMediaMeta.IJKM_KEY_LANGUAGE, r6);
        r3.add(r7);
        goto L4
    L6:
        return r3;
    }

    static /* bridge */ /* synthetic */ ArrayList g(Collection r4) {
        ArrayList r3 = new ArrayList(r4.size());
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = (String) r5.next();
        Bundle r7 = new Bundle();
        r7.putString("module_name", r6);
        r3.add(r7);
        goto L4
    L6:
        return r3;
    }

    private static Bundle h() {
        Bundle r3 = new Bundle();
        r3.putInt("playcore_version_code", 11004);
        return r3;
    }

    private static Task i() {
        f34890c.b("onError(%d)", new Object[]{-14});
        return Tasks.forException(new SplitInstallException(-14));
    }

    public final Task c(Collection r11, Collection r12, com.google.android.play.core.splitinstall.internal.zzn r13) {
        if (this.f34893b == null) goto L5;
        f34890c.d("startInstall(%s,%s)", new Object[]{r11, r12});
        TaskCompletionSource r5 = new TaskCompletionSource();
        this.f34893b.s(new zzal(this, r5, r11, r12, r13, r5), r5);
        return r5.getTask();
    L5:
        return i();
    }
}
