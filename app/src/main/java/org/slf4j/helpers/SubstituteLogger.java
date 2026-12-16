package org.slf4j.helpers;

import java.lang.reflect.Method;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.event.EventRecodingLogger;
import org.slf4j.event.LoggingEvent;

/* JADX INFO: loaded from: classes4.dex */
public class SubstituteLogger implements Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f99708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Logger f99709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f99710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Method f99711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EventRecodingLogger f99712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Queue f99713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f99714g;

    public SubstituteLogger(String r3, Queue r4, boolean r5) {
        this.f99708a = r3;
        this.f99713f = r4;
        this.f99714g = r5;
    }

    private Logger d() {
        if (this.f99712e != null) goto L6;
        this.f99712e = new EventRecodingLogger(this, this.f99713f);
    L6:
        return this.f99712e;
    }

    @Override // org.slf4j.Logger
    public void a(String r3) {
        c().a(r3);
    }

    @Override // org.slf4j.Logger
    public void b(String r3) {
        c().b(r3);
    }

    Logger c() {
        if (this.f99709b == null) goto L7;
        return this.f99709b;
    L7:
        if (this.f99714g == false) goto L11;
        return NOPLogger.f99706b;
    L11:
        return d();
    }

    public boolean e() {
        Boolean r3 = this.f99710c;
        if (r3 != null) goto L5;
        this.f99711d = this.f99709b.getClass().getMethod("log", new Class[]{LoggingEvent.class});     // Catch: NoSuchMethodException -> L8
        this.f99710c = Boolean.TRUE;     // Catch: NoSuchMethodException -> L8
    L10:
        return this.f99710c.booleanValue();
    L8:
        this.f99710c = Boolean.FALSE;
        goto L10
    L5:
        return r3.booleanValue();
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L14:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L14;
        if (this.f99708a.equals(((SubstituteLogger) r5).f99708a) == true) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // org.slf4j.Logger
    public void error(String r3, Throwable r4) {
        c().error(r3, r4);
    }

    public boolean f() {
        return this.f99709b instanceof NOPLogger;
    }

    public boolean g() {
        if (this.f99709b != null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return this.f99708a;
    }

    public void h(LoggingEvent r3) {
        if (e() == false) goto L9;
        this.f99711d.invoke(this.f99709b, new Object[]{r3});     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    public int hashCode() {
        return this.f99708a.hashCode();
    }

    public void i(Logger r3) {
        this.f99709b = r3;
    }

    @Override // org.slf4j.Logger
    public void info(String r3) {
        c().info(r3);
    }
}
