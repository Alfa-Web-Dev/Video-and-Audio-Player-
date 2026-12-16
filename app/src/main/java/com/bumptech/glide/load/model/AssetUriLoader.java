package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.FileDescriptorAssetPathFetcher;
import com.bumptech.glide.load.data.StreamAssetPathFetcher;
import com.bumptech.glide.signature.ObjectKey;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class AssetUriLoader<Data> implements ModelLoader<Uri, Data> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f24979c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f24980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetFetcherFactory f24981b;

    public interface AssetFetcherFactory<Data> {
        DataFetcher a(AssetManager r3, String r4);
    }

    public static class FileDescriptorFactory implements ModelLoaderFactory<Uri, AssetFileDescriptor>, AssetFetcherFactory<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f24982a;

        public FileDescriptorFactory(AssetManager r3) {
            this.f24982a = r3;
        }

        @Override // com.bumptech.glide.load.model.AssetUriLoader.AssetFetcherFactory
        public DataFetcher a(AssetManager r3, String r4) {
            return new FileDescriptorAssetPathFetcher(r3, r4);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r3) {
            return new AssetUriLoader(this.f24982a, this);
        }
    }

    public static class StreamFactory implements ModelLoaderFactory<Uri, InputStream>, AssetFetcherFactory<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f24983a;

        public StreamFactory(AssetManager r3) {
            this.f24983a = r3;
        }

        @Override // com.bumptech.glide.load.model.AssetUriLoader.AssetFetcherFactory
        public DataFetcher a(AssetManager r3, String r4) {
            return new StreamAssetPathFetcher(r3, r4);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r3) {
            return new AssetUriLoader(this.f24983a, this);
        }
    }

    static {
    }

    public AssetUriLoader(AssetManager r3, AssetFetcherFactory r4) {
        this.f24980a = r3;
        this.f24981b = r4;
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
        String r7 = r3.toString().substring(f24979c);
        return new ModelLoader.LoadData(new ObjectKey(r3), this.f24981b.a(this.f24980a, r7));
    }

    public boolean d(Uri r3) {
        if ("file".equals(r3.getScheme()) == true) goto L5;
    L10:
        return false;
    L5:
        if (r3.getPathSegments().isEmpty() == true) goto L10;
        if ("android_asset".equals(r3.getPathSegments().get(0)) == false) goto L10;
        return true;
    }
}
