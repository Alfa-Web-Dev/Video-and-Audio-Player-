package com.fasterxml.jackson.core;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class Version implements Comparable<Version>, Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Version f31836g = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f31837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f31838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f31839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final String f31840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final String f31841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final String f31842f;

    static {
        f31836g = new Version(0, 0, 0, null, null, null);
    }

    public Version(int r3, int r4, int r5, String r6, String r7, String r8) {
        this.f31837a = r3;
        this.f31838b = r4;
        this.f31839c = r5;
        this.f31842f = r6;
        if (r7 != null) goto L5;
        r7 = "";
    L5:
        this.f31840d = r7;
        if (r8 != null) goto L8;
        r8 = "";
    L8:
        this.f31841e = r8;
    }

    public static Version h() {
        return f31836g;
    }

    public int a(Version r3) {
        if (r3 != this) goto L5;
        return 0;
    L5:
        int r4 = this.f31840d.compareTo(r3.f31840d);
        if (r4 != 0) goto L15;
        int r5 = this.f31841e.compareTo(r3.f31841e);
        if (r5 != 0) goto L16;
        int r6 = this.f31837a - r3.f31837a;
        if (r6 != 0) goto L17;
        int r7 = this.f31838b - r3.f31838b;
        if (r7 == 0) goto L14;
        return r7;
    L14:
        return this.f31839c - r3.f31839c;
    L17:
        return r6;
    L16:
        return r5;
    L15:
        return r4;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Version r3) {
        return a(r3);
    }

    public boolean d() {
        String r3 = this.f31842f;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.length() <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (r5.getClass() == getClass()) goto L11;
        return false;
    L11:
        Version r6 = (Version) r5;
        if (r6.f31837a == this.f31837a) goto L14;
    L22:
        return false;
    L14:
        if (r6.f31838b != this.f31838b) goto L22;
        if (r6.f31839c != this.f31839c) goto L22;
        if (r6.f31841e.equals(this.f31841e) == false) goto L22;
        if (r6.f31840d.equals(this.f31840d) == false) goto L22;
        return true;
    }

    public int hashCode() {
        return this.f31841e.hashCode() ^ (((this.f31840d.hashCode() + this.f31837a) - this.f31838b) + this.f31839c);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f31837a);
        r3.append('.');
        r3.append(this.f31838b);
        r3.append('.');
        r3.append(this.f31839c);
        if (d() == false) goto L6;
        r3.append('-');
        r3.append(this.f31842f);
    L6:
        return r3.toString();
    }
}
