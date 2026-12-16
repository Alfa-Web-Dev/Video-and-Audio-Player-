package com.google.android.gms.common.server.response;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
public class FastParser<T extends FastJsonResponse> {
    private static final char[] zaf = null;
    private static final char[] zag = null;
    private static final char[] zah = null;
    private static final char[] zai = null;
    private static final char[] zaj = null;
    private static final char[] zak = null;
    private static final zai zam = null;
    private static final zai zan = null;
    private static final zai zao = null;
    private static final zai zap = null;
    private static final zai zaq = null;
    private static final zai zar = null;
    private static final zai zas = null;
    private static final zai zat = null;
    private final char[] zaa;
    private final char[] zab;
    private final char[] zac;
    private final StringBuilder zad;
    private final StringBuilder zae;
    private final Stack zal;

    @ShowFirstParty
    @KeepForSdk
    public static class ParseException extends Exception {
        @KeepForSdk
        public ParseException(@NonNull String r3) {
            super(r3);
        }

        @KeepForSdk
        public ParseException(@NonNull String r3, @NonNull Throwable r4) {
            super(r3, r4);
        }

        @KeepForSdk
        public ParseException(@NonNull Throwable r3) {
            super(r3);
        }
    }

    static {
        zaf = new char[]{'u', 'l', 'l'};
        zag = new char[]{'r', 'u', 'e'};
        zah = new char[]{'r', 'u', 'e', TokenParser.DQUOTE};
        zai = new char[]{'a', 'l', 's', 'e'};
        zaj = new char[]{'a', 'l', 's', 'e', TokenParser.DQUOTE};
        zak = new char[]{'\n'};
        zam = new zaa();
        zan = new zab();
        zao = new zac();
        zap = new zad();
        zaq = new zae();
        zar = new zaf();
        zas = new zag();
        zat = new zah();
    }

    public FastParser() {
        this.zaa = new char[1];
        this.zab = new char[32];
        this.zac = new char[1024];
        this.zad = new StringBuilder(32);
        this.zae = new StringBuilder(1024);
        this.zal = new Stack();
    }

    private static final String zaA(BufferedReader r8, char[] r9, StringBuilder r10, @Nullable char[] r11) throws ParseException, IOException {
        r10.setLength(0);
        r8.mark(r9.length);
        boolean r3 = false;
        boolean r4 = false;
    L3:
        int r5 = r8.read(r9);
        if (r5 == (-1)) goto L31;
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L29;
        char r7 = r9[r6];
        if (Character.isISOControl(r7) == false) goto L15;
        if (r11 == null) goto L14;
        if (r11[0] == r7) goto L15;
    L14:
        throw new ParseException("Unexpected control character while reading string");
    L15:
        int r12 = r6 + 1;
        if (r7 != '\"') goto L26;
        if (r3 == false) goto L18;
    L24:
        r3 = false;
    L28:
        r6 = r12;
        goto L6
    L18:
        r10.append(r9, 0, r6);
        r8.reset();
        r8.skip(r12);
        if (r4 == false) goto L23;
        return JsonUtils.unescapeString(r10.toString());
    L23:
        return r10.toString();
    L26:
        if (r7 != '\\') goto L24;
        r3 = !r3;
        r4 = true;
        goto L28
    L29:
        r10.append(r9, 0, r5);
        r8.mark(r9.length);
        goto L3
    L31:
        throw new ParseException("Unexpected EOF while parsing string");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean zai(BufferedReader r18, FastJsonResponse r19) throws ParseException, IOException {
        int r4 = 1;
        Map<String, FastJsonResponse.Field<?, ?>> r6 = r19.getFieldMappings();
        String r7 = zaj(r18);
        if (r7 == null) goto L118;
    L4:
        if (r7 == null) goto L116;
        FastJsonResponse.Field<?, ?> r8 = r6.get(r7);
        if (r8 == null) goto L7;
        Stack r9 = this.zal;
        r9.push(4);
        int r11 = r8.zaa;
        char r14 = '}';
        switch(r11) {
            case 0: goto L104;
            case 1: goto L100;
            case 2: goto L96;
            case 3: goto L92;
            case 4: goto L88;
            case 5: goto L84;
            case 6: goto L80;
            case 7: goto L76;
            case 8: goto L74;
            case 9: goto L73;
            case 10: goto L40;
            case 11: goto L13;
            default: goto L10;
        };
    L40:
        char r12 = zaw(r18);
        if (r12 != 'n') goto L43;
        zay(r18, zaf);
        HashMap r10 = null;
    L61:
        r19.zar(r8, r10);
    L107:
        zaz(4);
        zaz(2);
        char r5 = zaw(r18);
        if (r5 != ',') goto L110;
        r7 = zaj(r18);
    L112:
        r4 = 1;
        goto L4
    L110:
        if (r5 != '}') goto L113;
        r7 = null;
        goto L112
    L113:
        StringBuilder r3 = new StringBuilder(String.valueOf(r5).length() + 54);
        r3.append("Expected end of object or field separator, but found: ");
        r3.append(r5);
        throw new ParseException(r3.toString());
    L43:
        if (r12 != '{') goto L72;
        r9.push(1);
        r10 = new HashMap();
    L45:
        char r13 = zaw(r18);
        if (r13 == 0) goto L70;
        if (r13 != '\"') goto L49;
        char[] r15 = this.zab;
        StringBuilder r16 = this.zad;
        String r17 = zaA(r18, r15, r16, null);
        if (zaw(r18) != ':') goto L68;
        if (zaw(r18) != '\"') goto L66;
        r10.put(r17, zaA(r18, r15, r16, null));
        char r20 = zaw(r18);
        if (r20 != ',') goto L59;
        r4 = 1;
        r14 = '}';
        goto L45
    L59:
        if (r20 != '}') goto L62;
        zaz(1);
        goto L61
    L62:
        StringBuilder r21 = new StringBuilder(String.valueOf(r20).length() + 47);
        r21.append("Unexpected character while parsing string map: ");
        r21.append(r20);
        throw new ParseException(r21.toString());
    L66:
        throw new ParseException("Expected String value for key ".concat(String.valueOf(r17)));
    L68:
        throw new ParseException("No map value found for key ".concat(String.valueOf(r17)));
    L49:
        if (r13 != r14) goto L45;
        zaz(r4);
        goto L61
    L70:
        throw new ParseException("Unexpected EOF");
    L72:
        throw new ParseException("Expected start of a map object");
    L73:
        r19.zaq(r8, Base64Utils.decodeUrlSafe(zan(r18, this.zac, this.zae, zak)));
        goto L107
    L74:
        r19.zaq(r8, Base64Utils.decode(zan(r18, this.zac, this.zae, zak)));
        goto L107
    L13:
        if (r8.zab == false) goto L23;
        char r110 = zaw(r18);
        if (r110 != 'n') goto L18;
        zay(r18, zaf);
        r19.addConcreteTypeArrayInternal(r8, r8.zae, null);
        goto L107
    L18:
        r9.push(5);
        if (r110 != '[') goto L22;
        r19.addConcreteTypeArrayInternal(r8, r8.zae, zav(r18, r8));
        goto L107
    L22:
        throw new ParseException("Expected array start");
    L23:
        char r111 = zaw(r18);
        if (r111 != 'n') goto L26;
        zay(r18, zaf);
        r19.addConcreteTypeInternal(r8, r8.zae, null);
        goto L107
    L26:
        r9.push(1);
        if (r111 != '{') goto L39;
        FastJsonResponse r22 = r8.zaf();     // Catch: IllegalAccessException -> L30 InstantiationException -> L32
        zai(r18, r22);     // Catch: IllegalAccessException -> L30 InstantiationException -> L32
        r19.addConcreteTypeInternal(r8, r8.zae, r22);     // Catch: IllegalAccessException -> L30 InstantiationException -> L32
    L30:
        e = move-exception;
        throw new ParseException("Error instantiating inner object", e);
    L32:
        e = move-exception;
        throw new ParseException("Error instantiating inner object", e);
    L39:
        throw new ParseException("Expected start of object");
    L76:
        if (r8.zab == false) goto L78;
        r19.zap(r8, zam(r18, zar));
        goto L107
    L78:
        r19.zao(r8, zal(r18));
        goto L107
    L80:
        if (r8.zab == false) goto L82;
        r19.zan(r8, zam(r18, zaq));
        goto L107
    L82:
        r19.zam(r8, zar(r18, false));
        goto L107
    L84:
        if (r8.zab == false) goto L86;
        r19.zal(r8, zam(r18, zat));
        goto L107
    L86:
        r19.zak(r8, zau(r18));
        goto L107
    L88:
        if (r8.zab == false) goto L90;
        r19.zaj(r8, zam(r18, zap));
        goto L107
    L90:
        r19.zai(r8, zat(r18));
        goto L107
    L92:
        if (r8.zab == false) goto L94;
        r19.zah(r8, zam(r18, zao));
        goto L107
    L94:
        r19.zag(r8, zas(r18));
        goto L107
    L96:
        if (r8.zab == false) goto L98;
        r19.zaf(r8, zam(r18, zan));
        goto L107
    L98:
        r19.zae(r8, zap(r18));
        goto L107
    L100:
        if (r8.zab == false) goto L102;
        r19.zad(r8, zam(r18, zas));
        goto L107
    L102:
        r19.zac(r8, zaq(r18));
        goto L107
    L104:
        if (r8.zab == false) goto L106;
        r19.zab(r8, zam(r18, zam));
        goto L107
    L106:
        r19.zaa(r8, zao(r18));
        goto L107
    L10:
        StringBuilder r23 = new StringBuilder(String.valueOf(r11).length() + 19);
        r23.append("Invalid field type ");
        r23.append(r11);
        throw new ParseException(r23.toString());
    L7:
        r7 = zak(r18);
        goto L4
    L116:
        boolean r24 = r4;
        zaz(r24 ? 1 : 0);
        return r24;
    L118:
        zaz(1);
        return false;
    }

    @Nullable
    private final String zaj(BufferedReader r6) throws ParseException, IOException {
        Stack r3 = this.zal;
        r3.push(2);
        char r4 = zaw(r6);
        if (r4 != '\"') goto L5;
        r3.push(3);
        String r5 = zaA(r6, this.zab, this.zad, null);
        zaz(3);
        if (zaw(r6) != ':') goto L18;
        return r5;
    L18:
        throw new ParseException("Expected key/value separator");
    L5:
        if (r4 != ']') goto L7;
        zaz(2);
        zaz(1);
        zaz(5);
        return null;
    L7:
        if (r4 != '}') goto L10;
        zaz(2);
        return null;
    L10:
        StringBuilder r7 = new StringBuilder(String.valueOf(r4).length() + 18);
        r7.append("Unexpected token: ");
        r7.append(r4);
        throw new ParseException(r7.toString());
    }

    @Nullable
    private final String zak(BufferedReader r15) throws ParseException, IOException {
        r15.mark(1024);
        char r3 = zaw(r15);
        int r5 = 1;
        if (r3 == '\"') goto L51;
        if (r3 == ',') goto L50;
        if (r3 != '[') goto L8;
        this.zal.push(5);
        r15.mark(32);
        if (zaw(r15) != ']') goto L23;
        zaz(5);
    L57:
        char r4 = zaw(r15);
        if (r4 == ',') goto L64;
        if (r4 != '}') goto L62;
        zaz(2);
        return null;
    L62:
        StringBuilder r6 = new StringBuilder(String.valueOf(r4).length() + 17);
        r6.append("Unexpected token ");
        r6.append(r4);
        throw new ParseException(r6.toString());
    L64:
        zaz(2);
        return zaj(r15);
    L23:
        r15.reset();
        boolean r7 = false;
        boolean r11 = false;
    L24:
        if (r5 <= 0) goto L48;
        char r12 = zaw(r15);
        if (r12 == 0) goto L47;
        if (Character.isISOControl(r12) == true) goto L45;
        if (r12 != '\"') goto L33;
        if (r11 == true) goto L32;
        r7 = !r7;
    L32:
        r12 = '\"';
    L33:
        if (r12 != '[') goto L37;
        if (r7 == true) goto L36;
        r5 = r5 + 1;
    L36:
        r12 = '[';
    L37:
        if (r12 != ']') goto L40;
        if (r7 == true) goto L40;
        r5 = r5 - 1;
    L40:
        if (r12 != '\\') goto L43;
        if (r7 == false) goto L43;
        r11 = !r11;
    L43:
        r11 = false;
        goto L24
    L45:
        throw new ParseException("Unexpected control character while reading array");
    L47:
        throw new ParseException("Unexpected EOF while parsing array");
    L48:
        zaz(5);
        goto L57
    L8:
        if (r3 == '{') goto L10;
        r15.reset();
        zax(r15, this.zac);
        goto L57
    L10:
        this.zal.push(1);
        r15.mark(32);
        char r8 = zaw(r15);
        if (r8 != '}') goto L13;
        zaz(1);
        goto L57
    L13:
        if (r8 != '\"') goto L18;
        r15.reset();
        zaj(r15);
    L16:
        if (zak(r15) != null) goto L16;
        zaz(1);
        goto L57
    L18:
        StringBuilder r9 = new StringBuilder(String.valueOf(r8).length() + 17);
        r9.append("Unexpected token ");
        r9.append(r8);
        throw new ParseException(r9.toString());
    L50:
        throw new ParseException("Missing value");
    L51:
        char[] r10 = this.zaa;
        if (r15.read(r10) == (-1)) goto L79;
        char r13 = r10[0];
        boolean r14 = false;
    L54:
        if (r13 != '\"') goto L66;
        if (r14 == false) goto L57;
        r14 = true;
        r13 = '\"';
    L66:
        if (r13 != '\\') goto L68;
        r14 = !r14;
    L70:
        if (r15.read(r10) == (-1)) goto L77;
        r13 = r10[0];
        if (Character.isISOControl(r13) == false) goto L54;
        throw new ParseException("Unexpected control character while reading string");
    L77:
        throw new ParseException("Unexpected EOF while parsing string");
    L68:
        r14 = false;
        goto L70
    L79:
        throw new ParseException("Unexpected EOF while parsing string");
    }

    @Nullable
    private final String zal(BufferedReader r4) throws ParseException, IOException {
        return zan(r4, this.zab, this.zad, null);
    }

    @Nullable
    private final ArrayList zam(BufferedReader r5, zai r6) throws ParseException, IOException {
        char r3 = zaw(r5);
        if (r3 != 'n') goto L7;
        zay(r5, zaf);
        return null;
    L7:
        if (r3 != '[') goto L21;
        this.zal.push(5);
        ArrayList r4 = new ArrayList();
    L9:
        r5.mark(1024);
        char r7 = zaw(r5);
        if (r7 == 0) goto L19;
        if (r7 == ',') goto L9;
        if (r7 == ']') goto L16;
        r5.reset();
        r4.add(r6.zaa(this, r5));
        goto L9
    L16:
        zaz(5);
        return r4;
    L19:
        throw new ParseException("Unexpected EOF");
    L21:
        throw new ParseException("Expected start of array");
    }

    @Nullable
    private final String zan(BufferedReader r3, char[] r4, StringBuilder r5, @Nullable char[] r6) throws ParseException, IOException {
        char r7 = zaw(r3);
        if (r7 == '\"') goto L11;
        if (r7 != 'n') goto L9;
        zay(r3, zaf);
        return null;
    L9:
        throw new ParseException("Expected string");
    L11:
        return zaA(r3, r4, r5, r6);
    }

    private final int zao(BufferedReader r12) throws ParseException, IOException {
        char[] r3 = this.zac;
        int r13 = zax(r12, r3);
        if (r13 != 0) goto L5;
        return 0;
    L5:
        if (r13 <= 0) goto L44;
        char r4 = r3[0];
        if (r4 != '-') goto L9;
        int r5 = Integer.MIN_VALUE;
    L11:
        if (r4 != '-') goto L13;
        int r6 = 1;
    L15:
        if (r6 >= r13) goto L21;
        int r7 = r6 + 1;
        int r8 = Character.digit(r3[r6], 10);
        if (r8 < 0) goto L20;
        int r9 = -r8;
    L22:
        if (r7 >= r13) goto L36;
        int r10 = r7 + 1;
        int r11 = Character.digit(r3[r7], 10);
        if (r11 < 0) goto L35;
        if (r9 < (-214748364)) goto L33;
        int r14 = r9 * 10;
        if (r14 < (r5 + r11)) goto L31;
        r9 = r14 - r11;
        r7 = r10;
        goto L22
    L31:
        throw new ParseException("Number too large");
    L33:
        throw new ParseException("Number too large");
    L35:
        throw new ParseException("Unexpected non-digit character");
    L36:
        if (r6 == 0) goto L42;
        if (r7 <= 1) goto L40;
        return r9;
    L40:
        throw new ParseException("No digits to parse");
    L42:
        return -r9;
    L20:
        throw new ParseException("Unexpected non-digit character");
    L21:
        r9 = 0;
        r7 = r6;
        goto L22
    L13:
        r6 = 0;
        goto L15
    L9:
        r5 = C.RATE_UNSET_INT;
        goto L11
    L44:
        throw new ParseException("No number to parse");
    }

    private final long zap(BufferedReader r20) throws ParseException, IOException {
        char[] r3 = this.zac;
        int r4 = zax(r20, r3);
        if (r4 != 0) goto L5;
        return 0;
    L5:
        if (r4 <= 0) goto L43;
        int r5 = 0;
        char r6 = r3[0];
        if (r6 != '-') goto L9;
        long r8 = Long.MIN_VALUE;
    L11:
        if (r6 != '-') goto L13;
        r5 = 1;
    L13:
        int r7 = 10;
        if (r5 >= r4) goto L20;
        int r9 = r5 + 1;
        int r10 = Character.digit(r3[r5], 10);
        if (r10 < 0) goto L19;
        long r11 = -r10;
    L21:
        if (r9 >= r4) goto L35;
        int r12 = r9 + 1;
        int r13 = Character.digit(r3[r9], r7);
        if (r13 < 0) goto L34;
        if (r11 < (-922337203685477580L)) goto L32;
        long r14 = r11 * 10;
        long r15 = r8;
        long r16 = r13;
        if (r14 < (r15 + r16)) goto L30;
        r11 = r14 - r16;
        r9 = r12;
        r8 = r15;
        r7 = 10;
        goto L21
    L30:
        throw new ParseException("Number too large");
    L32:
        throw new ParseException("Number too large");
    L34:
        throw new ParseException("Unexpected non-digit character");
    L35:
        if (r5 == 0) goto L41;
        if (r9 <= 1) goto L39;
        return r11;
    L39:
        throw new ParseException("No digits to parse");
    L41:
        return -r11;
    L19:
        throw new ParseException("Unexpected non-digit character");
    L20:
        r11 = 0;
        r9 = r5;
        goto L21
    L9:
        r8 = -9223372036854775807L;
        goto L11
    L43:
        throw new ParseException("No number to parse");
    }

    @Nullable
    private final BigInteger zaq(BufferedReader r5) throws ParseException, IOException {
        char[] r3 = this.zac;
        int r6 = zax(r5, r3);
        if (r6 != 0) goto L7;
        return null;
    L7:
        return new BigInteger(new String(r3, 0, r6));
    }

    private final boolean zar(BufferedReader r5, boolean r6) throws ParseException, IOException {
        char r3 = zaw(r5);
        if (r3 != '\"') goto L5;
        if (r6 == true) goto L28;
        return zar(r5, true);
    L28:
        throw new ParseException("No boolean value found in string");
    L5:
        if (r3 != 'f') goto L7;
        if (r6 == false) goto L21;
        char[] r7 = zaj;
    L22:
        zay(r5, r7);
        return false;
    L21:
        r7 = zai;
        goto L22
    L7:
        if (r3 != 'n') goto L9;
        zay(r5, zaf);
        return false;
    L9:
        if (r3 != 't') goto L15;
        if (r6 == false) goto L12;
        char[] r8 = zah;
    L13:
        zay(r5, r8);
        return true;
    L12:
        r8 = zag;
        goto L13
    L15:
        StringBuilder r4 = new StringBuilder(String.valueOf(r3).length() + 18);
        r4.append("Unexpected token: ");
        r4.append(r3);
        throw new ParseException(r4.toString());
    }

    private final float zas(BufferedReader r4) throws ParseException, IOException {
        char[] r3 = this.zac;
        int r5 = zax(r4, r3);
        if (r5 != 0) goto L7;
        return 0.0f;
    L7:
        return Float.parseFloat(new String(r3, 0, r5));
    }

    private final double zat(BufferedReader r4) throws ParseException, IOException {
        char[] r3 = this.zac;
        int r5 = zax(r4, r3);
        if (r5 != 0) goto L7;
        return 0.0d;
    L7:
        return Double.parseDouble(new String(r3, 0, r5));
    }

    @Nullable
    private final BigDecimal zau(BufferedReader r5) throws ParseException, IOException {
        char[] r3 = this.zac;
        int r6 = zax(r5, r3);
        if (r6 != 0) goto L7;
        return null;
    L7:
        return new BigDecimal(new String(r3, 0, r6));
    }

    @Nullable
    private final ArrayList zav(BufferedReader r11, FastJsonResponse.Field r12) throws ParseException, IOException {
        ArrayList r3 = new ArrayList();
        char r4 = zaw(r11);
        if (r4 != ']') goto L5;
        zaz(5);
        return r3;
    L5:
        if (r4 != 'n') goto L7;
        zay(r11, zaf);
        zaz(5);
        return null;
    L7:
        if (r4 != '{') goto L33;
        Stack r5 = this.zal;
        r5.push(1);
    L39:
        FastJsonResponse r8 = r12.zaf();     // Catch: IllegalAccessException -> L24 InstantiationException -> L26
        if (zai(r11, r8) == false) goto L28;
        r3.add(r8);     // Catch: IllegalAccessException -> L24 InstantiationException -> L26
        char r9 = zaw(r11);
        if (r9 != ',') goto L14;
        if (zaw(r11) != '{') goto L23;
        r5.push(1);
        goto L39
    L23:
        throw new ParseException("Expected start of next object in array");
    L14:
        if (r9 != ']') goto L17;
        zaz(5);
        return r3;
    L17:
        StringBuilder r6 = new StringBuilder(String.valueOf(r9).length() + 18);
        r6.append("Unexpected token: ");
        r6.append(r9);
        throw new ParseException(r6.toString());
    L28:
        return r3;
    L24:
        e = move-exception;
        throw new ParseException("Error instantiating inner object", e);
    L26:
        e = move-exception;
        throw new ParseException("Error instantiating inner object", e);
    L33:
        StringBuilder r7 = new StringBuilder(String.valueOf(r4).length() + 18);
        r7.append("Unexpected token: ");
        r7.append(r4);
        throw new ParseException(r7.toString());
    }

    private final char zaw(BufferedReader r5) throws ParseException, IOException {
        char[] r3 = this.zaa;
        if (r5.read(r3) != (-1)) goto L5;
    L11:
        return 0;
    L5:
        if (Character.isWhitespace(r3[0]) == false) goto L10;
        if (r5.read(r3) != (-1)) goto L5;
    L10:
        return r3[0];
    }

    private final int zax(BufferedReader r11, char[] r12) throws ParseException, IOException {
        char r3 = zaw(r11);
        if (r3 == 0) goto L53;
        if (r3 == ',') goto L51;
        if (r3 != 'n') goto L10;
        zay(r11, zaf);
        return 0;
    L10:
        r11.mark(1024);
        if (r3 != '\"') goto L30;
        int r4 = 0;
        boolean r5 = false;
    L13:
        if (r4 >= 1024) goto L45;
        if (r11.read(r12, r4, 1) == (-1)) goto L45;
        char r8 = r12[r4];
        if (Character.isISOControl(r8) == true) goto L29;
        int r9 = r4 + 1;
        if (r8 != '\"') goto L25;
        if (r5 == false) goto L22;
    L21:
        r5 = false;
    L27:
        r4 = r9;
        goto L13
    L22:
        r11.reset();
        r11.skip(r9);
        return r4;
    L25:
        if (r8 != '\\') goto L21;
        r5 = !r5;
        goto L27
    L29:
        throw new ParseException("Unexpected control character while reading string");
    L45:
        if (r4 != 1024) goto L49;
        throw new ParseException("Absurdly long value");
    L49:
        throw new ParseException("Unexpected EOF");
    L30:
        r12[0] = r3;
        r4 = 1;
    L31:
        if (r4 >= 1024) goto L45;
        if (r11.read(r12, r4, 1) == (-1)) goto L45;
        char r6 = r12[r4];
        if (r6 == '}') goto L43;
        if (r6 == ',') goto L43;
        if (Character.isWhitespace(r6) == true) goto L43;
        if (r12[r4] == ']') goto L43;
        r4 = r4 + 1;
    L43:
        r11.reset();
        r11.skip(r4 - 1);
        r12[r4] = 0;
        return r4;
    L51:
        throw new ParseException("Missing value");
    L53:
        throw new ParseException("Unexpected EOF");
    }

    private final void zay(BufferedReader r8, char[] r9) throws ParseException, IOException {
        int r3 = 0;
    L3:
        int r4 = r9.length;
        if (r3 >= r4) goto L17;
        char[] r5 = this.zab;
        int r6 = r8.read(r5, 0, r4 - r3);
        if (r6 == (-1)) goto L16;
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L14;
        if (r9[r7 + r3] != r5[r7]) goto L13;
        r7 = r7 + 1;
        goto L8
    L13:
        throw new ParseException("Unexpected character");
    L14:
        r3 = r3 + r6;
        goto L3
    L16:
        throw new ParseException("Unexpected EOF");
    }

    private final void zaz(int r7) throws ParseException {
        Stack r3 = this.zal;
        if (r3.isEmpty() == true) goto L9;
        int r4 = ((Integer) r3.pop()).intValue();
        if (r4 != r7) goto L7;
        return;
    L7:
        int r5 = String.valueOf(r7).length();
        StringBuilder r6 = new StringBuilder((r5 + 24) + String.valueOf(r4).length());
        r6.append("Expected state ");
        r6.append(r7);
        r6.append(" but had ");
        r6.append(r4);
        throw new ParseException(r6.toString());
    L9:
        StringBuilder r8 = new StringBuilder(String.valueOf(r7).length() + 35);
        r8.append("Expected state ");
        r8.append(r7);
        r8.append(" but had empty stack");
        throw new ParseException(r8.toString());
    }

    @KeepForSdk
    public void parse(@NonNull InputStream r9, @NonNull T r10) throws ParseException {
        BufferedReader r3 = new BufferedReader(new InputStreamReader(r9), 1024);
        Stack r11 = this.zal;     // Catch: Throwable -> L10 IOException -> L12
        r11.push(0);     // Catch: Throwable -> L10 IOException -> L12
        char r5 = zaw(r3);     // Catch: Throwable -> L10 IOException -> L12
        if (r5 == 0) goto L27;
        if (r5 != '[') goto L8;
        r11.push(5);     // Catch: Throwable -> L10 IOException -> L12
        Map<String, FastJsonResponse.Field<?, ?>> r12 = r10.getFieldMappings();     // Catch: Throwable -> L10 IOException -> L12
        if (r12.size() != 1) goto L25;
        FastJsonResponse.Field<?, ?> r13 = r12.entrySet().iterator().next().getValue();     // Catch: Throwable -> L10 IOException -> L12
        ArrayList<T> r4 = zav(r3, r13);     // Catch: Throwable -> L10 IOException -> L12
        r10.addConcreteTypeArrayInternal(r13, r13.zae, r4);     // Catch: Throwable -> L10 IOException -> L12
    L19:
        zaz(0);     // Catch: Throwable -> L10 IOException -> L12
        r3.close();     // Catch: IOException -> L22
        return;
    L22:
        Log.w("FastParser", "Failed to close reader while parsing.");
        return;
    L25:
        throw new ParseException("Object array response class must have a single Field");     // Catch: Throwable -> L10 IOException -> L12
    L8:
        if (r5 != '{') goto L14;
        r11.push(1);     // Catch: Throwable -> L10 IOException -> L12
        zai(r3, r10);     // Catch: Throwable -> L10 IOException -> L12
        goto L19
    L14:
        StringBuilder r6 = new StringBuilder(String.valueOf(r5).length() + 18);     // Catch: Throwable -> L10 IOException -> L12
        r6.append("Unexpected token: ");     // Catch: Throwable -> L10 IOException -> L12
        r6.append(r5);     // Catch: Throwable -> L10 IOException -> L12
        throw new ParseException(r6.toString());     // Catch: Throwable -> L10 IOException -> L12
    L27:
        throw new ParseException("No data to parse");     // Catch: Throwable -> L10 IOException -> L12
    L12:
        e = move-exception;
        throw new ParseException(e);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r3.close();     // Catch: IOException -> L32
    L33:
        throw th;
    L32:
        Log.w("FastParser", "Failed to close reader while parsing.");
        goto L33
    }

    final /* synthetic */ String zaa(BufferedReader r3) {
        return zal(r3);
    }

    final /* synthetic */ int zab(BufferedReader r3) {
        return zao(r3);
    }

    final /* synthetic */ long zac(BufferedReader r3) {
        return zap(r3);
    }

    final /* synthetic */ BigInteger zad(BufferedReader r3) {
        return zaq(r3);
    }

    final /* synthetic */ boolean zae(BufferedReader r3, boolean r4) {
        return zar(r3, false);
    }

    final /* synthetic */ float zaf(BufferedReader r3) {
        return zas(r3);
    }

    final /* synthetic */ double zag(BufferedReader r3) {
        return zat(r3);
    }

    final /* synthetic */ BigDecimal zah(BufferedReader r3) {
        return zau(r3);
    }
}
