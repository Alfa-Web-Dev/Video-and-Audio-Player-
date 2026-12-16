package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.RelativeLayout;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ViewOnLongClickListenerC2016jo implements View.OnLongClickListener {

    @Nullable
    public final RelativeLayout A00;

    @Nullable
    public final C2617tf A01;

    public ViewOnLongClickListenerC2016jo(C2617tf r3, RelativeLayout r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View r6) {
        if (this.A01 != null) goto L5;
    L7:
        return true;
    L5:
        if (this.A00 == null) goto L7;
        this.A01.setBounds(0, 0, this.A00.getWidth(), this.A00.getHeight());
        this.A01.A0D(!this.A01.A0E());
        goto L7
    }
}
