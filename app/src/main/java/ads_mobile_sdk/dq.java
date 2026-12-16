package ads_mobile_sdk;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class dq extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f3135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f3136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f3137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f3138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f3139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f3140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f3141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AdChoicesView f3142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f3143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f3144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f3145k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3146l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3147m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3148n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public bq f3149o;

    public /* synthetic */ dq(Context r3) {
        this(r3, null, 0);
    }

    public final void a(bq r9) {
        Context r3 = getContext();
        Intrinsics.g(r3, "getContext(...)");
        int r4 = cq0.a(r3, 20);
        Context r5 = getContext();
        Intrinsics.g(r5, "getContext(...)");
        int r6 = 0;
        setPaddingRelative(r4, 0, r4, cq0.a(r5, r9.f1467g));
        Context r7 = getContext();
        Intrinsics.g(r7, "getContext(...)");
        int r8 = cq0.a(r7, r9.f1461a);
        ImageView r10 = this.f3141g;
        ViewGroup.LayoutParams r11 = r10.getLayoutParams();
        if (r11 == null) goto L44;
        LinearLayout.LayoutParams r12 = (LinearLayout.LayoutParams) r11;
        r12.width = r8;
        r12.height = r8;
        r10.setLayoutParams(r12);
        LinearLayout r13 = this.f3143i;
        ViewGroup.LayoutParams r14 = r13.getLayoutParams();
        if (r14 == null) goto L42;
        LinearLayout.LayoutParams r15 = (LinearLayout.LayoutParams) r14;
        r15.height = r8;
        r13.setLayoutParams(r15);
        LinearLayout r16 = this.f3138d;
        ViewGroup.LayoutParams r17 = r16.getLayoutParams();
        if (r17 == null) goto L40;
        LinearLayout.LayoutParams r18 = (LinearLayout.LayoutParams) r17;
        Context r19 = getContext();
        Intrinsics.g(r19, "getContext(...)");
        r18.topMargin = cq0.a(r19, r9.f1462b);
        r16.setLayoutParams(r18);
        if (r9.f1463c == true) goto L11;
    L13:
        boolean r20 = false;
    L14:
        TextView r21 = this.f3144j;
        if (r20 == false) goto L17;
        int r22 = 0;
    L18:
        r21.setVisibility(r22);
        TextView r23 = this.f3144j;
        ViewGroup.LayoutParams r24 = r23.getLayoutParams();
        if (r24 == null) goto L38;
        LinearLayout.LayoutParams r25 = (LinearLayout.LayoutParams) r24;
        if (r20 == false) goto L23;
        Context r26 = getContext();
        Intrinsics.g(r26, "getContext(...)");
        int r27 = cq0.a(r26, 20);
    L24:
        r25.height = r27;
        if (r20 == false) goto L27;
        Context r28 = getContext();
        Intrinsics.g(r28, "getContext(...)");
        r6 = cq0.a(r28, r9.f1464d);
    L27:
        r25.topMargin = r6;
        r23.setLayoutParams(r25);
        TextView r29 = this.f3145k;
        ViewGroup.LayoutParams r30 = r29.getLayoutParams();
        if (r30 == null) goto L36;
        LinearLayout.LayoutParams r31 = (LinearLayout.LayoutParams) r30;
        Context r32 = getContext();
        Intrinsics.g(r32, "getContext(...)");
        r31.height = cq0.a(r32, r9.f1466f);
        Context r33 = getContext();
        Intrinsics.g(r33, "getContext(...)");
        if (r20 == false) goto L32;
        int r34 = r9.f1465e;
    L33:
        r31.topMargin = cq0.a(r33, r34);
        r29.setLayoutParams(r31);
        return;
    L32:
        r34 = 12;
        goto L33
    L36:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    L23:
        r27 = 0;
        goto L24
    L38:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    L17:
        r22 = 8;
        goto L18
    L11:
        if (this.f3146l == false) goto L13;
        r20 = true;
        goto L14
    L40:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    L42:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    L44:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    public dq(Context r17, AttributeSet r18, int r19) {
        Intrinsics.h(r17, "context");
        super(r17, r18, r19);
        TextView r3 = new TextView(r17);
        r3.setText("Ad");
        r3.setTextSize(2, 12.0f);
        r3.setTextColor(-1);
        r3.setIncludeFontPadding(false);
        r3.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        r3.setVisibility(8);
        this.f3135a = r3;
        TextView r9 = new TextView(r17);
        r9.setTextSize(2, 12.0f);
        r9.setTextColor(-1);
        r9.setIncludeFontPadding(false);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(-2, -2);
        r10.setMarginStart(cq0.a(r17, 8));
        r9.setLayoutParams(r10);
        r9.setVisibility(8);
        this.f3136b = r9;
        TextView r11 = new TextView(r17);
        r11.setTextSize(2, 12.0f);
        r11.setTextColor(-1);
        r11.setMaxLines(1);
        TextUtils.TruncateAt r12 = TextUtils.TruncateAt.END;
        r11.setEllipsize(r12);
        r11.setIncludeFontPadding(false);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(-2, -2);
        r13.setMarginStart(cq0.a(r17, 8));
        r11.setLayoutParams(r13);
        r11.setVisibility(8);
        this.f3137c = r11;
        LinearLayout r14 = new LinearLayout(r17);
        r14.setOrientation(0);
        r14.setGravity(16);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-1, -2);
        bq r16 = bq.f1457i;
        r15.topMargin = cq0.a(r17, r16.d());
        r14.setLayoutParams(r15);
        r14.addView(r3);
        r14.addView(r9);
        r14.addView(r11);
        r14.setVisibility(8);
        this.f3138d = r14;
        TextView r4 = new TextView(r17);
        r4.setTextSize(2, 14.0f);
        r4.setTextColor(-1);
        r4.setMaxLines(1);
        r4.setTypeface(Typeface.create("sans-serif-medium", 0));
        r4.setEllipsize(r12);
        r4.setIncludeFontPadding(false);
        r4.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        r4.setVisibility(8);
        this.f3139e = r4;
        LinearLayout r110 = new LinearLayout(r17);
        r110.setOrientation(1);
        r110.setGravity(16);
        r110.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        r110.addView(r4);
        r110.addView(r14);
        this.f3140f = r110;
        ImageView r5 = new ImageView(r17);
        bq r111 = bq.f1459k;
        int r112 = cq0.a(r17, r111.f());
        r5.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r5.setClipToOutline(true);
        r5.setOutlineProvider(new cq(r17));
        r5.setLayoutParams(new LinearLayout.LayoutParams(r112, r112));
        r5.setVisibility(8);
        this.f3141g = r5;
        AdChoicesView r113 = new AdChoicesView(r17);
        LinearLayout.LayoutParams r114 = new LinearLayout.LayoutParams(-2, -2);
        r114.gravity = 48;
        r114.setMarginStart(cq0.a(r17, 10));
        r113.setLayoutParams(r114);
        this.f3142h = r113;
        LinearLayout r8 = new LinearLayout(r17);
        r8.setOrientation(0);
        r8.setGravity(16);
        r8.setLayoutParams(new LinearLayout.LayoutParams(-1, cq0.a(r17, r111.f())));
        r8.addView(r5);
        r8.addView(r110);
        r8.addView(r113);
        r8.setVisibility(8);
        this.f3143i = r8;
        TextView r6 = new TextView(r17);
        r6.setTextSize(2, 14.0f);
        r6.setTextColor(-1);
        r6.setMaxLines(1);
        r6.setGravity(16);
        r6.setIncludeFontPadding(false);
        r6.setEllipsize(r12);
        r6.setVisibility(8);
        LinearLayout.LayoutParams r115 = new LinearLayout.LayoutParams(-1, 0);
        r115.topMargin = 0;
        r6.setLayoutParams(r115);
        this.f3144j = r6;
        TextView r116 = new TextView(r17);
        r116.setGravity(17);
        r116.setTextSize(2, 14.0f);
        r116.setTypeface(Typeface.create(r116.getTypeface(), 1));
        r116.setMaxLines(1);
        r116.setIncludeFontPadding(false);
        r116.setEllipsize(r12);
        int r7 = cq0.a(r17, 16);
        r116.setPadding(r7, 0, r7, 0);
        LinearLayout.LayoutParams r20 = new LinearLayout.LayoutParams(-1, cq0.a(r17, r16.e()));
        r20.topMargin = cq0.a(r17, 12);
        r116.setLayoutParams(r20);
        r116.setVisibility(8);
        this.f3145k = r116;
        this.f3149o = r16;
        setOrientation(1);
        setGravity(8388611);
        setBackground(null);
        addView(r8);
        addView(r6);
        addView(r116);
        a(-15043608);
    }

    public final void a(int r8) {
        TextView r3 = this.f3145k;
        int r4 = ViewCompat.MEASURED_STATE_MASK;
        if (ColorUtils.calculateContrast(ViewCompat.MEASURED_STATE_MASK, r8) > ColorUtils.calculateContrast(-1, r8)) goto L6;
        r4 = -1;
    L6:
        r3.setTextColor(r4);
        TextView r5 = this.f3145k;
        GradientDrawable r6 = new GradientDrawable();
        r6.setShape(0);
        r6.setColor(r8);
        Context r9 = getContext();
        Intrinsics.g(r9, "getContext(...)");
        Intrinsics.h(r9, "<this>");
        Intrinsics.h(r9, "<this>");
        DisplayMetrics r10 = r9.getResources().getDisplayMetrics();
        Intrinsics.g(r10, "getDisplayMetrics(...)");
        r6.setCornerRadius((int) Math.ceil(TypedValue.applyDimension(1, 999, r10)));
        r5.setBackground(r6);
    }
}
