package com.rocks.themelibrary.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.rocks.themelibrary.MyLogsKt;
import com.rocks.themelibrary.R;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class AppProgressDialog extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WeakReference f76596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f76597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f76598c;

    public interface OnShowAd {
        void onComplete();
    }

    public AppProgressDialog(Context r3) {
        super(r3, R.style.appProgressDialog);
        this.f76597b = 1000;
        this.f76596a = new WeakReference(r3);
        setContentView(R.layout.app_progessbar_dailog);
    }

    public void a(int r3) {
        ((TextView) findViewById(R.id.message)).setText(r3);
    }

    public void b(OnShowAd r3) {
        r3.onComplete();     // Catch: Throwable -> L4
        return;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
    }

    @Override // android.app.Dialog
    public void show() {
        WeakReference r3 = this.f76596a;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.get() != null) goto L7;
        return;
    L7:
        if ((this.f76596a.get() instanceof Activity) == false) goto L21;
        Activity r4 = (Activity) this.f76596a.get();
        if (r4 != null) goto L11;
        return;
    L11:
        if (r4.isDestroyed() == true) goto L23;
        super.show();     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        MyLogsKt.a(new Throwable("EXception in AppProgressDialog", e));
        return;
    L23:
        return;
    }

    public AppProgressDialog(Context r3, boolean r4) {
        super(r3, R.style.appProgressDialog);
        this.f76597b = 1000;
        this.f76596a = new WeakReference(r3);
        this.f76598c = r4;
        if (r4 == false) goto L6;
        setContentView(R.layout.app_ad_dailog);
        return;
    L6:
        setContentView(R.layout.app_progessbar_dailog);
    }
}
