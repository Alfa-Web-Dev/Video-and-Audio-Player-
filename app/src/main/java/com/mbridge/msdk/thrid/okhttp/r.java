package com.mbridge.msdk.thrid.okhttp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f56764a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<String> f56765a;

        public a() {
            this.f56765a = new ArrayList(20);
        }

        a a(String r5) {
            int r3 = r5.indexOf(":", 1);
            if (r3 == (-1)) goto L7;
            return b(r5.substring(0, r3), r5.substring(r3 + 1));
        L7:
            if (r5.startsWith(":") == false) goto L11;
            return b("", r5.substring(1));
        L11:
            return b("", r5);
        }

        a b(String r3, String r4) {
            this.f56765a.add(r3);
            this.f56765a.add(r4.trim());
            return this;
        }

        public a c(String r3, String r4) {
            r.a(r3);
            r.a(r4, r3);
            b(r3);
            b(r3, r4);
            return this;
        }

        public a b(String r3) {
            int r4 = 0;
        L4:
            if (r4 >= this.f56765a.size()) goto L9;
            if (r3.equalsIgnoreCase(this.f56765a.get(r4)) == false) goto L8;
            this.f56765a.remove(r4);
            this.f56765a.remove(r4);
            r4 = r4 - 2;
        L8:
            r4 = r4 + 2;
            goto L4
        L9:
            return this;
        }

        public a a(String r3, String r4) {
            r.a(r3);
            r.a(r4, r3);
            return b(r3, r4);
        }

        public r a() {
            return new r(this);
        }
    }

    r(a r3) {
        List<String> r4 = r3.f56765a;
        this.f56764a = (String[]) r4.toArray(new String[r4.size()]);
    }

    public String a(int r3) {
        return this.f56764a[r3 * 2];
    }

    @Nullable
    public String b(String r3) {
        return a(this.f56764a, r3);
    }

    public List<String> c(String r5) {
        int r3 = b();
        ArrayList r4 = null;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L10;
        if (r5.equalsIgnoreCase(a(r6)) == false) goto L9;
        if (r4 != null) goto L8;
        r4 = new ArrayList(2);
    L8:
        r4.add(b(r6));
    L9:
        r6 = r6 + 1;
        goto L3
    L10:
        if (r4 == null) goto L14;
        return Collections.unmodifiableList(r4);
    L14:
        return Collections.EMPTY_LIST;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof r) == true) goto L5;
        return false;
    L5:
        if (Arrays.equals(((r) r3).f56764a, this.f56764a) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f56764a);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        int r4 = b();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L6;
        r3.append(a(r5));
        r3.append(": ");
        r3.append(b(r5));
        r3.append("\n");
        r5 = r5 + 1;
        goto L3
    L6:
        return r3.toString();
    }

    public a a() {
        a r3 = new a();
        Collections.addAll(r3.f56765a, this.f56764a);
        return r3;
    }

    public int b() {
        return this.f56764a.length / 2;
    }

    public String b(int r3) {
        return this.f56764a[(r3 * 2) + 1];
    }

    private static String a(String[] r3, String r4) {
        int r5 = r3.length - 2;
    L3:
        if (r5 < 0) goto L9;
        if (r4.equalsIgnoreCase(r3[r5]) == true) goto L7;
        r5 = r5 - 2;
        goto L3
    L7:
        return r3[r5 + 1];
    L9:
        return null;
    }

    static void a(String r4) {
        if (r4 == null) goto L18;
        if (r4.isEmpty() == true) goto L16;
        int r3 = r4.length();
        int r5 = 0;
    L6:
        if (r5 >= r3) goto L14;
        char r6 = r4.charAt(r5);
        if (r6 <= ' ') goto L13;
        if (r6 >= 127) goto L13;
        r5 = r5 + 1;
    L13:
        throw new IllegalArgumentException(com.mbridge.msdk.thrid.okhttp.internal.c.a("Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(r6), Integer.valueOf(r5), r4}));
    L14:
        return;
    L16:
        throw new IllegalArgumentException("name is empty");
    L18:
        throw new NullPointerException("name == null");
    }

    static void a(String r4, String r5) {
        if (r4 == null) goto L16;
        int r3 = r4.length();
        int r6 = 0;
    L4:
        if (r6 >= r3) goto L14;
        char r7 = r4.charAt(r6);
        if (r7 > 31) goto L10;
        if (r7 == '\t') goto L10;
    L13:
        throw new IllegalArgumentException(com.mbridge.msdk.thrid.okhttp.internal.c.a("Unexpected char %#04x at %d in %s value: %s", new Object[]{Integer.valueOf(r7), Integer.valueOf(r6), r5, r4}));
    L10:
        if (r7 >= 127) goto L13;
        r6 = r6 + 1;
        goto L4
    L14:
        return;
    L16:
        throw new NullPointerException("value for name " + r5 + " == null");
    }
}
