package ads_mobile_sdk;

import android.view.View;
import android.webkit.WebView;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class y9 extends no {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y9 f18871d = null;

    static {
        f18871d = new y9();
    }

    public y9() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.no
    public final void a(boolean r6) {
        Iterator r3 = Collections.unmodifiableCollection(da.f2641c.f2642a).iterator();
    L4:
        if (r3.hasNext() == false) goto L11;
        ea r4 = ((ca) r3.next()).f1852d;
        if (r4.f3564b.get() == 0) goto L4;
        if (r6 == false) goto L9;
        String r5 = "foregrounded";
    L10:
        zg2.f19897a.a((WebView) r4.f3564b.get(), "setState", new Object[]{r5, r4.f3563a});
        goto L4
    L9:
        r5 = "backgrounded";
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.no
    public final boolean b() {
        Iterator r3 = Collections.unmodifiableCollection(da.f2641c.f2643b).iterator();
    L4:
        if (r3.hasNext() == false) goto L11;
        View r4 = (View) ((ca) r3.next()).f1851c.get();
        if (r4 == null) goto L4;
        if (r4.hasWindowFocus() == false) goto L4;
        return true;
    L11:
        return false;
    }
}
