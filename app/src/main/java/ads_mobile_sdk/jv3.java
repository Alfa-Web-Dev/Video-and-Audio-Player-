package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class jv3 implements j34 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8157a;

    public jv3() {
        this.f8157a = new ArrayList();
    }

    @Override // ads_mobile_sdk.j34
    public final void a(HashMap r3) {
    }

    @Override // ads_mobile_sdk.j34
    public final void b(HashMap r3) {
    }

    @Override // ads_mobile_sdk.j34
    public final synchronized void a(HashMap r3, Context r4, View r5) {
        monitor-enter(this);
        r3.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_VST, new ArrayList(this.f8157a));     // Catch: Throwable -> L6
        this.f8157a.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
