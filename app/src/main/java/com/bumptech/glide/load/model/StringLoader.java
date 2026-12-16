package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.bumptech.glide.load.Options;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class StringLoader<Data> implements ModelLoader<String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ModelLoader f25075a;

    public static final class AssetFileDescriptorFactory implements ModelLoaderFactory<String, AssetFileDescriptor> {
        public AssetFileDescriptorFactory() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r4) {
            return new StringLoader(r4.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class FileDescriptorFactory implements ModelLoaderFactory<String, ParcelFileDescriptor> {
        public FileDescriptorFactory() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r4) {
            return new StringLoader(r4.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class StreamFactory implements ModelLoaderFactory<String, InputStream> {
        public StreamFactory() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r4) {
            return new StringLoader(r4.d(Uri.class, InputStream.class));
        }
    }

    public StringLoader(ModelLoader r3) {
        this.f25075a = r3;
    }

    private static Uri e(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        if (r3.charAt(0) == '/') goto L9;
        Uri r4 = Uri.parse(r3);
        if (r4.getScheme() == null) goto L13;
        return r4;
    L13:
        return f(r3);
    L9:
        return f(r3);
    }

    private static Uri f(String r3) {
        return Uri.fromFile(new File(r3));
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
        return c((String) r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ boolean b(Object r3) {
        return d((String) r3);
    }

    public ModelLoader.LoadData c(String r3, int r4, int r5, Options r6) {
        Uri r7 = e(r3);
        if (r7 != null) goto L5;
        return null;
    L5:
        if (this.f25075a.b(r7) == true) goto L8;
        return null;
    L8:
        return this.f25075a.a(r7, r4, r5, r6);
    }

    public boolean d(String r3) {
        return true;
    }
}
