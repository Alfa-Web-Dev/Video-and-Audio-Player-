package ads_mobile_sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class ri3 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ si3 f13775a;

    public ri3() {
        this.f13775a = si3.f14548d;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r3, Intent r4) {
        if (r4.getAction().equals("android.intent.action.SCREEN_OFF") == false) goto L7;
        si3 r5 = this.f13775a;
        r5.a(true, r5.f14551c);
        this.f13775a.f14550b = true;
        return;
    L7:
        if (r4.getAction().equals("android.intent.action.SCREEN_ON") == false) goto L10;
        si3 r6 = this.f13775a;
        r6.a(false, r6.f14551c);
        this.f13775a.f14550b = false;
        return;
    }
}
