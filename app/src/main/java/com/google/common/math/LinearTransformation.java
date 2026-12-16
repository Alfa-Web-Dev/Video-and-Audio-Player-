package com.google.common.math;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public abstract class LinearTransformation {

    /* JADX INFO: renamed from: com.google.common.math.LinearTransformation$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class LinearTransformationBuilder {
    }

    private static final class NaNLinearTransformation extends LinearTransformation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final NaNLinearTransformation f37690a = null;

        static {
            f37690a = new NaNLinearTransformation();
        }

        private NaNLinearTransformation() {
        }

        public String toString() {
            return "NaN";
        }
    }

    private static final class RegularLinearTransformation extends LinearTransformation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double f37691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final double f37692b;

        public String toString() {
            return String.format("y = %g * x + %g", new Object[]{Double.valueOf(this.f37691a), Double.valueOf(this.f37692b)});
        }
    }

    private static final class VerticalLinearTransformation extends LinearTransformation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double f37693a;

        public String toString() {
            return String.format("x = %g", new Object[]{Double.valueOf(this.f37693a)});
        }
    }

    public LinearTransformation() {
    }
}
