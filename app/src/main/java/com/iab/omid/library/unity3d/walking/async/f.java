package com.iab.omid.library.unity3d.walking.async;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f extends a {
    public f(b.InterfaceC0211b r3, HashSet<String> r4, JSONObject r5, long r6) {
        super(r3, r4, r5, r6);
    }

    private void b(String r5) {
        com.iab.omid.library.unity3d.internal.c r3 = com.iab.omid.library.unity3d.internal.c.c();
        if (r3 == null) goto L10;
        Iterator<com.iab.omid.library.unity3d.adsession.a> r4 = r3.b().iterator();
    L6:
        if (r4.hasNext() == false) goto L16;
        com.iab.omid.library.unity3d.adsession.a r6 = r4.next();
        if (this.f45995c.contains(r6.getAdSessionId()) == false) goto L6;
        r6.getAdSessionStatePublisher().b(r5, this.f45997e);
        goto L6
    L16:
        return;
    }

    protected String a(Object... r3) {
        if (com.iab.omid.library.unity3d.utils.c.h(this.f45996d, this.f45999b.a()) == false) goto L6;
        return null;
    L6:
        this.f45999b.a(this.f45996d);
        return this.f45996d.toString();
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ String doInBackground(Object[] r3) {
        return a(r3);
    }

    @Override // com.iab.omid.library.unity3d.walking.async.b, android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(String r3) {
        a(r3);
    }

    @Override // com.iab.omid.library.unity3d.walking.async.b
    protected void a(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        b(r3);
    L5:
        super.a(r3);
    }
}
