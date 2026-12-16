package com.bumptech.glide.provider;

import com.bumptech.glide.load.ResourceDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceDecoderRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f25388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f25389b;

    private static class Entry<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f25390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f25391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ResourceDecoder f25392c;

        public Entry(Class r3, Class r4, ResourceDecoder r5) {
            this.f25390a = r3;
            this.f25391b = r4;
            this.f25392c = r5;
        }

        public boolean a(Class r3, Class r4) {
            if (this.f25390a.isAssignableFrom(r3) == true) goto L5;
            return false;
        L5:
            if (r4.isAssignableFrom(this.f25391b) == false) goto L10;
            return true;
        L10:
            return false;
        }
    }

    public ResourceDecoderRegistry() {
        this.f25388a = new ArrayList();
        this.f25389b = new HashMap();
    }

    private synchronized List c(String r3) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f25388a.contains(r3) == true) goto L8;
        this.f25388a.add(r3);     // Catch: Throwable -> L6
    L8:
        List r4 = (List) this.f25389b.get(r3);     // Catch: Throwable -> L6
        if (r4 != null) goto L11;
        r4 = new ArrayList();     // Catch: Throwable -> L6
        this.f25389b.put(r3, r4);     // Catch: Throwable -> L6
    L11:
        monitor-exit(this);
        return r4;
    }

    public synchronized void a(String r3, ResourceDecoder r4, Class r5, Class r6) {
        monitor-enter(this);
        c(r3).add(new Entry(r5, r6, r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized List b(Class r6, Class r7) {
        monitor-enter(this);
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L16
        Iterator r4 = this.f25388a.iterator();     // Catch: Throwable -> L16
    L5:
        if (r4.hasNext() == false) goto L18;
        String r5 = (String) r4.next();     // Catch: Throwable -> L16
        List r8 = (List) this.f25389b.get(r5);     // Catch: Throwable -> L16
        if (r8 == null) goto L5;
        Iterator r9 = r8.iterator();     // Catch: Throwable -> L16
    L11:
        if (r9.hasNext() == false) goto L5;
        Entry r10 = (Entry) r9.next();     // Catch: Throwable -> L16
        if (r10.a(r6, r7) == false) goto L11;
        r3.add(r10.f25392c);     // Catch: Throwable -> L16
        goto L11
    L18:
        monitor-exit(this);
        return r3;
    L16:
        th = move-exception;
        throw th;
    }

    public synchronized List d(Class r6, Class r7) {
        monitor-enter(this);
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L18
        Iterator r4 = this.f25388a.iterator();     // Catch: Throwable -> L18
    L5:
        if (r4.hasNext() == false) goto L20;
        String r5 = (String) r4.next();     // Catch: Throwable -> L18
        List r8 = (List) this.f25389b.get(r5);     // Catch: Throwable -> L18
        if (r8 == null) goto L5;
        Iterator r9 = r8.iterator();     // Catch: Throwable -> L18
    L11:
        if (r9.hasNext() == false) goto L5;
        Entry r10 = (Entry) r9.next();     // Catch: Throwable -> L18
        if (r10.a(r6, r7) == false) goto L11;
        if (r3.contains(r10.f25391b) == true) goto L11;
        r3.add(r10.f25391b);     // Catch: Throwable -> L18
        goto L11
    L20:
        monitor-exit(this);
        return r3;
    L18:
        th = move-exception;
        throw th;
    }

    public synchronized void e(List r5) {
        monitor-enter(this);
        ArrayList r3 = new ArrayList(this.f25388a);     // Catch: Throwable -> L7
        this.f25388a.clear();     // Catch: Throwable -> L7
        Iterator r4 = r5.iterator();     // Catch: Throwable -> L7
    L5:
        if (r4.hasNext() == false) goto L9;
        String r6 = (String) r4.next();     // Catch: Throwable -> L7
        this.f25388a.add(r6);     // Catch: Throwable -> L7
        goto L5
    L9:
        Iterator r7 = r3.iterator();     // Catch: Throwable -> L7
    L10:
        if (r7.hasNext() == false) goto L16;
        String r8 = (String) r7.next();     // Catch: Throwable -> L7
        if (r5.contains(r8) == true) goto L10;
        this.f25388a.add(r8);     // Catch: Throwable -> L7
        goto L10
    L16:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
