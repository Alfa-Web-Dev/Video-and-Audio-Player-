package com.mbridge.msdk.advanced.request;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d extends com.mbridge.msdk.foundation.same.net.c<JSONObject> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f51552c = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f51553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f51554b;

    static {
    }

    public d() {
    }

    private void b(List<g> r6, JSONObject r7) {
        int r3 = r7.optInt("status");
        if (1 != r3) goto L23;
        calcRequestTime(System.currentTimeMillis());
        String r4 = r7.optString("version");
        JSONObject r5 = r7.optJSONObject("data");
        if ("v5".equals(r4) == false) goto L7;
        CampaignUnit r8 = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(r5, this.f51554b);
    L8:
        if (r8 != null) goto L10;
    L15:
        if (r8 == null) goto L17;
        String r9 = r8.getMsg();
    L19:
        if (TextUtils.isEmpty(r9) == false) goto L21;
        r9 = r7.optString(NotificationCompat.CATEGORY_MESSAGE);
    L21:
        a(r3, r9);
        return;
    L17:
        r9 = null;
        goto L19
    L10:
        if (r8.getAds() == null) goto L15;
        if (r8.getAds().size() <= 0) goto L15;
        a(r6, r8);
        saveRequestTime(r8.getAds().size());
        return;
    L7:
        r8 = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(r5, this.f51554b);
        goto L8
    L23:
        a(r3, r7.optString(NotificationCompat.CATEGORY_MESSAGE));
    }

    public abstract void a(int r3, String r4);

    public void a(String r3) {
        this.f51554b = r3;
    }

    public abstract void a(List<Frame> r3);

    public abstract void a(List<g> r3, CampaignUnit r4);

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a r4) {
        q0.b(f51552c, "errorCode = " + r4.f53857a);
        a(r4.f53857a, com.mbridge.msdk.foundation.same.net.utils.a.a(r4));
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onSuccess(com.mbridge.msdk.foundation.same.net.e<JSONObject> r4) {
        super.onSuccess(r4);
        if (r4 == null) goto L14;
        com.mbridge.msdk.foundation.same.net.toolbox.a r3 = r4.f53855b;
        if (r3 == null) goto L15;
        int r5 = this.f51553a;
        if (r5 != 0) goto L11;
        b(r3.f53878b, r4.f53856c);
        return;
    L11:
        if (r5 != 1) goto L16;
        a(r3.f53878b, r4.f53856c);
        return;
    L16:
        return;
    L15:
        return;
    }

    private void a(List<g> r5, JSONObject r6) {
        int r7 = r6.optInt("status");
        if (1 != r7) goto L23;
        calcRequestTime(System.currentTimeMillis());
        if ("v5".equals(r6.optString("version")) == false) goto L7;
        CampaignUnit r3 = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(r6.optJSONObject("data"), this.f51554b);
    L8:
        if (r3 != null) goto L10;
    L15:
        if (r3 == null) goto L17;
        String r4 = r3.getMsg();
    L19:
        if (TextUtils.isEmpty(r4) == false) goto L21;
        r4 = r6.optString(NotificationCompat.CATEGORY_MESSAGE);
    L21:
        a(r7, r4);
        return;
    L17:
        r4 = null;
        goto L19
    L10:
        if (r3.getListFrames() == null) goto L15;
        if (r3.getListFrames().size() <= 0) goto L15;
        List<Frame> r8 = r3.getListFrames();
        a(r8);
        saveRequestTime(r8.size());
        return;
    L7:
        r3 = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(r6.optJSONObject("data"), this.f51554b);
        goto L8
    L23:
        a(r7, r6.optString(NotificationCompat.CATEGORY_MESSAGE));
    }
}
