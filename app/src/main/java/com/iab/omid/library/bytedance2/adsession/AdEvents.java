package com.iab.omid.library.bytedance2.adsession;

import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import com.iab.omid.library.bytedance2.utils.g;

/* JADX INFO: loaded from: classes5.dex */
public final class AdEvents {
    private final a adSession;

    private AdEvents(a r3) {
        this.adSession = r3;
    }

    public static AdEvents createAdEvents(AdSession r3) {
        a r4 = (a) r3;
        g.a(r3, "AdSession is null");
        g.g(r4);
        g.b(r4);
        AdEvents r5 = new AdEvents(r4);
        r4.getAdSessionStatePublisher().a(r5);
        return r5;
    }

    public void impressionOccurred() {
        g.b(this.adSession);
        g.e(this.adSession);
        if (this.adSession.f() == true) goto L6;
        this.adSession.start();     // Catch: Exception -> L9
    L6:
        if (this.adSession.f() == false) goto L12;
        this.adSession.k();
        return;
    }

    public void loaded() {
        g.a(this.adSession);
        g.e(this.adSession);
        this.adSession.l();
    }

    public void loaded(@NonNull VastProperties r3) {
        g.a(r3, "VastProperties is null");
        g.a(this.adSession);
        g.e(this.adSession);
        this.adSession.a(r3.a());
    }
}
