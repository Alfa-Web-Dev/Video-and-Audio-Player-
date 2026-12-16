package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.ads.androidx.media3.common.MediaItem;
import com.facebook.ads.androidx.media3.common.StreamKey;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1042Kr {
    public static byte[] A09;
    public static String[] A0A;
    public final Uri A00;
    public final C1033Ki A01;
    public final C1038Kn A02;
    public final Object A03;
    public final String A04;
    public final String A05;
    public final List<StreamKey> A06;
    public final List<MediaItem.SubtitleConfiguration> A07;

    @Deprecated
    public final List<MediaItem.Subtitle> A08;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A09 = new byte[]{25, 14, 18, 23, 31, 46, 11, 20, 21, 85, 92, 78, 85, 126, 82, 89, 88};
    }

    static {
        A0A = new String[]{"7j90bvDgzfqlbEzjggDQ0tumMor6c39i", "DS0qTicpuqrJa9y9APE8xKGZ6jqQq7hO", "bwLao16ozlkyPtnb", "bRC4ZhduoY1TeWH0dmwLqNCKAYzjc2JB", "irlYSgmKLq9oPIhMA3nXv4gxbR5AW4t9", "JOkP9gpRTqL", "j5a18SEnqhhuje8BlWMjgWFu1IOx9", "b3FjBYI8XOmFEVpNdTc0"};
        A01();
    }

    public C1042Kr(Uri r4, String r5, C1038Kn r6, C1033Ki r7, List<StreamKey> streamKeys, String r9, List<MediaItem.SubtitleConfiguration> subtitleConfigurations, Object r11) {
        this.A00 = r4;
        this.A05 = r5;
        this.A02 = r6;
        this.A01 = r7;
        this.A06 = streamKeys;
        this.A04 = r9;
        this.A07 = subtitleConfigurations;
        LinkedList r3 = new LinkedList();
        if (0 >= subtitleConfigurations.size()) goto L6;
        subtitleConfigurations.get(0);
        throw new NullPointerException(A00(0, 9, 11));
    L6:
        List<MediaItem.Subtitle> subtitles = new ArrayList(r3);
        this.A08 = subtitles;
        this.A03 = r11;
    }

    public /* synthetic */ C1042Kr(Uri r3, String r4, C1038Kn r5, C1033Ki r6, List r7, String r8, List r9, Object r10, C1031Kg r11) {
        this(r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof C1042Kr) == true) goto L8;
        return false;
    L8:
        C1042Kr r7 = (C1042Kr) r6;
        if (this.A00.equals(r7.A00) == true) goto L11;
    L27:
        return false;
    L11:
        if (N1.A1E(this.A05, r7.A05) == false) goto L27;
        if (N1.A1E(this.A02, r7.A02) == false) goto L27;
        boolean r3 = N1.A1E(null, null);
        String[] r4 = A0A;
        String r5 = r4[2];
        String r8 = r4[6];
        if (r5.length() == r8.length()) goto L29;
        String[] r9 = A0A;
        r9[0] = "JgPeis42D24zQ58EqafXIiwjhwvhcCAP";
        r9[3] = "ddAeIVnYKwqulpmkyZHCntWoZZj3cr7e";
        if (r3 == false) goto L27;
        if (this.A06.equals(r7.A06) == false) goto L27;
        if (N1.A1E(this.A04, r7.A04) == false) goto L27;
        if (this.A07.equals(r7.A07) == false) goto L27;
        if (N1.A1E(this.A03, r7.A03) == false) goto L27;
        return true;
    L29:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A00.hashCode();
        int r3 = result * 31;
        int r4 = 0;
        if (this.A05 != null) goto L20;
        int result2 = 0;
    L5:
        int result3 = (r3 + result2) * 31;
        if (this.A02 != null) goto L19;
        int r5 = 0;
    L8:
        int result4 = (result3 + r5) * 31;
        if (0 != 0) goto L22;
        int result5 = (((result4 + 0) * 31) + this.A06.hashCode()) * 31;
        if (this.A04 != null) goto L18;
        int result6 = 0;
    L13:
        int result7 = (((result5 + result6) * 31) + this.A07.hashCode()) * 31;
        if (this.A03 == null) goto L16;
        r4 = this.A03.hashCode();
    L16:
        return result7 + r4;
    L18:
        result6 = this.A04.hashCode();
        goto L13
    L22:
        throw new NullPointerException(A00(9, 8, 77));
    L19:
        r5 = this.A02.hashCode();
        goto L8
    L20:
        result2 = this.A05.hashCode();
        goto L5
    }
}
