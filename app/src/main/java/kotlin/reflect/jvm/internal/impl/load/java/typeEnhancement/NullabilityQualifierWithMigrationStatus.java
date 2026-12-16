package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class NullabilityQualifierWithMigrationStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NullabilityQualifier f88334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f88335b;

    public NullabilityQualifierWithMigrationStatus(NullabilityQualifier r3, boolean r4) {
        Intrinsics.h(r3, "qualifier");
        this.f88334a = r3;
        this.f88335b = r4;
    }

    public static /* synthetic */ NullabilityQualifierWithMigrationStatus b(NullabilityQualifierWithMigrationStatus r3, NullabilityQualifier r4, boolean r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.f88334a;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.f88335b;
    L9:
        return r3.a(r4, r5);
    }

    public final NullabilityQualifierWithMigrationStatus a(NullabilityQualifier r3, boolean r4) {
        Intrinsics.h(r3, "qualifier");
        return new NullabilityQualifierWithMigrationStatus(r3, r4);
    }

    public final NullabilityQualifier c() {
        return this.f88334a;
    }

    public final boolean d() {
        return this.f88335b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NullabilityQualifierWithMigrationStatus) == true) goto L8;
        return false;
    L8:
        NullabilityQualifierWithMigrationStatus r6 = (NullabilityQualifierWithMigrationStatus) r5;
        if (this.f88334a == r6.f88334a) goto L12;
        return false;
    L12:
        if (this.f88335b == r6.f88335b) goto L14;
        return false;
    L14:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int r3 = this.f88334a.hashCode() * 31;
        boolean r4 = this.f88335b;
        ?? r5 = r4;
        if (r4 == false) goto L6;
        r5 = 1;
    L6:
        return r3 + r5;
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f88334a + ", isForWarningOnly=" + this.f88335b + ')';
    }

    public /* synthetic */ NullabilityQualifierWithMigrationStatus(NullabilityQualifier r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r4 = false;
    L5:
        this(r3, r4);
    }
}
