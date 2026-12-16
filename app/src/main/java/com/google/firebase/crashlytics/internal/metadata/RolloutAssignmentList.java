package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RolloutAssignmentList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f42257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42258b;

    public RolloutAssignmentList(int r3) {
        this.f42257a = new ArrayList();
        this.f42258b = r3;
    }

    public List a() {
        List r3 = b();
        ArrayList r4 = new ArrayList();
        int r5 = 0;
    L4:
        if (r5 >= r3.size()) goto L6;
        r4.add(((RolloutAssignment) r3.get(r5)).h());
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    public synchronized List b() {
        monitor-enter(this);
        List r3 = Collections.unmodifiableList(new ArrayList(this.f42257a));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean c(List r5) {
        monitor-enter(this);
        this.f42257a.clear();     // Catch: Throwable -> L8
        if (r5.size() <= this.f42258b) goto L10;
        Logger.f().k("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f42258b);     // Catch: Throwable -> L8
        boolean r6 = this.f42257a.addAll(r5.subList(0, this.f42258b));     // Catch: Throwable -> L8
        monitor-exit(this);
        return r6;
    L10:
        boolean r7 = this.f42257a.addAll(r5);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r7;
    L8:
        th = move-exception;
        throw th;
    }
}
