package com.bumptech.glide.manager;

import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class TargetTracker implements LifecycleListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f25377a;

    public TargetTracker() {
        this.f25377a = Collections.newSetFromMap(new WeakHashMap());
    }

    public void a() {
        this.f25377a.clear();
    }

    public List f() {
        return Util.k(this.f25377a);
    }

    public void k(Target r3) {
        this.f25377a.add(r3);
    }

    public void l(Target r3) {
        this.f25377a.remove(r3);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
        Iterator r3 = Util.k(this.f25377a).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Target) r3.next()).onDestroy();
        goto L4
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
        Iterator r3 = Util.k(this.f25377a).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Target) r3.next()).onStart();
        goto L4
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStop() {
        Iterator r3 = Util.k(this.f25377a).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Target) r3.next()).onStop();
        goto L4
    }
}
