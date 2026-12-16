package marabillas.loremar.lmvideodownloader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentMediaStorageBinding implements ViewBinding {
    public final TextView A;
    public final ConstraintLayout B;
    public final TextView C;
    public final ImageView D;
    public final TextView E;
    public final TextView F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScrollView f94770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f94771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f94772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f94773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f94774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f94775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f94776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f94777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConstraintLayout f94778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f94779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f94780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f94781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImageView f94782m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final FrameLayout f94783n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ProgressBar f94784o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ProgressBar f94785p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ConstraintLayout f94786q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ConstraintLayout f94787r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f94788s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f94789t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f94790u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f94791v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f94792w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f94793x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f94794y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f94795z;

    private FragmentMediaStorageBinding(ScrollView r3, ImageView r4, ConstraintLayout r5, ConstraintLayout r6, TextView r7, ImageView r8, TextView r9, TextView r10, ConstraintLayout r11, ImageView r12, TextView r13, TextView r14, ImageView r15, FrameLayout r16, ProgressBar r17, ProgressBar r18, ConstraintLayout r19, ConstraintLayout r110, TextView r111, TextView r20, TextView r21, TextView r22, TextView r23, TextView r24, TextView r25, TextView r26, TextView r27, ConstraintLayout r28, TextView r29, ImageView r30, TextView r31, TextView r32) {
        this.f94770a = r3;
        this.f94771b = r4;
        this.f94772c = r5;
        this.f94773d = r6;
        this.f94774e = r7;
        this.f94775f = r8;
        this.f94776g = r9;
        this.f94777h = r10;
        this.f94778i = r11;
        this.f94779j = r12;
        this.f94780k = r13;
        this.f94781l = r14;
        this.f94782m = r15;
        this.f94783n = r16;
        this.f94784o = r17;
        this.f94785p = r18;
        this.f94786q = r19;
        this.f94787r = r110;
        this.f94788s = r111;
        this.f94789t = r20;
        this.f94790u = r21;
        this.f94791v = r22;
        this.f94792w = r23;
        this.f94793x = r24;
        this.f94794y = r25;
        this.f94795z = r26;
        this.A = r27;
        this.B = r28;
        this.C = r29;
        this.D = r30;
        this.E = r31;
        this.F = r32;
    }

    public static FragmentMediaStorageBinding a(View r36) {
        int r3 = R.id.action_filter_duplicate;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r36, r3);
        if (r5 == null) goto L67;
        r3 = R.id.card_filter_duplicate;
        ConstraintLayout r6 = (ConstraintLayout) ViewBindings.findChildViewById(r36, r3);
        if (r6 == null) goto L67;
        r3 = R.id.card_videos;
        ConstraintLayout r7 = (ConstraintLayout) ViewBindings.findChildViewById(r36, r3);
        if (r7 == null) goto L67;
        r3 = R.id.flDecs;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r8 == null) goto L67;
        r3 = R.id.flImg;
        ImageView r9 = (ImageView) ViewBindings.findChildViewById(r36, r3);
        if (r9 == null) goto L67;
        r3 = R.id.img_photos;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r10 == null) goto L67;
        r3 = R.id.img_videos;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r11 == null) goto L67;
        r3 = R.id.junkCard;
        ConstraintLayout r12 = (ConstraintLayout) ViewBindings.findChildViewById(r36, r3);
        if (r12 == null) goto L67;
        r3 = R.id.junkPhotoImg;
        ImageView r13 = (ImageView) ViewBindings.findChildViewById(r36, r3);
        if (r13 == null) goto L67;
        r3 = R.id.junkTv1;
        TextView r14 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r14 == null) goto L67;
        r3 = R.id.junkTv2;
        TextView r15 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r15 == null) goto L67;
        r3 = R.id.junkVdImg;
        ImageView r16 = (ImageView) ViewBindings.findChildViewById(r36, r3);
        if (r16 == null) goto L67;
        r3 = R.id.nativeAdLayout;
        FrameLayout r17 = (FrameLayout) ViewBindings.findChildViewById(r36, r3);
        if (r17 == null) goto L67;
        r3 = R.id.progress_photos;
        ProgressBar r18 = (ProgressBar) ViewBindings.findChildViewById(r36, r3);
        if (r18 == null) goto L67;
        r3 = R.id.progress_videos;
        ProgressBar r19 = (ProgressBar) ViewBindings.findChildViewById(r36, r3);
        if (r19 == null) goto L67;
        r3 = R.id.rl_clean_video;
        ConstraintLayout r20 = (ConstraintLayout) ViewBindings.findChildViewById(r36, r3);
        if (r20 == null) goto L67;
        r3 = R.id.rl_photos;
        ConstraintLayout r21 = (ConstraintLayout) ViewBindings.findChildViewById(r36, r3);
        if (r21 == null) goto L67;
        r3 = R.id.space_filter_duplicate;
        TextView r22 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r22 == null) goto L67;
        r3 = R.id.space_photos;
        TextView r23 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r23 == null) goto L67;
        r3 = R.id.space_videos;
        TextView r24 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r24 == null) goto L67;
        r3 = R.id.tv_large_file_size;
        TextView r25 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r25 == null) goto L67;
        r3 = R.id.tv_photo_count;
        TextView r26 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r26 == null) goto L67;
        r3 = R.id.tv_photo_files;
        TextView r27 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r27 == null) goto L67;
        r3 = R.id.tv_video_count;
        TextView r28 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r28 == null) goto L67;
        r3 = R.id.tv_video_files;
        TextView r29 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r29 == null) goto L67;
        r3 = R.id.videoTv1;
        TextView r30 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r30 == null) goto L67;
        r3 = R.id.whatsappCleaner;
        ConstraintLayout r31 = (ConstraintLayout) ViewBindings.findChildViewById(r36, r3);
        if (r31 == null) goto L67;
        r3 = R.id.wpDecs;
        TextView r32 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r32 == null) goto L67;
        r3 = R.id.wpImg;
        ImageView r33 = (ImageView) ViewBindings.findChildViewById(r36, r3);
        if (r33 == null) goto L67;
        r3 = R.id.wpTv1;
        TextView r34 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r34 == null) goto L67;
        r3 = R.id.wpTxt;
        TextView r35 = (TextView) ViewBindings.findChildViewById(r36, r3);
        if (r35 == null) goto L67;
        return new FragmentMediaStorageBinding((ScrollView) r36, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35);
    L67:
        throw new NullPointerException("Missing required view with ID: ".concat(r36.getResources().getResourceName(r3)));
    }

    public static FragmentMediaStorageBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.fragment_media_storage, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ScrollView b() {
        return this.f94770a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
