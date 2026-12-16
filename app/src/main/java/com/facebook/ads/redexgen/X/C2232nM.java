package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2232nM {
    public static byte[] A00;
    public static String[] A01;

    public /* synthetic */ C2232nM(AbstractC05801h r3) {
        this();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 46);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {12, 27, 22, 15, 31};
        if (A01[0].length() != 6) goto L5;
        A01[3] = "2seAYkeJuAtgm3YdolZcxfqfJEip2P9i";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"X6iKGO", "n1663jUEZ04NyjQefcVQngF0Ob3hl8Rp", "Hr7PNgYsonyIEiesPe0H0pY5f28sZsym", "EquNJ3fMIukET0WWVYWmlmL8mVBIg8TB", "9XOH4rvxrJMeZUJVoNuz92iI7LLv2Fha", "V771bSPGltSNqndo2D7BbAlD02Ozj", "0PsiwSnPCEmbhFHYllgT9XmoEJDjq4Md", "LkjwEGgp5KSgPmsnmzhe0sINYIzqe1QT"};
        A01();
    }

    public C2232nM() {
    }

    @JvmStatic
    public final EnumC2230nK A02(String r4) {
        C1g.A09(r4, A00(0, 5, 84));
        Iterator<EnumC2230nK> r3 = EnumC2230nK.A02().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        EnumC2230nK r5 = r3.next();
        if (C1g.A0C(r5.A05(), r4) == false) goto L4;
    L8:
        return r5;
    L9:
        r5 = null;
        goto L8
    }
}
