package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.tracker.network.c0;
import com.mbridge.msdk.tracker.network.q;
import cz.msebera.android.httpclient.client.cache.HeaderConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static com.mbridge.msdk.tracker.network.b.a a(q r20) {
        long r3 = System.currentTimeMillis();
        Map<String, String> r4 = r20.f57075c;
        if (r4 != null) goto L5;
        return null;
    L5:
        String r5 = r4.get("Date");
        if (r5 == null) goto L8;
        long r8 = b(r5);
    L9:
        String r6 = r4.get("Cache-Control");
        int r10 = 0;
        if (r6 == null) goto L37;
        String[] r7 = r6.split(",", 0);
        boolean r11 = false;
        long r12 = 0;
        long r14 = 0;
    L13:
        if (r10 >= r7.length) goto L36;
        String r9 = r7[r10].trim();
        if (r9.equals(HeaderConstants.CACHE_CONTROL_NO_CACHE) == true) goto L35;
        if (r9.equals(HeaderConstants.CACHE_CONTROL_NO_STORE) == true) goto L35;
        if (r9.startsWith("max-age=") == false) goto L25;
        r12 = Long.parseLong(r9.substring(8));     // Catch: Exception -> L62
    L34:
        r10 = r10 + 1;
        goto L13
    L25:
        if (r9.startsWith("stale-while-revalidate=") == false) goto L30;
        r14 = Long.parseLong(r9.substring(23));     // Catch: Exception -> L62
        goto L34
    L30:
        if (r9.equals(HeaderConstants.CACHE_CONTROL_MUST_REVALIDATE) == false) goto L32;
    L33:
        r11 = true;
        goto L34
    L32:
        if (r9.equals(HeaderConstants.CACHE_CONTROL_PROXY_REVALIDATE) == false) goto L34;
    L35:
        return null;
    L36:
        long r18 = 0;
        r10 = 1;
    L38:
        String r13 = r4.get("Expires");
        if (r13 == null) goto L41;
        long r15 = b(r13);
    L42:
        String r16 = r4.get("Last-Modified");
        if (r16 == null) goto L46;
        long r17 = b(r16);
    L47:
        String r19 = r4.get("ETag");
        if (r10 == 0) goto L54;
        long r110 = r3 + (r12 * 1000);
        if (r11 == false) goto L52;
        long r21 = r110;
    L60:
        com.mbridge.msdk.tracker.network.b.a r22 = new com.mbridge.msdk.tracker.network.b.a();
        r22.f57010a = r20.f57074b;
        r22.f57011b = r19;
        r22.f57015f = r110;
        r22.f57014e = r21;
        r22.f57012c = r8;
        r22.f57013d = r17;
        r22.f57016g = r4;
        r22.f57017h = r20.f57076d;
        return r22;
    L52:
        r21 = r110 + (r14 * 1000);
        goto L60
    L54:
        if (r8 > r18) goto L56;
    L59:
        r21 = r18;
    L58:
        r110 = r21;
        goto L60
    L56:
        if (r15 < r8) goto L59;
        r21 = r3 + (r15 - r8);
        goto L58
    L46:
        r17 = r18;
        goto L47
    L41:
        r15 = r18;
        goto L42
    L37:
        r18 = 0;
        r11 = false;
        r12 = 0;
        r14 = 0;
        goto L38
    L8:
        r8 = 0;
        goto L9
    }

    public static long b(String r5) {
        Date r3 = a("EEE, dd MMM yyyy HH:mm:ss zzz").parse(r5);     // Catch: ParseException -> L7
        if (r3 == null) goto L9;
        return r3.getTime();
    L9:
        return 0;
    L7:
        e = move-exception;
        if ("0".equals(r5) == false) goto L13;
    L16:
        c0.d("Unable to parse dateStr: %s, falling back to 0", new Object[]{r5});
    L17:
        return 0;
    L13:
        if ("-1".equals(r5) == true) goto L16;
        c0.a(e, "Unable to parse dateStr: %s, falling back to 0", new Object[]{r5});
        goto L17
    }

    static String a(long r3) {
        return a("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(r3));
    }

    private static SimpleDateFormat a(String r3) {
        SimpleDateFormat r4 = new SimpleDateFormat(r3, Locale.US);
        r4.setTimeZone(TimeZone.getTimeZone("GMT"));
        return r4;
    }

    public static String a(Map<String, String> r6, String r7) {
        if (r6 == null) goto L16;
        String r8 = r6.get("Content-Type");
        if (r8 == null) goto L16;
        String[] r9 = r8.split(";", 0);
        int r3 = 1;
    L8:
        if (r3 >= r9.length) goto L16;
        String[] r4 = r9[r3].trim().split("=", 0);
        if (r4.length != 2) goto L15;
        if (r4[0].equals("charset") == false) goto L15;
        return r4[1];
    L15:
        r3 = r3 + 1;
    L16:
        return r7;
    }

    public static String a(Map<String, String> r3) {
        return a(r3, "ISO-8859-1");
    }

    static List<com.mbridge.msdk.tracker.network.g> a(List<com.mbridge.msdk.tracker.network.g> r4, com.mbridge.msdk.tracker.network.b.a r5) {
        TreeSet r3 = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (r4.isEmpty() == true) goto L8;
        Iterator<com.mbridge.msdk.tracker.network.g> r6 = r4.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        r3.add(r6.next().a());
    L8:
        ArrayList r7 = new ArrayList(r4);
        List<com.mbridge.msdk.tracker.network.g> r8 = r5.f57017h;
        if (r8 == null) goto L19;
        if (r8.isEmpty() == true) goto L26;
        Iterator<com.mbridge.msdk.tracker.network.g> r9 = r5.f57017h.iterator();
    L14:
        if (r9.hasNext() == false) goto L26;
        com.mbridge.msdk.tracker.network.g r10 = r9.next();
        if (r3.contains(r10.a()) == true) goto L14;
        r7.add(r10);
    L26:
        return r7;
    L19:
        if (r5.f57016g.isEmpty() == true) goto L26;
        Iterator<Map.Entry<String, String>> r11 = r5.f57016g.entrySet().iterator();
    L22:
        if (r11.hasNext() == false) goto L26;
        Map.Entry<String, String> r12 = r11.next();
        if (r3.contains(r12.getKey()) == true) goto L22;
        r7.add(new com.mbridge.msdk.tracker.network.g(r12.getKey(), r12.getValue()));
        goto L22
    }

    static Map<String, String> a(com.mbridge.msdk.tracker.network.b.a r5) {
        if (r5 == null) goto L4;
        HashMap r3 = new HashMap();
        String r4 = r5.f57011b;
        if (r4 == null) goto L8;
        r3.put("If-None-Match", r4);
    L8:
        long r6 = r5.f57013d;
        if (r6 <= 0) goto L11;
        r3.put("If-Modified-Since", a(r6));
    L11:
        return r3;
    L4:
        return Collections.EMPTY_MAP;
    }
}
