package com.apm.insight.l;

import java.net.BindException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.SSLException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f24158a = null;

    static {
        HashSet r3 = new HashSet();
        f24158a = r3;
        r3.add("HeapTaskDaemon");
        r3.add("ThreadPlus");
        r3.add("ApiDispatcher");
        r3.add("ApiLocalDispatcher");
        r3.add("AsyncLoader");
        r3.add("AsyncTask");
        r3.add("Binder");
        r3.add("PackageProcessor");
        r3.add("SettingsObserver");
        r3.add("WifiManager");
        r3.add("JavaBridge");
        r3.add("Compiler");
        r3.add("Signal Catcher");
        r3.add("GC");
        r3.add("ReferenceQueueDaemon");
        r3.add("FinalizerDaemon");
        r3.add("FinalizerWatchdogDaemon");
        r3.add("CookieSyncManager");
        r3.add("RefQueueWorker");
        r3.add("CleanupReference");
        r3.add("VideoManager");
        r3.add("DBHelper-AsyncOp");
        r3.add("InstalledAppTracker2");
        r3.add("AppData-AsyncOp");
        r3.add("IdleConnectionMonitor");
        r3.add("LogReaper");
        r3.add("ActionReaper");
        r3.add("Okio Watchdog");
        r3.add("CheckWaitingQueue");
        r3.add("NPTH-CrashTimer");
        r3.add("NPTH-JavaCallback");
        r3.add("NPTH-LocalParser");
        r3.add("ANR_FILE_MODIFY");
    }

    public static Set<String> a() {
        return f24158a;
    }

    public static boolean a(Throwable r3) {
        if (r3 != null) goto L6;
        return true;
    L6:
        if ((r3 instanceof ConnectTimeoutException) == false) goto L9;
        return true;
    L9:
        if ((r3 instanceof SocketTimeoutException) == false) goto L12;
        return true;
    L12:
        if ((r3 instanceof BindException) == false) goto L15;
        return true;
    L15:
        if ((r3 instanceof ConnectException) == false) goto L18;
        return true;
    L18:
        if ((r3 instanceof NoRouteToHostException) == false) goto L21;
        return true;
    L21:
        if ((r3 instanceof PortUnreachableException) == false) goto L24;
        return true;
    L24:
        if ((r3 instanceof SocketException) == false) goto L27;
        return true;
    L27:
        if ((r3 instanceof UnknownHostException) == false) goto L30;
        return true;
    L30:
        if ((r3 instanceof ProtocolException) == false) goto L33;
        return true;
    L33:
        if ((r3 instanceof SSLException) == false) goto L35;
        return true;
    L35:
        return false;
    }
}
