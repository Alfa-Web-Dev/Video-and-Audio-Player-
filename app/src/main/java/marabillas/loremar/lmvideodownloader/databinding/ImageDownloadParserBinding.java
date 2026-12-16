package marabillas.loremar.lmvideodownloader.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.rocks.themelibrary.ui.RoundCornerImageView;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class ImageDownloadParserBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f94867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f94868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f94869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CustomRelativeLayout f94870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f94871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f94872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RoundCornerImageView f94873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f94874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f94875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final EditText f94876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinearLayout f94877k;

    private ImageDownloadParserBinding(LinearLayout r3, ImageView r4, ImageView r5, CustomRelativeLayout r6, TextView r7, TextView r8, RoundCornerImageView r9, TextView r10, TextView r11, EditText r12, LinearLayout r13) {
        this.f94867a = r3;
        this.f94868b = r4;
        this.f94869c = r5;
        this.f94870d = r6;
        this.f94871e = r7;
        this.f94872f = r8;
        this.f94873g = r9;
        this.f94874h = r10;
        this.f94875i = r11;
        this.f94876j = r12;
        this.f94877k = r13;
    }

    public static ImageDownloadParserBinding a(View r14) {
        int r3 = R.id.bs_cancel;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r14, r3);
        if (r4 == null) goto L23;
        r3 = R.id.downloaImage;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r14, r3);
        if (r5 == null) goto L23;
        r3 = R.id.downloadButton;
        CustomRelativeLayout r6 = (CustomRelativeLayout) ViewBindings.findChildViewById(r14, r3);
        if (r6 == null) goto L23;
        r3 = R.id.downloadCompletedExt;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r7 == null) goto L23;
        r3 = R.id.downloadCompletedSize;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r8 == null) goto L23;
        r3 = R.id.imageThumbnail;
        RoundCornerImageView r9 = (RoundCornerImageView) ViewBindings.findChildViewById(r14, r3);
        if (r9 == null) goto L23;
        r3 = R.id.positive_button;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r10 == null) goto L23;
        r3 = R.id.txtHeaderTitle;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r11 == null) goto L23;
        r3 = R.id.videofileName;
        EditText r12 = (EditText) ViewBindings.findChildViewById(r14, r3);
        if (r12 == null) goto L23;
        LinearLayout r13 = (LinearLayout) r14;
        return new ImageDownloadParserBinding(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r3)));
    }

    public LinearLayout b() {
        return this.f94867a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
