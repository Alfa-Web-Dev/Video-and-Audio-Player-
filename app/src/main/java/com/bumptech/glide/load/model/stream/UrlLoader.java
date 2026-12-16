package com.bumptech.glide.load.model.stream;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class UrlLoader implements ModelLoader<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ModelLoader f25112a;

    public static class StreamFactory implements ModelLoaderFactory<URL, InputStream> {
        public StreamFactory() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r4) {
            return new UrlLoader(r4.d(GlideUrl.class, InputStream.class));
        }
    }

    public UrlLoader(ModelLoader r3) {
        this.f25112a = r3;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
        return c((URL) r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ boolean b(Object r3) {
        return d((URL) r3);
    }

    public ModelLoader.LoadData c(URL r3, int r4, int r5, Options r6) {
        return this.f25112a.a(new GlideUrl(r3), r4, r5, r6);
    }

    public boolean d(URL r3) {
        return true;
    }
}
