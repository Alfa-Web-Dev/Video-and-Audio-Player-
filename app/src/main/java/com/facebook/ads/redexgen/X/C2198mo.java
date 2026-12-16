package com.facebook.ads.redexgen.X;

import androidx.media3.muxer.WebmConstants;
import androidx.mediarouter.media.MediaRouter;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2198mo implements Closeable {
    public static byte[] A03;
    public static String[] A04;
    public boolean A00;
    public final C2188me A01;
    public final Deque<C2197mn> A02;

    public static String A02(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A04[5].length() != 16) goto L8;
        String[] r9 = A04;
        r9[0] = "u097qyCEcqL0dCUFF3RqUSqj";
        r9[6] = "TBb0mUAcLDsBFXHpNBOq9rzF";
        r7[r8] = (byte) (r3 ^ Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A03() {
        byte[] r3 = {5, 41, 51, 42, 34, 102, 40, 41, 50, 102, 39, 34, 34, 102, 52, 35, 37, 41, 52, 34, 102, 50, 41, 102, 40, 35, 49, 42, 63, 102, 39, 34, 34, 35, 34, 102, 32, 47, 42, 35, 42, 13, 5, 0, 9, 8, 76, 24, 3, 76, 8, 9, 0, 9, 24, 9, 76, 10, 5, 0, 9, 76, 75, 73, 31, 75, 106, 77, 69, 64, 73, 72, 12, 88, 67, 12, 64, 69, 95, 88, 12, 74, 69, 64, 73, 72, 12, 69, 66, 12, 72, 69, 94, 73, 79, 88, 67, 94, 85, 12, 11, 9, 95, 11, 28, 59, 51, 54, 63, 62, 122, 46, 53, 122, 54, 53, 59, 62, 122, 60, 51, 54, 63, 122, 125, 127, 41, 125, 118, 122, 41, 49, 51, 42, 42, 51, 52, 61, 122, 59, 54, 54, 122, 42, 40, 63, 44, 51, 53, 47, 41, 122, 60, 51, 54, 63, 41, 122, 47, 52, 46, 51, 54, 122, 127, 62, 61, 28, 29, 94, 16, 28, 29, 7, 26, 20, 6, 28, 6, 0, 83, 29, 18, 30, 22, 23, 83, 21, 26, 31, 22, 83, 26, 29, 83, 31, 28, 20, 20, 26, 29, 20, 83, 23, 26, 1, 22, 16, 7, 28, 1, 10, 73, 83, 86, 23, 95, 83, 30, 26, 29, 83, 26, 0, 83, 86, 23, 29, 42, 44, 32, 61, 43, 9, 38, 35, 42, 28, 42, 62, 58, 42, 33, 44, 42, 111, 46, 35, 61, 42, 46, 43, 54, 111, 44, 35, 32, 60, 42, 43, 107, 80, 85, 80, 81, 73, 80, 30, 88, 87, 82, 91, 30, 87, 80, 30, 82, 81, 89, 89, 87, 80, 89, 30, 90, 87, 76, 91, 93, 74, 81, 76, 71, 4, 30, 25, 27, 77, 25};
        String[] r4 = A04;
        String r5 = r4[3];
        String r6 = r4[2];
        if (r5.charAt(18) != r6.charAt(18)) goto L5;
        String[] r7 = A04;
        r7[3] = "rXUNYUFSY3Wwjf0Rt9wI3pKgcM0mrVi5";
        r7[2] = "NbfmFkvRWQfztm8Xt0wszzyUhHEjBSFU";
        A03 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized int A09() throws IOException {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L12;
        int r3 = 0;
        Iterator<C2197mn> r4 = this.A02.iterator();     // Catch: Throwable -> L13
    L7:
        if (r4.hasNext() == false) goto L9;
        r3 = r3 + r4.next().A01();     // Catch: Throwable -> L13
        goto L7
    L9:
        monitor-exit(this);
        return r3;
    L12:
        throw new IOException(A02(Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 33, 62));     // Catch: Throwable -> L13
    }

    static {
        A04 = new String[]{"Gii7pzXwK3MpiHC8B9NJqbzL", "8Pqq6WSNf8vKrPOx7XSY9C7", "LI4waC8pDZc7B2Ob9Mw4umyD0YVp7Iep", "HQVOS1q9k5iJuCSZxlwiHtDpSPIo2CAf", "0wBrPWYDPAFL7IDgbo0bQ8s", "e5cW7wYXRGqKaYX8", "aNUR51q123XM3tsFczjtkJvp", "F8bzMC9kGkJ5CLi2olbpsia5Bq7Sq0"};
        A03();
    }

    public C2198mo(C2188me r3, InterfaceC2196mm r4) throws IOException {
        this.A02 = new LinkedList();
        this.A00 = false;
        this.A01 = r3;
        A05(r3, r4);
        if (this.A02.isEmpty() == false) goto L6;
        A00();
        return;
    }

    private C2197mn A00() throws IOException {
        int r3 = -1;
        if (this.A02.isEmpty() == true) goto L5;
        r3 = this.A02.getLast().A00();
    L5:
        int r4 = r3 + 1;
        C2194mk r5 = new C2194mk(new File(this.A01.A05(), A01(r4)));
        this.A02.add(new C2197mn(r4, r5));
        return this.A02.getLast();
    }

    public static String A01(int r3) {
        return Integer.toString(r3);
    }

    private void A04(int r4, File r5) throws IOException {
        C2194mk r3 = new C2194mk(r5);
        r3.A05();
        this.A02.addFirst(new C2197mn(r4, r3));
    }

    private void A05(C2188me r14, InterfaceC2196mm r15) throws IOException {
        File[] r11 = r14.A05().listFiles();
        if (r11 == null) goto L40;
        HashMap r6 = new HashMap();
        HashSet r4 = new HashSet();
        int fileNumberToLoad = -1;
        int r10 = r11.length;
        int maxFileNumber = 0;
    L5:
        if (maxFileNumber >= r10) goto L13;
        File r3 = r11[maxFileNumber];
        int r5 = Integer.parseInt(r3.getName());     // Catch: NumberFormatException -> L10
        r6.put(Integer.valueOf(r5), r3);     // Catch: NumberFormatException -> L10
        if (r5 <= fileNumberToLoad) goto L11;
        fileNumberToLoad = r5;
    L11:
        maxFileNumber = maxFileNumber + 1;
    L10:
        r4.add(r3);
        r15.AJv(String.format(Locale.US, A02(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 39, 79), new Object[]{r3.getCanonicalPath()}));
        goto L11
    L13:
        if (r6.isEmpty() == true) goto L33;
        int minFileNumber = fileNumberToLoad;
    L16:
        if (r6.containsKey(Integer.valueOf(minFileNumber - 1)) == false) goto L18;
        minFileNumber = minFileNumber - 1;
        goto L16
    L18:
        Iterator r12 = new HashSet(r6.keySet()).iterator();
    L20:
        if (r12.hasNext() == false) goto L24;
        int maxFileNumber2 = ((Integer) r12.next()).intValue();
        if (maxFileNumber2 >= minFileNumber) goto L20;
        r15.AJv(String.format(Locale.US, A02(WebmConstants.MkvEbmlElement.BLOCK_MORE, 61, 2), new Object[]{Integer.valueOf(maxFileNumber2), Integer.valueOf(minFileNumber)}));
        r4.add((File) r6.remove(Integer.valueOf(maxFileNumber2)));
    L24:
        if (fileNumberToLoad < minFileNumber) goto L33;
        Integer r8 = Integer.valueOf(fileNumberToLoad);
        if (A04[7].length() == 23) goto L30;
        A04[5] = "fmCLvQkSN3nY4ZJN";
        File r7 = (File) r6.get(r8);
        A04(fileNumberToLoad, r7);     // Catch: IOException -> L31
        r6.remove(Integer.valueOf(fileNumberToLoad));     // Catch: IOException -> L31
        fileNumberToLoad = fileNumberToLoad - 1;     // Catch: IOException -> L31
    L31:
        e = move-exception;
        r15.AJw(String.format(Locale.US, A02(104, 62, 43), new Object[]{r7.getCanonicalPath(), Integer.valueOf(fileNumberToLoad)}), e);
        r4.addAll(r6.values());
        goto L33
    L30:
        throw new RuntimeException();
    L33:
        Iterator r9 = r4.iterator();
    L35:
        if (r9.hasNext() == false) goto L39;
        File r13 = (File) r9.next();
        if (r13.delete() == true) goto L35;
        r15.AJv(String.format(Locale.US, A02(40, 26, 29), new Object[]{r13.getCanonicalPath()}));
        goto L35
    L39:
        return;
    L40:
        IOException e3 = new IOException(String.format(Locale.US, A02(66, 38, 93), new Object[]{r14.A05().getCanonicalPath()}));
        throw e3;
    }

    public final synchronized int A06() throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L14;
        if (this.A02.isEmpty() == false) goto L10;
        monitor-exit(this);
        return -1;
    L10:
        int r3 = this.A02.getFirst().A00();     // Catch: Throwable -> L15
        monitor-exit(this);
        return r3;
    L14:
        throw new IOException(A02(Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 33, 62));     // Catch: Throwable -> L15
    }

    public final synchronized int A07() throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L14;
        if (this.A02.isEmpty() == false) goto L10;
        monitor-exit(this);
        return 0;
    L10:
        int r3 = this.A02.getFirst().A01();     // Catch: Throwable -> L15
        monitor-exit(this);
        return r3;
    L14:
        throw new IOException(A02(Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 33, 62));     // Catch: Throwable -> L15
    }

    public final synchronized int A08() throws IOException {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L9;
        int r3 = this.A02.size();     // Catch: Throwable -> L10
        monitor-exit(this);
        return r3;
    L9:
        throw new IOException(A02(Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 33, 62));     // Catch: Throwable -> L10
    }

    public final synchronized C2186mc A0A(int r9, int r10, byte[] r11, int r12, int[] r13, int r14) throws IOException {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L17;
        Iterator<C2197mn> r3 = this.A02.iterator();     // Catch: Throwable -> L18
    L7:
        if (r3.hasNext() == false) goto L13;
        C2197mn file = r3.next();     // Catch: Throwable -> L18
        if (file.A00() != r9) goto L7;
        C2186mc r4 = new C2186mc(r9, file.A02(r10, r11, r12, r13, r14));     // Catch: Throwable -> L18
        monitor-exit(this);
        return r4;
    L13:
        C2186mc r5 = new C2186mc(-1, new C2185mb(EnumC2184ma.A04, -1, -1, 0));     // Catch: Throwable -> L18
        monitor-exit(this);
        return r5;
    L17:
        throw new IOException(A02(Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 33, 62));     // Catch: Throwable -> L18
    }

    public final synchronized void A0B() throws IOException {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L13;
        Iterator<C2197mn> r3 = this.A02.iterator();     // Catch: Throwable -> L14
    L7:
        if (r3.hasNext() == false) goto L9;
        r3.next().A04();     // Catch: Throwable -> L14
        goto L7
    L9:
        this.A02.clear();     // Catch: Throwable -> L14
        A00();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L13:
        throw new IOException(A02(Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 33, 62));     // Catch: Throwable -> L14
    }

    public final synchronized void A0C(byte[] r4) throws IOException {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L17;
        if (this.A02.isEmpty() == true) goto L10;
        if (this.A02.getLast().A05(r4) == false) goto L10;
    L14:
        monitor-exit(this);
        return;
    L10:
        if (A00().A05(r4) == true) goto L14;
        throw new IOException(A02(0, 40, 55));     // Catch: Throwable -> L18
    L17:
        throw new IOException(A02(Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 33, 62));     // Catch: Throwable -> L18
    }

    public final synchronized boolean A0D() throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L14;
        if (this.A02.size() <= 1) goto L10;
        C2197mn r3 = this.A02.getFirst();     // Catch: Throwable -> L15
        this.A02.removeFirst();     // Catch: Throwable -> L15
        r3.A04();     // Catch: Throwable -> L15
        monitor-exit(this);
        return true;
    L10:
        monitor-exit(this);
        return false;
    L14:
        throw new IOException(A02(Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 33, 62));     // Catch: Throwable -> L15
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.A00 = true;     // Catch: Throwable -> L14
        Iterator<C2197mn> r3 = this.A02.iterator();     // Catch: Throwable -> L14
    L10:
        if (r3.hasNext() == false) goto L12;
        r3.next().A03();     // Catch: Throwable -> L14
        goto L10
    L12:
        monitor-exit(this);
    }
}
