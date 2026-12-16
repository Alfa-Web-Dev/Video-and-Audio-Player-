package com.google.common.math;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import org.jaudiotagger.tag.mp4.atom.Mp4MeanBox;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class Stats implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f37708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f37709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f37710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f37711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f37712e;

    public long d() {
        return this.f37708a;
    }

    public boolean equals(Object r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (Stats.class == r6.getClass()) goto L8;
        return false;
    L8:
        Stats r7 = (Stats) r6;
        if (this.f37708a == r7.f37708a) goto L11;
    L20:
        return false;
    L11:
        if (Double.doubleToLongBits(this.f37709b) != Double.doubleToLongBits(r7.f37709b)) goto L20;
        if (Double.doubleToLongBits(this.f37710c) != Double.doubleToLongBits(r7.f37710c)) goto L20;
        if (Double.doubleToLongBits(this.f37711d) != Double.doubleToLongBits(r7.f37711d)) goto L20;
        if (Double.doubleToLongBits(this.f37712e) != Double.doubleToLongBits(r7.f37712e)) goto L20;
        return true;
    }

    public double g() {
        return Math.sqrt(h());
    }

    public double h() {
        if (this.f37708a <= 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.z(r3);
        if (Double.isNaN(this.f37710c) == false) goto L11;
        return Double.NaN;
    L11:
        if (this.f37708a != 1) goto L15;
        return 0.0d;
    L15:
        return DoubleUtils.a(this.f37710c) / d();
    L5:
        r3 = false;
        goto L6
    }

    public int hashCode() {
        return Objects.b(new Object[]{Long.valueOf(this.f37708a), Double.valueOf(this.f37709b), Double.valueOf(this.f37710c), Double.valueOf(this.f37711d), Double.valueOf(this.f37712e)});
    }

    public String toString() {
        if (d() <= 0) goto L7;
        return MoreObjects.c(this).c("count", this.f37708a).a(Mp4MeanBox.IDENTIFIER, this.f37709b).a("populationStandardDeviation", g()).a("min", this.f37711d).a("max", this.f37712e).toString();
    L7:
        return MoreObjects.c(this).c("count", this.f37708a).toString();
    }
}
