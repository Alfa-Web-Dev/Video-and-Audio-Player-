package com.bytedance.sdk.openadsdk.core.mug;

import com.bytedance.sdk.openadsdk.core.model.as;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    private final AtomicBoolean dvi;
    protected String jdl;
    protected com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam lej;
    protected int nf;
    private String nih;
    protected List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> no;
    private as oe;
    protected int qam;
    protected String qgq;
    protected com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf sh;
    protected List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> wc;
    protected String xi;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.mug.lej$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] qam = null;

        static {
            int[] r3 = new int[com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf.values().length];
            qam = r3;
            r3[com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf.nf.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
        L18:
            qam[com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf.qam.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L16:
            qam[com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf.lej.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
            return;
        L13:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "be8+gTG5esiVWNRYyEA=", "B+0hnA21fZk=", -1);
            return;
        L9:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "be8+gTG5esiVWNRYyEA=", "B+0hnA21fZk=", -1);
        L5:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "be8+gTG5esiVWNRYyEA=", "B+0hnA21fZk=", -1);
            goto L18
        }
    }

    public lej(int r3, int r4, com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam r5, com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf r6, String r7, List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> r8, List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> r9, String r10) {
        this.wc = new ArrayList();
        this.no = new ArrayList();
        this.dvi = new AtomicBoolean(false);
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
        this.jdl = r7;
        this.wc = r8;
        this.no = r9;
        this.qgq = r10;
        this.xi = "endcard_click";
    }

    public String jdl() {
        return this.jdl;
    }

    public String lej() {
        int r3 = AnonymousClass1.qam[this.sh.ordinal()];
        if (r3 != 1) goto L5;
        com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam r4 = this.lej;
        if (r4 != com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam.nf) goto L18;
        return "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.jdl + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
    L18:
        if (r4 == com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam.lej) goto L20;
        return null;
    L20:
        return "<script src=\"" + this.jdl + "\"></script>";
    L5:
        if (r3 == 2) goto L12;
        if (r3 == 3) goto L10;
        return null;
    L10:
        return "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.qam + "\" height=\"" + this.nf + "\" src=\"" + this.jdl + "\"></iframe>";
    L12:
        return this.jdl;
    }

    public int nf() {
        return this.nf;
    }

    public int qam() {
        return this.qam;
    }

    public String sh() {
        if (this.sh == com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf.nf) goto L5;
        return null;
    L5:
        if (this.lej == com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam.nf) goto L7;
        return null;
    L7:
        return this.jdl;
    }

    public void nf(long r9) {
        if (this.dvi.compareAndSet(false, true) == false) goto L6;
        com.bytedance.sdk.openadsdk.core.mug.nf.lej.nf(null, this.no, null, r9, this.nih, null);
        return;
    }

    public void qam(long r9) {
        com.bytedance.sdk.openadsdk.core.mug.nf.lej.qam(null, this.wc, null, r9, this.nih, new com.bytedance.sdk.openadsdk.core.mug.nf.lej.nf(this.xi, this.oe), null);
    }

    public static float qam(int r3, int r4, int r5, int r6, com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf r7, com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam r8) {
        if (r4 == 0) goto L7;
        if (r6 == 0) goto L9;
        float r9 = r3;
        float r10 = r5;
        return qam(r7, r8) / ((Math.abs((r9 / r4) - (r10 / r6)) + Math.abs((r9 - r10) / r9)) + 1.0f);
    L9:
        return 0.0f;
    L7:
        return 0.0f;
    }

    public static lej nf(JSONObject r12) {
        if (r12 != null) goto L5;
        return null;
    L5:
        int r3 = r12.optInt("width");
        int r4 = r12.optInt("height");
        String r5 = r12.optString("creativeType", com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam.qam.toString());
        String r6 = r12.optString("resourceType", com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf.qam.toString());
        String r7 = r12.optString("contentUrl");
        String r9 = r12.optString("clickThroughUri");
        JSONArray r8 = r12.optJSONArray("clickTrackers");
        JSONArray r13 = r12.optJSONArray("creativeViewTrackers");
        ArrayList r10 = new ArrayList();
        int r11 = 0;
        int r14 = 0;
    L7:
        if (r14 >= r8.length()) goto L9;
        r10.add(new com.bytedance.sdk.openadsdk.core.mug.nf.lej.qam(r8.optString(r14)).qam());
        r14 = r14 + 1;
        goto L7
    L9:
        ArrayList r15 = new ArrayList();
    L11:
        if (r11 >= r13.length()) goto L14;
        r15.add(new com.bytedance.sdk.openadsdk.core.mug.nf.lej.qam(r13.optString(r11)).qam());
        r11 = r11 + 1;
        goto L11
    L14:
        return new lej(r3, r4, com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam.valueOf(r5), com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf.valueOf(r6), r7, r10, r15, r9);
    }

    private static float qam(com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf r3, com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam r4) {
        int r5 = AnonymousClass1.qam[r3.ordinal()];
        if (r5 == 1) goto L13;
        if (r5 != 2) goto L7;
        return 1.2f;
    L7:
        if (r5 == 3) goto L9;
        return 0.0f;
    L9:
        return 1.0f;
    L13:
        if (com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam.lej.equals(r4) == false) goto L16;
        return 1.0f;
    L16:
        if (com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam.nf.equals(r4) == false) goto L19;
        return 0.8f;
    L19:
        return 0.0f;
    }

    public void qam(String r3) {
        this.nih = r3;
    }

    public void qam(as r3) {
        this.oe = r3;
    }
}
