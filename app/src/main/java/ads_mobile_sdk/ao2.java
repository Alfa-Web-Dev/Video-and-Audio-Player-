package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ao2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BaseRequest f650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f652d;

    public ao2(int r3, BaseRequest r4, long r5) {
        Intrinsics.h(r4, "adRequest");
        this.f649a = r3;
        this.f650b = r4;
        this.f651c = r5;
    }

    public final int a() {
        return this.f652d;
    }

    public final long b() {
        return this.f651c;
    }

    public final int c() {
        return this.f649a;
    }

    public final boolean d() {
        if (this.f652d >= this.f649a) goto L6;
        return true;
    L6:
        return false;
    }

    public final void e() {
        this.f652d++;
    }

    public final void a(long r3) {
        this.f651c = r3;
    }

    public /* synthetic */ ao2(int r3, BaseRequest r4, long r5, int r6) {
        this(r3, r4, r5);
    }
}
