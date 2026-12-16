package org.chromium.net.internal;

import android.os.Trace;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes7.dex */
public final class zzad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f98567a;

    public zzad(Map r3) {
        this.f98567a = r3;
    }

    public static zzad b(zzaa r11, String r12, String r13, boolean r14) {
        zzd.b("Cronet ResolvedFlags#resolve");
        int[] r15 = c("155.0.8059.16");     // Catch: Throwable -> L82
        HashMap r3 = new HashMap();     // Catch: Throwable -> L82
        Iterator r16 = r11.y().entrySet().iterator();     // Catch: Throwable -> L82
    L5:
        if (r16.hasNext() == false) goto L79;
        Map.Entry r4 = (Map.Entry) r16.next();     // Catch: Throwable -> L82
        Iterator r5 = ((zzw) r4.getValue()).y().iterator();     // Catch: RuntimeException -> L15 Throwable -> L82
    L8:
        zzac r6 = null;
        if (r5.hasNext() == false) goto L74;
        zzu r7 = (zzu) r5.next();     // Catch: RuntimeException -> L15 Throwable -> L82
        if (r14 == true) goto L18;
        if (r7.F() == false) goto L8;
    L18:
        if (r7.H() == false) goto L26;
        String r8 = r7.A();     // Catch: RuntimeException -> L15 Throwable -> L82
        if (r8.equals(r12) == true) goto L26;
        if (r8.endsWith(".") == false) goto L8;
        if (r12.startsWith(r8) == false) goto L8;
    L26:
        if (r7.I() == false) goto L41;
        int[] r9 = c(r7.B());     // Catch: RuntimeException -> L15 Throwable -> L82
        int r10 = 0;
    L28:
        int r17 = r15.length;     // Catch: RuntimeException -> L15 Throwable -> L82
        int r18 = r9.length;     // Catch: RuntimeException -> L15 Throwable -> L82
        if (r10 >= Math.max(r17, r18)) goto L41;
        if (r10 >= r17) goto L32;
        int r19 = r15[r10];     // Catch: RuntimeException -> L15 Throwable -> L82
    L33:
        if (r10 >= r18) goto L35;
        int r20 = r9[r10];     // Catch: RuntimeException -> L15 Throwable -> L82
    L36:
        if (r19 > r20) goto L41;
        if (r19 < r20) goto L8;
        r10 = r10 + 1;     // Catch: RuntimeException -> L15 Throwable -> L82
        goto L28
    L35:
        r20 = 0;
        goto L36
    L32:
        r19 = 0;
    L41:
        int r21 = r7.J();     // Catch: RuntimeException -> L15 Throwable -> L82
        int r22 = r21 - 1;     // Catch: RuntimeException -> L15 Throwable -> L82
        if (r21 == 0) goto L73;
        if (r22 != 0) goto L45;
        r6 = new zzac(r7.G());     // Catch: RuntimeException -> L15 Throwable -> L82
        goto L74
    L45:
        if (r22 != 1) goto L47;
        r6 = new zzac(r7.z());     // Catch: RuntimeException -> L15 Throwable -> L82
        goto L74
    L47:
        if (r22 != 2) goto L49;
        r6 = new zzac(r7.y());     // Catch: RuntimeException -> L15 Throwable -> L82
        goto L74
    L49:
        if (r22 != 3) goto L51;
        r6 = new zzac(r7.C());     // Catch: RuntimeException -> L15 Throwable -> L82
        goto L74
    L51:
        if (r22 != 4) goto L53;
        r6 = new zzac(r7.E());     // Catch: RuntimeException -> L15 Throwable -> L82
        goto L74
    L53:
        if (r22 == 5) goto L74;
        if (r21 == 1) goto L65;
        if (r21 == 2) goto L64;
        if (r21 == 3) goto L63;
        if (r21 == 4) goto L62;
        if (r21 == 5) goto L61;
        String r110 = "VALUE_NOT_SET";
    L67:
        throw new IllegalArgumentException("Flag value uses unknown value type ".concat(r110));     // Catch: RuntimeException -> L15 Throwable -> L82
    L61:
        r110 = "BYTES_VALUE";
        goto L67
    L62:
        r110 = "STRING_VALUE";
        goto L67
    L63:
        r110 = "FLOAT_VALUE";
        goto L67
    L64:
        r110 = "INT_VALUE";
        goto L67
    L65:
        r110 = "BOOL_VALUE";
        goto L67
    L73:
        throw null;     // Catch: RuntimeException -> L15 Throwable -> L82
    L74:
        if (r6 == null) goto L5;
        r3.put((String) r4.getKey(), r6);     // Catch: RuntimeException -> L15 Throwable -> L82
    L15:
        e = move-exception;
        throw new IllegalArgumentException("Unable to resolve HTTP flag `" + ((String) r4.getKey()) + '`', e);     // Catch: Throwable -> L82
    L79:
        zzad r111 = new zzad(r3);     // Catch: Throwable -> L82
        Trace.endSection();
        return r111;
    L82:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L85
    L87:
        throw th;
    L85:
        th = move-exception;
        th.addSuppressed(th);
        goto L87
    }

    private static int[] c(String r5) {
    L7:
        e = move-exception;
        throw new IllegalArgumentException("Unable to parse HTTP flags version string: `" + r5 + '`', e);
    L3:
        if (r5.isEmpty() == true) goto L11;
        StringTokenizer r3 = new StringTokenizer(r5, ".");     // Catch: RuntimeException -> L7
        int r4 = r3.countTokens();     // Catch: RuntimeException -> L7
        int[] r6 = new int[r4];     // Catch: RuntimeException -> L7
        int r7 = 0;
    L5:
        if (r7 >= r4) goto L9;
        r6[r7] = Integer.parseInt(r3.nextToken());     // Catch: RuntimeException -> L7
        r7 = r7 + 1;     // Catch: RuntimeException -> L7
        goto L5
    L9:
        return r6;
    L11:
        throw new IllegalArgumentException("Version string is empty");     // Catch: RuntimeException -> L7
    }

    public final Map a() {
        return Collections.unmodifiableMap(this.f98567a);
    }
}
