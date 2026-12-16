package com.google.common.math;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public class BigDecimalMath {

    private static class BigDecimalToDoubleRounder extends ToDoubleRounder<BigDecimal> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final BigDecimalToDoubleRounder f37675a = null;

        static {
            f37675a = new BigDecimalToDoubleRounder();
        }

        private BigDecimalToDoubleRounder() {
        }
    }
}
