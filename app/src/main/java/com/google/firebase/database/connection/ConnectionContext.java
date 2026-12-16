package com.google.firebase.database.connection;

import com.google.firebase.database.logging.Logger;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectionContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f43001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectionTokenProvider f43002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConnectionTokenProvider f43003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Logger f43004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f43005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f43006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f43007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f43008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f43009i;

    public ConnectionContext(Logger r3, ConnectionTokenProvider r4, ConnectionTokenProvider r5, ScheduledExecutorService r6, boolean r7, String r8, String r9, String r10, String r11) {
        this.f43004d = r3;
        this.f43002b = r4;
        this.f43003c = r5;
        this.f43001a = r6;
        this.f43005e = r7;
        this.f43006f = r8;
        this.f43007g = r9;
        this.f43008h = r10;
        this.f43009i = r11;
    }

    public ConnectionTokenProvider a() {
        return this.f43003c;
    }

    public String b() {
        return this.f43008h;
    }

    public ConnectionTokenProvider c() {
        return this.f43002b;
    }

    public String d() {
        return this.f43006f;
    }

    public ScheduledExecutorService e() {
        return this.f43001a;
    }

    public Logger f() {
        return this.f43004d;
    }

    public String g() {
        return this.f43009i;
    }

    public String h() {
        return this.f43007g;
    }

    public boolean i() {
        return this.f43005e;
    }
}
