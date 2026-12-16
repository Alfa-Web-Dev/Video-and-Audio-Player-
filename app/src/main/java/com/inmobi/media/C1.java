package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class C1 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f46353a;

    public C1(Looper r3) {
        Intrinsics.h(r3, "looper");
        super(r3);
        this.f46353a = true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r4) {
        Intrinsics.h(r4, NotificationCompat.CATEGORY_MESSAGE);
        int r5 = r4.what;
        if (r5 != 1001) goto L9;
        if (this.f46353a == false) goto L9;
        this.f46353a = false;
        E1.a(false);
        Intrinsics.g("E1", "access$getTAG$p(...)");
        return;
    L9:
        if (r5 == 1002) goto L11;
        return;
    L11:
        if (this.f46353a == true) goto L15;
        this.f46353a = true;
        E1.a(true);
        Intrinsics.g("E1", "access$getTAG$p(...)");
        return;
    }
}
