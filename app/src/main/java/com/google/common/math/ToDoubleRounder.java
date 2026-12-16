package com.google.common.math;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.lang.Comparable;
import java.lang.Number;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
abstract class ToDoubleRounder<X extends Number & Comparable<X>> {

    /* JADX INFO: renamed from: com.google.common.math.ToDoubleRounder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37713a = null;

        static {
            int[] r3 = new int[RoundingMode.values().length];
            f37713a = r3;
            r3[RoundingMode.DOWN.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L20:
            f37713a[RoundingMode.HALF_EVEN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L24:
            f37713a[RoundingMode.HALF_DOWN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L34:
            f37713a[RoundingMode.HALF_UP.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L22:
            f37713a[RoundingMode.FLOOR.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L26:
            f37713a[RoundingMode.CEILING.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L28:
            f37713a[RoundingMode.UP.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L30:
            f37713a[RoundingMode.UNNECESSARY.ordinal()] = 8;     // Catch: NoSuchFieldError -> L19
            return;
        }
    }

    ToDoubleRounder() {
    }
}
