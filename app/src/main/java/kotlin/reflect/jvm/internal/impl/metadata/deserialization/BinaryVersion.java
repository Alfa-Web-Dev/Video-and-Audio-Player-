package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class BinaryVersion {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f89123f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f89124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f89126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f89127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f89128e;

    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f89123f = new Companion(null);
    }

    public BinaryVersion(int... r4) {
        Intrinsics.h(r4, "numbers");
        this.f89124a = r4;
        Integer r3 = ArraysKt.l0(r4, 0);
        int r5 = -1;
        if (r3 == null) goto L5;
        int r6 = r3.intValue();
    L6:
        this.f89125b = r6;
        Integer r7 = ArraysKt.l0(r4, 1);
        if (r7 == null) goto L9;
        int r8 = r7.intValue();
    L10:
        this.f89126c = r8;
        Integer r9 = ArraysKt.l0(r4, 2);
        if (r9 == null) goto L13;
        r5 = r9.intValue();
    L13:
        this.f89127d = r5;
        if (r4.length > 3) goto L16;
        List r10 = CollectionsKt.n();
    L21:
        this.f89128e = r10;
        return;
    L16:
        if (r4.length > 1024) goto L19;
        r10 = CollectionsKt.j1(ArraysKt.g(r4).subList(3, r4.length));
        goto L21
    L19:
        throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + r4.length + '.');
    L9:
        r8 = -1;
        goto L10
    L5:
        r6 = -1;
        goto L6
    }

    public final int a() {
        return this.f89125b;
    }

    public final int b() {
        return this.f89126c;
    }

    public final boolean c(int r4, int r5, int r6) {
        int r3 = this.f89125b;
        if (r3 <= r4) goto L6;
        return true;
    L6:
        if (r3 >= r4) goto L8;
        return false;
    L8:
        int r7 = this.f89126c;
        if (r7 <= r5) goto L11;
        return true;
    L11:
        if (r7 >= r5) goto L14;
        return false;
    L14:
        if (this.f89127d < r6) goto L16;
        return true;
    L16:
        return false;
    }

    public final boolean d(BinaryVersion r3) {
        Intrinsics.h(r3, "version");
        return c(r3.f89125b, r3.f89126c, r3.f89127d);
    }

    public final boolean e(int r4, int r5, int r6) {
        int r3 = this.f89125b;
        if (r3 >= r4) goto L6;
        return true;
    L6:
        if (r3 <= r4) goto L8;
        return false;
    L8:
        int r7 = this.f89126c;
        if (r7 >= r5) goto L11;
        return true;
    L11:
        if (r7 <= r5) goto L14;
        return false;
    L14:
        if (this.f89127d > r6) goto L16;
        return true;
    L16:
        return false;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (Intrinsics.c(getClass(), r3.getClass()) == false) goto L17;
        BinaryVersion r4 = (BinaryVersion) r3;
        if (this.f89125b == r4.f89125b) goto L8;
        return false;
    L8:
        if (this.f89126c == r4.f89126c) goto L10;
        return false;
    L10:
        if (this.f89127d == r4.f89127d) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f89128e, r4.f89128e) == false) goto L21;
        return true;
    L21:
        return false;
    L17:
        return false;
    }

    protected final boolean f(BinaryVersion r5) {
        Intrinsics.h(r5, "ourVersion");
        int r3 = this.f89125b;
        if (r3 != 0) goto L11;
        if (r5.f89125b == 0) goto L7;
    L9:
        return false;
    L7:
        if (this.f89126c != r5.f89126c) goto L9;
        return true;
    L11:
        if (r3 == r5.f89125b) goto L13;
    L15:
        return false;
    L13:
        if (this.f89126c > r5.f89126c) goto L15;
        return true;
    }

    public final int[] g() {
        return this.f89124a;
    }

    public int hashCode() {
        int r3 = this.f89125b;
        int r4 = r3 + ((r3 * 31) + this.f89126c);
        int r5 = r4 + ((r4 * 31) + this.f89127d);
        return r5 + ((r5 * 31) + this.f89128e.hashCode());
    }

    public String toString() {
        int[] r3 = g();
        ArrayList r4 = new ArrayList();
        int r5 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L8;
        int r7 = r3[r6];
        if (r7 == (-1)) goto L8;
        r4.add(Integer.valueOf(r7));
        r6 = r6 + 1;
    L8:
        if (r4.isEmpty() == false) goto L12;
        return "unknown";
    L12:
        return CollectionsKt.B0(r4, ".", null, null, 0, null, null, 62, null);
    }
}
