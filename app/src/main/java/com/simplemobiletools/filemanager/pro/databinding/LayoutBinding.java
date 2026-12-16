package com.simplemobiletools.filemanager.pro.databinding;

import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.simplemobiletools.filemanager.pro.R;

/* JADX INFO: loaded from: classes6.dex */
public final class LayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HorizontalScrollView f79047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f79048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f79049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f79050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f79051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f79052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f79053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f79054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f79055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinearLayout f79056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinearLayout f79057k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinearLayout f79058l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinearLayout f79059m;

    private LayoutBinding(HorizontalScrollView r3, LinearLayout r4, LinearLayout r5, LinearLayout r6, LinearLayout r7, LinearLayout r8, LinearLayout r9, LinearLayout r10, LinearLayout r11, LinearLayout r12, LinearLayout r13, LinearLayout r14, LinearLayout r15) {
        this.f79047a = r3;
        this.f79048b = r4;
        this.f79049c = r5;
        this.f79050d = r6;
        this.f79051e = r7;
        this.f79052f = r8;
        this.f79053g = r9;
        this.f79054h = r10;
        this.f79055i = r11;
        this.f79056j = r12;
        this.f79057k = r13;
        this.f79058l = r14;
        this.f79059m = r15;
    }

    public static LayoutBinding a(View r17) {
        int r3 = R.id.bottom_compress;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r5 == null) goto L29;
        r3 = R.id.bottom_copy_path;
        LinearLayout r6 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r6 == null) goto L29;
        r3 = R.id.bottom_copyto;
        LinearLayout r7 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r7 == null) goto L29;
        r3 = R.id.bottom_decompress;
        LinearLayout r8 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r8 == null) goto L29;
        r3 = R.id.bottom_delete;
        LinearLayout r9 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r9 == null) goto L29;
        r3 = R.id.bottom_details;
        LinearLayout r10 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r10 == null) goto L29;
        r3 = R.id.bottom_hide;
        LinearLayout r11 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r11 == null) goto L29;
        r3 = R.id.bottom_move;
        LinearLayout r12 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r12 == null) goto L29;
        r3 = R.id.bottom_openwith;
        LinearLayout r13 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r13 == null) goto L29;
        r3 = R.id.bottom_rename;
        LinearLayout r14 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r14 == null) goto L29;
        r3 = R.id.bottom_send;
        LinearLayout r15 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r15 == null) goto L29;
        r3 = R.id.bottom_unhide;
        LinearLayout r16 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r16 == null) goto L29;
        return new LayoutBinding((HorizontalScrollView) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r3)));
    }

    public HorizontalScrollView b() {
        return this.f79047a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
