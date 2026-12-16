package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.core.util.Pools;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DecodePath<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f24709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f24710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ResourceTranscoder f24711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Pools.Pool f24712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f24713e;

    interface DecodeCallback<ResourceType> {
        Resource a(Resource r3);
    }

    public DecodePath(Class r3, Class r4, Class r5, List r6, ResourceTranscoder r7, Pools.Pool r8) {
        this.f24709a = r3;
        this.f24710b = r6;
        this.f24711c = r7;
        this.f24712d = r8;
        this.f24713e = "Failed DecodePath{" + r3.getSimpleName() + "->" + r4.getSimpleName() + "->" + r5.getSimpleName() + "}";
    }

    private Resource b(DataRewinder r8, int r9, int r10, Options r11) {
        List r6 = (List) Preconditions.d(this.f24712d.acquire());
        Resource r12 = c(r8, r9, r10, r11, r6);     // Catch: Throwable -> L6
        this.f24712d.release(r6);
        return r12;
    L6:
        th = move-exception;
        this.f24712d.release(r6);
        throw th;
    }

    private Resource c(DataRewinder r9, int r10, int r11, Options r12, List r13) {
        int r3 = this.f24710b.size();
        Resource r4 = null;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L21;
        ResourceDecoder r6 = (ResourceDecoder) this.f24710b.get(r5);
    L11:
        e = move-exception;
        if (Log.isLoggable("DecodePath", 2) == false) goto L17;
        Log.v("DecodePath", "Failed to decode data for " + r6, e);
    L17:
        r13.add(e);
    L18:
        if (r4 != null) goto L21;
        r5 = r5 + 1;
        goto L3
    L6:
        if (r6.a(r9.a(), r12) == false) goto L18;
        r4 = r6.b(r9.a(), r10, r11, r12);     // Catch: OutOfMemoryError -> L9 Throwable -> L11 IOException -> L13
    L21:
        if (r4 == null) goto L24;
        return r4;
    L24:
        throw new GlideException(this.f24713e, new ArrayList(r13));
    }

    public Resource a(DataRewinder r3, int r4, int r5, Options r6, DecodeCallback r7) {
        Resource r8 = r7.a(b(r3, r4, r5, r6));
        return this.f24711c.a(r8, r6);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f24709a + ", decoders=" + this.f24710b + ", transcoder=" + this.f24711c + '}';
    }
}
