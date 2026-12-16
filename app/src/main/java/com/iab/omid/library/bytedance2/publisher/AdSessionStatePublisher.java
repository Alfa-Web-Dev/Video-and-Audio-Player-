package com.iab.omid.library.bytedance2.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.ErrorType;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.internal.g;
import com.iab.omid.library.bytedance2.internal.h;
import com.iab.omid.library.bytedance2.utils.c;
import com.iab.omid.library.bytedance2.utils.f;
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
    private String f45540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.iab.omid.library.bytedance2.weakreference.b f45541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdEvents f45542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaEvents f45543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f45544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f45545f;

    static final enum a extends Enum<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f45546a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f45547b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f45548c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ a[] f45549d = null;

        static {
            a r3 = new a("AD_STATE_IDLE", 0);
            f45546a = r3;
            a r4 = new a("AD_STATE_VISIBLE", 1);
            f45547b = r4;
            a r5 = new a("AD_STATE_NOTVISIBLE", 2);
            f45548c = r5;
            f45549d = new a[]{r3, r4, r5};
        }

        private a(String r3, int r4) {
            super(r3, r4);
        }

        public static a valueOf(String r3) {
            return (a) Enum.valueOf(a.class, r3);
        }

        public static a[] values() {
            return (a[]) f45549d.clone();
        }
    }

    public AdSessionStatePublisher(String r3) {
        a();
        this.f45540a = r3;
        this.f45541b = new com.iab.omid.library.bytedance2.weakreference.b(null);
    }

    public void a() {
        this.f45545f = f.b();
        this.f45544e = a.f45546a;
    }

    public void b() {
        this.f45541b.clear();
    }

    public AdEvents c() {
        return this.f45542c;
    }

    public MediaEvents d() {
        return this.f45543d;
    }

    public boolean e() {
        if (this.f45541b.get() == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void f() {
        h.a().a(getWebView(), this.f45540a);
    }

    public void g() {
        h.a().b(getWebView(), this.f45540a);
    }

    public WebView getWebView() {
        return this.f45541b.get();
    }

    public void h() {
        a(null);
    }

    public void i() {
    }

    public void a(float r4) {
        h.a().a(getWebView(), this.f45540a, r4);
    }

    public void b(String r3, long r4) {
        if (r4 < this.f45545f) goto L6;
        this.f45544e = a.f45547b;
        h.a().a(getWebView(), this.f45540a, r3);
        return;
    }

    void a(WebView r3) {
        this.f45541b = new com.iab.omid.library.bytedance2.weakreference.b(r3);
    }

    public void a(AdEvents r3) {
        this.f45542c = r3;
    }

    public void a(AdSessionConfiguration r4) {
        h.a().a(getWebView(), this.f45540a, r4.toJsonObject());
    }

    public void a(ErrorType r4, String r5) {
        h.a().a(getWebView(), this.f45540a, r4, r5);
    }

    public void a(com.iab.omid.library.bytedance2.adsession.a r3, AdSessionContext r4) {
        a(r3, r4, null);
    }

    protected void a(com.iab.omid.library.bytedance2.adsession.a r7, AdSessionContext r8, JSONObject r9) {
        String r3 = r7.getAdSessionId();
        JSONObject r4 = new JSONObject();
        c.a(r4, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        c.a(r4, "adSessionType", r8.getAdSessionContextType());
        c.a(r4, "deviceInfo", com.iab.omid.library.bytedance2.utils.b.d());
        c.a(r4, "deviceCategory", com.iab.omid.library.bytedance2.utils.a.a().toString());
        JSONArray r10 = new JSONArray();
        r10.put("clid");
        r10.put("vlid");
        c.a(r4, "supports", r10);
        JSONObject r11 = new JSONObject();
        c.a(r11, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, r8.getPartner().getName());
        c.a(r11, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, r8.getPartner().getVersion());
        c.a(r4, "omidNativeInfo", r11);
        JSONObject r12 = new JSONObject();
        c.a(r12, "libraryVersion", "1.4.12-Bytedance2");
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
        this.f45543d = r3;
    }

    public void a(String r3) {
        a(r3, null);
    }

    public void a(String r3, long r4) {
        if (r4 < this.f45545f) goto L8;
        a r5 = this.f45544e;
        a r6 = a.f45548c;
        if (r5 == r6) goto L9;
        this.f45544e = r6;
        h.a().a(getWebView(), this.f45540a, r3);
        return;
    L9:
        return;
    }

    public void a(String r4, @Nullable JSONObject r5) {
        h.a().a(getWebView(), this.f45540a, r4, r5);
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
        h.a().b(getWebView(), this.f45540a, r4);
    }

    public void a(boolean r4) {
        if (e() == false) goto L9;
        if (r4 == false) goto L6;
        String r5 = "foregrounded";
    L7:
        h.a().b(getWebView(), this.f45540a, r5);
        return;
    L6:
        r5 = "backgrounded";
        goto L7
    }
}
