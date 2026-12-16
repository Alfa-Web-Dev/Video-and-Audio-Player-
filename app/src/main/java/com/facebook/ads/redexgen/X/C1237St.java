package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import android.os.SystemClock;
import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import es.dmoral.toasty.BuildConfig;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.St, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1237St {
    public static byte[] A03;
    public static String[] A04;
    public boolean A00;
    public final ConcurrentLinkedQueue<C1235Sr> A01;
    public final /* synthetic */ C1238Su A02;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 99);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A03 = new byte[]{-15, 36, 15, 17, 28, 32, 21, 27, 26, -52, 35, 20, 17, 26, -52, 32, 30, 37, 21, 26, 19, -52, 32, 27, -52, 21, 26, 31, 32, 13, 26, 32, 21, 13, 32, 17, -52, -47, 31, -26, -52, -47, 31, 38, 62, 61, 66, 58, 28, 72, 61, 62, 60, 41, 72, 72, 69, 40, 73, 77, 66, 70, 66, 83, 62, 61, 56, 69, 69, 66, 69, 0, 74, 59, 60, 63, 56, 0, 69, 56, 63, 56, 52, 70, 56, 0, 54, 66, 55, 56, 54, 0, 57, 69, 66, 64, 0, 70, 56, 71, 0, 57, 60, 65, 52, 63, 63, 76, 13, -13, -8, 70, 32, 45, 45, 42, 45, -24, 50, 35, 36, 39, 32, -24, 45, 32, 39, 32, 28, 46, 32, -24, 30, 42, 31, 32, 30, -24, 33, 45, 42, 40, -24, 46, 32, 47, -11, -37, -32, 46, 18, 37, 28, 29, 25, 14, 38, 18, 31, -33, -37, 14, 35, -34, -37, 32, 31, 16, -37, -15, 14, 35, -34, 17, -6, 18, 17, 22, 14, -16, 28, 17, 18, 16, -18, 17, 14, 29, 33, 18, 31};
    }

    static {
        A04 = new String[]{"GkcL9EPdEqn0A7PhJoI9bsH6AxvNOL5u", "KxLGmNj9tBxVzMOmsgtqIqkFwkedOK4g", "B55E1oGbrrzu1K7f7VrmSaJJuupeT3cI", "sJPWMepLD2r1nI", "wtcLGgQj4FXEjs2QwwDmyBbbBNjJkZ", "WeZkHqAtZ530WLIFPfcgOozgAqJ", "33UI6N3aU6fupkPFkce4mnEh7TXGWjHZ", "TngqUuh2ENkAcZsSEqObL56HjOXg0tNH"};
        A05();
    }

    public C1237St(C1238Su r3) {
        this.A02 = r3;
        this.A00 = false;
        this.A01 = new ConcurrentLinkedQueue();
    }

    public static /* synthetic */ InterfaceC1231Sn A00(C1237St r3, boolean r4, XK r5, XR r6, String r7) throws C1342Xb {
        return r3.A02(r4, r5, r6, r7);
    }

    public static /* synthetic */ InterfaceC1231Sn A01(C1237St r3, boolean r4, String r5) throws Exception {
        return r3.A03(r4, r5);
    }

    private InterfaceC1231Sn A02(boolean r5, XK r6, XR r7, String r8) throws C1342Xb {
        if (C1238Su.A0D(this.A02, r5, r6) == true) goto L5;
    L32:
        XS r3 = C1238Su.A04(this.A02).A05(r5, r8, r7);     // Catch: Exception -> L27
        InterfaceC1231Sn r4 = A03(r5, r8);     // Catch: Exception -> L27
        C1238Su.A04(this.A02).A06(r3, r4.hashCode());     // Catch: Exception -> L27
        return r4;
    L27:
        e = move-exception;
        throw new C1342Xb(r8, e);
    L5:
        if (C1238Su.A0H(r8, r6) == false) goto L32;
        Map<String, Set<InterfaceC1231Sn>> r9 = this.A02.A04;
        monitor-enter(r9);
        Set<InterfaceC1231Sn> r10 = this.A02.A04.get(r8);     // Catch: Throwable -> L22
        monitor-exit(r9);     // Catch: Throwable -> L22
        if (r10 == null) goto L32;
        monitor-enter(r10);
    L19:
        th = move-exception;
        throw th;
    L13:
        if (r10.isEmpty() == true) goto L17;
        this.A02.A00--;     // Catch: Throwable -> L19
        Iterator<InterfaceC1231Sn> r11 = r10.iterator();     // Catch: Throwable -> L19
        InterfaceC1231Sn ret = r11.next();     // Catch: Throwable -> L19
        r11.remove();     // Catch: Throwable -> L19
        C1238Su.A04(this.A02).A0A(r5, r8, r7, ret.hashCode());     // Catch: Throwable -> L19
        monitor-exit(r10);     // Catch: Throwable -> L19
        return ret;
    L17:
        monitor-exit(r10);     // Catch: Throwable -> L19
    L22:
        th = move-exception;
        throw th;
    }

    private InterfaceC1231Sn A03(boolean r6, String r7) throws Exception {
        String r4 = A04(BuildConfig.VERSION_CODE, 41, 74);
        if (r6 == false) goto L16;
        if (C1238Su.A0F(r7) == false) goto L16;
        return (InterfaceC1231Sn) Class.forName(r4).getConstructor(new Class[0]).newInstance(new Object[0]);
    L9:
        e = move-exception;
        String r5 = String.format(A04(0, 43, 73), new Object[]{r4, e.getMessage()});
        if (A04[7].charAt(0) != 'T') goto L13;
        A04[1] = "88UhswHBE5yWXNxnehnu2gljXz9gtbeq";
        Log.w(A04(43, 23, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), r5);
        goto L16
    L13:
        throw new RuntimeException();
    L16:
        return new C1217Rz(MediaCodec.createByCodecName(r7));
    }

    public static /* synthetic */ void A06(C1237St r3, boolean r4, XK r5, XR r6, String r7, InterfaceC1231Sn r8) {
        r3.A0A(r4, r5, r6, r7, r8);
    }

    private void A07(XR r10) {
        Iterator<C1235Sr> r8 = this.A01.iterator();
    L4:
        if (r8.hasNext() == false) goto L69;
        C1235Sr r4 = r8.next();
    L44:
        e = move-exception;
        Log.w(A04(43, 23, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), String.format(A04(Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 38, 88), new Object[]{e.getMessage()}));     // Catch: Throwable -> L57
    L54:
        e = move-exception;
        String r5 = A04(43, 23, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        String r3 = String.format(A04(66, 46, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), new Object[]{e.getMessage()});
    L56:
        Log.w(r5, r3);
        goto L4
    L47:
        monitor-enter(this.A01);     // Catch: Exception -> L54
        this.A01.remove(r4);     // Catch: Throwable -> L51
    L51:
        th = move-exception;
        throw th;     // Catch: Exception -> L54
    L57:
        th = move-exception;
    L66:
        e = move-exception;
        Log.w(A04(43, 23, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), String.format(A04(66, 46, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), new Object[]{e.getMessage()}));
    L68:
        throw th;
    L59:
        monitor-enter(this.A01);     // Catch: Exception -> L66
        this.A01.remove(r4);     // Catch: Throwable -> L63
    L63:
        th = move-exception;
        throw th;     // Catch: Exception -> L66
    L7:
        if (r4.A05 == true) goto L75;
        A08(r4.A01, r10, Boolean.valueOf(r4.A04), r4.A00);     // Catch: Exception -> L44 Throwable -> L57
    L84:
        ConcurrentLinkedQueue<C1235Sr> r6 = this.A01;     // Catch: Exception -> L42
        monitor-enter(r6);     // Catch: Exception -> L42
        this.A01.remove(r4);     // Catch: Throwable -> L39
        monitor-exit(r6);     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;     // Catch: Exception -> L42
    L42:
        e = move-exception;
        r5 = A04(43, 23, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        r3 = String.format(A04(66, 46, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), new Object[]{e.getMessage()});
        goto L56
    L75:
        C1238Su.A00(this.A02, SystemClock.elapsedRealtime());     // Catch: IllegalStateException -> L11 Throwable -> L30
        r4.A00.reset();     // Catch: IllegalStateException -> L11 Throwable -> L30
        C1238Su r7 = this.A02;     // Catch: Exception -> L44 Throwable -> L57
    L13:
        C1238Su.A00(r7, -1);     // Catch: Exception -> L44 Throwable -> L57
        if (r4.A03 == false) goto L84;
        Map<String, Set<InterfaceC1231Sn>> r9 = this.A02.A04;     // Catch: Exception -> L44 Throwable -> L57
        monitor-enter(r9);     // Catch: Exception -> L44 Throwable -> L57
        Set<InterfaceC1231Sn> r11 = this.A02.A04.get(r4.A02);     // Catch: Throwable -> L27
        monitor-exit(r9);     // Catch: Throwable -> L27
        if (r11 == null) goto L84;
        monitor-enter(r11);     // Catch: Exception -> L44 Throwable -> L57
        r11.add(r4.A00);     // Catch: Throwable -> L24
        this.A02.A00++;     // Catch: Throwable -> L24
        monitor-exit(r11);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;     // Catch: Exception -> L44 Throwable -> L57
    L27:
        th = move-exception;
        throw th;     // Catch: Exception -> L44 Throwable -> L57
    L30:
        th = move-exception;
        C1238Su.A00(this.A02, -1);     // Catch: Exception -> L44 Throwable -> L57
        throw th;     // Catch: Exception -> L44 Throwable -> L57
    L11:
        A09(r4.A02, r4.A00);     // Catch: Throwable -> L30
        r7 = this.A02;     // Catch: Exception -> L44 Throwable -> L57
        goto L13
    }

    private void A08(XK r4, XR r5, Boolean r6, InterfaceC1231Sn r7) {
    L11:
        th = move-exception;
        C1238Su.A04(this.A02).A08(r5, r7.hashCode());
        r7.AIq();
        C1238Su.A04(this.A02).A07(r5, r7.hashCode());
        throw th;
    L3:
        if (r4.A0Y == true) goto L5;
    L8:
        r7.stop();     // Catch: Throwable -> L11
    L9:
        C1238Su.A04(this.A02).A08(r5, r7.hashCode());
        r7.AIq();
        C1238Su.A04(this.A02).A07(r5, r7.hashCode());
        return;
    L5:
        if (r6.booleanValue() == true) goto L9;
        if (r4.A0X == true) goto L9;
        goto L8
    }

    private void A09(String r4, InterfaceC1231Sn r5) {
        Map<String, Set<InterfaceC1231Sn>> r3 = this.A02.A04;
        monitor-enter(r3);
        Set<InterfaceC1231Sn> r6 = this.A02.A04.get(r4);     // Catch: Throwable -> L17
        monitor-exit(r3);     // Catch: Throwable -> L17
        if (r6 == null) goto L16;
        monitor-enter(r6);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (r6.remove(r5) == false) goto L11;
        this.A02.A00--;     // Catch: Throwable -> L13
    L11:
        monitor-exit(r6);     // Catch: Throwable -> L13
        return;
    L16:
        return;
    L17:
        th = move-exception;
        throw th;
    }

    private void A0A(boolean r24, XK r25, final XR r26, String r27, InterfaceC1231Sn r28) {
        boolean r12 = false;
        if (C1238Su.A0D(this.A02, r24, r25) == false) goto L88;
        if (C1238Su.A0H(r27, r25) == false) goto L88;
        if (r25.A0P == true) goto L9;
    L11:
        boolean r3 = true;
        Set<InterfaceC1231Sn> r8 = null;
        if (this.A02.A00 >= r25.A07) goto L40;
        Map<String, Set<InterfaceC1231Sn>> r4 = this.A02.A04;
        monitor-enter(r4);
        r8 = this.A02.A04.get(r27);     // Catch: Throwable -> L37
        if (r8 != null) goto L18;
        r8 = C1238Su.A07(this.A02);     // Catch: Throwable -> L37
        this.A02.A04.put(r27, r8);     // Catch: Throwable -> L37
    L18:
        monitor-exit(r4);     // Catch: Throwable -> L37
        monitor-enter(r8);
    L34:
        th = move-exception;
        throw th;
    L21:
        if (r8.contains(r28) == false) goto L23;
        r3 = false;
    L32:
        monitor-exit(r8);     // Catch: Throwable -> L34
        goto L40
    L23:
        if (r24 == true) goto L25;
    L26:
        if (r24 == true) goto L32;
        if (r25.A0R == false) goto L32;
    L30:
        if (r8.size() >= r25.A06) goto L32;
        r12 = true;
        r3 = false;
        goto L32
    L25:
        if (r25.A0T == true) goto L30;
    L37:
        th = move-exception;
        throw th;
    L40:
        if (r3 == true) goto L88;
        long r5 = -1;
    L73:
        th = th;
    L81:
        if (r25.A0P == true) goto L83;
        C1238Su.A00(this.A02, r5);
    L83:
        throw th;
    L43:
        if (r25.A0P == false) goto L112;
        C1235Sr r7 = new C1235Sr(r28, r25, r27, r24, r12, true);     // Catch: IllegalStateException -> L72 Throwable -> L78
        ConcurrentLinkedQueue<C1235Sr> r6 = this.A01;     // Catch: IllegalStateException -> L72 Throwable -> L78
        monitor-enter(r6);     // Catch: IllegalStateException -> L72 Throwable -> L78
        this.A01.add(r7);     // Catch: Throwable -> L65
        monitor-exit(r6);     // Catch: Throwable -> L65
    L62:
        if (r25.A0P == true) goto L120;
        C1238Su.A00(this.A02, -1);
        return;
    L120:
        return;
    L65:
        th = th;
    L100:
        throw th;     // Catch: IllegalStateException -> L99 Throwable -> L76
    L69:
        th = th;
        goto L100
    L72:
        r5 = -1;
    L78:
        th = th;
        r5 = -1;
        goto L81
    L112:
        C1238Su.A00(this.A02, SystemClock.elapsedRealtime());     // Catch: Throwable -> L54 IllegalStateException -> L99
        r28.reset();     // Catch: Throwable -> L54 IllegalStateException -> L99
        if (r12 == false) goto L62;
        if (r8 == null) goto L62;
        monitor-enter(r8);     // Catch: Throwable -> L54 IllegalStateException -> L99
        r8.add(r28);     // Catch: Throwable -> L51
        this.A02.A00++;     // Catch: Throwable -> L51
        monitor-exit(r8);     // Catch: Throwable -> L51
    L51:
        th = move-exception;
        throw th;     // Catch: Throwable -> L54 IllegalStateException -> L99
    L54:
        th = th;
    L75:
        A09(r27, r28);     // Catch: Throwable -> L76
        if (r25.A0P == true) goto L88;
        C1238Su.A00(this.A02, r5);
    L76:
        th = th;
        goto L81
    L9:
        if (this.A00 == true) goto L11;
        this.A00 = true;
        Executors.newSingleThreadScheduledExecutor().scheduleAtFixedRate(new RunnableC1236Ss(this, r26), 5, Math.max(1000, r25.A08), TimeUnit.MILLISECONDS);
    L88:
        if (r25.A0P == true) goto L91;
        A08(r25, r26, Boolean.valueOf(r24), r28);
        return;
    L91:
        C1235Sr r13 = new C1235Sr(r28, r25, r27, r24, false, false);
        ConcurrentLinkedQueue<C1235Sr> r9 = this.A01;
        monitor-enter(r9);
        this.A01.add(r13);     // Catch: Throwable -> L96
        monitor-exit(r9);     // Catch: Throwable -> L96
        return;
    L96:
        th = move-exception;
        throw th;
    }

    public final /* synthetic */ void A0B(XR r3) {
        A07(r3);
    }
}
