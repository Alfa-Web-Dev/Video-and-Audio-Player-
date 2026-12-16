package com.google.android.libraries.ads.mobile.sdk.common;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/Image;", "", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/net/Uri;", "uri", "", "scale", "<init>", "(Landroid/graphics/drawable/Drawable;Landroid/net/Uri;D)V", "a", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "c", "D", "getScale", "()D", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class Image {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f33707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f33708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f33709c;

    public Image(Drawable r3, Uri r4, double r5) {
        Intrinsics.h(r4, "uri");
        this.f33707a = r3;
        this.f33708b = r4;
        this.f33709c = r5;
    }

    public final Drawable a() {
        return this.f33707a;
    }
}
