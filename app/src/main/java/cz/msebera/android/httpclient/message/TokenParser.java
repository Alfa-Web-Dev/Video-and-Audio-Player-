package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.util.BitSet;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class TokenParser {
    public static final char CR = '\r';
    public static final char DQUOTE = '\"';
    public static final char ESCAPE = '\\';
    public static final char HT = '\t';
    public static final TokenParser INSTANCE = null;
    public static final char LF = '\n';
    public static final char SP = ' ';

    static {
        INSTANCE = new TokenParser();
    }

    public TokenParser() {
    }

    public static BitSet INIT_BITSET(int... r4) {
        BitSet r3 = new BitSet();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3.set(r4[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public static boolean isWhitespace(char r3) {
        if (r3 != ' ') goto L5;
        return true;
    L5:
        if (r3 != '\t') goto L7;
        return true;
    L7:
        if (r3 != '\r') goto L9;
        return true;
    L9:
        if (r3 == '\n') goto L17;
        return false;
    L17:
        return true;
    }

    public void copyContent(CharArrayBuffer r6, ParserCursor r7, BitSet r8, StringBuilder r9) {
        int r3 = r7.getPos();
        int r4 = r7.getPos();
        int r5 = r7.getUpperBound();
    L3:
        if (r4 >= r5) goto L12;
        char r10 = r6.charAt(r4);
        if (r8 == null) goto L9;
        if (r8.get(r10) == true) goto L12;
    L9:
        if (isWhitespace(r10) == true) goto L12;
        r3 = r3 + 1;
        r9.append(r10);
        r4 = r4 + 1;
    L12:
        r7.updatePos(r3);
    }

    public void copyQuotedContent(CharArrayBuffer r10, ParserCursor r11, StringBuilder r12) {
        if (r11.atEnd() == true) goto L35;
        int r3 = r11.getPos();
        int r4 = r11.getPos();
        int r5 = r11.getUpperBound();
        if (r10.charAt(r3) == '\"') goto L8;
        return;
    L8:
        int r6 = r3 + 1;
        int r7 = r4 + 1;
        boolean r8 = false;
    L9:
        if (r7 >= r5) goto L26;
        char r9 = r10.charAt(r7);
        if (r8 == false) goto L16;
        if (r9 == '\"') goto L15;
        if (r9 == '\\') goto L15;
        r12.append(ESCAPE);
    L15:
        r12.append(r9);
        r8 = false;
    L25:
        r7 = r7 + 1;
        r6 = r6 + 1;
        goto L9
    L16:
        if (r9 == '\"') goto L17;
        if (r9 != '\\') goto L21;
        r8 = true;
        goto L25
    L21:
        if (r9 == '\r') goto L25;
        if (r9 == '\n') goto L25;
        r12.append(r9);
        goto L25
    L17:
        r6 = r6 + 1;
    L26:
        r11.updatePos(r6);
        return;
    }

    public void copyUnquotedContent(CharArrayBuffer r6, ParserCursor r7, BitSet r8, StringBuilder r9) {
        int r3 = r7.getPos();
        int r4 = r7.getPos();
        int r5 = r7.getUpperBound();
    L3:
        if (r4 >= r5) goto L14;
        char r10 = r6.charAt(r4);
        if (r8 == null) goto L9;
        if (r8.get(r10) == true) goto L14;
    L9:
        if (isWhitespace(r10) == true) goto L14;
        if (r10 == '\"') goto L14;
        r3 = r3 + 1;
        r9.append(r10);
        r4 = r4 + 1;
    L14:
        r7.updatePos(r3);
    }

    public String parseToken(CharArrayBuffer r6, ParserCursor r7, BitSet r8) {
        StringBuilder r3 = new StringBuilder();
    L3:
        boolean r4 = false;
    L5:
        if (r7.atEnd() == true) goto L20;
        char r5 = r6.charAt(r7.getPos());
        if (r8 == null) goto L12;
        if (r8.get(r5) == true) goto L20;
    L12:
        if (isWhitespace(r5) == false) goto L14;
        skipWhiteSpace(r6, r7);
        r4 = true;
        goto L5
    L14:
        if (r4 == false) goto L18;
        if (r3.length() <= 0) goto L18;
        r3.append(SP);
    L18:
        copyContent(r6, r7, r8, r3);
    L20:
        return r3.toString();
    }

    public String parseValue(CharArrayBuffer r7, ParserCursor r8, BitSet r9) {
        StringBuilder r3 = new StringBuilder();
    L3:
        boolean r4 = false;
    L5:
        if (r8.atEnd() == true) goto L27;
        char r5 = r7.charAt(r8.getPos());
        if (r9 == null) goto L12;
        if (r9.get(r5) == true) goto L27;
    L12:
        if (isWhitespace(r5) == false) goto L15;
        skipWhiteSpace(r7, r8);
        r4 = true;
        goto L5
    L15:
        if (r5 == '\"') goto L16;
        if (r4 == true) goto L23;
    L25:
        copyUnquotedContent(r7, r8, r9, r3);
        goto L3
    L23:
        if (r3.length() <= 0) goto L25;
        r3.append(SP);
        goto L25
    L16:
        if (r4 == true) goto L18;
    L20:
        copyQuotedContent(r7, r8, r3);
        goto L3
    L18:
        if (r3.length() <= 0) goto L20;
        r3.append(SP);
    L27:
        return r3.toString();
    }

    public void skipWhiteSpace(CharArrayBuffer r5, ParserCursor r6) {
        int r3 = r6.getPos();
        int r4 = r6.getPos();
        int r7 = r6.getUpperBound();
    L3:
        if (r4 >= r7) goto L8;
        if (isWhitespace(r5.charAt(r4)) == false) goto L8;
        r3 = r3 + 1;
        r4 = r4 + 1;
    L8:
        r6.updatePos(r3);
    }
}
