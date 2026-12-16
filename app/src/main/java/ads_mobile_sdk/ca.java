package ads_mobile_sdk;

import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ca extends x9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa f1849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yz0 f1850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c94 f1851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ea f1852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f1855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ha f1856h;

    public ca(z9 r3, aa r4, String r5) {
        this.f1850b = new yz0();
        this.f1853e = false;
        this.f1854f = false;
        this.f1856h = new ha();
        this.f1849a = r4;
        this.f1855g = r5;
        c();
        if (r4.a() != ba.f1029b) goto L5;
    L8:
        this.f1852d = new ha1(r4.d(), r5);
    L9:
        this.f1852d.c();
        da.a().a(this);
        this.f1852d.a(r3);
        return;
    L5:
        if (r4.a() == ba.f1030c) goto L8;
        Map r6 = r4.b();
        this.f1852d = new u52(r5, r4.c(), r6);
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.x9
    public final void a() {
        if (this.f1854f == false) goto L5;
        return;
    L5:
        this.f1856h.a();
        this.f1851c.clear();
        if (this.f1854f == true) goto L9;
        this.f1850b.f19555a.clear();
    L9:
        boolean r3 = true;
        this.f1854f = true;
        ea r4 = this.f1852d;
        zg2.f19897a.a((WebView) r4.f3564b.get(), "finishSession", new Object[]{r4.f3563a});
        da r5 = da.f2641c;
        if (r5.f2643b.size() > 0) goto L13;
        r3 = false;
    L13:
        r5.f2642a.remove(this);
        r5.f2643b.remove(this);
        if (r3 == true) goto L16;
    L22:
        this.f1852d.b();
        this.f1852d = null;
        return;
    L16:
        if (r5.f2643b.size() > 0) goto L22;
        li2 r6 = li2.a();
        r6.getClass();
        z34 r7 = z34.f19653g;
        r7.getClass();
        Handler r8 = z34.f19655i;
        if (r8 == null) goto L21;
        r8.removeCallbacks(z34.f19657k);
        z34.f19655i = null;
    L21:
        r7.f19658a.clear();
        z34.f19654h.post(new w34(r7));
        y9 r9 = y9.f18871d;
        r9.f11090a = false;
        r9.f11092c = null;
        sp0 r10 = r6.f9452d;
        r10.f14676b.getContentResolver().unregisterContentObserver(r10);
        goto L22
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.x9
    public final void b() {
        if (this.f1853e == false) goto L5;
        return;
    L5:
        if (this.f1852d == null) goto L35;
        this.f1853e = true;
        da r3 = da.f2641c;
        if (r3.f2643b.size() <= 0) goto L10;
        boolean r4 = true;
    L11:
        r3.f2643b.add(this);
        if (r4 == true) goto L17;
        li2 r5 = li2.a();
        r5.getClass();
        y9 r6 = y9.f18871d;
        r6.f11092c = r5;
        r6.f11090a = true;
        boolean r7 = r6.a();
        r6.f11091b = r7;
        r6.a(r7);
        z34.f19653g.getClass();
        if (z34.f19655i != null) goto L16;
        Handler r8 = new Handler(Looper.getMainLooper());
        z34.f19655i = r8;
        r8.post(z34.f19656j);
        z34.f19655i.postDelayed(z34.f19657k, 200);
    L16:
        sp0 r9 = r5.f9452d;
        r9.f14682h.submit(new rp0(r9));
        r9.f14676b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, r9);
    L17:
        float r10 = li2.a().f9449a;
        ea r11 = this.f1852d;
        zg2 r12 = zg2.f19897a;
        r12.a((WebView) r11.f3564b.get(), "setDeviceVolume", new Object[]{Float.valueOf(r10), r11.f3563a});
        ea r13 = this.f1852d;
        Date r14 = r.f13437f.f13439b;
        if (r14 == null) goto L20;
        Date r15 = (Date) r14.clone();
    L21:
        r13.getClass();
        if (r15 == null) goto L25;
        JSONObject r16 = new JSONObject();
        yh2.a(r16, CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(r15.getTime()));
        r12.a((WebView) r13.f3564b.get(), "setLastActivity", new Object[]{r16});
    L25:
        ea r17 = this.f1852d;
        List r18 = yo.a(pk1.f12427b.f12428a).a();
        r17.getClass();
        JSONArray r19 = ea.a(r18);     // Catch: JSONException -> L28
        JSONObject r20 = new JSONObject();     // Catch: JSONException -> L28
        yh2.a(r20, "supportedAttestationMechanisms", r19);     // Catch: JSONException -> L28
        r12.a((WebView) r17.f3564b.get(), "setSupportedAttestations", new Object[]{r20});     // Catch: JSONException -> L28
    L30:
        this.f1852d.a(this, this.f1849a);
        return;
    L28:
        e = move-exception;
        Log.e("OMIDLIB", "Error creating JSON object publishSupportedAttestationMechanisms", e);
        goto L30
    L20:
        r15 = null;
        goto L21
    L10:
        r4 = false;
        goto L11
    }

    public final void c() {
        this.f1851c = new c94(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.x9
    public final void a(View r4) {
        if (this.f1854f == false) goto L6;
        return;
    L6:
        if (((View) this.f1851c.get()) == r4) goto L30;
        this.f1856h.b(r4);
        this.f1851c = new c94(r4);
        this.f1852d.a();
        Collection r3 = Collections.unmodifiableCollection(da.f2641c.f2642a);
        if (r3 != null) goto L11;
        return;
    L11:
        if (r3.isEmpty() == true) goto L28;
        Iterator r5 = r3.iterator();
    L14:
        if (r5.hasNext() == false) goto L31;
        ca r6 = (ca) r5.next();
        if (r6 == this) goto L14;
        if (((View) r6.f1851c.get()) != r4) goto L14;
        r6.f1851c.clear();
        goto L14
    L31:
        return;
    L28:
        return;
    }
}
