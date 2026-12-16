package com.facebook.ads.redexgen.X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.annotation.DataClassGenerate;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.13, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
@DataClassGenerate
public final class AnonymousClass13 extends AbstractC1361Xx {
    public static String[] A03;
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;

    public AnonymousClass13() {
        boolean r3 = false;
        boolean r4 = false;
        boolean r5 = false;
        this(r3, r4, r5, 7, null);
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof AnonymousClass13) == true) goto L8;
        return false;
    L8:
        AnonymousClass13 r8 = (AnonymousClass13) r7;
        if (this.A01 == r8.A01) goto L11;
        return false;
    L11:
        boolean r3 = this.A02;
        if (A03[6].charAt(25) == 'Z') goto L21;
        String[] r4 = A03;
        r4[0] = "3erlDpwffmnde94h17kc348P2bKyPKJm";
        r4[4] = "5TM4OlQfSuN0Li1SPWQOeXSvQtkslgQN";
        if (r3 == r8.A02) goto L17;
        return false;
    L17:
        if (this.A00 == r8.A00) goto L19;
        return false;
    L19:
        return true;
    L21:
        throw new RuntimeException();
    }

    public final int hashCode() {
        return (((YE.A00(this.A01) * 31) + YE.A00(this.A02)) * 31) + YE.A00(this.A00);
    }

    public final String toString() {
        return super.toString();
    }

    static {
        A03 = new String[]{"K0nBcaofn3n2yJV0xkMXJZB5JDXuEmEg", "weM3", "7l9aDROvCqwOPStIVfEmWfJvnBZtrD8n", "H43R7OBVjCBEpj4YA5a92czNZscYOyOZ", "6EuZQ8TfgHc9nuA3EdUOxwBiV2NO6EEx", "jobD", "6ZEIZ5JbUAA94mW3gnIRK1yTNeHVtyBo", "8maMVzixHoMLK9EGXaWiN6Kws80"};
    }

    public AnonymousClass13(boolean r3, boolean r4, boolean r5) {
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = r5;
    }

    public /* synthetic */ AnonymousClass13(boolean r3, boolean r4, boolean r5, int r6, AbstractC05801h r7) {
        if ((r6 & 1) == 0) goto L6;
        r3 = false;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r4 = false;
    L9:
        if ((r6 & 4) == 0) goto L11;
        r5 = false;
    L11:
        this(r3, r4, r5);
    }
}
