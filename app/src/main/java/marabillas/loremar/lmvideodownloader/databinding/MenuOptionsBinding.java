package marabillas.loremar.lmvideodownloader.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class MenuOptionsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f94891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f94892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f94893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f94894d;

    private MenuOptionsBinding(LinearLayout r3, LinearLayout r4, LinearLayout r5, LinearLayout r6) {
        this.f94891a = r3;
        this.f94892b = r4;
        this.f94893c = r5;
        this.f94894d = r6;
    }

    public static MenuOptionsBinding a(View r4) {
        int r3 = R.id.invite;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L11;
        r3 = R.id.language;
        LinearLayout r6 = (LinearLayout) ViewBindings.findChildViewById(r4, r3);
        if (r6 == null) goto L11;
        r3 = R.id.settings;
        LinearLayout r7 = (LinearLayout) ViewBindings.findChildViewById(r4, r3);
        if (r7 == null) goto L11;
        return new MenuOptionsBinding((LinearLayout) r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public LinearLayout b() {
        return this.f94891a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
