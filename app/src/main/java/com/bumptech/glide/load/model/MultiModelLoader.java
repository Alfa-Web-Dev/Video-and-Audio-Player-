package com.bumptech.glide.load.model;

import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class MultiModelLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f25046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool f25047b;

    static class MultiFetcher<Data> implements DataFetcher<Data>, DataFetcher.DataCallback<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f25048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Pools.Pool f25049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f25050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Priority f25051d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DataFetcher.DataCallback f25052e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f25053f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f25054g;

        MultiFetcher(List r3, Pools.Pool r4) {
            this.f25049b = r4;
            Preconditions.c(r3);
            this.f25048a = r3;
            this.f25050c = 0;
        }

        private void f() {
            if (this.f25054g == false) goto L6;
            return;
        L6:
            if (this.f25050c >= (this.f25048a.size() - 1)) goto L9;
            this.f25050c++;
            c(this.f25051d, this.f25052e);
            return;
        L9:
            Preconditions.d(this.f25053f);
            this.f25052e.e(new GlideException("Fetch failed", new ArrayList(this.f25053f)));
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return ((DataFetcher) this.f25048a.get(0)).a();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
            List r3 = this.f25053f;
            if (r3 == null) goto L5;
            this.f25049b.release(r3);
        L5:
            this.f25053f = null;
            Iterator r4 = this.f25048a.iterator();
        L7:
            if (r4.hasNext() == false) goto L9;
            ((DataFetcher) r4.next()).b();
            goto L7
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void c(Priority r3, DataFetcher.DataCallback r4) {
            this.f25051d = r3;
            this.f25052e = r4;
            this.f25053f = (List) this.f25049b.acquire();
            ((DataFetcher) this.f25048a.get(this.f25050c)).c(r3, this);
            if (this.f25054g == false) goto L6;
            cancel();
            return;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
            this.f25054g = true;
            Iterator r3 = this.f25048a.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ((DataFetcher) r3.next()).cancel();
            goto L4
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        public void d(Object r3) {
            if (r3 == null) goto L5;
            this.f25052e.d(r3);
            return;
        L5:
            f();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        public void e(Exception r3) {
            ((List) Preconditions.d(this.f25053f)).add(r3);
            f();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public DataSource getDataSource() {
            return ((DataFetcher) this.f25048a.get(0)).getDataSource();
        }
    }

    MultiModelLoader(List r3, Pools.Pool r4) {
        this.f25046a = r3;
        this.f25047b = r4;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public ModelLoader.LoadData a(Object r8, int r9, int r10, Options r11) {
        int r3 = this.f25046a.size();
        ArrayList r4 = new ArrayList(r3);
        int r5 = 0;
        Key r6 = null;
    L3:
        if (r5 >= r3) goto L11;
        ModelLoader r7 = (ModelLoader) this.f25046a.get(r5);
        if (r7.b(r8) == false) goto L9;
        ModelLoader.LoadData r12 = r7.a(r8, r9, r10, r11);
        if (r12 == null) goto L9;
        r6 = r12.f25039a;
        r4.add(r12.f25041c);
    L9:
        r5 = r5 + 1;
        goto L3
    L11:
        if (r4.isEmpty() == true) goto L15;
        if (r6 == null) goto L15;
        return new ModelLoader.LoadData(r6, new MultiFetcher(r4, this.f25047b));
    L15:
        return null;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public boolean b(Object r3) {
        Iterator r4 = this.f25046a.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (((ModelLoader) r4.next()).b(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f25046a.toArray()) + '}';
    }
}
