package ads_mobile_sdk;

import android.app.KeyguardManager;
import android.content.Context;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class si3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final si3 f14548d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f14549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14551c;

    static {
        f14548d = new si3();
    }

    public si3() {
        this.f14550b = false;
        this.f14551c = false;
    }

    public final void a() {
        Context r3 = (Context) this.f14549a.get();
        if (r3 == null) goto L10;
        KeyguardManager r4 = (KeyguardManager) r3.getSystemService("keyguard");
        if (r4 != null) goto L8;
        return;
    L8:
        boolean r5 = r4.isDeviceLocked();
        a(this.f14550b, r5);
        this.f14551c = r5;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean r8, boolean r9) {
        if (r9 == true) goto L7;
        if (r8 == true) goto L7;
        boolean r3 = false;
    L9:
        if (this.f14551c == false) goto L11;
    L14:
        boolean r4 = true;
    L15:
        if (r3 == r4) goto L32;
        Iterator r5 = Collections.unmodifiableCollection(da.f2641c.f2642a).iterator();
    L19:
        if (r5.hasNext() == false) goto L38;
        ea r6 = ((ca) r5.next()).f1852d;
        if (r9 == true) goto L25;
        if (r8 == true) goto L25;
        boolean r7 = false;
    L27:
        if (r6.f3564b.get() == 0) goto L19;
        if (r7 == false) goto L30;
        String r10 = "locked";
    L31:
        zg2.f19897a.a((WebView) r6.f3564b.get(), "setDeviceLockState", new Object[]{r10});
        goto L19
    L30:
        r10 = "unlocked";
    L25:
        r7 = true;
        goto L27
    L38:
        return;
    L32:
        return;
    L11:
        if (this.f14550b == true) goto L14;
        r4 = false;
    L7:
        r3 = true;
        goto L9
    }
}
