package com.iab.omid.library.inmobi.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.ErrorType;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import com.iab.omid.library.inmobi.internal.g;
import com.iab.omid.library.inmobi.internal.h;
import com.iab.omid.library.inmobi.utils.c;
import com.iab.omid.library.inmobi.utils.f;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AdSessionStatePublisher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.iab.omid.library.inmobi.weakreference.b f45682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdEvents f45683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaEvents f45684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f45685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f45686f;

    static final enum a extends Enum<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f45687a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f45688b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f45689c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ a[] f45690d = null;

        static {
            f45687a = new a("AD_STATE_IDLE", 0);
            f45688b = new a("AD_STATE_VISIBLE", 1);
            f45689c = new a("AD_STATE_NOTVISIBLE", 2);
            f45690d = a();
        }

        private a(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{f45687a, f45688b, f45689c};
        }

        public static a valueOf(String r3) {
            return (a) Enum.valueOf(a.class, r3);
        }

        public static a[] values() {
            return (a[]) f45690d.clone();
        }
    }

    public AdSessionStatePublisher(String r3) {
        a();
        this.f45681a = r3;
        this.f45682b = new com.iab.omid.library.inmobi.weakreference.b(null);
    }

    public void a() {
        this.f45686f = f.b();
        this.f45685e = a.f45687a;
    }

    public void b() {
        this.f45682b.clear();
    }

    public AdEvents c() {
        return this.f45683c;
    }

    public MediaEvents d() {
        return this.f45684d;
    }

    public boolean e() {
        if (this.f45682b.get() == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void f() {
        h.a().a(getWebView(), this.f45681a);
    }

    public void g() {
        h.a().b(getWebView(), this.f45681a);
    }

    public WebView getWebView() {
        return this.f45682b.get();
    }

    public void h() {
        a(null);
    }

    public void i() {
    }

    public void a(float r4) {
        h.a().a(getWebView(), this.f45681a, r4);
    }

    public void b(String r3, long r4) {
        if (r4 < this.f45686f) goto L6;
        this.f45685e = a.f45688b;
        h.a().b(getWebView(), this.f45681a, r3);
        return;
    }

    void a(WebView r3) {
        this.f45682b = new com.iab.omid.library.inmobi.weakreference.b(r3);
    }

    public void b(boolean r4) {
        if (e() == false) goto L9;
        if (r4 == false) goto L6;
        String r5 = "locked";
    L7:
        h.a().a(getWebView(), this.f45681a, r5);
        return;
    L6:
        r5 = "unlocked";
        goto L7
    }

    public void a(AdEvents r3) {
        this.f45683c = r3;
    }

    public void a(AdSessionConfiguration r4) {
        h.a().a(getWebView(), this.f45681a, r4.toJsonObject());
    }

    public void a(ErrorType r4, String r5) {
        h.a().a(getWebView(), this.f45681a, r4, r5);
    }

    public void a(com.iab.omid.library.inmobi.adsession.a r3, AdSessionContext r4) {
        a(r3, r4, null);
    }

    protected void a(com.iab.omid.library.inmobi.adsession.a r7, AdSessionContext r8, JSONObject r9) {
        String r3 = r7.c();
        JSONObject r4 = new JSONObject();
        c.a(r4, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        c.a(r4, "adSessionType", r8.getAdSessionContextType());
        c.a(r4, "deviceInfo", com.iab.omid.library.inmobi.utils.b.d());
        c.a(r4, "deviceCategory", com.iab.omid.library.inmobi.utils.a.a().toString());
        JSONArray r10 = new JSONArray();
        r10.put("clid");
        r10.put("vlid");
        c.a(r4, "supports", r10);
        JSONObject r11 = new JSONObject();
        c.a(r11, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, r8.getPartner().getName());
        c.a(r11, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, r8.getPartner().getVersion());
        c.a(r4, "omidNativeInfo", r11);
        JSONObject r12 = new JSONObject();
        c.a(r12, "libraryVersion", "1.5.7-Inmobi");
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
        this.f45684d = r3;
    }

    public void a(String r3) {
        a(r3, null);
    }

    public void a(String r3, long r4) {
        if (r4 < this.f45686f) goto L8;
        a r5 = this.f45685e;
        a r6 = a.f45689c;
        if (r5 == r6) goto L9;
        this.f45685e = r6;
        h.a().b(getWebView(), this.f45681a, r3);
        return;
    L9:
        return;
    }

    public void a(String r4, @Nullable JSONObject r5) {
        h.a().a(getWebView(), this.f45681a, r4, r5);
    }

    public void a(@NonNull Date r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        JSONObject r3 = new JSONObject();
        c.a(r3, CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(r4.getTime()));
        h.a().a(getWebView(), r3);
    }

    public void a(@Nullable JSONObject r4) {
        h.a().b(getWebView(), this.f45681a, r4);
    }

    public void a(boolean r4) {
        if (e() == false) goto L9;
        if (r4 == false) goto L6;
        String r5 = "foregrounded";
    L7:
        h.a().c(getWebView(), this.f45681a, r5);
        return;
    L6:
        r5 = "backgrounded";
        goto L7
    }
}
