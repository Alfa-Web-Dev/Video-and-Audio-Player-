package cz.msebera.android.httpclient.conn.routing;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class BasicRouteDirector implements HttpRouteDirector {
    public BasicRouteDirector() {
    }

    protected int directStep(RouteInfo r4, RouteInfo r5) {
        if (r5.getHopCount() <= 1) goto L6;
        return -1;
    L6:
        if (r4.getTargetHost().equals(r5.getTargetHost()) == true) goto L9;
        return -1;
    L9:
        if (r4.isSecure() == r5.isSecure()) goto L12;
        return -1;
    L12:
        if (r4.getLocalAddress() != null) goto L14;
        return 0;
    L14:
        if (r4.getLocalAddress().equals(r5.getLocalAddress()) == true) goto L18;
        return -1;
    L18:
        return 0;
    }

    protected int firstStep(RouteInfo r3) {
        if (r3.getHopCount() <= 1) goto L6;
        return 2;
    L6:
        return 1;
    }

    @Override // cz.msebera.android.httpclient.conn.routing.HttpRouteDirector
    public int nextStep(RouteInfo r3, RouteInfo r4) {
        Args.notNull(r3, "Planned route");
        if (r4 == null) goto L14;
        if (r4.getHopCount() < 1) goto L14;
        if (r3.getHopCount() <= 1) goto L12;
        return proxiedStep(r3, r4);
    L12:
        return directStep(r3, r4);
    L14:
        return firstStep(r3);
    }

    protected int proxiedStep(RouteInfo r8, RouteInfo r9) {
        if (r9.getHopCount() > 1) goto L6;
        return -1;
    L6:
        if (r8.getTargetHost().equals(r9.getTargetHost()) == true) goto L8;
        return -1;
    L8:
        int r3 = r8.getHopCount();
        int r4 = r9.getHopCount();
        if (r3 >= r4) goto L11;
        return -1;
    L11:
        int r5 = 0;
    L13:
        if (r5 >= (r4 - 1)) goto L18;
        if (r8.getHopTarget(r5).equals(r9.getHopTarget(r5)) == false) goto L16;
        r5 = r5 + 1;
        goto L13
    L16:
        return -1;
    L18:
        if (r3 <= r4) goto L22;
        return 4;
    L22:
        if (r9.isTunnelled() == false) goto L26;
        if (r8.isTunnelled() == true) goto L26;
    L29:
        return -1;
    L26:
        if (r9.isLayered() == false) goto L31;
        if (r8.isLayered() == false) goto L29;
    L31:
        if (r8.isTunnelled() == false) goto L37;
        if (r9.isTunnelled() == true) goto L37;
        return 3;
    L37:
        if (r8.isLayered() == false) goto L43;
        if (r9.isLayered() == true) goto L43;
        return 5;
    L43:
        if (r8.isSecure() == r9.isSecure()) goto L45;
        return -1;
    L45:
        return 0;
    }
}
