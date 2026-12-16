package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ValidationPath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f43399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f43400b;

    private ValidationPath(Path r4) {
        this.f43399a = new ArrayList();
        int r3 = 0;
        this.f43400b = 0;
        Iterator<ChildKey> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        this.f43399a.add(r5.next().d());
        goto L4
    L6:
        this.f43400b = Math.max(1, this.f43399a.size());
    L8:
        if (r3 >= this.f43399a.size()) goto L10;
        this.f43400b += f((CharSequence) this.f43399a.get(r3));
        r3 = r3 + 1;
        goto L8
    L10:
        a();
    }

    private void a() {
        if (this.f43400b > 768) goto L10;
        if (this.f43399a.size() > 32) goto L8;
        return;
    L8:
        throw new DatabaseException("Path specified exceeds the maximum depth that can be written (32) or object contains a cycle " + e());
    L10:
        throw new DatabaseException("Data has a key path longer than 768 bytes (" + this.f43400b + ").");
    }

    private static String b(String r3, List r4) {
        StringBuilder r5 = new StringBuilder();
        int r6 = 0;
    L4:
        if (r6 >= r4.size()) goto L9;
        if (r6 <= 0) goto L7;
        r5.append(r3);
    L7:
        r5.append((String) r4.get(r6));
        r6 = r6 + 1;
        goto L4
    L9:
        return r5.toString();
    }

    private String c() {
        List r3 = this.f43399a;
        String r4 = (String) r3.remove(r3.size() - 1);
        this.f43400b -= f(r4);
        if (this.f43399a.size() <= 0) goto L5;
        this.f43400b--;
    L5:
        return r4;
    }

    private void d(String r3) {
        if (this.f43399a.size() <= 0) goto L5;
        this.f43400b++;
    L5:
        this.f43399a.add(r3);
        this.f43400b += f(r3);
        a();
    }

    private String e() {
        if (this.f43399a.size() != 0) goto L7;
        return "";
    L7:
        return "in path '" + b("/", this.f43399a) + "'";
    }

    private static int f(CharSequence r5) {
        int r3 = r5.length();
        int r4 = 0;
        int r6 = 0;
    L3:
        if (r4 >= r3) goto L15;
        char r7 = r5.charAt(r4);
        if (r7 > 127) goto L8;
        r6 = r6 + 1;
    L14:
        r4 = r4 + 1;
        goto L3
    L8:
        if (r7 > 2047) goto L11;
        r6 = r6 + 2;
        goto L14
    L11:
        if (Character.isHighSurrogate(r7) == false) goto L13;
        r6 = r6 + 4;
        r4 = r4 + 1;
        goto L14
    L13:
        r6 = r6 + 3;
        goto L14
    L15:
        return r6;
    }

    public static void g(Path r3, Object r4) {
        new ValidationPath(r3).h(r4);
    }

    private void h(Object r4) {
        if ((r4 instanceof Map) == false) goto L12;
        Map r5 = (Map) r4;
        Iterator r3 = r5.keySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L24;
        String r6 = (String) r3.next();
        if (r6.startsWith(".") == true) goto L6;
        d(r6);
        h(r5.get(r6));
        c();
        goto L6
    L24:
        return;
    L12:
        if ((r4 instanceof List) == false) goto L17;
        List r7 = (List) r4;
        int r8 = 0;
    L15:
        if (r8 >= r7.size()) goto L25;
        d(Integer.toString(r8));
        h(r7.get(r8));
        c();
        r8 = r8 + 1;
        goto L15
    L25:
        return;
    }
}
