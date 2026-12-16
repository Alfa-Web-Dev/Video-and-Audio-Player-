package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class il2 extends wv3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f7156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final yc1 f7158f;

    public il2(Context r3, int r4, yc1 r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r5, "initializationConfigWrapper");
        this.f7156d = r3;
        this.f7157e = r4;
        this.f7158f = r5;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.L;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r13) {
        String r3 = this.f7156d.getPackageName();
        Intrinsics.g(r3, "getPackageName(...)");
        String r4 = this.f7156d.getPackageManager().getPackageInfo(this.f7156d.getPackageName(), 128).versionName;
        Integer r5 = Boxing.e(this.f7157e);
        String r6 = this.f7156d.getPackageManager().getApplicationLabel(this.f7156d.getApplicationInfo()).toString();
        String r7 = null;
    L30:
        String r8 = null;
    L26:
    L8:
        r8 = null;
        goto L26
    L10:
        if (Build.VERSION.SDK_INT < 30) goto L12;
        r7 = hi4.a(fi4.a(this.f7156d.getPackageManager(), this.f7156d.getApplicationInfo().packageName));     // Catch: Throwable -> L25
    L12:
        String r9 = r7;
        String r10 = this.f7157e + ".android." + this.f7156d.getPackageName();
        r41 r11 = t41.f15105f;
        InitializationConfig r12 = this.f7158f.a();
        String r14 = "";
        if (r12 == null) goto L16;
        String r15 = r12.c();
        if (r15 == null) goto L16;
    L17:
        String r16 = r41.f(r15);
        InitializationConfig r17 = this.f7158f.a();
        if (r17 == null) goto L24;
        String r18 = r17.c();
        if (r18 == null) goto L24;
        r14 = r18;
    L24:
        return new u21(new hl2(r3, r4, r5, r6, r8, r9, r10, r16, r41.m(r14)));
    L16:
        r15 = "";
        goto L17
    L4:
        if (Build.VERSION.SDK_INT < 30) goto L6;
        r8 = gi4.a(fi4.a(this.f7156d.getPackageManager(), this.f7156d.getApplicationInfo().packageName));     // Catch: Throwable -> L8
        goto L26
    L6:
        r8 = this.f7156d.getPackageManager().getInstallerPackageName(this.f7156d.getApplicationInfo().packageName);     // Catch: Throwable -> L8
        goto L26
    }
}
