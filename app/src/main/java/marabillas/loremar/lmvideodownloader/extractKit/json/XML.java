package marabillas.loremar.lmvideodownloader.extractKit.json;

import cz.msebera.android.httpclient.message.TokenParser;
import java.io.Reader;
import java.io.StringReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class XML {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Character f95420a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Character f95421b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Character f95422c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Character f95423d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Character f95424e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Character f95425f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Character f95426g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Character f95427h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Character f95428i = null;

    /* JADX INFO: renamed from: marabillas.loremar.lmvideodownloader.extractKit.json.XML$1, reason: invalid class name */
    class AnonymousClass1 implements Iterable<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f95429a;

        @Override // java.lang.Iterable
        public Iterator<Integer> iterator() {
            return new C04571(this);
        }
    }

    static {
        f95420a = '&';
        f95421b = '\'';
        f95422c = '!';
        f95423d = '=';
        f95424e = '>';
        f95425f = '<';
        f95426g = '?';
        f95427h = Character.valueOf(TokenParser.DQUOTE);
        f95428i = '/';
    }

    private static boolean a(String r3) {
        if (r3.indexOf(46) <= (-1)) goto L5;
        return true;
    L5:
        if (r3.indexOf(101) <= (-1)) goto L7;
        return true;
    L7:
        if (r3.indexOf(69) <= (-1)) goto L9;
        return true;
    L9:
        if ("-0".equals(r3) == true) goto L17;
        return false;
    L17:
        return true;
    }

    private static boolean b(XMLTokener r11, JSONObject r12, String r13, XMLParserConfiguration r14, int r15) {
        Object r3 = r11.e();
        int r4 = 1;
        if (r3 != f95422c) goto L36;
        char r16 = r11.next();
        if (r16 != '-') goto L12;
        if (r11.next() != '-') goto L10;
        r11.skipPast("-->");
        return false;
    L10:
        r11.back();
    L23:
        Object r17 = r11.d();
        if (r17 == null) goto L34;
        if (r17 != f95425f) goto L29;
        r4 = r4 + 1;
    L31:
        if (r4 > 0) goto L23;
        return false;
    L29:
        if (r17 != f95424e) goto L31;
        r4 = r4 - 1;
        goto L31
    L34:
        throw r11.syntaxError("Missing '>' after '<!'.");
    L12:
        if (r16 != '[') goto L23;
        if ("CDATA".equals(r11.e()) == false) goto L22;
        if (r11.next() != '[') goto L22;
        String r18 = r11.a();
        if (r18.length() <= 0) goto L20;
        r12.accumulate(r14.e(), r18);
    L20:
        return false;
    L22:
        throw r11.syntaxError("Expected 'CDATA['");
    L36:
        if (r3 != f95426g) goto L40;
        r11.skipPast("?>");
        return false;
    L40:
        if (r3 != f95428i) goto L55;
        Object r19 = r11.e();
        if (r13 == null) goto L53;
        if (r19.equals(r13) == false) goto L51;
        if (r11.e() != f95424e) goto L49;
        return true;
    L49:
        throw r11.syntaxError("Misshaped close tag");
    L51:
        throw r11.syntaxError("Mismatched " + r13 + " and " + r19);
    L53:
        throw r11.syntaxError("Mismatched close tag " + r19);
    L55:
        if ((r3 instanceof Character) == true) goto L161;
        String r5 = (String) r3;
        JSONObject r110 = new JSONObject();
        boolean r6 = false;
        Object r7 = null;
        XMLXsiTypeConverter r8 = null;
    L57:
        if (r7 != null) goto L60;
        r7 = r11.e();
    L60:
        if ((r7 instanceof String) == false) goto L90;
        String r9 = (String) r7;
        Object r10 = r11.e();
        if (r10 == f95423d) goto L63;
        r110.accumulate(r9, "");
        r7 = r10;
        goto L57
    L63:
        Object r20 = r11.e();
        if ((r20 instanceof String) == false) goto L87;
        if (r14.f() == false) goto L73;
        if ("xsi:nil".equals(r9) == false) goto L73;
        if (Boolean.parseBoolean((String) r20) == false) goto L73;
        r6 = true;
    L85:
        r7 = null;
    L73:
        if (r14.d() != null) goto L75;
    L79:
        if (r6 == true) goto L85;
        if (r14.g() == false) goto L83;
        Object r21 = (String) r20;
    L84:
        r110.accumulate(r9, r21);
        goto L85
    L83:
        r21 = d((String) r20);
        goto L84
    L75:
        if (r14.d().isEmpty() == true) goto L79;
        if ("xsi:type".equals(r9) == false) goto L79;
        r8 = (XMLXsiTypeConverter) r14.d().get(r20);
        goto L85
    L87:
        throw r11.syntaxError("Missing value");
    L90:
        if (r7 != f95428i) goto L111;
        if (r11.e() != f95424e) goto L109;
        if (r14.b().contains(r5) == false) goto L101;
        if (r6 == false) goto L98;
        a.a(r12, r5, JSONObject.NULL);
    L107:
        return false;
    L98:
        if (r110.length() <= 0) goto L100;
        a.a(r12, r5, r110);
        goto L107
    L100:
        r12.put(r5, new JSONArray());
        goto L107
    L101:
        if (r6 == false) goto L104;
        r12.accumulate(r5, JSONObject.NULL);
        goto L107
    L104:
        if (r110.length() <= 0) goto L106;
        r12.accumulate(r5, r110);
        goto L107
    L106:
        r12.accumulate(r5, "");
        goto L107
    L109:
        throw r11.syntaxError("Misshaped tag");
    L111:
        if (r7 != f95424e) goto L159;
    L112:
        Object r22 = r11.b();
        if (r22 == null) goto L114;
        if ((r22 instanceof String) == true) goto L120;
        if (r22 != f95425f) goto L112;
        if (r15 == r14.c()) goto L157;
        if (b(r11, r110, r5, r14, r15 + 1) == false) goto L112;
        if (r14.b().contains(r5) == false) goto L147;
        if (r110.length() != 0) goto L141;
        r12.put(r5, new JSONArray());
    L155:
        return false;
    L141:
        if (r110.length() == 1) goto L143;
    L145:
        a.a(r12, r5, r110);
        goto L155
    L143:
        if (r110.opt(r14.e()) == null) goto L145;
        a.a(r12, r5, r110.opt(r14.e()));
        goto L155
    L147:
        if (r110.length() != 0) goto L150;
        r12.accumulate(r5, "");
        goto L155
    L150:
        if (r110.length() == 1) goto L152;
    L154:
        r12.accumulate(r5, r110);
        goto L155
    L152:
        if (r110.opt(r14.e()) == null) goto L154;
        r12.accumulate(r5, r110.opt(r14.e()));
        goto L155
    L157:
        throw r11.syntaxError("Maximum nesting depth of " + r14.c() + " reached");
    L120:
        String r23 = (String) r22;
        if (r23.length() <= 0) goto L112;
        if (r8 != null) goto L123;
        String r24 = r14.e();
        Object r25 = r23;
        if (r14.g() == true) goto L128;
        r25 = d(r23);
    L128:
        r110.accumulate(r24, r25);
        goto L112
    L123:
        r110.accumulate(r14.e(), e(r23, r8));
        goto L112
    L114:
        if (r5 != null) goto L117;
        return false;
    L117:
        throw r11.syntaxError("Unclosed tag " + r5);
    L159:
        throw r11.syntaxError("Misshaped tag");
    L161:
        throw r11.syntaxError("Misshaped tag");
    }

    private static Number c(String r8) {
        char r3 = r8.charAt(0);
        if (r3 < '0') goto L5;
        if (r3 > '9') goto L5;
    L7:
        if (a(r8) == false) goto L25;
        BigDecimal r4 = new BigDecimal(r8);     // Catch: NumberFormatException -> L15
        if (r3 == '-') goto L11;
    L14:
        return r4;
    L11:
        if (BigDecimal.ZERO.compareTo(r4) != 0) goto L14;
        return Double.valueOf(-0.0d);
    L15:
        Double r5 = Double.valueOf(r8);     // Catch: NumberFormatException -> L22
        if (r5.isNaN() == true) goto L21;
        if (r5.isInfinite() == true) goto L21;
        return r5;
    L21:
        throw new NumberFormatException("val [" + r8 + "] is not a valid number.");     // Catch: NumberFormatException -> L22
    L23:
        throw new NumberFormatException("val [" + r8 + "] is not a valid number.");
    L25:
        if (r3 == '0') goto L27;
    L34:
        if (r3 == '-') goto L36;
    L44:
        BigInteger r6 = new BigInteger(r8);
        if (r6.bitLength() > 31) goto L49;
        return Integer.valueOf(r6.intValue());
    L49:
        if (r6.bitLength() <= 63) goto L51;
        return r6;
    L51:
        return Long.valueOf(r6.longValue());
    L36:
        if (r8.length() <= 2) goto L44;
        char r7 = r8.charAt(1);
        char r9 = r8.charAt(2);
        if (r7 != '0') goto L44;
        if (r9 < '0') goto L44;
        if (r9 > '9') goto L44;
        throw new NumberFormatException("val [" + r8 + "] is not a valid number.");
    L27:
        if (r8.length() <= 1) goto L34;
        char r10 = r8.charAt(1);
        if (r10 < '0') goto L44;
        if (r10 > '9') goto L44;
        throw new NumberFormatException("val [" + r8 + "] is not a valid number.");
    L5:
        if (r3 == '-') goto L7;
        throw new NumberFormatException("val [" + r8 + "] is not a valid number.");
    }

    public static Object d(String r3) {
        if ("".equals(r3) == false) goto L6;
        return r3;
    L6:
        if ("true".equalsIgnoreCase(r3) == false) goto L10;
        return Boolean.TRUE;
    L10:
        if ("false".equalsIgnoreCase(r3) == false) goto L14;
        return Boolean.FALSE;
    L14:
        if ("null".equalsIgnoreCase(r3) == true) goto L16;
        char r4 = r3.charAt(0);
        if (r4 < '0') goto L22;
        if (r4 > '9') goto L22;
    L26:
        return c(r3);
    L29:
        return r3;
    L22:
        if (r4 == '-') goto L26;
        return r3;
    L16:
        return JSONObject.NULL;
    }

    public static Object e(String r3, XMLXsiTypeConverter r4) {
        if (r4 == null) goto L6;
        return r4.a(r3);
    L6:
        return d(r3);
    }

    public static JSONObject f(Reader r4, XMLParserConfiguration r5) {
        JSONObject r3 = new JSONObject();
        String r6 = "";
    L3:
        int r7 = r4.read();
        if (r7 == (-1)) goto L6;
        r6 = r6 + ((char) r7);
        goto L3
    L6:
        r4.close();
        XMLTokener r8 = new XMLTokener(r6);
    L8:
        if (r8.more() == false) goto L12;
        r8.skipPast("<");
        if (r8.more() == false) goto L8;
        b(r8, r3, null, r5, 0);
        goto L8
    L12:
        return r3;
    }

    public static JSONObject g(String r3) {
        return h(r3, XMLParserConfiguration.f95433g);
    }

    public static JSONObject h(String r3, XMLParserConfiguration r4) {
        return f(new StringReader(r3), r4);
    }
}
