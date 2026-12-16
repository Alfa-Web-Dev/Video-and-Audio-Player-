package com.rocks.videostudio.ui.common;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0019\u001a\u00020\u0018*\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00028\u0000\"\b\b\u0000\u0010\u001b*\u00020\u0018*\u00028\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010!\u001a\u00020 *\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u00020 *\u00020#¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020 *\u00020#2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020)2\u0006\u0010(\u001a\u00020\u0004¢\u0006\u0004\b,\u0010+J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\r\u0010\u0014\u001a\u00020-¢\u0006\u0004\b\u0014\u0010/J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102R\u0017\u00107\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u00109\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b8\u00106¨\u0006:"}, d2 = {"Lcom/rocks/videostudio/ui/common/StudioUi;", "", "<init>", "()V", "Landroid/content/Context;", "", "v", "c", "(Landroid/content/Context;I)I", "", "d", "(Landroid/content/Context;F)F", "color", "radiusPx", "strokeColor", "strokePx", "Landroid/graphics/drawable/GradientDrawable;", "n", "(IFII)Landroid/graphics/drawable/GradientDrawable;", "", CmcdData.STREAMING_FORMAT_SS, "sizeSp", "", "bold", "Landroid/widget/TextView;", "p", "(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;", "T", "j", "(Landroid/widget/TextView;)Landroid/widget/TextView;", "", "colors", "", "f", "(Landroid/widget/TextView;[I)V", "Landroid/view/View;", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;)V", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/view/View;F)V", "context", "Landroid/widget/LinearLayout;", "r", "(Landroid/content/Context;)Landroid/widget/LinearLayout;", CmcdData.STREAMING_FORMAT_HLS, "Landroid/widget/LinearLayout$LayoutParams;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Landroid/widget/LinearLayout$LayoutParams;", "Landroid/widget/FrameLayout$LayoutParams;", "e", "()Landroid/widget/FrameLayout$LayoutParams;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[I", "getHOT", "()[I", "HOT", "getCOOL", "COOL", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class StudioUi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StudioUi f77458a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f77459b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f77460c = null;

    static {
        f77458a = new StudioUi();
        f77459b = new int[]{-49793, -30147};
        f77460c = new int[]{-7643914, -49793};
    }

    private StudioUi() {
    }

    public static /* synthetic */ boolean a(View r3, MotionEvent r4) {
        return l(r3, r4);
    }

    public static /* synthetic */ void b(int[] r3, View r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12) {
        g(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    private static final void g(int[] r8, View r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17) {
        Intrinsics.f(r9, "null cannot be cast to non-null type android.widget.TextView");
        TextView r18 = (TextView) r9;
        r18.getPaint().setShader(new LinearGradient(0.0f, 0.0f, r12 - r10, 0.0f, r8, null, Shader.TileMode.CLAMP));
        r18.invalidate();
    }

    private static final boolean l(View r3, MotionEvent r4) {
        int r5 = r4.getActionMasked();
        if (r5 != 0) goto L5;
        r3.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80).start();
        return false;
    L5:
        if (r5 != 1) goto L7;
    L9:
        r3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120).start();
        return false;
    L7:
        if (r5 == 3) goto L9;
        return false;
    }

    public static /* synthetic */ GradientDrawable o(StudioUi r3, int r4, float r5, int r6, int r7, int r8, Object r9) {
        if ((r8 & 4) == 0) goto L6;
        r6 = 0;
    L6:
        if ((r8 & 8) == 0) goto L9;
        r7 = 0;
    L9:
        return r3.n(r4, r5, r6, r7);
    }

    public static /* synthetic */ TextView q(StudioUi r6, Context r7, String r8, float r9, int r10, boolean r11, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L5;
        r9 = 14.0f;
    L5:
        float r3 = r9;
        if ((r12 & 4) == 0) goto L8;
        r10 = -1;
    L8:
        int r4 = r10;
        if ((r12 & 8) == 0) goto L12;
        r11 = false;
    L12:
        return r6.p(r7, r8, r3, r4, r11);
    }

    public final int c(Context r3, int r4) {
        Intrinsics.h(r3, "<this>");
        return (int) ((r4 * r3.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final float d(Context r3, float r4) {
        Intrinsics.h(r3, "<this>");
        return r4 * r3.getResources().getDisplayMetrics().density;
    }

    public final FrameLayout.LayoutParams e() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final void f(TextView r3, final int[] r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "colors");
        r3.addOnLayoutChangeListener(new q(r4));
    }

    public final LinearLayout h(Context r3) {
        Intrinsics.h(r3, "context");
        LinearLayout r4 = new LinearLayout(r3);
        r4.setOrientation(0);
        r4.setGravity(16);
        return r4;
    }

    public final LinearLayout.LayoutParams i() {
        return new LinearLayout.LayoutParams(-1, -2);
    }

    public final TextView j(TextView r3) {
        Intrinsics.h(r3, "<this>");
        r3.setMaxLines(1);
        r3.setEllipsize(TextUtils.TruncateAt.END);
        return r3;
    }

    public final void k(View r3) {
        Intrinsics.h(r3, "<this>");
        r3.setOnTouchListener(new r());
    }

    public final void m(View r3, final float r4) {
        Intrinsics.h(r3, "<this>");
        r3.setOutlineProvider(new StudioUi$roundCorners$1(r4));
        r3.setClipToOutline(true);
    }

    public final GradientDrawable n(int r3, float r4, int r5, int r6) {
        GradientDrawable r7 = new GradientDrawable();
        r7.setColor(r3);
        r7.setCornerRadius(r4);
        if (r6 <= 0) goto L5;
        r7.setStroke(r6, r5);
    L5:
        return r7;
    }

    public final TextView p(Context r3, String r4, float r5, int r6, boolean r7) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, CmcdData.STREAMING_FORMAT_SS);
        TextView r8 = new TextView(r3);
        r8.setText(r4);
        r8.setTextColor(r6);
        r8.setTextSize(2, r5);
        if (r7 == false) goto L14;
        Typeface r9 = Typeface.create("sans-serif-black", 0);
        if (r5 < 20.0f) goto L7;
        boolean r10 = true;
    L8:
        if (r10 == true) goto L11;
        r9 = null;
    L11:
        if (r9 != null) goto L13;
        r9 = Typeface.DEFAULT_BOLD;
    L13:
        r8.setTypeface(r9);
        goto L14
    L7:
        r10 = false;
    L14:
        r8.setIncludeFontPadding(false);
        return r8;
    }

    public final LinearLayout r(Context r3) {
        Intrinsics.h(r3, "context");
        LinearLayout r4 = new LinearLayout(r3);
        r4.setOrientation(1);
        return r4;
    }

    public final LinearLayout.LayoutParams s() {
        return new LinearLayout.LayoutParams(-2, -2);
    }
}
