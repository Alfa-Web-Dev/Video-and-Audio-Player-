package com.google.api.client.googleapis.notifications;

import com.google.api.client.util.Beta;
import com.google.api.client.util.Objects;
import java.io.Serializable;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public final class StoredChannel implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f35138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UnparsedNotificationCallback f35139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f35140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f35141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f35142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f35143f;

    static {
    }

    public String d() {
        this.f35138a.lock();
        String r3 = this.f35140c;     // Catch: Throwable -> L6
        this.f35138a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f35138a.unlock();
        throw th;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof StoredChannel) == true) goto L10;
        return false;
    L10:
        return h().equals(((StoredChannel) r3).h());
    }

    public Long g() {
        this.f35138a.lock();
        Long r3 = this.f35141d;     // Catch: Throwable -> L6
        this.f35138a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f35138a.unlock();
        throw th;
    }

    public String h() {
        this.f35138a.lock();
        String r3 = this.f35142e;     // Catch: Throwable -> L6
        this.f35138a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f35138a.unlock();
        throw th;
    }

    public int hashCode() {
        return h().hashCode();
    }

    public UnparsedNotificationCallback i() {
        this.f35138a.lock();
        UnparsedNotificationCallback r3 = this.f35139b;     // Catch: Throwable -> L6
        this.f35138a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f35138a.unlock();
        throw th;
    }

    public String j() {
        this.f35138a.lock();
        String r3 = this.f35143f;     // Catch: Throwable -> L6
        this.f35138a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f35138a.unlock();
        throw th;
    }

    public String toString() {
        return Objects.b(StoredChannel.class).a("notificationCallback", i()).a("clientToken", d()).a("expiration", g()).a("id", h()).a("topicId", j()).toString();
    }
}
