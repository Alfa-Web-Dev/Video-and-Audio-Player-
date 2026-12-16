package com.google.firebase.database.core.view;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.Path;

/* JADX INFO: loaded from: classes4.dex */
public class CancelEvent implements Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f43533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventRegistration f43534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DatabaseError f43535c;

    public CancelEvent(EventRegistration r3, DatabaseError r4, Path r5) {
        this.f43534b = r3;
        this.f43533a = r5;
        this.f43535c = r4;
    }

    @Override // com.google.firebase.database.core.view.Event
    public void a() {
        this.f43534b.c(this.f43535c);
    }

    public Path b() {
        return this.f43533a;
    }

    @Override // com.google.firebase.database.core.view.Event
    public String toString() {
        return b() + ":CANCEL";
    }
}
