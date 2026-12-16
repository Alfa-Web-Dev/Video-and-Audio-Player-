package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.et, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1716et {
    public static byte[] A03;
    public JSONObject A00;
    public final LinkedHashSet<String> A01;
    public final AtomicReference<String> A02;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 79);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A03 = new byte[]{13, 11, 56, 58, 43, 74, 65, 76, 93, 86, 95, 91, 74, 75, 112, 78, 75, 112, 70, 75, 112, 64, 93, 70, 72, 70, 65, 78, 67, 94, 85, 88, 73, 66, 75, 79, 94, 95, 100, 82, 95, 114, 126, 103, 64, 124, 126, 111, 111, 122, 123, 64, 126, 109, 109, 126, 102, 64, 115, 122, 113, 120, 107, 119, 12, 0, 0, 22, 17, 17, 6, 13, 0, 6, 16, 30, 11, 28, 7, 1, 10, 97, 118, 108, 109, 70, 118, 122, 122, 108, 107, 107, 124, 119, 122, 124, 70, 106, 124, 122, 106, 108, 123, 97, 96, 75, 100, 113, 102, 125, 123, 112};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0A(@Nullable String r6) throws JSONException, C2129lg {
        monitor-enter(this);
        if (r6 != null) goto L24;
    L22:
        monitor-exit(this);
        return;
    L24:
    L19:
        th = move-exception;
        throw th;
    L5:
        if (r6.trim().isEmpty() == true) goto L22;
        this.A00 = new JSONObject(r6);     // Catch: Throwable -> L19
        HashMap r4 = new HashMap();     // Catch: Throwable -> L19
        Iterator<String> r3 = this.A00.keys();     // Catch: Throwable -> L19
    L9:
        if (r3.hasNext() == false) goto L13;
        String r5 = r3.next();     // Catch: Throwable -> L19
        if ((this.A00.get(r5) instanceof String) == false) goto L9;
        r4.put(r5, A00(r5, new JSONObject((String) this.A00.get(r5))));     // Catch: Throwable -> L19
        goto L9
    L13:
        Iterator r7 = r4.entrySet().iterator();     // Catch: Throwable -> L19
    L14:
        if (r7.hasNext() == false) goto L17;
        Map.Entry r8 = (Map.Entry) r7.next();     // Catch: Throwable -> L19
        this.A00.put((String) r8.getKey(), r8.getValue());     // Catch: Throwable -> L19
        goto L14
    L17:
        monitor-exit(this);
    }

    public C1716et() {
        this.A01 = new LinkedHashSet();
        this.A00 = new JSONObject();
        this.A02 = new AtomicReference(A01(0, 2, 25));
    }

    private final synchronized C1751fS A00(String r5, JSONObject r6) throws JSONException, C2129lg {
        monitor-enter(this);
    L10:
        debugLogEvent = move-exception;
        throw debugLogEvent;
    L4:
        if (r5.equals(r6.optString(A01(29, 12, 116), null)) == false) goto L8;
        C1751fS frequencyCappingData = new C1751fS(r5);     // Catch: Throwable -> L10
        A03(frequencyCappingData, r6);     // Catch: Throwable -> L10
        monitor-exit(this);
        return frequencyCappingData;
    L8:
        C2129lg r3 = new C2129lg(new IllegalArgumentException());     // Catch: Throwable -> L10
        r6.put(A01(5, 24, 96), r5);     // Catch: Throwable -> L10
        r3.A07(r6);     // Catch: Throwable -> L10
        r3.A05(1);     // Catch: Throwable -> L10
        throw r3;     // Catch: Throwable -> L10
    }

    private void A03(C1751fS r10, JSONObject r11) throws JSONException {
        int r4 = r11.optInt(A01(75, 6, 33));
        int r5 = r11.optInt(A01(101, 11, 91));
        int maxCappedArrayLength = r11.optInt(A01(41, 23, 80), 50);
        long r6 = r11.optLong(A01(2, 3, 20));
        String r3 = A01(64, 11, 44);
        if (r11.has(r3) == false) goto L5;
        r10.A06((JSONArray) r11.get(r3));
    L5:
        String r7 = A01(81, 20, 86);
        if (r11.has(r7) == false) goto L8;
        int cappingTimeSecs = r11.optInt(r7);
        r10.A04(cappingTimeSecs);
    L8:
        r10.A05(r4, r5, r6, maxCappedArrayLength);
    }

    public final String A04() {
        String list = this.A02.get();
        if (list == null) goto L5;
        return list;
    L5:
        return A01(0, 2, 25);
    }

    public final synchronized JSONObject A05() {
        monitor-enter(this);
        JSONObject r3 = this.A00;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void A06() {
        monitor-enter(this);
        JSONArray r3 = new JSONArray();     // Catch: Throwable -> L10
        Iterator<String> r4 = this.A01.iterator();     // Catch: Throwable -> L10
    L5:
        if (r4.hasNext() == false) goto L7;
        r3.put(r4.next());     // Catch: Throwable -> L10
        goto L5
    L7:
        this.A02.set(r3.toString());     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void A07(String r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.A01.size() < C1751fS.A00()) goto L8;
        Iterator<String> r3 = this.A01.iterator();     // Catch: Throwable -> L11
        if (r3.hasNext() == false) goto L8;
        this.A01.remove(r3.next());     // Catch: Throwable -> L11
    L8:
        this.A01.add(r4);     // Catch: Throwable -> L11
        C2079kq.A03();     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    public final synchronized void A08(@Nullable String r5) throws JSONException {
        monitor-enter(this);
        if (r5 != null) goto L21;
    L19:
        monitor-exit(this);
        return;
    L21:
    L16:
        th = move-exception;
        throw th;
    L5:
        if (r5.trim().isEmpty() == true) goto L19;
        JSONArray r3 = new JSONArray(r5);     // Catch: Throwable -> L16
        int r4 = 0;
    L9:
        if (r4 >= r3.length()) goto L14;
        if (r4 >= C1751fS.A00()) goto L14;
        this.A01.add(r3.getString(r4));     // Catch: Throwable -> L16
        r4 = r4 + 1;     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
    }

    public final synchronized void A09(String r3) {
        monitor-enter(this);
        this.A01.remove(r3);     // Catch: Throwable -> L6
        C2079kq.A03();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void A0B(JSONObject r4) throws JSONException {
        monitor-enter(this);
        String r3 = r4.optString(A01(29, 12, 116), null);     // Catch: Throwable -> L16
        if (r3 != null) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.A00.has(r3) == true) goto L10;
    L13:
        C1751fS frequencyCappingData = new C1751fS(r3);     // Catch: Throwable -> L16
    L12:
        A03(frequencyCappingData, r4);     // Catch: Throwable -> L16
        this.A00.put(r3, frequencyCappingData);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L10:
        if ((this.A00.get(r3) instanceof C1751fS) == false) goto L13;
        frequencyCappingData = (C1751fS) this.A00.get(r3);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }
}
