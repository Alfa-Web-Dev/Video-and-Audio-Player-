package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class C1698ea extends BufferedOutputStream {
    public static String[] A01;
    public boolean A00;

    static {
        A01 = new String[]{"OMCUV4BNS6ZDsftWYBshJdh8sYGXPHnY", "7BRNYIkiVRf2OqQHVCiENrqgizTxeuGc", "v1UOxwJxtX0H84O4Raw", "kAW3", "cLgZ21ovzn", "cW4JMbx378o", "6JHLLS5lDXflDPvAtM4R0", "nyqhvn3a9sSdf6gJCtV5wYOBcjwo4ZU6"};
    }

    public C1698ea(OutputStream r3) {
        super(r3);
    }

    public C1698ea(OutputStream r3, int r4) {
        super(r3, r4);
    }

    public final void A00(OutputStream r3) {
        AbstractC1062Ln.A08(this.A00);
        this.out = r3;
        this.count = 0;
        this.A00 = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.A00 = true;
        Throwable th = null;
        flush();     // Catch: Throwable -> L4
    L20:
        this.out.close();     // Catch: Throwable -> L11
    L14:
        if (th == null) goto L17;
        N1.A11(th);
        throw null;
    L17:
        return;
    L11:
        thrown = move-exception;
        if (th != null) goto L14;
        th = thrown;
    L4:
        th = th;
        if (A01[2].length() == 19) goto L9;
        Throwable thrown = new RuntimeException();
        throw thrown;
    L9:
        String[] r3 = A01;
        r3[1] = "5aWJgXei9p1IcKjmW6T9B6rAnZiFf6P7";
        r3[0] = "kuv4vrsuqGW6AFu1fVIK0AHx0znQtC5F";
        goto L20
    }
}
