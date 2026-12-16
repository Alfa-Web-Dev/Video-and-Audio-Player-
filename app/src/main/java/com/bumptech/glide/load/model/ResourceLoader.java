package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.Options;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceLoader<Data> implements ModelLoader<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ModelLoader f25064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f25065b;

    public static final class AssetFileDescriptorFactory implements ModelLoaderFactory<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f25066a;

        public AssetFileDescriptorFactory(Resources r3) {
            this.f25066a = r3;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r5) {
            return new ResourceLoader(this.f25066a, r5.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    @Deprecated
    public static class FileDescriptorFactory implements ModelLoaderFactory<Integer, ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f25067a;

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r5) {
            return new ResourceLoader(this.f25067a, r5.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class StreamFactory implements ModelLoaderFactory<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f25068a;

        public StreamFactory(Resources r3) {
            this.f25068a = r3;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r5) {
            return new ResourceLoader(this.f25068a, r5.d(Uri.class, InputStream.class));
        }
    }

    public static class UriFactory implements ModelLoaderFactory<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f25069a;

        public UriFactory(Resources r3) {
            this.f25069a = r3;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r3) {
            return new ResourceLoader(this.f25069a, UnitModelLoader.c());
        }
    }

    public ResourceLoader(Resources r3, ModelLoader r4) {
        this.f25065b = r3;
        this.f25064a = r4;
    }

    private Uri d(Integer r5) {
        return Uri.parse("android.resource://" + this.f25065b.getResourcePackageName(r5.intValue()) + '/' + this.f25065b.getResourceTypeName(r5.intValue()) + '/' + this.f25065b.getResourceEntryName(r5.intValue()));
    L4:
        e = move-exception;
        if (Log.isLoggable("ResourceLoader", 5) == false) goto L12;
        Log.w("ResourceLoader", "Received invalid resource id: " + r5, e);
        return null;
    L12:
        return null;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
        return c((Integer) r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ boolean b(Object r3) {
        return e((Integer) r3);
    }

    public ModelLoader.LoadData c(Integer r3, int r4, int r5, Options r6) {
        Uri r7 = d(r3);
        if (r7 != null) goto L7;
        return null;
    L7:
        return this.f25064a.a(r7, r4, r5, r6);
    }

    public boolean e(Integer r3) {
        return true;
    }
}
