package com.bumptech.glide.load.model.stream;

import android.text.TextUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.Headers;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseGlideUrlLoader<Model> implements ModelLoader<Model, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ModelLoader f25086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ModelCache f25087b;

    private static List c(Collection r3) {
        ArrayList r4 = new ArrayList(r3.size());
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(new GlideUrl((String) r5.next()));
        goto L4
    L6:
        return r4;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public ModelLoader.LoadData a(Object r4, int r5, int r6, Options r7) {
        ModelCache r3 = this.f25087b;
        if (r3 == null) goto L5;
        GlideUrl r8 = (GlideUrl) r3.a(r4, r5, r6);
    L6:
        if (r8 != null) goto L14;
        String r9 = f(r4, r5, r6, r7);
        if (TextUtils.isEmpty(r9) == false) goto L10;
        return null;
    L10:
        GlideUrl r10 = new GlideUrl(r9, e(r4, r5, r6, r7));
        ModelCache r11 = this.f25087b;
        if (r11 == null) goto L13;
        r11.b(r4, r5, r6, r10);
    L13:
        r8 = r10;
    L14:
        List r12 = d(r4, r5, r6, r7);
        ModelLoader.LoadData r13 = this.f25086a.a(r8, r5, r6, r7);
        if (r13 != null) goto L17;
    L21:
        return r13;
    L17:
        if (r12.isEmpty() == true) goto L21;
        return new ModelLoader.LoadData(r13.f25039a, c(r12), r13.f25041c);
    L5:
        r8 = null;
        goto L6
    }

    protected List d(Object r3, int r4, int r5, Options r6) {
        return Collections.EMPTY_LIST;
    }

    protected Headers e(Object r3, int r4, int r5, Options r6) {
        return Headers.f25019b;
    }

    protected abstract String f(Object r3, int r4, int r5, Options r6);
}
