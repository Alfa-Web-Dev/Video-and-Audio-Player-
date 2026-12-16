package com.bytedance.sdk.component.adexpress.dynamic.sh;

import android.text.TextUtils;
import com.google.android.gms.cast.MediaTrack;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class jdl {
    public static final Map<String, Integer> qam = null;
    private wc jdl;
    private String lej;
    private String nf;
    private wc sh;
    private String wc;

    static {
        HashMap r3 = new HashMap();
        qam = r3;
        r3.put("root", 8);
        r3.put("footer", 6);
        r3.put("empty", 6);
        r3.put("title", 0);
        r3.put(MediaTrack.ROLE_SUBTITLE, 0);
        r3.put("source", 0);
        r3.put("score-count", 0);
        r3.put("text_star", 0);
        r3.put("text", 0);
        r3.put("tag-group", 17);
        r3.put("app-version", 0);
        r3.put("development-name", 0);
        r3.put("privacy-detail", 23);
        r3.put("image", 1);
        r3.put("image-wide", 1);
        r3.put("image-square", 1);
        r3.put("image-long", 1);
        r3.put("image-splash", 1);
        r3.put("image-cover", 1);
        r3.put("app-icon", 1);
        r3.put("icon-download", 1);
        r3.put("logoad", 4);
        r3.put("logounion", 5);
        r3.put("logo-union", 9);
        r3.put("dislike", 3);
        r3.put(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, 3);
        r3.put("close-fill", 3);
        r3.put("webview-close", 22);
        r3.put("feedback-dislike", 12);
        r3.put("button", 2);
        r3.put("downloadWithIcon", 2);
        r3.put("downloadButton", 2);
        r3.put("fillButton", 2);
        r3.put("laceButton", 2);
        r3.put("cardButton", 2);
        r3.put("colourMixtureButton", 2);
        r3.put("arrowButton", 1);
        r3.put("download-progress-button", 2);
        r3.put("vessel", 6);
        r3.put("image-group", 6);
        r3.put("custom-component-vessel", 6);
        r3.put("carousel", 24);
        r3.put("carousel-vessel", 26);
        r3.put("leisure-interact", 25);
        r3.put("video-hd", 7);
        r3.put("video", 7);
        r3.put("video-vd", 7);
        r3.put("video-sq", 7);
        r3.put("muted", 10);
        r3.put("star", 11);
        r3.put("skip-countdowns", 19);
        r3.put("skip-with-countdowns-skip-btn", 21);
        r3.put("skip-with-countdowns-video-countdown", 13);
        r3.put("skip-with-countdowns-skip-countdown", 20);
        r3.put("skip-with-time", 14);
        r3.put("skip-with-time-countdown", 13);
        r3.put("skip-with-time-skip-btn", 15);
        r3.put("skip", 27);
        r3.put("timedown", 13);
        r3.put("icon", 16);
        r3.put("scoreCountWithIcon", 6);
        r3.put("split-line", 18);
        r3.put("creative-playable-bait", 0);
        r3.put("score-count-type-2", 0);
        r3.put("lottie", 28);
    }

    public jdl() {
    }

    public wc jdl() {
        return this.sh;
    }

    public String lej() {
        return this.lej;
    }

    public String nf() {
        return this.nf;
    }

    public wc no() {
        return this.jdl;
    }

    public int qam() {
        if (TextUtils.isEmpty(this.nf) == false) goto L7;
        return 0;
    L7:
        if (this.nf.equals("logo") == false) goto L16;
        String r3 = this.nf + this.lej;
        this.nf = r3;
        if (r3.contains("logoad") == false) goto L13;
        return 4;
    L13:
        if (this.nf.contains("logounion") == false) goto L16;
        return 5;
    L16:
        Map<String, Integer> r4 = qam;
        if (r4.get(this.nf) != null) goto L19;
        return -1;
    L19:
        return r4.get(this.nf).intValue();
    }

    public String sh() {
        return this.wc;
    }

    public String toString() {
        return "DynamicLayoutBrick{type='" + this.nf + "', data='" + this.lej + "', value=" + this.sh + ", themeValue=" + this.jdl + ", dataExtraInfo='" + this.wc + "'}";
    }

    public int wc() {
        return this.sh.bak();
    }

    public void lej(String r3) {
        this.wc = r3;
    }

    public void nf(String r3) {
        this.lej = r3;
    }

    public void nf(wc r3) {
        this.jdl = r3;
    }

    public void qam(String r3) {
        this.nf = r3;
    }

    public void qam(wc r3) {
        this.sh = r3;
    }
}
