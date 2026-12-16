package ads_mobile_sdk;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class iz extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function0 f7443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageButton f7444b;

    public iz(Context r5, String r6, jz r7) {
        Intrinsics.h(r5, "context");
        Intrinsics.h(r6, "closeButtonAsset");
        Intrinsics.h(r7, "config");
        super(r5);
        this.f7444b = new ImageButton(r5);
        Resources r3 = r5.getResources();
        Drawable r4 = null;
        if (Intrinsics.c(r6, "white") == false) goto L8;
        Drawable r8 = r3.getDrawable(R.drawable.admob_close_button_white_circle_black_cross, null);     // Catch: Resources.NotFoundException -> L16
    L6:
        r4 = r8;
        goto L11
    L8:
        if (Intrinsics.c(r6, "black") == false) goto L11;
        r8 = r3.getDrawable(R.drawable.admob_close_button_black_circle_white_cross, null);     // Catch: Resources.NotFoundException -> L16
    L11:
        if (r4 != null) goto L13;
        this.f7444b.setImageResource(android.R.drawable.btn_dialog);
    L14:
        this.f7444b.setBackgroundColor(0);
        this.f7444b.setPadding(cq0.a(r5, r7.f8223a), cq0.a(r5, 0), cq0.a(r5, r7.f8224b), cq0.a(r5, r7.f8225c));
        this.f7444b.setContentDescription("Fullscreen ad close button");
        setOnClickListener(new mi4(this));
        this.f7444b.setOnClickListener(new ni4(this));
        addView(this.f7444b, new FrameLayout.LayoutParams(cq0.a(r5, (r7.f8223a + 50) + r7.f8224b), cq0.a(r5, r7.f8225c + 50)));
        return;
    L13:
        this.f7444b.setImageDrawable(r4);
        this.f7444b.setScaleType(ImageView.ScaleType.CENTER);
        goto L14
    }

    public static final void a(iz r3, View r4) {
        Intrinsics.h(r3, "this$0");
        Function0 r5 = r3.f7443a;
        if (r5 == null) goto L6;
        r5.invoke();
        return;
    }

    public static final void b(iz r3, View r4) {
        Intrinsics.h(r3, "this$0");
        Function0 r5 = r3.f7443a;
        if (r5 == null) goto L6;
        r5.invoke();
        return;
    }
}
