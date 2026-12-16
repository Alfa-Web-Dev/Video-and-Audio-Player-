package com.bytedance.sdk.component.adexpress.jdl;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.utils.hvj;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private nf nf;
    private WeakReference<nf> qam;

    public lej(nf r3) {
        qam(r3);
    }

    @JavascriptInterface
    public String adInfo() {
        nf r3 = this.nf;
        if (r3 != null) goto L5;
        WeakReference<nf> r4 = this.qam;
        if (r4 == null) goto L12;
        nf r5 = r4.get();
        if (r5 != null) goto L11;
        return "";
    L11:
        return r5.adInfo();
    L12:
        return "";
    L5:
        return r3.adInfo();
    }

    @JavascriptInterface
    public String appInfo() {
        nf r3 = this.nf;
        if (r3 != null) goto L5;
        WeakReference<nf> r4 = this.qam;
        if (r4 == null) goto L12;
        nf r5 = r4.get();
        if (r5 != null) goto L11;
        return "";
    L11:
        return r5.appInfo();
    L12:
        return "";
    L5:
        return r3.appInfo();
    }

    @JavascriptInterface
    public String changeVideoState(String r3) {
        nf r4 = this.nf;
        if (r4 != null) goto L5;
        WeakReference<nf> r5 = this.qam;
        if (r5 == null) goto L12;
        nf r6 = r5.get();
        if (r6 != null) goto L11;
        return "";
    L11:
        return r6.changeVideoState(r3);
    L12:
        return "";
    L5:
        return r4.changeVideoState(r3);
    }

    @JavascriptInterface
    public String clickEvent(String r3) {
        nf r4 = this.nf;
        if (r4 != null) goto L5;
        WeakReference<nf> r5 = this.qam;
        if (r5 == null) goto L12;
        nf r6 = r5.get();
        if (r6 != null) goto L11;
        return "";
    L11:
        return r6.clickEvent(r3);
    L12:
        return "";
    L5:
        return r4.clickEvent(r3);
    }

    @JavascriptInterface
    public String dynamicTrack(String r3) {
        nf r4 = this.nf;
        if (r4 != null) goto L5;
        WeakReference<nf> r5 = this.qam;
        if (r5 == null) goto L12;
        nf r6 = r5.get();
        if (r6 != null) goto L11;
        return "";
    L11:
        return r6.dynamicTrack(r3);
    L12:
        return "";
    L5:
        return r4.dynamicTrack(r3);
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        nf r3 = this.nf;
        if (r3 != null) goto L5;
        WeakReference<nf> r4 = this.qam;
        if (r4 == null) goto L12;
        nf r5 = r4.get();
        if (r5 != null) goto L11;
        return "";
    L11:
        return r5.getCurrentVideoState();
    L12:
        return "";
    L5:
        return r3.getCurrentVideoState();
    }

    @JavascriptInterface
    public String getData(String r3) {
        nf r4 = this.nf;
        if (r4 != null) goto L5;
        WeakReference<nf> r5 = this.qam;
        if (r5 == null) goto L12;
        nf r6 = r5.get();
        if (r6 != null) goto L11;
        return "";
    L11:
        return r6.getData(r3);
    L12:
        return "";
    L5:
        return r4.getData(r3);
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        nf r3 = this.nf;
        if (r3 != null) goto L5;
        WeakReference<nf> r4 = this.qam;
        if (r4 == null) goto L12;
        nf r5 = r4.get();
        if (r5 != null) goto L11;
        return "";
    L11:
        return r5.getTemplateInfo();
    L12:
        return "";
    L5:
        return r3.getTemplateInfo();
    }

    @JavascriptInterface
    public String initRenderFinish() {
        nf r3 = this.nf;
        if (r3 != null) goto L5;
        WeakReference<nf> r4 = this.qam;
        if (r4 == null) goto L12;
        nf r5 = r4.get();
        if (r5 != null) goto L11;
        return "";
    L11:
        return r5.initRenderFinish();
    L12:
        return "";
    L5:
        return r3.initRenderFinish();
    }

    @JavascriptInterface
    public String muteVideo(String r3) {
        nf r4 = this.nf;
        if (r4 != null) goto L5;
        WeakReference<nf> r5 = this.qam;
        if (r5 == null) goto L12;
        nf r6 = r5.get();
        if (r6 != null) goto L11;
        return "";
    L11:
        return r6.muteVideo(r3);
    L12:
        return "";
    L5:
        return r4.muteVideo(r3);
    }

    public void qam(nf r3) {
        if (hvj.qam() == false) goto L6;
        this.nf = r3;
        this.qam = null;
        return;
    L6:
        this.qam = new WeakReference(r3);
        this.nf = null;
    }

    @JavascriptInterface
    public String renderDidFinish(String r3) {
        nf r4 = this.nf;
        if (r4 != null) goto L5;
        WeakReference<nf> r5 = this.qam;
        if (r5 == null) goto L12;
        nf r6 = r5.get();
        if (r6 != null) goto L11;
        return "";
    L11:
        return r6.renderDidFinish(r3);
    L12:
        return "";
    L5:
        return r4.renderDidFinish(r3);
    }

    @JavascriptInterface
    public String requestPauseVideo(String r3) {
        nf r4 = this.nf;
        if (r4 != null) goto L5;
        WeakReference<nf> r5 = this.qam;
        if (r5 == null) goto L12;
        nf r6 = r5.get();
        if (r6 != null) goto L11;
        return "";
    L11:
        return r6.qam(r3);
    L12:
        return "";
    L5:
        return r4.qam(r3);
    }

    @JavascriptInterface
    public String skipVideo() {
        nf r3 = this.nf;
        if (r3 != null) goto L5;
        WeakReference<nf> r4 = this.qam;
        if (r4 == null) goto L12;
        nf r5 = r4.get();
        if (r5 != null) goto L11;
        return "";
    L11:
        return r5.skipVideo();
    L12:
        return "";
    L5:
        return r3.skipVideo();
    }

    @JavascriptInterface
    public String videoFrameChanged(String r3) {
        nf r4 = this.nf;
        if (r4 != null) goto L5;
        WeakReference<nf> r5 = this.qam;
        if (r5 == null) goto L12;
        nf r6 = r5.get();
        if (r6 != null) goto L11;
        return "";
    L11:
        return r6.videoFrameChanged(r3);
    L12:
        return "";
    L5:
        return r4.videoFrameChanged(r3);
    }
}
