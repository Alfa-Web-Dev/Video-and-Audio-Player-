package ads_mobile_sdk;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public abstract class wg2 extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ug2 f17676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vg2 f17677b;

    public wg2(nv3 r3) {
        this.f17677b = r3;
    }

    public final void a(ThreadPoolExecutor r3) {
        executeOnExecutor(r3, new Object[0]);
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object r3) {
        onPostExecute((String) r3);
    }

    public void onPostExecute(String r3) {
        ug2 r4 = this.f17676a;
        if (r4 == null) goto L6;
        xg2 r5 = (xg2) r4;
        r5.f18323c = null;
        r5.a();
        return;
    }
}
