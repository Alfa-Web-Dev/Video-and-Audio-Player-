package com.google.common.math;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class PairedStats implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Stats f37705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Stats f37706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f37707c;

    public long d() {
        return this.f37705a.d();
    }

    public boolean equals(Object r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (PairedStats.class == r6.getClass()) goto L8;
        return false;
    L8:
        PairedStats r7 = (PairedStats) r6;
        if (this.f37705a.equals(r7.f37705a) == true) goto L11;
    L16:
        return false;
    L11:
        if (this.f37706b.equals(r7.f37706b) == false) goto L16;
        if (Double.doubleToLongBits(this.f37707c) != Double.doubleToLongBits(r7.f37707c)) goto L16;
        return true;
    }

    public double g() {
        if (d() == 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.z(r3);
        return this.f37707c / d();
    L5:
        r3 = false;
        goto L6
    }

    public int hashCode() {
        return Objects.b(new Object[]{this.f37705a, this.f37706b, Double.valueOf(this.f37707c)});
    }

    public String toString() {
        if (d() <= 0) goto L7;
        return MoreObjects.c(this).d("xStats", this.f37705a).d("yStats", this.f37706b).a("populationCovariance", g()).toString();
    L7:
        return MoreObjects.c(this).d("xStats", this.f37705a).d("yStats", this.f37706b).toString();
    }
}
