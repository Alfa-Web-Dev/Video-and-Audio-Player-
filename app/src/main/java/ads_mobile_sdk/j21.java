package ads_mobile_sdk;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.common.base.Splitter;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class j21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Splitter f7516a = null;

    static {
        Splitter r3 = Splitter.e(4000);
        Intrinsics.g(r3, "fixedLength(...)");
        f7516a = r3;
    }

    public static void a(String r4, Throwable r5) {
        Intrinsics.h(r4, NotificationCompat.CATEGORY_MESSAGE);
        if (a(6, "GoogleMobileAds") == false) goto L12;
        Iterator r6 = f7516a.l(r4).iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        String r3 = (String) r6.next();
        Log.e("GoogleMobileAds", Thread.currentThread().getName() + ": " + r3);
        goto L6
    L8:
        if (r5 == null) goto L13;
        String r7 = Log.getStackTraceString(r5);
        Intrinsics.g(r7, "getStackTraceString(...)");
        Log.e("GoogleMobileAds", r7);
        return;
    L13:
        return;
    }

    public static String b(String r3) {
        Intrinsics.h(r3, "text");
        if (r3.length() > 1000) goto L5;
        return r3;
    L5:
        return StringsKt.L1(r3, 1000) + "... [truncated]";
    }

    public static /* synthetic */ void c(String r3) {
        b(r3, null);
    }

    public static /* synthetic */ void d(String r3) {
        c(r3, null);
    }

    public static void c(String r4, Throwable r5) {
        Intrinsics.h(r4, NotificationCompat.CATEGORY_MESSAGE);
        if (a(5, "GoogleMobileAds") == false) goto L12;
        Iterator r6 = f7516a.l(r4).iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        String r3 = (String) r6.next();
        Log.w("GoogleMobileAds", Thread.currentThread().getName() + ": " + r3);
        goto L6
    L8:
        if (r5 == null) goto L13;
        String r7 = Log.getStackTraceString(r5);
        Intrinsics.g(r7, "getStackTraceString(...)");
        Log.w("GoogleMobileAds", r7);
        return;
    L13:
        return;
    }

    public static void b(String r4, Throwable r5) {
        Intrinsics.h(r4, NotificationCompat.CATEGORY_MESSAGE);
        if (a(2, "GoogleMobileAds") == false) goto L12;
        Iterator r6 = f7516a.l(r4).iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        String r3 = (String) r6.next();
        Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + r3);
        goto L6
    L8:
        if (r5 == null) goto L13;
        String r7 = Log.getStackTraceString(r5);
        Intrinsics.g(r7, "getStackTraceString(...)");
        Log.v("GoogleMobileAds", r7);
        return;
    L13:
        return;
    }

    public static /* synthetic */ void a(String r3) {
        a(r3, null);
    }

    public static void a(String r3, Throwable r4, String r5) {
        Intrinsics.h(r3, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.h(r5, ViewHierarchyConstants.TAG_KEY);
        if (a(4, r5) == false) goto L12;
        Iterator r6 = f7516a.l(r3).iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        String r7 = (String) r6.next();
        Log.i(r5, Thread.currentThread().getName() + ": " + r7);
        goto L6
    L8:
        if (r4 == null) goto L13;
        String r8 = Log.getStackTraceString(r4);
        Intrinsics.g(r8, "getStackTraceString(...)");
        Log.i(r5, r8);
        return;
    L13:
        return;
    }

    public static void b(Function0 r4) {
        Intrinsics.h(r4, NotificationCompat.CATEGORY_MESSAGE);
        if (bv.a() != cv.f2318a) goto L5;
        return;
    L5:
        if (a(2, "GoogleMobileAds") == false) goto L12;
        Iterator r5 = f7516a.l((CharSequence) r4.invoke()).iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        String r3 = (String) r5.next();
        Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + r3);
        goto L8
    L13:
        return;
    }

    public static /* synthetic */ void a(String r3, RuntimeException r4, String r5, int r6) {
        if ((r6 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = "GoogleMobileAds";
    L8:
        a(r3, r4, r5);
    }

    public static boolean a(int r3, String r4) {
        Intrinsics.h(r4, ViewHierarchyConstants.TAG_KEY);
        if (r3 < bv.f1541b) goto L5;
        return true;
    L5:
        if (Log.isLoggable(r4, r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static void a(Function0 r3) {
        Intrinsics.h(r3, NotificationCompat.CATEGORY_MESSAGE);
        b(r3);
    }

    public static Splitter a() {
        return f7516a;
    }
}
