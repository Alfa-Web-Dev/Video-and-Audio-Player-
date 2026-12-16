package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class SubstituteLoggerFactory implements ILoggerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f99715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f99716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final LinkedBlockingQueue f99717c;

    public SubstituteLoggerFactory() {
        this.f99715a = false;
        this.f99716b = new HashMap();
        this.f99717c = new LinkedBlockingQueue();
    }

    @Override // org.slf4j.ILoggerFactory
    public synchronized Logger a(String r4) {
        monitor-enter(this);
        SubstituteLogger r3 = (SubstituteLogger) this.f99716b.get(r4);     // Catch: Throwable -> L7
        if (r3 != null) goto L9;
        r3 = new SubstituteLogger(r4, this.f99717c, this.f99715a);     // Catch: Throwable -> L7
        this.f99716b.put(r4, r3);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public void b() {
        this.f99716b.clear();
        this.f99717c.clear();
    }

    public LinkedBlockingQueue c() {
        return this.f99717c;
    }

    public List d() {
        return new ArrayList(this.f99716b.values());
    }

    public void e() {
        this.f99715a = true;
    }
}
