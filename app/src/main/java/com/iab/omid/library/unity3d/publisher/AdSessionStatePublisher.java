package com.iab.omid.library.unity3d.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.unity3d.adsession.AdEvents;
import com.iab.omid.library.unity3d.adsession.AdSessionConfiguration;
import com.iab.omid.library.unity3d.adsession.AdSessionContext;
import com.iab.omid.library.unity3d.adsession.ErrorType;
import com.iab.omid.library.unity3d.adsession.VerificationScriptResource;
import com.iab.omid.library.unity3d.adsession.media.MediaEvents;
import com.iab.omid.library.unity3d.internal.g;
import com.iab.omid.library.unity3d.utils.c;
import com.iab.omid.library.unity3d.utils.f;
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
    private String f45945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.iab.omid.library.unity3d.weakreference.b f45946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdEvents f45947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaEvents f45948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f45949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f45950f;

    static final enum a extends Enum<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f45951a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f45952b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f45953c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ a[] f45954d = null;

        static {
            a r3 = new a("AD_STATE_IDLE", 0);
            f45951a = r3;
            a r4 = new a("AD_STATE_VISIBLE", 1);
            f45952b = r4;
            a r5 = new a("AD_STATE_NOTVISIBLE", 2);
            f45953c = r5;
            f45954d = new a[]{r3, r4, r5};
        }

        private a(String r3, int r4) {
            super(r3, r4);
        }

        public static a valueOf(String r3) {
            return (a) Enum.valueOf(a.class, r3);
        }

        public static a[] values() {
            return (a[]) f45954d.clone();
        }
    }

    public AdSessionStatePublisher(String r3) {
        a();
        this.f45945a = r3;
        this.f45946b = new com.iab.omid.library.unity3d.weakreference.b(null);
    }

    public void a() {
        this.f45950f = f.b();
        this.f45949e = a.f45951a;
    }

    public void b() {
        this.f45946b.clear();
    }

    public AdEvents c() {
        return this.f45947c;
    }

    public MediaEvents d() {
        return this.f45948d;
    }

    public boolean e() {
        if (this.f45946b.get() == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void f() {
        g.a().a(getWebView(), this.f45945a);
    }

    public void g() {
        g.a().b(getWebView(), this.f45945a);
    }

    public WebView getWebView() {
        return this.f45946b.get();
    }

    public void h() {
        a(null);
    }

    public void i() {
    }

    public void a(float r4) {
        g.a().a(getWebView(), this.f45945a, r4);
    }

    public void b(String r3, long r4) {
        if (r4 < this.f45950f) goto L6;
        this.f45949e = a.f45952b;
        g.a().a(getWebView(), this.f45945a, r3);
        return;
    }

    void a(WebView r3) {
        this.f45946b = new com.iab.omid.library.unity3d.weakreference.b(r3);
    }

    public void a(AdEvents r3) {
        this.f45947c = r3;
    }

    public void a(AdSessionConfiguration r4) {
        g.a().a(getWebView(), this.f45945a, r4.toJsonObject());
    }

    public void a(ErrorType r4, String r5) {
        g.a().a(getWebView(), this.f45945a, r4, r5);
    }

    public void a(com.iab.omid.library.unity3d.adsession.a r3, AdSessionContext r4) {
        a(r3, r4, null);
    }

    protected void a(com.iab.omid.library.unity3d.adsession.a r7, AdSessionContext r8, JSONObject r9) {
        String r3 = r7.getAdSessionId();
        JSONObject r4 = new JSONObject();
        c.a(r4, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        c.a(r4, "adSessionType", r8.getAdSessionContextType());
        c.a(r4, "deviceInfo", com.iab.omid.library.unity3d.utils.b.d());
        c.a(r4, "deviceCategory", com.iab.omid.library.unity3d.utils.a.a().toString());
        JSONArray r10 = new JSONArray();
        r10.put("clid");
        r10.put("vlid");
        c.a(r4, "supports", r10);
        JSONObject r11 = new JSONObject();
        c.a(r11, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, r8.getPartner().getName());
        c.a(r11, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, r8.getPartner().getVersion());
        c.a(r4, "omidNativeInfo", r11);
        JSONObject r12 = new JSONObject();
        c.a(r12, "libraryVersion", "1.4.9-Unity3d");
        c.a(r12, "appId", com.iab.omid.library.unity3d.internal.f.b().a().getApplicationContext().getPackageName());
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
        g.a().a(getWebView(), r3, r4, r5, r9);
    }

    public void a(MediaEvents r3) {
        this.f45948d = r3;
    }

    public void a(String r3) {
        a(r3, null);
    }

    public void a(String r3, long r4) {
        if (r4 < this.f45950f) goto L8;
        a r5 = this.f45949e;
        a r6 = a.f45953c;
        if (r5 == r6) goto L9;
        this.f45949e = r6;
        g.a().a(getWebView(), this.f45945a, r3);
        return;
    L9:
        return;
    }

    public void a(String r4, @Nullable JSONObject r5) {
        g.a().a(getWebView(), this.f45945a, r4, r5);
    }

    public void a(@NonNull Date r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        JSONObject r3 = new JSONObject();
        c.a(r3, CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(r4.getTime()));
        g.a().a(getWebView(), r3);
    }

    public void a(@Nullable JSONObject r4) {
        g.a().b(getWebView(), this.f45945a, r4);
    }

    public void a(boolean r4) {
        if (e() == false) goto L9;
        if (r4 == false) goto L6;
        String r5 = "foregrounded";
    L7:
        g.a().b(getWebView(), this.f45945a, r5);
        return;
    L6:
        r5 = "backgrounded";
        goto L7
    }
}
