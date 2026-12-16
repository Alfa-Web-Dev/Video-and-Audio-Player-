package com.google.crypto.tink.internal;

import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class KeyManagerRegistry {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f39110c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final KeyManagerRegistry f39111d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentMap f39112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentMap f39113b;

    static {
        f39110c = Logger.getLogger(KeyManagerRegistry.class.getName());
        f39111d = new KeyManagerRegistry();
    }

    public KeyManagerRegistry() {
        this.f39112a = new ConcurrentHashMap();
        this.f39113b = new ConcurrentHashMap();
    }

    private synchronized KeyManager b(String r4) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f39112a.containsKey(r4) == false) goto L11;
        KeyManager r5 = (KeyManager) this.f39112a.get(r4);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r5;
    L11:
        throw new GeneralSecurityException("No key manager found for key type " + r4 + ", see https://developers.google.com/tink/faq/registration_errors");     // Catch: Throwable -> L8
    }

    public static KeyManagerRegistry d() {
        return f39111d;
    }

    private synchronized void e(KeyManager r5, boolean r6, boolean r7) {
        monitor-enter(this);
        String r3 = r5.d();     // Catch: Throwable -> L12
        if (r7 == true) goto L6;
    L14:
        KeyManager r4 = (KeyManager) this.f39112a.get(r3);     // Catch: Throwable -> L12
        if (r4 != null) goto L17;
    L21:
        if (r6 == true) goto L23;
        this.f39112a.putIfAbsent(r3, r5);     // Catch: Throwable -> L12
    L24:
        this.f39113b.put(r3, Boolean.valueOf(r7));     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L23:
        this.f39112a.put(r3, r5);     // Catch: Throwable -> L12
        goto L24
    L17:
        if (r4.getClass().equals(r5.getClass()) == true) goto L21;
        f39110c.warning("Attempted overwrite of a registered key manager for key type " + r3);     // Catch: Throwable -> L12
        throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", new Object[]{r3, r4.getClass().getName(), r5.getClass().getName()}));     // Catch: Throwable -> L12
    L6:
        if (this.f39113b.containsKey(r3) == false) goto L14;
        if (((Boolean) this.f39113b.get(r3)).booleanValue() == true) goto L14;
        throw new GeneralSecurityException("New keys are already disallowed for key type " + r3);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public KeyManager a(String r5, Class r6) {
        KeyManager r7 = b(r5);
        if (r7.a().equals(r6) == false) goto L6;
        return r7;
    L6:
        throw new GeneralSecurityException("Primitive type " + r6.getName() + " not supported by key manager of type " + String.valueOf(r7.getClass()) + ", which only supports: " + String.valueOf(r7.a()));
    }

    public KeyManager c(String r3) {
        return b(r3);
    }

    public boolean f(String r3) {
        return ((Boolean) this.f39113b.get(r3)).booleanValue();
    }

    public synchronized void g(KeyManager r3, boolean r4) {
        monitor-enter(this);
        h(r3, TinkFipsUtil.AlgorithmFipsCompatibility.f38783a, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void h(KeyManager r3, TinkFipsUtil.AlgorithmFipsCompatibility r4, boolean r5) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (r4.h() == false) goto L11;
        e(r3, false, r5);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L11:
        throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");     // Catch: Throwable -> L8
    }
}
