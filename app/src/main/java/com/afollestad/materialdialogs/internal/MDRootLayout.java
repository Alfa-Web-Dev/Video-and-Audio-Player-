package com.afollestad.materialdialogs.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.GravityEnum;
import com.afollestad.materialdialogs.R;
import com.afollestad.materialdialogs.StackingBehavior;
import com.afollestad.materialdialogs.util.DialogUtils;

/* JADX INFO: loaded from: classes2.dex */
public class MDRootLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MDButton[] f22306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f22308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f22309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private StackingBehavior f22312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f22314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f22315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22318m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22319n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private GravityEnum f22320o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22321p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f22322q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ViewTreeObserver.OnScrollChangedListener f22323r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ViewTreeObserver.OnScrollChangedListener f22324s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22325t;

    /* JADX INFO: renamed from: com.afollestad.materialdialogs.internal.MDRootLayout$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22338a = null;

        static {
            int[] r3 = new int[GravityEnum.values().length];
            f22338a = r3;
            r3[GravityEnum.f22205a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f22338a[GravityEnum.f22207c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public MDRootLayout(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f22306a = new MDButton[3];
        this.f22310e = false;
        this.f22311f = false;
        this.f22312g = StackingBehavior.f22294b;
        this.f22313h = false;
        this.f22314i = true;
        this.f22320o = GravityEnum.f22205a;
        o(r3, r4, 0);
    }

    static /* synthetic */ boolean a(WebView r3) {
        return l(r3);
    }

    static /* synthetic */ boolean b(MDRootLayout r3, boolean r4) {
        r3.f22310e = r4;
        return r4;
    }

    static /* synthetic */ boolean c(MDRootLayout r3, boolean r4) {
        r3.f22311f = r4;
        return r4;
    }

    static /* synthetic */ void d(MDRootLayout r3, ViewGroup r4, boolean r5, boolean r6) {
        r3.h(r4, r5, r6);
    }

    static /* synthetic */ MDButton[] e(MDRootLayout r3) {
        return r3.f22306a;
    }

    static /* synthetic */ void f(MDRootLayout r3, ViewGroup r4, boolean r5, boolean r6, boolean r7) {
        r3.p(r4, r5, r6, r7);
    }

    static /* synthetic */ void g(MDRootLayout r3, WebView r4, boolean r5, boolean r6, boolean r7) {
        r3.q(r4, r5, r6, r7);
    }

    private void h(final ViewGroup r3, final boolean r4, final boolean r5) {
        if (r5 == false) goto L4;
    L5:
        if (r5 == true) goto L7;
        return;
    L7:
        if (this.f22324s == null) goto L9;
        return;
    L9:
        if ((r3 instanceof RecyclerView) == false) goto L12;
        RecyclerView.OnScrollListener r6 = new AnonymousClass2(this, r3, r4, r5);
        RecyclerView r7 = (RecyclerView) r3;
        r7.addOnScrollListener(r6);
        r6.onScrolled(r7, 0, 0);
        return;
    L12:
        ViewTreeObserver.OnScrollChangedListener r8 = new AnonymousClass3(this, r3, r4, r5);
        if (r5 == true) goto L15;
        this.f22323r = r8;
        r3.getViewTreeObserver().addOnScrollChangedListener(this.f22323r);
    L16:
        r8.onScrollChanged();
        return;
    L15:
        this.f22324s = r8;
        r3.getViewTreeObserver().addOnScrollChangedListener(this.f22324s);
        goto L16
    L4:
        if (this.f22323r == null) goto L9;
        goto L5
    }

    private static boolean i(AdapterView r5) {
        if (r5.getLastVisiblePosition() != (-1)) goto L6;
        return false;
    L6:
        if (r5.getFirstVisiblePosition() != 0) goto L8;
        boolean r3 = true;
    L10:
        if (r5.getLastVisiblePosition() != (r5.getCount() - 1)) goto L12;
        boolean r4 = true;
    L13:
        if (r3 == false) goto L24;
        if (r4 == false) goto L24;
        if (r5.getChildCount() <= 0) goto L24;
        if (r5.getChildAt(0).getTop() >= r5.getPaddingTop()) goto L21;
        return true;
    L21:
        if (r5.getChildAt(r5.getChildCount() - 1).getBottom() <= (r5.getHeight() - r5.getPaddingBottom())) goto L23;
        return true;
    L23:
        return false;
    L24:
        return true;
    L12:
        r4 = false;
        goto L13
    L8:
        r3 = false;
        goto L10
    }

    public static boolean j(RecyclerView r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.getLayoutManager() != null) goto L6;
        return false;
    L6:
        if (r3.getLayoutManager().canScrollVertically() == false) goto L12;
        return true;
    L12:
        return false;
    }

    private static boolean k(ScrollView r4) {
        if (r4.getChildCount() != 0) goto L5;
        return false;
    L5:
        int r3 = r4.getChildAt(0).getMeasuredHeight();
        if (((r4.getMeasuredHeight() - r4.getPaddingTop()) - r4.getPaddingBottom()) >= r3) goto L9;
        return true;
    L9:
        return false;
    }

    private static boolean l(WebView r3) {
        if (r3.getMeasuredHeight() >= (r3.getContentHeight() * r3.getScale())) goto L6;
        return true;
    L6:
        return false;
    }

    private static View m(ViewGroup r5) {
        if (r5 != null) goto L5;
    L15:
        return null;
    L5:
        if (r5.getChildCount() == 0) goto L15;
        int r3 = r5.getChildCount() - 1;
    L8:
        if (r3 < 0) goto L15;
        View r4 = r5.getChildAt(r3);
        if (r4.getVisibility() != 0) goto L14;
        if (r4.getBottom() != r5.getMeasuredHeight()) goto L14;
        return r4;
    L14:
        r3 = r3 - 1;
        goto L8
    }

    private static View n(ViewGroup r4) {
        if (r4 != null) goto L5;
    L15:
        return null;
    L5:
        if (r4.getChildCount() == 0) goto L15;
        int r3 = r4.getChildCount() - 1;
    L8:
        if (r3 < 0) goto L15;
        View r5 = r4.getChildAt(r3);
        if (r5.getVisibility() != 0) goto L14;
        if (r5.getTop() != 0) goto L14;
        return r5;
    L14:
        r3 = r3 - 1;
        goto L8
    }

    private void o(Context r4, AttributeSet r5, int r6) {
        Resources r3 = r4.getResources();
        TypedArray r7 = r4.obtainStyledAttributes(r5, R.styleable.MDRootLayout, r6, 0);
        this.f22315j = r7.getBoolean(R.styleable.MDRootLayout_md_reduce_padding_no_title_no_buttons, true);
        r7.recycle();
        this.f22317l = r3.getDimensionPixelSize(R.dimen.md_notitle_vertical_padding);
        this.f22318m = r3.getDimensionPixelSize(R.dimen.md_button_frame_vertical_padding);
        this.f22321p = r3.getDimensionPixelSize(R.dimen.md_button_padding_frame_side);
        this.f22319n = r3.getDimensionPixelSize(R.dimen.md_button_height);
        this.f22322q = new Paint();
        this.f22325t = r3.getDimensionPixelSize(R.dimen.md_divider_height);
        this.f22322q.setColor(DialogUtils.l(r4, R.attr.md_divider_color));
        setWillNotDraw(false);
    }

    private void p(ViewGroup r4, boolean r5, boolean r6, boolean r7) {
        boolean r3 = true;
        if (r5 == true) goto L5;
    L15:
        if (r6 == true) goto L17;
        return;
    L17:
        if (r4.getChildCount() <= 0) goto L26;
        if (r7 == true) goto L20;
    L22:
        r3 = false;
    L23:
        this.f22311f = r3;
        return;
    L20:
        if (((r4.getScrollY() + r4.getHeight()) - r4.getPaddingBottom()) >= r4.getChildAt(r4.getChildCount() - 1).getBottom()) goto L22;
    L26:
        return;
    L5:
        if (r4.getChildCount() <= 0) goto L15;
        View r8 = this.f22308c;
        if (r8 != null) goto L9;
    L13:
        boolean r9 = false;
    L14:
        this.f22310e = r9;
        goto L15
    L9:
        if (r8.getVisibility() == 8) goto L13;
        if ((r4.getScrollY() + r4.getPaddingTop()) <= r4.getChildAt(0).getTop()) goto L13;
        r9 = true;
        goto L14
    }

    private void q(WebView r4, boolean r5, boolean r6, boolean r7) {
        boolean r3 = false;
        if (r5 == false) goto L13;
        View r8 = this.f22308c;
        if (r8 != null) goto L7;
    L11:
        boolean r9 = false;
    L12:
        this.f22310e = r9;
        goto L13
    L7:
        if (r8.getVisibility() == 8) goto L11;
        if ((r4.getScrollY() + r4.getPaddingTop()) <= 0) goto L11;
        r9 = true;
    L13:
        if (r6 == false) goto L20;
        if (r7 == true) goto L16;
    L18:
        this.f22311f = r3;
        return;
    L16:
        if (((r4.getScrollY() + r4.getMeasuredHeight()) - r4.getPaddingBottom()) >= (r4.getContentHeight() * r4.getScale())) goto L18;
        r3 = true;
        goto L18
    }

    private void r() {
        if (getResources().getConfiguration().getLayoutDirection() != 1) goto L13;
        int r3 = AnonymousClass4.f22338a[this.f22320o.ordinal()];
        if (r3 != 1) goto L7;
        this.f22320o = GravityEnum.f22207c;
        return;
    L7:
        if (r3 != 2) goto L14;
        this.f22320o = GravityEnum.f22205a;
        return;
    L14:
        return;
    }

    private static boolean s(View r4) {
        if (r4 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == true) goto L10;
    L15:
        return r3;
    L10:
        if ((r4 instanceof MDButton) == false) goto L15;
        if (((MDButton) r4).getText().toString().trim().length() <= 0) goto L14;
        return true;
    L14:
        return false;
    L5:
        if (r4.getVisibility() == 8) goto L7;
        r3 = true;
        goto L8
    }

    private void u(final View r3, final boolean r4, final boolean r5) {
        if (r3 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof ScrollView) == false) goto L16;
        ScrollView r6 = (ScrollView) r3;
        if (k(r6) == false) goto L10;
        h(r6, r4, r5);
        return;
    L10:
        if (r4 == false) goto L12;
        this.f22310e = false;
    L12:
        if (r5 == false) goto L46;
        this.f22311f = false;
        return;
    L46:
        return;
    L16:
        if ((r3 instanceof AdapterView) == false) goto L27;
        AdapterView r7 = (AdapterView) r3;
        if (i(r7) == false) goto L21;
        h(r7, r4, r5);
        return;
    L21:
        if (r4 == false) goto L23;
        this.f22310e = false;
    L23:
        if (r5 == false) goto L47;
        this.f22311f = false;
        return;
    L47:
        return;
    L27:
        if ((r3 instanceof WebView) == false) goto L31;
        r3.getViewTreeObserver().addOnPreDrawListener(new AnonymousClass1(this, r3, r4, r5));
        return;
    L31:
        if ((r3 instanceof RecyclerView) == false) goto L41;
        boolean r8 = j((RecyclerView) r3);
        if (r4 == false) goto L35;
        this.f22310e = r8;
    L35:
        if (r5 == false) goto L37;
        this.f22311f = r8;
    L37:
        if (r8 == false) goto L48;
        h((ViewGroup) r3, r4, r5);
        return;
    L48:
        return;
    L41:
        if ((r3 instanceof ViewGroup) == false) goto L49;
        ViewGroup r9 = (ViewGroup) r3;
        View r10 = n(r9);
        u(r10, r4, r5);
        View r11 = m(r9);
        if (r11 == r10) goto L50;
        u(r11, false, true);
        return;
    L50:
        return;
    }

    @Override // android.view.View
    public void onDraw(Canvas r15) {
        super.onDraw(r15);
        View r3 = this.f22309d;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.f22310e == false) goto L7;
        int r4 = r3.getTop();
        Canvas r5 = r15;
        r5.drawRect(0.0f, r4 - this.f22325t, getMeasuredWidth(), r4, this.f22322q);
    L9:
        if (this.f22311f == false) goto L13;
        int r16 = this.f22309d.getBottom();
        r5.drawRect(0.0f, r16, getMeasuredWidth(), r16 + this.f22325t, this.f22322q);
        return;
    L13:
        return;
    L7:
        r5 = r15;
        goto L9
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int r3 = 0;
    L4:
        if (r3 >= getChildCount()) goto L19;
        View r4 = getChildAt(r3);
        if (r4.getId() != R.id.md_titleFrame) goto L9;
        this.f22308c = r4;
    L18:
        r3 = r3 + 1;
        goto L4
    L9:
        if (r4.getId() != R.id.md_buttonDefaultNeutral) goto L12;
        this.f22306a[0] = (MDButton) r4;
        goto L18
    L12:
        if (r4.getId() != R.id.md_buttonDefaultNegative) goto L15;
        this.f22306a[1] = (MDButton) r4;
        goto L18
    L15:
        if (r4.getId() != R.id.md_buttonDefaultPositive) goto L17;
        this.f22306a[2] = (MDButton) r4;
        goto L18
    L17:
        this.f22309d = r4;
        goto L18
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        if (s(this.f22308c) == false) goto L6;
        int r14 = this.f22308c.getMeasuredHeight() + r11;
        this.f22308c.layout(r10, r11, r12, r14);
        r11 = r14;
    L11:
        if (s(this.f22309d) == false) goto L13;
        View r15 = this.f22309d;
        r15.layout(r10, r11, r12, r15.getMeasuredHeight() + r11);
    L13:
        int r3 = 0;
        if (this.f22313h == false) goto L22;
        int r16 = r13 - this.f22318m;
        MDButton[] r17 = this.f22306a;
        int r4 = r17.length;
    L16:
        if (r3 >= r4) goto L63;
        MDButton r5 = r17[r3];
        if (s(r5) == false) goto L20;
        r5.layout(r10, r16 - r5.getMeasuredHeight(), r12, r16);
        r16 = r16 - r5.getMeasuredHeight();
    L20:
        r3 = r3 + 1;
    L63:
        u(this.f22309d, true, true);
        return;
    L22:
        if (this.f22314i == false) goto L24;
        r13 = r13 - this.f22318m;
    L24:
        int r18 = r13 - this.f22319n;
        int r6 = this.f22321p;
        if (s(this.f22306a[2]) == true) goto L27;
        int r7 = -1;
    L33:
        if (s(this.f22306a[1]) == false) goto L43;
        GravityEnum r8 = this.f22320o;
        if (r8 != GravityEnum.f22207c) goto L39;
        int r19 = r6 + r10;
        int r20 = this.f22306a[1].getMeasuredWidth() + r19;
    L37:
        int r21 = -1;
    L42:
        this.f22306a[1].layout(r19, r18, r20, r13);
    L45:
        if (s(this.f22306a[0]) == false) goto L63;
        GravityEnum r22 = this.f22320o;
        if (r22 != GravityEnum.f22207c) goto L50;
        int r110 = r12 - this.f22321p;
        int r111 = r110 - this.f22306a[0].getMeasuredWidth();
    L62:
        this.f22306a[0].layout(r111, r18, r110, r13);
        goto L63
    L50:
        if (r22 != GravityEnum.f22205a) goto L52;
        r111 = r10 + this.f22321p;
        r110 = this.f22306a[0].getMeasuredWidth() + r111;
        goto L62
    L52:
        if (r21 != (-1)) goto L55;
        if (r7 == (-1)) goto L55;
        r21 = r7 - this.f22306a[0].getMeasuredWidth();
    L61:
        r110 = r7;
        r111 = r21;
    L55:
        if (r7 != (-1)) goto L59;
        if (r21 == (-1)) goto L59;
        int r112 = this.f22306a[0].getMeasuredWidth();
    L58:
        r7 = r21 + r112;
    L59:
        if (r7 != (-1)) goto L61;
        r21 = ((r12 - r10) / 2) - (this.f22306a[0].getMeasuredWidth() / 2);
        r112 = this.f22306a[0].getMeasuredWidth();
        goto L58
    L39:
        if (r8 != GravityEnum.f22205a) goto L41;
        r20 = r12 - r6;
        r19 = r20 - this.f22306a[1].getMeasuredWidth();
        goto L37
    L41:
        r19 = this.f22321p + r10;
        r20 = this.f22306a[1].getMeasuredWidth() + r19;
        r21 = r20;
        goto L42
    L43:
        r21 = -1;
        goto L45
    L27:
        if (this.f22320o != GravityEnum.f22207c) goto L29;
        int r23 = r10 + r6;
        int r24 = this.f22306a[2].getMeasuredWidth() + r23;
        r7 = -1;
    L30:
        this.f22306a[2].layout(r23, r18, r24, r13);
        r6 = r6 + this.f22306a[2].getMeasuredWidth();
        goto L33
    L29:
        int r25 = r12 - r6;
        r23 = r25 - this.f22306a[2].getMeasuredWidth();
        r24 = r25;
        r7 = r23;
        goto L30
    L6:
        if (this.f22316k == true) goto L11;
        if (this.f22314i == false) goto L11;
        r11 = r11 + this.f22317l;
        goto L11
    }

    @Override // android.view.View
    public void onMeasure(int r12, int r13) {
        int r3 = View.MeasureSpec.getSize(r12);
        int r4 = View.MeasureSpec.getSize(r13);
        int r5 = this.f22307b;
        if (r4 <= r5) goto L5;
        r4 = r5;
    L5:
        this.f22314i = true;
        StackingBehavior r6 = this.f22312g;
        int r7 = 0;
        if (r6 != StackingBehavior.f22293a) goto L9;
        boolean r8 = true;
        boolean r9 = false;
    L23:
        this.f22313h = r8;
        if (r8 == false) goto L33;
        MDButton[] r10 = this.f22306a;
        int r11 = r10.length;
        int r14 = 0;
        int r15 = 0;
    L26:
        if (r14 >= r11) goto L34;
        MDButton r16 = r10[r14];
        if (r16 == null) goto L32;
        if (s(r16) == false) goto L32;
        r16.b(true, false);
        measureChild(r16, r12, r13);
        r15 = r15 + r16.getMeasuredHeight();
        r9 = true;
    L32:
        r14 = r14 + 1;
    L34:
        if (r9 == true) goto L36;
        int r17 = this.f22318m * 2;
        int r18 = r4;
    L39:
        int r19 = 0;
    L42:
        if (s(this.f22308c) == false) goto L45;
        this.f22308c.measure(View.MeasureSpec.makeMeasureSpec(r3, 1073741824), 0);
        r18 = r18 - this.f22308c.getMeasuredHeight();
    L48:
        if (s(this.f22309d) == false) goto L60;
        this.f22309d.measure(View.MeasureSpec.makeMeasureSpec(r3, 1073741824), View.MeasureSpec.makeMeasureSpec(r18 - r19, Integer.MIN_VALUE));
        if (this.f22309d.getMeasuredHeight() <= (r18 - r17)) goto L52;
        this.f22314i = false;
    L61:
        setMeasuredDimension(r3, r4 - r7);
        return;
    L52:
        if (this.f22315j == true) goto L54;
    L58:
        this.f22314i = true;
        r7 = r18 - (this.f22309d.getMeasuredHeight() + r17);
        goto L61
    L54:
        if (s(this.f22308c) == true) goto L58;
        if (r9 == true) goto L58;
        this.f22314i = false;
        r7 = r18 - (this.f22309d.getMeasuredHeight() + r19);
        goto L61
    L60:
        r7 = r18;
        goto L61
    L45:
        if (this.f22316k == true) goto L48;
        r17 = r17 + this.f22317l;
        goto L48
    L36:
        if (this.f22313h == false) goto L38;
        r18 = r4 - r15;
        int r110 = this.f22318m;
        r17 = r110 * 2;
        r19 = r110 * 2;
        goto L42
    L38:
        r18 = r4 - this.f22319n;
        r17 = this.f22318m * 2;
        goto L39
    L33:
        r15 = 0;
        goto L34
    L9:
        if (r6 != StackingBehavior.f22295c) goto L11;
        r8 = false;
        r9 = false;
        goto L23
    L11:
        MDButton[] r20 = this.f22306a;
        int r21 = r20.length;
        int r22 = 0;
        int r23 = 0;
        r9 = false;
    L12:
        if (r22 >= r21) goto L20;
        MDButton r24 = r20[r22];
        if (r24 == null) goto L18;
        if (s(r24) == false) goto L18;
        r24.b(false, false);
        measureChild(r24, r12, r13);
        r23 = r23 + r24.getMeasuredWidth();
        r9 = true;
    L18:
        r22 = r22 + 1;
        goto L12
    L20:
        if (r23 <= (r3 - (getContext().getResources().getDimensionPixelSize(R.dimen.md_neutral_button_margin) * 2))) goto L22;
        r8 = true;
        goto L23
    L22:
        r8 = false;
        goto L23
    }

    public void setButtonGravity(GravityEnum r3) {
        this.f22320o = r3;
        r();
    }

    public void setButtonStackedGravity(GravityEnum r5) {
        MDButton[] r3 = this.f22306a;
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L8;
        MDButton r7 = r3[r6];
        if (r7 == null) goto L7;
        r7.setStackedGravity(r5);
    L7:
        r6 = r6 + 1;
        goto L3
    }

    public void setDividerColor(int r3) {
        this.f22322q.setColor(r3);
        invalidate();
    }

    public void setMaxHeight(int r3) {
        this.f22307b = r3;
    }

    public void setStackingBehavior(StackingBehavior r3) {
        this.f22312g = r3;
        invalidate();
    }

    public void t() {
        this.f22316k = true;
    }
}
