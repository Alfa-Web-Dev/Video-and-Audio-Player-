package com.iab.omid.library.mmadbridge.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f45870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final InterfaceC0207b f45871b;

    public interface a {
        void a(b r3);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.async.b$b, reason: collision with other inner class name */
    public interface InterfaceC0207b {
        JSONObject a();

        void a(JSONObject r3);
    }

    public b(InterfaceC0207b r3) {
        this.f45871b = r3;
    }

    public void a(a r3) {
        this.f45870a = r3;
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(String r3) {
        a(r3);
    }

    protected void a(String r3) {
        a r4 = this.f45870a;
        if (r4 == null) goto L6;
        r4.a(this);
        return;
    }

    public void a(ThreadPoolExecutor r3) {
        executeOnExecutor(r3, new Object[0]);
    }
}
