package com.google.api.client.auth.oauth2;

import com.google.api.client.util.Beta;
import com.google.api.client.util.Objects;
import java.io.Serializable;
import java.util.Arrays;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public final class StoredCredential implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f34999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f35001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f35002d;

    static {
    }

    public StoredCredential(Credential r3) {
        this.f34999a = new ReentrantLock();
        i(r3.e());
        k(r3.k());
        j(r3.h());
    }

    public String d() {
        this.f34999a.lock();
        String r3 = this.f35000b;     // Catch: Throwable -> L6
        this.f34999a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f34999a.unlock();
        throw th;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof StoredCredential) == true) goto L8;
        return false;
    L8:
        StoredCredential r6 = (StoredCredential) r5;
        if (Objects.a(d(), r6.d()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Objects.a(h(), r6.h()) == false) goto L15;
        if (Objects.a(g(), r6.g()) == false) goto L15;
        return true;
    }

    public Long g() {
        this.f34999a.lock();
        Long r3 = this.f35001c;     // Catch: Throwable -> L6
        this.f34999a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f34999a.unlock();
        throw th;
    }

    public String h() {
        this.f34999a.lock();
        String r3 = this.f35002d;     // Catch: Throwable -> L6
        this.f34999a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f34999a.unlock();
        throw th;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{d(), h(), g()});
    }

    public StoredCredential i(String r3) {
        this.f34999a.lock();
        this.f35000b = r3;     // Catch: Throwable -> L6
        this.f34999a.unlock();
        return this;
    L6:
        th = move-exception;
        this.f34999a.unlock();
        throw th;
    }

    public StoredCredential j(Long r3) {
        this.f34999a.lock();
        this.f35001c = r3;     // Catch: Throwable -> L6
        this.f34999a.unlock();
        return this;
    L6:
        th = move-exception;
        this.f34999a.unlock();
        throw th;
    }

    public StoredCredential k(String r3) {
        this.f34999a.lock();
        this.f35002d = r3;     // Catch: Throwable -> L6
        this.f34999a.unlock();
        return this;
    L6:
        th = move-exception;
        this.f34999a.unlock();
        throw th;
    }

    public String toString() {
        return Objects.b(StoredCredential.class).a("accessToken", d()).a("refreshToken", h()).a("expirationTimeMilliseconds", g()).toString();
    }
}
