package com.iab.omid.library.mmadbridge.processor;

import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f45815a;

    public d() {
        this.f45815a = new int[2];
    }

    @TargetApi(21)
    private void b(ViewGroup r6, JSONObject r7, a.InterfaceC0204a r8, boolean r9) {
        HashMap r3 = new HashMap();
        int r4 = 0;
    L4:
        if (r4 >= r6.getChildCount()) goto L9;
        View r5 = r6.getChildAt(r4);
        ArrayList r10 = (ArrayList) r3.get(Float.valueOf(r5.getZ()));
        if (r10 != null) goto L8;
        r10 = new ArrayList();
        r3.put(Float.valueOf(r5.getZ()), r10);
    L8:
        r10.add(r5);
        r4 = r4 + 1;
        goto L4
    L9:
        ArrayList r11 = new ArrayList(r3.keySet());
        Collections.sort(r11);
        Iterator r12 = r11.iterator();
    L11:
        if (r12.hasNext() == false) goto L16;
        Iterator r13 = ((ArrayList) r3.get((Float) r12.next())).iterator();
    L14:
        if (r13.hasNext() == false) goto L11;
        r8.a((View) r13.next(), this, r7, r9);
        goto L14
    }

    @Override // com.iab.omid.library.mmadbridge.processor.a
    public JSONObject a(View r5) {
        if (r5 == null) goto L5;
        int r3 = r5.getWidth();
        int r4 = r5.getHeight();
        r5.getLocationOnScreen(this.f45815a);
        int[] r6 = this.f45815a;
        return com.iab.omid.library.mmadbridge.utils.c.a(r6[0], r6[1], r3, r4);
    L5:
        return com.iab.omid.library.mmadbridge.utils.c.a(0, 0, 0, 0);
    }

    @Override // com.iab.omid.library.mmadbridge.processor.a
    public void a(View r3, JSONObject r4, a.InterfaceC0204a r5, boolean r6, boolean r7) {
        if ((r3 instanceof ViewGroup) == true) goto L5;
        return;
    L5:
        ViewGroup r8 = (ViewGroup) r3;
        if (r6 == false) goto L9;
        b(r8, r4, r5, r7);
        return;
    L9:
        a(r8, r4, r5, r7);
    }

    private void a(ViewGroup r3, JSONObject r4, a.InterfaceC0204a r5, boolean r6) {
        int r7 = 0;
    L4:
        if (r7 >= r3.getChildCount()) goto L6;
        r5.a(r3.getChildAt(r7), this, r4, r6);
        r7 = r7 + 1;
        goto L4
    }
}
