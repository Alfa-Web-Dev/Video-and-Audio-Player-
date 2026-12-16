package marabillas.loremar.lmvideodownloader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class HowToUseFbBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f94858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f94859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f94860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f94861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f94862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f94863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f94864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ViewPager2 f94865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ViewPager2 f94866i;

    private HowToUseFbBinding(LinearLayout r3, TextView r4, TextView r5, TextView r6, TextView r7, ImageView r8, ImageView r9, ViewPager2 r10, ViewPager2 r11) {
        this.f94858a = r3;
        this.f94859b = r4;
        this.f94860c = r5;
        this.f94861d = r6;
        this.f94862e = r7;
        this.f94863f = r8;
        this.f94864g = r9;
        this.f94865h = r10;
        this.f94866i = r11;
    }

    public static HowToUseFbBinding a(View r12) {
        int r3 = R.id.red_text;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r4 == null) goto L21;
        r3 = R.id.step_1;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r5 == null) goto L21;
        r3 = R.id.step_2;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r6 == null) goto L21;
        r3 = R.id.step_3;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r7 == null) goto L21;
        r3 = R.id.step_3_fb;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r12, r3);
        if (r8 == null) goto L21;
        r3 = R.id.step_3_insta;
        ImageView r9 = (ImageView) ViewBindings.findChildViewById(r12, r3);
        if (r9 == null) goto L21;
        r3 = R.id.view_pager1;
        ViewPager2 r10 = (ViewPager2) ViewBindings.findChildViewById(r12, r3);
        if (r10 == null) goto L21;
        r3 = R.id.view_pager2;
        ViewPager2 r11 = (ViewPager2) ViewBindings.findChildViewById(r12, r3);
        if (r11 == null) goto L21;
        return new HowToUseFbBinding((LinearLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r3)));
    }

    public static HowToUseFbBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.how_to_use_fb, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f94858a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
