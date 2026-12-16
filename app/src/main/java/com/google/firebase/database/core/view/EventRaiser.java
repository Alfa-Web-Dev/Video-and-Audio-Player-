package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Context;
import com.google.firebase.database.core.EventTarget;
import com.google.firebase.database.logging.LogWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EventRaiser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EventTarget f43554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LogWrapper f43555b;

    public EventRaiser(Context r3) {
        this.f43554a = r3.o();
        this.f43555b = r3.q("EventRaiser");
    }

    static /* synthetic */ LogWrapper a(EventRaiser r3) {
        return r3.f43555b;
    }

    public void b(List r4) {
        if (this.f43555b.f() == false) goto L5;
        this.f43555b.b("Raising " + r4.size() + " event(s)", new Object[0]);
    L5:
        final ArrayList r3 = new ArrayList(r4);
        this.f43554a.b(new AnonymousClass1(this, r3));
    }
}
