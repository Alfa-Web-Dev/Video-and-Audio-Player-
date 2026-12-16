package marabillas.loremar.lmvideodownloader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class AddNewBookmarkDialogBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f94662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f94663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EditText f94664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EditText f94665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f94666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f94667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f94668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f94669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f94670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f94671j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f94672k;

    private AddNewBookmarkDialogBinding(LinearLayout r3, TextView r4, EditText r5, EditText r6, FrameLayout r7, ImageView r8, LinearLayout r9, TextView r10, TextView r11, TextView r12, TextView r13) {
        this.f94662a = r3;
        this.f94663b = r4;
        this.f94664c = r5;
        this.f94665d = r6;
        this.f94666e = r7;
        this.f94667f = r8;
        this.f94668g = r9;
        this.f94669h = r10;
        this.f94670i = r11;
        this.f94671j = r12;
        this.f94672k = r13;
    }

    public static AddNewBookmarkDialogBinding a(View r14) {
        int r3 = R.id.cancel;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r4 == null) goto L25;
        r3 = R.id.edBookmarkName;
        EditText r5 = (EditText) ViewBindings.findChildViewById(r14, r3);
        if (r5 == null) goto L25;
        r3 = R.id.edBookmarkURL;
        EditText r6 = (EditText) ViewBindings.findChildViewById(r14, r3);
        if (r6 == null) goto L25;
        r3 = R.id.flUrlIconBg;
        FrameLayout r7 = (FrameLayout) ViewBindings.findChildViewById(r14, r3);
        if (r7 == null) goto L25;
        r3 = R.id.ivUrlGlobe;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r14, r3);
        if (r8 == null) goto L25;
        r3 = R.id.layoutUrlInput;
        LinearLayout r9 = (LinearLayout) ViewBindings.findChildViewById(r14, r3);
        if (r9 == null) goto L25;
        r3 = R.id.save;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r10 == null) goto L25;
        r3 = R.id.tvPasteUrl;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r11 == null) goto L25;
        r3 = R.id.tvUrlHelper;
        TextView r12 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r12 == null) goto L25;
        r3 = R.id.tvWebAddressLabel;
        TextView r13 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r13 == null) goto L25;
        return new AddNewBookmarkDialogBinding((LinearLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r3)));
    }

    public static AddNewBookmarkDialogBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static AddNewBookmarkDialogBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.add_new_bookmark_dialog, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f94662a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
