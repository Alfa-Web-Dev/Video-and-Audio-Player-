package com.bumptech.glide.load.model;

import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Util;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class ModelCache<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LruCache f25033a;

    @VisibleForTesting
    static final class ModelKey<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue f25035d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f25036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f25037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f25038c;

        static {
            f25035d = Util.g(0);
        }

        private ModelKey() {
        }

        static ModelKey a(Object r3, int r4, int r5) {
            Queue r6 = f25035d;
            monitor-enter(r6);
            ModelKey r7 = (ModelKey) r6.poll();     // Catch: Throwable -> L10
            monitor-exit(r6);     // Catch: Throwable -> L10
            if (r7 != null) goto L8;
            r7 = new ModelKey();
        L8:
            r7.b(r3, r4, r5);
            return r7;
        L10:
            th = move-exception;
            throw th;
        }

        private void b(Object r3, int r4, int r5) {
            this.f25038c = r3;
            this.f25037b = r4;
            this.f25036a = r5;
        }

        public void c() {
            Queue r3 = f25035d;
            monitor-enter(r3);
            r3.offer(this);     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof ModelKey) == false) goto L12;
            ModelKey r5 = (ModelKey) r4;
            if (this.f25037b != r5.f25037b) goto L12;
            if (this.f25036a != r5.f25036a) goto L12;
            if (this.f25038c.equals(r5.f25038c) == false) goto L12;
            return true;
        L12:
            return false;
        }

        public int hashCode() {
            return (((this.f25036a * 31) + this.f25037b) * 31) + this.f25038c.hashCode();
        }
    }

    public ModelCache(final long r3) {
        this.f25033a = new AnonymousClass1(this, r3);
    }

    public Object a(Object r3, int r4, int r5) {
        ModelKey r6 = ModelKey.a(r3, r4, r5);
        Object r7 = this.f25033a.h(r6);
        r6.c();
        return r7;
    }

    public void b(Object r3, int r4, int r5, Object r6) {
        ModelKey r7 = ModelKey.a(r3, r4, r5);
        this.f25033a.k(r7, r6);
    }
}
