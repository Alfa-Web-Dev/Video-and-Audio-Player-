package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class LruCache implements Cache {
    final android.util.LruCache<String, BitmapAndSize> cache;

    static final class BitmapAndSize {
        final Bitmap bitmap;
        final int byteCount;

        BitmapAndSize(Bitmap r3, int r4) {
            this.bitmap = r3;
            this.byteCount = r4;
        }
    }

    public LruCache(@NonNull Context r3) {
        this(Utils.calculateMemoryCacheSize(r3));
    }

    @Override // com.squareup.picasso.Cache
    public void clear() {
        this.cache.evictAll();
    }

    @Override // com.squareup.picasso.Cache
    public void clearKeyUri(String r5) {
        Iterator<String> r3 = this.cache.snapshot().keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L12;
        String r4 = r3.next();
        if (r4.startsWith(r5) == false) goto L4;
        if (r4.length() <= r5.length()) goto L4;
        if (r4.charAt(r5.length()) != '\n') goto L4;
        this.cache.remove(r4);
        goto L4
    }

    public int evictionCount() {
        return this.cache.evictionCount();
    }

    @Override // com.squareup.picasso.Cache
    @Nullable
    public Bitmap get(@NonNull String r3) {
        BitmapAndSize r4 = this.cache.get(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.bitmap;
    }

    public int hitCount() {
        return this.cache.hitCount();
    }

    @Override // com.squareup.picasso.Cache
    public int maxSize() {
        return this.cache.maxSize();
    }

    public int missCount() {
        return this.cache.missCount();
    }

    public int putCount() {
        return this.cache.putCount();
    }

    @Override // com.squareup.picasso.Cache
    public void set(@NonNull String r4, @NonNull Bitmap r5) {
        if (r4 == null) goto L11;
        if (r5 == null) goto L11;
        int r3 = Utils.getBitmapBytes(r5);
        if (r3 <= maxSize()) goto L8;
        this.cache.remove(r4);
        return;
    L8:
        this.cache.put(r4, new BitmapAndSize(r5, r3));
        return;
    L11:
        throw new NullPointerException("key == null || bitmap == null");
    }

    @Override // com.squareup.picasso.Cache
    public int size() {
        return this.cache.size();
    }

    public LruCache(final int r3) {
        this.cache = new AnonymousClass1(this, r3);
    }
}
