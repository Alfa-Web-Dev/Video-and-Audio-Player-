package com.iab.omid.library.mmadbridge.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.ErrorType;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.internal.g;
import com.iab.omid.library.mmadbridge.internal.h;
import com.iab.omid.library.mmadbridge.utils.c;
import com.iab.omid.library.mmadbridge.utils.f;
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
    private String f45816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.iab.omid.library.mmadbridge.weakreference.b f45817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdEvents f45818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaEvents f45819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f45820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f45821f;

    static final enum a extends Enum<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f45822a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f45823b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f45824c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ a[] f45825d = null;

        static {
            a r3 = new a("AD_STATE_IDLE", 0);
            f45822a = r3;
            a r4 = new a("AD_STATE_VISIBLE", 1);
            f45823b = r4;
            a r5 = new a("AD_STATE_NOTVISIBLE", 2);
            f45824c = r5;
            f45825d = new a[]{r3, r4, r5};
        }

        private a(String r3, int r4) {
            super(r3, r4);
        }

        public static a valueOf(String r3) {
            return (a) Enum.valueOf(a.class, r3);
        }

        public static a[] values() {
            return (a[]) f45825d.clone();
        }
    }

    public AdSessionStatePublisher(String r3) {
        a();
        this.f45816a = r3;
        this.f45817b = new com.iab.omid.library.mmadbridge.weakreference.b(null);
    }

    public void a() {
        this.f45821f = f.b();
        this.f45820e = a.f45822a;
    }

    public void b() {
        this.f45817b.clear();
    }

    public AdEvents c() {
        return this.f45818c;
    }

    public MediaEvents d() {
        return this.f45819d;
    }

    public boolean e() {
        if (this.f45817b.get() == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void f() {
        h.a().a(getWebView(), this.f45816a);
    }

    public void g() {
        h.a().b(getWebView(), this.f45816a);
    }

    public WebView getWebView() {
        return this.f45817b.get();
    }

    public void h() {
        a(null);
    }

    public void i() {
    }

    public void a(float r4) {
        h.a().a(getWebView(), this.f45816a, r4);
    }

    public void b(String r3, long r4) {
        if (r4 < this.f45821f) goto L6;
        this.f45820e = a.f45823b;
        h.a().b(getWebView(), this.f45816a, r3);
        return;
    }

    void a(WebView r3) {
        this.f45817b = new com.iab.omid.library.mmadbridge.weakreference.b(r3);
    }

    public void b(boolean r4) {
        if (e() == false) goto L9;
        if (r4 == false) goto L6;
        String r5 = "locked";
    L7:
        h.a().a(getWebView(), this.f45816a, r5);
        return;
    L6:
        r5 = "unlocked";
        goto L7
    }

    public void a(AdEvents r3) {
        this.f45818c = r3;
    }

    public void a(AdSessionConfiguration r4) {
        h.a().a(getWebView(), this.f45816a, r4.toJsonObject());
    }

    public void a(ErrorType r4, String r5) {
        h.a().a(getWebView(), this.f45816a, r4, r5);
    }

    public void a(com.iab.omid.library.mmadbridge.adsession.a r3, AdSessionContext r4) {
        a(r3, r4, null);
    }

    protected void a(com.iab.omid.library.mmadbridge.adsession.a r7, AdSessionContext r8, JSONObject r9) {
        String r3 = r7.getAdSessionId();
        JSONObject r4 = new JSONObject();
        c.a(r4, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        c.a(r4, "adSessionType", r8.getAdSessionContextType());
        c.a(r4, "deviceInfo", com.iab.omid.library.mmadbridge.utils.b.d());
        c.a(r4, "deviceCategory", com.iab.omid.library.mmadbridge.utils.a.a().toString());
        JSONArray r10 = new JSONArray();
        r10.put("clid");
        r10.put("vlid");
        c.a(r4, "supports", r10);
        JSONObject r11 = new JSONObject();
        c.a(r11, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, r8.getPartner().getName());
        c.a(r11, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, r8.getPartner().getVersion());
        c.a(r4, "omidNativeInfo", r11);
        JSONObject r12 = new JSONObject();
        c.a(r12, "libraryVersion", "1.4.13-Mmadbridge");
        c.a(r12, "appId", g.b().a().getApplicationContext().getPackageName());
        c.a(r4, MBridgeConstans.DYNAMIC_VIEW_WX_APP, r12);
        if (r8.getContentUrl() == null) goto L6;
        c.a(r4, "contentUrl", r8.getContentUrl());
    L6:
        if (r8.getCustomReferenceData() == null) goto L8;
        c.a(r4, "customReferenceData", r8.getCustomReferenceData());
    L8:
        JSONObject r5 = new JSONObject();
        Iterator<VerificationScriptResource> r13 = r8.getVerificationScriptResources().iterator();
    L10:
        if (r13.hasNext() == false) goto L12;
        VerificationScriptResource r14 = r13.next();
        c.a(r5, r14.getVendorKey(), r14.getVerificationParameters());
        goto L10
    L12:
        h.a().a(getWebView(), r3, r4, r5, r9);
    }

    public void a(MediaEvents r3) {
        this.f45819d = r3;
    }

    public void a(String r3) {
        a(r3, null);
    }

    public void a(String r3, long r4) {
        if (r4 < this.f45821f) goto L8;
        a r5 = this.f45820e;
        a r6 = a.f45824c;
        if (r5 == r6) goto L9;
        this.f45820e = r6;
        h.a().b(getWebView(), this.f45816a, r3);
        return;
    L9:
        return;
    }

    public void a(String r4, @Nullable JSONObject r5) {
        h.a().a(getWebView(), this.f45816a, r4, r5);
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
        h.a().b(getWebView(), this.f45816a, r4);
    }

    public void a(boolean r4) {
        if (e() == false) goto L9;
        if (r4 == false) goto L6;
        String r5 = "foregrounded";
    L7:
        h.a().c(getWebView(), this.f45816a, r5);
        return;
    L6:
        r5 = "backgrounded";
        goto L7
    }
}
