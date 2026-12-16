package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class MutableParametersRegistry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final MutableParametersRegistry f39141b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f39142a;

    static {
        f39141b = new MutableParametersRegistry();
    }

    MutableParametersRegistry() {
        this.f39142a = new HashMap();
    }

    public static MutableParametersRegistry a() {
        return f39141b;
    }

    public synchronized void b(String r5, Parameters r6) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f39142a.containsKey(r5) == true) goto L6;
        this.f39142a.put(r5, r6);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L6:
        if (((Parameters) this.f39142a.get(r5)).equals(r6) == false) goto L10;
        monitor-exit(this);
        return;
    L10:
        throw new GeneralSecurityException("Parameters object with name " + r5 + " already exists (" + String.valueOf(this.f39142a.get(r5)) + "), cannot insert " + String.valueOf(r6));     // Catch: Throwable -> L11
    }

    public synchronized void c(Map r3) {
        monitor-enter(this);
        Iterator r4 = r3.entrySet().iterator();     // Catch: Throwable -> L8
    L5:
        if (r4.hasNext() == false) goto L10;
        Map.Entry r5 = (Map.Entry) r4.next();     // Catch: Throwable -> L8
        b((String) r5.getKey(), (Parameters) r5.getValue());     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
