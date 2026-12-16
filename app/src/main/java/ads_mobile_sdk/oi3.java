package ads_mobile_sdk;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class oi3 implements re2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final re2 f11678a;

    public oi3(h84 r3) {
        this.f11678a = r3;
    }

    @Override // ads_mobile_sdk.re2
    public final JSONObject a(View r4) {
        boolean r5 = false;
        JSONObject r3 = yh2.a(0, 0, 0, 0);
        if (bh2.a() == 1) goto L5;
        int r6 = 2;
    L7:
        if (i03.a(r6) != 0) goto L15;
        r5 = true;
    L15:
        r3.put("noOutputDevice", r5);     // Catch: JSONException -> L12
        return r3;
    L12:
        e = move-exception;
        Log.e("OMIDLIB", "Error with setting output device status", e);
        return r3;
    L5:
        r6 = ij2.f7094a;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.re2
    public final void a(View r6, JSONObject r7, qe2 r8, boolean r9, boolean r10) {
        ArrayList r11 = new ArrayList();
        da r12 = da.f2641c;
        if (r12 == null) goto L21;
        Collection r13 = Collections.unmodifiableCollection(r12.f2643b);
        IdentityHashMap r3 = new IdentityHashMap((r13.size() * 2) + 3);
        Iterator r14 = r13.iterator();
    L6:
        if (r14.hasNext() == false) goto L21;
        View r4 = (View) ((ca) r14.next()).f1851c.get();
        if (r4 == null) goto L6;
        if (sj2.d(r4) == false) goto L6;
        View r5 = r4.getRootView();
        if (r5 == null) goto L6;
        if (r3.containsKey(r5) == true) goto L6;
        r3.put(r5, r5);
        float r15 = sj2.b(r5);
        int r16 = r11.size();
    L16:
        if (r16 <= 0) goto L20;
        if (sj2.b((View) r11.get(r16 - 1)) <= r15) goto L20;
        r16 = r16 - 1;
    L20:
        r11.add(r16, r5);
    L21:
        Iterator r17 = r11.iterator();
    L23:
        if (r17.hasNext() == false) goto L25;
        ((z34) r8).a((View) r17.next(), this.f11678a, r7, r10);
        goto L23
    }
}
