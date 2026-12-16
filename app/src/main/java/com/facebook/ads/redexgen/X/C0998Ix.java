package com.facebook.ads.redexgen.X;

import android.os.LocaleList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ix, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0998Ix {
    public static String[] A00;

    static {
        A00 = new String[]{"hShFbF6hG8ImEQ5DPZXC5XKuAhXIyncp", "I9sWkjvuMvTn2BSk1VupPxOE7tMJXDC3", "jvZ9kukavm9gISJAjesuIogrSe6UW7oe", "vvj60rUZ6GMsuV00tIvS0u9RB0u54Eat", "iuiVPPk2Xt0lcR5ydaMA5UH5HtWds2d8", "OkjMxBPJ4PHrPwFKwYEPmckln", "EpcXZq8SAgK8DFNaEWMdNLYJU3OqJ7Kz", "ICVT4efp2CZPZFo06BMbdapAf"};
    }

    public static String A00() {
        LocaleList r4 = LocaleList.getAdjustedDefault();
        if (r4.size() > 0) goto L5;
        return null;
    L5:
        if (A00[1].charAt(4) == 'X') goto L10;
        A00[5] = "kA8nO2oBTIQWJ09RhSoy1DRlK";
        return r4.get(0).toLanguageTag();
    L10:
        throw new RuntimeException();
    }
}
