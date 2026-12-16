package com.rareprob.core_pulgin.plugins.referral.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rareprob.core_pulgin.R;
import com.rareprob.core_pulgin.databinding.ViewExpandableCardviewBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001a\u0018\u0000 X2\u00020\u0001:\u0002YZB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJG\u0010\u001d\u001a\u00020\n28\u0010&\u001a4\u0012\u0015\u0012\u0013\u0018\u00010 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\n0\u001f¢\u0006\u0004\b\u001d\u0010'J\u0019\u0010*\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010?R\"\u0010G\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010%\u001a\u00020$2\u0006\u0010H\u001a\u00020$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b%\u0010KR\u0016\u0010L\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010JR\u0016\u0010M\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010JR\u0016\u0010N\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010JR\u0016\u0010O\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010JR\u0016\u0010Q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00108R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010K¨\u0006["}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/widget/ExpandableCardView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/Context;)V", "j", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "initialHeight", "distance", "animationType", "f", "(III)V", "resId", "setInnerView", "(I)V", "onFinishInflate", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", "Lcom/rareprob/core_pulgin/plugins/referral/widget/ExpandableCardView$OnExpandedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnExpandedListener", "(Lcom/rareprob/core_pulgin/plugins/referral/widget/ExpandableCardView$OnExpandedListener;)V", "Lkotlin/Function2;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "v", "", "isExpanded", "method", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/view/View$OnClickListener;", CmcdData.STREAM_TYPE_LIVE, "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "a", "Ljava/lang/String;", "title", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "innerView", "Landroid/content/res/TypedArray;", "c", "Landroid/content/res/TypedArray;", "typedArray", "d", "I", "innerViewRes", "Landroid/graphics/drawable/Drawable;", "e", "Landroid/graphics/drawable/Drawable;", "iconDrawable", "Lcom/rareprob/core_pulgin/databinding/ViewExpandableCardviewBinding;", "Lcom/rareprob/core_pulgin/databinding/ViewExpandableCardviewBinding;", "binding", "", "J", "getAnimDuration", "()J", "setAnimDuration", "(J)V", "animDuration", "value", CmcdData.STREAMING_FORMAT_HLS, "Z", "()Z", "isExpanding", "isCollapsing", "expandOnClick", "startExpanded", CmcdData.OBJECT_TYPE_MANIFEST, "previousHeight", "n", "Lcom/rareprob/core_pulgin/plugins/referral/widget/ExpandableCardView$OnExpandedListener;", "o", "Landroid/view/View$OnClickListener;", "defaultClickListener", "isMoving", "p", "OnExpandedListener", "Companion", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExpandableCardView extends LinearLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Companion f59298p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f59299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f59300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedArray f59301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f59302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f59303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewExpandableCardviewBinding f59304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f59305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f59306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f59307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f59308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f59309k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f59310l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f59311m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private OnExpandedListener f59312n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final View.OnClickListener f59313o;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/widget/ExpandableCardView$Companion;", "", "<init>", "()V", "DEFAULT_ANIM_DURATION", "", "COLLAPSING", "EXPANDING", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/widget/ExpandableCardView$OnExpandedListener;", "", "Landroid/view/View;", "v", "", "isExpanded", "", "a", "(Landroid/view/View;Z)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnExpandedListener {
        void a(View r3, boolean r4);
    }

    static {
        f59298p = new Companion(null);
    }

    @JvmOverloads
    public ExpandableCardView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.h(r8, "context");
        int r4 = 0;
        this(r8, r9, r4, 4, null);
    }

    public static /* synthetic */ void a(ExpandableCardView r3, View r4) {
        h(r3, r4);
    }

    public static final /* synthetic */ ViewExpandableCardviewBinding b(ExpandableCardView r3) {
        return r3.f59304f;
    }

    public static final /* synthetic */ OnExpandedListener c(ExpandableCardView r3) {
        return r3.f59312n;
    }

    public static final /* synthetic */ void d(ExpandableCardView r3, boolean r4) {
        r3.f59308j = r4;
    }

    public static final /* synthetic */ void e(ExpandableCardView r3, boolean r4) {
        r3.f59307i = r4;
    }

    private final void f(final int r10, final int r11, final int r12) {
        Animation r3 = new ExpandableCardView$animateViews$expandAnimation$1(this, r12, r10, r11);
        if (r12 != 1) goto L5;
        RotateAnimation r4 = new RotateAnimation(0.0f, 180.0f, 1, 0.5f, 1, 0.5f);
    L6:
        r4.setFillAfter(true);
        r4.setDuration(this.f59305g);
        r3.setDuration(this.f59305g);
        boolean r13 = false;
        if (r12 != 1) goto L9;
        boolean r5 = true;
    L10:
        this.f59307i = r5;
        if (r12 != 0) goto L13;
        boolean r6 = true;
    L14:
        this.f59308j = r6;
        startAnimation(r3);
        if (r12 != 1) goto L17;
        r13 = true;
    L17:
        this.f59306h = r13;
        if (r12 != 1) goto L20;
        String r14 = "Expanding";
    L21:
        Log.d("SO", "Started animation: " + r14);
        return;
    L20:
        r14 = "Collapsing";
        goto L21
    L13:
        r6 = false;
        goto L14
    L9:
        r5 = false;
        goto L10
    L5:
        r4 = new RotateAnimation(180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        goto L6
    }

    private static final void h(ExpandableCardView r3, View r4) {
        if (r3.f59306h == false) goto L6;
        r3.g();
        return;
    L6:
        r3.i();
    }

    private final void j(Context r3, AttributeSet r4) {
        TypedArray r5 = r3.obtainStyledAttributes(r4, R.styleable.ExpandableCardView);
        this.f59301c = r5;
        Drawable r6 = null;
        if (r5 == null) goto L5;
        String r7 = r5.getString(R.styleable.ExpandableCardView_title);
    L6:
        this.f59299a = r7;
        TypedArray r8 = this.f59301c;
        if (r8 == null) goto L9;
        r6 = r8.getDrawable(R.styleable.ExpandableCardView_icon);
    L9:
        this.f59303e = r6;
        TypedArray r9 = this.f59301c;
        int r10 = -1;
        if (r9 == null) goto L12;
        r10 = r9.getResourceId(R.styleable.ExpandableCardView_inner_view, -1);
    L12:
        this.f59302d = r10;
        TypedArray r11 = this.f59301c;
        boolean r12 = false;
        if (r11 == null) goto L15;
        boolean r13 = r11.getBoolean(R.styleable.ExpandableCardView_expandOnClick, false);
    L16:
        this.f59309k = r13;
        TypedArray r14 = this.f59301c;
        if (r14 == null) goto L19;
        long r15 = r14.getInteger(R.styleable.ExpandableCardView_animationDuration, 350);
    L20:
        this.f59305g = r15;
        TypedArray r16 = this.f59301c;
        if (r16 == null) goto L23;
        r12 = r16.getBoolean(R.styleable.ExpandableCardView_startExpanded, false);
    L23:
        this.f59310l = r12;
        TypedArray r17 = this.f59301c;
        if (r17 == null) goto L27;
        r17.recycle();
        return;
    L27:
        return;
    L19:
        r15 = 350;
        goto L20
    L15:
        r13 = false;
        goto L16
    L5:
        r7 = null;
        goto L6
    }

    private final void k(Context r3) {
        this.f59304f = ViewExpandableCardviewBinding.c(LayoutInflater.from(r3), this, true);
    }

    private final boolean l() {
        if (this.f59307i == false) goto L5;
        return true;
    L5:
        if (this.f59308j == true) goto L11;
        return false;
    L11:
        return true;
    }

    private final void setInnerView(int r4) {
        ViewExpandableCardviewBinding r3 = this.f59304f;
        ViewExpandableCardviewBinding r5 = null;
        if (r3 != null) goto L5;
        Intrinsics.y("binding");
        r3 = null;
    L5:
        r3.f59034g.setLayoutResource(r4);
        ViewExpandableCardviewBinding r6 = this.f59304f;
        if (r6 != null) goto L8;
        Intrinsics.y("binding");
    L9:
        this.f59300b = r5.f59034g.inflate();
        return;
    L8:
        r5 = r6;
        goto L9
    }

    public final void g() {
        ViewExpandableCardviewBinding r3 = this.f59304f;
        if (r3 != null) goto L5;
        Intrinsics.y("binding");
        r3 = null;
    L5:
        int r4 = r3.f59033f.getMeasuredHeight();
        int r5 = this.f59311m;
        if ((r4 - r5) == 0) goto L9;
        f(r4, r4 - r5, 0);
        return;
    }

    public final long getAnimDuration() {
        return this.f59305g;
    }

    public final void i() {
        ViewExpandableCardviewBinding r3 = this.f59304f;
        ViewExpandableCardviewBinding r4 = null;
        if (r3 != null) goto L5;
        Intrinsics.y("binding");
        r3 = null;
    L5:
        int r5 = r3.f59033f.getHeight();
        if (l() == true) goto L8;
        this.f59311m = r5;
    L8:
        ViewExpandableCardviewBinding r6 = this.f59304f;
        if (r6 != null) goto L11;
        Intrinsics.y("binding");
        r6 = null;
    L11:
        r6.f59033f.measure(-1, -2);
        ViewExpandableCardviewBinding r7 = this.f59304f;
        if (r7 != null) goto L14;
        Intrinsics.y("binding");
    L15:
        int r8 = r4.f59033f.getMeasuredHeight() - r5;
        if (r8 == 0) goto L19;
        f(r5, r8, 1);
        return;
    L19:
        return;
    L14:
        r4 = r7;
        goto L15
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        Drawable r3 = this.f59303e;
        ViewExpandableCardviewBinding r4 = null;
        if (r3 == null) goto L11;
        ViewExpandableCardviewBinding r5 = this.f59304f;
        if (r5 != null) goto L7;
        Intrinsics.y("binding");
        r5 = null;
    L7:
        r5.f59031d.setVisibility(0);
        ViewExpandableCardviewBinding r6 = this.f59304f;
        if (r6 != null) goto L10;
        Intrinsics.y("binding");
        r6 = null;
    L10:
        r6.f59032e.setBackground(r3);
    L11:
        setInnerView(this.f59302d);
        setElevation(Utils.a(getContext(), 4.0f));
        if (this.f59310l == false) goto L15;
        this.f59305g = 0;
        i();
    L15:
        if (this.f59309k == false) goto L20;
        ViewExpandableCardviewBinding r7 = this.f59304f;
        if (r7 != null) goto L19;
        Intrinsics.y("binding");
        r7 = null;
    L19:
        r7.f59035h.setOnClickListener(this.f59313o);
    L20:
        String r8 = getContext().getString(R.string.core_see_premium_benefits);
        Intrinsics.g(r8, "getString(...)");
        SpannableStringBuilder r9 = new SpannableStringBuilder(r8);
        r9.setSpan(new UnderlineSpan(), 0, r8.length(), 33);
        ViewExpandableCardviewBinding r10 = this.f59304f;
        if (r10 != null) goto L23;
        Intrinsics.y("binding");
    L24:
        r4.f59035h.setText(r9, TextView.BufferType.SPANNABLE);
        return;
    L23:
        r4 = r10;
        goto L24
    }

    public final void setAnimDuration(long r3) {
        this.f59305g = r3;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener r3) {
        super.setOnClickListener(r3);
    }

    public final void setOnExpandedListener(@NotNull OnExpandedListener r3) {
        Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f59312n = r3;
    }

    public /* synthetic */ ExpandableCardView(Context r3, AttributeSet r4, int r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = 0;
    L8:
        this(r3, r4, r5);
    }

    public final void setOnExpandedListener(@NotNull final Function2<? super View, ? super Boolean, Unit> r3) {
        Intrinsics.h(r3, "method");
        this.f59312n = new AnonymousClass1(r3);
    }

    public ExpandableCardView(Context r3, AttributeSet r4, int r5) {
        Intrinsics.h(r3, "context");
        super(r3, r4, r5);
        this.f59305g = 350;
        this.f59313o = new a(this);
        k(r3);
        if (r4 == null) goto L6;
        j(r3, r4);
        return;
    }
}
