package androidx.webkit;

import android.webkit.WebResourceResponse;
import androidx.webkit.internal.WebViewFeatureInternal;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class WebResourceResponseCompat {
    private List<String> mCookies;
    private final WebResourceResponse mWrapped;

    public WebResourceResponseCompat(String r3, String r4, InputStream r5) {
        this.mCookies = Collections.EMPTY_LIST;
        WebResourceResponse r6 = new WebResourceResponse(r3, r4, r5);
        this.mWrapped = r6;
        r6.setResponseHeaders(Collections.EMPTY_MAP);
    }

    private String serializeMultiCookieHeader(List<String> r4) {
        if (r4.isEmpty() == false) goto L6;
        return "";
    L6:
        StringBuilder r3 = new StringBuilder();
        Iterator<String> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L16;
        String r6 = r5.next();
        if (k.a(r6) == true) goto L8;
        if (r3.length() <= 0) goto L14;
        r3.append(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR);
    L14:
        r3.append(r6.trim());
        goto L8
    L16:
        return r3.toString();
    }

    public static WebResourceResponseCompat toWebResourceResponseCompat(WebResourceResponse r9) {
        int r3 = r9.getStatusCode();
        String r4 = r9.getReasonPhrase();
        if (r3 >= 100) goto L5;
        r3 = 200;
    L5:
        int r5 = r3;
        if (r4 != null) goto L8;
        r4 = "OK";
    L8:
        String r6 = r9.getMimeType();
        String r7 = r9.getEncoding();
        return new WebResourceResponseCompat(r6, r7, r5, r4, r9.getResponseHeaders(), r9.getData());
    }

    public List<String> getCookies() {
        return this.mCookies;
    }

    public InputStream getData() {
        return this.mWrapped.getData();
    }

    public String getEncoding() {
        return this.mWrapped.getEncoding();
    }

    public String getMimeType() {
        return this.mWrapped.getMimeType();
    }

    public String getReasonPhrase() {
        return this.mWrapped.getReasonPhrase();
    }

    public Map<String, String> getResponseHeaders() {
        return this.mWrapped.getResponseHeaders();
    }

    public int getStatusCode() {
        return this.mWrapped.getStatusCode();
    }

    public void setCookies(List<String> r3) {
        if (WebViewFeatureInternal.COOKIE_INTERCEPT.isSupportedByWebView() == false) goto L7;
        this.mCookies = r3;
        return;
    L7:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public void setData(InputStream r3) {
        this.mWrapped.setData(r3);
    }

    public void setEncoding(String r3) {
        this.mWrapped.setEncoding(r3);
    }

    public void setMimeType(String r3) {
        this.mWrapped.setMimeType(r3);
    }

    public void setResponseHeaders(Map<String, String> r3) {
        this.mWrapped.setResponseHeaders(r3);
    }

    public void setStatusCodeAndReasonPhrase(int r3, String r4) {
        this.mWrapped.setStatusCodeAndReasonPhrase(r3, r4);
    }

    public WebResourceResponse toWebResourceResponse() {
        Map<String, String> r3 = this.mWrapped.getResponseHeaders();
        if (r3 == null) goto L6;
        HashMap r4 = new HashMap(r3);
    L5:
        HashMap r7 = r4;
        if (this.mCookies.isEmpty() == true) goto L10;
        r7.put(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_HEADER_NAME, serializeMultiCookieHeader(this.mCookies));
    L10:
        int r5 = this.mWrapped.getStatusCode();
        String r6 = this.mWrapped.getReasonPhrase();
        if (r5 >= 100) goto L13;
        r5 = 200;
        r6 = "OK";
    L13:
        String r8 = this.mWrapped.getMimeType();
        String r9 = this.mWrapped.getEncoding();
        return new WebResourceResponse(r8, r9, r5, r6, r7, this.mWrapped.getData());
    L6:
        r4 = new HashMap();
        goto L5
    }

    public WebResourceResponseCompat(String r9, String r10, int r11, String r12, Map<String, String> r13, InputStream r14) {
        this.mCookies = Collections.EMPTY_LIST;
        if (r13 != null) goto L6;
        r13 = Collections.EMPTY_MAP;
    L6:
        this.mWrapped = new WebResourceResponse(r9, r10, r11, r12, r13, r14);
    }
}
