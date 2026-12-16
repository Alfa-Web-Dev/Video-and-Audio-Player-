package org.apache.http.impl.client;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.apache.http.annotation.GuardedBy;
import org.apache.http.annotation.ThreadSafe;
import org.apache.http.client.CookieStore;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieIdentityComparator;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public class BasicCookieStore implements CookieStore, Serializable {
    private static final long serialVersionUID = -7581093305228232025L;

    @GuardedBy("this")
    private final TreeSet<Cookie> cookies;

    public BasicCookieStore() {
        this.cookies = new TreeSet(new CookieIdentityComparator());
    }

    @Override // org.apache.http.client.CookieStore
    public synchronized void addCookie(Cookie r3) {
        monitor-enter(this);
        if (r3 != null) goto L12;
    L10:
        monitor-exit(this);
        return;
    L12:
        this.cookies.remove(r3);     // Catch: Throwable -> L7
        if (r3.isExpired(new Date()) == true) goto L10;
        this.cookies.add(r3);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void addCookies(Cookie[] r4) {
        monitor-enter(this);
        if (r4 != null) goto L12;
    L10:
        monitor-exit(this);
        return;
    L12:
        int r3 = r4.length;     // Catch: Throwable -> L7
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L10;
        addCookie(r4[r5]);     // Catch: Throwable -> L7
        r5 = r5 + 1;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.apache.http.client.CookieStore
    public synchronized void clear() {
        monitor-enter(this);
        this.cookies.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // org.apache.http.client.CookieStore
    public synchronized boolean clearExpired(Date r4) {
        monitor-enter(this);
        boolean r3 = false;
        if (r4 != null) goto L20;
        monitor-exit(this);
        return false;
    L20:
        Iterator<Cookie> r5 = this.cookies.iterator();     // Catch: Throwable -> L14
    L9:
        if (r5.hasNext() == false) goto L16;
        if (r5.next().isExpired(r4) == false) goto L9;
        r5.remove();     // Catch: Throwable -> L14
        r3 = true;
        goto L9
    L16:
        monitor-exit(this);
        return r3;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // org.apache.http.client.CookieStore
    public synchronized List<Cookie> getCookies() {
        monitor-enter(this);
        ArrayList r3 = new ArrayList(this.cookies);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized String toString() {
        monitor-enter(this);
        String r3 = this.cookies.toString();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
