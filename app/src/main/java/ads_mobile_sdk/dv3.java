package ads_mobile_sdk;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.ads.mobile.sdk.nativead.MediaView;
import com.inmobi.media.core.config.models.AdConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes.dex */
public final class dv3 extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f3228f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaView f3230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f3231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f3233e;

    static {
        f3228f = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, MathKt.d(204.0f));
    }

    public dv3(Context r4, Integer r5, String r6) {
        Intrinsics.h(r4, "context");
        Intrinsics.h(r6, "configuredFallbackColorHex");
        super(r4);
        int r7 = av3.a(r5, r6);
        this.f3229a = r7;
        MediaView r8 = new MediaView(r4);
        this.f3230b = r8;
        View r3 = new View(r4);
        this.f3231c = r3;
        if (Build.VERSION.SDK_INT < 31) goto L5;
        boolean r9 = true;
    L6:
        this.f3232d = r9;
        setBackgroundColor(r7);
        r8.setImageScaleType(ImageView.ScaleType.CENTER_CROP);
        int r10 = cq0.a(r4, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL);
        r8.setMinimumHeight(r10);
        r8.setMinimumWidth(r10);
        if (r9 == false) goto L9;
        float r11 = cq0.a(r4, 24);
        ch4.a(r8, bh4.a(r11, r11, Shader.TileMode.MIRROR));
    L10:
        addView(r8, new FrameLayout.LayoutParams(-1, -1));
        addView(r3, new FrameLayout.LayoutParams(-1, -1));
        return;
    L9:
        r8.setOnHierarchyChangeListener(new zu3(this));
        goto L10
    L5:
        r9 = false;
        goto L6
    }

    public final void a(ImageView r5) {
        Bitmap r3 = this.f3233e;
        if (r3 != null) goto L5;
        return;
    L5:
        Drawable r4 = r5.getDrawable();
        Bitmap r6 = null;
        if ((r4 instanceof BitmapDrawable) == false) goto L8;
        BitmapDrawable r7 = (BitmapDrawable) r4;
    L9:
        if (r7 == null) goto L11;
        r6 = r7.getBitmap();
    L11:
        if (r6 == r3) goto L13;
        Resources r8 = getContext().getResources();
        Intrinsics.g(r8, "getResources(...)");
        r5.setImageDrawable(new BitmapDrawable(r8, r3));
    L13:
        r5.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return;
    L8:
        r7 = null;
        goto L9
    }

    public final void a(int r3, boolean r4) {
        View r5 = this.f3231c;
        if (r4 == false) goto L5;
        ShapeDrawable r6 = new ShapeDrawable(new RectShape());
        r6.setShaderFactory(new bv3(this, r3));
    L6:
        r5.setBackground(r6);
        return;
    L5:
        r6 = null;
        goto L6
    }
}
