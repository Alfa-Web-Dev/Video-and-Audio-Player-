package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaNullabilityAnnotationsStatus {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f87919d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final JavaNullabilityAnnotationsStatus f87920e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReportLevel f87921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KotlinVersion f87922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReportLevel f87923c;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final JavaNullabilityAnnotationsStatus a() {
            return JavaNullabilityAnnotationsStatus.a();
        }

        private Companion() {
        }
    }

    static {
        f87919d = new Companion(null);
        KotlinVersion r4 = null;
        ReportLevel r5 = null;
        f87920e = new JavaNullabilityAnnotationsStatus(ReportLevel.f87992e, r4, r5, 6, null);
    }

    public JavaNullabilityAnnotationsStatus(ReportLevel r3, KotlinVersion r4, ReportLevel r5) {
        Intrinsics.h(r3, "reportLevelBefore");
        Intrinsics.h(r5, "reportLevelAfter");
        this.f87921a = r3;
        this.f87922b = r4;
        this.f87923c = r5;
    }

    public static final /* synthetic */ JavaNullabilityAnnotationsStatus a() {
        return f87920e;
    }

    public final ReportLevel b() {
        return this.f87923c;
    }

    public final ReportLevel c() {
        return this.f87921a;
    }

    public final KotlinVersion d() {
        return this.f87922b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof JavaNullabilityAnnotationsStatus) == true) goto L8;
        return false;
    L8:
        JavaNullabilityAnnotationsStatus r6 = (JavaNullabilityAnnotationsStatus) r5;
        if (this.f87921a == r6.f87921a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f87922b, r6.f87922b) == true) goto L15;
        return false;
    L15:
        if (this.f87923c == r6.f87923c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r3 = this.f87921a.hashCode() * 31;
        KotlinVersion r4 = this.f87922b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return ((r3 + r5) * 31) + this.f87923c.hashCode();
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f87921a + ", sinceVersion=" + this.f87922b + ", reportLevelAfter=" + this.f87923c + ')';
    }

    public /* synthetic */ JavaNullabilityAnnotationsStatus(ReportLevel r3, KotlinVersion r4, ReportLevel r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = new KotlinVersion(1, 0);
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = r3;
    L8:
        this(r3, r4, r5);
    }
}
