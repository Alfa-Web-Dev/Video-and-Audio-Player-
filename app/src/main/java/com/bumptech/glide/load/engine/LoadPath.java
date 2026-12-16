package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LoadPath<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f24805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool f24806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f24807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f24808d;

    public LoadPath(Class r3, Class r4, Class r5, List r6, Pools.Pool r7) {
        this.f24805a = r3;
        this.f24806b = r7;
        this.f24807c = (List) Preconditions.c(r6);
        this.f24808d = "Failed LoadPath{" + r3.getSimpleName() + "->" + r4.getSimpleName() + "->" + r5.getSimpleName() + "}";
    }

    private Resource b(DataRewinder r12, Options r13, int r14, int r15, DecodePath.DecodeCallback r16, List r17) {
        int r3 = this.f24807c.size();
        int r4 = 0;
        Resource r5 = null;
    L3:
        if (r4 >= r3) goto L12;
        r5 = ((DecodePath) this.f24807c.get(r4)).a(r12, r14, r15, r13, r16);     // Catch: GlideException -> L7
    L9:
        if (r5 != null) goto L12;
        r4 = r4 + 1;
    L7:
        e = move-exception;
        r17.add(e);
    L12:
        if (r5 == null) goto L15;
        return r5;
    L15:
        throw new GlideException(this.f24808d, new ArrayList(r17));
    }

    public Resource a(DataRewinder r9, Options r10, int r11, int r12, DecodePath.DecodeCallback r13) {
        List r7 = (List) Preconditions.d(this.f24806b.acquire());
        Resource r14 = b(r9, r10, r11, r12, r13, r7);     // Catch: Throwable -> L6
        this.f24806b.release(r7);
        return r14;
    L6:
        th = move-exception;
        this.f24806b.release(r7);
        throw th;
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f24807c.toArray()) + '}';
    }
}
