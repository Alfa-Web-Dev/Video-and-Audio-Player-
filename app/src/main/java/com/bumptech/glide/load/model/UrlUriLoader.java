package com.bumptech.glide.load.model;

import android.net.Uri;
import com.bumptech.glide.load.Options;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class UrlUriLoader<Data> implements ModelLoader<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f25084b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ModelLoader f25085a;

    public static class StreamFactory implements ModelLoaderFactory<Uri, InputStream> {
        public StreamFactory() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r4) {
            return new UrlUriLoader(r4.d(GlideUrl.class, InputStream.class));
        }
    }

    static {
        f25084b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"http", "https"})));
    }

    public UrlUriLoader(ModelLoader r3) {
        this.f25085a = r3;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
        return c((Uri) r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ boolean b(Object r3) {
        return d((Uri) r3);
    }

    public ModelLoader.LoadData c(Uri r3, int r4, int r5, Options r6) {
        GlideUrl r7 = new GlideUrl(r3.toString());
        return this.f25085a.a(r7, r4, r5, r6);
    }

    public boolean d(Uri r3) {
        return f25084b.contains(r3.getScheme());
    }
}
