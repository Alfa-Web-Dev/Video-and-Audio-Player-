package com.iab.omid.library.bytedance2.processor;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.utils.e;
import com.iab.omid.library.bytedance2.utils.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f45538a;

    public c(a r3) {
        this.f45538a = r3;
    }

    @NonNull
    ArrayList<View> a() {
        ArrayList<View> r3 = new ArrayList();
        com.iab.omid.library.bytedance2.internal.c r4 = com.iab.omid.library.bytedance2.internal.c.c();
        if (r4 == null) goto L21;
        Collection<com.iab.omid.library.bytedance2.adsession.a> r5 = r4.a();
        IdentityHashMap r6 = new IdentityHashMap((r5.size() * 2) + 3);
        Iterator<com.iab.omid.library.bytedance2.adsession.a> r7 = r5.iterator();
    L6:
        if (r7.hasNext() == false) goto L21;
        View r8 = r7.next().c();
        if (r8 == null) goto L6;
        if (h.e(r8) == false) goto L6;
        View r9 = r8.getRootView();
        if (r9 == null) goto L6;
        if (r6.containsKey(r9) == true) goto L6;
        r6.put(r9, r9);
        float r10 = h.c(r9);
        int r11 = r3.size();
    L16:
        if (r11 <= 0) goto L20;
        if (h.c(r3.get(r11 - 1)) <= r10) goto L20;
        r11 = r11 - 1;
    L20:
        r3.add(r11, r9);
    L21:
        return r3;
    }

    @Override // com.iab.omid.library.bytedance2.processor.a
    public JSONObject a(View r3) {
        JSONObject r4 = com.iab.omid.library.bytedance2.utils.c.a(0, 0, 0, 0);
        com.iab.omid.library.bytedance2.utils.c.a(r4, e.a());
        return r4;
    }

    @Override // com.iab.omid.library.bytedance2.processor.a
    public void a(View r3, JSONObject r4, a.InterfaceC0195a r5, boolean r6, boolean r7) {
        Iterator<View> r8 = a().iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        r5.a(r8.next(), this.f45538a, r4, r7);
        goto L4
    }
}
