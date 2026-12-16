package com.iab.omid.library.vungle.walking.async;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f extends a {
    public f(b.InterfaceC0218b r3, HashSet<String> r4, JSONObject r5, long r6) {
        super(r3, r4, r5, r6);
    }

    private void b(String r5) {
        com.iab.omid.library.vungle.internal.c r3 = com.iab.omid.library.vungle.internal.c.c();
        if (r3 == null) goto L10;
        Iterator<com.iab.omid.library.vungle.adsession.a> r4 = r3.b().iterator();
    L6:
        if (r4.hasNext() == false) goto L16;
        com.iab.omid.library.vungle.adsession.a r6 = r4.next();
        if (this.f46165c.contains(r6.c()) == false) goto L6;
        r6.d().b(r5, this.f46167e);
        goto L6
    L16:
        return;
    }

    public String a(Object... r3) {
        if (com.iab.omid.library.vungle.utils.c.h(this.f46166d, this.f46169b.a()) == false) goto L6;
        return null;
    L6:
        this.f46169b.a(this.f46166d);
        return this.f46166d.toString();
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ String doInBackground(Object[] r3) {
        return a(r3);
    }

    @Override // com.iab.omid.library.vungle.walking.async.b, android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(String r3) {
        a(r3);
    }

    @Override // com.iab.omid.library.vungle.walking.async.b
    public void a(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        b(r3);
    L5:
        super.a(r3);
    }
}
