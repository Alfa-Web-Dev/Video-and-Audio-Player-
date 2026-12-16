package com.facebook.ads.redexgen.X;

import com.google.common.base.ElementTypesAreNonnullByDefault;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class A5 extends AbstractC1329Wn {
    public static int A00(@CheckForNull Object... objects) {
        return Arrays.hashCode(objects);
    }

    public static boolean A01(@CheckForNull Object a3, @CheckForNull Object b3) {
        if (a3 == b3) goto L6;
        if (a3 != null) goto L5;
    L8:
        return false;
    L5:
        if (a3.equals(b3) == false) goto L8;
    L6:
        return true;
    }
}
