package cz.msebera.android.httpclient.conn.ssl;

import cz.msebera.android.httpclient.message.TokenParser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes6.dex */
public final class DistinguishedNameParser {
    private int beg;
    private char[] chars;
    private int cur;
    private final String dn;
    private int end;
    private final int length;
    private int pos;

    public DistinguishedNameParser(X500Principal r3) {
        String r4 = r3.getName("RFC2253");
        this.dn = r4;
        this.length = r4.length();
    }

    private String escapedAV() {
        int r3 = this.pos;
        this.beg = r3;
        this.end = r3;
    L3:
        int r4 = this.pos;
        if (r4 >= this.length) goto L5;
        char[] r5 = this.chars;
        char r6 = r5[r4];
        if (r6 != ' ') goto L9;
        int r7 = this.end;
        this.cur = r7;
        this.pos = r4 + 1;
        this.end = r7 + 1;
        r5[r7] = TokenParser.SP;
    L19:
        int r8 = this.pos;
        int r9 = this.length;
        if (r8 >= r9) goto L24;
        char[] r10 = this.chars;
        if (r10[r8] != ' ') goto L24;
        int r11 = this.end;
        this.end = r11 + 1;
        r10[r11] = TokenParser.SP;
        this.pos = r8 + 1;
    L24:
        if (r8 == r9) goto L29;
        char r12 = this.chars[r8];
        if (r12 == ',') goto L29;
        if (r12 == '+') goto L29;
        if (r12 != ';') goto L3;
    L29:
        char[] r13 = this.chars;
        int r14 = this.beg;
        return new String(r13, r14, this.cur - r14);
    L9:
        if (r6 == ';') goto L16;
        if (r6 != '\\') goto L12;
        int r15 = this.end;
        this.end = r15 + 1;
        r5[r15] = getEscaped();
        this.pos++;
        goto L3
    L12:
        if (r6 == '+') goto L16;
        if (r6 == ',') goto L16;
        int r16 = this.end;
        this.end = r16 + 1;
        r5[r16] = r6;
        this.pos = r4 + 1;
    L16:
        int r17 = this.beg;
        return new String(r5, r17, this.end - r17);
    L5:
        char[] r18 = this.chars;
        int r19 = this.beg;
        return new String(r18, r19, this.end - r19);
    }

    private int getByte(int r10) {
        int r3 = r10 + 1;
        if (r3 >= this.length) goto L31;
        char[] r4 = this.chars;
        char r11 = r4[r10];
        if (r11 < '0') goto L8;
        if (r11 > '9') goto L8;
        int r12 = r11 - '0';
    L14:
        char r5 = r4[r3];
        if (r5 < '0') goto L18;
        if (r5 > '9') goto L18;
        int r6 = r5 - '0';
    L25:
        return (r12 << 4) + r6;
    L18:
        if (r5 < 'a') goto L21;
        if (r5 > 'f') goto L21;
        r6 = r5 - 'W';
    L21:
        if (r5 < 'A') goto L27;
        if (r5 > 'F') goto L27;
        r6 = r5 - '7';
    L27:
        throw new IllegalStateException("Malformed DN: " + this.dn);
    L8:
        if (r11 < 'a') goto L11;
        if (r11 > 'f') goto L11;
        r12 = r11 - 'W';
    L11:
        if (r11 < 'A') goto L29;
        if (r11 > 'F') goto L29;
        r12 = r11 - '7';
    L29:
        throw new IllegalStateException("Malformed DN: " + this.dn);
    L31:
        throw new IllegalStateException("Malformed DN: " + this.dn);
    }

    private char getEscaped() {
        int r3 = this.pos + 1;
        this.pos = r3;
        if (r3 == this.length) goto L21;
        char r4 = this.chars[r3];
        if (r4 != ' ') goto L7;
        return r4;
    L7:
        if (r4 != '%') goto L9;
        return r4;
    L9:
        if (r4 != '\\') goto L11;
        return r4;
    L11:
        if (r4 != '_') goto L13;
        return r4;
    L13:
        if (r4 != '\"') goto L15;
        return r4;
    L15:
        if (r4 == '#') goto L27;
        switch(r4) {
            case 42: goto L28;
            case 43: goto L28;
            case 44: goto L28;
            default: goto L17;
        };
    L17:
        switch(r4) {
            case 59: goto L29;
            case 60: goto L29;
            case 61: goto L29;
            case 62: goto L29;
            default: goto L19;
        };
    L29:
        return r4;
    L19:
        return getUTF8();
    L28:
        return r4;
    L27:
        return r4;
    L21:
        throw new IllegalStateException("Unexpected end of DN: " + this.dn);
    }

    private char getUTF8() {
        int r3 = getByte(this.pos);
        this.pos++;
        if (r3 >= 128) goto L7;
        return (char) r3;
    L7:
        if (r3 >= 192) goto L9;
    L31:
        return '?';
    L9:
        if (r3 > 247) goto L31;
        if (r3 > 223) goto L14;
        int r4 = r3 & 31;
        int r5 = 1;
    L17:
        int r6 = 0;
    L18:
        if (r6 >= r5) goto L30;
        int r7 = this.pos;
        int r8 = r7 + 1;
        this.pos = r8;
        if (r8 == this.length) goto L28;
        if (this.chars[r8] != '\\') goto L28;
        int r9 = r7 + 2;
        this.pos = r9;
        int r10 = getByte(r9);
        this.pos++;
        if ((r10 & 192) != 128) goto L26;
        r4 = (r4 << 6) + (r10 & 63);
        r6 = r6 + 1;
        goto L18
    L26:
        return '?';
    L28:
        return '?';
    L30:
        return (char) r4;
    L14:
        if (r3 > 239) goto L16;
        r4 = r3 & 15;
        r5 = 2;
        goto L17
    L16:
        r4 = r3 & 7;
        r5 = 3;
        goto L17
    }

    private String hexAV() {
        int r3 = this.pos;
        if ((r3 + 4) >= this.length) goto L41;
        this.beg = r3;
        this.pos = r3 + 1;
    L5:
        int r4 = this.pos;
        if (r4 == this.length) goto L28;
        char[] r5 = this.chars;
        char r6 = r5[r4];
        if (r6 == '+') goto L28;
        if (r6 == ',') goto L28;
        if (r6 == ';') goto L28;
        if (r6 == ' ') goto L16;
        if (r6 < 'A') goto L27;
        if (r6 > 'F') goto L27;
        r5[r4] = (char) (r6 + TokenParser.SP);
    L27:
        this.pos = r4 + 1;
        goto L5
    L16:
        this.end = r4;
        this.pos = r4 + 1;
    L17:
        int r7 = this.pos;
        if (r7 >= this.length) goto L29;
        if (this.chars[r7] != ' ') goto L29;
        this.pos = r7 + 1;
    L29:
        int r8 = this.end;
        int r9 = this.beg;
        int r10 = r8 - r9;
        if (r10 < 5) goto L39;
        if ((r10 & 1) == 0) goto L39;
        int r11 = r10 / 2;
        byte[] r12 = new byte[r11];
        int r13 = r9 + 1;
        int r14 = 0;
    L34:
        if (r14 >= r11) goto L37;
        r12[r14] = (byte) getByte(r13);
        r13 = r13 + 2;
        r14 = r14 + 1;
        goto L34
    L37:
        return new String(this.chars, this.beg, r10);
    L39:
        throw new IllegalStateException("Unexpected end of DN: " + this.dn);
    L28:
        this.end = r4;
        goto L29
    L41:
        throw new IllegalStateException("Unexpected end of DN: " + this.dn);
    }

    private String nextAT() {
    L2:
        int r3 = this.pos;
        int r4 = this.length;
        if (r3 >= r4) goto L7;
        if (this.chars[r3] != ' ') goto L7;
        this.pos = r3 + 1;
    L7:
        if (r3 != r4) goto L10;
        return null;
    L10:
        this.beg = r3;
        this.pos = r3 + 1;
    L11:
        int r5 = this.pos;
        int r6 = this.length;
        if (r5 >= r6) goto L18;
        char r7 = this.chars[r5];
        if (r7 == '=') goto L18;
        if (r7 == ' ') goto L18;
        this.pos = r5 + 1;
    L18:
        if (r5 >= r6) goto L59;
        this.end = r5;
        if (this.chars[r5] != ' ') goto L33;
    L21:
        int r8 = this.pos;
        int r9 = this.length;
        if (r8 >= r9) goto L28;
        char r10 = this.chars[r8];
        if (r10 == '=') goto L28;
        if (r10 != ' ') goto L28;
        this.pos = r8 + 1;
    L28:
        if (this.chars[r8] != '=') goto L32;
        if (r8 != r9) goto L33;
    L32:
        throw new IllegalStateException("Unexpected end of DN: " + this.dn);
    L33:
        this.pos++;
    L34:
        int r11 = this.pos;
        if (r11 >= this.length) goto L39;
        if (this.chars[r11] != ' ') goto L39;
        this.pos = r11 + 1;
    L39:
        int r12 = this.end;
        int r13 = this.beg;
        if ((r12 - r13) <= 4) goto L56;
        char[] r14 = this.chars;
        if (r14[r13 + 3] != '.') goto L56;
        char r15 = r14[r13];
        if (r15 == 'O') goto L48;
        if (r15 != 'o') goto L56;
    L48:
        if (r14[r13 + 1] == 'I') goto L52;
        if (r14[r13 + 1] != 'i') goto L56;
    L52:
        if (r14[r13 + 2] != 'D') goto L54;
    L55:
        this.beg = r13 + 4;
        goto L56
    L54:
        if (r14[r13 + 2] == 'd') goto L55;
    L56:
        char[] r16 = this.chars;
        int r17 = this.beg;
        return new String(r16, r17, r12 - r17);
    L59:
        throw new IllegalStateException("Unexpected end of DN: " + this.dn);
    }

    private String quotedAV() {
        int r3 = this.pos + 1;
        this.pos = r3;
        this.beg = r3;
        this.end = r3;
    L3:
        int r4 = this.pos;
        if (r4 == this.length) goto L21;
        char[] r5 = this.chars;
        char r6 = r5[r4];
        if (r6 == '\"') goto L7;
        if (r6 != '\\') goto L18;
        r5[this.end] = getEscaped();
    L19:
        this.pos++;
        this.end++;
        goto L3
    L18:
        r5[this.end] = r6;
        goto L19
    L7:
        this.pos = r4 + 1;
    L8:
        int r7 = this.pos;
        if (r7 >= this.length) goto L13;
        if (this.chars[r7] != ' ') goto L13;
        this.pos = r7 + 1;
    L13:
        char[] r8 = this.chars;
        int r9 = this.beg;
        return new String(r8, r9, this.end - r9);
    L21:
        throw new IllegalStateException("Unexpected end of DN: " + this.dn);
    }

    public String findMostSpecific(String r8) {
        this.pos = 0;
        this.beg = 0;
        this.end = 0;
        this.cur = 0;
        this.chars = this.dn.toCharArray();
        String r3 = nextAT();
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = this.pos;
        if (r4 == this.length) goto L7;
        char r5 = this.chars[r4];
        if (r5 != '\"') goto L11;
        String r6 = quotedAV();
    L20:
        if (r8.equalsIgnoreCase(r3) == true) goto L21;
        int r7 = this.pos;
        if (r7 >= this.length) goto L24;
        char r9 = this.chars[r7];
        if (r9 == ',') goto L33;
        if (r9 == ';') goto L33;
        if (r9 == '+') goto L33;
        throw new IllegalStateException("Malformed DN: " + this.dn);
    L33:
        this.pos = r7 + 1;
        r3 = nextAT();
        if (r3 != null) goto L5;
        throw new IllegalStateException("Malformed DN: " + this.dn);
    L24:
        return null;
    L21:
        return r6;
    L11:
        if (r5 == '#') goto L17;
        if (r5 == '+') goto L16;
        if (r5 == ',') goto L16;
        if (r5 == ';') goto L16;
        r6 = escapedAV();
    L16:
        r6 = "";
        goto L20
    L17:
        r6 = hexAV();
        goto L20
    L7:
        return null;
    }

    public List<String> getAllMostSpecificFirst(String r8) {
        this.pos = 0;
        this.beg = 0;
        this.end = 0;
        this.cur = 0;
        this.chars = this.dn.toCharArray();
        List<String> r3 = Collections.EMPTY_LIST;
        String r4 = nextAT();
        if (r4 != null) goto L5;
        return r3;
    L5:
        int r5 = this.pos;
        if (r5 >= this.length) goto L40;
        char r6 = this.chars[r5];
        if (r6 != '\"') goto L10;
        String r7 = quotedAV();
    L19:
        if (r8.equalsIgnoreCase(r4) == true) goto L21;
    L24:
        int r9 = this.pos;
        if (r9 >= this.length) goto L26;
        char r10 = this.chars[r9];
        if (r10 == ',') goto L35;
        if (r10 == ';') goto L35;
        if (r10 == '+') goto L35;
        throw new IllegalStateException("Malformed DN: " + this.dn);
    L35:
        this.pos = r9 + 1;
        r4 = nextAT();
        if (r4 != null) goto L5;
        throw new IllegalStateException("Malformed DN: " + this.dn);
    L26:
        return r3;
    L21:
        if (r3.isEmpty() == false) goto L23;
        r3 = new ArrayList();
    L23:
        r3.add(r7);
        goto L24
    L10:
        if (r6 == '#') goto L16;
        if (r6 == '+') goto L15;
        if (r6 == ',') goto L15;
        if (r6 == ';') goto L15;
        r7 = escapedAV();
    L15:
        r7 = "";
        goto L19
    L16:
        r7 = hexAV();
        goto L19
    L40:
        return r3;
    }
}
