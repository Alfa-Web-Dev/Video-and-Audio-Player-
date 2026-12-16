package com.iab.omid.library.bytedance2.walking.async;

import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class e extends a {
    public e(b.InterfaceC0198b r3, HashSet<String> r4, JSONObject r5, long r6) {
        super(r3, r4, r5, r6);
    }

    private void b(String r5) {
        com.iab.omid.library.bytedance2.internal.c r3 = com.iab.omid.library.bytedance2.internal.c.c();
        if (r3 == null) goto L10;
        Iterator<com.iab.omid.library.bytedance2.adsession.a> r4 = r3.b().iterator();
    L6:
        if (r4.hasNext() == false) goto L16;
        com.iab.omid.library.bytedance2.adsession.a r6 = r4.next();
        if (this.f45590c.contains(r6.getAdSessionId()) == false) goto L6;
        r6.getAdSessionStatePublisher().a(r5, this.f45592e);
        goto L6
    L16:
        return;
    }

    protected String a(Object... r3) {
        return this.f45591d.toString();
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ String doInBackground(Object[] r3) {
        return a(r3);
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b, android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(String r3) {
        a(r3);
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b
    protected void a(String r3) {
        b(r3);
        super.a(r3);
    }
}
