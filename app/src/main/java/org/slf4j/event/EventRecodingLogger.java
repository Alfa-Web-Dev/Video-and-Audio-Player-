package org.slf4j.event;

import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.helpers.SubstituteLogger;

/* JADX INFO: loaded from: classes4.dex */
public class EventRecodingLogger implements Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f99675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    SubstituteLogger f99676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Queue f99677c;

    public EventRecodingLogger(SubstituteLogger r3, Queue r4) {
        this.f99676b = r3;
        this.f99675a = r3.getName();
        this.f99677c = r4;
    }

    private void c(Level r4, Marker r5, String r6, Object[] r7, Throwable r8) {
        SubstituteLoggingEvent r3 = new SubstituteLoggingEvent();
        r3.j(System.currentTimeMillis());
        r3.c(r4);
        r3.d(this.f99676b);
        r3.e(this.f99675a);
        r3.f(r5);
        r3.g(r6);
        r3.h(Thread.currentThread().getName());
        r3.b(r7);
        r3.i(r8);
        this.f99677c.add(r3);
    }

    private void d(Level r7, Marker r8, String r9, Throwable r10) {
        c(r7, r8, r9, null, r10);
    }

    @Override // org.slf4j.Logger
    public void a(String r3) {
        d(Level.f99678c, null, r3, null);
    }

    @Override // org.slf4j.Logger
    public void b(String r3) {
        d(Level.f99679d, null, r3, null);
    }

    @Override // org.slf4j.Logger
    public void error(String r3, Throwable r4) {
        d(Level.f99678c, null, r3, r4);
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return this.f99675a;
    }

    @Override // org.slf4j.Logger
    public void info(String r3) {
        d(Level.f99680e, null, r3, null);
    }
}
