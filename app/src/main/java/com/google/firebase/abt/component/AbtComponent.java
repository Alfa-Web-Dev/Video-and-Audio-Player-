package com.google.firebase.abt.component;

import android.content.Context;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.inject.Provider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AbtComponent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f41742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f41743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f41744c;

    protected AbtComponent(Context r3, Provider r4) {
        this.f41742a = new HashMap();
        this.f41743b = r3;
        this.f41744c = r4;
    }

    protected FirebaseABTesting a(String r4) {
        return new FirebaseABTesting(this.f41743b, this.f41744c, r4);
    }

    public synchronized FirebaseABTesting b(String r3) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f41742a.containsKey(r3) == true) goto L8;
        this.f41742a.put(r3, a(r3));     // Catch: Throwable -> L6
    L8:
        FirebaseABTesting r4 = (FirebaseABTesting) this.f41742a.get(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    }
}
