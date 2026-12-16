package marabillas.loremar.lmvideodownloader.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.rocks.themelibrary.ui.RoundCornerImageView;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class SuggestedAppLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f94940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f94941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f94942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f94943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CustomRelativeLayout f94944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RoundCornerImageView f94945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RoundCornerImageView f94946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RoundCornerImageView f94947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f94948i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f94949j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f94950k;

    private SuggestedAppLayoutBinding(CustomRelativeLayout r3, LinearLayout r4, LinearLayout r5, LinearLayout r6, CustomRelativeLayout r7, RoundCornerImageView r8, RoundCornerImageView r9, RoundCornerImageView r10, TextView r11, TextView r12, TextView r13) {
        this.f94940a = r3;
        this.f94941b = r4;
        this.f94942c = r5;
        this.f94943d = r6;
        this.f94944e = r7;
        this.f94945f = r8;
        this.f94946g = r9;
        this.f94947h = r10;
        this.f94948i = r11;
        this.f94949j = r12;
        this.f94950k = r13;
    }

    public static SuggestedAppLayoutBinding a(View r14) {
        int r3 = R.id.ad1;
        LinearLayout r4 = (LinearLayout) ViewBindings.findChildViewById(r14, r3);
        if (r4 == null) goto L23;
        r3 = R.id.ad2;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r14, r3);
        if (r5 == null) goto L23;
        r3 = R.id.ad3;
        LinearLayout r6 = (LinearLayout) ViewBindings.findChildViewById(r14, r3);
        if (r6 == null) goto L23;
        CustomRelativeLayout r7 = (CustomRelativeLayout) r14;
        r3 = R.id.app_icon1;
        RoundCornerImageView r8 = (RoundCornerImageView) ViewBindings.findChildViewById(r14, r3);
        if (r8 == null) goto L23;
        r3 = R.id.app_icon2;
        RoundCornerImageView r9 = (RoundCornerImageView) ViewBindings.findChildViewById(r14, r3);
        if (r9 == null) goto L23;
        r3 = R.id.app_icon3;
        RoundCornerImageView r10 = (RoundCornerImageView) ViewBindings.findChildViewById(r14, r3);
        if (r10 == null) goto L23;
        r3 = R.id.app_name1;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r11 == null) goto L23;
        r3 = R.id.app_name2;
        TextView r12 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r12 == null) goto L23;
        r3 = R.id.app_name3;
        TextView r13 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r13 == null) goto L23;
        return new SuggestedAppLayoutBinding(r7, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r3)));
    }

    public CustomRelativeLayout b() {
        return this.f94940a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
