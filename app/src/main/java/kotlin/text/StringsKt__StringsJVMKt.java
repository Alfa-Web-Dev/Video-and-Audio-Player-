package kotlin.text;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Comparator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0016\u001a\u00020\u0000*\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0000*\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0018*\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001e\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u0005\u001a+\u0010\u001f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010\"\u001a\u00020\u0002*\u00020\u00002\u0006\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u0005\u001a#\u0010#\u001a\u00020\u0013*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$\u001a;\u0010(\u001a\u00020\u0002*\u00020\u00002\u0006\u0010%\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010*\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010.\u001a\u00020\u0000*\u00020\u00002\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/\u001a\u0019\u00102\u001a\u00020\u0000*\u0002002\u0006\u00101\u001a\u00020\u0013¢\u0006\u0004\b2\u00103\"%\u00109\u001a\u0012\u0012\u0004\u0012\u00020\u000005j\b\u0012\u0004\u0012\u00020\u0000`6*\u0002048F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"", "other", "", "ignoreCase", "L", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "", "oldChar", "newChar", "R", "(Ljava/lang/String;CCZ)Ljava/lang/String;", "oldValue", "newValue", ExifInterface.LATITUDE_SOUTH, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "F", "([C)Ljava/lang/String;", "", "startIndex", "endIndex", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "([CII)Ljava/lang/String;", "", "H", "([B)Ljava/lang/String;", "I", "(Ljava/lang/String;)[B", "prefix", "Y", "X", "(Ljava/lang/String;Ljava/lang/String;IZ)Z", "suffix", "J", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;Ljava/lang/String;Z)I", "thisOffset", "otherOffset", "length", "O", "(Ljava/lang/String;ILjava/lang/String;IIZ)Z", "C", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Locale;", "locale", "D", "(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "", "n", "Q", "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "Lkotlin/String$Companion;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "N", "(Lkotlin/jvm/internal/StringCompanionObject;)Ljava/util/Comparator;", "CASE_INSENSITIVE_ORDER", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
@SourceDebugExtension
class StringsKt__StringsJVMKt extends StringsKt__StringNumberConversionsKt {
    public static String C(String r3) {
        Intrinsics.h(r3, "<this>");
        Locale r4 = Locale.getDefault();
        Intrinsics.g(r4, "getDefault(...)");
        return D(r3, r4);
    }

    public static final String D(String r6, Locale r7) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r7, "locale");
        if (r6.length() <= 0) goto L12;
        char r3 = r6.charAt(0);
        if (Character.isLowerCase(r3) == false) goto L13;
        StringBuilder r4 = new StringBuilder();
        char r5 = Character.toTitleCase(r3);
        if (r5 == Character.toUpperCase(r3)) goto L9;
        r4.append(r5);
    L10:
        String r8 = r6.substring(1);
        Intrinsics.g(r8, "substring(...)");
        r4.append(r8);
        return r4.toString();
    L9:
        String r9 = r6.substring(0, 1);
        Intrinsics.g(r9, "substring(...)");
        Intrinsics.f(r9, "null cannot be cast to non-null type java.lang.String");
        String r10 = r9.toUpperCase(r7);
        Intrinsics.g(r10, "toUpperCase(...)");
        r4.append(r10);
        goto L10
    L13:
        return r6;
    L12:
        return r6;
    }

    public static int E(String r3, String r4, boolean r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "other");
        if (r5 == false) goto L7;
        return r3.compareToIgnoreCase(r4);
    L7:
        return r3.compareTo(r4);
    }

    public static String F(char[] r3) {
        Intrinsics.h(r3, "<this>");
        return new String(r3);
    }

    public static String G(char[] r3, int r4, int r5) {
        Intrinsics.h(r3, "<this>");
        AbstractList.f86191a.a(r4, r5, r3.length);
        return new String(r3, r4, r5 - r4);
    }

    public static String H(byte[] r3) {
        Intrinsics.h(r3, "<this>");
        return new String(r3, Charsets.f90872b);
    }

    public static byte[] I(String r3) {
        Intrinsics.h(r3, "<this>");
        byte[] r4 = r3.getBytes(Charsets.f90872b);
        Intrinsics.g(r4, "getBytes(...)");
        return r4;
    }

    public static boolean J(String r7, String r8, boolean r9) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r8, "suffix");
        if (r9 == true) goto L7;
        return r7.endsWith(r8);
    L7:
        return O(r7, r7.length() - r8.length(), r8, 0, r8.length(), true);
    }

    public static /* synthetic */ boolean K(String r3, String r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return J(r3, r4, r5);
    }

    public static boolean L(String r3, String r4, boolean r5) {
        if (r3 != null) goto L8;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L8:
        if (r5 == true) goto L12;
        return r3.equals(r4);
    L12:
        return r3.equalsIgnoreCase(r4);
    }

    public static /* synthetic */ boolean M(String r3, String r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return L(r3, r4, r5);
    }

    public static Comparator N(StringCompanionObject r3) {
        Intrinsics.h(r3, "<this>");
        Comparator r4 = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.g(r4, "CASE_INSENSITIVE_ORDER");
        return r4;
    }

    public static boolean O(String r6, int r7, String r8, int r9, int r10, boolean r11) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r8, "other");
        if (r11 == true) goto L7;
        return r6.regionMatches(r7, r8, r9, r10);
    L7:
        return r6.regionMatches(r11, r7, r8, r9, r10);
    }

    public static /* synthetic */ boolean P(String r6, int r7, String r8, int r9, int r10, boolean r11, int r12, Object r13) {
        if ((r12 & 16) == 0) goto L6;
        r11 = false;
    L6:
        return O(r6, r7, r8, r9, r10, r11);
    }

    public static String Q(CharSequence r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L28;
        if (r4 == 0) goto L26;
        int r5 = 1;
        if (r4 == 1) goto L25;
        int r6 = r3.length();
        if (r6 == 0) goto L23;
        if (r6 == 1) goto L18;
        StringBuilder r7 = new StringBuilder(r3.length() * r4);
        if (1 > r4) goto L16;
    L13:
        r7.append(r3);
        if (r5 == r4) goto L16;
        r5 = r5 + 1;
    L16:
        String r8 = r7.toString();
        Intrinsics.e(r8);
        return r8;
    L18:
        int r9 = 0;
        char r10 = r3.charAt(0);
        char[] r11 = new char[r4];
    L19:
        if (r9 >= r4) goto L22;
        r11[r9] = r10;
        r9 = r9 + 1;
        goto L19
    L22:
        return new String(r11);
    L23:
        return "";
    L25:
        return r3.toString();
    L26:
        return "";
    L28:
        throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + r4 + '.').toString());
    }

    public static final String R(String r4, char r5, char r6, boolean r7) {
        Intrinsics.h(r4, "<this>");
        if (r7 == true) goto L6;
        String r8 = r4.replace(r5, r6);
        Intrinsics.g(r8, "replace(...)");
        return r8;
    L6:
        StringBuilder r3 = new StringBuilder(r4.length());
        int r9 = 0;
    L8:
        if (r9 >= r4.length()) goto L14;
        char r10 = r4.charAt(r9);
        if (CharsKt__CharKt.g(r10, r5, r7) == false) goto L12;
        r10 = r6;
    L12:
        r3.append(r10);
        r9 = r9 + 1;
        goto L8
    L14:
        return r3.toString();
    }

    public static String S(String r6, String r7, String r8, boolean r9) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r7, "oldValue");
        Intrinsics.h(r8, "newValue");
        int r3 = 0;
        int r4 = StringsKt__StringsKt.p0(r6, r7, 0, r9);
        if (r4 >= 0) goto L5;
        return r6;
    L5:
        int r5 = r7.length();
        int r10 = RangesKt.e(r5, 1);
        int r11 = (r6.length() - r5) + r8.length();
        if (r11 < 0) goto L15;
        StringBuilder r12 = new StringBuilder(r11);
    L8:
        r12.append(r6, r3, r4);
        r12.append(r8);
        r3 = r4 + r5;
        if (r4 >= r6.length()) goto L12;
        r4 = StringsKt__StringsKt.p0(r6, r7, r4 + r10, r9);
        if (r4 > 0) goto L8;
    L12:
        r12.append(r6, r3, r6.length());
        String r13 = r12.toString();
        Intrinsics.g(r13, "toString(...)");
        return r13;
    L15:
        throw new OutOfMemoryError();
    }

    public static /* synthetic */ String T(String r3, char r4, char r5, boolean r6, int r7, Object r8) {
        if ((r7 & 4) == 0) goto L6;
        r6 = false;
    L6:
        return R(r3, r4, r5, r6);
    }

    public static /* synthetic */ String U(String r3, String r4, String r5, boolean r6, int r7, Object r8) {
        if ((r7 & 4) == 0) goto L6;
        r6 = false;
    L6:
        return S(r3, r4, r5, r6);
    }

    public static final String V(String r7, String r8, String r9, boolean r10) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r8, "oldValue");
        Intrinsics.h(r9, "newValue");
        int r11 = StringsKt__StringsKt.t0(r7, r8, 0, r10, 2, null);
        if (r11 >= 0) goto L6;
        return r7;
    L6:
        return StringsKt__StringsKt.S0(r7, r11, r8.length() + r11, r9).toString();
    }

    public static /* synthetic */ String W(String r3, String r4, String r5, boolean r6, int r7, Object r8) {
        if ((r7 & 4) == 0) goto L6;
        r6 = false;
    L6:
        return V(r3, r4, r5, r6);
    }

    public static boolean X(String r6, String r7, int r8, boolean r9) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r7, "prefix");
        if (r9 == true) goto L7;
        return r6.startsWith(r7, r8);
    L7:
        return O(r6, r8, r7, 0, r7.length(), r9);
    }

    public static boolean Y(String r6, String r7, boolean r8) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r7, "prefix");
        if (r8 == true) goto L7;
        return r6.startsWith(r7);
    L7:
        return O(r6, 0, r7, 0, r7.length(), r8);
    }

    public static /* synthetic */ boolean Z(String r3, String r4, int r5, boolean r6, int r7, Object r8) {
        if ((r7 & 4) == 0) goto L6;
        r6 = false;
    L6:
        return X(r3, r4, r5, r6);
    }

    public static /* synthetic */ boolean a0(String r3, String r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return Y(r3, r4, r5);
    }
}
