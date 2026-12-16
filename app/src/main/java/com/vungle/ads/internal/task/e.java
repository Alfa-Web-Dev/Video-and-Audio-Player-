package com.vungle.ads.internal.task;

import android.os.Bundle;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.v;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f81297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f81298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f81299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81300e;

    public e(String r3) {
        Intrinsics.h(r3, "jobTag");
        this.f81296a = r3;
        this.f81299d = new Bundle();
        this.f81300e = 2;
    }

    public final e a(boolean r3) {
        this.f81297b = r3;
        return this;
    }

    public final long b() {
        return this.f81298c;
    }

    public final Bundle c() {
        return this.f81299d;
    }

    public final Object clone() {
        return super.clone();
    }

    public final String d() {
        return this.f81296a;
    }

    public final int e() {
        return this.f81300e;
    }

    public final boolean f() {
        return this.f81297b;
    }

    public final void g() {
        this.f81298c = 0;
    }

    public final e h() {
        this.f81300e = 0;
        return this;
    }

    public final e a(Bundle r3) {
        Intrinsics.h(r3, "extras");
        this.f81299d = r3;
        return this;
    }

    public final e a() {
        Object r3 = super.clone();     // Catch: CloneNotSupportedException -> L4
        Intrinsics.f(r3, "null cannot be cast to non-null type com.vungle.ads.internal.task.JobInfo");     // Catch: CloneNotSupportedException -> L4
        return (e) r3;
    L4:
        e = move-exception;
        boolean r4 = v.f81488a;
        u.a("JobInfo", "Cannot copy JobInfo " + this, e);
        return null;
    }
}
