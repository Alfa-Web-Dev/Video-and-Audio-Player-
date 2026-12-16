package com.facebook.ads.redexgen.X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0950Ha extends AbstractC2110lN {
    public static byte[] A00;
    public static String[] A01;
    public static final C2104lH A02 = null;
    public static final C2104lH A03 = null;
    public static final C2104lH A04 = null;
    public static final C2104lH A05 = null;
    public static final C2104lH A06 = null;
    public static final C2104lH A07 = null;
    public static final C2104lH A08 = null;
    public static final C2104lH A09 = null;
    public static final C2104lH A0A = null;
    public static final C2104lH[] A0B = null;
    public static final String A0C = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 42);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-102, -73, -102, -71, -92, -87, -81, -96, -94, -96, -83, -22, -35, -39, -28, -93, -107, -100, -107, -109, -92, 112, 122, 112, -106, -94, -97, -99, 112, -75, -58, -75, -66, -60, -61, 112, -89, -104, -107, -94, -107, 112, -11, -25, -18, -25, -27, -10, -62, 5, 17, 23, 16, 22, -54, -52, -53, -62, -24, -12, -15, -17, -62, 7, 24, 7, 16, 22, 21, -49, -64, -45, -49, -95, -110, -91, -95, 109, -99, -97, -106, -102, -114, -97, -90, 109, -104, -110, -90, -19, -34, -15, -19, -71, -21, -34, -33, -34, -21, -34, -25, -36, -34, -20, -71, 13, 8, 4, -2, 7, 12, -71, -24, -25, -71, -18, -23, -35, -38, -19, -34, -71, -36, -38, -20, -36, -38, -35, -34, -71, -24, -25, -71, -35, -34, -27, -34, -19, -34, -71, -21, -34, -20, -19, -21, -30, -36, -19, -17, 2, 2, -13, -5, -2, 2, -85, -88, -69, -88, -82, -65, -82, -73, -67, -88, -78, -83, -4, 13, -4, 5, 11, 10, -77, -75, -84, -78, -75, -84, -73, -68, -80, -94, -80, -80, -90, -84, -85, -100, -90, -95, -90, -104, -90, -90, -100, -94, -95, -110, -89, -100, -96, -104, -43, -54, -50, -58, -96, -101, -105, -111, -102, -117, -107, -112, -32, -27, -36, -47};
    }

    static {
        A01 = new String[]{"jrDlnlrK", "iy84zN2ZyMyHjuWhjHotEPEqpiKyPe89", "dhX4OOJDnXlCZP9pL8vYTq2cDSC1Ep0f", "V5wGJKV", "mjidYuf4", "f2fONlBHJxOBrlG7qLTpq6ivaaiBfV2e", "tNB7OhzIAdgb5rZvvS5ZVqcHEeMF5GsI", "2zYeFugNugInNaPrLN78SJaAZY8hyaCl"};
        A01();
        A04 = new C2104lH(0, A00(WebmConstants.MkvEbmlElement.CHANNELS, 8, 31), A00(73, 16, 35));
        A09 = new C2104lH(1, A00(207, 8, 2), A00(89, 59, 111));
        String r3 = A00(TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 8, 25);
        String r11 = A00(4, 7, 49);
        A05 = new C2104lH(2, r3, r11);
        String r4 = A00(215, 4, 66);
        String r12 = A00(69, 4, 81);
        A0A = new C2104lH(3, r4, r12);
        String r5 = A00(203, 4, 55);
        String r6 = A00(11, 4, 110);
        A08 = new C2104lH(4, r5, r6);
        A07 = new C2104lH(5, A00(191, 12, 9), r6);
        A06 = new C2104lH(6, A00(WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, 10, 19), r12);
        A03 = new C2104lH(7, A00(155, 4, 29), r12);
        A02 = new C2104lH(8, A00(148, 7, 100), r11);
        A0B = new C2104lH[]{A04, A09, A05, A0A, A08, A07, A06, A03, A02};
        A0C = AbstractC2110lN.A04(A00(167, 6, 109), A0B);
    }

    public C0950Ha(C2106lJ r3) {
        super(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2110lN
    public final String A08() {
        return A00(167, 6, 109);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2110lN
    public final C2104lH[] A0C() {
        return A0B;
    }

    public final Cursor A0D() {
        return A07().rawQuery(A00(42, 27, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), null);
    }

    public final Cursor A0E() {
        return A07().rawQuery(A0C, null);
    }

    public final Cursor A0F(String r6) {
        return A07().rawQuery(A00(15, 27, 38) + A04.A01 + A00(0, 4, 80), new String[]{r6});
    }

    public final String A0G(String r8, int r9, String r10, double r11, double r13, String r15, Map<String, String> r16) throws SQLiteException {
        String r5 = UUID.randomUUID().toString();
        ContentValues r4 = new ContentValues(9);
        String eventId = A04.A01;
        r4.put(eventId, r5);
        String eventId2 = A09.A01;
        r4.put(eventId2, r8);
        r4.put(A05.A01, Integer.valueOf(r9));
        String eventId3 = A0A.A01;
        r4.put(eventId3, r10);
        r4.put(A08.A01, Double.valueOf(r11));
        r4.put(A07.A01, Double.valueOf(r13));
        String eventId4 = A06.A01;
        r4.put(eventId4, r15);
        String r3 = A03.A01;
        if (r16 == null) goto L9;
        String eventId5 = new JSONObject(r16).toString();
    L5:
        r4.put(r3, eventId5);
        if (A01[2].charAt(6) == '9') goto L11;
        String[] r6 = A01;
        r6[6] = "s3YvQaCKhotLBtEqHITMzm2bHxiojI5j";
        r6[5] = "6LuOsEhvTekWWK5Zi4EuC4VUkJbxKkeL";
        r4.put(A02.A01, 0);
        SQLiteDatabase r7 = A07();
        String eventId6 = A00(167, 6, 109);
        r7.insertOrThrow(eventId6, null, r4);
        return r5;
    L11:
        throw new RuntimeException();
    L9:
        eventId5 = null;
        goto L5
    }

    public final boolean A0H(String r7) {
        if (A07().delete(A00(167, 6, 109), A04.A01 + A00(0, 4, 80), new String[]{r7}) <= 0) goto L6;
        return true;
    L6:
        return false;
    }
}
