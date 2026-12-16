package marabillas.loremar.lmvideodownloader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.ui.RoundCornerImageView;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class HomeBookmarkItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f94855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoundCornerImageView f94856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f94857c;

    private HomeBookmarkItemBinding(LinearLayout r3, RoundCornerImageView r4, TextView r5) {
        this.f94855a = r3;
        this.f94856b = r4;
        this.f94857c = r5;
    }

    public static HomeBookmarkItemBinding a(View r3) {
        int r4 = R.id.icon;
        RoundCornerImageView r5 = (RoundCornerImageView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.title;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        return new HomeBookmarkItemBinding((LinearLayout) r3, r5, r6);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static HomeBookmarkItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.home_bookmark_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f94855a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
