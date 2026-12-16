package com.mbridge.msdk.mbsignalcommon.communication;

import android.content.Context;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseBannerSignalPlugin extends BannerSignalPluginDiff {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f54926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f54927h;

    public BaseBannerSignalPlugin() {
        this.f54926g = "BannerSignalPlugin";
    }

    public void click(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "click");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.click(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "click", th);
    }

    public void getFileInfo(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "getFileInfo");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.getFileInfo(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "getFileInfo", th);
    }

    public void getNetstat(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "getNetstat");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.b(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "getNetstat", th);
    }

    public void handlerH5Exception(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "handlerH5Exception");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.handlerH5Exception(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "handlerH5Exception", th);
    }

    public void increaseOfferFrequence(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "increaseOfferFrequence");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.increaseOfferFrequence(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "increaseOfferFrequence", th);
    }

    public void init(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "init");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.init(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "init", th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mbridge.msdk.mbsignalcommon.windvane.g
    public void initialize(Context r3, WindVaneWebView r4) {
        super.initialize(r3, r4);
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "initialize", th);
        return;
    L4:
        if ((r3 instanceof e) == false) goto L10;
        this.f54927h = (e) r3;     // Catch: Throwable -> L7
        return;
    L10:
        if (r4.getObject() != null) goto L12;
        return;
    L12:
        if ((r4.getObject() instanceof e) == false) goto L19;
        this.f54927h = (e) r4.getObject();     // Catch: Throwable -> L7
        return;
    }

    public void install(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "install");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.install(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "install", th);
    }

    public void onSignalCommunication(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "onSignalCommunication");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.c(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "onSignalCommunication", th);
    }

    public void openURL(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "openURL");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.openURL(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "openURL", th);
    }

    public void readyStatus(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "readyStatus");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.readyStatus(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "readyStatus", th);
    }

    public void reportUrls(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "reportUrls");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.reportUrls(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "reportUrls", th);
    }

    public void resetCountdown(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "resetCountdown");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.a(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "resetCountdown", th);
    }

    public void sendImpressions(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "sendImpressions");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.d(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "sendImpressions", th);
    }

    public void toggleCloseBtn(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "toggleCloseBtn");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.toggleCloseBtn(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "toggleCloseBtn", th);
    }

    public void triggerCloseBtn(Object r4, String r5) {
        q0.b("BannerSignalPlugin", "triggerCloseBtn");     // Catch: Throwable -> L7
        e r3 = this.f54927h;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.triggerCloseBtn(r4, r5);     // Catch: Throwable -> L7
        return;
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("BannerSignalPlugin", "triggerCloseBtn", th);
    }
}
