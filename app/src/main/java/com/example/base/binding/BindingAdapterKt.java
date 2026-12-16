package com.example.base.binding;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\u0006\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0012\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0019\u0010\f\u001a!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u000f2\b\b\u0001\u0010\u0012\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a!\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b \u0010\f¨\u0006!"}, d2 = {"Landroid/view/View;", "view", "", "isVisible", "", "j", "(Landroid/view/View;Z)V", CampaignEx.JSON_KEY_AD_K, "f", "", "visibility", "e", "(Landroid/view/View;I)V", "targetVisibility", "a", "Landroid/widget/ImageView;", "imageView", "Landroid/graphics/Bitmap;", "image", "d", "(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V", "Landroid/view/View$OnTouchListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "g", "(Landroid/view/View;Landroid/view/View$OnTouchListener;)V", "c", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/widget/ImageView;I)V", "Landroid/view/animation/Animation;", "animation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;Landroid/view/animation/Animation;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "base_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BindingAdapterKt {
    private static final void a(final View r5, final int r6) {
        if (r6 != 0) goto L9;
        r5.animate().setListener(null);
        r5.animate().cancel();
        if (r5.getVisibility() == 0) goto L7;
        r5.setVisibility(0);
        r5.setAlpha(0.0f);
    L7:
        r5.animate().alpha(1.0f).setDuration(350).setListener(null).start();
        return;
    L9:
        r5.animate().setListener(null);
        r5.animate().cancel();
        if (r5.getVisibility() != 8) goto L12;
    L15:
        r5.setVisibility(r6);
        r5.setAlpha(0.0f);
        return;
    L12:
        if (r5.getVisibility() == 4) goto L15;
        r5.animate().alpha(0.0f).setDuration(350).setListener(new BindingAdapterKt$animateFadeVisibility$1(r5, r6)).start();
    }

    public static final void b(View r3, Animation r4) {
        Intrinsics.h(r3, "view");
        r3.setAnimation(r4);
    }

    public static final void c(View r3, int r4) {
        Intrinsics.h(r3, "view");
        if (r4 != 0) goto L6;
        r3.setBackground(null);
        return;
    L6:
        r3.setBackgroundResource(r4);
    }

    public static final void d(ImageView r3, Bitmap r4) {
        Intrinsics.h(r3, "imageView");
        if (r4 == null) goto L6;
        r3.setImageBitmap(r4);
        return;
    }

    public static final void e(View r3, int r4) {
        Intrinsics.h(r3, "view");
        a(r3, r4);
    }

    public static final void f(View r3, boolean r4) {
        Intrinsics.h(r3, "view");
        if (r4 == false) goto L5;
        int r5 = 0;
    L6:
        a(r3, r5);
        return;
    L5:
        r5 = 8;
        goto L6
    }

    public static final void g(View r3, View.OnTouchListener r4) {
        Intrinsics.h(r3, "view");
        r3.setOnTouchListener(r4);
    }

    public static final void h(ImageView r3, int r4) {
        Intrinsics.h(r3, "view");
        r3.setImageResource(r4);
    }

    public static final void i(View r3, int r4) {
        Intrinsics.h(r3, "view");
        if (r4 != 0) goto L5;
        r3.setVisibility(0);
        return;
    L5:
        if (r4 != 4) goto L7;
        r3.setVisibility(4);
        return;
    L7:
        if (r4 == 8) goto L10;
        r3.setVisibility(8);
        return;
    L10:
        r3.setVisibility(8);
    }

    public static final void j(View r3, boolean r4) {
        Intrinsics.h(r3, "view");
        if (r4 == false) goto L6;
        r3.setVisibility(0);
        return;
    L6:
        r3.setVisibility(8);
    }

    public static final void k(View r3, boolean r4) {
        Intrinsics.h(r3, "view");
        if (r4 == false) goto L6;
        r3.setVisibility(0);
        r3.setEnabled(true);
        return;
    L6:
        r3.setVisibility(4);
        r3.setEnabled(false);
    }
}
