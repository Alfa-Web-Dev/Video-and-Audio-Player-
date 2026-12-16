package com.google.firebase.database.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.firebase.emulators.EmulatedServiceSettings;

/* JADX INFO: loaded from: classes4.dex */
public final class RepoInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f43296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f43297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f43298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f43299d;

    public RepoInfo() {
    }

    public void a(EmulatedServiceSettings r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        String r4 = r3.a() + ":" + r3.b();
        this.f43296a = r4;
        this.f43299d = r4;
        this.f43297b = false;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L18:
        return false;
    L8:
        if (RepoInfo.class != r4.getClass()) goto L18;
        RepoInfo r5 = (RepoInfo) r4;
        if (this.f43297b == r5.f43297b) goto L14;
        return false;
    L14:
        if (this.f43296a.equals(r5.f43296a) == true) goto L17;
        return false;
    L17:
        return this.f43298c.equals(r5.f43298c);
    }

    public int hashCode() {
        return (((this.f43296a.hashCode() * 31) + (this.f43297b ? 1 : 0)) * 31) + this.f43298c.hashCode();
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("http");
        if (this.f43297b == false) goto L5;
        String r4 = CmcdData.STREAMING_FORMAT_SS;
    L6:
        r3.append(r4);
        r3.append("://");
        r3.append(this.f43296a);
        return r3.toString();
    L5:
        r4 = "";
        goto L6
    }
}
