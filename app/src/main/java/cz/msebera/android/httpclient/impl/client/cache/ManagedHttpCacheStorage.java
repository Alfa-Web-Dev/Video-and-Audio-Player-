package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.cache.HttpCacheEntry;
import cz.msebera.android.httpclient.client.cache.HttpCacheStorage;
import cz.msebera.android.httpclient.client.cache.HttpCacheUpdateCallback;
import cz.msebera.android.httpclient.util.Args;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class ManagedHttpCacheStorage implements HttpCacheStorage, Closeable {
    private final AtomicBoolean active;
    private final CacheMap entries;
    private final ReferenceQueue<HttpCacheEntry> morque;
    private final Set<ResourceReference> resources;

    public ManagedHttpCacheStorage(CacheConfig r3) {
        this.entries = new CacheMap(r3.getMaxCacheEntries());
        this.morque = new ReferenceQueue();
        this.resources = new HashSet();
        this.active = new AtomicBoolean(true);
    }

    private void ensureValidState() throws IllegalStateException {
        if (this.active.get() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Cache has been shut down");
    }

    private void keepResourceReference(HttpCacheEntry r3) {
        if (r3.getResource() == null) goto L6;
        ResourceReference r4 = new ResourceReference(r3, this.morque);
        this.resources.add(r4);
        return;
    }

    public void cleanResources() {
        if (this.active.get() == false) goto L13;
    L4:
        ResourceReference r3 = (ResourceReference) this.morque.poll();
        if (r3 == null) goto L17;
        monitor-enter(this);
        this.resources.remove(r3);     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        r3.getResource().dispose();
    L10:
        th = move-exception;
        throw th;
    L17:
        return;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.active.compareAndSet(true, false) == false) goto L14;
        monitor-enter(this);
    L15:
        ResourceReference r3 = (ResourceReference) this.morque.poll();     // Catch: Throwable -> L8
        if (r3 == null) goto L10;
        this.resources.remove(r3);     // Catch: Throwable -> L8
        r3.getResource().dispose();     // Catch: Throwable -> L8
        goto L15
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.client.cache.HttpCacheStorage
    public HttpCacheEntry getEntry(String r3) throws IOException {
        Args.notNull(r3, DataTypes.OBJ_URL);
        ensureValidState();
        monitor-enter(this);
        HttpCacheEntry r4 = this.entries.get(r3);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.client.cache.HttpCacheStorage
    public void putEntry(String r3, HttpCacheEntry r4) throws IOException {
        Args.notNull(r3, DataTypes.OBJ_URL);
        Args.notNull(r4, "Cache entry");
        ensureValidState();
        monitor-enter(this);
        this.entries.put(r3, r4);     // Catch: Throwable -> L7
        keepResourceReference(r4);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.client.cache.HttpCacheStorage
    public void removeEntry(String r3) throws IOException {
        Args.notNull(r3, DataTypes.OBJ_URL);
        ensureValidState();
        monitor-enter(this);
        this.entries.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void shutdown() {
        if (this.active.compareAndSet(true, false) == false) goto L19;
        monitor-enter(this);
        this.entries.clear();     // Catch: Throwable -> L9
        Iterator<ResourceReference> r3 = this.resources.iterator();     // Catch: Throwable -> L9
    L7:
        if (r3.hasNext() == false) goto L11;
        r3.next().getResource().dispose();     // Catch: Throwable -> L9
        goto L7
    L11:
        this.resources.clear();     // Catch: Throwable -> L9
    L13:
        if (this.morque.poll() != null) goto L13;
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.client.cache.HttpCacheStorage
    public void updateEntry(String r3, HttpCacheUpdateCallback r4) throws IOException {
        Args.notNull(r3, DataTypes.OBJ_URL);
        Args.notNull(r4, "Callback");
        ensureValidState();
        monitor-enter(this);
        HttpCacheEntry r5 = this.entries.get(r3);     // Catch: Throwable -> L7
        HttpCacheEntry r6 = r4.update(r5);     // Catch: Throwable -> L7
        this.entries.put(r3, r6);     // Catch: Throwable -> L7
        if (r5 == r6) goto L9;
        keepResourceReference(r6);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
