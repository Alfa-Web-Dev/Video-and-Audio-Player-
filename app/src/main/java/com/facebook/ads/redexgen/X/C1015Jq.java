package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1015Jq {
    public static String[] A02;
    public final float A00;
    public final int A01;

    static {
        A02 = new String[]{"Z83feij0dqMnv8l7XVl89aIhxyjz", "u8oh5uJfkP1OwakAOof1LwNo5boOClU", "yXozUpcQSMZIiSk", "KDBXb1XZqcaJTTSqYOkhwvDinfxffYTe", "mkhK4sIrnjp7QVSkZvM93FeO7cTO4tKz", "lbvSelyJg1emT4Vf", "4BaNyIdTI0W5D7I7l9kcM7idxPZMoGd", "mQ3aCX9m3A7eHUDrTuGXcWx8NfMzZPc6"};
    }

    public C1015Jq(int r3, float r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        C1015Jq r8 = (C1015Jq) r7;
        int r4 = this.A01;
        int r3 = r8.A01;
        String[] r5 = A02;
        String r6 = r5[0];
        String r9 = r5[6];
        if (r6.length() == r9.length()) goto L19;
        A02[1] = "VrTg1rXCt8VyxQCfbgp8i";
        if (r4 == r3) goto L15;
    L17:
        return false;
    L15:
        if (Float.compare(r8.A00, this.A00) != 0) goto L17;
        return true;
    L19:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A01;
        return (((17 * 31) + result) * 31) + Float.floatToIntBits(this.A00);
    }
}
