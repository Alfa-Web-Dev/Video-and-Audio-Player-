package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class dp0 extends gf1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c24 f3096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PackageManager f3097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f3098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f3099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f3100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f3101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f3102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f3103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f3104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f3105m;

    public dp0(Context r3, c24 r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "traceLogger");
        super(w31.C, 2);
        this.f3095c = r3;
        this.f3096d = r4;
        this.f3097e = r3.getPackageManager();
        this.f3098f = LazyKt.b(new wo0(this));
        this.f3099g = LazyKt.b(new ap0(this));
        this.f3100h = LazyKt.b(yo0.f19237a);
        this.f3101i = LazyKt.b(new cp0(this));
        this.f3102j = LazyKt.b(new bp0(this));
        this.f3103k = LazyKt.b(new xo0(this));
        this.f3104l = LazyKt.b(new vo0(this));
        this.f3105m = LazyKt.b(new zo0(this));
    }

    public static final /* synthetic */ Context a(dp0 r3) {
        return r3.f3095c;
    }

    public final boolean g() {
        return ((Boolean) this.f3098f.getValue()).booleanValue();
    }

    public final boolean i() {
        if (Intrinsics.c(Environment.getExternalStorageState(), "mounted") == true) goto L5;
        return false;
    L5:
        if (Build.VERSION.SDK_INT < 30) goto L7;
        return true;
    L7:
        if (this.f3095c.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // ads_mobile_sdk.gf1
    public final Object w(Continuation r3) {
        this.f3098f.getValue();
        this.f3100h.getValue();
        this.f3099g.getValue();
        this.f3101i.getValue();
        this.f3102j.getValue();
        this.f3103k.getValue();
        this.f3104l.getValue();
        this.f3105m.getValue();
        return new u21(Unit.f86163a);
    }

    public static final ResolveInfo a(dp0 r3, PackageManager r4) {
        r3.getClass();
        return r4.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.android.gms.ads")), 65536);
    }

    public final boolean a(Intent r6) {
        PackageManager r3 = this.f3095c.getPackageManager();
        if (r3 != null) goto L5;
    L13:
        return false;
    L5:
        if (Build.VERSION.SDK_INT < 33) goto L9;
        List r7 = xg4.a(r3, r6, wg4.a(0));
        Intrinsics.g(r7, "queryIntentActivities(...)");
        if (r7.isEmpty() == true) goto L13;
        return true;
    L9:
        List<ResolveInfo> r8 = r3.queryIntentActivities(r6, 0);
        Intrinsics.g(r8, "queryIntentActivities(...)");
        if (r8.isEmpty() == true) goto L13;
        return true;
    }
}
