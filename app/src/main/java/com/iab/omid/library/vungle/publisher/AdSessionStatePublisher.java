package com.iab.omid.library.vungle.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.vungle.adsession.AdEvents;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.ErrorType;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.adsession.media.MediaEvents;
import com.iab.omid.library.vungle.internal.g;
import com.iab.omid.library.vungle.internal.h;
import com.iab.omid.library.vungle.utils.c;
import com.iab.omid.library.vungle.utils.d;
import com.iab.omid.library.vungle.utils.f;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AdSessionStatePublisher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f46109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.iab.omid.library.vungle.weakreference.b f46110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdEvents f46111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaEvents f46112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f46113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f46114f;

    public static final enum a extends Enum<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f46115a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f46116b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f46117c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ a[] f46118d = null;

        static {
            f46115a = new a("AD_STATE_IDLE", 0);
            f46116b = new a("AD_STATE_VISIBLE", 1);
            f46117c = new a("AD_STATE_NOTVISIBLE", 2);
            f46118d = a();
        }

        private a(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{f46115a, f46116b, f46117c};
        }

        public static a valueOf(String r3) {
            return (a) Enum.valueOf(a.class, r3);
        }

        public static a[] values() {
            return (a[]) f46118d.clone();
        }
    }

    public AdSessionStatePublisher(String r3) {
        a();
        this.f46109a = r3;
        this.f46110b = new com.iab.omid.library.vungle.weakreference.b(null);
    }

    private JSONArray a(@NonNull List<com.iab.omid.library.vungle.attestation.b> r5) {
        JSONArray r3 = new JSONArray();
        Iterator<com.iab.omid.library.vungle.attestation.b> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        com.iab.omid.library.vungle.attestation.b r4 = r6.next();
        Iterator<String> r7 = r4.c().iterator();
    L7:
        if (r7.hasNext() == false) goto L4;
        r3.put(a(r4, r7.next()));
        goto L7
    L9:
        return r3;
    }

    public void b() {
        this.f46110b.clear();
    }

    public AdEvents c() {
        return this.f46111c;
    }

    public MediaEvents d() {
        return this.f46112d;
    }

    public boolean e() {
        if (this.f46110b.get() == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void f() {
        h.a().a(getWebView(), this.f46109a);
    }

    public void g() {
        h.a().b(getWebView(), this.f46109a);
    }

    public WebView getWebView() {
        return this.f46110b.get();
    }

    public void h() {
        b(null);
    }

    public void i() {
    }

    private JSONObject a(com.iab.omid.library.vungle.attestation.b r4, String r5) {
        JSONObject r3 = new JSONObject();
        r3.put("mechanism", r4.b());
        r3.put("executionEnvironment", r4.a().toString());
        r3.put("version", r5);
        return r3;
    }

    public void b(String r3, long r4) {
        if (r4 < this.f46114f) goto L6;
        this.f46113e = a.f46116b;
        h.a().b(getWebView(), this.f46109a, r3);
        return;
    }

    private JSONObject a(JSONArray r3) {
        JSONObject r4 = new JSONObject();
        c.a(r4, "supportedAttestationMechanisms", r3);
        return r4;
    }

    public void b(@NonNull List<com.iab.omid.library.vungle.attestation.b> r3) {
        a(a(a(r3)));     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        d.a("Error creating JSON object publishSupportedAttestationMechanisms", e);
    }

    public void a() {
        this.f46114f = f.b();
        this.f46113e = a.f46115a;
    }

    public void b(@Nullable JSONObject r4) {
        h.a().b(getWebView(), this.f46109a, r4);
    }

    public void a(float r4) {
        h.a().a(getWebView(), this.f46109a, r4);
    }

    public void b(boolean r4) {
        if (e() == false) goto L9;
        if (r4 == false) goto L6;
        String r5 = "locked";
    L7:
        h.a().a(getWebView(), this.f46109a, r5);
        return;
    L6:
        r5 = "unlocked";
        goto L7
    }

    public void a(WebView r3) {
        this.f46110b = new com.iab.omid.library.vungle.weakreference.b(r3);
    }

    public void a(AdEvents r3) {
        this.f46111c = r3;
    }

    public void a(AdSessionConfiguration r4) {
        h.a().a(getWebView(), this.f46109a, r4.toJsonObject());
    }

    public void a(ErrorType r4, String r5) {
        h.a().a(getWebView(), this.f46109a, r4, r5);
    }

    public void a(com.iab.omid.library.vungle.adsession.a r3, AdSessionContext r4) {
        a(r3, r4, null);
    }

    public void a(com.iab.omid.library.vungle.adsession.a r7, AdSessionContext r8, JSONObject r9) {
        String r3 = r7.c();
        JSONObject r4 = new JSONObject();
        c.a(r4, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        c.a(r4, "adSessionType", r8.getAdSessionContextType());
        c.a(r4, "deviceInfo", com.iab.omid.library.vungle.utils.b.d());
        c.a(r4, "deviceCategory", com.iab.omid.library.vungle.utils.a.a().toString());
        JSONArray r10 = new JSONArray();
        r10.put("clid");
        r10.put("vlid");
        c.a(r4, "supports", r10);
        JSONObject r11 = new JSONObject();
        c.a(r11, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, r8.getPartner().getName());
        c.a(r11, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, r8.getPartner().getVersion());
        c.a(r4, "omidNativeInfo", r11);
        JSONObject r12 = new JSONObject();
        c.a(r12, "libraryVersion", "1.6.9-Vungle");
        c.a(r12, "appId", g.b().a().getApplicationContext().getPackageName());
        c.a(r4, MBridgeConstans.DYNAMIC_VIEW_WX_APP, r12);
        if (r8.getContentUrl() == null) goto L6;
        c.a(r4, "contentUrl", r8.getContentUrl());
    L6:
        if (r8.getCustomReferenceData() == null) goto L9;
        c.a(r4, "customReferenceData", r8.getCustomReferenceData());
    L9:
        if (r8.getUniversalAdId() == null) goto L11;
        c.a(r4, "universalAdId", r8.getUniversalAdId());
    L11:
        JSONObject r5 = new JSONObject();
        Iterator<VerificationScriptResource> r13 = r8.getVerificationScriptResources().iterator();
    L13:
        if (r13.hasNext() == false) goto L15;
        VerificationScriptResource r14 = r13.next();
        c.a(r5, r14.getVendorKey(), r14.getVerificationParameters());
        goto L13
    L15:
        h.a().a(getWebView(), r3, r4, r5, r9);
    }

    public void a(MediaEvents r3) {
        this.f46112d = r3;
    }

    public void a(String r3) {
        a(r3, null);
    }

    public void a(String r3, long r4) {
        if (r4 < this.f46114f) goto L8;
        a r5 = this.f46113e;
        a r6 = a.f46117c;
        if (r5 == r6) goto L9;
        this.f46113e = r6;
        h.a().b(getWebView(), this.f46109a, r3);
        return;
    L9:
        return;
    }

    public void a(String r4, @Nullable JSONObject r5) {
        h.a().a(getWebView(), this.f46109a, r4, r5);
    }

    public void a(@NonNull Date r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        JSONObject r3 = new JSONObject();
        c.a(r3, CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(r4.getTime()));
        h.a().a(getWebView(), r3);
    }

    private void a(JSONObject r3) {
        h.a().b(getWebView(), r3);
    }

    public void a(boolean r4) {
        if (e() == false) goto L9;
        if (r4 == false) goto L6;
        String r5 = "foregrounded";
    L7:
        h.a().c(getWebView(), this.f46109a, r5);
        return;
    L6:
        r5 = "backgrounded";
        goto L7
    }
}
