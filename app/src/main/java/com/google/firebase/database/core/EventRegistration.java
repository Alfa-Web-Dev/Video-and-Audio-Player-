package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.DataEvent;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QuerySpec;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public abstract class EventRegistration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicBoolean f43178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EventRegistrationZombieListener f43179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f43180c;

    public EventRegistration() {
        this.f43178a = new AtomicBoolean(false);
        this.f43180c = false;
    }

    public abstract EventRegistration a(QuerySpec r3);

    public abstract DataEvent b(Change r3, QuerySpec r4);

    public abstract void c(DatabaseError r3);

    public abstract void d(DataEvent r3);

    public abstract QuerySpec e();

    public abstract boolean f(EventRegistration r3);

    public boolean g() {
        return this.f43180c;
    }

    public boolean h() {
        return this.f43178a.get();
    }

    public abstract boolean i(Event.EventType r3);

    public void j(boolean r3) {
        this.f43180c = r3;
    }

    public void k(EventRegistrationZombieListener r3) {
        boolean r4 = true;
        Utilities.f(!h());
        if (this.f43179b == null) goto L6;
        r4 = false;
    L6:
        Utilities.f(r4);
        this.f43179b = r3;
    }

    public void l() {
        if (this.f43178a.compareAndSet(false, true) == false) goto L8;
        EventRegistrationZombieListener r3 = this.f43179b;
        if (r3 == null) goto L9;
        r3.a(this);
        this.f43179b = null;
        return;
    L9:
        return;
    }
}
