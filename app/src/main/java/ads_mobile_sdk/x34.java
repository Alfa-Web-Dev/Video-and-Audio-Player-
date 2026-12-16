package ads_mobile_sdk;

import android.util.Log;
import android.view.View;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class x34 implements Runnable {
    public x34() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        z34 r4 = z34.f19653g;
        r4.getClass();
        r4.f19659b.clear();
        Iterator r3 = Collections.unmodifiableCollection(da.f2641c.f2643b).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((ca) r3.next()).getClass();
        goto L4
    L6:
        r4.f19663f = System.nanoTime();
        r4.f19661d.a();
        long r9 = System.nanoTime();
        oi3 r5 = r4.f19660c.f20300b;
        if (r4.f19661d.f14364f.size() <= 0) goto L25;
        Iterator r6 = r4.f19661d.f14364f.iterator();
    L10:
        if (r6.hasNext() == false) goto L25;
        String r7 = (String) r6.next();
        JSONObject r8 = r5.a(null);
        View r10 = (View) r4.f19661d.f14361c.get(r7);
        h84 r11 = r4.f19660c.f20299a;
        String r12 = (String) r4.f19661d.f14365g.get(r7);
        if (r12 == null) goto L23;
        JSONObject r13 = r11.a(r10);
        r13.put("adSessionId", r7);     // Catch: JSONException -> L16
    L43:
        r13.put("notVisibleReason", r12);     // Catch: JSONException -> L20
    L22:
        yh2.a(r8, r13);
    L20:
        e = move-exception;
        Log.e("OMIDLIB", "Error with setting not visible reason", e);
    L16:
        e = move-exception;
        ki2.a("Error with setting ad session id", e);
    L23:
        yh2.b(r8);
        HashSet r14 = new HashSet();
        r14.add(r7);
        nv3 r15 = r4.f19662e;
        r15.f11220b.a(new dh2(r15, r14, r8, r9));
    L25:
        if (r4.f19661d.f14363e.size() <= 0) goto L27;
        JSONObject r16 = r5.a(null);
        r5.a(null, r16, r4, true, false);
        yh2.b(r16);
        nv3 r17 = r4.f19662e;
        HashSet r18 = r4.f19661d.f14363e;
        r17.f11220b.a(new jj2(r17, r18, r16, r9));
    L28:
        sd r19 = r4.f19661d;
        r19.f14359a.clear();
        r19.f14360b.clear();
        r19.f14361c.clear();
        r19.f14362d.clear();
        r19.f14363e.clear();
        r19.f14364f.clear();
        r19.f14365g.clear();
        r19.f14368j = false;
        r19.f14366h.clear();
        long r20 = System.nanoTime() - r4.f19663f;
        if (r4.f19658a.size() <= 0) goto L39;
        Iterator r21 = r4.f19658a.iterator();
        if (r21.hasNext() == false) goto L39;
        if (r21.next() != null) goto L38;
        TimeUnit.NANOSECONDS.toMillis(r20);
        throw null;
    L38:
        throw new ClassCastException();
    L39:
        si3.f14548d.a();
        return;
    L27:
        nv3 r22 = r4.f19662e;
        r22.f11220b.a(new ah2(r22));
        goto L28
    }
}
