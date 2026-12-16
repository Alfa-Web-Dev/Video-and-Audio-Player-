package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.CookieStore;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieIdentityComparator;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class BasicCookieStore implements CookieStore, Serializable {
    private static final long serialVersionUID = -7581093305228232025L;
    private final TreeSet<Cookie> cookies;
    private transient ReadWriteLock lock;

    public BasicCookieStore() {
        this.cookies = new TreeSet(new CookieIdentityComparator());
        this.lock = new ReentrantReadWriteLock();
    }

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        this.lock = new ReentrantReadWriteLock();
    }

    @Override // cz.msebera.android.httpclient.client.CookieStore
    public void addCookie(Cookie r3) {
        if (r3 == null) goto L14;
        this.lock.writeLock().lock();
        this.cookies.remove(r3);     // Catch: Throwable -> L8
        if (r3.isExpired(new Date()) == true) goto L10;
        this.cookies.add(r3);     // Catch: Throwable -> L8
    L10:
        this.lock.writeLock().unlock();
        return;
    L8:
        th = move-exception;
        this.lock.writeLock().unlock();
        throw th;
    }

    public void addCookies(Cookie[] r4) {
        if (r4 == null) goto L6;
        int r3 = r4.length;
        int r5 = 0;
    L4:
        if (r5 >= r3) goto L8;
        addCookie(r4[r5]);
        r5 = r5 + 1;
        goto L4
    L8:
        return;
    }

    @Override // cz.msebera.android.httpclient.client.CookieStore
    public void clear() {
        this.lock.writeLock().lock();
        this.cookies.clear();     // Catch: Throwable -> L6
        this.lock.writeLock().unlock();
        return;
    L6:
        th = move-exception;
        this.lock.writeLock().unlock();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.client.CookieStore
    public boolean clearExpired(Date r4) {
        boolean r3 = false;
        if (r4 != null) goto L5;
        return false;
    L5:
        this.lock.writeLock().lock();
        Iterator<Cookie> r5 = this.cookies.iterator();     // Catch: Throwable -> L13
    L8:
        if (r5.hasNext() == false) goto L15;
        if (r5.next().isExpired(r4) == false) goto L8;
        r5.remove();     // Catch: Throwable -> L13
        r3 = true;
        goto L8
    L15:
        this.lock.writeLock().unlock();
        return r3;
    L13:
        th = move-exception;
        this.lock.writeLock().unlock();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.client.CookieStore
    public List<Cookie> getCookies() {
        this.lock.readLock().lock();
        ArrayList r3 = new ArrayList(this.cookies);     // Catch: Throwable -> L6
        this.lock.readLock().unlock();
        return r3;
    L6:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    }

    public String toString() {
        this.lock.readLock().lock();
        String r3 = this.cookies.toString();     // Catch: Throwable -> L6
        this.lock.readLock().unlock();
        return r3;
    L6:
        th = move-exception;
        this.lock.readLock().unlock();
        throw th;
    }
}
