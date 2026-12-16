package ads_mobile_sdk;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xk3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ boolean f18452c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f18453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f18454b;

    static {
    }

    public xk3(int r3, int r4) {
        this.f18453a = tf0.c(r3);
        this.f18454b = tf0.c(r4);
    }

    public final void a(n03 r3) {
        if (f18452c == true) goto L8;
        if (r3 != null) goto L8;
        throw new AssertionError("Codegen error? Null provider");
    L8:
        this.f18454b.add(r3);
    }

    public final void b(n03 r3) {
        if (f18452c == true) goto L8;
        if (r3 != null) goto L8;
        throw new AssertionError("Codegen error? Null provider");
    L8:
        this.f18453a.add(r3);
    }

    public final yk3 a() {
        boolean r3 = f18452c;
        if (r3 == false) goto L5;
    L9:
        if (r3 == true) goto L16;
        if (tf0.b(this.f18454b) == false) goto L16;
        throw new AssertionError("Codegen error?  Duplicates in the provider list");
    L16:
        return new yk3(this.f18453a, this.f18454b);
    L5:
        if (tf0.b(this.f18453a) == false) goto L9;
        throw new AssertionError("Codegen error?  Duplicates in the provider list");
    }
}
