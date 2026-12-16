package com.facebook.ads.redexgen.X;

import java.util.Iterator;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1395Zf {
    public static String[] A00;

    static {
        A00 = new String[]{"OYqwHlihVMxQOTlDB2wo5cgOdPrlMGlW", "T1eh4CMZduYba8apMuSOXCCbquKH", "0tuUhf3hQpyWioPakUTqf6tXEL8R9lZP", "1BWgCT1HIg0IUvJJfiG6SDytJXNyG8Jb", "7wbNHwTc8I", "pZ4jIBnlNxD99qUdgxqwJD6zqbci", "HrHpXYU72KMMy2vFLGWAH9yKZkIU", "YbFtQi0BfJN5RJ9hmknGsnf8ewj5AB"};
    }

    public static boolean A00(@Nullable JSONArray r5, @Nullable JSONArray r6) {
        if (r5 == null) goto L5;
        if (r6 == null) goto L5;
        if (r5.length() == r6.length()) goto L11;
        return false;
    L11:
        int i3 = 0;
    L13:
        if (i3 >= r5.length()) goto L21;
        EnumC1397Zh r3 = EnumC1397Zh.A00(r5, i3);
        if (r3 != EnumC1397Zh.A00(r6, i3)) goto L16;
        if (r3.A06(r5, r6, i3) == false) goto L19;
        i3 = i3 + 1;
        goto L13
    L19:
        return false;
    L16:
        return false;
    L21:
        return true;
    L5:
        if (r5 != r6) goto L7;
        return true;
    L7:
        return false;
    }

    public static /* synthetic */ boolean A01(JSONArray r3, JSONArray r4) {
        return A00(r3, r4);
    }

    public static boolean A02(@Nullable JSONObject r7, @Nullable JSONObject r8) {
        if (r7 == null) goto L5;
        if (r8 == null) goto L5;
        if (r7.length() == r8.length()) goto L11;
        return false;
    L11:
        Iterator<String> r4 = r7.keys();
    L13:
        if (r4.hasNext() == false) goto L27;
        String r3 = r4.next();
        if (r8.has(r3) == false) goto L16;
        EnumC1397Zh r5 = EnumC1397Zh.A01(r7, r3);
        if (r5 != EnumC1397Zh.A01(r8, r3)) goto L19;
        boolean r6 = r5.A08(r7, r8, r3);
        if (A00[3].charAt(17) != 'i') goto L23;
        A00[5] = "m3OiOmRnKxmEGnjBOVE11A4zbLg3";
        if (r6 == true) goto L13;
        return false;
    L23:
        throw new RuntimeException();
    L19:
        return false;
    L16:
        return false;
    L27:
        return true;
    L5:
        if (r7 != r8) goto L7;
        return true;
    L7:
        return false;
    }
}
