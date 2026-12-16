package ads_mobile_sdk;

import java.io.Closeable;
import java.util.Map;
import java.util.TreeMap;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes.dex */
public final class wa1 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f17502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sa3 f17503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Deferred f17504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f17505f;

    public wa1(int r3, String r4, TreeMap r5, sa3 r6, Deferred r7, String r8) {
        this.f17500a = r3;
        this.f17501b = r4;
        this.f17502c = r5;
        this.f17503d = r6;
        this.f17504e = r7;
        this.f17505f = r8;
    }

    public final sa3 a() {
        return this.f17503d;
    }

    public final Deferred b() {
        return this.f17504e;
    }

    public final int c() {
        return this.f17500a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final Map d() {
        return this.f17502c;
    }

    public final String e() {
        return this.f17501b;
    }

    public final String f() {
        return this.f17505f;
    }

    public final boolean g() {
        int r3 = this.f17500a;
        if (200 <= r3) goto L5;
        return false;
    L5:
        if (r3 >= 300) goto L10;
        return true;
    L10:
        return false;
    }

    public /* synthetic */ wa1(int r3, String r4, TreeMap r5, sa3 r6, Deferred r7, String r8, int r9) {
        this(r3, r4, r5, r6, r7, r8);
    }
}
