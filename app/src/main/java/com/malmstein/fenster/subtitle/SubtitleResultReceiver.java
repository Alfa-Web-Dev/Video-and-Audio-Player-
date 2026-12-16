package com.malmstein.fenster.subtitle;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes5.dex */
public class SubtitleResultReceiver extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SoftReference f51068a;

    public SubtitleResultReceiver(SubtitleCallback r3, Handler r4) {
        super(r4);
        this.f51068a = new SoftReference(r3);
    }

    @Override // android.os.ResultReceiver
    protected void onReceiveResult(int r3, Bundle r4) {
        if (this.f51068a.get() != null) goto L5;
    L13:
        super.onReceiveResult(r3, r4);
        return;
    L5:
        if (r3 != 1) goto L8;
        ((SubtitleCallback) this.f51068a.get()).a((Uri) r4.getParcelable("SUBTITLE_URI"));
        goto L13
    L8:
        if (r3 != 2) goto L11;
        ((SubtitleCallback) this.f51068a.get()).c(r4.getParcelableArrayList("SUBTITLE_LIST"));
        goto L13
    L11:
        if (r3 != 3) goto L13;
        ((SubtitleCallback) this.f51068a.get()).j();
        goto L13
    }
}
