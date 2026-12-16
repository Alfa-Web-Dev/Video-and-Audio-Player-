package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaDefaultQualifiers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NullabilityQualifierWithMigrationStatus f87903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection f87904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f87905c;

    public JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus r3, Collection r4, boolean r5) {
        Intrinsics.h(r3, "nullabilityQualifier");
        Intrinsics.h(r4, "qualifierApplicabilityTypes");
        this.f87903a = r3;
        this.f87904b = r4;
        this.f87905c = r5;
    }

    public static /* synthetic */ JavaDefaultQualifiers b(JavaDefaultQualifiers r3, NullabilityQualifierWithMigrationStatus r4, Collection r5, boolean r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.f87903a;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.f87904b;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = r3.f87905c;
    L12:
        return r3.a(r4, r5, r6);
    }

    public final JavaDefaultQualifiers a(NullabilityQualifierWithMigrationStatus r3, Collection r4, boolean r5) {
        Intrinsics.h(r3, "nullabilityQualifier");
        Intrinsics.h(r4, "qualifierApplicabilityTypes");
        return new JavaDefaultQualifiers(r3, r4, r5);
    }

    public final boolean c() {
        return this.f87905c;
    }

    public final NullabilityQualifierWithMigrationStatus d() {
        return this.f87903a;
    }

    public final Collection e() {
        return this.f87904b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof JavaDefaultQualifiers) == true) goto L8;
        return false;
    L8:
        JavaDefaultQualifiers r6 = (JavaDefaultQualifiers) r5;
        if (Intrinsics.c(this.f87903a, r6.f87903a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f87904b, r6.f87904b) == true) goto L15;
        return false;
    L15:
        if (this.f87905c == r6.f87905c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int r3 = ((this.f87903a.hashCode() * 31) + this.f87904b.hashCode()) * 31;
        boolean r4 = this.f87905c;
        ?? r5 = r4;
        if (r4 == false) goto L6;
        r5 = 1;
    L6:
        return r3 + r5;
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f87903a + ", qualifierApplicabilityTypes=" + this.f87904b + ", definitelyNotNull=" + this.f87905c + ')';
    }

    public /* synthetic */ JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus r3, Collection r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) != 0) goto L5;
    L8:
        this(r3, r4, r5);
        return;
    L5:
        if (r3.c() != NullabilityQualifier.f88332c) goto L7;
        r5 = true;
        goto L8
    L7:
        r5 = false;
        goto L8
    }
}
