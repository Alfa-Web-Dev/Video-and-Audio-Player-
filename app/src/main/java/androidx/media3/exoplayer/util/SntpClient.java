package androidx.media3.exoplayer.util;

import android.os.SystemClock;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.upstream.Loader;
import com.google.common.base.Preconditions;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SntpClient {
    public static final String DEFAULT_NTP_HOST = "time.android.com";
    public static final int DEFAULT_TIMEOUT_MS = 1000;
    private static final int MAX_RETRY_COUNT = 10;
    private static final int NTP_LEAP_NOSYNC = 3;
    private static final int NTP_MODE_BROADCAST = 5;
    private static final int NTP_MODE_CLIENT = 3;
    private static final int NTP_MODE_SERVER = 4;
    private static final int NTP_PACKET_SIZE = 48;
    private static final int NTP_PORT = 123;
    private static final int NTP_STRATUM_DEATH = 0;
    private static final int NTP_STRATUM_MAX = 15;
    private static final int NTP_VERSION = 3;
    private static final long OFFSET_1900_TO_1970 = 2208988800L;
    private static final int ORIGINATE_TIME_OFFSET = 24;
    private static final int RECEIVE_TIME_OFFSET = 32;
    private static final int TRANSMIT_TIME_OFFSET = 40;

    @GuardedBy("valueLock")
    private static long elapsedRealtimeOffsetMs = 0;

    @GuardedBy("valueLock")
    private static boolean isInitialized = false;

    @GuardedBy("valueLock")
    private static long lastUpdateElapsedRealtime = -9223372036854775807L;
    private static final Object loaderLock = null;

    @GuardedBy("valueLock")
    private static long maxElapsedTimeUntilUpdateMs = -9223372036854775807L;

    @GuardedBy("valueLock")
    private static String ntpHost = "time.android.com";

    @GuardedBy("valueLock")
    private static int timeoutMs = 1000;
    private static final Object valueLock = null;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.util.SntpClient$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface InitializationCallback {
        void onInitializationFailed(IOException r3);

        void onInitialized();
    }

    private static final class NtpTimeCallback implements Loader.Callback<Loader.Loadable> {

        @Nullable
        private final InitializationCallback callback;

        public NtpTimeCallback(@Nullable InitializationCallback r3) {
            this.callback = r3;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public void onLoadCanceled(Loader.Loadable r3, long r4, long r5, boolean r6) {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public void onLoadCompleted(Loader.Loadable r3, long r4, long r5) {
            if (this.callback != null) goto L5;
            return;
        L5:
            if (SntpClient.isInitialized() == true) goto L8;
            this.callback.onInitializationFailed(new IOException(new ConcurrentModificationException()));
            return;
        L8:
            this.callback.onInitialized();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public Loader.LoadErrorAction onLoadError(Loader.Loadable r3, long r4, long r5, IOException r6, int r7) {
            InitializationCallback r8 = this.callback;
            if (r8 == null) goto L6;
            r8.onInitializationFailed(r6);
        L6:
            return Loader.DONT_RETRY;
        }
    }

    private static final class NtpTimeLoadable implements Loader.Loadable {
        private NtpTimeLoadable() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public void cancelLoad() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public void load() throws IOException {
            Object r3 = SntpClient.access$100();
            monitor-enter(r3);
            Object r4 = SntpClient.access$200();     // Catch: Throwable -> L11
            monitor-enter(r4);     // Catch: Throwable -> L11
        L13:
            th = move-exception;
            throw th;     // Catch: Throwable -> L11
        L7:
            if (SntpClient.access$300() == false) goto L15;
            monitor-exit(r4);     // Catch: Throwable -> L13
            monitor-exit(r3);     // Catch: Throwable -> L11
            return;
        L15:
            monitor-exit(r4);     // Catch: Throwable -> L13
            long r5 = SntpClient.access$400();     // Catch: Throwable -> L11
            Object r6 = SntpClient.access$200();     // Catch: Throwable -> L11
            monitor-enter(r6);     // Catch: Throwable -> L11
            SntpClient.access$502(SystemClock.elapsedRealtime());     // Catch: Throwable -> L22
            SntpClient.access$602(r5);     // Catch: Throwable -> L22
            SntpClient.access$302(true);     // Catch: Throwable -> L22
            monitor-exit(r6);     // Catch: Throwable -> L22
            monitor-exit(r3);     // Catch: Throwable -> L11
            return;
        L22:
            th = move-exception;
            throw th;     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            throw th;
        }

        /* synthetic */ NtpTimeLoadable(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        loaderLock = new Object();
        valueLock = new Object();
    }

    private SntpClient() {
    }

    static /* synthetic */ Object access$100() {
        return loaderLock;
    }

    static /* synthetic */ Object access$200() {
        return valueLock;
    }

    static /* synthetic */ boolean access$300() {
        return isInitialized;
    }

    static /* synthetic */ boolean access$302(boolean r3) {
        isInitialized = r3;
        return r3;
    }

    static /* synthetic */ long access$400() throws IOException {
        return loadNtpTimeOffsetMs();
    }

    static /* synthetic */ long access$502(long r3) {
        lastUpdateElapsedRealtime = r3;
        return r3;
    }

    static /* synthetic */ long access$602(long r3) {
        elapsedRealtimeOffsetMs = r3;
        return r3;
    }

    private static void checkValidServerReply(byte r3, byte r4, int r5, long r6) throws IOException {
        if (r3 == 3) goto L22;
        if (r4 != 4) goto L7;
    L11:
        if (r5 == 0) goto L20;
        if (r5 > 15) goto L20;
        if (r6 == 0) goto L18;
        return;
    L18:
        throw new IOException("SNTP: Zero transmitTime");
    L20:
        throw new IOException("SNTP: Untrusted stratum: " + r5);
    L7:
        if (r4 == 5) goto L11;
        throw new IOException("SNTP: Untrusted mode: " + r4);
    L22:
        throw new IOException("SNTP: Unsynchronized server");
    }

    public static long getElapsedRealtimeOffsetMs() {
        Object r3 = valueLock;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (isInitialized == false) goto L9;
        long r4 = elapsedRealtimeOffsetMs;     // Catch: Throwable -> L7
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L9:
        r4 = -9223372036854775807L;
        goto L10
    }

    public static long getMaxElapsedTimeUntilUpdateMs() {
        Object r3 = valueLock;
        monitor-enter(r3);
        long r4 = maxElapsedTimeUntilUpdateMs;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public static String getNtpHost() {
        Object r3 = valueLock;
        monitor-enter(r3);
        String r4 = ntpHost;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public static int getTimeoutMs() {
        Object r3 = valueLock;
        monitor-enter(r3);
        int r4 = timeoutMs;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public static void initialize(@Nullable Loader r3, @Nullable InitializationCallback r4) {
        if (isInitialized() == false) goto L7;
        if (r4 == null) goto L11;
        r4.onInitialized();
        return;
    L11:
        return;
    L7:
        if (r3 != null) goto L9;
        r3 = new Loader("SntpClient");
    L9:
        r3.startLoading(new NtpTimeLoadable(null), new NtpTimeCallback(r4), 1);
    }

    public static boolean isInitialized() {
        Object r3 = valueLock;
        monitor-enter(r3);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (lastUpdateElapsedRealtime != (-9223372036854775807L)) goto L7;
    L17:
        boolean r4 = isInitialized;     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
        return r4;
    L7:
        if (maxElapsedTimeUntilUpdateMs == (-9223372036854775807L)) goto L17;
        long r5 = SystemClock.elapsedRealtime() - lastUpdateElapsedRealtime;     // Catch: Throwable -> L13
        if (isInitialized == true) goto L11;
    L15:
        boolean r6 = false;
    L16:
        isInitialized = r6;     // Catch: Throwable -> L13
        goto L17
    L11:
        if (r5 >= maxElapsedTimeUntilUpdateMs) goto L15;
        r6 = true;
        goto L16
    }

    private static long loadNtpTimeOffsetMs() throws IOException {
        DatagramSocket r3 = new DatagramSocket();
        r3.setSoTimeout(getTimeoutMs());     // Catch: Throwable -> L10
        InetAddress[] r4 = InetAddress.getAllByName(getNtpHost());     // Catch: Throwable -> L10
        int r5 = r4.length;     // Catch: Throwable -> L10
        SocketTimeoutException r6 = null;
        int r7 = 0;
        int r8 = 0;
    L4:
        if (r7 >= r5) goto L20;
        byte[] r9 = new byte[48];     // Catch: Throwable -> L10
        DatagramPacket r10 = new DatagramPacket(r9, 48, r4[r7], 123);     // Catch: Throwable -> L10
        r9[0] = 27;     // Catch: Throwable -> L10
        long r11 = System.currentTimeMillis();     // Catch: Throwable -> L10
        long r13 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L10
        writeTimestamp(r9, 40, r11);     // Catch: Throwable -> L10
        r3.send(r10);     // Catch: Throwable -> L10
        r3.receive(new DatagramPacket(r9, 48));     // Catch: Throwable -> L10 SocketTimeoutException -> L12
    L7:
        long r12 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L10
        long r14 = r11 + (r12 - r13);     // Catch: Throwable -> L10
        byte r15 = r9[0];     // Catch: Throwable -> L10
        int r16 = r9[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Throwable -> L10
        long r17 = readTimestamp(r9, 24);     // Catch: Throwable -> L10
        long r18 = readTimestamp(r9, 32);     // Catch: Throwable -> L10
        long r19 = readTimestamp(r9, 40);     // Catch: Throwable -> L10
        checkValidServerReply((byte) ((r15 >> 6) & 3), (byte) (r15 & 7), r16, r19);     // Catch: Throwable -> L10
        long r110 = (r14 + (((r18 - r17) + (r19 - r14)) / 2)) - r12;
        r3.close();
        return r110;
    L12:
        e = move-exception;
        if (r6 != null) goto L15;
        r6 = e;
    L16:
        int r20 = r8 + 1;     // Catch: Throwable -> L10
        if (r8 >= 10) goto L20;
        r7 = r7 + 1;     // Catch: Throwable -> L10
        r8 = r20;
        goto L4
    L15:
        r6.addSuppressed(e);     // Catch: Throwable -> L10
    L20:
        throw ((SocketTimeoutException) Preconditions.t(r6));     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L23
        throw th;
    L23:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    }

    private static long read32(byte[] r5, int r6) {
        int r3 = r5[r6];
        int r4 = r5[r6 + 1];
        int r7 = r5[r6 + 2];
        int r8 = r5[r6 + 3];
        if ((r3 & 128) != 128) goto L6;
        r3 = (r3 & 127) + 128;
    L6:
        if ((r4 & 128) != 128) goto L9;
        r4 = (r4 & 127) + 128;
    L9:
        if ((r7 & 128) != 128) goto L12;
        r7 = (r7 & 127) + 128;
    L12:
        if ((r8 & 128) != 128) goto L15;
        r8 = (r8 & 127) + 128;
    L15:
        return (((((long) r3) << 24) + (((long) r4) << 16)) + (((long) r7) << 8)) + ((long) r8);
    }

    private static long readTimestamp(byte[] r5, int r6) {
        long r3 = read32(r5, r6);
        long r7 = read32(r5, r6 + 4);
        if (r3 != 0) goto L8;
        if (r7 != 0) goto L8;
        return 0;
    L8:
        return ((r3 - OFFSET_1900_TO_1970) * 1000) + ((r7 * 1000) / IjkMediaMeta.AV_CH_WIDE_RIGHT);
    }

    public static void setMaxElapsedTimeUntilUpdateMs(long r3) {
        Object r4 = valueLock;
        monitor-enter(r4);
        maxElapsedTimeUntilUpdateMs = r3;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void setNtpHost(String r3) {
        Object r4 = valueLock;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (ntpHost.equals(r3) == true) goto L9;
        ntpHost = r3;     // Catch: Throwable -> L7
        isInitialized = false;     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }

    public static void setTimeoutMs(int r3) {
        Object r4 = valueLock;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (timeoutMs == r3) goto L9;
        timeoutMs = r3;     // Catch: Throwable -> L7
        isInitialized = false;     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }

    private static void writeTimestamp(byte[] r11, int r12, long r13) {
        if (r13 != 0) goto L6;
        Arrays.fill(r11, r12, r12 + 8, (byte) 0);
        return;
    L6:
        long r3 = r13 / 1000;
        long r14 = r13 - (r3 * 1000);
        long r4 = r3 + OFFSET_1900_TO_1970;
        r11[r12] = (byte) (r4 >> 24);
        r11[r12 + 1] = (byte) (r4 >> 16);
        r11[r12 + 2] = (byte) (r4 >> 8);
        r11[r12 + 3] = (byte) r4;
        long r15 = (r14 * IjkMediaMeta.AV_CH_WIDE_RIGHT) / 1000;
        r11[r12 + 4] = (byte) (r15 >> 24);
        r11[r12 + 5] = (byte) (r15 >> 16);
        r11[r12 + 6] = (byte) (r15 >> 8);
        r11[r12 + 7] = (byte) (Math.random() * 255.0d);
    }
}
