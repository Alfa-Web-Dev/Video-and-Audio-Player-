package com.google.firebase.heartbeatinfo;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_HeartBeatResult extends HeartBeatResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f43962b;

    AutoValue_HeartBeatResult(String r3, List r4) {
        if (r3 == null) goto L11;
        this.f43961a = r3;
        if (r4 == null) goto L9;
        this.f43962b = r4;
        return;
    L9:
        throw new NullPointerException("Null usedDates");
    L11:
        throw new NullPointerException("Null userAgent");
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatResult
    public List b() {
        return this.f43962b;
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatResult
    public String c() {
        return this.f43961a;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HeartBeatResult) == false) goto L12;
        HeartBeatResult r6 = (HeartBeatResult) r5;
        if (this.f43961a.equals(r6.c()) == false) goto L12;
        if (this.f43962b.equals(r6.b()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return ((this.f43961a.hashCode() ^ 1000003) * 1000003) ^ this.f43962b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f43961a + ", usedDates=" + this.f43962b + "}";
    }
}
