package com.mbridge.msdk.splash.signal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbsignalcommon.base.d;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a implements com.mbridge.msdk.mbsignalcommon.mraid.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f56040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference<Context> f56041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<CampaignEx> f56042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f56043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f56044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f56045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f56047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f56048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.mbridge.msdk.splash.middle.a f56049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SplashExpandDialog f56050k;

    /* JADX INFO: renamed from: com.mbridge.msdk.splash.signal.a$a, reason: collision with other inner class name */
    class RunnableC0314a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f56051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f56052b;

        RunnableC0314a(a r3, ArrayList r4) {
            this.f56052b = r3;
            this.f56051a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            j r3 = j.a(g.a(com.mbridge.msdk.foundation.controller.c.n().d()));     // Catch: Exception -> L8
            Iterator r4 = this.f56051a.iterator();     // Catch: Exception -> L8
        L4:
            if (r4.hasNext() == false) goto L7;
            r3.b((String) r4.next());     // Catch: Exception -> L8
            goto L4
        L7:
            return;
        L8:
            q0.b(this.f56052b.f56040a, "campain can't insert db");
        }
    }

    public a(Context r3, String r4, String r5) {
        this.f56040a = "SplashSignalCommunicationImpl";
        this.f56047h = 5;
        this.f56044e = r4;
        this.f56043d = r5;
        this.f56041b = new WeakReference(r3);
    }

    public void a(Context r3) {
        this.f56041b = new WeakReference(r3);
    }

    public void b(int r3) {
        this.f56047h = r3;
    }

    public void c(int r3) {
        this.f56048i = r3;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void close() {
        q0.b(this.f56040a, CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        com.mbridge.msdk.splash.middle.a r3 = this.f56049j;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.close();     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b(this.f56040a, CampaignEx.JSON_NATIVE_VIDEO_CLOSE, th);
    }

    public void d(Object r7, String r8) {
        q0.a(this.f56040a, "sendImpressions:" + r8);
    L14:
        th = move-exception;
        q0.b(this.f56040a, "sendImpressions", th);
        return;
    L4:
        if (TextUtils.isEmpty(r8) == true) goto L29;
        JSONArray r9 = new JSONArray(r8);     // Catch: Throwable -> L14
        ArrayList r10 = new ArrayList();     // Catch: Throwable -> L14
        int r3 = 0;
    L7:
        if (r3 >= r9.length()) goto L17;
        String r4 = r9.getString(r3);     // Catch: Throwable -> L14
        Iterator<CampaignEx> r5 = this.f56042c.iterator();     // Catch: Throwable -> L14
    L10:
        if (r5.hasNext() == false) goto L16;
        CampaignEx r6 = r5.next();     // Catch: Throwable -> L14
        if (r6.getId().equals(r4) == false) goto L10;
        com.mbridge.msdk.foundation.same.buffer.b.a(this.f56043d, r6, "splash");     // Catch: Throwable -> L14
        r10.add(r4);     // Catch: Throwable -> L14
        goto L10
    L16:
        r3 = r3 + 1;     // Catch: Throwable -> L14
        goto L7
    L17:
        new Thread(new RunnableC0314a(this, r10)).start();     // Catch: Throwable -> L14
        return;
    }

    public void e(Object r4, String r5) {
        JSONObject r6 = new JSONObject();
        r6.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, 0);     // Catch: Exception -> L5
        r6.put(PglCryptUtils.KEY_MESSAGE, "Call pause count down success.");     // Catch: Exception -> L5
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L5
        r3.put("countdown", this.f56048i);     // Catch: Exception -> L5
        r6.put("data", r3);     // Catch: Exception -> L5
        f.a().b(r4, Base64.encodeToString(r6.toString().getBytes(), 2));     // Catch: Exception -> L5
    L7:
        com.mbridge.msdk.splash.middle.a r7 = this.f56049j;
        if (r7 == null) goto L13;
        r7.a(1, -1);
        return;
    L13:
        return;
    L5:
        e = move-exception;
        q0.b(this.f56040a, e.getMessage());
        goto L7
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void expand(String r4, boolean r5) {
        Bundle r3 = new Bundle();     // Catch: Throwable -> L11
        r3.putString("url", r4);     // Catch: Throwable -> L11
        r3.putBoolean("shouldUseCustomClose", r5);     // Catch: Throwable -> L11
        WeakReference<Context> r6 = this.f56041b;     // Catch: Throwable -> L11
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.get() == null) goto L23;
        SplashExpandDialog r7 = this.f56050k;     // Catch: Throwable -> L11
        if (r7 != null) goto L9;
    L13:
        SplashExpandDialog r8 = new SplashExpandDialog(this.f56041b.get(), r3, this.f56049j);     // Catch: Throwable -> L11
        this.f56050k = r8;     // Catch: Throwable -> L11
        r8.setCampaignList(this.f56043d, this.f56042c);     // Catch: Throwable -> L11
        this.f56050k.show();     // Catch: Throwable -> L11
        com.mbridge.msdk.splash.middle.a r9 = this.f56049j;     // Catch: Throwable -> L11
        if (r9 == null) goto L16;
        r9.a(true);     // Catch: Throwable -> L11
    L16:
        com.mbridge.msdk.splash.report.a.a(this.f56043d, getMraidCampaign(), r4);     // Catch: Throwable -> L11
        return;
    L9:
        if (r7.isShowing() == false) goto L13;
        return;
    L23:
        return;
    L11:
        th = move-exception;
        q0.b(this.f56040a, "expand", th);
    }

    public void f(Object r3, String r4) {
        int r5 = 0;
        if (TextUtils.isEmpty(r4) == false) goto L17;
    L11:
        com.mbridge.msdk.splash.middle.a r6 = this.f56049j;
        if (r6 == null) goto L19;
        r6.a(2, r5);
        return;
    L19:
        return;
    L17:
        int r7 = new JSONObject(r4).optInt("countdown");     // Catch: Exception -> L9
        f.a().b(r3, c.a(0));     // Catch: Exception -> L7
        r5 = r7;
    L7:
        e = e;
        r5 = r7;
    L10:
        q0.b(this.f56040a, e.getMessage());
    L9:
        e = e;
        goto L10
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public CampaignEx getMraidCampaign() {
        List<CampaignEx> r3 = this.f56042c;
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.size() > 0) goto L7;
        return null;
    L7:
        return this.f56042c.get(0);
    }

    public void init(Object r6, String r7) {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L6
        com.mbridge.msdk.splash.common.b r4 = new com.mbridge.msdk.splash.common.b(com.mbridge.msdk.foundation.controller.c.n().d());     // Catch: Throwable -> L6
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L6
        r5.put("dev_close_state", this.f56045f);     // Catch: Throwable -> L6
        r3.put("sdkSetting", r5);     // Catch: Throwable -> L6
        r3.put("device", r4.b());     // Catch: Throwable -> L6
        r3.put("campaignList", CampaignEx.parseCamplistToJson(this.f56042c));     // Catch: Throwable -> L6
        l r8 = h.b().e(com.mbridge.msdk.foundation.controller.c.n().b(), this.f56043d);     // Catch: Throwable -> L6
        if (r8 != null) goto L9;
        r8 = l.i(this.f56043d);     // Catch: Throwable -> L6
    L9:
        if (TextUtils.isEmpty(this.f56044e) == true) goto L11;
        r8.d(this.f56044e);     // Catch: Throwable -> L6
    L11:
        r8.e(this.f56043d);     // Catch: Throwable -> L6
        r8.j(this.f56047h);     // Catch: Throwable -> L6
        r8.a(this.f56046g);     // Catch: Throwable -> L6
        r3.put("unitSetting", r8.M());     // Catch: Throwable -> L6
        String r9 = h.b().e(com.mbridge.msdk.foundation.controller.c.n().b());     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(r9) == true) goto L14;
        r3.put("appSetting", new JSONObject(r9));     // Catch: Throwable -> L6
    L14:
        r3.put("sdk_info", d.f54865a);     // Catch: Throwable -> L6
        q0.b(this.f56040a, "init" + r3.toString());     // Catch: Throwable -> L6
        f.a().b(r6, Base64.encodeToString(r3.toString().getBytes(), 2));     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        q0.b(this.f56040a, "init", th);
    }

    public void install(Object r5, String r6) {
        q0.b(this.f56040a, "install");
        List<CampaignEx> r7 = this.f56042c;     // Catch: Throwable -> L9
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.size() <= 0) goto L11;
        CampaignEx r8 = this.f56042c.get(0);     // Catch: Throwable -> L9
    L13:
        if (TextUtils.isEmpty(r6) == true) goto L37;
        JSONObject r3 = CampaignEx.campaignToJsonObject(r8);     // Catch: Throwable -> L9 JSONException -> L18
        JSONObject r4 = new JSONObject(r6);     // Catch: Throwable -> L9 JSONException -> L18
        Iterator<String> r9 = r4.keys();     // Catch: Throwable -> L9 JSONException -> L18
    L16:
        if (r9.hasNext() == false) goto L20;
        String r10 = r9.next();     // Catch: Throwable -> L9 JSONException -> L18
        r3.put(r10, r4.getString(r10));     // Catch: Throwable -> L9 JSONException -> L18
        goto L16
    L20:
        CampaignEx r11 = CampaignEx.parseCampaignWithBackData(r3);     // Catch: Throwable -> L9 JSONException -> L18
        String r12 = r3.optString("unitId");     // Catch: Throwable -> L9 JSONException -> L18
        if (TextUtils.isEmpty(r12) == true) goto L23;
        r11.setCampaignUnitId(r12);     // Catch: Throwable -> L9 JSONException -> L18
    L23:
        r8 = r11;
    L25:
        com.mbridge.msdk.splash.middle.a r13 = this.f56049j;     // Catch: Throwable -> L9
        if (r13 == null) goto L38;
        r13.a(r8);     // Catch: Throwable -> L9
        return;
    L38:
        return;
    L18:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L9
        goto L25
    L37:
        return;
    L11:
        r8 = null;
    L9:
        th = move-exception;
        q0.b(this.f56040a, "click", th);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void open(String r3) {
        com.mbridge.msdk.splash.middle.a r4 = this.f56049j;
        if (r4 == null) goto L6;
        r4.a(true, r3);
        return;
    }

    public void openURL(Object r4, String r5) {
        q0.b(this.f56040a, "openURL:" + r5);
        if (TextUtils.isEmpty(r5) == false) goto L6;
        com.mbridge.msdk.mbsignalcommon.communication.d.a(r4, "params is null");
        return;
    L6:
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();
        if (TextUtils.isEmpty(r5) == true) goto L39;
        if (r3 == null) goto L33;
    L17:
        if (r3 == null) goto L41;
        JSONObject r6 = new JSONObject(r5);     // Catch: Throwable -> L22 JSONException -> L24
        String r7 = r6.optString("url");     // Catch: Throwable -> L22 JSONException -> L24
        int r8 = r6.optInt("type");     // Catch: Throwable -> L22 JSONException -> L24
        if (r8 != 1) goto L27;
        com.mbridge.msdk.click.c.c(r3, r7);     // Catch: Throwable -> L22 JSONException -> L24
    L35:
        return;
    L27:
        if (r8 != 2) goto L35;
        com.mbridge.msdk.click.c.e(r3, r7);     // Catch: Throwable -> L22 JSONException -> L24
    L24:
        e = move-exception;
        q0.b(this.f56040a, e.getMessage());
        return;
    L22:
        th = move-exception;
        q0.b(this.f56040a, th.getMessage());
        return;
    L41:
        return;
    L33:
    L15:
        e = move-exception;
        q0.b(this.f56040a, e.getMessage());
        goto L17
    L10:
        if ((r4 instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) == false) goto L17;
        WindVaneWebView r9 = ((com.mbridge.msdk.mbsignalcommon.windvane.a) r4).f54975b;     // Catch: Exception -> L15
        if (r9 == null) goto L17;
        r3 = r9.getContext();     // Catch: Exception -> L15
        goto L17
    }

    public void reportUrls(Object r18, String r19) {
        q0.a(this.f56040a, "reportUrls:" + r19);
        if (TextUtils.isEmpty(r19) == false) goto L7;
        com.mbridge.msdk.mbsignalcommon.communication.d.a(r18, "params is null");
        return;
    L7:
        if (TextUtils.isEmpty(r19) == true) goto L42;
        JSONArray r3 = new JSONArray(r19);     // Catch: Throwable -> L17
        int r4 = 0;
    L10:
        if (r4 >= r3.length()) goto L33;
        JSONObject r5 = r3.getJSONObject(r4);     // Catch: Throwable -> L17
        int r6 = r5.optInt("type");     // Catch: Throwable -> L17
        String r13 = v0.a(r5.optString("url"), "&tun=", m0.A() + "");     // Catch: Throwable -> L17
        int r16 = r5.optInt("report");     // Catch: Throwable -> L17
        CampaignEx r7 = null;
        if (r16 != 0) goto L24;
        Context r10 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Throwable -> L17
        List<CampaignEx> r8 = this.f56042c;     // Catch: Throwable -> L17
        if (r8 == null) goto L16;
        r7 = r8.get(0);     // Catch: Throwable -> L17
    L16:
        CampaignEx r11 = r7;
        if (r6 == 0) goto L22;
        boolean r15 = true;
    L23:
        com.mbridge.msdk.click.a.a(r10, r11, "", r13, false, r15);     // Catch: Throwable -> L17
    L32:
        r4 = r4 + 1;     // Catch: Throwable -> L17
        goto L10
    L22:
        r15 = false;
        goto L23
    L24:
        Context r12 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Throwable -> L17
        List<CampaignEx> r9 = this.f56042c;     // Catch: Throwable -> L17
        if (r9 == null) goto L27;
        r7 = r9.get(0);     // Catch: Throwable -> L17
    L27:
        CampaignEx r14 = r7;
        if (r6 == 0) goto L30;
        boolean r17 = true;
    L31:
        com.mbridge.msdk.click.a.a(r12, r14, "", r13, false, r17, r16);     // Catch: Throwable -> L17
        goto L32
    L30:
        r17 = false;
        goto L31
    L33:
        f.a().b(r18, c.a(0));     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        q0.b(this.f56040a, "reportUrls", th);
        return;
    }

    public void toggleCloseBtn(Object r3, String r4) {
    L8:
        th = move-exception;
        q0.b(this.f56040a, "toggleCloseBtn", th);
        return;
    L3:
        if (TextUtils.isEmpty(r4) == true) goto L10;
        int r5 = new JSONObject(r4).optInt("state");     // Catch: Throwable -> L8
        com.mbridge.msdk.splash.middle.a r6 = this.f56049j;     // Catch: Throwable -> L8
        if (r6 == null) goto L15;
        r6.toggleCloseBtn(r5);     // Catch: Throwable -> L8
        return;
    L15:
        return;
    }

    public void triggerCloseBtn(Object r3, String r4) {
        com.mbridge.msdk.splash.middle.a r5 = this.f56049j;
        if (r5 == null) goto L6;
        r5.triggerCloseBtn(r3, r4);
        return;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void useCustomClose(boolean r3) {
        if (r3 == false) goto L4;
        int r4 = 2;
    L14:
        com.mbridge.msdk.splash.middle.a r5 = this.f56049j;     // Catch: Throwable -> L9
        if (r5 == null) goto L11;
        r5.toggleCloseBtn(r4);     // Catch: Throwable -> L9
        return;
    L11:
        return;
    L9:
        th = move-exception;
        q0.b(this.f56040a, "useCustomClose", th);
        return;
    L4:
        r4 = 1;
        goto L14
    }

    public void a(int r3) {
        this.f56046g = r3;
    }

    public List<CampaignEx> b() {
        return this.f56042c;
    }

    public void c(Object r3, String r4) {
    L6:
        th = move-exception;
        q0.b(this.f56040a, "onJSBridgeConnect", th);
        return;
    L3:
        if ((r3 instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) == false) goto L8;
        f.a().a(((com.mbridge.msdk.mbsignalcommon.windvane.a) r3).f54975b);     // Catch: Throwable -> L6
        return;
    }

    public void a(com.mbridge.msdk.splash.middle.a r3) {
        if (r3 == null) goto L5;
        this.f56049j = r3;
        return;
    }

    public com.mbridge.msdk.splash.middle.a a() {
        return this.f56049j;
    }

    public void a(List<CampaignEx> r3) {
        this.f56042c = r3;
    }

    public void a(Object r3, String r4) {
    L8:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (TextUtils.isEmpty(r4) == true) goto L10;
        int r5 = new JSONObject(r4).getInt("countdown");     // Catch: JSONException -> L8
        com.mbridge.msdk.splash.middle.a r6 = this.f56049j;     // Catch: JSONException -> L8
        if (r6 == null) goto L15;
        r6.a(r5);     // Catch: JSONException -> L8
        return;
    L15:
        return;
    }
}
