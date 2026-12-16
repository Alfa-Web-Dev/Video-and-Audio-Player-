package marabillas.loremar.lmvideodownloader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class ReelsHelpScreenBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f94918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f94919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CustomRelativeLayout f94920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScrollView f94921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f94922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f94923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f94924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f94925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f94926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f94927j;

    private ReelsHelpScreenBinding(LinearLayout r3, ImageView r4, CustomRelativeLayout r5, ScrollView r6, ImageView r7, ImageView r8, ImageView r9, ImageView r10, ImageView r11, ImageView r12) {
        this.f94918a = r3;
        this.f94919b = r4;
        this.f94920c = r5;
        this.f94921d = r6;
        this.f94922e = r7;
        this.f94923f = r8;
        this.f94924g = r9;
        this.f94925h = r10;
        this.f94926i = r11;
        this.f94927j = r12;
    }

    public static ReelsHelpScreenBinding a(View r13) {
        int r3 = R.id.cancel;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r4 == null) goto L23;
        r3 = R.id.reels;
        CustomRelativeLayout r5 = (CustomRelativeLayout) ViewBindings.findChildViewById(r13, r3);
        if (r5 == null) goto L23;
        r3 = R.id.scrollview;
        ScrollView r6 = (ScrollView) ViewBindings.findChildViewById(r13, r3);
        if (r6 == null) goto L23;
        r3 = R.id.step_1;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r7 == null) goto L23;
        r3 = R.id.step_2;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r8 == null) goto L23;
        r3 = R.id.step_3;
        ImageView r9 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r9 == null) goto L23;
        r3 = R.id.step_4;
        ImageView r10 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r10 == null) goto L23;
        r3 = R.id.step_5;
        ImageView r11 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r11 == null) goto L23;
        r3 = R.id.step_6;
        ImageView r12 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r12 == null) goto L23;
        return new ReelsHelpScreenBinding((LinearLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r3)));
    }

    public static ReelsHelpScreenBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static ReelsHelpScreenBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.reels_help_screen, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f94918a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
