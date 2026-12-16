package cz.msebera.android.httpclient.extras;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.Provider;
import java.security.SecureRandomSpi;

/* JADX INFO: loaded from: classes6.dex */
@TargetApi(4)
public final class PRNGFixes {
    private static final byte[] BUILD_FINGERPRINT_AND_DEVICE_SERIAL = null;
    private static final int VERSION_CODE_JELLY_BEAN = 16;
    private static final int VERSION_CODE_JELLY_BEAN_MR2 = 18;

    public static class LinuxPRNGSecureRandom extends SecureRandomSpi {
        private static final File URANDOM_FILE = null;
        private static final Object sLock = null;
        private static DataInputStream sUrandomIn;
        private static OutputStream sUrandomOut;
        private boolean mSeeded;

        static {
            URANDOM_FILE = new File("/dev/urandom");
            sLock = new Object();
        }

        public LinuxPRNGSecureRandom() {
        }

        private DataInputStream getUrandomInputStream() {
            Object r3 = sLock;
            monitor-enter(r3);
        L8:
            th = move-exception;
            throw th;
        L5:
            if (sUrandomIn == null) goto L18;
        L13:
            DataInputStream r4 = sUrandomIn;     // Catch: Throwable -> L8
            monitor-exit(r3);     // Catch: Throwable -> L8
            return r4;
        L18:
            sUrandomIn = new DataInputStream(new FileInputStream(URANDOM_FILE));     // Catch: Throwable -> L8 IOException -> L10
        L10:
            e = move-exception;
            throw new SecurityException("Failed to open " + URANDOM_FILE + " for reading", e);     // Catch: Throwable -> L8
        }

        private OutputStream getUrandomOutputStream() throws IOException {
            Object r3 = sLock;
            monitor-enter(r3);
        L7:
            th = move-exception;
            throw th;
        L5:
            if (sUrandomOut != null) goto L9;
            sUrandomOut = new FileOutputStream(URANDOM_FILE);     // Catch: Throwable -> L7
        L9:
            OutputStream r4 = sUrandomOut;     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return r4;
        }

        @Override // java.security.SecureRandomSpi
        protected byte[] engineGenerateSeed(int r3) {
            byte[] r4 = new byte[r3];
            engineNextBytes(r4);
            return r4;
        }

        @Override // java.security.SecureRandomSpi
        protected void engineNextBytes(byte[] r4) {
            if (this.mSeeded == true) goto L27;
            engineSetSeed(PRNGFixes.access$000());
        L27:
            Object r3 = sLock;     // Catch: IOException -> L16
            monitor-enter(r3);     // Catch: IOException -> L16
            DataInputStream r5 = getUrandomInputStream();     // Catch: Throwable -> L18
            monitor-exit(r3);     // Catch: Throwable -> L18
            monitor-enter(r5);     // Catch: IOException -> L16
            r5.readFully(r4);     // Catch: Throwable -> L13
            monitor-exit(r5);     // Catch: Throwable -> L13
            return;
        L13:
            th = move-exception;
            throw th;     // Catch: IOException -> L16
        L18:
            th = move-exception;
            throw th;     // Catch: IOException -> L16
        L16:
            e = move-exception;
            throw new SecurityException("Failed to read from " + URANDOM_FILE, e);
        }

        @Override // java.security.SecureRandomSpi
        protected void engineSetSeed(byte[] r4) {
            Object r3 = sLock;     // Catch: Throwable -> L10 IOException -> L15
            monitor-enter(r3);     // Catch: Throwable -> L10 IOException -> L15
            OutputStream r5 = getUrandomOutputStream();     // Catch: Throwable -> L12
            monitor-exit(r3);     // Catch: Throwable -> L12
            r5.write(r4);     // Catch: Throwable -> L10 IOException -> L15
            r5.flush();     // Catch: Throwable -> L10 IOException -> L15
            this.mSeeded = true;
            return;
        L12:
            th = move-exception;
            throw th;     // Catch: Throwable -> L10 IOException -> L15
        L15:
            Log.w(PRNGFixes.class.getSimpleName(), "Failed to mix seed into " + URANDOM_FILE);     // Catch: Throwable -> L10
            this.mSeeded = true;
            return;
        L10:
            th = move-exception;
            this.mSeeded = true;
            throw th;
        }
    }

    private static class LinuxPRNGSecureRandomProvider extends Provider {
        public LinuxPRNGSecureRandomProvider() {
            super("LinuxPRNG", 1.0d, "A Linux-specific random number provider that uses /dev/urandom");
            put("SecureRandom.SHA1PRNG", LinuxPRNGSecureRandom.class.getName());
            put("SecureRandom.SHA1PRNG ImplementedIn", ExifInterface.TAG_SOFTWARE);
        }
    }

    static {
        BUILD_FINGERPRINT_AND_DEVICE_SERIAL = getBuildFingerprintAndDeviceSerial();
    }

    private PRNGFixes() {
    }

    static /* synthetic */ byte[] access$000() {
        return generateSeed();
    }

    public static void apply() {
        applyOpenSSLFix();
        installLinuxPRNGSecureRandom();
    }

    private static void applyOpenSSLFix() throws SecurityException {
    }

    private static byte[] generateSeed() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: IOException -> L4
        DataOutputStream r4 = new DataOutputStream(r3);     // Catch: IOException -> L4
        r4.writeLong(System.currentTimeMillis());     // Catch: IOException -> L4
        r4.writeLong(System.nanoTime());     // Catch: IOException -> L4
        r4.writeInt(Process.myPid());     // Catch: IOException -> L4
        r4.writeInt(Process.myUid());     // Catch: IOException -> L4
        r4.write(BUILD_FINGERPRINT_AND_DEVICE_SERIAL);     // Catch: IOException -> L4
        r4.close();     // Catch: IOException -> L4
        return r3.toByteArray();
    L4:
        e = move-exception;
        throw new SecurityException("Failed to generate seed", e);
    }

    private static byte[] getBuildFingerprintAndDeviceSerial() {
        StringBuilder r3 = new StringBuilder();
        String r4 = Build.FINGERPRINT;
        if (r4 == null) goto L5;
        r3.append(r4);
    L5:
        String r5 = getDeviceSerialNumber();
        if (r5 == null) goto L12;
        r3.append(r5);
    L12:
        return r3.toString().getBytes("UTF-8");
    L11:
        throw new RuntimeException("UTF-8 encoding not supported");
    }

    private static String getDeviceSerialNumber() {
        return (String) Build.class.getField("SERIAL").get(null);
    L5:
        return null;
    }

    private static void installLinuxPRNGSecureRandom() throws SecurityException {
    }
}
