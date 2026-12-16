package com.iab.omid.library.vungle;

import com.iab.omid.library.vungle.utils.g;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f46047a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f46048b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f46049c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f46050d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f46051e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f46052f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f46053g = null;

    static {
        f46047a = Pattern.compile("<(head)( [^>]*)?>", 2);
        f46048b = Pattern.compile("<(head)( [^>]*)?/>", 2);
        f46049c = Pattern.compile("<(body)( [^>]*?)?>", 2);
        f46050d = Pattern.compile("<(body)( [^>]*?)?/>", 2);
        f46051e = Pattern.compile("<(html)( [^>]*?)?>", 2);
        f46052f = Pattern.compile("<(html)( [^>]*?)?/>", 2);
        f46053g = Pattern.compile("<!DOCTYPE [^>]*>", 2);
    }

    private static boolean a(int r5, int[][] r6) {
        if (r6 == null) goto L12;
        int r3 = r6.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L12;
        int[] r7 = r6[r4];
        if (r5 < r7[0]) goto L11;
        if (r5 > r7[1]) goto L11;
        return true;
    L11:
        r4 = r4 + 1;
    L12:
        return false;
    }

    public static String b(String r3, String r4) {
        return a(r4, "<script type=\"text/javascript\">" + r3 + "</script>");
    }

    private static boolean a(String r3, StringBuilder r4, Pattern r5, String r6, int[][] r7) {
        Matcher r8 = r5.matcher(r3);
        int r9 = 0;
    L4:
        if (r8.find(r9) == false) goto L10;
        int r10 = r8.start();
        int r11 = r8.end();
        if (a(r10, r7) == false) goto L7;
        r9 = r11;
        goto L4
    L7:
        r4.append(r3.substring(0, r8.end()));
        r4.append(r6);
        r4.append(r3.substring(r8.end()));
        return true;
    L10:
        return false;
    }

    private static boolean b(String r3, StringBuilder r4, Pattern r5, String r6, int[][] r7) {
        Matcher r8 = r5.matcher(r3);
        int r9 = 0;
    L4:
        if (r8.find(r9) == false) goto L10;
        int r10 = r8.start();
        int r11 = r8.end();
        if (a(r10, r7) == false) goto L7;
        r9 = r11;
        goto L4
    L7:
        r4.append(r3.substring(0, r8.end() - 2));
        r4.append(">");
        r4.append(r6);
        r4.append("</");
        r4.append(r8.group(1));
        r4.append(">");
        r4.append(r3.substring(r8.end()));
        return true;
    L10:
        return false;
    }

    private static int[][] a(String r5) {
        ArrayList r3 = new ArrayList();
        int r4 = r5.length();
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L12;
        int r7 = r5.indexOf("<!--", r6);
        if (r7 < 0) goto L10;
        int r8 = r5.indexOf("-->", r7);
        if (r8 >= 0) goto L8;
        r3.add(new int[]{r7, r4});
        goto L10
    L8:
        r3.add(new int[]{r7, r8});
        r6 = r8 + 3;
    L10:
        r6 = r4;
        goto L3
    L12:
        return (int[][]) r3.toArray((int[][]) Array.newInstance(Integer.TYPE, new int[]{0, 2}));
    }

    public static String a(String r3, String r4) {
        g.a(r3, "HTML is null or empty");
        int[][] r5 = a(r3);
        int r6 = r3.length();
        StringBuilder r7 = new StringBuilder((r4.length() + r6) + 16);
        if (b(r3, r7, f46048b, r4, r5) == false) goto L7;
        return r7.toString();
    L7:
        if (a(r3, r7, f46047a, r4, r5) == false) goto L11;
        return r7.toString();
    L11:
        if (b(r3, r7, f46050d, r4, r5) == false) goto L15;
        return r7.toString();
    L15:
        if (a(r3, r7, f46049c, r4, r5) == false) goto L19;
        return r7.toString();
    L19:
        if (b(r3, r7, f46052f, r4, r5) == false) goto L23;
        return r7.toString();
    L23:
        if (a(r3, r7, f46051e, r4, r5) == false) goto L27;
        return r7.toString();
    L27:
        if (a(r3, r7, f46053g, r4, r5) == false) goto L31;
        return r7.toString();
    L31:
        return d.a(r4, r3);
    }
}
