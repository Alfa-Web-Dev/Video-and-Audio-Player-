package androidx.core.net;

import android.net.TrafficStats;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.net.DatagramSocket;
import java.net.Socket;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public final class TrafficStatsCompat {

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static void tagDatagramSocket(DatagramSocket r3) throws SocketException {
            TrafficStats.tagDatagramSocket(r3);
        }

        static void untagDatagramSocket(DatagramSocket r3) throws SocketException {
            TrafficStats.untagDatagramSocket(r3);
        }
    }

    private TrafficStatsCompat() {
    }

    @Deprecated
    public static void clearThreadStatsTag() {
        TrafficStats.clearThreadStatsTag();
    }

    @Deprecated
    public static int getThreadStatsTag() {
        return TrafficStats.getThreadStatsTag();
    }

    @Deprecated
    public static void incrementOperationCount(int r3) {
        TrafficStats.incrementOperationCount(r3);
    }

    @Deprecated
    public static void setThreadStatsTag(int r3) {
        TrafficStats.setThreadStatsTag(r3);
    }

    public static void tagDatagramSocket(@NonNull DatagramSocket r3) throws SocketException {
        Api24Impl.tagDatagramSocket(r3);
    }

    @Deprecated
    public static void tagSocket(Socket r3) throws SocketException {
        TrafficStats.tagSocket(r3);
    }

    public static void untagDatagramSocket(@NonNull DatagramSocket r3) throws SocketException {
        Api24Impl.untagDatagramSocket(r3);
    }

    @Deprecated
    public static void untagSocket(Socket r3) throws SocketException {
        TrafficStats.untagSocket(r3);
    }

    @Deprecated
    public static void incrementOperationCount(int r3, int r4) {
        TrafficStats.incrementOperationCount(r3, r4);
    }
}
