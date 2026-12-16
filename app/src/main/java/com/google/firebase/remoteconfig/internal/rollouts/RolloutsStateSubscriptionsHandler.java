package com.google.firebase.remoteconfig.internal.rollouts;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;
import e0.a;
import e0.b;
import e0.c;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class RolloutsStateSubscriptionsHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConfigCacheClient f44661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RolloutsStateFactory f44662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Executor f44663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f44664d;

    public RolloutsStateSubscriptionsHandler(ConfigCacheClient r3, RolloutsStateFactory r4, Executor r5) {
        this.f44664d = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f44661a = r3;
        this.f44662b = r4;
        this.f44663c = r5;
    }

    public static /* synthetic */ void a(RolloutsStateSubscriptionsHandler r3, Task r4, final RolloutsStateSubscriber r5, ConfigContainer r6) {
        r3.getClass();
        ConfigContainer r7 = (ConfigContainer) r4.getResult();     // Catch: FirebaseRemoteConfigException -> L7
        if (r7 == null) goto L12;
        final RolloutsState r8 = r3.f44662b.b(r7);     // Catch: FirebaseRemoteConfigException -> L7
        r3.f44663c.execute(new c(r5, r8));     // Catch: FirebaseRemoteConfigException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e);
    }

    public static /* synthetic */ void b(RolloutsStateSubscriber r3, RolloutsState r4) {
        r3.a(r4);
    }

    public static /* synthetic */ void c(RolloutsStateSubscriber r3, RolloutsState r4) {
        r3.a(r4);
    }

    public void d(ConfigContainer r5) {
        final RolloutsState r6 = this.f44662b.b(r5);     // Catch: FirebaseRemoteConfigException -> L7
        Iterator r3 = this.f44664d.iterator();     // Catch: FirebaseRemoteConfigException -> L7
    L4:
        if (r3.hasNext() == false) goto L9;
        final RolloutsStateSubscriber r4 = (RolloutsStateSubscriber) r3.next();     // Catch: FirebaseRemoteConfigException -> L7
        this.f44663c.execute(new a(r4, r6));     // Catch: FirebaseRemoteConfigException -> L7
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e);
    }

    public void e(final RolloutsStateSubscriber r4) {
        this.f44664d.add(r4);
        final Task r3 = this.f44661a.e();
        r3.addOnSuccessListener(this.f44663c, new b(this, r3, r4));
    }
}
