package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1558cJ {
    public static byte[] A02;
    public static String[] A03;
    public static final Pattern A04 = null;
    public static final Pattern A05 = null;
    public final C1084Mk A00;
    public final StringBuilder A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 1);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A02 = new byte[]{53, 12, 5, 124, 105, 56, 75, 75, 18, 4, 20, 94, 55, 16, 8, 31, 18, 23, 26, 94, 24, 17, 16, 10, 83, 13, 23, 4, 27, 68, 94, 89, 35, 17, 22, 2, 0, 0, 55, 7, 7, 36, 21, 6, 7, 17, 6, 74, 56, 126, 121, 84, 77, 75, 65, 71, 31, 0, 10, 121, 124, 0, 127, 8, 11, 0, 126, 127, 114, 4, 4, 19, 22, 119, 28, 1, 21, 113, 6, 112, 2, 5, 19, 119, 28, 1, 21, 113, 7, 5, 4, 92, 84, 80, 73, 65, 80, 9, 5, 8, 64, 77, 77, 4, 7, 5, 13, 1, 20, 9, 19, 8, 2, 75, 5, 9, 10, 9, 20, 21, 24, 27, 19, 32, 44, 47, 44, 49, 62, 51, 61, 51, 46, 41, 19, 27, 62, 55, 54, 44, 117, 62, 57, 53, 49, 52, 33, 112, 121, 120, 98, 59, 101, 127, 108, 115, 89, 80, 81, 75, 18, 76, 75, 70, 83, 90, 86, 95, 94, 68, 29, 71, 85, 89, 87, 88, 68, 87, 74, 95, 82, 87, 93, 68, 93, 78, 89, 80, 88, 11, 12, 27, 0, 84, 9, 22, 10, 16, 13, 16, 22, 23, 48, 33, 60, 48, 105, 39, 43, 41, 38, 45, 42, 33, 105, 49, 52, 54, 45, 35, 44, 48, 57, 40, 53, 57, 96, 41, 40, 46, 34, 63, 44, 57, 36, 34, 35, 65, 90, 80, 81, 70, 23, 12, 6, 7, 16, 14, 11, 12, 7, 119, 55};
    }

    static {
        A03 = new String[]{"lJvTV1IM7hs7", "PRNnRUobRpGnXZ0gXytIbuZj8kp2Tifj", "bNkW6dQCxzm9LdB00jKOopGfFc2AT89t", "s4KtPf2K9cUmExQNthjfTOUPHZLuZKNx", "o3KU9lQ4nBxOI8hzckWmUjJto4sHKy9y", "J1fzOlq2Er4uvigloMbfYHOhugPrJLAR", "sUNUKGwXbPm6aeYl7n3VTxidrVyIUsqM", "XoghjSlHxjFBvsqjlEabTUzlw8OeuE7g"};
        A07();
        A05 = Pattern.compile(A01(49, 19, 35));
        A04 = Pattern.compile(A01(68, 32, 45));
    }

    public C1558cJ() {
        this.A00 = new C1084Mk();
        this.A01 = new StringBuilder();
    }

    public static char A00(C1084Mk r3, int r4) {
        return (char) r3.A0l()[r4];
    }

    public static String A02(C1084Mk r4) {
        int limit = r4.A09();
        int r3 = r4.A0A();
        char c3 = 0;
    L3:
        if (limit >= r3) goto L10;
        if (c3 != 0) goto L10;
        int r5 = limit + 1;
        int position = r4.A0l()[limit];
        int limit2 = (char) position;
        if (limit2 != 41) goto L9;
        c3 = 1;
    L8:
        limit = r5;
        goto L3
    L9:
        c3 = 0;
    L10:
        int position2 = r4.A09();
        return r4.A0W((limit - 1) - position2).trim();
    }

    public static String A03(C1084Mk r8, StringBuilder r9) {
        r9.setLength(0);
        int r4 = r8.A09();
        int r5 = r8.A0A();
        boolean r7 = false;
    L3:
        if (r4 >= r5) goto L31;
        if (r7 == true) goto L31;
        int position = r8.A0l()[r4];
        char c3 = (char) position;
        if (c3 < 'A') goto L10;
        if (c3 > 'Z') goto L10;
    L27:
        r4 = r4 + 1;
        r9.append(c3);
    L10:
        if (c3 < 'a') goto L14;
        if (c3 <= 'z') goto L27;
    L14:
        if (c3 < '0') goto L18;
        if (c3 <= '9') goto L27;
    L18:
        if (c3 == '#') goto L27;
        if (c3 == '-') goto L27;
        int limit = A03[0].length();
        if (limit == 11) goto L30;
        String[] r3 = A03;
        r3[1] = "mCGtI0QiSkyrfVZGohdEdWQKILFWpqhS";
        r3[5] = "zdmXXCOsWuQwLgyrBcHPqIAUQwRwnjj9";
        if (c3 == '.') goto L27;
        if (c3 == '_') goto L27;
        r7 = true;
        goto L3
    L30:
        throw new RuntimeException();
    L31:
        int position2 = r8.A09();
        r8.A0g(r4 - position2);
        return r9.toString();
    }

    public static String A04(C1084Mk r4, StringBuilder r5) {
        A09(r4);
        if (r4.A07() != 0) goto L6;
        return null;
    L6:
        String r3 = A03(r4, r5);
        String r6 = A01(0, 0, 65);
        if (r6.equals(r3) == true) goto L9;
        return r3;
    L9:
        String identifier = r6 + ((char) r4.A0I());
        return identifier;
    }

    public static String A05(C1084Mk r7, StringBuilder r8) {
        StringBuilder r3 = new StringBuilder();
        boolean r6 = false;
    L3:
        if (r6 == true) goto L22;
        int r5 = r7.A09();
        String r4 = A04(r7, r8);
        if (r4 == null) goto L6;
        if (A01(MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 1, 75).equals(r4) == true) goto L14;
        if (A01(11, 1, 100).equals(r4) == true) goto L14;
        r3.append(r4);
    L14:
        r7.A0f(r5);
        String[] r9 = A03;
        String r10 = r9[6];
        String r11 = r9[3];
        if (r10.charAt(0) != r11.charAt(0)) goto L16;
        A03[7] = "46OQjtQYGREU6Yk0poY5rwue5kg79imI";
        r6 = true;
        goto L3
    L16:
        r6 = true;
        goto L3
    L6:
        String[] r12 = A03;
        String r13 = r12[6];
        String r14 = r12[3];
        if (r13.charAt(0) != r14.charAt(0)) goto L9;
        String[] r15 = A03;
        r15[6] = "sG7VvmGnqjfg5AIih5VwIcXymFwlMgD0";
        r15[3] = "s5pJ3gpLiyqtX7ScU9oFWVLsaPbWNu74";
        return null;
    L9:
        throw new RuntimeException();
    L22:
        return r3.toString();
    }

    public static String A06(C1084Mk r6, StringBuilder r7) {
        A09(r6);
        if (r6.A07() >= 5) goto L5;
        return null;
    L5:
        String r3 = r6.A0W(5);
        String cueSelector = A01(6, 5, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
        if (cueSelector.equals(r3) == true) goto L8;
        return null;
    L8:
        int r4 = r6.A09();
        String token = A04(r6, r7);
        if (token != null) goto L11;
        return null;
    L11:
        String cueSelector2 = A01(WebmConstants.MkvEbmlElement.REFERENCE_BLOCK, 1, 13);
        if (cueSelector2.equals(token) == false) goto L15;
        r6.A0f(r4);
        String cueSelector3 = A01(0, 0, 65);
        return cueSelector3;
    L15:
        String target = null;
        String cueSelector4 = A01(3, 1, 85);
        if (cueSelector4.equals(token) == false) goto L18;
        target = A02(r6);
    L18:
        String token2 = A04(r6, r7);
        String cueSelector5 = A01(4, 1, 65);
        if (cueSelector5.equals(token2) == true) goto L21;
        return null;
    L21:
        return target;
    }

    public static void A08(C1084Mk r3) {
    L2:
        String line = r3.A0T();
        if (TextUtils.isEmpty(line) == false) goto L2;
    }

    public static void A09(C1084Mk r3) {
        boolean skipping = true;
    L4:
        if (r3.A07() <= 0) goto L12;
        if (skipping == false) goto L21;
        boolean skipping2 = A0E(r3);
        if (skipping2 == true) goto L10;
        boolean skipping3 = A0D(r3);
        if (skipping3 == true) goto L10;
        skipping = false;
    L10:
        skipping = true;
        goto L4
    L21:
        return;
    }

    public static void A0A(C1084Mk r7, C1562cN r8, StringBuilder r9) {
        A09(r7);
        String r4 = A03(r7, r9);
        String r5 = A01(0, 0, 65);
        if (r5.equals(r4) == false) goto L5;
        return;
    L5:
        String r3 = A01(5, 1, 3);
        String property = A04(r7, r9);
        if (r3.equals(property) == true) goto L8;
        return;
    L8:
        A09(r7);
        String token = A05(r7, r9);
        if (token != null) goto L11;
        return;
    L11:
        if (r5.equals(token) == true) goto L63;
        int r6 = r7.A09();
        String r10 = A04(r7, r9);
        String property2 = A01(11, 1, 100);
        if (property2.equals(r10) == false) goto L59;
    L15:
        String property3 = A01(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 5, 66);
        if (property3.equals(r4) == false) goto L19;
        r8.A0C(AbstractC1070Lw.A00(token));
        return;
    L19:
        String property4 = A01(103, 16, 103);
        if (property4.equals(r4) == false) goto L22;
        r8.A0B(AbstractC1070Lw.A00(token));
        return;
    L22:
        String property5 = A01(189, 13, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL);
        boolean r11 = true;
        if (property5.equals(r4) == false) goto L30;
        String property6 = A01(WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, 4, 42);
        if (property6.equals(token) == false) goto L27;
        r8.A0E(1);
        return;
    L27:
        String property7 = A01(237, 5, 53);
        if (property7.equals(token) == false) goto L66;
        r8.A0E(2);
        return;
    L66:
        return;
    L30:
        String property8 = A01(202, 20, 69);
        if (property8.equals(r4) == false) goto L38;
        String property9 = A01(100, 3, 32);
        if (property9.equals(token) == true) goto L36;
        String property10 = A01(128, 6, 91);
        if (token.startsWith(property10) == true) goto L36;
        r11 = false;
    L36:
        r8.A0H(r11);
        return;
    L38:
        String property11 = A01(Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, 15, 76);
        if (property11.equals(r4) == false) goto L43;
        String property12 = A01(242, 9, 99);
        if (property12.equals(token) == false) goto L69;
        r8.A0J(true);
        return;
    L69:
        return;
    L43:
        String property13 = A01(136, 11, 89);
        if (property13.equals(r4) == false) goto L46;
        r8.A0F(token);
        return;
    L46:
        String property14 = A01(WebmConstants.MkvEbmlElement.BLOCK_MORE, 11, 49);
        if (property14.equals(r4) == false) goto L51;
        String property15 = A01(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 4, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        if (property15.equals(token) == false) goto L72;
        r8.A0G(true);
        return;
    L72:
        return;
    L51:
        String property16 = A01(156, 10, 62);
        if (property16.equals(r4) == false) goto L56;
        String property17 = A01(177, 6, 63);
        if (property17.equals(token) == false) goto L74;
        r8.A0I(true);
        return;
    L74:
        return;
    L56:
        String property18 = A01(147, 9, 23);
        if (property18.equals(r4) == false) goto L76;
        A0C(token, r8);
        return;
    L76:
        return;
    L59:
        String property19 = A01(MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 1, 75);
        if (property19.equals(r10) == false) goto L62;
        r7.A0f(r6);
        goto L15
    L62:
        return;
    }

    private void A0B(C1562cN r8, String r9) {
        if (A01(0, 0, 65).equals(r9) == false) goto L5;
        return;
    L5:
        int r3 = r9.indexOf(91);
        if (r3 == (-1)) goto L11;
        Matcher r4 = A05.matcher(r9.substring(r3));
        if (r4.matches() == false) goto L10;
        r8.A0N((String) AbstractC1062Ln.A01(r4.group(1)));
    L10:
        r9 = r9.substring(0, r3);
    L11:
        String[] r5 = N1.A1O(r9, A01(47, 2, 23));
        String r6 = r5[0];
        int r7 = r6.indexOf(35);
        if (r7 == (-1)) goto L18;
        r8.A0M(r6.substring(0, r7));
        int voiceStartIndex = r7 + 1;
        r8.A0L(r6.substring(voiceStartIndex));
    L14:
        int voiceStartIndex2 = r5.length;
        if (voiceStartIndex2 <= 1) goto L19;
        int voiceStartIndex3 = r5.length;
        r8.A0O((String[]) N1.A1J(r5, 1, voiceStartIndex3));
        return;
    L19:
        return;
    L18:
        r8.A0M(r6);
        goto L14
    }

    public static void A0C(String r6, C1562cN r7) {
        Matcher r3 = A04.matcher(AbstractC1335Wu.A01(r6));
        if (r3.matches() == true) goto L6;
        MV.A07(A01(32, 15, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), A01(12, 20, 127) + r6 + A01(1, 2, 42));
        return;
    L6:
        String r8 = (String) AbstractC1062Ln.A01(r3.group(2));
        switch(r8.hashCode()) {
            case 37: goto L19;
            case 3240: goto L16;
            case 3592: goto L13;
            default: goto L8;
        };
    L8:
        byte r4 = -1;
    L9:
        switch(r4) {
            case 0: goto L23;
            case 1: goto L22;
            case 2: goto L21;
            default: goto L11;
        };
    L21:
        r7.A0D(3);
    L24:
        r7.A0A(Float.parseFloat((String) AbstractC1062Ln.A01(r3.group(1))));
        return;
    L22:
        r7.A0D(2);
        goto L24
    L23:
        r7.A0D(1);
        goto L24
    L11:
        throw new IllegalStateException();
    L13:
        if (r8.equals(A01(WebmConstants.MkvEbmlElement.CUE_POINT, 2, 33)) == false) goto L8;
        r4 = 0;
        goto L9
    L16:
        if (r8.equals(A01(134, 2, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE)) == false) goto L8;
        r4 = 1;
        goto L9
    L19:
        if (r8.equals(A01(0, 1, 17)) == false) goto L8;
        r4 = 2;
        goto L9
    }

    public static boolean A0D(C1084Mk r7) {
        int position = r7.A09();
        int limit = r7.A0A();
        byte[] r6 = r7.A0l();
        if ((position + 2) > limit) goto L18;
        int r3 = position + 1;
        if (r6[position] != 47) goto L27;
        int r4 = r3 + 1;
        if (r6[r3] == 42) goto L9;
        return false;
    L9:
        if ((r4 + 1) >= limit) goto L16;
        int r5 = r4 + 1;
        char skippedChar = (char) r6[r4];
        if (skippedChar != '*') goto L15;
        char skippedChar2 = r6[r5];
        if (skippedChar2 != '/') goto L15;
        limit = r5 + 1;
        r4 = limit;
    L15:
        r4 = r5;
        goto L9
    L16:
        r7.A0g(limit - r7.A09());
        return true;
    L27:
        return false;
    L18:
        return false;
    }

    public static boolean A0E(C1084Mk r3) {
        switch(A00(r3, r3.A09())) {
            case 9: goto L6;
            case 10: goto L6;
            case 12: goto L6;
            case 13: goto L6;
            case 32: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        r3.A0g(1);
        return true;
    }

    public final List<C1562cN> A0F(C1084Mk r9) {
        this.A01.setLength(0);
        int r3 = r9.A09();
        A08(r9);
        C1084Mk r4 = this.A00;
        byte[] r5 = r9.A0l();
        int initialInputPosition = r9.A09();
        r4.A0j(r5, initialInputPosition);
        this.A00.A0f(r3);
        ArrayList r6 = new ArrayList();
    L3:
        String selector = A06(this.A00, this.A01);
        if (selector == null) goto L22;
        String r7 = A04(this.A00, this.A01);
        if (A01(WebmConstants.MkvEbmlElement.REFERENCE_BLOCK, 1, 13).equals(r7) == false) goto L7;
        C1562cN r8 = new C1562cN();
        A0B(r8, selector);
        String r10 = null;
        boolean r11 = false;
    L9:
        String selector2 = A01(MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 1, 75);
        if (r11 == true) goto L20;
        int r12 = this.A00.A09();
        r10 = A04(this.A00, this.A01);
        if (r10 != null) goto L14;
    L15:
        r11 = true;
    L16:
        if (r11 == true) goto L9;
        this.A00.A0f(r12);
        A0A(this.A00, r8, this.A01);
        goto L9
    L14:
        if (selector2.equals(r10) == true) goto L15;
        r11 = false;
        goto L16
    L20:
        if (selector2.equals(r10) == false) goto L3;
        r6.add(r8);
        goto L3
    L7:
        return r6;
    L22:
        return r6;
    }
}
