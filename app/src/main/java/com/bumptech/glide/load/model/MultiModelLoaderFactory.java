package com.bumptech.glide.load.model;

import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class MultiModelLoaderFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Factory f25055e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ModelLoader f25056f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f25057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Factory f25058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f25059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Pools.Pool f25060d;

    private static class EmptyModelLoader implements ModelLoader<Object, Object> {
        EmptyModelLoader() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoader
        public ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
            return null;
        }

        @Override // com.bumptech.glide.load.model.ModelLoader
        public boolean b(Object r3) {
            return false;
        }
    }

    private static class Entry<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f25061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f25062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ModelLoaderFactory f25063c;

        public Entry(Class r3, Class r4, ModelLoaderFactory r5) {
            this.f25061a = r3;
            this.f25062b = r4;
            this.f25063c = r5;
        }

        public boolean a(Class r3) {
            return this.f25061a.isAssignableFrom(r3);
        }

        public boolean b(Class r3, Class r4) {
            if (a(r3) == true) goto L5;
            return false;
        L5:
            if (this.f25062b.isAssignableFrom(r4) == false) goto L10;
            return true;
        L10:
            return false;
        }
    }

    static class Factory {
        Factory() {
        }

        public MultiModelLoader a(List r3, Pools.Pool r4) {
            return new MultiModelLoader(r3, r4);
        }
    }

    static {
        f25055e = new Factory();
        f25056f = new EmptyModelLoader();
    }

    public MultiModelLoaderFactory(Pools.Pool r3) {
        this(r3, f25055e);
    }

    private void a(Class r3, Class r4, ModelLoaderFactory r5, boolean r6) {
        Entry r7 = new Entry(r3, r4, r5);
        List r8 = this.f25057a;
        if (r6 == false) goto L5;
        int r9 = r8.size();
    L6:
        r8.add(r9, r7);
        return;
    L5:
        r9 = 0;
        goto L6
    }

    private ModelLoader c(Entry r3) {
        return (ModelLoader) Preconditions.d(r3.f25063c.d(this));
    }

    private static ModelLoader f() {
        return f25056f;
    }

    synchronized void b(Class r3, Class r4, ModelLoaderFactory r5) {
        monitor-enter(this);
        a(r3, r4, r5, true);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized ModelLoader d(Class r8, Class r9) {
        monitor-enter(this);
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L12
        Iterator r4 = this.f25057a.iterator();     // Catch: Throwable -> L12
        boolean r5 = false;
    L5:
        if (r4.hasNext() == false) goto L15;
        Entry r6 = (Entry) r4.next();     // Catch: Throwable -> L12
        if (this.f25059c.contains(r6) == true) goto L8;
        if (r6.b(r8, r9) == false) goto L5;
        this.f25059c.add(r6);     // Catch: Throwable -> L12
        r3.add(c(r6));     // Catch: Throwable -> L12
        this.f25059c.remove(r6);     // Catch: Throwable -> L12
        goto L5
    L8:
        r5 = true;
        goto L5
    L15:
        if (r3.size() <= 1) goto L20;
        MultiModelLoader r10 = this.f25058b.a(r3, this.f25060d);     // Catch: Throwable -> L12
        monitor-exit(this);
        return r10;
    L20:
        if (r3.size() != 1) goto L24;
        ModelLoader r11 = (ModelLoader) r3.get(0);     // Catch: Throwable -> L12
        monitor-exit(this);
        return r11;
    L24:
        if (r5 == false) goto L29;
        ModelLoader r12 = f();     // Catch: Throwable -> L12
        monitor-exit(this);
        return r12;
    L29:
        throw new Registry.NoModelLoaderAvailableException(r8, r9);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        this.f25059c.clear();     // Catch: Throwable -> L32
        throw th;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    }

    synchronized List e(Class r5) {
        monitor-enter(this);
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L13
        Iterator r4 = this.f25057a.iterator();     // Catch: Throwable -> L13
    L5:
        if (r4.hasNext() == false) goto L15;
        Entry r6 = (Entry) r4.next();     // Catch: Throwable -> L13
        if (this.f25059c.contains(r6) == true) goto L5;
        if (r6.a(r5) == false) goto L5;
        this.f25059c.add(r6);     // Catch: Throwable -> L13
        r3.add(c(r6));     // Catch: Throwable -> L13
        this.f25059c.remove(r6);     // Catch: Throwable -> L13
        goto L5
    L15:
        monitor-exit(this);
        return r3;
    L13:
        th = move-exception;
        this.f25059c.clear();     // Catch: Throwable -> L19
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    synchronized List g(Class r5) {
        monitor-enter(this);
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L12
        Iterator r4 = this.f25057a.iterator();     // Catch: Throwable -> L12
    L5:
        if (r4.hasNext() == false) goto L14;
        Entry r6 = (Entry) r4.next();     // Catch: Throwable -> L12
        if (r3.contains(r6.f25062b) == true) goto L5;
        if (r6.a(r5) == false) goto L5;
        r3.add(r6.f25062b);     // Catch: Throwable -> L12
        goto L5
    L14:
        monitor-exit(this);
        return r3;
    L12:
        th = move-exception;
        throw th;
    }

    MultiModelLoaderFactory(Pools.Pool r3, Factory r4) {
        this.f25057a = new ArrayList();
        this.f25059c = new HashSet();
        this.f25060d = r3;
        this.f25058b = r4;
    }
}
