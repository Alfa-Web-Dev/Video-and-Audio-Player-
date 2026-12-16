package ads_mobile_sdk;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h84 implements re2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f6041a;

    public h84() {
        this.f6041a = new int[2];
    }

    @Override // ads_mobile_sdk.re2
    public final JSONObject a(View r5) {
        if (r5 == null) goto L5;
        int r3 = r5.getWidth();
        int r4 = r5.getHeight();
        r5.getLocationOnScreen(this.f6041a);
        int[] r6 = this.f6041a;
        return yh2.a(r6[0], r6[1], r3, r4);
    L5:
        return yh2.a(0, 0, 0, 0);
    }

    @Override // ads_mobile_sdk.re2
    public final void a(View r5, JSONObject r6, qe2 r7, boolean r8, boolean r9) {
        if ((r5 instanceof ViewGroup) == false) goto L24;
        ViewGroup r10 = (ViewGroup) r5;
        int r3 = 0;
        if (r8 == false) goto L22;
        HashMap r11 = new HashMap();
    L9:
        if (r3 >= r10.getChildCount()) goto L14;
        View r4 = r10.getChildAt(r3);
        ArrayList r12 = (ArrayList) r11.get(Float.valueOf(r4.getZ()));
        if (r12 != null) goto L13;
        r12 = new ArrayList();
        r11.put(Float.valueOf(r4.getZ()), r12);
    L13:
        r12.add(r4);
        r3 = r3 + 1;
        goto L9
    L14:
        ArrayList r13 = new ArrayList(r11.keySet());
        Collections.sort(r13);
        Iterator r14 = r13.iterator();
    L16:
        if (r14.hasNext() == false) goto L31;
        Iterator r15 = ((ArrayList) r11.get((Float) r14.next())).iterator();
    L19:
        if (r15.hasNext() == false) goto L16;
        z34 r16 = (z34) r7;
        r16.a((View) r15.next(), this, r6, r9);
        goto L19
    L31:
        return;
    L22:
        if (r3 >= r10.getChildCount()) goto L32;
        z34 r17 = (z34) r7;
        r17.a(r10.getChildAt(r3), this, r6, r9);
        r3 = r3 + 1;
        goto L22
    L32:
        return;
    }
}
