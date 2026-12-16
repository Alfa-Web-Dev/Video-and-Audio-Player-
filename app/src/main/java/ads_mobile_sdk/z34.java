package ads_mobile_sdk;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class z34 implements qe2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final z34 f19653g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Handler f19654h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Handler f19655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x34 f19656j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final y34 f19657k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f19658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f19659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zy2 f19660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sd f19661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final nv3 f19662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f19663f;

    static {
        f19653g = new z34();
        f19654h = new Handler(Looper.getMainLooper());
        f19655i = null;
        f19656j = new x34();
        f19657k = new y34();
    }

    public z34() {
        this.f19658a = new ArrayList();
        this.f19659b = new ArrayList();
        this.f19661d = new sd();
        this.f19660c = new zy2();
        this.f19662e = new nv3(new xg2());
    }

    public final void a(View r11, re2 r12, JSONObject r13, boolean r14) {
        if (sj2.a(r11) != null) goto L75;
        sd r3 = this.f19661d;
        if (r3.f14362d.contains(r11) == false) goto L8;
        char r4 = 1;
    L11:
        if (r4 == 3) goto L77;
        JSONObject r6 = r12.a(r11);
        yh2.a(r13, r6);
        sd r15 = this.f19661d;
        if (r15.f14359a.size() != 0) goto L16;
        Object r16 = null;
    L20:
        boolean r5 = false;
        if (r16 != null) goto L73;
        sd r17 = this.f19661d;
        rd r7 = (rd) r17.f14360b.get(r11);
        if (r7 == null) goto L45;
        r17.f14360b.remove(r11);
    L45:
        if (r7 == null) goto L55;
        wz0 r18 = r7.f13630a;
        JSONArray r8 = new JSONArray();
        Iterator r9 = r7.f13631b.iterator();
    L48:
        if (r9.hasNext() == false) goto L69;
        r8.put((String) r9.next());
        goto L48
    L69:
        r6.put("isFriendlyObstructionFor", r8);     // Catch: JSONException -> L52
        r6.put("friendlyObstructionClass", r18.f17974b);     // Catch: JSONException -> L52
        r6.put("friendlyObstructionPurpose", r18.f17975c);     // Catch: JSONException -> L52
        r6.put("friendlyObstructionReason", r18.f17976d);     // Catch: JSONException -> L52
    L54:
        boolean r19 = true;
    L56:
        if (r14 == true) goto L60;
        if (r19 == true) goto L60;
        boolean r10 = false;
    L61:
        if (r4 != 1) goto L64;
        boolean r20 = true;
    L65:
        r12.a(r11, r6, this, r20, r10);
        return;
    L64:
        r20 = false;
    L60:
        r10 = true;
    L52:
        e = move-exception;
        Log.e("OMIDLIB", "Error with setting friendly obstruction", e);
        goto L54
    L55:
        r19 = false;
        goto L56
    L73:
        r6.put("adSessionId", r16);     // Catch: JSONException -> L24
    L26:
        sd r110 = this.f19661d;
        if (r110.f14367i.containsKey(r11) == false) goto L29;
        r110.f14367i.put(r11, Boolean.TRUE);
    L67:
        r6.put("hasWindowFocus", Boolean.valueOf(r5));     // Catch: JSONException -> L33
    L35:
        boolean r111 = this.f19661d.f14366h.contains(r16);
        Object r112 = Boolean.valueOf(r111);
        if (r111 == true) goto L71;
    L41:
        this.f19661d.f14368j = true;
        return;
    L71:
        r6.put("isPipActive", r112);     // Catch: JSONException -> L39
    L39:
        e = move-exception;
        Log.e("OMIDLIB", "Error with setting is picture-in-picture active", e);
    L33:
        e = move-exception;
        Log.e("OMIDLIB", "Error with setting has window focus", e);
        goto L35
    L29:
        r5 = true;
    L24:
        e = move-exception;
        ki2.a("Error with setting ad session id", e);
        goto L26
    L16:
        Object r21 = (String) r15.f14359a.get(r11);
        if (r21 == null) goto L19;
        r15.f14359a.remove(r11);
    L19:
        r16 = r21;
        goto L20
    L77:
        return;
    L8:
        if (r3.f14368j == false) goto L10;
        r4 = 2;
        goto L11
    L10:
        r4 = 3;
        goto L11
    }
}
