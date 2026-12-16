package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
class BasicIdGenerator {
    private long count;
    private final String hostname;
    private final SecureRandom rnd;

    public BasicIdGenerator() {
        String r3 = InetAddress.getLocalHost().getHostName();     // Catch: UnknownHostException -> L5
    L6:
        this.hostname = r3;
        this.rnd = SecureRandom.getInstance("SHA1PRNG");     // Catch: NoSuchAlgorithmException -> L9
        return;
    L9:
        e = move-exception;
        throw new Error(e);
    L5:
        r3 = "localhost";
        goto L6
    }

    public synchronized void generate(StringBuilder r7) {
        monitor-enter(this);
        this.count++;     // Catch: Throwable -> L6
        int r3 = this.rnd.nextInt();     // Catch: Throwable -> L6
        r7.append(System.currentTimeMillis());     // Catch: Throwable -> L6
        r7.append('.');     // Catch: Throwable -> L6
        Formatter r4 = new Formatter(r7, Locale.US);     // Catch: Throwable -> L6
        r4.format("%1$016x-%2$08x", new Object[]{Long.valueOf(this.count), Integer.valueOf(r3)});     // Catch: Throwable -> L6
        r4.close();     // Catch: Throwable -> L6
        r7.append('.');     // Catch: Throwable -> L6
        r7.append(this.hostname);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public String generate() {
        StringBuilder r3 = new StringBuilder();
        generate(r3);
        return r3.toString();
    }
}
