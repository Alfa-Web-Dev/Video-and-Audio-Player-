package com.mbridge.msdk.widget;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f58494a;

    public a() {
        this.f58494a = 0;
    }

    protected abstract void a(View r3);

    @Override // android.view.View.OnClickListener
    public void onClick(View r7) {
        long r3 = Calendar.getInstance().getTimeInMillis();
        if ((r3 - this.f58494a) <= 2000) goto L6;
        this.f58494a = r3;
        a(r7);
        return;
    }
}
