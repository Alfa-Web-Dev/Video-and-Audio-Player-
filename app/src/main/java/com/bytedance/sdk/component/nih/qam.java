package com.bytedance.sdk.component.nih;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.xb;
import com.bytedance.sdk.component.utils.xg;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends lej implements xb.qam {
    private String bb;
    private final List<Integer> cd;
    private long dvi;
    private final int jdl;
    private int jgs;
    private final int lej;
    private int mug;
    private final int nf;
    private float nih;
    private volatile float no;
    private long oe;
    InterfaceC0064qam qam;
    private volatile float qgq;
    private final Handler qi;
    private float qz;
    private boolean rmk;
    private final List<Integer> sh;
    private View.OnTouchListener vpf;
    private final Context wc;
    private float xi;
    private float xp;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.nih.qam$qam, reason: collision with other inner class name */
    public interface InterfaceC0064qam {
        void qam();

        void qam(int r3);
    }

    public qam(Context r3, int r4, int r5, List<Integer> r6, int r7) {
        this.xi = -1.0f;
        this.nih = -1.0f;
        this.qi = new xb(com.bytedance.sdk.component.utils.xi.qam().getLooper(), this);
        this.qam = new AnonymousClass1(this);
        this.jgs = -1;
        this.wc = r3;
        this.cd = new ArrayList();
        if (r4 != (-1)) goto L5;
        this.nf = xg.qam(r3);
    L6:
        this.lej = xg.qam(r3, r5);
        this.sh = r6;
        this.jdl = r7;
        return;
    L5:
        this.nf = xg.qam(r3, r4);
        goto L6
    }

    static /* synthetic */ float jdl(qam r3) {
        return r3.qgq;
    }

    static /* synthetic */ long lej(qam r3) {
        return r3.oe;
    }

    static /* synthetic */ float nf(qam r3) {
        return r3.nih;
    }

    static /* synthetic */ void no(qam r3) {
        r3.nf();
    }

    static /* synthetic */ float qam(qam r3) {
        return r3.xi;
    }

    static /* synthetic */ float sh(qam r3) {
        return r3.no;
    }

    static /* synthetic */ long wc(qam r3) {
        return r3.dvi;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View r8, MotionEvent r9) {
        int r3 = r9.getAction();
        r9.getX();
        r9.getY();
        float r4 = r9.getX();
        float r5 = r9.getY();
        this.dvi = SystemClock.elapsedRealtime();
        this.no = r4;
        this.qgq = r5;
        if (r3 != 0) goto L5;
        qam r6 = this;
        r6.xp = r4;
        r6.qz = r5;
    L15:
        View.OnTouchListener r7 = r6.vpf;
        if (r7 != null) goto L18;
        return false;
    L18:
        return r7.onTouch(r8, r9);
    L5:
        if (r3 == 1) goto L7;
        r6 = this;
        goto L15
    L7:
        r6 = this;
        if (r6.qam(r4, r5, this.xp, this.qz, this.wc) == false) goto L15;
        int r10 = qam(r6.no, r6.qgq, r6.dvi);
        boolean r11 = r6.cd.contains(Integer.valueOf(r6.mug));
        qam(r8, r9, r10, !r11);
        if (r11 == true) goto L12;
        r6.cd.add(Integer.valueOf(r6.mug));
    L12:
        if (r10 != 0) goto L15;
        r9.setAction(3);
        goto L15
    }

    static /* synthetic */ float nf(qam r3, float r4) {
        r3.nih = r4;
        return r4;
    }

    static /* synthetic */ float qam(qam r3, float r4) {
        r3.xi = r4;
        return r4;
    }

    private void nf() {
        this.xi = -1.0f;
        this.nih = -1.0f;
        this.oe = -1;
    }

    static /* synthetic */ int qam(qam r3, int r4) {
        r3.mug = r4;
        return r4;
    }

    static /* synthetic */ long qam(qam r3, long r4) {
        r3.oe = r4;
        return r4;
    }

    static /* synthetic */ boolean qam(qam r3, boolean r4) {
        r3.rmk = r4;
        return r4;
    }

    @Override // com.bytedance.sdk.component.nih.lej
    public void qam(View.OnTouchListener r3) {
        this.vpf = r3;
    }

    public InterfaceC0064qam qam() {
        return this.qam;
    }

    private void qam(View r4, MotionEvent r5, int r6, boolean r7) {
        JSONObject r3 = new JSONObject();
        if ((r4 instanceof WebView) == false) goto L5;
        WebView r8 = (WebView) r4;
    L7:
        if (r8 != null) goto L21;
        String r9 = "";
    L12:
        r3.put("arbi_current_url", r9);     // Catch: Throwable -> L9
        r3.put("click_x", r5.getX());     // Catch: Throwable -> L9
        r3.put("click_y", r5.getY());     // Catch: Throwable -> L9
        if (r6 != 0) goto L15;
        int r10 = 1;
    L16:
        r3.put("is_interceptor", r10);     // Catch: Throwable -> L9
        r3.put("is_first_click", r7 ? 1 : 0);     // Catch: Throwable -> L9
        r3.put("click_timestamp", System.currentTimeMillis());     // Catch: Throwable -> L9
        r3.put("arbi_interceptor_type", r6);     // Catch: Throwable -> L9
        r3.put("current_url_index", this.mug);     // Catch: Throwable -> L9
    L19:
        Message r11 = Message.obtain();
        r11.what = 100;
        r11.obj = r3;
        this.qi.sendMessageDelayed(r11, 200);
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "evwvnBeuaMCFZdlpgwSjIHfnPoEGsmzV", "S/wilgaveuSMQ9RWqQelJk8=", 160);
        goto L19
    L15:
        r10 = 0;
        goto L16
    L21:
        r9 = r8.getUrl();     // Catch: Throwable -> L9
        goto L12
    L5:
        r8 = null;
        goto L7
    }

    public void qam(String r3) {
        this.bb = r3;
    }

    private int qam(float r5, float r6, long r7) {
        if (this.xi != (-1.0f)) goto L11;
        if (this.nih != (-1.0f)) goto L11;
        if (this.oe != (-1)) goto L11;
        return 1;
    L11:
        if (this.sh.contains(Integer.valueOf(this.mug)) == true) goto L15;
        return 2;
    L15:
        if ((r7 - this.oe) <= this.jdl) goto L18;
        nf();
        return 3;
    L18:
        float r8 = Math.abs(r5 - this.xi);
        float r9 = Math.abs(r6 - this.nih);
        if (r8 <= (this.nf / 2.0f)) goto L21;
    L25:
        nf();
        return 4;
    L21:
        if (r9 > (this.lej / 2.0f)) goto L25;
        return 0;
    }

    @Override // com.bytedance.sdk.component.utils.xb.qam
    public void qam(Message r6) {
        int r3 = r6.what;
        Object r7 = r6.obj;
        JSONObject r4 = new JSONObject();
        if (r3 == 100) goto L5;
        return;
    L5:
        if ((r7 instanceof JSONObject) == false) goto L12;
        r4 = (JSONObject) r7;
        r4.put("is_trigger_jump", this.rmk ? 1 : 0);     // Catch: Throwable -> L9
        this.rmk = false;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "evwvnBeuaMCFZdlpgwSjIHfnPoEGsmzV", "U+8jkQ+5RNSH", 224);
    L12:
        if (com.bytedance.sdk.component.nih.qam.qam.qam().nf() == null) goto L18;
        com.bytedance.sdk.component.nih.qam.qam.qam().nf().qam(this.bb, "arbitrage_click_event", r4);
        return;
    }
}
