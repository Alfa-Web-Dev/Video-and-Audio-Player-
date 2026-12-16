package marabillas.loremar.lmvideodownloader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class ActivityMediaStorageBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f94651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f94652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f94653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f94654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f94655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f94656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f94657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f94658h;

    private ActivityMediaStorageBinding(LinearLayout r3, FrameLayout r4, ImageView r5, ImageView r6, ImageView r7, LinearLayout r8, TextView r9, TextView r10) {
        this.f94651a = r3;
        this.f94652b = r4;
        this.f94653c = r5;
        this.f94654d = r6;
        this.f94655e = r7;
        this.f94656f = r8;
        this.f94657g = r9;
        this.f94658h = r10;
    }

    public static ActivityMediaStorageBinding a(View r11) {
        int r3 = R.id.container_media_storage;
        FrameLayout r4 = (FrameLayout) ViewBindings.findChildViewById(r11, r3);
        if (r4 == null) goto L19;
        r3 = R.id.img_back;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r5 == null) goto L19;
        r3 = R.id.img_media_filter;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r6 == null) goto L19;
        r3 = R.id.img_media_select_all;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r7 == null) goto L19;
        r3 = R.id.titleLl;
        LinearLayout r8 = (LinearLayout) ViewBindings.findChildViewById(r11, r3);
        if (r8 == null) goto L19;
        r3 = R.id.tv_media_subtitle;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r9 == null) goto L19;
        r3 = R.id.tv_media_title;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r10 == null) goto L19;
        return new ActivityMediaStorageBinding((LinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r3)));
    }

    public static ActivityMediaStorageBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static ActivityMediaStorageBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.activity_media_storage, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f94651a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
