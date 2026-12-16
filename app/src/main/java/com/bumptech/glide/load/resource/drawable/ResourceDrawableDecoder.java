package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceDrawableDecoder implements ResourceDecoder<Uri, Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Option f25259b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25260a;

    static {
        f25259b = Option.e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");
    }

    public ResourceDrawableDecoder(Context r3) {
        this.f25260a = r3.getApplicationContext();
    }

    private Context d(Uri r4, String r5) {
        if (r5.equals(this.f25260a.getPackageName()) == true) goto L5;
        return this.f25260a.createPackageContext(r5, 0);
    L8:
        e = move-exception;
        if (r5.contains(this.f25260a.getPackageName()) == false) goto L14;
        return this.f25260a;
    L14:
        throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + r4, e);
    L5:
        return this.f25260a;
    }

    private int e(Uri r5) {
        return Integer.parseInt(r5.getPathSegments().get(0));
    L5:
        e = move-exception;
        throw new IllegalArgumentException("Unrecognized Uri format: " + r5, e);
    }

    private int f(Context r5, Uri r6) {
        List<String> r3 = r6.getPathSegments();
        String r4 = r6.getAuthority();
        String r7 = r3.get(0);
        String r8 = r3.get(1);
        int r9 = r5.getResources().getIdentifier(r8, r7, r4);
        if (r9 != 0) goto L5;
        r9 = Resources.getSystem().getIdentifier(r8, r7, "android");
    L5:
        if (r9 == 0) goto L8;
        return r9;
    L8:
        throw new IllegalArgumentException("Failed to find resource id for: " + r6);
    }

    private int g(Context r4, Uri r5) {
        List<String> r3 = r5.getPathSegments();
        if (r3.size() != 2) goto L7;
        return f(r4, r5);
    L7:
        if (r3.size() != 1) goto L11;
        return e(r5);
    L11:
        throw new IllegalArgumentException("Unrecognized Uri format: " + r5);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, Options r4) {
        return h((Uri) r3, r4);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ Resource b(Object r3, int r4, int r5, Options r6) {
        return c((Uri) r3, r4, r5, r6);
    }

    public Resource c(Uri r3, int r4, int r5, Options r6) {
        String r7 = r3.getAuthority();
        if (TextUtils.isEmpty(r7) == true) goto L14;
        Context r8 = d(r3, r7);
        int r9 = g(r8, r3);
        if (((String) Preconditions.d(r7)).equals(this.f25260a.getPackageName()) == false) goto L7;
        Resources.Theme r10 = (Resources.Theme) r6.c(f25259b);
    L8:
        if (r10 != null) goto L10;
        Drawable r11 = DrawableDecoderCompat.b(this.f25260a, r8, r9);
    L12:
        return NonOwnedDrawableResource.c(r11);
    L10:
        r11 = DrawableDecoderCompat.a(this.f25260a, r9, r10);
        goto L12
    L7:
        r10 = null;
        goto L8
    L14:
        throw new IllegalStateException("Package name for " + r3 + " is null or empty");
    }

    public boolean h(Uri r3, Options r4) {
        String r5 = r3.getScheme();
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.equals("android.resource") == false) goto L10;
        return true;
    L10:
        return false;
    }
}
