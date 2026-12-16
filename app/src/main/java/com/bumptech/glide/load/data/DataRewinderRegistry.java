package com.bumptech.glide.load.data;

import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DataRewinderRegistry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final DataRewinder.Factory f24580b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f24581a;

    private static final class DefaultRewinder implements DataRewinder<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f24582a;

        DefaultRewinder(Object r3) {
            this.f24582a = r3;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        public Object a() {
            return this.f24582a;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        public void b() {
        }
    }

    static {
        f24580b = new AnonymousClass1();
    }

    public DataRewinderRegistry() {
        this.f24581a = new HashMap();
    }

    public synchronized DataRewinder a(Object r6) {
        monitor-enter(this);
        Preconditions.d(r6);     // Catch: Throwable -> L11
        DataRewinder.Factory r3 = (DataRewinder.Factory) this.f24581a.get(r6.getClass());     // Catch: Throwable -> L11
        if (r3 != null) goto L13;
        Iterator r4 = this.f24581a.values().iterator();     // Catch: Throwable -> L11
    L7:
        if (r4.hasNext() == false) goto L13;
        DataRewinder.Factory r5 = (DataRewinder.Factory) r4.next();     // Catch: Throwable -> L11
        if (r5.a().isAssignableFrom(r6.getClass()) == false) goto L7;
        r3 = r5;
    L13:
        if (r3 != null) goto L15;
        r3 = f24580b;     // Catch: Throwable -> L11
    L15:
        DataRewinder r7 = r3.b(r6);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r7;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized void b(DataRewinder.Factory r3) {
        monitor-enter(this);
        this.f24581a.put(r3.a(), r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
