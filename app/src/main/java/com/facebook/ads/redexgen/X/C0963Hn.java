package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0963Hn implements InterfaceC2057kT {
    public static byte[] A03;
    public static String[] A04;
    public Set<InterfaceC2060kW> A00;
    public final InterfaceC1394Ze A01;
    public final List<InterfaceC2059kV> A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 107);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A03 = new byte[]{-72, -72, -67, 11, -46, -72, -67, 11, 41, 59, 59, 45, 60, 59};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private synchronized void A03() {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L4:
        if (this.A01.ABM() == true) goto L8;
        BuildConfigApi.isDebug();     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L8:
        Set<InterfaceC2060kW> r3 = A01(this.A01.A8J());     // Catch: Throwable -> L23
        if (this.A00.equals(r3) == true) goto L16;
        if (r3 == null) goto L16;
        this.A00 = r3;     // Catch: Throwable -> L23
        Iterator<InterfaceC2059kV> r4 = this.A02.iterator();     // Catch: Throwable -> L23
    L13:
        if (r4.hasNext() == false) goto L16;
        r4.next().A4k();     // Catch: Throwable -> L23
    L16:
        if (BuildConfigApi.isDebug() == false) goto L21;
        Iterator<InterfaceC2060kW> r6 = this.A00.iterator();     // Catch: Throwable -> L23
    L19:
        if (r6.hasNext() == false) goto L21;
        InterfaceC2060kW r5 = r6.next();     // Catch: Throwable -> L23
        String.format(Locale.US, A00(0, 8, 45), new Object[]{r5.AA1(), r5.getUrl()});     // Catch: Throwable -> L23
    L21:
        monitor-exit(this);
    }

    static {
        A04 = new String[]{"Yyt8Jrp", "FvQHlihhdkZe9tXm7YLHdG4gIBqm", "h7ITXytSbKbsxwMfZDKdUPEvMsTrizAq", "0TuNzKSIMRKA8K3EzRQL94hbriXTa7QT", "ySuQOOQJHVodSpCznPaDLfXVVxuxvbGA", "XYB8XYCfCTfWBGtKG07Wi1HuHmIQx2qC", "71D0xe3tljOi7f3b0iOVOXaXnoSWhNo4", "dwdYeokke3ChTNA3vTF4hdqHGwVronGN"};
        A02();
    }

    public C0963Hn(AG r3) {
        this.A00 = new HashSet();
        this.A02 = new ArrayList();
        this.A01 = r3.A63(EnumC1393Zd.A0B);
        this.A01.A4R(new C0964Ho(this));
        A03();
    }

    public static Set<InterfaceC2060kW> A01(JSONObject r6) {
        HashSet r4 = new HashSet();
        JSONArray r5 = r6.optJSONArray(A00(8, 6, 93));
        if (r5 != null) goto L5;
        return null;
    L5:
        int i3 = 0;
    L7:
        if (i3 >= r5.length()) goto L19;
        JSONObject r3 = r5.optJSONObject(i3);
        if (r3 == null) goto L10;
        C0962Hm r7 = C0962Hm.A00(r3);
        if (r7 == null) goto L13;
        r4.add(r7);
        if (A04[1].length() == 21) goto L18;
        String[] r8 = A04;
        r8[6] = "2zeGpFgTpOohtr7xv9EhLTO87hKhrQIZ";
        r8[3] = "Z45Lb0RXWpRaUi2IX7mXCACeVe5qt7dU";
        i3 = i3 + 1;
        goto L7
    L18:
        throw new RuntimeException();
    L13:
        return null;
    L10:
        return null;
    L19:
        return r4;
    }

    public static /* synthetic */ void A04(C0963Hn r3) {
        r3.A03();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2057kT
    public final void A4Q(InterfaceC2059kV r3) {
        this.A02.add(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2057kT
    public final synchronized Set<InterfaceC2060kW> A7X() {
        monitor-enter(this);
        HashSet r3 = new HashSet(this.A00);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
