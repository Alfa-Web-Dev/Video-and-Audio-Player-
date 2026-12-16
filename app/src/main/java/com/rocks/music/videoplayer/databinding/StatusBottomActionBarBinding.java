package com.rocks.music.videoplayer.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class StatusBottomActionBarBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f70894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f70895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f70896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f70897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f70898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f70899f;

    private StatusBottomActionBarBinding(LinearLayout r3, LinearLayout r4, LinearLayout r5, LinearLayout r6, LinearLayout r7, LinearLayout r8) {
        this.f70894a = r3;
        this.f70895b = r4;
        this.f70896c = r5;
        this.f70897d = r6;
        this.f70898e = r7;
        this.f70899f = r8;
    }

    public static StatusBottomActionBarBinding a(View r9) {
        int r3 = R.id.statusActionDelete;
        LinearLayout r4 = (LinearLayout) ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L13;
        r3 = R.id.statusActionMove;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r9, r3);
        if (r5 == null) goto L13;
        r3 = R.id.statusActionPrivate;
        LinearLayout r6 = (LinearLayout) ViewBindings.findChildViewById(r9, r3);
        if (r6 == null) goto L13;
        r3 = R.id.statusActionShare;
        LinearLayout r7 = (LinearLayout) ViewBindings.findChildViewById(r9, r3);
        if (r7 == null) goto L13;
        LinearLayout r8 = (LinearLayout) r9;
        return new StatusBottomActionBarBinding(r8, r4, r5, r6, r7, r8);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public LinearLayout b() {
        return this.f70894a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
