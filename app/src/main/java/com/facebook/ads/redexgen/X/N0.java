package com.facebook.ads.redexgen.X;

import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class N0 {
    public static byte[] A03;
    public File A00;
    public RandomAccessFile A01;
    public final InterfaceC1625dO A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 41);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{-99, -34, -16, -99, -31, -26, -16, -32, -99, -32, -34, -32, -27, -30, 101, -85, -76, -73, 101, -88, -76, -78, -75, -79, -86, -71, -82, -76, -77, 102, -65, 8, 18, -65, 2, 14, 12, 15, 11, 4, 19, 4, 3, -64, -59, 25, 20, -59, 102, -100, -89, -81, -90, -92, -89, -103, -100, 114, -112, -99, 86, -93, 79, -110, -101, -108, -112, -99, 79, -107, -104, -101, -108, -94, -49, -49, -52, -49, 125, -66, -51, -51, -62, -53, -63, 125, -64, -66, -64, -59, -62, -105, 125, -64, -66, -64, -59, -62, 125, -61, -58, -55, -62, 125, -47, -2, -2, -5, -2, -84, -17, -8, -5, -1, -11, -6, -13, -84, -14, -11, -8, -15, -84, -22, 23, 23, 20, 23, -59, 20, 21, 10, 19, 14, 19, 12, -59, -65, -20, -20, -23, -20, -102, -20, -33, -37, -34, -29, -24, -31, -102, -26, -33, -24, -31, -18, -30, -102, -23, -32, -102, -32, -29, -26, -33, -102, -106, -61, -61, -64, -61, 113, -61, -74, -65, -78, -66, -70, -65, -72, 113, -73, -70, -67, -74, 113, -20, 25, 25, 22, 25, -57, 28, 26, 16, 21, 14, -57, 13, 16, 19, 12, -57, -41, 4, 4, 1, 4, -78, 9, 4, -5, 6, -5, 0, -7, -78, -73, -10, -78, -12, 11, 6, -9, 5, -78, 6, 1, -78, -73, 5, -78, -8, 4, 1, -1, -78, -12, 7, -8, -8, -9, 4, -78, 9, -5, 6, -6, -78, 5, -5, 12, -9, -78, -73, -10, -34, 18, 23};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A07() throws C1097Mx {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (A09() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        A06();     // Catch: Throwable -> L18
        File r3 = new File(this.A00.getParentFile(), this.A00.getName().substring(0, this.A00.getName().length() - A00(48, 9, 15).length()));     // Catch: Throwable -> L18
        if (this.A00.renameTo(r3) == false) goto L17;
        this.A00 = r3;     // Catch: Throwable -> L18
        this.A01 = new RandomAccessFile(this.A00, A00(256, 1, 67));     // Catch: IOException -> L13 Throwable -> L18
        monitor-exit(this);
        return;
    L13:
        e = move-exception;
        throw new C1097Mx(A00(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 14, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE) + this.A00 + A00(0, 14, 84), e);     // Catch: Throwable -> L18
    L17:
        throw new C1097Mx(A00(WebmConstants.MkvEbmlElement.BLOCK_MORE, 20, 40) + this.A00 + A00(44, 4, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE) + r3 + A00(14, 16, 28));     // Catch: Throwable -> L18
    }

    public N0(File r7, InterfaceC1625dO r8) throws C1097Mx {
        if (r8 == null) goto L15;
        this.A02 = r8;     // Catch: IOException -> L16
        File directory = r7.getParentFile();     // Catch: IOException -> L16
        C1628dR.A06(directory);     // Catch: IOException -> L16
        boolean r5 = r7.exists();     // Catch: IOException -> L16
        if (r5 == false) goto L7;
        File r3 = r7;
    L8:
        this.A00 = r3;     // Catch: IOException -> L16
        File r4 = this.A00;     // Catch: IOException -> L16
        if (r5 == false) goto L12;
        String r6 = A00(256, 1, 67);     // Catch: IOException -> L16
    L11:
        this.A01 = new RandomAccessFile(r4, r6);     // Catch: IOException -> L16
        return;
    L12:
        r6 = A00(257, 2, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);     // Catch: IOException -> L16
        goto L11
    L7:
        r3 = new File(r7.getParentFile(), r7.getName() + A00(48, 9, 15));     // Catch: IOException -> L16
        goto L8
    L15:
        throw new NullPointerException();     // Catch: IOException -> L16
    L16:
        e = move-exception;
        throw new C1097Mx(A00(WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 17, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE) + r7 + A00(0, 14, 84), e);
    }

    private boolean A02(File r5) {
        return r5.getName().endsWith(A00(48, 9, 15));
    }

    public final synchronized int A03() throws C1097Mx {
        monitor-enter(this);
        int r3 = (int) this.A01.length();
        monitor-exit(this);
        return r3;
    L7:
        e = move-exception;
        throw new C1097Mx(A00(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 29, 81) + this.A00, e);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public final File A04() {
        return this.A00;
    }

    public final synchronized void A05() throws C1097Mx {
        monitor-enter(this);
        this.A01.setLength(0);     // Catch: IOException -> L6 Throwable -> L9
        monitor-exit(this);
        return;
    L6:
        e = move-exception;
        throw new C1097Mx(A00(57, 16, 6), e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized void A06() throws C1097Mx {
        monitor-enter(this);
        this.A01.close();     // Catch: IOException -> L6 Throwable -> L9
        this.A02.ALm(this.A00);     // Catch: IOException -> L6 Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L6:
        e = move-exception;
        throw new C1097Mx(A00(104, 19, 99) + this.A00, e);     // Catch: Throwable -> L9
    }

    public final synchronized void A08(byte[] r10, int r11) throws C1097Mx {
        monitor-enter(this);
    L11:
        e = move-exception;
        throw new C1097Mx(String.format(Locale.US, A00(203, 53, 105), new Object[]{Integer.valueOf(r11), this.A01, Integer.valueOf(r10.length)}), e);     // Catch: Throwable -> L14
    L5:
        if (A09() == true) goto L10;
        this.A01.seek(A03());     // Catch: IOException -> L11 Throwable -> L14
        this.A01.write(r10, 0, r11);     // Catch: IOException -> L11 Throwable -> L14
        monitor-exit(this);
        return;
    L10:
        throw new C1097Mx(A00(73, 31, 52) + this.A00 + A00(30, 14, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));     // Catch: IOException -> L11 Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean A09() {
        monitor-enter(this);
        boolean r3 = !A02(this.A00);
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
