package com.google.firebase.events;

/* JADX INFO: loaded from: classes4.dex */
public class Event<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f43852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f43853b;

    public Object a() {
        return this.f43853b;
    }

    public Class b() {
        return this.f43852a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", new Object[]{this.f43852a, this.f43853b});
    }
}
