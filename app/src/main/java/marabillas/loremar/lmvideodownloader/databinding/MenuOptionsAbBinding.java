package marabillas.loremar.lmvideodownloader.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class MenuOptionsAbBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f94886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f94887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f94888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f94889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f94890e;

    private MenuOptionsAbBinding(LinearLayout r3, LinearLayout r4, LinearLayout r5, LinearLayout r6, TextView r7) {
        this.f94886a = r3;
        this.f94887b = r4;
        this.f94888c = r5;
        this.f94889d = r6;
        this.f94890e = r7;
    }

    public static MenuOptionsAbBinding a(View r8) {
        int r3 = R.id.invite;
        LinearLayout r4 = (LinearLayout) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.language;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.settings;
        LinearLayout r6 = (LinearLayout) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.tvSelectedLanguage;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new MenuOptionsAbBinding((LinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public LinearLayout b() {
        return this.f94886a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
