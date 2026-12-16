package org.chromium.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.base.ApplicationStatus;

/* JADX INFO: loaded from: classes7.dex */
public class ConnectivityManagerWrapper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "ConnectivityManagerW";
    private static final AtomicBoolean sDeriveConnectionTypeFromCapabilities = null;
    private final ConnectivityManager mConnectivityManager;

    public static class NetworkState {
        private final boolean mConnected;
        private final boolean mIsMetered;
        private final boolean mIsPrivateDnsActive;
        private final String mNetworkIdentifier;
        private final String mPrivateDnsServerName;
        private final int mSubtype;
        private final int mType;

        public NetworkState(boolean r3, int r4, int r5, boolean r6, String r7, boolean r8, String r9) {
            this.mConnected = r3;
            this.mType = r4;
            this.mSubtype = r5;
            this.mIsMetered = r6;
            if (r7 != null) goto L5;
            r7 = "";
        L5:
            this.mNetworkIdentifier = r7;
            this.mIsPrivateDnsActive = r8;
            if (r9 != null) goto L8;
            r9 = "";
        L8:
            this.mPrivateDnsServerName = r9;
        }

        public int getConnectionCost() {
            if (isMetered() == false) goto L6;
            return 2;
        L6:
            return 1;
        }

        public int getConnectionSubtype() {
            if (isConnected() == true) goto L6;
            return 1;
        L6:
            int r3 = getNetworkType();
            if (r3 == 0) goto L12;
            if (r3 == 4) goto L12;
            if (r3 == 5) goto L12;
            return 0;
        L12:
            switch(getNetworkSubType()) {
                case 1: goto L40;
                case 2: goto L38;
                case 3: goto L36;
                case 4: goto L35;
                case 5: goto L33;
                case 6: goto L31;
                case 7: goto L29;
                case 8: goto L27;
                case 9: goto L25;
                case 10: goto L23;
                case 11: goto L22;
                case 12: goto L20;
                case 13: goto L18;
                case 14: goto L16;
                case 15: goto L14;
                default: goto L13;
            };
        L13:
            return 0;
        L14:
            return 17;
        L16:
            return 16;
        L18:
            return 18;
        L20:
            return 13;
        L22:
            return 4;
        L23:
            return 12;
        L25:
            return 15;
        L27:
            return 14;
        L29:
            return 6;
        L31:
            return 11;
        L33:
            return 10;
        L35:
            return 5;
        L36:
            return 9;
        L38:
            return 8;
        L40:
            return 7;
        }

        public int getConnectionType() {
            if (isConnected() == true) goto L7;
            return 6;
        L7:
            return ConnectivityManagerWrapper.convertToConnectionType(getNetworkType(), getNetworkSubType());
        }

        public String getNetworkIdentifier() {
            return this.mNetworkIdentifier;
        }

        public int getNetworkSubType() {
            return this.mSubtype;
        }

        public int getNetworkType() {
            return this.mType;
        }

        public String getPrivateDnsServerName() {
            return this.mPrivateDnsServerName;
        }

        public boolean isConnected() {
            return this.mConnected;
        }

        public boolean isMetered() {
            return this.mIsMetered;
        }

        public boolean isPrivateDnsActive() {
            return this.mIsPrivateDnsActive;
        }
    }

    static {
        sDeriveConnectionTypeFromCapabilities = new AtomicBoolean(true);
    }

    @VisibleForTesting
    public ConnectivityManagerWrapper() {
        this.mConnectivityManager = null;
    }

    @VisibleForTesting
    static int cellularSubtypeFromKbps(int r3) {
        if (r3 > 0) goto L6;
        return 13;
    L6:
        if (r3 >= 100) goto L10;
        return 1;
    L10:
        if (r3 >= 20000) goto L14;
        return 3;
    L14:
        if (r3 >= 40000) goto L16;
        return 13;
    L16:
        return 20;
    }

    static int connectivityTypeFromCapabilities(zzn r3) {
        if (r3.c(1) == false) goto L5;
    L24:
        return 1;
    L5:
        if (r3.c(5) == true) goto L24;
        if (r3.c(0) == false) goto L11;
        return 0;
    L11:
        if (r3.c(3) == false) goto L15;
        return 9;
    L15:
        if (r3.c(2) == false) goto L19;
        return 7;
    L19:
        if (r3.c(4) == false) goto L22;
        return 17;
    L22:
        return -1;
    }

    static int convertToConnectionType(int r4, int r5) {
        if (r4 == 0) goto L21;
        if (r4 == 1) goto L18;
        if (r4 == 4) goto L21;
        if (r4 == 5) goto L21;
        if (r4 != 6) goto L11;
        return 5;
    L11:
        if (r4 != 7) goto L13;
        return 7;
    L13:
        if (r4 == 9) goto L15;
        return 0;
    L15:
        return 1;
    L18:
        return 2;
    L21:
        if (r5 == 20) goto L28;
        switch(r5) {
            case 1: goto L26;
            case 2: goto L26;
            case 3: goto L25;
            case 4: goto L26;
            case 5: goto L25;
            case 6: goto L25;
            case 7: goto L26;
            case 8: goto L25;
            case 9: goto L25;
            case 10: goto L25;
            case 11: goto L26;
            case 12: goto L25;
            case 13: goto L24;
            case 14: goto L25;
            case 15: goto L25;
            default: goto L23;
        };
    L23:
        return 0;
    L24:
        return 5;
    L25:
        return 4;
    L26:
        return 3;
    L28:
        return 8;
    }

    static int getConnectionTypeFromCapabilities(zzn r3) {
        int r4 = connectivityTypeFromCapabilities(r3);
        int r5 = 0;
        if (r4 != 0) goto L6;
        r4 = 0;
        r5 = cellularSubtypeFromKbps(r3.a());
    L6:
        return convertToConnectionType(r4, r5);
    }

    @VisibleForTesting
    public static boolean getDeriveConnectionTypeFromCapabilities() {
        return sDeriveConnectionTypeFromCapabilities.get();
    }

    @RequiresApi(23)
    private NetworkState getNetworkStateFromCapabilities(Network r12) {
        if (r12 == null) goto L24;
        zzn r3 = getNetworkCapabilities(r12);
        if (r3 == null) goto L22;
        int r4 = connectivityTypeFromCapabilities(r3);
        if (r4 != 0) goto L9;
        int r6 = cellularSubtypeFromKbps(r3.a());
        int r5 = 0;
    L10:
        boolean r7 = !r3.b(11);
        DnsStatus r8 = AndroidNetworkLibrary.a(r12);
        boolean r9 = r3.b(12);
        String r10 = String.valueOf(networkToNetId(r12));
        if (r8 != null) goto L13;
    L15:
        boolean r11 = false;
    L16:
        if (r8 != null) goto L19;
        String r13 = "";
    L21:
        return new NetworkState(r9, r5, r6, r7, r10, r11, r13);
    L19:
        r13 = r8.getPrivateDnsServerName();
        goto L21
    L13:
        if (r8.getPrivateDnsActive() == false) goto L15;
        r11 = true;
        goto L16
    L9:
        r5 = r4;
        r6 = 0;
        goto L10
    L22:
        return null;
    L24:
        return null;
    }

    static long networkToNetId(Network r3) {
        return r3.getNetworkHandle();
    }

    private NetworkInfo processActiveNetworkInfo(NetworkInfo r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.isConnected() == false) goto L9;
        return r3;
    L9:
        if (r3.getDetailedState() == NetworkInfo.DetailedState.BLOCKED) goto L11;
        return null;
    L11:
        ApplicationStatus.a();
        return null;
    }

    static void setDeriveConnectionTypeFromCapabilities(boolean r3) {
        sDeriveConnectionTypeFromCapabilities.set(r3);
    }

    public static void setDeriveConnectionTypeFromCapabilitiesForTesting(boolean r3) {
        sDeriveConnectionTypeFromCapabilities.set(r3);
    }

    public Network[] getAllNetworks(Network r3) {
        return NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(this, r3);
    }

    @VisibleForTesting
    protected Network[] getAllNetworksUnfiltered() {
        Network[] r3 = this.mConnectivityManager.getAllNetworks();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return new Network[0];
    }

    int getConnectionType(Network r3) {
        NetworkInfo r4 = getNetworkInfo(r3);
        if (r4 != null) goto L5;
        return 6;
    L5:
        if (r4.isConnected() == true) goto L7;
        return 6;
    L7:
        return convertToConnectionType(r4.getType(), r4.getSubtype());
    }

    public Network getDefaultNetwork() {
        Network r3 = this.mConnectivityManager.getActiveNetwork();
        if (r3 != null) goto L29;
        NetworkInfo r4 = this.mConnectivityManager.getActiveNetworkInfo();
        if (r4 != null) goto L7;
        return null;
    L7:
        Network[] r5 = NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(this, null);
        int r6 = r5.length;
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L29;
        Network r8 = r5[r7];
        NetworkInfo r9 = getRawNetworkInfo(r8);
        if (r9 == null) goto L28;
        if (r9.getType() != r4.getType()) goto L14;
    L15:
        if (r3 != null) goto L17;
    L25:
        if (r3 == null) goto L27;
        Log.e("cn_ConnectivityManagerW", "There should not be multiple connected networks of the same type. At least as of Android Marshmallow this is not supported. If this becomes supported this assertion may trigger.");
    L27:
        r3 = r8;
        goto L28
    L17:
        if (Build.VERSION.SDK_INT < 29) goto L25;
        NetworkInfo.DetailedState r10 = r9.getDetailedState();
        NetworkInfo.DetailedState r11 = NetworkInfo.DetailedState.CONNECTING;
        if (r10 == r11) goto L28;
        NetworkInfo r12 = getRawNetworkInfo(r3);
        if (r12 == null) goto L25;
        if (r12.getDetailedState() != r11) goto L25;
        r3 = null;
        goto L25
    L14:
        if (r9.getType() == 17) goto L15;
    L28:
        r7 = r7 + 1;
    L29:
        return r3;
    }

    @VisibleForTesting
    protected zzn getNetworkCapabilities(Network r4) {
        int r3 = 0;
    L4:
        if (r3 >= 2) goto L8;
        return new zzn(this.mConnectivityManager.getNetworkCapabilities(r4));
    L7:
        r3 = r3 + 1;
        goto L4
    L8:
        return null;
    }

    NetworkInfo getNetworkInfo(Network r3) {
        NetworkInfo r4 = getRawNetworkInfo(r3);
        if (r4 != null) goto L5;
        return r4;
    L5:
        if (r4.getType() == 17) goto L7;
        return r4;
    L7:
        return this.mConnectivityManager.getActiveNetworkInfo();
    }

    NetworkState getNetworkState(zzy r13) {
        Network r3 = getDefaultNetwork();
        if (getDeriveConnectionTypeFromCapabilities() == false) goto L8;
        NetworkState r4 = getNetworkStateFromCapabilities(r3);
        if (r4 != null) goto L7;
        NetworkInfo r5 = null;
    L9:
        NetworkInfo r6 = processActiveNetworkInfo(r5);
        if (r6 != null) goto L14;
        return new NetworkState(false, -1, -1, false, null, false, "");
    L14:
        if (r3 == null) goto L28;
        zzn r14 = getNetworkCapabilities(r3);
        if (r14 != null) goto L18;
    L20:
        boolean r8 = false;
    L21:
        DnsStatus r15 = AndroidNetworkLibrary.a(r3);
        if (r15 != null) goto L26;
        return new NetworkState(true, r6.getType(), r6.getSubtype(), r8, String.valueOf(networkToNetId(r3)), false, "");
    L26:
        return new NetworkState(true, r6.getType(), r6.getSubtype(), r8, String.valueOf(networkToNetId(r3)), r15.getPrivateDnsActive(), r15.getPrivateDnsServerName());
    L18:
        if (r14.b(11) == true) goto L20;
        r8 = true;
        goto L21
    L28:
        if (r6.getType() != 1) goto L38;
        if (r6.getExtraInfo() == null) goto L36;
        if ("".equals(r6.getExtraInfo()) == true) goto L36;
        return new NetworkState(true, r6.getType(), r6.getSubtype(), false, r6.getExtraInfo(), false, "");
    L36:
        return new NetworkState(true, r6.getType(), r6.getSubtype(), false, r13.a(), false, "");
    L38:
        return new NetworkState(true, r6.getType(), r6.getSubtype(), false, null, false, "");
    L7:
        return r4;
    L8:
        r5 = getNetworkInfo(r3);
        goto L9
    }

    NetworkInfo getRawNetworkInfo(Network r3) {
        return this.mConnectivityManager.getNetworkInfo(r3);
    L4:
        return this.mConnectivityManager.getNetworkInfo(r3);
    L6:
        return null;
    }

    @RequiresApi(28)
    void registerDefaultNetworkCallback(ConnectivityManager.NetworkCallback r3, Handler r4) {
        c.a(this.mConnectivityManager, r3, r4);
    }

    void registerNetworkCallback(NetworkRequest r3, ConnectivityManager.NetworkCallback r4, Handler r5) {
        if (Build.VERSION.SDK_INT < 26) goto L14;
        org.chromium.base.zzv r6 = org.chromium.base.zzv.h();
        d.a(this.mConnectivityManager, r3, r4, r5);     // Catch: Throwable -> L8
        r6.close();
        return;
    L8:
        th = move-exception;
        r6.close();     // Catch: Throwable -> L11
    L13:
        throw th;
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    L14:
        this.mConnectivityManager.registerNetworkCallback(r3, r4);
    }

    void unregisterNetworkCallback(ConnectivityManager.NetworkCallback r3) {
        this.mConnectivityManager.unregisterNetworkCallback(r3);
    }

    @VisibleForTesting
    protected boolean vpnAccessible(Network r3) {
        Socket r4 = new Socket();
        org.chromium.base.zzv r5 = org.chromium.base.zzv.d();     // Catch: Throwable -> L7 IOException -> L17
        r3.bindSocket(r4);     // Catch: Throwable -> L9
        r5.close();     // Catch: Throwable -> L7 IOException -> L17
        boolean r6 = true;
    L24:
        r4.close();     // Catch: IOException -> L20
    L19:
        return r6;
    L9:
        th = move-exception;
        r5.close();     // Catch: Throwable -> L12
    L14:
        throw th;     // Catch: Throwable -> L7 IOException -> L17
    L12:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L7 IOException -> L17
    L17:
        r6 = false;
    L7:
        th = move-exception;
        r4.close();     // Catch: IOException -> L21
    L16:
        throw th;
    }

    public ConnectivityManagerWrapper(Context r3) {
        this.mConnectivityManager = (ConnectivityManager) r3.getSystemService("connectivity");
    }
}
