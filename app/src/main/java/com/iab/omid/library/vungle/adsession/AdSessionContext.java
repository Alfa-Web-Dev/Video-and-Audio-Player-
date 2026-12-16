package com.iab.omid.library.vungle.adsession;

import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.iab.omid.library.vungle.utils.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class AdSessionContext {
    private final AdSessionContextType adSessionContextType;

    @Nullable
    private final String contentUrl;

    @Nullable
    private final String customReferenceData;
    private final Map<String, VerificationScriptResource> injectedResourcesMap;
    private final String omidJsScriptContent;
    private final Partner partner;

    @Nullable
    private final UniversalAdId universalAdId;
    private final List<VerificationScriptResource> verificationScriptResources;
    private final WebView webView;

    private AdSessionContext(Partner r3, WebView r4, String r5, List<VerificationScriptResource> r6, @Nullable String r7, @Nullable String r8, AdSessionContextType r9, @Nullable UniversalAdId r10) {
        ArrayList r11 = new ArrayList();
        this.verificationScriptResources = r11;
        this.injectedResourcesMap = new HashMap();
        this.partner = r3;
        this.webView = r4;
        this.omidJsScriptContent = r5;
        this.adSessionContextType = r9;
        if (r6 == null) goto L8;
        r11.addAll(r6);
        Iterator<VerificationScriptResource> r12 = r6.iterator();
    L6:
        if (r12.hasNext() == false) goto L8;
        VerificationScriptResource r13 = r12.next();
        String r14 = UUID.randomUUID().toString();
        this.injectedResourcesMap.put(r14, r13);
    L8:
        this.contentUrl = r7;
        this.customReferenceData = r8;
        this.universalAdId = r10;
    }

    public static AdSessionContext createHtmlAdSessionContext(Partner r11, WebView r12, @Nullable String r13, @Nullable String r14) {
        g.a(r11, "Partner is null");
        g.a(r12, "WebView is null");
        if (r14 == null) goto L6;
        g.a(r14, 256, "CustomReferenceData is greater than 256 characters");
    L6:
        return new AdSessionContext(r11, r12, null, null, r13, r14, AdSessionContextType.HTML, null);
    }

    public static AdSessionContext createJavascriptAdSessionContext(Partner r11, WebView r12, @Nullable String r13, @Nullable String r14) {
        g.a(r11, "Partner is null");
        g.a(r12, "WebView is null");
        if (r14 == null) goto L6;
        g.a(r14, 256, "CustomReferenceData is greater than 256 characters");
    L6:
        return new AdSessionContext(r11, r12, null, null, r13, r14, AdSessionContextType.JAVASCRIPT, null);
    }

    public static AdSessionContext createNativeAdSessionContext(Partner r6, String r7, List<VerificationScriptResource> r8, @Nullable String r9, @Nullable String r10) {
        return createNativeAdSessionContext(r6, r7, r8, r9, r10, null);
    }

    public AdSessionContextType getAdSessionContextType() {
        return this.adSessionContextType;
    }

    @Nullable
    public String getContentUrl() {
        return this.contentUrl;
    }

    @Nullable
    public String getCustomReferenceData() {
        return this.customReferenceData;
    }

    public Map<String, VerificationScriptResource> getInjectedResourcesMap() {
        return Collections.unmodifiableMap(this.injectedResourcesMap);
    }

    public String getOmidJsScriptContent() {
        return this.omidJsScriptContent;
    }

    public Partner getPartner() {
        return this.partner;
    }

    @Nullable
    public UniversalAdId getUniversalAdId() {
        return this.universalAdId;
    }

    public List<VerificationScriptResource> getVerificationScriptResources() {
        return Collections.unmodifiableList(this.verificationScriptResources);
    }

    public WebView getWebView() {
        return this.webView;
    }

    public static AdSessionContext createNativeAdSessionContext(Partner r9, String r10, List<VerificationScriptResource> r11, @Nullable String r12, @Nullable String r13, @Nullable UniversalAdId r14) {
        g.a(r9, "Partner is null");
        g.a(r10, "OM SDK JS script content is null");
        g.a(r11, "VerificationScriptResources is null");
        if (r13 == null) goto L6;
        g.a(r13, 256, "CustomReferenceData is greater than 256 characters");
    L6:
        return new AdSessionContext(r9, null, r10, r11, r12, r13, AdSessionContextType.NATIVE, r14);
    }
}
