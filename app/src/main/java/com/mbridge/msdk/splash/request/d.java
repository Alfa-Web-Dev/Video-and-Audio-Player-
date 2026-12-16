package com.mbridge.msdk.splash.request;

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
    private static final String f56006c = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f56008b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f56009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f56010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f56011c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f56012d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f56013e;

        /* JADX INFO: renamed from: com.mbridge.msdk.splash.request.d$a$a, reason: collision with other inner class name */
        class RunnableC0313a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f56014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f56015b;

            RunnableC0313a(a r3, CampaignUnit r4) {
                this.f56015b = r3;
                this.f56014a = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                CampaignUnit r3 = this.f56014a;
                if (r3 != null) goto L5;
            L10:
                CampaignUnit r4 = this.f56014a;
                if (r4 == null) goto L13;
                String r5 = r4.getMsg();
            L15:
                if (TextUtils.isEmpty(r5) == false) goto L17;
                r5 = this.f56015b.f56009a.optString(NotificationCompat.CATEGORY_MESSAGE);
            L17:
                a r6 = this.f56015b;
                r6.f56013e.a(r6.f56012d, r5);
                return;
            L13:
                r5 = null;
                goto L15
            L5:
                if (r3.getAds() == null) goto L10;
                if (this.f56014a.getAds().size() <= 0) goto L10;
                a r7 = this.f56015b;
                r7.f56013e.a(r7.f56011c, this.f56014a);
                this.f56015b.f56013e.saveRequestTime(this.f56014a.getAds().size());
            }
        }

        a(d r3, JSONObject r4, String r5, List r6, int r7) {
            this.f56013e = r3;
            this.f56009a = r4;
            this.f56010b = r5;
            this.f56011c = r6;
            this.f56012d = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r3 = this.f56009a.optJSONObject("data");
            if ("v5".equals(this.f56010b) == false) goto L5;
            CampaignUnit r4 = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(r3, d.a(this.f56013e));
        L6:
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC0313a(this, r4));
            return;
        L5:
            r4 = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(r3, d.a(this.f56013e));
            goto L6
        }
    }

    static {
    }

    public d() {
    }

    static /* synthetic */ String a(d r3) {
        return r3.f56008b;
    }

    private void b(List<g> r8, JSONObject r9) {
        int r6 = r9.optInt("status");
        if (1 != r6) goto L6;
        calcRequestTime(System.currentTimeMillis());
        a r3 = new a(this, r9, r9.optString("version"), r8, r6);
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(r3);
        return;
    L6:
        a(r6, r9.optString(NotificationCompat.CATEGORY_MESSAGE));
    }

    public abstract void a(int r3, String r4);

    public abstract void a(List<Frame> r3);

    public abstract void a(List<g> r3, CampaignUnit r4);

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a r4) {
        q0.b(f56006c, "errorCode = " + r4.f53857a);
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
        int r5 = this.f56007a;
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

    public void a(String r3) {
        this.f56008b = r3;
    }

    private void a(List<g> r5, JSONObject r6) {
        int r7 = r6.optInt("status");
        if (1 != r7) goto L23;
        calcRequestTime(System.currentTimeMillis());
        if ("v5".equals(r6.optString("version")) == false) goto L7;
        CampaignUnit r3 = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(r6.optJSONObject("data"), this.f56008b);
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
        r3 = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(r6.optJSONObject("data"), this.f56008b);
        goto L8
    L23:
        a(r7, r6.optString(NotificationCompat.CATEGORY_MESSAGE));
    }
}
