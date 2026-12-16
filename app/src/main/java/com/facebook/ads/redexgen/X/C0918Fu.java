package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0918Fu extends AbstractRunnableC2321oq {
    public static String[] A02;
    public final /* synthetic */ DialogInterface A00;
    public final /* synthetic */ DialogInterfaceOnClickListenerC2444qs A01;

    static {
        A02 = new String[]{"r", "tRYI", "7UJuVMqBcP2QEoAe5I9ReZPElv0qEy55", "leQvAr8Bdm", "IrxDcEzjLLQBxw", "x58zC904VQqUCNnuzCjkyAfM", "58DZzAqOGTGaE", "1xO3"};
    }

    public C0918Fu(DialogInterfaceOnClickListenerC2444qs r3, DialogInterface r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        if (C0917Ft.A01(this.A01.A01) == null) goto L5;
        C0917Ft.A01(this.A01.A01).AIB(AbstractC2295oP.A03(C0917Ft.A00(this.A01.A01)), new C1446aV().A05(C0917Ft.A04(this.A01.A01, this.A01.A00.getText().toString())).A08());
    L5:
        DialogInterface r3 = this.A00;
        if (A02[6].length() != 13) goto L8;
        A02[6] = "1hADnGgCLejuT";
        r3.cancel();
        return;
    L8:
        throw new RuntimeException();
    }
}
