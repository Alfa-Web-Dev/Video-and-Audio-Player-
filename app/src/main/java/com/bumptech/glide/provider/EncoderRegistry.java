package com.bumptech.glide.provider;

import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class EncoderRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f25379a;

    private static final class Entry<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f25380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Encoder f25381b;

        Entry(Class r3, Encoder r4) {
            this.f25380a = r3;
            this.f25381b = r4;
        }

        boolean a(Class r3) {
            return this.f25380a.isAssignableFrom(r3);
        }
    }

    public EncoderRegistry() {
        this.f25379a = new ArrayList();
    }

    public synchronized void a(Class r3, Encoder r4) {
        monitor-enter(this);
        this.f25379a.add(new Entry(r3, r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized Encoder b(Class r4) {
        monitor-enter(this);
        Iterator r3 = this.f25379a.iterator();     // Catch: Throwable -> L11
    L5:
        if (r3.hasNext() == false) goto L13;
        Entry r5 = (Entry) r3.next();     // Catch: Throwable -> L11
        if (r5.a(r4) == false) goto L5;
        Encoder r6 = r5.f25381b;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r6;
    L13:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }
}
