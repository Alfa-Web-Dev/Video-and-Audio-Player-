package com.iab.omid.library.vungle.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f46168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0218b f46169b;

    public interface a {
        void a(b r3);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.vungle.walking.async.b$b, reason: collision with other inner class name */
    public interface InterfaceC0218b {
        JSONObject a();

        void a(JSONObject r3);
    }

    public b(InterfaceC0218b r3) {
        this.f46169b = r3;
    }

    public void a(a r3) {
        this.f46168a = r3;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(String r3) {
        a(r3);
    }

    public void a(String r3) {
        a r4 = this.f46168a;
        if (r4 == null) goto L6;
        r4.a(this);
        return;
    }

    public void a(ThreadPoolExecutor r3) {
        executeOnExecutor(r3, new Object[0]);
    }
}
