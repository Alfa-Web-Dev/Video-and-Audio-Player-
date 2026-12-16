package ads_mobile_sdk;

import android.util.Base64;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class rw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qw f14035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dy f14036c;

    public rw(String r3, qw r4, dy r5) {
        Intrinsics.h(r3, "rawData");
        Intrinsics.h(r4, "chromeVariations");
        this.f14034a = r3;
        this.f14035b = r4;
        this.f14036c = r5;
    }

    public final String a() {
        dy r3 = this.f14036c;
        if (r3 != null) goto L5;
        return null;
    L5:
        return Base64.encodeToString(r3.c(), 10);
    }

    public final qw b() {
        return this.f14035b;
    }

    public final dy c() {
        return this.f14036c;
    }
}
