package com.google.android.play.core.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class PlayCoreDialogWrapperActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ResultReceiver f34307a;

    public PlayCoreDialogWrapperActivity() {
    }

    private final void a() {
        ResultReceiver r3 = this.f34307a;
        if (r3 == null) goto L6;
        r3.send(3, new Bundle());
        return;
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int r3, int r4, Intent r5) {
        super.onActivityResult(r3, r4, r5);
        if (r3 != 0) goto L11;
        ResultReceiver r6 = this.f34307a;
        if (r6 == null) goto L11;
        if (r4 != (-1)) goto L9;
        r6.send(1, new Bundle());
        goto L11
    L9:
        if (r4 != 0) goto L11;
        r6.send(2, new Bundle());
    L11:
        finish();
    }

    @Override // android.app.Activity
    protected final void onCreate(Bundle r10) {
        int r3 = getIntent().getIntExtra("window_flags", 0);
        if (r3 == 0) goto L6;
        getWindow().getDecorView().setSystemUiVisibility(r3);
        Intent r4 = new Intent();
        r4.putExtra("window_flags", r3);
    L5:
        Intent r5 = r4;
        super.onCreate(r10);
        if (r10 != null) goto L21;
        this.f34307a = (ResultReceiver) getIntent().getParcelableExtra("result_receiver");
        Bundle r11 = getIntent().getExtras();
        if (r11 != null) goto L26;
        a();
        finish();
        return;
    L26:
        startIntentSenderForResult(((PendingIntent) r11.get("confirmation_intent")).getIntentSender(), 0, r5, 0, 0, 0);     // Catch: IntentSender.SendIntentException -> L23
        return;
    L19:
        a();
        finish();
        return;
    L21:
        this.f34307a = (ResultReceiver) r10.getParcelable("result_receiver");
        return;
    L6:
        r4 = null;
        goto L5
    }

    @Override // android.app.Activity
    protected final void onSaveInstanceState(Bundle r3) {
        r3.putParcelable("result_receiver", this.f34307a);
    }
}
