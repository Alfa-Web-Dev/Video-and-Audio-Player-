package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class V5 {
    public static String[] A02;
    public final int A00;
    public final boolean A01;

    static {
        A02 = new String[]{"3w8FpJHfG5VCPL4lCfeqzRlqAZg4JhQj", "Hyno1ay3QDA4thXokg9Ggl8fWq9qkc4d", "c", "4VlPX45rTrjyjcQtg0Sx", "KkmgHCYR4SpvzW7ANR4U0mX7C8gQJSJj", "LZslS6ZuTmiIftPf41j2O640G1", "YTxD4yXEiCsmftHzv65B5Apo4hHJHAEv", "DQLq6A"};
    }

    public V5(int r3, boolean r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 == null) goto L13;
        Class<?> r3 = getClass();
        if (A02[5].length() != 26) goto L10;
        A02[7] = "Fa8XPVWn4aOhLXlkKVneAHaYs";
        if (r3 != r7.getClass()) goto L13;
        V5 r8 = (V5) r7;
        if (this.A00 == r8.A00) goto L17;
    L19:
        return false;
    L17:
        if (this.A01 != r8.A01) goto L19;
        return true;
    L10:
        throw new RuntimeException();
    L13:
        return false;
    }

    public final int hashCode() {
        return (this.A00 * 31) + (this.A01 ? 1 : 0);
    }
}
