package marabillas.loremar.lmvideodownloader;

import android.content.Intent;
import com.malmstein.fenster.activity.MyApplication;
import marabillas.loremar.lmvideodownloader.download_feature.DownloadManager;

/* JADX INFO: loaded from: classes7.dex */
public class LMvdApp extends MyApplication {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static LMvdApp f93794g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Intent f93795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OnBackPressedListener f93796f;

    public LMvdApp() {
    }

    public static LMvdApp n() {
        return f93794g;
    }

    public Intent m() {
        if (this.f93795e != null) goto L6;
        this.f93795e = new Intent(getApplicationContext(), DownloadManager.class);
    L6:
        return this.f93795e;
    }

    public OnBackPressedListener o() {
        return this.f93796f;
    }

    @Override // com.malmstein.fenster.activity.MyApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        f93794g = this;
    }

    public void p(OnBackPressedListener r3) {
        this.f93796f = r3;
    }
}
