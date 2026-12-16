package com.bumptech.glide.load.resource.transcode;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TranscoderRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f25320a;

    private static final class Entry<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class f25321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f25322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ResourceTranscoder f25323c;

        Entry(Class r3, Class r4, ResourceTranscoder r5) {
            this.f25321a = r3;
            this.f25322b = r4;
            this.f25323c = r5;
        }

        public boolean a(Class r3, Class r4) {
            if (this.f25321a.isAssignableFrom(r3) == true) goto L5;
            return false;
        L5:
            if (r4.isAssignableFrom(this.f25322b) == false) goto L10;
            return true;
        L10:
            return false;
        }
    }

    public TranscoderRegistry() {
        this.f25320a = new ArrayList();
    }

    public synchronized ResourceTranscoder a(Class r4, Class r5) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (r5.isAssignableFrom(r4) == false) goto L10;
        ResourceTranscoder r6 = UnitTranscoder.b();     // Catch: Throwable -> L8
        monitor-exit(this);
        return r6;
    L10:
        Iterator r3 = this.f25320a.iterator();     // Catch: Throwable -> L8
    L12:
        if (r3.hasNext() == false) goto L19;
        Entry r7 = (Entry) r3.next();     // Catch: Throwable -> L8
        if (r7.a(r4, r5) == false) goto L12;
        ResourceTranscoder r8 = r7.f25323c;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r8;
    L19:
        throw new IllegalArgumentException("No transcoder registered to transcode from " + r4 + " to " + r5);     // Catch: Throwable -> L8
    }

    public synchronized List b(Class r5, Class r6) {
        monitor-enter(this);
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L8
        if (r6.isAssignableFrom(r5) == false) goto L10;
        r3.add(r6);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r3;
    L10:
        Iterator r4 = this.f25320a.iterator();     // Catch: Throwable -> L8
    L12:
        if (r4.hasNext() == false) goto L19;
        Entry r7 = (Entry) r4.next();     // Catch: Throwable -> L8
        if (r7.a(r5, r6) == false) goto L12;
        if (r3.contains(r7.f25322b) == true) goto L12;
        r3.add(r7.f25322b);     // Catch: Throwable -> L8
        goto L12
    L19:
        monitor-exit(this);
        return r3;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void c(Class r3, Class r4, ResourceTranscoder r5) {
        monitor-enter(this);
        this.f25320a.add(new Entry(r3, r4, r5));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
