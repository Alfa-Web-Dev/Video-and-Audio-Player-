package com.iab.omid.library.bytedance2.walking.async;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f extends a {
    public f(b.InterfaceC0198b r3, HashSet<String> r4, JSONObject r5, long r6) {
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
        r6.getAdSessionStatePublisher().b(r5, this.f45592e);
        goto L6
    L16:
        return;
    }

    protected String a(Object... r3) {
        if (com.iab.omid.library.bytedance2.utils.c.h(this.f45591d, this.f45594b.a()) == false) goto L6;
        return null;
    L6:
        this.f45594b.a(this.f45591d);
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
        if (TextUtils.isEmpty(r3) == true) goto L5;
        b(r3);
    L5:
        super.a(r3);
    }
}
