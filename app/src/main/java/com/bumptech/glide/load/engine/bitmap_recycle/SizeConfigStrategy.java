package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.media3.effect.x2;
import com.bumptech.glide.util.Util;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(19)
public class SizeConfigStrategy implements LruPoolStrategy {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f24878d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f24879e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f24880f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f24881g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f24882h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KeyPool f24883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GroupedLinkedMap f24884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f24885c;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.bitmap_recycle.SizeConfigStrategy$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24886a = null;

        static {
            int[] r3 = new int[Bitmap.Config.values().length];
            f24886a = r3;
            r3[Bitmap.Config.ARGB_8888.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f24886a[Bitmap.Config.RGB_565.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f24886a[Bitmap.Config.ARGB_4444.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f24886a[Bitmap.Config.ALPHA_8.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    @VisibleForTesting
    static final class Key implements Poolable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KeyPool f24887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f24889c;

        public Key(KeyPool r3) {
            this.f24887a = r3;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public void a() {
            this.f24887a.c(this);
        }

        public void b(int r3, Bitmap.Config r4) {
            this.f24888b = r3;
            this.f24889c = r4;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof Key) == false) goto L10;
            Key r5 = (Key) r4;
            if (this.f24888b != r5.f24888b) goto L10;
            if (Util.e(this.f24889c, r5.f24889c) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            int r3 = this.f24888b * 31;
            Bitmap.Config r4 = this.f24889c;
            if (r4 == null) goto L5;
            int r5 = r4.hashCode();
        L7:
            return r3 + r5;
        L5:
            r5 = 0;
            goto L7
        }

        public String toString() {
            return SizeConfigStrategy.h(this.f24888b, this.f24889c);
        }
    }

    @VisibleForTesting
    static class KeyPool extends BaseKeyPool<Key> {
        KeyPool() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        protected /* bridge */ /* synthetic */ Poolable a() {
            return d();
        }

        protected Key d() {
            return new Key(this);
        }

        public Key e(int r3, Bitmap.Config r4) {
            Key r5 = (Key) b();
            r5.b(r3, r4);
            return r5;
        }
    }

    static {
        Bitmap.Config[] r3 = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT < 26) goto L5;
        r3 = (Bitmap.Config[]) Arrays.copyOf(r3, 3);
        r3[r3.length - 1] = x2.a();
    L5:
        f24878d = r3;
        f24879e = r3;
        f24880f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f24881g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f24882h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public SizeConfigStrategy() {
        this.f24883a = new KeyPool();
        this.f24884b = new GroupedLinkedMap();
        this.f24885c = new HashMap();
    }

    private void f(Integer r4, Bitmap r5) {
        NavigableMap r3 = j(r5.getConfig());
        Integer r6 = (Integer) r3.get(r4);
        if (r6 == null) goto L11;
        if (r6.intValue() != 1) goto L8;
        r3.remove(r4);
        return;
    L8:
        r3.put(r4, Integer.valueOf(r6.intValue() - 1));
        return;
    L11:
        throw new NullPointerException("Tried to decrement empty size, size: " + r4 + ", removed: " + e(r5) + ", this: " + this);
    }

    private Key g(int r9, Bitmap.Config r10) {
        Key r3 = this.f24883a.e(r9, r10);
        Bitmap.Config[] r4 = i(r10);
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L18;
        Bitmap.Config r7 = r4[r6];
        Integer r8 = (Integer) j(r7).ceilingKey(Integer.valueOf(r9));
        if (r8 == null) goto L17;
        if (r8.intValue() > (r9 * 8)) goto L17;
        if (r8.intValue() != r9) goto L15;
        if (r7 != null) goto L14;
        if (r10 == null) goto L18;
    L14:
        if (r7.equals(r10) == true) goto L18;
    L15:
        this.f24883a.c(r3);
        return this.f24883a.e(r8.intValue(), r7);
    L17:
        r6 = r6 + 1;
    L18:
        return r3;
    }

    static String h(int r3, Bitmap.Config r4) {
        return "[" + r3 + "](" + r4 + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
    L8:
        int r4 = AnonymousClass1.f24886a[r3.ordinal()];
        if (r4 == 1) goto L25;
        if (r4 == 2) goto L23;
        if (r4 == 3) goto L21;
        if (r4 == 4) goto L19;
        return new Bitmap.Config[]{r3};
    L19:
        return f24882h;
    L21:
        return f24881g;
    L23:
        return f24880f;
    L25:
        return f24878d;
    L5:
        if (x2.a().equals(r3) == false) goto L8;
        return f24879e;
    }

    private NavigableMap j(Bitmap.Config r3) {
        NavigableMap r4 = (NavigableMap) this.f24885c.get(r3);
        if (r4 != null) goto L6;
        TreeMap r5 = new TreeMap();
        this.f24885c.put(r3, r5);
        return r5;
    L6:
        return r4;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String a(int r3, int r4, Bitmap.Config r5) {
        return h(Util.h(r3, r4, r5), r5);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public int b(Bitmap r3) {
        return Util.i(r3);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public void c(Bitmap r4) {
        int r3 = Util.i(r4);
        Key r5 = this.f24883a.e(r3, r4.getConfig());
        this.f24884b.d(r5, r4);
        NavigableMap r6 = j(r4.getConfig());
        Integer r7 = (Integer) r6.get(Integer.valueOf(r5.f24888b));
        Integer r8 = Integer.valueOf(r5.f24888b);
        int r9 = 1;
        if (r7 == null) goto L6;
        r9 = 1 + r7.intValue();
    L6:
        r6.put(r8, Integer.valueOf(r9));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap d(int r3, int r4, Bitmap.Config r5) {
        Key r6 = g(Util.h(r3, r4, r5), r5);
        Bitmap r7 = (Bitmap) this.f24884b.a(r6);
        if (r7 == null) goto L5;
        f(Integer.valueOf(r6.f24888b), r7);
        r7.reconfigure(r3, r4, r5);
    L5:
        return r7;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String e(Bitmap r3) {
        return h(Util.i(r3), r3.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap removeLast() {
        Bitmap r3 = (Bitmap) this.f24884b.f();
        if (r3 == null) goto L5;
        f(Integer.valueOf(Util.i(r3)), r3);
    L5:
        return r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("SizeConfigStrategy{groupedMap=");
        r3.append(this.f24884b);
        r3.append(", sortedSizes=(");
        Iterator r4 = this.f24885c.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        Map.Entry r5 = (Map.Entry) r4.next();
        r3.append(r5.getKey());
        r3.append('[');
        r3.append(r5.getValue());
        r3.append("], ");
        goto L4
    L7:
        if (this.f24885c.isEmpty() == true) goto L9;
        r3.replace(r3.length() - 2, r3.length(), "");
    L9:
        r3.append(")}");
        return r3.toString();
    }
}
