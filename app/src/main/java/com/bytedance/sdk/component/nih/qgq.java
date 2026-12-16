package com.bytedance.sdk.component.nih;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.mediarouter.media.MediaRouter;
import androidx.webkit.internal.p;
import com.bytedance.sdk.component.utils.as;
import com.bytedance.sdk.component.utils.hvj;
import com.bytedance.sdk.component.utils.sks;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.b;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qgq extends FrameLayout {
    private boolean as;
    private com.bytedance.sdk.component.nih.sh bb;
    private long bko;
    private volatile WebView cd;
    private long dvi;
    private boolean ev;
    private Context fa;
    private sks fj;
    private int fko;
    private sh gml;
    private WebViewClient gow;
    private float hvj;
    private AtomicBoolean il;
    private String jdl;
    private boolean jgs;
    private nf kk;
    public int lej;
    private boolean mug;
    public int nf;
    private long nih;
    private boolean no;
    private long oe;
    private AttributeSet ouv;
    public int qam;
    private float qgq;
    private View qi;
    private List<String> qz;
    private com.bytedance.sdk.component.nih.qam.InterfaceC0064qam rmk;
    private com.bytedance.sdk.component.nih.nf.qam sh;
    private boolean sks;
    private AtomicBoolean sn;
    private float ssv;
    private lej szh;
    private boolean vpf;
    private JSONObject wc;
    private AtomicBoolean wr;
    private jdl xb;
    private float xg;
    private float xi;
    private com.bytedance.sdk.component.nih.qam xp;
    private long yfq;

    public static final enum lej extends Enum<lej> {
        public static final lej cd = null;
        public static final lej dvi = null;
        public static final lej jdl = null;
        public static final lej lej = null;
        public static final lej mug = null;
        public static final lej nf = null;
        public static final lej nih = null;
        public static final lej no = null;
        public static final lej oe = null;
        public static final lej qam = null;
        public static final lej qgq = null;
        private static final /* synthetic */ lej[] rmk = null;
        public static final lej sh = null;
        public static final lej wc = null;
        public static final lej xi = null;
        public final String qi;

        static {
            lej r3 = new lej("ADS", 0, b.JSON_KEY_ADS);
            qam = r3;
            lej r4 = new lej("ADS_V3", 1, "ads_v3");
            nf = r4;
            lej r5 = new lej("ADS_V4", 2, "ads_v4");
            lej = r5;
            lej r6 = new lej("ENDCARD", 3, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
            sh = r6;
            lej r7 = new lej("USER_AGENT", 4, "ua");
            jdl = r7;
            lej r8 = new lej("PLAYABLE", 5, "playable");
            wc = r8;
            lej r9 = new lej("PRIVACY", 6, "privacy");
            no = r9;
            lej r10 = new lej("VAST_ENDCARD", 7, "vast_endcard");
            qgq = r10;
            lej r11 = new lej("EASY_PLAYABLE", 8, "easy_playable");
            xi = r11;
            lej r12 = new lej("LANDING_PAGE", 9, "landing_page");
            nih = r12;
            lej r13 = new lej("LANDING_PAGE_CEILING", 10, "landing_page_ceiling");
            dvi = r13;
            lej r14 = new lej("LANDING_PAGE_WITH_VIDEO", 11, "landing_page_with_video");
            oe = r14;
            lej r15 = new lej("LANDING_PAGE_DIRECT", 12, "landing_page_direct");
            mug = r15;
            lej r16 = new lej("LANDING_PAGE_PRE_RENDER", 13, "landing_page_pre_render");
            cd = r16;
            rmk = new lej[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16};
        }

        private lej(String r3, int r4, String r5) {
            super(r3, r4);
            this.qi = r5;
        }

        public static lej valueOf(String r3) {
            return (lej) Enum.valueOf(lej.class, r3);
        }

        public static lej[] values() {
            return (lej[]) rmk.clone();
        }
    }

    public interface nf {
    }

    public static class qam extends WebViewClient {
        public qam() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView r8, RenderProcessGoneDetail r9) {
            if ((r8 instanceof wc) == true) goto L5;
        L7:
            final WebView r3 = r8;
            final RenderProcessGoneDetail r4 = r9;
        L9:
            if (Build.VERSION.SDK_INT < 26) goto L11;
            if (r3 == null) goto L16;
            r3.post(new AnonymousClass2(this, r3));
            return true;
        L16:
            return true;
        L11:
            return super.onRenderProcessGone(r3, r4);
        L5:
            if (hvj.qam() == false) goto L7;
            final String r5 = r8.getOriginalUrl();
            final String r6 = r8.getUrl();
            r3 = r8;
            r4 = r9;
            as.qam("webview_render_exception", new AnonymousClass1(this, r3, r4, r5, r6));
            goto L9
        }
    }

    public interface sh {
    }

    public qgq(Context r3, lej r4) {
        this(qam(r3), false, r4);
    }

    private void bb() {
        if (this.cd != null) goto L10;
        return;
    L10:
        this.cd.removeJavascriptInterface("searchBoxJavaBridge_");     // Catch: Throwable -> L7
        this.cd.removeJavascriptInterface("accessibility");     // Catch: Throwable -> L7
        this.cd.removeJavascriptInterface("accessibilityTraversal");     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SesgmhW5Q8aWS8RenhiwPHLgOZARumjEhVnkXIoU", 773);
    }

    private static void lej(Context r3) {
    }

    private static Context qam(Context r3) {
        return r3;
    }

    public static void setDataDirectorySuffix(String r3) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        p.a(r3);
        return;
    }

    private void vpf() {
        if (this.fj != null) goto L5;
        this.wr.set(false);
        this.fj = new sks(getContext());
    L5:
        new AnonymousClass1(this);
        this.wr.set(true);
    }

    public void cd() {
        this.cd.clearHistory();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WOIolBGUYNSURcVE", 561);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.cd != null) goto L10;
        return;
    L10:
        this.cd.computeScroll();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WOEghRaobPSDWNhRgA==", 622);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r5) {
        return super.dispatchTouchEvent(r5);
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "X+c+hQKoas+0RcJehDS2LVX6", 860);
        return false;
    }

    public boolean dvi() {
        if (this.cd != null) goto L10;
        return false;
    L10:
        return this.cd.canGoForward();
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WO8jsgyaZtWXS8VZ", 456);
        return false;
    }

    public View getArbitrageLoadingView() {
        return this.qi;
    }

    public int getContentHeight() {
        if (this.cd != null) goto L11;
        return 0;
    L11:
        return this.cd.getContentHeight();
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOs5tgyyfcKOXv9YhRaoPA==", 539);
        return 1;
    }

    public long getLandingPageClickBegin() {
        return this.yfq;
    }

    public long getLandingPageClickEnd() {
        return this.bko;
    }

    public com.bytedance.sdk.component.nih.nf.qam getMaterialMeta() {
        return this.sh;
    }

    public String getOriginalUrl() {
        if (this.cd != null) goto L19;
        return null;
    L19:
        String r3 = this.cd.getOriginalUrl();     // Catch: Throwable -> L14
        if (r3 != null) goto L8;
    L16:
        return r3;
    L8:
        if (r3.startsWith("data:text/html") == false) goto L16;
        String r4 = this.cd.getUrl();     // Catch: Throwable -> L14
        if (r4 == null) goto L16;
        if (r4.startsWith("file://") == false) goto L16;
        return r4;
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOs5uhG1bs6OS9tonh0=", 517);
        return null;
    }

    public int getProgress() {
        if (this.cd != null) goto L11;
        return 0;
    L11:
        return this.cd.getProgress();
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOs5pRGzbtWFWcQ=", 528);
        return 100;
    }

    public lej getScene() {
        return this.szh;
    }

    @Override // android.view.View
    public /* bridge */ /* synthetic */ Object getTag() {
        return getTag();
    }

    public String getUrl() {
        if (this.cd != null) goto L10;
        return null;
    L10:
        return this.cd.getUrl();
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOs5oBGw", 498);
        return null;
    }

    public String getUserAgentString() {
        if (this.cd != null) goto L10;
        return "";
    L10:
        return this.cd.getSettings().getUserAgentString();
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOs5oBC5e+aHT9lJvwWyIVXp", 874);
        return "";
    }

    public WebView getWebView() {
        return this.cd;
    }

    public WebViewClient getWebViewClient() {
        return this.gow;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public boolean jdl() {
        return this.sks;
    }

    public void mug() {
        if (this.cd == null) goto L6;
        this.cd.onResume();
        return;
    }

    public boolean nf() {
        return this.jgs;
    }

    public void nih() {
        this.cd.goBack();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOEPlAC3", 446);
    }

    public void no() {
        if (this.cd == null) goto L13;
        removeAllViews();
        setBackground(null);
        this.cd.setId(520093704);     // Catch: Throwable -> L7
    L9:
        addView(this.cd, new FrameLayout.LayoutParams(-1, -1));
        return;
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "Wuopoga+X86FXQ==", 333);
        goto L9
    }

    public void oe() {
        this.cd.goForward();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "XOELmhGraNWE", 464);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.il.set(true);
        if (this.sn.get() == true) goto L5;
        return;
    L5:
        if (this.wr.get() == true) goto L9;
        vpf();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.il.set(false);
    }

    @Override // android.view.ViewGroup
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onInterceptTouchEvent(MotionEvent r6) {
        qam(r6);     // Catch: Throwable -> L7
        boolean r3 = super.onInterceptTouchEvent(r6);     // Catch: Throwable -> L7
        if (r6.getActionMasked() == 2) goto L10;
        if (r6.getActionMasked() == 0) goto L10;
    L14:
        return r3;
    L10:
        if (this.mug == false) goto L14;
        ViewParent r4 = qam(this);     // Catch: Throwable -> L7
        if (r4 == null) goto L14;
        r4.requestDisallowInterceptTouchEvent(true);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "VOAEmxe5e8SFWsNpgwSjIH74KJsX", 640);
        return super.onInterceptTouchEvent(r6);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r3) {
    }

    public void qgq() {
        this.cd.stopLoading();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SPoihS+zaMOJRNA=", 421);
    }

    public void qi() {
        if (this.cd != null) goto L10;
        return;
    L10:
        this.cd.onPause();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "VOAdlBavbA==", 848);
    }

    public void qz() {
        this.cd.pauseTimers();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "S+84hgaIYMqFWMQ=", 1061);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        this.cd.removeAllViews();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SesgmhW5SMuMfN5YmwI=", 1088);
    }

    public void rmk() {
        if (this.cd != null) goto L5;
        return;
    L5:
        lej r3 = this.szh;
        if (r3 != lej.qam) goto L8;
    L18:
        this.cd.destroy();     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "X+s+gRGzcA==", 904);
        return;
    L8:
        if (r3 == lej.nf) goto L18;
        if (r3 == lej.lej) goto L18;
        hvj.qam(this);
    }

    public void setAllowFileAccess(boolean r5) {
        this.cd.getSettings().setAllowFileAccess(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5tA+wZtCmQ9tYrRKjLUj9", 1045);
    }

    @Override // android.view.View
    public void setAlpha(float r5) {
        super.setAlpha(r5);     // Catch: Throwable -> L4
        this.cd.setAlpha(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5tA+sYcY=", AnalyticsListener.EVENT_AUDIO_CODEC_ERROR);
    }

    @Override // android.view.View
    public void setBackgroundColor(int r5) {
        this.cd.setBackgroundColor(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5twK/YsCSRcJTiDKvJFT8", TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_TYPE);
    }

    public void setBuiltInZoomControls(boolean r5) {
        this.cd.getSettings().setBuiltInZoomControls(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5txa1ZdOpRO1SgxyDJ1X6P5oPrw==", 950);
    }

    public void setCacheMode(int r5) {
        this.cd.getSettings().setCacheMode(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5tgK/YcKtRdNY", 806);
    }

    public void setCalculationMethod(int r3) {
        this.fko = r3;
    }

    public void setDatabaseEnabled(boolean r5) {
        this.cd.getSettings().setDatabaseEnabled(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQKoaMWBWdJ4ghCiJF7q", 1007);
    }

    public void setDeepShakeValue(float r3) {
        this.xg = r3;
    }

    public void setDefaultFontSize(int r5) {
        this.cd.getSettings().setDefaultFontSize(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQa6aNKMXvFSggWTIUHr", 990);
    }

    public void setDefaultTextEncodingName(String r5) {
        this.cd.getSettings().setDefaultTextEncodingName(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQa6aNKMXuNYlAWFJljhKZwNu0fGjU8=", 982);
    }

    public void setDisplayZoomControls(boolean r5) {
        this.cd.getSettings().setDisplayZoomControls(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQqvecuBU+1SgxyDJ1X6P5oPrw==", 798);
    }

    public void setDomStorageEnabled(boolean r5) {
        this.cd.getSettings().setDomStorageEnabled(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQyxWtOPWNZaiTSuKVniKJE=", 942);
    }

    public void setDownloadListener(DownloadListener r5) {
        this.cd.setDownloadListener(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5sQyrZ8uPS9NxhQK0LVXrPw==", 596);
    }

    public void setIsPreventTouchEvent(boolean r3) {
        this.mug = r3;
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean r5) {
        this.cd.getSettings().setJavaScriptCanOpenWindowsAutomatically(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5vwKqaPSDWN5NmDKhJnT+KJs0tWfDj13EfJkFryVa+iSWArBl3g==", 934);
    }

    public void setJavaScriptEnabled(boolean r5) {
        this.cd.getSettings().setJavaScriptEnabled(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5vwKqaPSDWN5NmDSuKVniKJE=", 790);
    }

    public void setLandingPage(boolean r3) {
        this.no = r3;
    }

    public void setLandingPageClickBegin(long r3) {
        this.yfq = r3;
    }

    public void setLandingPageClickEnd(long r3) {
        this.bko = r3;
    }

    @Override // android.view.View
    public void setLayerType(int r4, Paint r5) {
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uQKlbNW0U8dY", 727);
        return;
    L3:
        if (this.cd == null) goto L8;
        this.cd.setLayerType(r4, r5);     // Catch: Throwable -> L6
        return;
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm r5) {
        this.cd.getSettings().setLayoutAlgorithm(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uQKlZtKUa9tagwOpPFPj", 958);
    }

    public void setLoadWithOverviewMode(boolean r5) {
        this.cd.getSettings().setLoadWithOverviewMode(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uQy9bfCJXt9ymhSyPlLrOrgMuGw=", 966);
    }

    public void setLpPreRender(boolean r3) {
        this.vpf = r3;
    }

    public void setMaterialMeta(com.bytedance.sdk.component.nih.nf.qam r3) {
        this.sh = r3;
    }

    public void setMediaPlaybackRequiresUserGesture(boolean r5) {
        this.cd.getSettings().setMediaPlaybackRequiresUserGesture(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uAa4YMawRtZEjhCjI2nrPIAKrmzUtVnST6sUszxO/Cg=", 1069);
    }

    public void setMixedContentMode(int r5) {
        this.cd.getSettings().setMixedContentMode(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uAqkbMOjRdlJiR+0BVTqKA==", 999);
    }

    public void setNetworkAvailable(boolean r5) {
        this.cd.setNetworkAvailable(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uwaofsiSQfZLjRisKVniKA==", 361);
    }

    public void setOnShakeListener(nf r3) {
        this.kk = r3;
    }

    @Override // android.view.View
    public void setOverScrollMode(int r5) {
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5uhW5e/SDWNhRgDyvLF4=", 739);
        return;
    L3:
        if (this.cd == null) goto L7;
        this.cd.setOverScrollMode(r5);     // Catch: Throwable -> L5
    L7:
        super.setOverScrollMode(r5);     // Catch: Throwable -> L5
    }

    public void setPreError(boolean r3) {
        this.sks = r3;
    }

    public void setPreFinish(boolean r3) {
        this.ev = r3;
    }

    public void setPreProgressHundred(boolean r3) {
        this.as = r3;
    }

    public void setPreStart(boolean r3) {
        this.jgs = r3;
    }

    public void setRecycler(boolean r3) {
        if (this.cd != null) goto L5;
        return;
    L5:
        if ((this.cd instanceof wc) == false) goto L9;
        ((wc) this.cd).setRecycled(r3);
        return;
    }

    public void setSavePassword(boolean r5) {
        this.cd.getSettings().setSavePassword(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5pgKqbPeBWcRKgwOk", 1037);
    }

    public void setShakeValue(float r3) {
        this.hvj = r3;
    }

    public void setSupportMultipleWindows(boolean r5) {
        this.cd.getSettings().setSupportMultipleWindows(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5phaseciSXvpIgAWpOFfrGpwNuGbQkw==", 1076);
    }

    public void setSupportZoom(boolean r5) {
        this.cd.getSettings().setSupportZoom(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5phaseciSXu1Sgxw=", 918);
    }

    public void setTag(String r3) {
        this.jdl = r3;
        com.bytedance.sdk.component.nih.qam r4 = this.xp;
        if (r4 == null) goto L5;
        r4.qam(r3);
    L5:
        com.bytedance.sdk.component.nih.sh r5 = this.bb;
        if (r5 == null) goto L9;
        r5.qam(r3);
        return;
    }

    public void setTouchStateListener(sh r3) {
        this.gml = r3;
    }

    public void setUseWideViewPort(boolean r5) {
        this.cd.getSettings().setUseWideViewPort(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5oBC5Xs6ET+FUiQaQJ0n6", 926);
    }

    public void setUserAgentString(String r5) {
        this.cd.getSettings().setUserAgentString(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5oBC5e+aHT9lJvwWyIVXp", 974);
    }

    @Override // android.view.View
    public void setVisibility(int r5) {
        super.setVisibility(r5);     // Catch: Throwable -> L6
        if (this.cd == null) goto L8;
        this.cd.setVisibility(r5);     // Catch: Throwable -> L6
        return;
    L8:
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5owqvYMWJRt5JlQ==", 1019);
    }

    public void setWebChromeClient(WebChromeClient r5) {
        this.cd.setWebChromeClient(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5oga+Ss+SRdpYrx2pLVX6", TypedValues.MotionType.TYPE_EASING);
    }

    public void setWebTouchProxy(jdl r3) {
        this.xb = r3;
        if ((this.cd instanceof wc) == false) goto L6;
        ((wc) this.cd).setWebEventProxy(r3);
        return;
    }

    public void setWebView(WebView r3) {
        this.cd = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setWebViewClient(WebViewClient r5) {
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5oga+X86FXfRRhRSuPA==", 585);
        return;
    L3:
        if ((r5 instanceof sh) == false) goto L7;
        setTouchStateListener((sh) r5);     // Catch: Throwable -> L5
    L8:
        if (r5 != 0) goto L10;
        r5 = new qam();     // Catch: Throwable -> L5
    L10:
        this.gow = r5;     // Catch: Throwable -> L5
        this.cd.setWebViewClient(new xi(this.rmk, r5, this.qz));     // Catch: Throwable -> L5
        return;
    L7:
        setTouchStateListener(null);     // Catch: Throwable -> L5
        goto L8
    }

    public void setWriggleValue(float r3) {
        this.ssv = r3;
    }

    public boolean sh() {
        return this.as;
    }

    public void wc() {
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "UuAkgTS5a9GJT8A=", MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED);
        th.getMessage();
        return;
    L3:
        if (this.cd != null) goto L7;
        this.cd = qam(this.ouv, 0);     // Catch: Throwable -> L5
    L7:
        no();     // Catch: Throwable -> L5
        nf(qam(this.fa));     // Catch: Throwable -> L5
    }

    public boolean xi() {
        if (this.cd != null) goto L10;
        return false;
    L10:
        return this.cd.canGoBack();
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WO8jsgyeaMSL", 438);
        return false;
    }

    public void xp() {
        this.cd.clearView();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WOIolBGKYMKX", 1053);
    }

    public qgq(Context r4, boolean r5, lej r6) {
        super(qam(r4));
        this.qgq = 0.0f;
        this.xi = 0.0f;
        this.nih = 0;
        this.dvi = 0;
        this.oe = 0;
        this.mug = false;
        this.hvj = 20.0f;
        this.ssv = 50.0f;
        this.il = new AtomicBoolean();
        this.sn = new AtomicBoolean();
        this.wr = new AtomicBoolean();
        this.fa = r4;
        this.szh = r6;
        if (r5 == false) goto L12;
        return;
    L12:
        this.cd = qam(null, 0);     // Catch: Throwable -> L8
        no();     // Catch: Throwable -> L8
    L10:
        nf(qam(r4));
        return;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "B+cjnBfi", 206);
        goto L10
    }

    private void nf(Context r3) {
        lej(r3);
        bb();
        if (hvj.nf() == false) goto L6;
        nih.qam(this);
        return;
    }

    @Override // android.view.View
    public String getTag() {
        return this.jdl;
    }

    public boolean lej() {
        return this.ev;
    }

    public boolean qam() {
        return this.vpf;
    }

    private static boolean lej(View r6) {
        Class<?> r4 = r6.getClass().getClassLoader().loadClass("android.support.v4.view.ScrollingView");     // Catch: Throwable -> L8
        if (r4 == null) goto L19;
        if (r4.isInstance(r6) == false) goto L19;
        return true;
    L19:
        Class<?> r5 = r6.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");     // Catch: Throwable -> L15
        if (r5 == null) goto L23;
        if (r5.isInstance(r6) == false) goto L24;
        return true;
    L24:
        return false;
    L23:
        return false;
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "Uv0elhGzZcuJRNBrhRS3", 715);
        return false;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "Uv0elhGzZcuJRNBrhRS3", TypedValues.TransitionType.TYPE_TRANSITION_FLAGS);
        goto L19
    }

    private void setJavaScriptEnabled(String r5) {
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOs5vwKqaPSDWN5NmDSuKVniKJE=", 828);
        return;
    L3:
        if (TextUtils.isEmpty(r5) == true) goto L7;
        WebSettings r3 = this.cd.getSettings();     // Catch: Throwable -> L12
        if (r3 != null) goto L9;
        return;
    L9:
        if (Uri.parse(r5).getScheme().equalsIgnoreCase("file") == false) goto L14;
        r3.setJavaScriptEnabled(false);     // Catch: Throwable -> L12
        return;
    L14:
        r3.setJavaScriptEnabled(true);     // Catch: Throwable -> L12
        return;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void qam(boolean r7, int r8, int r9, List<Integer> r10, int r11, List<String> r12) {
        if (r7 == true) goto L4;
        return;
    L4:
        if (this.cd != null) goto L6;
        return;
    L6:
        if ((this.cd instanceof wc) == false) goto L14;
        this.xp = new com.bytedance.sdk.component.nih.qam(this.fa, r8, r9, r10, r11);
        this.qz = r12;
        if (TextUtils.isEmpty(this.jdl) == true) goto L10;
        this.xp.qam(this.jdl);
    L10:
        ((wc) this.cd).setTouchListenerProxy(this.xp);
        this.rmk = this.xp.qam();
        return;
    }

    private static boolean nf(View r6) {
        Class<?> r4 = r6.getClass().getClassLoader().loadClass("android.support.v4.view.ViewPager");     // Catch: Throwable -> L8
        if (r4 == null) goto L19;
        if (r4.isInstance(r6) == false) goto L19;
        return true;
    L19:
        Class<?> r5 = r6.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");     // Catch: Throwable -> L15
        if (r5 == null) goto L23;
        if (r5.isInstance(r6) == false) goto L24;
        return true;
    L24:
        return false;
    L23:
        return false;
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "Uv0bnAarWcaHT8U=", 695);
        return false;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "Uv0bnAarWcaHT8U=", 687);
        goto L19
    }

    public void qam(int r9, long r10) {
        if (this.cd == null) goto L12;
        if ((this.cd instanceof wc) == false) goto L12;
        this.bb = new com.bytedance.sdk.component.nih.sh(this.fa, this.xp, r9, r10, this);
        if (TextUtils.isEmpty(this.jdl) == true) goto L9;
        this.bb.qam(this.jdl);
    L9:
        ((wc) this.cd).setTouchListenerProxy(this.bb);
        return;
    }

    public void nf(String r5) {
        this.cd.removeJavascriptInterface(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SesgmhW5Q8aWS8RenhiwPHLgOZARumjEhQ==", 911);
    }

    public void qam(boolean r3, View r4) {
        if (r3 == false) goto L9;
        this.qi = r4;
        r4.setVisibility(8);
        View r5 = this.qi;
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.getParent() != null) goto L11;
        addView(this.qi, new FrameLayout.LayoutParams(-1, -1));
        return;
    L11:
        return;
    }

    private WebView qam(AttributeSet r7, int r8) {
        Context r3 = getContext();
        if (hvj.nf(this.szh) == false) goto L7;
        return hvj.nf(r3, r7, r8, this.szh);
    L7:
        if ((r3 instanceof MutableContextWrapper) == true) goto L22;
        r3 = r3.getApplicationContext();
    L22:
        if (r8 != 0) goto L15;
        return new wc(r3, r7);
    L15:
        return new wc(r3, r7, r8);
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WPwolBe5XsKCfN5Ymw==", 316);
        if (r8 != 0) goto L21;
        return new wc(r3, r7);
    L21:
        return new wc(r3, r7, r8);
    }

    @TargetApi(19)
    public void qam(String r4, Map<String, String> r5) {
        setJavaScriptEnabled(r4);     // Catch: Throwable -> L4
        this.cd.loadUrl(r4, r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "V+EskTauZQ==", 379);
    }

    public void qam(String r5) {
        setJavaScriptEnabled(r5);     // Catch: Throwable -> L4
        this.cd.loadUrl(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "V+EskTauZQ==", 388);
    }

    public void qam(String r7, String r8, String r9, String r10, String r11) {
        setJavaScriptEnabled(r7);     // Catch: Throwable -> L4
        this.cd.loadDataWithBaseURL(r7, r8, r9, r10, r11);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "V+EskSe9fca3Q8NVrhCzLW7cAQ==", 414);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected ViewParent qam(View r3) {
        ViewParent r4 = r3.getParent();
        if ((r4 instanceof AbsListView) == false) goto L5;
        return r4;
    L5:
        if ((r4 instanceof ScrollView) == false) goto L7;
        return r4;
    L7:
        if ((r4 instanceof HorizontalScrollView) == false) goto L10;
        return r4;
    L10:
        if ((r4 instanceof View) == false) goto L20;
        View r5 = (View) r4;
        if (nf(r5) == false) goto L14;
        return r4;
    L14:
        if (lej(r5) == false) goto L17;
        return r4;
    L17:
        return qam(r5);
    L20:
        return r4;
    }

    @SuppressLint({"JavascriptInterface"})
    public void qam(Object r4, String r5) {
        this.cd.addJavascriptInterface(r4, r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "WuopvwKqaNSDWN5NmDiuPF78K5QAuQ==", 782);
    }

    private void qam(MotionEvent r10) {
        if (this.no == true) goto L5;
        return;
    L5:
        if (this.sh != null) goto L7;
        return;
    L7:
        if (this.jdl == null) goto L9;
    L10:
        if (r10 == null) goto L44;
        int r3 = r10.getAction();     // Catch: Throwable -> L22
        if (r3 != 0) goto L15;
        this.qgq = r10.getRawX();     // Catch: Throwable -> L22
        this.xi = r10.getRawY();     // Catch: Throwable -> L22
        this.nih = System.currentTimeMillis();     // Catch: Throwable -> L22
        this.wc = new JSONObject();     // Catch: Throwable -> L22
        if (this.cd == null) goto L43;
        this.yfq = this.nih;     // Catch: Throwable -> L22
        return;
    L43:
        return;
    L15:
        if (r3 != 1) goto L17;
    L19:
        this.wc.put("start_x", String.valueOf(this.qgq));     // Catch: Throwable -> L22
        this.wc.put("start_y", String.valueOf(this.xi));     // Catch: Throwable -> L22
        this.wc.put("offset_x", String.valueOf(r10.getRawX() - this.qgq));     // Catch: Throwable -> L22
        this.wc.put("offset_y", String.valueOf(r10.getRawY() - this.xi));     // Catch: Throwable -> L22
        this.wc.put("url", String.valueOf(getUrl()));     // Catch: Throwable -> L22
        this.wc.put(ViewHierarchyConstants.TAG_KEY, "");     // Catch: Throwable -> L22
        this.dvi = System.currentTimeMillis();     // Catch: Throwable -> L22
        if (this.cd == null) goto L24;
        this.bko = this.dvi;     // Catch: Throwable -> L22
    L24:
        this.wc.put("down_time", this.nih);     // Catch: Throwable -> L22
        this.wc.put("up_time", this.dvi);     // Catch: Throwable -> L22
        if (com.bytedance.sdk.component.nih.qam.qam.qam().nf() == null) goto L41;
        long r4 = this.oe;     // Catch: Throwable -> L22
        long r5 = this.nih;     // Catch: Throwable -> L22
        if (r4 == r5) goto L42;
        this.oe = r5;     // Catch: Throwable -> L22
        com.bytedance.sdk.component.nih.qam.qam.qam().nf().qam(this.sh, this.jdl, "in_web_click", this.wc, this.dvi - this.nih);     // Catch: Throwable -> L22
        return;
    L42:
        return;
    L41:
        return;
    L17:
        if (r3 == 3) goto L19;
        return;
    L22:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "aN0akAGKYMKX", "SOsjkS+9Z8OJRNBtjRalDU3rI4E=", 1229);
        return;
    L44:
        return;
    L9:
        if (this.wc != null) goto L10;
    }
}
