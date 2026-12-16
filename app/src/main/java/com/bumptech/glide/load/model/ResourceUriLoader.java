package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.load.Options;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ResourceUriLoader<DataT> implements ModelLoader<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ModelLoader f25071b;

    private static final class AssetFileDescriptorFactory implements ModelLoaderFactory<Uri, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f25072a;

        AssetFileDescriptorFactory(Context r3) {
            this.f25072a = r3;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r5) {
            return new ResourceUriLoader(this.f25072a, r5.d(Integer.class, AssetFileDescriptor.class));
        }
    }

    private static final class InputStreamFactory implements ModelLoaderFactory<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f25073a;

        InputStreamFactory(Context r3) {
            this.f25073a = r3;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(MultiModelLoaderFactory r5) {
            return new ResourceUriLoader(this.f25073a, r5.d(Integer.class, InputStream.class));
        }
    }

    ResourceUriLoader(Context r3, ModelLoader r4) {
        this.f25070a = r3.getApplicationContext();
        this.f25071b = r4;
    }

    public static ModelLoaderFactory e(Context r3) {
        return new AssetFileDescriptorFactory(r3);
    }

    public static ModelLoaderFactory f(Context r3) {
        return new InputStreamFactory(r3);
    }

    private ModelLoader.LoadData g(Uri r6, int r7, int r8, Options r9) {
        int r3 = Integer.parseInt(r6.getPathSegments().get(0));     // Catch: NumberFormatException -> L8
        if (r3 != 0) goto L12;
        if (Log.isLoggable("ResourceUriLoader", 5) == false) goto L10;
        Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + r6);     // Catch: NumberFormatException -> L8
    L10:
        return null;
    L12:
        return this.f25071b.a(Integer.valueOf(r3), r7, r8, r9);
    L8:
        e = move-exception;
        if (Log.isLoggable("ResourceUriLoader", 5) == false) goto L16;
        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + r6, e);
    L16:
        return null;
    }

    private ModelLoader.LoadData h(Uri r5, int r6, int r7, Options r8) {
        List<String> r3 = r5.getPathSegments();
        String r4 = r3.get(0);
        int r9 = this.f25070a.getResources().getIdentifier(r3.get(1), r4, this.f25070a.getPackageName());
        if (r9 != 0) goto L10;
        if (Log.isLoggable("ResourceUriLoader", 5) == false) goto L11;
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + r5);
        return null;
    L11:
        return null;
    L10:
        return this.f25071b.a(Integer.valueOf(r9), r6, r7, r8);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ ModelLoader.LoadData a(Object r3, int r4, int r5, Options r6) {
        return c((Uri) r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public /* bridge */ /* synthetic */ boolean b(Object r3) {
        return d((Uri) r3);
    }

    public ModelLoader.LoadData c(Uri r4, int r5, int r6, Options r7) {
        List<String> r3 = r4.getPathSegments();
        if (r3.size() != 1) goto L7;
        return g(r4, r5, r6, r7);
    L7:
        if (r3.size() != 2) goto L11;
        return h(r4, r5, r6, r7);
    L11:
        if (Log.isLoggable("ResourceUriLoader", 5) == false) goto L15;
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + r4);
        return null;
    L15:
        return null;
    }

    public boolean d(Uri r3) {
        if ("android.resource".equals(r3.getScheme()) == true) goto L5;
        return false;
    L5:
        if (this.f25070a.getPackageName().equals(r3.getAuthority()) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
