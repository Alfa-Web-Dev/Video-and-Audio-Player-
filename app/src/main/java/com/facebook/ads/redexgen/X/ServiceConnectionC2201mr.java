package com.facebook.ads.redexgen.X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ServiceConnectionC2201mr implements ServiceConnection {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C2202ms A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_SSL_BAD_RECORD_MAC_ALERT);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{4, 22, 35, 39, 26, 20, 22, -47, 20, 32, 31, 31, 22, 20, 37, 22, 21, -23, -5, 8, 12, -1, -7, -5, -74, -6, -1, 9, -7, 5, 4, 4, -5, -7, 10, -5, -6};
    }

    static {
        A02 = new String[]{"gCE7yAWhZ11POJo", "8eM0H3liKB3nGBy13JLbaheObXzockOS", "SrGYKC1xYV5SoIQD7ZF53usJTscK0ftd", "oLip1OJDGHIgZvy2QUOX9qyG369fMg", "6uZfg75M38niEnOd8qY5oGvuLo0AhuLi", "uWwQwstOxxQOEnZtY9gGQbDlT6RzLRhG", "9XdBRAedcNLeI9uVxDe6AZ6PBdWknMtH", "4BOwR4x4EiTbHLOE844U0c6wT73UImO8"};
        A01();
    }

    public ServiceConnectionC2201mr(C2202ms r3) {
        this.A00 = r3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r6, IBinder r7) {
        C2202ms.A09(this.A00, AbstractC2128lf.A1r, new C2129lg(A00(0, 17, 51)));
        C2202ms.A0B(this.A00, true);
        C2202ms.A03(this.A00, new Messenger(r7));
        Message r3 = Message.obtain(null, 1);
        r3.setData(C2202ms.A01(this.A00));
        C2202ms.A02(this.A00).send(r3);     // Catch: RemoteException -> L4
    L6:
        C2202ms.A04(this.A00).unbindService(this);
        String[] r4 = A02;
        String r5 = r4[3];
        String r8 = r4[0];
        if (r5.length() == r8.length()) goto L11;
        String[] r9 = A02;
        r9[5] = "6rYpepdvoTPI6QzkC6GFRKhQTPWG03vn";
        r9[2] = "LXAj3j5RTtl8LiKDcCRVk7kWTLRj4LCr";
        return;
    L11:
        throw new RuntimeException();
    L4:
        e = move-exception;
        C2202ms.A0A(this.A00, AbstractC2128lf.A1q, new C2129lg(e));
        goto L6
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r6) {
        C2202ms.A09(this.A00, AbstractC2128lf.A1s, new C2129lg(A00(17, 20, 24)));
        C2202ms.A04(this.A00).unbindService(this);     // Catch: IllegalArgumentException -> L6
    L4:
        C2202ms.A03(this.A00, null);
        C2202ms.A0B(this.A00, false);
    }
}
