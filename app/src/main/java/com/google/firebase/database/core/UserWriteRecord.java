package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes4.dex */
public final class UserWriteRecord {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f43394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f43395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Node f43396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CompoundWrite f43397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f43398e;

    public UserWriteRecord(long r3, Path r4, Node r5, boolean r6) {
        this.f43394a = r3;
        this.f43395b = r4;
        this.f43396c = r5;
        this.f43397d = null;
        this.f43398e = r6;
    }

    public CompoundWrite a() {
        CompoundWrite r3 = this.f43397d;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Can't access merge when write is an overwrite!");
    }

    public Node b() {
        Node r3 = this.f43396c;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException("Can't access overwrite when write is a merge!");
    }

    public Path c() {
        return this.f43395b;
    }

    public long d() {
        return this.f43394a;
    }

    public boolean e() {
        if (this.f43396c == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L35:
        return false;
    L8:
        if (UserWriteRecord.class != r7.getClass()) goto L35;
        UserWriteRecord r8 = (UserWriteRecord) r7;
        if (this.f43394a == r8.f43394a) goto L14;
        return false;
    L14:
        if (this.f43395b.equals(r8.f43395b) == true) goto L17;
        return false;
    L17:
        if (this.f43398e == r8.f43398e) goto L19;
        return false;
    L19:
        Node r3 = this.f43396c;
        if (r3 == null) goto L25;
        if (r3.equals(r8.f43396c) == true) goto L27;
    L26:
        return false;
    L27:
        CompoundWrite r4 = this.f43397d;
        CompoundWrite r9 = r8.f43397d;
        if (r4 != null) goto L30;
        if (r9 == null) goto L34;
    L33:
        return false;
    L34:
        return true;
    L30:
        if (r4.equals(r9) == false) goto L33;
    L25:
        if (r8.f43396c == null) goto L27;
        goto L26
    }

    public boolean f() {
        return this.f43398e;
    }

    public int hashCode() {
        int r3 = ((((Long.valueOf(this.f43394a).hashCode() * 31) + Boolean.valueOf(this.f43398e).hashCode()) * 31) + this.f43395b.hashCode()) * 31;
        Node r4 = this.f43396c;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.hashCode();
    L6:
        int r7 = (r3 + r6) * 31;
        CompoundWrite r8 = this.f43397d;
        if (r8 == null) goto L10;
        r5 = r8.hashCode();
    L10:
        return r7 + r5;
    L5:
        r6 = 0;
        goto L6
    }

    public String toString() {
        return "UserWriteRecord{id=" + this.f43394a + " path=" + this.f43395b + " visible=" + this.f43398e + " overwrite=" + this.f43396c + " merge=" + this.f43397d + "}";
    }

    public UserWriteRecord(long r3, Path r4, CompoundWrite r5) {
        this.f43394a = r3;
        this.f43395b = r4;
        this.f43396c = null;
        this.f43397d = r5;
        this.f43398e = true;
    }
}
