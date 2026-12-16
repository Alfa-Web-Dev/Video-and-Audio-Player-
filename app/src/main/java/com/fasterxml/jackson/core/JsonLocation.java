package com.fasterxml.jackson.core;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class JsonLocation implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JsonLocation f31791f = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f31792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f31793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f31794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f31795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f31796e;

    static {
        f31791f = new JsonLocation("N/A", -1, -1, -1, -1);
    }

    public JsonLocation(Object r9, long r10, int r12, int r13) {
        this(r9, -1, r10, r12, r13);
    }

    public long d() {
        return this.f31792a;
    }

    public boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if (r7 != null) goto L9;
        return false;
    L9:
        if ((r7 instanceof JsonLocation) == true) goto L11;
        return false;
    L11:
        JsonLocation r8 = (JsonLocation) r7;
        Object r3 = this.f31796e;
        if (r3 != null) goto L17;
        if (r8.f31796e == null) goto L20;
        return false;
    L20:
        if (this.f31794c == r8.f31794c) goto L22;
    L28:
        return false;
    L22:
        if (this.f31795d != r8.f31795d) goto L28;
        if (this.f31793b != r8.f31793b) goto L28;
        if (d() != r8.d()) goto L28;
        return true;
    L17:
        if (r3.equals(r8.f31796e) == true) goto L20;
        return false;
    }

    public int hashCode() {
        Object r3 = this.f31796e;
        if (r3 != null) goto L5;
        int r4 = 1;
    L7:
        return (((r4 ^ this.f31794c) + this.f31795d) ^ ((int) this.f31793b)) + ((int) this.f31792a);
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder(80);
        r3.append("[Source: ");
        Object r4 = this.f31796e;
        if (r4 != null) goto L5;
        r3.append("UNKNOWN");
    L6:
        r3.append("; line: ");
        r3.append(this.f31794c);
        r3.append(", column: ");
        r3.append(this.f31795d);
        r3.append(']');
        return r3.toString();
    L5:
        r3.append(r4.toString());
        goto L6
    }

    public JsonLocation(Object r3, long r4, long r5, int r6, int r7) {
        this.f31796e = r3;
        this.f31792a = r4;
        this.f31793b = r5;
        this.f31794c = r6;
        this.f31795d = r7;
    }
}
