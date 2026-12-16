package org.slf4j.event;

import org.slf4j.Marker;
import org.slf4j.helpers.SubstituteLogger;

/* JADX INFO: loaded from: classes4.dex */
public class SubstituteLoggingEvent implements LoggingEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Level f99686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Marker f99687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f99688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    SubstituteLogger f99689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f99690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f99691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Object[] f99692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f99693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Throwable f99694i;

    public SubstituteLoggingEvent() {
    }

    public SubstituteLogger a() {
        return this.f99689d;
    }

    public void b(Object[] r3) {
        this.f99692g = r3;
    }

    public void c(Level r3) {
        this.f99686a = r3;
    }

    public void d(SubstituteLogger r3) {
        this.f99689d = r3;
    }

    public void e(String r3) {
        this.f99688c = r3;
    }

    public void f(Marker r3) {
        this.f99687b = r3;
    }

    public void g(String r3) {
        this.f99691f = r3;
    }

    public void h(String r3) {
        this.f99690e = r3;
    }

    public void i(Throwable r3) {
        this.f99694i = r3;
    }

    public void j(long r3) {
        this.f99693h = r3;
    }
}
