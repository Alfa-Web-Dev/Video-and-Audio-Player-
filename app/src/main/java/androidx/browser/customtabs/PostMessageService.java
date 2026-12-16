package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.support.customtabs.IPostMessageService;

/* JADX INFO: loaded from: classes.dex */
public class PostMessageService extends Service {
    private IPostMessageService.Stub mBinder;

    public PostMessageService() {
        this.mBinder = new AnonymousClass1(this);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r3) {
        return this.mBinder;
    }
}
