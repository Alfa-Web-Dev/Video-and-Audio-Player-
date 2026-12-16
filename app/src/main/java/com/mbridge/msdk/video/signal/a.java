package com.mbridge.msdk.video.signal;

import android.app.Activity;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.out.NativeListener;

/* JADX INFO: loaded from: classes5.dex */
public interface a extends e {

    /* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a$a, reason: collision with other inner class name */
    public interface InterfaceC0339a extends NativeListener.NativeTrackingListener {
        void a();

        void a(int r3, String r4);

        void a(boolean r3);

        void onInitSuccess();
    }

    void a(int r3);

    void a(int r3, String r4);

    void a(InterfaceC0339a r3);

    void a(String r3);

    void a(boolean r3);

    boolean a();

    int b();

    void b(int r3);

    void b(boolean r3);

    String c();

    void c(int r3);

    int d();

    void d(int r3);

    String e();

    void e(int r3);

    String f(int r3);

    void f();

    String g();

    void g(int r3);

    void h();

    int i();

    void release();

    void setActivity(Activity r3);

    void setAdEvents(AdEvents r3);

    void setAdSession(AdSession r3);

    void setRewardUnitSetting(com.mbridge.msdk.videocommon.setting.c r3);

    void setUnitId(String r3);

    void setVideoEvents(MediaEvents r3);

    void setWebViewFront(int r3);
}
