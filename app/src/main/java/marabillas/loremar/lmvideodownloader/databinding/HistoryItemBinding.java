package marabillas.loremar.lmvideodownloader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class HistoryItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f94850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f94851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f94852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f94853d;

    private HistoryItemBinding(LinearLayout r3, ImageView r4, TextView r5, TextView r6) {
        this.f94850a = r3;
        this.f94851b = r4;
        this.f94852c = r5;
        this.f94853d = r6;
    }

    public static HistoryItemBinding a(View r4) {
        int r3 = R.id.visitedPageDelete;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L11;
        r3 = R.id.visitedPageTitle;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r6 == null) goto L11;
        r3 = R.id.visitedPageUrl;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r7 == null) goto L11;
        return new HistoryItemBinding((LinearLayout) r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public static HistoryItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.history_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f94850a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
