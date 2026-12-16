package com.rocks.music.ytube.homepage.topplaylist;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class Connectivity {
    public Connectivity() {
    }

    public static NetworkInfo getNetworkInfo(Context r3) {
        return ((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    public static boolean isConnected(Context r3) {
        NetworkInfo r4 = getNetworkInfo(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.isConnected() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean isConnectedFast(Context r3) {
        NetworkInfo r4 = getNetworkInfo(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.isConnected() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean isConnectedMobile(Context r3) {
        NetworkInfo r4 = getNetworkInfo(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.isConnected() == true) goto L7;
        return false;
    L7:
        if (r4.getType() != 0) goto L13;
        return true;
    L13:
        return false;
    }

    public static boolean isConnectedWifi(Context r3) {
        NetworkInfo r4 = getNetworkInfo(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.isConnected() == true) goto L7;
        return false;
    L7:
        if (r4.getType() != 1) goto L12;
        return true;
    L12:
        return false;
    }

    public static boolean isConnectionFast(int r3, int r4) {
        if (r3 != 1) goto L6;
        return true;
    L6:
        if (r3 == 0) goto L8;
    L37:
        return false;
    L8:
        switch(r4) {
            case 1: goto L36;
            case 2: goto L34;
            case 3: goto L32;
            case 4: goto L30;
            case 5: goto L28;
            case 6: goto L26;
            case 7: goto L34;
            case 8: goto L24;
            case 9: goto L22;
            case 10: goto L20;
            case 11: goto L18;
            case 12: goto L16;
            case 13: goto L14;
            case 14: goto L12;
            case 15: goto L10;
            default: goto L9;
        };
    L9:
        return false;
    L10:
        Log.d("NETWORK_TYPE", "10-20 Mbps");
        return true;
    L12:
        Log.d("NETWORK_TYPE", "1-2 Mbps");
        return true;
    L14:
        Log.d("NETWORK_TYPE", "10+ Mbps");
        return true;
    L16:
        Log.d("NETWORK_TYPE", "5 Mbps");
        return true;
    L18:
        Log.d("NETWORK_TYPE", "25 kbps ");
        return false;
    L20:
        Log.d("NETWORK_TYPE", "700-1700 kbps");
        return true;
    L22:
        Log.d("NETWORK_TYPE", "1-23 Mbps");
        return true;
    L24:
        Log.d("NETWORK_TYPE", "2-14 Mbps");
        return true;
    L26:
        Log.d("NETWORK_TYPE", "600-1400 kbps");
        return true;
    L28:
        Log.d("NETWORK_TYPE", "400-1000 kbps");
        return true;
    L30:
        Log.d("NETWORK_TYPE", "14-64 kbps");
        return false;
    L32:
        Log.d("NETWORK_TYPE", "400-7000 kbps");
        return true;
    L34:
        Log.d("NETWORK_TYPE", "50-100 kbps");
        return false;
    L36:
        Log.d("NETWORK_TYPE", "100 kbps");
        goto L37
    }
}
