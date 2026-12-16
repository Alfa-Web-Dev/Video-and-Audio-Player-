package marabillas.loremar.lmvideodownloader.extractKit.json;

import java.util.HashMap;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes7.dex */
public class XMLTokener extends JSONTokener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f95441a = null;

    static {
        HashMap r3 = new HashMap(8);
        f95441a = r3;
        r3.put("amp", XML.f95420a);
        r3.put("apos", XML.f95421b);
        r3.put("gt", XML.f95424e);
        r3.put("lt", XML.f95425f);
        r3.put("quot", XML.f95427h);
    }

    public XMLTokener(String r3) {
        super(r3);
    }

    static String f(String r4) {
        if (r4 != null) goto L4;
        return "";
    L4:
        if (r4.isEmpty() == false) goto L7;
        return "";
    L7:
        if (r4.charAt(0) == '#') goto L9;
        Character r3 = (Character) f95441a.get(r4);
        if (r3 != null) goto L22;
        return '&' + r4 + ';';
    L22:
        return r3.toString();
    L9:
        if (r4.charAt(1) != 'x') goto L11;
    L14:
        int r5 = Integer.parseInt(r4.substring(2), 16);
    L16:
        return new String(new int[]{r5}, 0, 1);
    L11:
        if (r4.charAt(1) == 'X') goto L14;
        r5 = Integer.parseInt(r4.substring(1));
        goto L16
    }

    public String a() {
        StringBuilder r3 = new StringBuilder();
    L4:
        if (more() == false) goto L16;
        r3.append(next());
        int r4 = r3.length();
        int r5 = r4 - 3;
        if (r5 < 0) goto L4;
        if (r3.charAt(r5) != ']') goto L4;
        if (r3.charAt(r4 - 2) != ']') goto L4;
        if (r3.charAt(r4 - 1) != '>') goto L4;
        r3.setLength(r5);
        return r3.toString();
    L16:
        throw syntaxError("Unclosed CDATA");
    }

    public Object b() {
    L2:
        char r3 = next();
        if (Character.isWhitespace(r3) == true) goto L2;
        if (r3 != 0) goto L8;
        return null;
    L8:
        if (r3 == '<') goto L10;
        StringBuilder r4 = new StringBuilder();
    L12:
        if (r3 == 0) goto L14;
        if (r3 == '<') goto L16;
        if (r3 != '&') goto L21;
        r4.append(c(r3));
    L22:
        r3 = next();
        goto L12
    L21:
        r4.append(r3);
        goto L22
    L16:
        back();
        return r4.toString().trim();
    L14:
        return r4.toString().trim();
    L10:
        return XML.f95425f;
    }

    public Object c(char r3) {
        StringBuilder r4 = new StringBuilder();
    L3:
        char r5 = next();
        if (Character.isLetterOrDigit(r5) == true) goto L14;
        if (r5 == '#') goto L14;
        if (r5 != ';') goto L13;
        return f(r4.toString());
    L13:
        throw syntaxError("Missing ';' in XML entity: &" + r4);
    L14:
        r4.append(Character.toLowerCase(r5));
        goto L3
    }

    public Object d() {
    L2:
        char r3 = next();
        if (Character.isWhitespace(r3) == true) goto L2;
        if (r3 == 0) goto L49;
        if (r3 == '\'') goto L41;
        if (r3 == '/') goto L40;
        if (r3 == '!') goto L38;
        if (r3 == '\"') goto L41;
        switch(r3) {
            case 60: goto L36;
            case 61: goto L34;
            case 62: goto L32;
            case 63: goto L30;
            default: goto L14;
        };
    L14:
        char r4 = next();
        if (Character.isWhitespace(r4) == true) goto L17;
        if (r4 == 0) goto L28;
        if (r4 == '\'') goto L25;
        if (r4 == '/') goto L25;
        if (r4 == '!') goto L25;
        if (r4 == '\"') goto L25;
        switch(r4) {
            case 60: goto L25;
            case 61: goto L25;
            case 62: goto L25;
            case 63: goto L25;
            default: goto L14;
        };
    L25:
        back();
        return Boolean.TRUE;
    L28:
        throw syntaxError("Unterminated string");
    L17:
        return Boolean.TRUE;
    L30:
        return XML.f95426g;
    L32:
        return XML.f95424e;
    L34:
        return XML.f95423d;
    L36:
        return XML.f95425f;
    L38:
        return XML.f95422c;
    L40:
        return XML.f95428i;
    L41:
        char r5 = next();
        if (r5 == 0) goto L47;
        if (r5 != r3) goto L41;
        return Boolean.TRUE;
    L47:
        throw syntaxError("Unterminated string");
    L49:
        throw syntaxError("Misshaped meta tag");
    }

    public Object e() {
    L2:
        char r3 = next();
        if (Character.isWhitespace(r3) == true) goto L2;
        if (r3 == 0) goto L61;
        if (r3 != '\'') goto L8;
    L48:
        StringBuilder r4 = new StringBuilder();
    L49:
        char r5 = next();
        if (r5 == 0) goto L59;
        if (r5 == r3) goto L53;
        if (r5 == '&') goto L56;
        r4.append(r5);
        goto L49
    L56:
        r4.append(c(r5));
        goto L49
    L53:
        return r4.toString();
    L59:
        throw syntaxError("Unterminated string");
    L8:
        if (r3 == '/') goto L47;
        if (r3 == '!') goto L45;
        if (r3 == '\"') goto L48;
        switch(r3) {
            case 60: goto L43;
            case 61: goto L41;
            case 62: goto L39;
            case 63: goto L37;
            default: goto L14;
        };
    L14:
        StringBuilder r6 = new StringBuilder();
    L15:
        r6.append(r3);
        r3 = next();
        if (Character.isWhitespace(r3) == true) goto L18;
        if (r3 == 0) goto L35;
        if (r3 == '\'') goto L33;
        if (r3 == '/') goto L30;
        if (r3 == '[') goto L30;
        if (r3 == ']') goto L30;
        if (r3 == '!') goto L30;
        if (r3 == '\"') goto L33;
        switch(r3) {
            case 60: goto L33;
            case 61: goto L30;
            case 62: goto L30;
            case 63: goto L30;
            default: goto L15;
        };
    L30:
        back();
        return r6.toString();
    L33:
        throw syntaxError("Bad character in a name");
    L35:
        return r6.toString();
    L18:
        return r6.toString();
    L37:
        return XML.f95426g;
    L39:
        return XML.f95424e;
    L41:
        return XML.f95423d;
    L43:
        throw syntaxError("Misplaced '<'");
    L45:
        return XML.f95422c;
    L47:
        return XML.f95428i;
    L61:
        throw syntaxError("Misshaped element");
    }

    @Override // org.json.JSONTokener
    public void skipPast(String r9) {
        int r3 = r9.length();
        char[] r4 = new char[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        char r6 = next();
        if (r6 == 0) goto L23;
        r4[r5] = r6;
        r5 = r5 + 1;
        goto L3
    L23:
        return;
    L8:
        int r7 = 0;
    L9:
        int r8 = 0;
        int r10 = r7;
    L10:
        if (r8 >= r3) goto L35;
        if (r4[r10] != r9.charAt(r8)) goto L13;
        r10 = r10 + 1;
        if (r10 < r3) goto L22;
        r10 = r10 - r3;
    L22:
        r8 = r8 + 1;
        goto L10
    L13:
        char r11 = next();
        if (r11 == 0) goto L36;
        r4[r7] = r11;
        r7 = r7 + 1;
        if (r7 < r3) goto L9;
        r7 = r7 - r3;
        goto L9
    L36:
        return;
    }
}
