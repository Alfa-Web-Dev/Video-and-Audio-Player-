package com.bytedance.sdk.openadsdk.bb.lej;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.openadsdk.gow.lej;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    public long jdl;
    public boolean lej;
    public boolean nf;
    public long no;
    public boolean qam;
    public boolean sh;
    public long wc;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.bb.lej.qam$qam, reason: collision with other inner class name */
    public interface InterfaceC0080qam {
        qam wc();
    }

    public qam() {
    }

    public qam lej(boolean r3) {
        this.nf = r3;
        return this;
    }

    public qam nf(boolean r3) {
        this.qam = r3;
        return this;
    }

    public qam qam(boolean r3) {
        this.sh = r3;
        return this;
    }

    public qam sh(boolean r3) {
        this.lej = r3;
        return this;
    }

    public qam lej(long r3) {
        this.no = r3;
        return this;
    }

    public qam nf(long r3) {
        this.wc = r3;
        return this;
    }

    public qam qam(long r3) {
        this.jdl = r3;
        return this;
    }

    public JSONObject qam() {
        JSONObject r3 = new JSONObject();
        r3.put("isCompleted", this.qam);     // Catch: Exception -> L5
        r3.put("isFromVideoDetailPage", this.nf);     // Catch: Exception -> L5
        r3.put("isFromDetailPage", this.lej);     // Catch: Exception -> L5
        r3.put(TypedValues.TransitionType.S_DURATION, this.jdl);     // Catch: Exception -> L5
        r3.put("totalPlayDuration", this.wc);     // Catch: Exception -> L5
        r3.put("currentPlayPosition", this.no);     // Catch: Exception -> L5
        r3.put("isAutoPlay", this.sh);     // Catch: Exception -> L5
        return r3;
    L5:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTbFmw4VG", "becpkAyfZsmUWNhRgBSyDFr6LLgMuGzL", "T+EHhgyyRsWK", 71);
        return r3;
    }

    public static qam qam(JSONObject r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        qam r4 = new qam();
        r4.nf(r3.optBoolean("isCompleted"));
        r4.lej(r3.optBoolean("isFromVideoDetailPage"));
        r4.sh(r3.optBoolean("isFromDetailPage"));
        r4.qam(r3.optLong(TypedValues.TransitionType.S_DURATION));
        r4.nf(r3.optLong("totalPlayDuration"));
        r4.lej(r3.optLong("currentPlayPosition"));
        r4.qam(r3.optBoolean("isAutoPlay"));
        return r4;
    }
}
