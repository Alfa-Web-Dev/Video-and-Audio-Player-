package ads_mobile_sdk;

import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class dt1 implements jb4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final km2 f3200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f3201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c94 f3203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f3204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final yz0 f3205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ib4 f3206g;

    public dt1(km2 r3, WebView r4, boolean r5) {
        this.f3204e = new HashMap();
        this.f3205f = new yz0();
        rj2.a();
        rj2.b(r3, "Partner is null");
        rj2.b(r4, "WebView is null");
        this.f3200a = r3;
        this.f3201b = r4;
        this.f3202c = r5;
        if (r5 == false) goto L5;
        a(r4);
    L5:
        ib4 r6 = new ib4(r4, this);
        this.f3206g = r6;
        r6.a();
    }

    @Override // ads_mobile_sdk.jb4
    public final void a(String r3, JSONObject r4) {
        String r5 = r4.getString("adSessionId");     // Catch: JSONException -> L6
        if (r3.equals("startSession") == false) goto L9;
        a(r5);     // Catch: JSONException -> L6
        return;
    L9:
        if (r3.equals("finishSession") == false) goto L17;
        x9 r6 = (x9) this.f3204e.get(r5);     // Catch: JSONException -> L6
        if (r6 == null) goto L18;
        r6.a();     // Catch: JSONException -> L6
        this.f3204e.remove(r5);     // Catch: JSONException -> L6
        return;
    L18:
        return;
    L17:
        return;
    L6:
        e = move-exception;
        Log.e("OMIDLIB", "Error parsing JS message in JavaScriptSessionService.", e);
    }

    @Override // ads_mobile_sdk.jb4
    public final void b() {
        throw new UnsupportedOperationException("The JavaScriptSessionService cannot be supported in this WebView version.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(View r3) {
        c94 r4 = this.f3203d;
        if (r4 != null) goto L5;
        View r5 = null;
    L6:
        if (r5 != r3) goto L8;
        return;
    L8:
        Iterator r6 = this.f3204e.values().iterator();
    L10:
        if (r6.hasNext() == false) goto L12;
        ((x9) r6.next()).a(r3);
        goto L10
    L12:
        this.f3203d = new c94(r3);
        return;
    L5:
        r5 = (View) r4.get();
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String r6) {
        d60 r3 = d60.f2543b;
        mc1 r4 = mc1.f10192b;
        gl2 r5 = gl2.f5675c;
        z9 r7 = z9.a(r3, r4, r5, r5, false);
        View r8 = null;
        if (this.f3202c == false) goto L5;
        aa r9 = aa.a(this.f3200a, this.f3201b, null, null);
    L6:
        ca r10 = new ca(r7, r9, r6);
        this.f3204e.put(r6, r10);
        c94 r11 = this.f3203d;
        if (r11 == null) goto L10;
        r8 = (View) r11.get();
    L10:
        r10.a(r8);
        Iterator r12 = this.f3205f.f19555a.iterator();
    L12:
        if (r12.hasNext() == false) goto L17;
        wz0 r13 = (wz0) r12.next();
        View r14 = (View) r13.f17973a.get();
        xz0 r15 = r13.f17975c;
        String r16 = r13.f17976d;
        if (r10.f1854f == true) goto L12;
        r10.f1850b.a(r14, r15, r16);
        goto L12
    L17:
        r10.b();
        return;
    L5:
        r9 = aa.b(this.f3200a, this.f3201b, null, null);
        goto L6
    }

    @Override // ads_mobile_sdk.jb4
    public final String a() {
        return "omidJsSessionService";
    }
}
