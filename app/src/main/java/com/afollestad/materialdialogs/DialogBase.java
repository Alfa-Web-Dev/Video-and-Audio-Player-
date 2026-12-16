package com.afollestad.materialdialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import com.afollestad.materialdialogs.internal.MDRootLayout;

/* JADX INFO: loaded from: classes2.dex */
class DialogBase extends Dialog implements DialogInterface.OnShowListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected MDRootLayout f22203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogInterface.OnShowListener f22204b;

    DialogBase(Context r3, int r4) {
        super(r3, r4);
    }

    final void b() {
        super.setOnShowListener(this);
    }

    final void c(View r3) {
        super.setContentView(r3);
    }

    @Override // android.app.Dialog
    public View findViewById(int r3) {
        return this.f22203a.findViewById(r3);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface r3) {
        DialogInterface.OnShowListener r4 = this.f22204b;
        if (r4 == null) goto L6;
        r4.onShow(r3);
        return;
    }

    @Override // android.app.Dialog
    public void setContentView(int r3) {
        throw new IllegalAccessError("setContentView() is not supported in MaterialDialog. Specify a custom view in the Builder instead.");
    }

    @Override // android.app.Dialog
    public final void setOnShowListener(DialogInterface.OnShowListener r3) {
        this.f22204b = r3;
    }

    @Override // android.app.Dialog
    public void setContentView(View r3) {
        throw new IllegalAccessError("setContentView() is not supported in MaterialDialog. Specify a custom view in the Builder instead.");
    }

    @Override // android.app.Dialog
    public void setContentView(View r3, ViewGroup.LayoutParams r4) {
        throw new IllegalAccessError("setContentView() is not supported in MaterialDialog. Specify a custom view in the Builder instead.");
    }
}
