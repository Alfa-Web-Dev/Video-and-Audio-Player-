package org.junit.runner.notification;

import java.io.Serializable;
import org.junit.internal.Throwables;
import org.junit.runner.Description;

/* JADX INFO: loaded from: classes4.dex */
public class Failure implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Description f99466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f99467b;

    public Failure(Description r3, Throwable r4) {
        this.f99467b = r4;
        this.f99466a = r3;
    }

    public Description d() {
        return this.f99466a;
    }

    public Throwable g() {
        return this.f99467b;
    }

    public String h() {
        return this.f99466a.q();
    }

    public String i() {
        return Throwables.h(g());
    }

    public String toString() {
        return h() + ": " + this.f99467b.getMessage();
    }
}
