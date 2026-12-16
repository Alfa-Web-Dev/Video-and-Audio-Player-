package com.mbridge.msdk.mbbid.common.net;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends com.mbridge.msdk.foundation.same.net.c<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f54652a = "c";

    static {
    }

    public c(String r3, String r4) {
        this.unitId = r4;
        this.placementId = r3;
    }

    private void a(List<g> r4, JSONObject r5) {
        int r6 = r5.optInt("status");
        if (200 != r6) goto L10;
        BidResponsedEx r3 = BidResponsedEx.parseBidResponsedEx(r5.optJSONObject("data"), this.unitId);
        if (r3 == null) goto L8;
        a(r3);
        return;
    L8:
        a(r6, r5.optString(NotificationCompat.CATEGORY_MESSAGE));
        return;
    L10:
        a(r6, r5.optString(NotificationCompat.CATEGORY_MESSAGE));
    }

    public abstract void a(int r3, String r4);

    public abstract void a(BidResponsedEx r3);

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a r4) {
        q0.b(f54652a, "errorCode = " + r4.f53857a);
        a(r4.f53857a, com.mbridge.msdk.foundation.same.net.utils.a.a(r4));
    }

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onSuccess(e<JSONObject> r3) {
        super.onSuccess(r3);
        if (r3 == null) goto L8;
        com.mbridge.msdk.foundation.same.net.toolbox.a r4 = r3.f53855b;
        if (r4 == null) goto L9;
        a(r4.f53878b, r3.f53856c);
        return;
    L9:
        return;
    }
}
