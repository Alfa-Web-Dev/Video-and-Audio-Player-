package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;
import android.widget.EditText;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class DialogInterfaceOnClickListenerC2444qs implements DialogInterface.OnClickListener {
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ C0917Ft A01;

    public DialogInterfaceOnClickListenerC2444qs(C0917Ft r3, EditText r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r3, int r4) {
        C0917Ft.A05(this.A01).execute(new C0918Fu(this, r3));
    }
}
