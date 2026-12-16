package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class Jsr305Settings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReportLevel f87931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReportLevel f87932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f87933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f87934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f87935e;

    public Jsr305Settings(ReportLevel r3, ReportLevel r4, Map r5) {
        Intrinsics.h(r3, "globalLevel");
        Intrinsics.h(r5, "userDefinedLevelForSpecificAnnotation");
        this.f87931a = r3;
        this.f87932b = r4;
        this.f87933c = r5;
        this.f87934d = LazyKt.b(new Jsr305Settings$description$2(this));
        ReportLevel r6 = ReportLevel.f87990c;
        if (r3 != r6) goto L8;
        if (r4 != r6) goto L8;
        if (r5.isEmpty() == false) goto L8;
        boolean r7 = true;
    L9:
        this.f87935e = r7;
        return;
    L8:
        r7 = false;
        goto L9
    }

    public final ReportLevel a() {
        return this.f87931a;
    }

    public final ReportLevel b() {
        return this.f87932b;
    }

    public final Map c() {
        return this.f87933c;
    }

    public final boolean d() {
        return this.f87935e;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Jsr305Settings) == true) goto L8;
        return false;
    L8:
        Jsr305Settings r6 = (Jsr305Settings) r5;
        if (this.f87931a == r6.f87931a) goto L12;
        return false;
    L12:
        if (this.f87932b == r6.f87932b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f87933c, r6.f87933c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r3 = this.f87931a.hashCode() * 31;
        ReportLevel r4 = this.f87932b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return ((r3 + r5) * 31) + this.f87933c.hashCode();
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f87931a + ", migrationLevel=" + this.f87932b + ", userDefinedLevelForSpecificAnnotation=" + this.f87933c + ')';
    }

    public /* synthetic */ Jsr305Settings(ReportLevel r3, ReportLevel r4, Map r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = MapsKt.j();
    L8:
        this(r3, r4, r5);
    }
}
