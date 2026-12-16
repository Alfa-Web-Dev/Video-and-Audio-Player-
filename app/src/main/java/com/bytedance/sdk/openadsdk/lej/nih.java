package com.bytedance.sdk.openadsdk.lej;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.as;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nih {
    public static int jdl;
    public static int lej;
    public static int nf;
    public static FilterWord qam;
    public static int sh;
    private as cd;
    private String dvi;
    private JSONObject mug;
    private String nih;
    private final Set<nf> no;
    private String oe;
    private final Set<sh> qgq;
    private int qi;
    private int rmk;
    private final Set<lej> wc;
    private final Set<qam> xi;
    private FilterWord xp;

    public interface lej {
        void qam(FilterWord r3);
    }

    public interface nf {
        void qam(int r3);
    }

    public interface qam {
        void qam(List<FilterWord> r3);
    }

    public interface sh {
        void qam(String r3);
    }

    static {
        qam = new FilterWord("", "");
        nf = 1;
        lej = 2;
        sh = 3;
        jdl = 4;
    }

    public nih() {
        this.wc = new HashSet();
        this.no = new HashSet();
        this.qgq = new HashSet();
        this.xi = new HashSet();
    }

    private void nih() {
        Iterator<lej> r3 = this.wc.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().qam(this.xp);
        goto L4
    }

    public void jdl() {
        Iterator<nf> r3 = this.no.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().qam(lej);
        goto L4
    }

    public boolean lej() {
        FilterWord r3 = this.xp;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.equals(qam) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public void nf(String r3) {
        this.dvi = r3;
    }

    public String no() {
        return this.oe;
    }

    public void qam() {
        this.wc.clear();
        this.no.clear();
        this.qgq.clear();
        this.xi.clear();
    }

    public int qgq() {
        return this.qi;
    }

    public void sh() {
        if (lej() == false) goto L5;
    L7:
        ArrayList r5 = new ArrayList();
        r5.add(this.xp);
        if (TextUtils.isEmpty(this.nih) == false) goto L10;
    L18:
        Iterator<nf> r3 = this.no.iterator();
    L20:
        if (r3.hasNext() == false) goto L22;
        r3.next().qam(nf);
        goto L20
    L22:
        qam(qam);
        lej("");
        return;
    L10:
        if (TextUtils.isEmpty(this.oe) == false) goto L13;
        com.bytedance.sdk.openadsdk.lej.nf.qam().qam(this.nih, r5, this.dvi);
        goto L18
    L13:
        if (this.mug != null) goto L17;
        as r4 = this.cd;
        if (r4 == null) goto L17;
        this.mug = r4.mug(true);
    L17:
        com.bytedance.sdk.openadsdk.lej.nf.qam().qam(this.nih, r5, this.mug, this.oe, this.dvi);
        goto L18
    L5:
        if (TextUtils.isEmpty(this.oe) == true) goto L7;
        this.xp = new FilterWord("0:00", this.oe);
        goto L7
    }

    public void wc() {
        Iterator<nf> r3 = this.no.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().qam(jdl);
        goto L4
    }

    public boolean xi() {
        if (this.qi >= this.rmk) goto L6;
        return true;
    L6:
        return false;
    }

    public void lej(String r3) {
        this.oe = r3;
        Iterator<sh> r4 = this.qgq.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().qam(this.oe);
        goto L4
    }

    public FilterWord nf() {
        return this.xp;
    }

    public void qam(String r3) {
        this.nih = r3;
    }

    public void qam(FilterWord r3) {
        this.xp = r3;
        nih();
    }

    public void qam(lej r3) {
        this.wc.add(r3);
    }

    public void qam(nf r3) {
        this.no.add(r3);
    }

    public void qam(sh r3) {
        this.qgq.add(r3);
    }

    public void qam(qam r3) {
        this.xi.add(r3);
    }

    public void qam(List<FilterWord> r3) {
        Iterator<qam> r4 = this.xi.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().qam(r3);
        goto L4
    }

    public void qam(as r3) {
        this.cd = r3;
    }

    public void qam(int r3, int r4) {
        this.qi = r3;
        this.rmk = r4;
    }
}
