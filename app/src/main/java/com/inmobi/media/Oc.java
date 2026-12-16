package com.inmobi.media;

import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Oc {
    public static final String a(String r15, Mc r16, Map r17) {
        Intrinsics.h(r15, "<this>");
        Intrinsics.h(r16, "nativeBeaconModel");
        Intrinsics.h(r17, "extraMacros");
        String r9 = StringsKt.U(StringsKt.U(StringsKt.U(r15, "$TS", String.valueOf(System.currentTimeMillis()), false, 4, null), "$LTS", String.valueOf(r16.f47064a.f48016g), false, 4, null), "$STS", String.valueOf(r16.f47064a.f48013d), false, 4, null);
        SecureRandom r3 = new SecureRandom();
        StringBuilder r4 = new StringBuilder();
        int r5 = 0;
    L4:
        if (r5 != 0) goto L6;
        r5 = (r3.nextInt() & Integer.MAX_VALUE) % 10;
        goto L4
    L6:
        r4.append(r5);
        int r6 = 1;
    L8:
        if (r6 >= 8) goto L10;
        r4.append((r3.nextInt() & Integer.MAX_VALUE) % 10);
        r6 = r6 + 1;
        goto L8
    L10:
        String r11 = r4.toString();
        Intrinsics.g(r11, "toString(...)");
        String r7 = StringsKt.U(r9, "[CACHEBUSTING]", r11, false, 4, null);
        String r8 = r16.f47065b;
        if (r8 == null) goto L13;
        r7 = StringsKt.U(r7, "[UNIVERSALADID]", r8, false, 4, null);
    L13:
        String r10 = r7;
        String r12 = r16.f47066c;
        if (r12 == null) goto L16;
        r10 = StringsKt.U(r10, "[ADSERVINGID]", r12, false, 4, null);
    L16:
        String r13 = r10;
        String r14 = r16.f47067d;
        if (r14 == null) goto L19;
        r13 = StringsKt.U(r13, "[ASSETURI]", r14, false, 4, null);
    L19:
        int r18 = r16.f47068e;
        StringCompanionObject r19 = StringCompanionObject.f86636a;
        Locale r20 = Locale.US;
        TimeUnit r21 = TimeUnit.MILLISECONDS;
        long r22 = r18;
        String r23 = String.format(r20, "%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(r21.toHours(r22)), Long.valueOf(r21.toMinutes(r22) - TimeUnit.HOURS.toMinutes(r21.toHours(r22))), Long.valueOf(r21.toSeconds(r22) - TimeUnit.MINUTES.toSeconds(r21.toMinutes(r22))), Long.valueOf(r22 - (r21.toSeconds(r22) * ((long) 1000)))}, 4));
        Intrinsics.g(r23, "format(...)");
        String r24 = StringsKt.U(r13, "[CONTENTPLAYHEAD]", r23, false, 4, null);
        Iterator r25 = r17.entrySet().iterator();
        String r26 = r24;
    L21:
        if (r25.hasNext() == false) goto L23;
        Map.Entry r27 = (Map.Entry) r25.next();
        r26 = StringsKt.U(r26, (String) r27.getKey(), (String) r27.getValue(), false, 4, null);
        goto L21
    L23:
        return r26;
    }
}
