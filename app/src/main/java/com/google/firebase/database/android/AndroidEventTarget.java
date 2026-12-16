package com.google.firebase.database.android;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.database.core.EventTarget;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidEventTarget implements EventTarget {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f42908a;

    public AndroidEventTarget() {
        this.f42908a = new Handler(Looper.getMainLooper());
    }

    @Override // com.google.firebase.database.core.EventTarget
    public void a() {
    }

    @Override // com.google.firebase.database.core.EventTarget
    public void b(Runnable r3) {
        this.f42908a.post(r3);
    }

    @Override // com.google.firebase.database.core.EventTarget
    public void shutdown() {
    }
}
