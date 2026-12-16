package com.afollestad.materialdialogs;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.internal.MDButton;
import com.afollestad.materialdialogs.internal.MDRootLayout;
import com.afollestad.materialdialogs.internal.MDTintHelper;
import com.afollestad.materialdialogs.internal.ThemeSingleton;
import com.afollestad.materialdialogs.util.DialogUtils;
import com.afollestad.materialdialogs.util.RippleHelper;
import com.afollestad.materialdialogs.util.TypefaceHelper;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialDialog extends DialogBase implements View.OnClickListener, DefaultRvAdapter.InternalListCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Builder f22211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f22212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ImageView f22213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected TextView f22214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected TextView f22215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    EditText f22216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    RecyclerView f22217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    View f22218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    FrameLayout f22219k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ProgressBar f22220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f22221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f22222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f22223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    CheckBox f22224p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    MDButton f22225q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    MDButton f22226r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    MDButton f22227s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ListType f22228t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    List f22229u;

    /* JADX INFO: renamed from: com.afollestad.materialdialogs.MaterialDialog$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22235a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f22236b = null;

        static {
            int[] r3 = new int[ListType.values().length];
            f22236b = r3;
            r3[ListType.f22289a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L21:
            f22236b[ListType.f22290b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L23:
            f22236b[ListType.f22291c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L8:
            int[] r4 = new int[DialogAction.values().length];
            f22235a = r4;
            r4[DialogAction.f22200b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
        L29:
            f22235a[DialogAction.f22201c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L17
        L19:
            f22235a[DialogAction.f22199a.ordinal()] = 3;     // Catch: NoSuchFieldError -> L18
            return;
        }
    }

    public static class Builder {
        protected SingleButtonCallback A;
        protected NumberFormat A0;
        protected SingleButtonCallback B;
        protected boolean B0;
        protected SingleButtonCallback C;
        protected boolean C0;
        protected SingleButtonCallback D;
        protected boolean D0;
        protected ListCallback E;
        protected boolean E0;
        protected ListLongCallback F;
        protected boolean F0;
        protected ListCallbackSingleChoice G;
        protected boolean G0;
        protected ListCallbackMultiChoice H;
        protected boolean H0;
        protected boolean I;
        protected boolean I0;
        protected boolean J;
        protected boolean J0;
        protected Theme K;
        protected int K0;
        protected boolean L;
        protected int L0;
        protected boolean M;
        protected int M0;
        protected float N;
        protected int N0;
        protected int O;
        protected int O0;
        protected Integer[] P;
        protected Integer[] Q;
        protected boolean R;
        protected Typeface S;
        protected Typeface T;
        protected Drawable U;
        protected boolean V;
        protected int W;
        protected RecyclerView.Adapter X;
        protected RecyclerView.LayoutManager Y;
        protected DialogInterface.OnDismissListener Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Context f22237a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        protected DialogInterface.OnCancelListener f22238a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected CharSequence f22239b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        protected DialogInterface.OnKeyListener f22240b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected GravityEnum f22241c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        protected DialogInterface.OnShowListener f22242c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected GravityEnum f22243d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        protected StackingBehavior f22244d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected GravityEnum f22245e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        protected boolean f22246e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected GravityEnum f22247f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        protected int f22248f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected GravityEnum f22249g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        protected int f22250g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected int f22251h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        protected int f22252h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected int f22253i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        protected boolean f22254i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected int f22255j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        protected boolean f22256j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected CharSequence f22257k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        protected int f22258k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        protected ArrayList f22259l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        protected int f22260l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        protected CharSequence f22261m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        protected CharSequence f22262m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        protected CharSequence f22263n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        protected CharSequence f22264n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected CharSequence f22265o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        protected InputCallback f22266o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected boolean f22267p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        protected boolean f22268p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        protected boolean f22269q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        protected int f22270q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        protected boolean f22271r;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        protected boolean f22272r0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        protected View f22273s;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        protected int f22274s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        protected int f22275t;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        protected int f22276t0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        protected ColorStateList f22277u;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        protected int f22278u0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        protected ColorStateList f22279v;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        protected int[] f22280v0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        protected ColorStateList f22281w;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        protected CharSequence f22282w0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        protected ColorStateList f22283x;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        protected boolean f22284x0;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        protected ColorStateList f22285y;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        protected CompoundButton.OnCheckedChangeListener f22286y0;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        protected ButtonCallback f22287z;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        protected String f22288z0;

        public Builder(Context r6) {
            GravityEnum r3 = GravityEnum.f22205a;
            this.f22241c = r3;
            this.f22243d = r3;
            this.f22245e = GravityEnum.f22207c;
            this.f22247f = r3;
            this.f22249g = r3;
            this.f22251h = 0;
            this.f22253i = -1;
            this.f22255j = -1;
            this.I = false;
            this.J = false;
            Theme r4 = Theme.f22297a;
            this.K = r4;
            this.L = true;
            this.M = true;
            this.N = 1.2f;
            this.O = -1;
            this.P = null;
            this.Q = null;
            this.R = true;
            this.W = -1;
            this.f22258k0 = -2;
            this.f22260l0 = 0;
            this.f22270q0 = -1;
            this.f22274s0 = -1;
            this.f22276t0 = -1;
            this.f22278u0 = 0;
            this.C0 = false;
            this.D0 = false;
            this.E0 = false;
            this.F0 = false;
            this.G0 = false;
            this.H0 = false;
            this.I0 = false;
            this.J0 = false;
            this.f22237a = r6;
            int r5 = DialogUtils.c(r6, R.color.md_material_blue_600);
            int r7 = DialogUtils.m(r6, R.attr.colorAccent, r5);
            this.f22275t = r7;
            int r8 = DialogUtils.m(r6, android.R.attr.colorAccent, r7);
            this.f22275t = r8;
            this.f22279v = DialogUtils.b(r6, r8);
            this.f22281w = DialogUtils.b(r6, this.f22275t);
            this.f22283x = DialogUtils.b(r6, this.f22275t);
            this.f22285y = DialogUtils.b(r6, DialogUtils.m(r6, R.attr.md_link_color, this.f22275t));
            int r9 = DialogUtils.l(r6, android.R.attr.colorControlHighlight);
            this.f22251h = DialogUtils.m(r6, R.attr.md_btn_ripple_color, DialogUtils.m(r6, R.attr.colorControlHighlight, r9));
            this.A0 = NumberFormat.getPercentInstance();
            this.f22288z0 = "%1d/%2d";
            if (DialogUtils.g(DialogUtils.l(r6, android.R.attr.textColorPrimary)) == true) goto L6;
            r4 = Theme.f22298b;
        L6:
            this.K = r4;
            g();
            this.f22241c = DialogUtils.r(r6, R.attr.md_title_gravity, this.f22241c);
            this.f22243d = DialogUtils.r(r6, R.attr.md_content_gravity, this.f22243d);
            this.f22245e = DialogUtils.r(r6, R.attr.md_btnstacked_gravity, this.f22245e);
            this.f22247f = DialogUtils.r(r6, R.attr.md_items_gravity, this.f22247f);
            this.f22249g = DialogUtils.r(r6, R.attr.md_buttons_gravity, this.f22249g);
            G(DialogUtils.s(r6, R.attr.md_medium_font), DialogUtils.s(r6, R.attr.md_regular_font));     // Catch: Throwable -> L21
        L9:
            if (this.T != null) goto L14;
            this.T = Typeface.create("sans-serif-medium", 0);     // Catch: Throwable -> L12
        L12:
            this.T = Typeface.DEFAULT_BOLD;
        L14:
            if (this.S != null) goto L28;
            this.S = Typeface.create("sans-serif", 0);     // Catch: Throwable -> L17
            return;
        L17:
            Typeface r10 = Typeface.SANS_SERIF;
            this.S = r10;
            if (r10 != null) goto L29;
            this.S = Typeface.DEFAULT;
            return;
        L29:
            return;
        }

        private void g() {
            if (ThemeSingleton.b(false) != null) goto L5;
            return;
        L5:
            ThemeSingleton r3 = ThemeSingleton.a();
            if (r3.f22340a == false) goto L8;
            this.K = Theme.f22298b;
        L8:
            int r4 = r3.f22341b;
            if (r4 == 0) goto L11;
            this.f22253i = r4;
        L11:
            int r5 = r3.f22342c;
            if (r5 == 0) goto L14;
            this.f22255j = r5;
        L14:
            ColorStateList r6 = r3.f22343d;
            if (r6 == null) goto L17;
            this.f22279v = r6;
        L17:
            ColorStateList r7 = r3.f22344e;
            if (r7 == null) goto L20;
            this.f22283x = r7;
        L20:
            ColorStateList r8 = r3.f22345f;
            if (r8 == null) goto L23;
            this.f22281w = r8;
        L23:
            int r9 = r3.f22347h;
            if (r9 == 0) goto L26;
            this.f22252h0 = r9;
        L26:
            Drawable r10 = r3.f22348i;
            if (r10 == null) goto L29;
            this.U = r10;
        L29:
            int r11 = r3.f22349j;
            if (r11 == 0) goto L32;
            this.f22250g0 = r11;
        L32:
            int r12 = r3.f22350k;
            if (r12 == 0) goto L35;
            this.f22248f0 = r12;
        L35:
            int r13 = r3.f22353n;
            if (r13 == 0) goto L38;
            this.L0 = r13;
        L38:
            int r14 = r3.f22352m;
            if (r14 == 0) goto L41;
            this.K0 = r14;
        L41:
            int r15 = r3.f22354o;
            if (r15 == 0) goto L44;
            this.M0 = r15;
        L44:
            int r16 = r3.f22355p;
            if (r16 == 0) goto L47;
            this.N0 = r16;
        L47:
            int r17 = r3.f22356q;
            if (r17 == 0) goto L50;
            this.O0 = r17;
        L50:
            int r18 = r3.f22346g;
            if (r18 == 0) goto L53;
            this.f22275t = r18;
        L53:
            ColorStateList r19 = r3.f22351l;
            if (r19 == null) goto L56;
            this.f22285y = r19;
        L56:
            this.f22241c = r3.f22357r;
            this.f22243d = r3.f22358s;
            this.f22245e = r3.f22359t;
            this.f22247f = r3.f22360u;
            this.f22249g = r3.f22361v;
        }

        public Builder A(CharSequence r3) {
            this.f22261m = r3;
            return this;
        }

        public Builder B(boolean r3, int r4) {
            if (this.f22273s != null) goto L10;
            if (r3 == false) goto L7;
            this.f22254i0 = true;
            this.f22258k0 = -2;
            return this;
        L7:
            this.B0 = false;
            this.f22254i0 = false;
            this.f22258k0 = -1;
            this.f22260l0 = r4;
            return this;
        L10:
            throw new IllegalStateException("You cannot set progress() when you're using a custom view.");
        }

        public MaterialDialog C() {
            MaterialDialog r3 = c();
            r3.show();
            return r3;
        }

        public Builder D(Theme r3) {
            this.K = r3;
            return this;
        }

        public Builder E(int r3) {
            F(this.f22237a.getText(r3));
            return this;
        }

        public Builder F(CharSequence r3) {
            this.f22239b = r3;
            return this;
        }

        public Builder G(String r4, String r5) {
            if (r4 != null) goto L5;
        L11:
            if (r5 != null) goto L13;
        L19:
            return this;
        L13:
            if (r5.trim().isEmpty() == true) goto L19;
            Typeface r6 = TypefaceHelper.a(this.f22237a, r5);
            this.S = r6;
            if (r6 != null) goto L19;
            throw new IllegalArgumentException("No font asset found for \"" + r5 + "\"");
        L5:
            if (r4.trim().isEmpty() == true) goto L11;
            Typeface r3 = TypefaceHelper.a(this.f22237a, r4);
            this.T = r3;
            if (r3 != null) goto L11;
            throw new IllegalArgumentException("No font asset found for \"" + r4 + "\"");
        }

        public Builder a(RecyclerView.Adapter r3, RecyclerView.LayoutManager r4) {
            if (this.f22273s != null) goto L15;
            if (r4 != null) goto L6;
        L12:
            this.X = r3;
            this.Y = r4;
            return this;
        L6:
            if ((r4 instanceof LinearLayoutManager) == true) goto L12;
            if ((r4 instanceof GridLayoutManager) == true) goto L12;
            throw new IllegalStateException("You can currently only use LinearLayoutManager and GridLayoutManager with this library.");
        L15:
            throw new IllegalStateException("You cannot set adapter() when you're using a custom view.");
        }

        public Builder b(boolean r3) {
            this.R = r3;
            return this;
        }

        public MaterialDialog c() {
            return new MaterialDialog(this);
        }

        public Builder d(boolean r3) {
            this.L = r3;
            this.M = r3;
            return this;
        }

        public Builder e(CharSequence r3, boolean r4, CompoundButton.OnCheckedChangeListener r5) {
            this.f22282w0 = r3;
            this.f22284x0 = r4;
            this.f22286y0 = r5;
            return this;
        }

        public Builder f(int r3, boolean r4, CompoundButton.OnCheckedChangeListener r5) {
            return e(this.f22237a.getResources().getText(r3), r4, r5);
        }

        public Builder h(int r3) {
            return i(r3, false);
        }

        public Builder i(int r3, boolean r4) {
            CharSequence r5 = this.f22237a.getText(r3);
            if (r4 == false) goto L6;
            r5 = Html.fromHtml(r5.toString().replace("\n", "<br/>"));
        L6:
            return j(r5);
        }

        public Builder j(CharSequence r3) {
            if (this.f22273s != null) goto L7;
            this.f22257k = r3;
            return this;
        L7:
            throw new IllegalStateException("You cannot set content() when you're using a custom view.");
        }

        public Builder k(GravityEnum r3) {
            this.f22243d = r3;
            return this;
        }

        public Builder l(DialogInterface.OnDismissListener r3) {
            this.Z = r3;
            return this;
        }

        public final Context m() {
            return this.f22237a;
        }

        public Builder n(CharSequence r3, CharSequence r4, boolean r5, InputCallback r6) {
            if (this.f22273s != null) goto L7;
            this.f22266o0 = r6;
            this.f22264n0 = r3;
            this.f22262m0 = r4;
            this.f22268p0 = r5;
            return this;
        L7:
            throw new IllegalStateException("You cannot set content() when you're using a custom view.");
        }

        public Builder o(int r3) {
            p(this.f22237a.getResources().getTextArray(r3));
            return this;
        }

        public Builder p(CharSequence... r3) {
            if (this.f22273s != null) goto L7;
            ArrayList r4 = new ArrayList();
            this.f22259l = r4;
            Collections.addAll(r4, r3);
            return this;
        L7:
            throw new IllegalStateException("You cannot set items() when you're using a custom view.");
        }

        public Builder q(int r3, ListCallbackSingleChoice r4) {
            this.O = r3;
            this.E = null;
            this.G = r4;
            this.H = null;
            return this;
        }

        public Builder r(int r3) {
            return s(DialogUtils.b(this.f22237a, r3));
        }

        public Builder s(ColorStateList r3) {
            this.f22281w = r3;
            this.H0 = true;
            return this;
        }

        public Builder t(int r3) {
            if (r3 != 0) goto L5;
            return this;
        L5:
            return u(this.f22237a.getText(r3));
        }

        public Builder u(CharSequence r3) {
            this.f22265o = r3;
            return this;
        }

        public Builder v(SingleButtonCallback r3) {
            this.B = r3;
            return this;
        }

        public Builder w(SingleButtonCallback r3) {
            this.A = r3;
            return this;
        }

        public Builder x(int r3) {
            return y(DialogUtils.b(this.f22237a, r3));
        }

        public Builder y(ColorStateList r3) {
            this.f22279v = r3;
            this.F0 = true;
            return this;
        }

        public Builder z(int r3) {
            if (r3 != 0) goto L4;
            return this;
        L4:
            A(this.f22237a.getText(r3));
            return this;
        }
    }

    @Deprecated
    public static abstract class ButtonCallback {
        public void a(MaterialDialog r3) {
        }

        public void b(MaterialDialog r3) {
        }

        public void c(MaterialDialog r3) {
        }

        protected final Object clone() {
            return super.clone();
        }

        public void d(MaterialDialog r3) {
        }

        public final boolean equals(Object r3) {
            return super.equals(r3);
        }

        protected final void finalize() {
            super.finalize();
        }

        public final int hashCode() {
            return super.hashCode();
        }

        public final String toString() {
            return super.toString();
        }
    }

    private static class DialogException extends WindowManager.BadTokenException {
        DialogException(String r3) {
            super(r3);
        }
    }

    public interface InputCallback {
        void a(MaterialDialog r3, CharSequence r4);
    }

    public interface ListCallback {
        void a(MaterialDialog r3, View r4, int r5, CharSequence r6);
    }

    public interface ListCallbackMultiChoice {
        boolean a(MaterialDialog r3, Integer[] r4, CharSequence[] r5);
    }

    public interface ListCallbackSingleChoice {
        boolean a(MaterialDialog r3, View r4, int r5, CharSequence r6);
    }

    public interface ListLongCallback {
        boolean a(MaterialDialog r3, View r4, int r5, CharSequence r6);
    }

    static final enum ListType extends Enum<ListType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ListType f22289a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ListType f22290b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ListType f22291c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ ListType[] f22292d = null;

        static {
            ListType r3 = new ListType("REGULAR", 0);
            f22289a = r3;
            ListType r4 = new ListType("SINGLE", 1);
            f22290b = r4;
            ListType r5 = new ListType("MULTI", 2);
            f22291c = r5;
            f22292d = new ListType[]{r3, r4, r5};
        }

        private ListType(String r3, int r4) {
            super(r3, r4);
        }

        public static int a(ListType r3) {
            int r4 = AnonymousClass4.f22236b[r3.ordinal()];
            if (r4 == 1) goto L15;
            if (r4 == 2) goto L13;
            if (r4 != 3) goto L11;
            return R.layout.md_listitem_multichoice;
        L11:
            throw new IllegalArgumentException("Not a valid list type");
        L13:
            return R.layout.md_listitem_singlechoice;
        L15:
            return R.layout.md_listitem;
        }

        public static ListType valueOf(String r3) {
            return (ListType) Enum.valueOf(ListType.class, r3);
        }

        public static ListType[] values() {
            return (ListType[]) f22292d.clone();
        }
    }

    public interface SingleButtonCallback {
        void onClick(MaterialDialog r3, DialogAction r4);
    }

    protected MaterialDialog(Builder r3) {
        super(r3.f22237a, DialogInit.c(r3));
        this.f22212d = new Handler();
        this.f22211c = r3;
        this.f22203a = (MDRootLayout) LayoutInflater.from(r3.f22237a).inflate(DialogInit.b(r3), null);
        DialogInit.d(this);
    }

    private boolean s() {
        if (this.f22211c.H != null) goto L6;
        return false;
    L6:
        Collections.sort(this.f22229u);
        ArrayList r3 = new ArrayList();
        Iterator r4 = this.f22229u.iterator();
    L8:
        if (r4.hasNext() == false) goto L15;
        Integer r5 = (Integer) r4.next();
        if (r5.intValue() < 0) goto L8;
        if (r5.intValue() > (this.f22211c.f22259l.size() - 1)) goto L8;
        r3.add(this.f22211c.f22259l.get(r5.intValue()));
        goto L8
    L15:
        ListCallbackMultiChoice r6 = this.f22211c.H;
        List r7 = this.f22229u;
        return r6.a(this, (Integer[]) r7.toArray(new Integer[r7.size()]), (CharSequence[]) r3.toArray(new CharSequence[r3.size()]));
    }

    private boolean t(View r4) {
        Builder r3 = this.f22211c;
        if (r3.G != null) goto L6;
        return false;
    L6:
        int r5 = r3.O;
        if (r5 >= 0) goto L9;
    L11:
        CharSequence r6 = null;
    L12:
        Builder r7 = this.f22211c;
        return r7.G.a(this, r4, r7.O, r6);
    L9:
        if (r5 >= r3.f22259l.size()) goto L11;
        Builder r8 = this.f22211c;
        r6 = (CharSequence) r8.f22259l.get(r8.O);
        goto L12
    }

    @Override // com.afollestad.materialdialogs.DefaultRvAdapter.InternalListCallback
    public boolean a(MaterialDialog r4, View r5, int r6, CharSequence r7, boolean r8) {
        boolean r9 = false;
        if (r5.isEnabled() == true) goto L5;
        return false;
    L5:
        ListType r10 = this.f22228t;
        if (r10 == null) goto L48;
        if (r10 == ListType.f22289a) goto L48;
        if (r10 != ListType.f22291c) goto L32;
        CheckBox r11 = (CheckBox) r5.findViewById(R.id.md_control);
        if (r11.isEnabled() == true) goto L16;
        return false;
    L16:
        if (this.f22229u.contains(Integer.valueOf(r6)) == true) goto L24;
        this.f22229u.add(Integer.valueOf(r6));
        if (this.f22211c.I == true) goto L20;
        r11.setChecked(true);
    L59:
        return true;
    L20:
        if (s() == false) goto L22;
        r11.setChecked(true);
        goto L59
    L22:
        this.f22229u.remove(Integer.valueOf(r6));
        goto L59
    L24:
        this.f22229u.remove(Integer.valueOf(r6));
        if (this.f22211c.I == true) goto L27;
        r11.setChecked(false);
        goto L59
    L27:
        if (s() == false) goto L29;
        r11.setChecked(false);
        goto L59
    L29:
        this.f22229u.add(Integer.valueOf(r6));
        goto L59
    L32:
        if (r10 != ListType.f22290b) goto L59;
        RadioButton r12 = (RadioButton) r5.findViewById(R.id.md_control);
        if (r12.isEnabled() == true) goto L36;
        return false;
    L36:
        Builder r13 = this.f22211c;
        int r3 = r13.O;
        if (r13.R == false) goto L42;
        if (r13.f22261m != null) goto L42;
        dismiss();
        this.f22211c.O = r6;
        t(r5);
    L45:
        if (r9 == false) goto L59;
        this.f22211c.O = r6;
        r12.setChecked(true);
        this.f22211c.X.notifyItemChanged(r3);
        this.f22211c.X.notifyItemChanged(r6);
    L42:
        if (r13.J == false) goto L44;
        r13.O = r6;
        r9 = t(r5);
        this.f22211c.O = r3;
        goto L45
    L44:
        r9 = true;
    L48:
        if (this.f22211c.R == false) goto L50;
        dismiss();
    L50:
        if (r8 == true) goto L54;
        Builder r14 = this.f22211c;
        ListCallback r15 = r14.E;
        if (r15 == null) goto L54;
        r15.a(this, r5, r6, (CharSequence) r14.f22259l.get(r6));
    L54:
        if (r8 == false) goto L59;
        Builder r16 = this.f22211c;
        ListLongCallback r17 = r16.F;
        if (r17 == null) goto L59;
        return r17.a(this, r5, r6, (CharSequence) r16.f22259l.get(r6));
    }

    final void d() {
        RecyclerView r3 = this.f22217i;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass1(this));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.f22216h == null) goto L5;
        DialogUtils.f(this, this.f22211c);
    L5:
        super.dismiss();
    }

    public final MDButton e(DialogAction r3) {
        int r4 = AnonymousClass4.f22235a[r3.ordinal()];
        if (r4 == 1) goto L11;
        if (r4 == 2) goto L9;
        return this.f22225q;
    L9:
        return this.f22227s;
    L11:
        return this.f22226r;
    }

    public final Builder f() {
        return this.f22211c;
    }

    @Override // com.afollestad.materialdialogs.DialogBase, android.app.Dialog
    public /* bridge */ /* synthetic */ View findViewById(int r3) {
        return super.findViewById(r3);
    }

    Drawable g(DialogAction r3, boolean r4) {
        if (r4 == false) goto L13;
        Builder r5 = this.f22211c;
        if (r5.L0 != 0) goto L7;
        Drawable r6 = DialogUtils.p(r5.f22237a, R.attr.md_btn_stacked_selector);
        if (r6 == null) goto L12;
        return r6;
    L12:
        return DialogUtils.p(getContext(), R.attr.md_btn_stacked_selector);
    L7:
        return ResourcesCompat.getDrawable(r5.f22237a.getResources(), this.f22211c.L0, null);
    L13:
        int r7 = AnonymousClass4.f22235a[r3.ordinal()];
        if (r7 != 1) goto L16;
        Builder r8 = this.f22211c;
        if (r8.N0 != 0) goto L38;
        Drawable r9 = DialogUtils.p(r8.f22237a, R.attr.md_btn_neutral_selector);
        if (r9 == null) goto L42;
        return r9;
    L42:
        Drawable r10 = DialogUtils.p(getContext(), R.attr.md_btn_neutral_selector);
        RippleHelper.a(r10, this.f22211c.f22251h);
        return r10;
    L38:
        return ResourcesCompat.getDrawable(r8.f22237a.getResources(), this.f22211c.N0, null);
    L16:
        if (r7 == 2) goto L26;
        Builder r11 = this.f22211c;
        if (r11.M0 != 0) goto L20;
        Drawable r12 = DialogUtils.p(r11.f22237a, R.attr.md_btn_positive_selector);
        if (r12 == null) goto L24;
        return r12;
    L24:
        Drawable r13 = DialogUtils.p(getContext(), R.attr.md_btn_positive_selector);
        RippleHelper.a(r13, this.f22211c.f22251h);
        return r13;
    L20:
        return ResourcesCompat.getDrawable(r11.f22237a.getResources(), this.f22211c.M0, null);
    L26:
        Builder r14 = this.f22211c;
        if (r14.O0 != 0) goto L29;
        Drawable r15 = DialogUtils.p(r14.f22237a, R.attr.md_btn_negative_selector);
        if (r15 == null) goto L33;
        return r15;
    L33:
        Drawable r16 = DialogUtils.p(getContext(), R.attr.md_btn_negative_selector);
        RippleHelper.a(r16, this.f22211c.f22251h);
        return r16;
    L29:
        return ResourcesCompat.getDrawable(r14.f22237a.getResources(), this.f22211c.O0, null);
    }

    public final TextView h() {
        return this.f22215g;
    }

    public final int i() {
        ProgressBar r3 = this.f22220l;
        if (r3 != null) goto L7;
        return -1;
    L7:
        return r3.getProgress();
    }

    public final EditText j() {
        return this.f22216h;
    }

    final Drawable k() {
        Builder r3 = this.f22211c;
        if (r3.K0 != 0) goto L5;
        Drawable r4 = DialogUtils.p(r3.f22237a, R.attr.md_list_selector);
        if (r4 == null) goto L10;
        return r4;
    L10:
        return DialogUtils.p(getContext(), R.attr.md_list_selector);
    L5:
        return ResourcesCompat.getDrawable(r3.f22237a.getResources(), this.f22211c.K0, null);
    }

    public final int l() {
        ProgressBar r3 = this.f22220l;
        if (r3 != null) goto L7;
        return -1;
    L7:
        return r3.getMax();
    }

    public ProgressBar m() {
        return this.f22220l;
    }

    public final View n() {
        return this.f22203a;
    }

    public final void o(int r3) {
        v(i() + r3);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        DialogAction r3 = (DialogAction) r4.getTag();
        int r5 = AnonymousClass4.f22235a[r3.ordinal()];
        if (r5 != 1) goto L5;
        ButtonCallback r6 = this.f22211c.f22287z;
        if (r6 == null) goto L43;
        r6.a(this);
        this.f22211c.f22287z.c(this);
    L43:
        SingleButtonCallback r7 = this.f22211c.C;
        if (r7 == null) goto L47;
        r7.onClick(this, r3);
    L47:
        if (this.f22211c.R == false) goto L49;
        dismiss();
    L49:
        SingleButtonCallback r8 = this.f22211c.D;
        if (r8 == null) goto L53;
        r8.onClick(this, r3);
        return;
    L53:
        return;
    L5:
        if (r5 != 2) goto L7;
        ButtonCallback r9 = this.f22211c.f22287z;
        if (r9 == null) goto L34;
        r9.a(this);
        this.f22211c.f22287z.b(this);
    L34:
        SingleButtonCallback r10 = this.f22211c.B;
        if (r10 == null) goto L38;
        r10.onClick(this, r3);
    L38:
        if (this.f22211c.R == false) goto L49;
        cancel();
        goto L49
    L7:
        if (r5 != 3) goto L49;
        ButtonCallback r11 = this.f22211c.f22287z;
        if (r11 == null) goto L12;
        r11.a(this);
        this.f22211c.f22287z.d(this);
    L12:
        SingleButtonCallback r12 = this.f22211c.A;
        if (r12 == null) goto L16;
        r12.onClick(this, r3);
    L16:
        if (this.f22211c.J == true) goto L19;
        t(r4);
    L19:
        if (this.f22211c.I == true) goto L21;
        s();
    L21:
        Builder r13 = this.f22211c;
        InputCallback r14 = r13.f22266o0;
        if (r14 == null) goto L29;
        EditText r15 = this.f22216h;
        if (r15 == null) goto L29;
        if (r13.f22272r0 == true) goto L29;
        r14.a(this, r15.getText());
    L29:
        if (this.f22211c.R == false) goto L49;
        dismiss();
        goto L49
    }

    @Override // com.afollestad.materialdialogs.DialogBase, android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface r3) {
        if (this.f22216h == null) goto L7;
        DialogUtils.u(this, this.f22211c);
        if (this.f22216h.getText().length() <= 0) goto L7;
        EditText r4 = this.f22216h;
        r4.setSelection(r4.getText().length());
    L7:
        super.onShow(r3);
    }

    void p(int r6, boolean r7) {
        TextView r3 = this.f22223o;
        if (r3 == null) goto L30;
        boolean r4 = false;
        if (this.f22211c.f22276t0 <= 0) goto L7;
        r3.setText(String.format(Locale.getDefault(), "%d/%d", new Object[]{Integer.valueOf(r6), Integer.valueOf(this.f22211c.f22276t0)}));
        this.f22223o.setVisibility(0);
    L9:
        if (r7 == false) goto L11;
        if (r6 != 0) goto L11;
    L16:
        r4 = true;
    L17:
        Builder r8 = this.f22211c;
        if (r4 == false) goto L20;
        int r9 = r8.f22278u0;
    L21:
        Builder r10 = this.f22211c;
        if (r4 == false) goto L24;
        int r11 = r10.f22278u0;
    L26:
        if (this.f22211c.f22276t0 <= 0) goto L28;
        this.f22223o.setTextColor(r9);
    L28:
        MDTintHelper.e(this.f22216h, r11);
        e(DialogAction.f22199a).setEnabled(!r4);
        return;
    L24:
        r11 = r10.f22275t;
        goto L26
    L20:
        r9 = r8.f22255j;
    L11:
        Builder r12 = this.f22211c;
        int r5 = r12.f22276t0;
        if (r5 <= 0) goto L15;
        if (r6 > r5) goto L16;
    L15:
        if (r6 >= r12.f22274s0) goto L17;
    L7:
        r3.setVisibility(8);
        goto L9
    }

    final void q() {
        if (this.f22217i == null) goto L20;
        ArrayList r3 = this.f22211c.f22259l;
        if (r3 == null) goto L10;
        if (r3.size() == 0) goto L10;
    L12:
        Builder r4 = this.f22211c;
        if (r4.Y != null) goto L15;
        r4.Y = new LinearLayoutManager(getContext());
    L15:
        this.f22217i.setLayoutManager(this.f22211c.Y);
        this.f22217i.setAdapter(this.f22211c.X);
        if (this.f22228t == null) goto L19;
        ((DefaultRvAdapter) this.f22211c.X).t(this);
        return;
    L19:
        return;
    L10:
        if (this.f22211c.X != null) goto L12;
        return;
    }

    public boolean r() {
        CheckBox r3 = this.f22224p;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isChecked() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.afollestad.materialdialogs.DialogBase, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(int r3) {
        super.setContentView(r3);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence r3) {
        this.f22214f.setText(r3);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();     // Catch: WindowManager.BadTokenException -> L4
        return;
    L5:
        throw new DialogException("Bad window token, you cannot show a dialog before an Activity is created or after it's hidden.");
    }

    void u() {
        EditText r3 = this.f22216h;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.addTextChangedListener(new AnonymousClass3(this));
    }

    public final void v(int r3) {
        if (this.f22211c.f22258k0 > (-2)) goto L6;
        Log.w("MaterialDialog", "Calling setProgress(int) on an indeterminate progress dialog has no effect!");
        return;
    L6:
        this.f22220l.setProgress(r3);
        this.f22212d.post(new AnonymousClass2(this));
    }

    public void w(int r3) {
        Builder r4 = this.f22211c;
        r4.O = r3;
        RecyclerView.Adapter r5 = r4.X;
        if (r5 == null) goto L9;
        if ((r5 instanceof DefaultRvAdapter) == false) goto L9;
        r5.notifyDataSetChanged();
        return;
    L9:
        throw new IllegalStateException("You can only use setSelectedIndex() with the default adapter implementation.");
    }

    public final void x(TextView r3, Typeface r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        r3.setPaintFlags(r3.getPaintFlags() | 128);
        r3.setTypeface(r4);
    }

    @Override // com.afollestad.materialdialogs.DialogBase, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(View r3) {
        super.setContentView(r3);
    }

    @Override // android.app.Dialog
    public final void setTitle(int r3) {
        setTitle(this.f22211c.f22237a.getString(r3));
    }

    @Override // com.afollestad.materialdialogs.DialogBase, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(View r3, ViewGroup.LayoutParams r4) {
        super.setContentView(r3, r4);
    }
}
