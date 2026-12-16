package ads_mobile_sdk;

import java.net.URL;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public interface i21 {
    static /* synthetic */ Object a(i21 r7, URL r8, Map r9, Continuation r10, int r11) {
        if ((r11 & 4) == 0) goto L5;
        r9 = null;
    L5:
        Map r3 = r9;
        if ((r11 & 16) == 0) goto L9;
        boolean r12 = true;
    L11:
        return r7.a(r8, null, r3, false, r12, r10);
    L9:
        r12 = false;
        goto L11
    }

    static /* synthetic */ Object b(i21 r7, ua1 r8, Duration r9, boolean r10, Continuation r11, int r12) {
        if ((r12 & 2) == 0) goto L5;
        r9 = null;
    L5:
        Duration r3 = r9;
        boolean r4 = false;
        if ((r12 & 8) == 0) goto L8;
        boolean r5 = false;
    L10:
        if ((r12 & 16) == 0) goto L13;
        r4 = true;
    L13:
        return r7.a(r8, r3, null, r5, r4, r11);
    L8:
        r5 = r10;
        goto L10
    }

    Object a(ua1 r3, Duration r4, sd2 r5);

    Object a(ua1 r3, Duration r4, Map r5, boolean r6, boolean r7, Continuation r8);

    Object a(String r3, Map r4, Continuation r5);

    Object a(URL r3, uu0 r4, od4 r5);

    Object a(URL r3, Continuation r4);

    Object a(URL r3, Duration r4, Map r5, boolean r6, boolean r7, Continuation r8);

    Unit a(long r3, z8 r4);

    Unit a(boolean r3, so1 r4);

    void a(bi1 r3);

    void a(zw r3);
}
