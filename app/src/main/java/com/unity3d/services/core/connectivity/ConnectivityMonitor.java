package com.unity3d.services.core.connectivity;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.ClientProperties;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ConnectivityMonitor {
    private static int _connected = -1;
    private static Set<IConnectivityListener> _listeners = null;
    private static boolean _listening = false;
    private static int _networkType = -1;
    private static boolean _webappMonitoring = false;
    private static boolean _wifi = false;

    static {
    }

    public ConnectivityMonitor() {
    }

    public static void addListener(IConnectivityListener r3) {
        if (_listeners != null) goto L5;
        _listeners = Collections.newSetFromMap(new ConcurrentHashMap());
    L5:
        _listeners.add(r3);
        updateListeningStatus();
    }

    public static void connected() {
        if (_connected == 1) goto L13;
        DeviceLog.debug("Unity Ads connectivity change: connected");
        initConnectionStatus();
        Set<IConnectivityListener> r3 = _listeners;
        if (r3 == null) goto L11;
        Iterator<IConnectivityListener> r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L14;
        r4.next().onConnected();
        goto L9
    L14:
        return;
    L11:
        return;
    }

    public static void connectionStatusChanged() {
        boolean r3 = true;
        if (_connected != 1) goto L30;
        NetworkInfo r4 = ((ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.isConnected() == true) goto L10;
        return;
    L10:
        if (r4.getType() == 1) goto L25;
        r3 = false;
    L25:
        int r5 = ((TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone")).getNetworkType();     // Catch: SecurityException -> L16
    L17:
        boolean r6 = _wifi;
        if (r3 == r6) goto L20;
    L23:
        _wifi = r3;
        _networkType = r5;
        DeviceLog.debug("Unity Ads connectivity change: network change");
        return;
    L20:
        if (r5 == _networkType) goto L29;
        if (r6 == false) goto L23;
        return;
    L29:
        return;
    L16:
        DeviceLog.warning("Unity Ads was not able to get current network type due to missing permission");
        r5 = -1;
        goto L17
    }

    public static void disconnected() {
        if (_connected == 0) goto L13;
        _connected = 0;
        DeviceLog.debug("Unity Ads connectivity change: disconnected");
        Set<IConnectivityListener> r3 = _listeners;
        if (r3 == null) goto L11;
        Iterator<IConnectivityListener> r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L14;
        r4.next().onDisconnected();
        goto L9
    L14:
        return;
    L11:
        return;
    }

    private static void initConnectionStatus() {
        ConnectivityManager r3 = (ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity");
        if (r3 == null) goto L24;
        NetworkInfo r4 = r3.getActiveNetworkInfo();
        boolean r5 = false;
        if (r4 != null) goto L8;
    L19:
        _connected = 0;
        return;
    L8:
        if (r4.isConnected() == false) goto L19;
        _connected = 1;
        if (r4.getType() != 1) goto L12;
        r5 = true;
    L12:
        _wifi = r5;
        if (r5 == false) goto L21;
        return;
    L21:
        _networkType = ((TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone")).getNetworkType();     // Catch: SecurityException -> L17
        return;
    L17:
        DeviceLog.warning("Unity Ads was not able to get current network type due to missing permission");
        return;
    }

    public static void removeListener(IConnectivityListener r3) {
        Set<IConnectivityListener> r4 = _listeners;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.remove(r3);
        updateListeningStatus();
    }

    public static void setConnectionMonitoring(boolean r3) {
        _webappMonitoring = r3;
        updateListeningStatus();
    }

    private static void startListening() {
        if (_listening == false) goto L5;
        return;
    L5:
        _listening = true;
        initConnectionStatus();
        ConnectivityNetworkCallback.register();
    }

    public static void stopAll() {
        _listeners = null;
        _webappMonitoring = false;
        updateListeningStatus();
    }

    private static void stopListening() {
        if (_listening == true) goto L5;
        return;
    L5:
        _listening = false;
        ConnectivityNetworkCallback.unregister();
    }

    private static void updateListeningStatus() {
        if (_webappMonitoring == true) goto L11;
        Set<IConnectivityListener> r3 = _listeners;
        if (r3 != null) goto L7;
    L9:
        stopListening();
        return;
    L7:
        if (r3.isEmpty() == true) goto L9;
    L11:
        startListening();
    }
}
