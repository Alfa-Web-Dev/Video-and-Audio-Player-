package com.bumptech.glide.load;

import android.content.Context;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class MultiTransformation<T> implements Transformation<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection f24563b;

    public MultiTransformation(Transformation... r3) {
        if (r3.length == 0) goto L7;
        this.f24563b = Arrays.asList(r3);
        return;
    L7:
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource a(Context r5, Resource r6, int r7, int r8) {
        Iterator r3 = this.f24563b.iterator();
        Resource r4 = r6;
    L4:
        if (r3.hasNext() == false) goto L13;
        Resource r9 = ((Transformation) r3.next()).a(r5, r4, r7, r8);
        if (r4 == null) goto L12;
        if (r4.equals(r6) == true) goto L12;
        if (r4.equals(r9) == true) goto L12;
        r4.recycle();
    L12:
        r4 = r9;
        goto L4
    L13:
        return r4;
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        Iterator r4 = this.f24563b.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((Transformation) r4.next()).b(r3);
        goto L4
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r3) {
        if ((r3 instanceof MultiTransformation) == true) goto L5;
        return false;
    L5:
        return this.f24563b.equals(((MultiTransformation) r3).f24563b);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f24563b.hashCode();
    }
}
