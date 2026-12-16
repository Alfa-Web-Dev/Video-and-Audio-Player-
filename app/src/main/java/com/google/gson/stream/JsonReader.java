package com.google.gson.stream;

import com.google.gson.Strictness;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.TroubleshootingGuide;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class JsonReader implements Closeable {
    static final int BUFFER_SIZE = 1024;
    static final int DEFAULT_NESTING_LIMIT = 255;
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 17;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 15;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 16;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    private final char[] buffer;
    private final Reader in;
    private int limit;
    private int lineNumber;
    private int lineStart;
    private int nestingLimit;
    private int[] pathIndices;
    private String[] pathNames;
    int peeked;
    private long peekedLong;
    private int peekedNumberLength;
    private String peekedString;
    private int pos;
    private int[] stack;
    private int stackSize;
    private Strictness strictness;

    static {
        JsonReaderInternalAccess.INSTANCE = new AnonymousClass1();
    }

    public JsonReader(Reader r5) {
        this.strictness = Strictness.LEGACY_STRICT;
        this.nestingLimit = 255;
        this.buffer = new char[1024];
        this.pos = 0;
        this.limit = 0;
        this.lineNumber = 0;
        this.lineStart = 0;
        this.peeked = 0;
        int[] r3 = new int[32];
        this.stack = r3;
        this.stackSize = 1;
        r3[0] = 6;
        this.pathNames = new String[32];
        this.pathIndices = new int[32];
        Objects.requireNonNull(r5, "in == null");
        this.in = r5;
    }

    static /* synthetic */ IllegalStateException access$000(JsonReader r3, String r4) throws IOException {
        return r3.unexpectedTokenError(r4);
    }

    private void checkLenient() throws MalformedJsonException {
        if (this.strictness != Strictness.LENIENT) goto L6;
        return;
    L6:
        throw syntaxError("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
    }

    private void consumeNonExecutePrefix() throws IOException {
        nextNonWhitespace(true);
        int r3 = this.pos;
        this.pos = r3 - 1;
        if ((r3 + 4) > this.limit) goto L5;
    L7:
        int r4 = this.pos;
        char[] r5 = this.buffer;
        if (r5[r4] == ')') goto L10;
        return;
    L10:
        if (r5[r4 + 1] == ']') goto L12;
        return;
    L12:
        if (r5[r4 + 2] == '}') goto L14;
        return;
    L14:
        if (r5[r4 + 3] == '\'') goto L16;
        return;
    L16:
        if (r5[r4 + 4] != '\n') goto L25;
        this.pos = r4 + 5;
        return;
    L25:
        return;
    L5:
        if (fillBuffer(5) == true) goto L7;
    }

    private boolean fillBuffer(int r8) throws IOException {
        char[] r3 = this.buffer;
        int r4 = this.lineStart;
        int r5 = this.pos;
        this.lineStart = r4 - r5;
        int r6 = this.limit;
        if (r6 == r5) goto L5;
        int r7 = r6 - r5;
        this.limit = r7;
        System.arraycopy(r3, r5, r3, 0, r7);
    L6:
        this.pos = 0;
    L7:
        Reader r9 = this.in;
        int r10 = this.limit;
        int r11 = r9.read(r3, r10, r3.length - r10);
        if (r11 == (-1)) goto L19;
        int r12 = this.limit + r11;
        this.limit = r12;
        if (this.lineNumber != 0) goto L17;
        int r13 = this.lineStart;
        if (r13 != 0) goto L17;
        if (r12 <= 0) goto L17;
        if (r3[0] != 65279) goto L17;
        this.pos++;
        this.lineStart = r13 + 1;
        r8 = r8 + 1;
    L17:
        if (r12 < r8) goto L7;
        return true;
    L19:
        return false;
    L5:
        this.limit = 0;
        goto L6
    }

    private String getPath(boolean r5) {
        StringBuilder r3 = new StringBuilder();
        r3.append('$');
        int r4 = 0;
    L3:
        int r6 = this.stackSize;
        if (r4 >= r6) goto L21;
        int r7 = this.stack[r4];
        switch(r7) {
            case 1: goto L12;
            case 2: goto L12;
            case 3: goto L9;
            case 4: goto L9;
            case 5: goto L9;
            case 6: goto L19;
            case 7: goto L19;
            case 8: goto L19;
            default: goto L8;
        };
    L9:
        r3.append('.');
        String r8 = this.pathNames[r4];
        if (r8 == null) goto L19;
        r3.append(r8);
        goto L19
    L12:
        int r9 = this.pathIndices[r4];
        if (r5 == false) goto L18;
        if (r9 <= 0) goto L18;
        if (r4 != (r6 - 1)) goto L18;
        r9 = r9 - 1;
    L18:
        r3.append('[');
        r3.append(r9);
        r3.append(']');
        goto L19
    L8:
        throw new AssertionError("Unknown scope value: " + r7);
    L19:
        r4 = r4 + 1;
        goto L3
    L21:
        return r3.toString();
    }

    private boolean isLiteral(char r3) throws IOException {
        if (r3 != '\t') goto L5;
        return false;
    L5:
        if (r3 != '\n') goto L7;
        return false;
    L7:
        if (r3 != '\f') goto L9;
        return false;
    L9:
        if (r3 != '\r') goto L11;
        return false;
    L11:
        if (r3 != ' ') goto L13;
        return false;
    L13:
        if (r3 != '#') goto L15;
    L31:
        checkLenient();
        return false;
    L15:
        if (r3 != ',') goto L17;
        return false;
    L17:
        if (r3 == '/') goto L31;
        if (r3 == '=') goto L31;
        if (r3 != '{') goto L23;
        return false;
    L23:
        if (r3 != '}') goto L25;
        return false;
    L25:
        if (r3 != ':') goto L27;
        return false;
    L27:
        if (r3 == ';') goto L31;
        switch(r3) {
            case 91: goto L43;
            case 92: goto L31;
            case 93: goto L43;
            default: goto L29;
        };
    L29:
        return true;
    L43:
        return false;
    }

    private int nextNonWhitespace(boolean r9) throws IOException {
        char[] r3 = this.buffer;
        int r4 = this.pos;
        int r5 = this.limit;
    L4:
        if (r4 != r5) goto L13;
        this.pos = r4;
        if (fillBuffer(1) == false) goto L7;
        r4 = this.pos;
        r5 = this.limit;
        goto L13
    L7:
        if (r9 == true) goto L11;
        return -1;
    L11:
        throw new EOFException("End of input" + locationString());
    L13:
        int r6 = r4 + 1;
        char r7 = r3[r4];
        if (r7 == '\n') goto L15;
        if (r7 == ' ') goto L45;
        if (r7 == '\r') goto L45;
        if (r7 == '\t') goto L45;
        if (r7 == '/') goto L25;
        if (r7 != '#') goto L43;
        this.pos = r6;
        checkLenient();
        skipToEndOfLine();
        r4 = this.pos;
        r5 = this.limit;
        goto L4
    L43:
        this.pos = r6;
        return r7;
    L25:
        this.pos = r6;
        if (r6 != r5) goto L30;
        this.pos = r4;
        boolean r8 = fillBuffer(2);
        this.pos++;
        if (r8 == true) goto L30;
    L33:
        return r7;
    L30:
        checkLenient();
        int r10 = this.pos;
        char r11 = r3[r10];
        if (r11 != '*') goto L32;
        this.pos = r10 + 1;
        if (skipTo("*/") == false) goto L39;
        r4 = this.pos + 2;
        r5 = this.limit;
        goto L4
    L39:
        throw syntaxError("Unterminated comment");
    L32:
        if (r11 != '/') goto L33;
        this.pos = r10 + 1;
        skipToEndOfLine();
        r4 = this.pos;
        r5 = this.limit;
    L45:
        r4 = r6;
        goto L4
    L15:
        this.lineNumber++;
        this.lineStart = r6;
        goto L45
    }

    private String nextQuotedValue(char r11) throws IOException {
        char[] r3 = this.buffer;
        StringBuilder r4 = null;
    L3:
        int r5 = this.pos;
        int r6 = this.limit;
    L4:
        int r7 = r6;
        int r8 = r5;
    L6:
        if (r5 >= r7) goto L31;
        int r9 = r5 + 1;
        char r10 = r3[r5];
        if (this.strictness == Strictness.STRICT) goto L10;
    L14:
        if (r10 == r11) goto L15;
        if (r10 == '\\') goto L23;
        if (r10 != '\n') goto L30;
        this.lineNumber++;
        this.lineStart = r9;
    L30:
        r5 = r9;
        goto L6
    L23:
        this.pos = r9;
        int r12 = r9 - r8;
        int r13 = r12 - 1;
        if (r4 != null) goto L26;
        r4 = new StringBuilder(Math.max(r12 * 2, 16));
    L26:
        r4.append(r3, r8, r13);
        r4.append(readEscapeCharacter());
        r5 = this.pos;
        r6 = this.limit;
        goto L4
    L15:
        this.pos = r9;
        int r14 = (r9 - r8) - 1;
        if (r4 == null) goto L18;
        r4.append(r3, r8, r14);
        return r4.toString();
    L18:
        return new String(r3, r8, r14);
    L10:
        if (r10 >= ' ') goto L14;
        throw syntaxError("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
    L31:
        if (r4 != null) goto L33;
        r4 = new StringBuilder(Math.max((r5 - r8) * 2, 16));
    L33:
        r4.append(r3, r8, r5 - r8);
        this.pos = r5;
        if (fillBuffer(1) == true) goto L3;
        throw syntaxError("Unterminated string");
    }

    private String nextUnquotedValue() throws IOException {
        StringBuilder r3 = null;
        int r4 = 0;
    L3:
        int r5 = 0;
    L4:
        int r6 = this.pos;
        if ((r6 + r5) < this.limit) goto L6;
        if (r5 >= this.buffer.length) goto L41;
        if (fillBuffer(r5 + 1) == true) goto L4;
    L40:
        r4 = r5;
    L45:
        if (r3 != null) goto L47;
        String r7 = new String(this.buffer, this.pos, r4);
    L48:
        this.pos += r4;
        return r7;
    L47:
        r3.append(this.buffer, this.pos, r4);
        r7 = r3.toString();
        goto L48
    L41:
        if (r3 != null) goto L43;
        r3 = new StringBuilder(Math.max(r5, 16));
    L43:
        r3.append(this.buffer, this.pos, r5);
        this.pos += r5;
        if (fillBuffer(1) == true) goto L3;
    L6:
        char r8 = this.buffer[r6 + r5];
        if (r8 == '\t') goto L40;
        if (r8 == '\n') goto L40;
        if (r8 == '\f') goto L40;
        if (r8 == '\r') goto L40;
        if (r8 == ' ') goto L40;
        if (r8 == '#') goto L34;
        if (r8 == ',') goto L40;
        if (r8 == '/') goto L34;
        if (r8 == '=') goto L34;
        if (r8 == '{') goto L40;
        if (r8 == '}') goto L40;
        if (r8 == ':') goto L40;
        if (r8 == ';') goto L34;
        switch(r8) {
            case 91: goto L40;
            case 92: goto L34;
            case 93: goto L40;
            default: goto L33;
        };
    L33:
        r5 = r5 + 1;
    L34:
        checkLenient();
        goto L40
    }

    private int peekKeyword() throws IOException {
        char r3 = this.buffer[this.pos];
        if (r3 != 't') goto L5;
    L20:
        String r4 = "true";
        String r5 = "TRUE";
        int r6 = 5;
    L22:
        if (this.strictness == Strictness.STRICT) goto L24;
        boolean r7 = true;
    L25:
        int r8 = r4.length();
        int r9 = 0;
    L26:
        if (r9 >= r8) goto L41;
        if ((this.pos + r9) >= this.limit) goto L30;
    L32:
        char r10 = this.buffer[this.pos + r9];
        if (r10 == r4.charAt(r9)) goto L39;
        if (r7 == false) goto L38;
        if (r10 == r5.charAt(r9)) goto L39;
    L38:
        return 0;
    L39:
        r9 = r9 + 1;
        goto L26
    L30:
        if (fillBuffer(r9 + 1) == true) goto L32;
        return 0;
    L41:
        if ((this.pos + r8) < this.limit) goto L45;
        if (fillBuffer(r8 + 1) == true) goto L45;
    L47:
        this.pos += r8;
        this.peeked = r6;
        return r6;
    L45:
        if (isLiteral(this.buffer[this.pos + r8]) == false) goto L47;
        return 0;
    L24:
        r7 = false;
        goto L25
    L5:
        if (r3 == 'T') goto L20;
        if (r3 != 'f') goto L10;
    L19:
        r4 = "false";
        r5 = "FALSE";
        r6 = 6;
        goto L22
    L10:
        if (r3 == 'F') goto L19;
        if (r3 != 'n') goto L15;
    L18:
        r4 = "null";
        r5 = "NULL";
        r6 = 7;
        goto L22
    L15:
        if (r3 == 'N') goto L18;
        return 0;
    }

    private int peekNumber() throws IOException {
        char[] r3 = this.buffer;
        int r4 = this.pos;
        int r5 = this.limit;
        int r6 = 0;
        int r8 = 0;
        char r9 = 0;
        boolean r13 = false;
        int r10 = 1;
        long r11 = 0;
    L3:
        char r7 = 2;
        if ((r4 + r8) == r5) goto L6;
    L12:
        char r14 = r3[r4 + r8];
        int r18 = r6;
        if (r14 != '+') goto L15;
        r7 = 6;
        if (r9 != 5) goto L95;
    L50:
        r9 = r7;
    L94:
        r8 = r8 + 1;
        r6 = r18;
        goto L3
    L95:
        return r18;
    L15:
        if (r14 != 'E') goto L17;
    L85:
        if (r9 != 2) goto L87;
    L90:
        r9 = 5;
        goto L94
    L87:
        if (r9 == 4) goto L90;
        return r18;
    L17:
        if (r14 == 'e') goto L85;
        if (r14 != '-') goto L21;
        r7 = 6;
        if (r9 != 0) goto L82;
        r9 = 1;
        r13 = true;
        goto L94
    L82:
        if (r9 == 5) goto L50;
        return r18;
    L21:
        if (r14 != '.') goto L23;
        if (r9 != 2) goto L78;
        r9 = 3;
        goto L94
    L78:
        return r18;
    L23:
        if (r14 < '0') goto L52;
        if (r14 > '9') goto L52;
        if (r9 == 1) goto L49;
        if (r9 == 0) goto L49;
        if (r9 == 2) goto L32;
        if (r9 != 3) goto L45;
        r9 = 4;
        goto L94
    L45:
        if (r9 != 5) goto L47;
    L48:
        r9 = 7;
        goto L94
    L47:
        if (r9 != 6) goto L94;
    L32:
        if (r11 == 0) goto L33;
        long r12 = (10 * r11) - ((long) (r14 - '0'));
        if (r11 > MIN_INCOMPLETE_INTEGER) goto L41;
        if (r11 == MIN_INCOMPLETE_INTEGER) goto L38;
    L40:
        int r15 = r18;
    L42:
        r10 = r10 & r15;
        r11 = r12;
        goto L94
    L38:
        if (r12 >= r11) goto L40;
    L41:
        r15 = 1;
        goto L42
    L33:
        return r18;
    L49:
        r11 = -(r14 - '0');
    L52:
        if (isLiteral(r14) == true) goto L75;
    L53:
        if (r9 != 2) goto L66;
        if (r10 == 0) goto L66;
        if (r11 != Long.MIN_VALUE) goto L59;
        if (r13 == false) goto L66;
    L59:
        if (r11 != 0) goto L61;
        if (r13 == true) goto L66;
    L61:
        if (r13 == true) goto L64;
        r11 = -r11;
    L64:
        this.peekedLong = r11;
        this.pos += r8;
        this.peeked = 15;
        return 15;
    L66:
        if (r9 != 2) goto L68;
    L73:
        this.peekedNumberLength = r8;
        this.peeked = 16;
        return 16;
    L68:
        if (r9 == 4) goto L73;
        if (r9 == 7) goto L73;
        return r18;
    L75:
        return r18;
    L6:
        if (r8 == r3.length) goto L7;
        if (fillBuffer(r8 + 1) == false) goto L10;
        r4 = this.pos;
        r5 = this.limit;
        goto L12
    L10:
        r18 = r6;
        goto L53
    L7:
        return r6;
    }

    private void push(int r4) throws MalformedJsonException {
        int r3 = this.stackSize;
        if ((r3 - 1) >= this.nestingLimit) goto L10;
        int[] r5 = this.stack;
        if (r3 != r5.length) goto L7;
        int r6 = r3 * 2;
        this.stack = Arrays.copyOf(r5, r6);
        this.pathIndices = Arrays.copyOf(this.pathIndices, r6);
        this.pathNames = (String[]) Arrays.copyOf(this.pathNames, r6);
    L7:
        int[] r7 = this.stack;
        int r8 = this.stackSize;
        this.stackSize = r8 + 1;
        r7[r8] = r4;
        return;
    L10:
        throw new MalformedJsonException("Nesting limit " + this.nestingLimit + " reached" + locationString());
    }

    private char readEscapeCharacter() throws IOException {
        if (this.pos == this.limit) goto L5;
    L9:
        char[] r3 = this.buffer;
        int r4 = this.pos;
        int r5 = r4 + 1;
        this.pos = r5;
        char r6 = r3[r4];
        if (r6 == '\n') goto L72;
        if (r6 != '\"') goto L14;
    L76:
        return r6;
    L14:
        if (r6 == '\'') goto L75;
        if (r6 == '/') goto L76;
        if (r6 == '\\') goto L76;
        if (r6 != 'b') goto L22;
        return '\b';
    L22:
        if (r6 != 'f') goto L24;
        return '\f';
    L24:
        if (r6 != 'n') goto L26;
        return '\n';
    L26:
        if (r6 != 'r') goto L28;
        return TokenParser.CR;
    L28:
        if (r6 != 't') goto L30;
        return '\t';
    L30:
        if (r6 != 'u') goto L61;
        if ((r4 + 5) > this.limit) goto L34;
    L38:
        int r7 = this.pos;
        int r8 = r7 + 4;
        int r9 = 0;
    L39:
        if (r7 >= r8) goto L58;
        char r10 = this.buffer[r7];
        int r11 = r9 << 4;
        if (r10 < '0') goto L47;
        if (r10 > '9') goto L47;
        int r12 = r10 - '0';
    L45:
        r9 = r11 + r12;
        r7 = r7 + 1;
    L47:
        if (r10 < 'a') goto L51;
        if (r10 > 'f') goto L51;
        r12 = r10 - 'W';
    L51:
        if (r10 < 'A') goto L57;
        if (r10 > 'F') goto L57;
        r12 = r10 - '7';
    L57:
        throw syntaxError("Malformed Unicode escape \\u" + new String(this.buffer, this.pos, 4));
    L58:
        this.pos += 4;
        return (char) r9;
    L34:
        if (fillBuffer(4) == true) goto L38;
        throw syntaxError("Unterminated escape sequence");
    L61:
        throw syntaxError("Invalid escape sequence");
    L75:
        if (this.strictness != Strictness.STRICT) goto L76;
        throw syntaxError("Invalid escaped character \"'\" in strict mode");
    L72:
        if (this.strictness == Strictness.STRICT) goto L80;
        this.lineNumber++;
        this.lineStart = r5;
        goto L75
    L80:
        throw syntaxError("Cannot escape a newline character in strict mode");
    L5:
        if (fillBuffer(1) == true) goto L9;
        throw syntaxError("Unterminated escape sequence");
    }

    private void skipQuotedValue(char r7) throws IOException {
        char[] r3 = this.buffer;
    L3:
        int r4 = this.pos;
        int r5 = this.limit;
    L5:
        if (r4 >= r5) goto L17;
        int r6 = r4 + 1;
        char r8 = r3[r4];
        if (r8 == r7) goto L8;
        if (r8 == '\\') goto L12;
        if (r8 != '\n') goto L16;
        this.lineNumber++;
        this.lineStart = r6;
    L16:
        r4 = r6;
        goto L5
    L12:
        this.pos = r6;
        readEscapeCharacter();
        r4 = this.pos;
        r5 = this.limit;
        goto L5
    L8:
        this.pos = r6;
        return;
    L17:
        this.pos = r4;
        if (fillBuffer(1) == true) goto L3;
        throw syntaxError("Unterminated string");
    }

    private boolean skipTo(String r7) throws IOException {
        int r3 = r7.length();
    L3:
        int r4 = 0;
        if ((this.pos + r3) > this.limit) goto L6;
    L9:
        char[] r5 = this.buffer;
        int r6 = this.pos;
        if (r5[r6] != '\n') goto L12;
        this.lineNumber++;
        this.lineStart = r6 + 1;
    L15:
        this.pos++;
    L12:
        if (r4 >= r3) goto L17;
        if (this.buffer[this.pos + r4] != r7.charAt(r4)) goto L15;
        r4 = r4 + 1;
        goto L12
    L17:
        return true;
    L6:
        if (fillBuffer(r3) == true) goto L9;
        return false;
    }

    private void skipToEndOfLine() throws IOException {
    L3:
        if (this.pos >= this.limit) goto L5;
    L6:
        char[] r3 = this.buffer;
        int r4 = this.pos;
        int r5 = r4 + 1;
        this.pos = r5;
        char r6 = r3[r4];
        if (r6 == '\n') goto L8;
        if (r6 != '\r') goto L3;
        return;
    L8:
        this.lineNumber++;
        this.lineStart = r5;
        return;
    L5:
        if (fillBuffer(1) == true) goto L6;
    }

    private void skipUnquotedValue() throws IOException {
    L2:
        int r3 = 0;
    L3:
        int r4 = this.pos;
        if ((r4 + r3) >= this.limit) goto L36;
        char r5 = this.buffer[r4 + r3];
        if (r5 == '\t') goto L34;
        if (r5 == '\n') goto L34;
        if (r5 == '\f') goto L34;
        if (r5 == '\r') goto L34;
        if (r5 == ' ') goto L34;
        if (r5 == '#') goto L33;
        if (r5 == ',') goto L34;
        if (r5 == '/') goto L33;
        if (r5 == '=') goto L33;
        if (r5 == '{') goto L34;
        if (r5 == '}') goto L34;
        if (r5 == ':') goto L34;
        if (r5 == ';') goto L33;
        switch(r5) {
            case 91: goto L34;
            case 92: goto L33;
            case 93: goto L34;
            default: goto L32;
        };
    L32:
        r3 = r3 + 1;
    L33:
        checkLenient();
    L34:
        this.pos += r3;
        return;
    L36:
        this.pos = r4 + r3;
        if (fillBuffer(1) == true) goto L2;
    }

    private MalformedJsonException syntaxError(String r3) throws MalformedJsonException {
        throw new MalformedJsonException(r3 + locationString() + "\nSee " + TroubleshootingGuide.createUrl("malformed-json"));
    }

    private IllegalStateException unexpectedTokenError(String r5) throws IOException {
        if (peek() != JsonToken.NULL) goto L5;
        String r3 = "adapter-not-null-safe";
    L7:
        return new IllegalStateException("Expected " + r5 + " but was " + peek() + locationString() + "\nSee " + TroubleshootingGuide.createUrl(r3));
    L5:
        r3 = "unexpected-json-structure";
        goto L7
    }

    public void beginArray() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 3) goto L10;
        push(1);
        this.pathIndices[this.stackSize - 1] = 0;
        this.peeked = 0;
        return;
    L10:
        throw unexpectedTokenError("BEGIN_ARRAY");
    }

    public void beginObject() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 1) goto L10;
        push(3);
        this.peeked = 0;
        return;
    L10:
        throw unexpectedTokenError("BEGIN_OBJECT");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.peeked = 0;
        this.stack[0] = 8;
        this.stackSize = 1;
        this.in.close();
    }

    int doPeek() throws IOException {
        int[] r3 = this.stack;
        int r4 = this.stackSize;
        int r5 = r3[r4 - 1];
        if (r5 != 1) goto L5;
        r3[r4 - 1] = 2;
    L46:
        int r6 = nextNonWhitespace(true);
        if (r6 == 34) goto L84;
        if (r6 == 39) goto L82;
        if (r6 == 44) goto L75;
        if (r6 == 59) goto L75;
        if (r6 == 91) goto L73;
        if (r6 != 93) goto L55;
        if (r5 != 1) goto L75;
        this.peeked = 4;
        return 4;
    L55:
        if (r6 == 123) goto L68;
        this.pos--;
        int r7 = peekKeyword();
        if (r7 == 0) goto L59;
        return r7;
    L59:
        int r8 = peekNumber();
        if (r8 == 0) goto L63;
        return r8;
    L63:
        if (isLiteral(this.buffer[this.pos]) == false) goto L67;
        checkLenient();
        this.peeked = 10;
        return 10;
    L67:
        throw syntaxError("Expected value");
    L68:
        this.peeked = 1;
        return 1;
    L73:
        this.peeked = 3;
        return 3;
    L75:
        if (r5 == 1) goto L80;
        if (r5 == 2) goto L80;
        throw syntaxError("Unexpected value");
    L80:
        checkLenient();
        this.pos--;
        this.peeked = 7;
        return 7;
    L82:
        checkLenient();
        this.peeked = 8;
        return 8;
    L84:
        this.peeked = 9;
        return 9;
    L5:
        if (r5 != 2) goto L16;
        int r9 = nextNonWhitespace(true);
        if (r9 == 44) goto L46;
        if (r9 == 59) goto L14;
        if (r9 != 93) goto L13;
        this.peeked = 4;
        return 4;
    L13:
        throw syntaxError("Unterminated array");
    L14:
        checkLenient();
        goto L46
    L16:
        if (r5 == 3) goto L88;
        if (r5 == 5) goto L88;
        if (r5 != 4) goto L34;
        r3[r4 - 1] = 5;
        int r10 = nextNonWhitespace(true);
        if (r10 == 58) goto L46;
        if (r10 != 61) goto L32;
        checkLenient();
        if (this.pos >= this.limit) goto L27;
    L28:
        char[] r11 = this.buffer;
        int r12 = this.pos;
        if (r11[r12] != '>') goto L46;
        this.pos = r12 + 1;
        goto L46
    L27:
        if (fillBuffer(1) == false) goto L46;
    L32:
        throw syntaxError("Expected ':'");
    L34:
        if (r5 == 6) goto L36;
        if (r5 == 7) goto L41;
        if (r5 != 8) goto L46;
        throw new IllegalStateException("JsonReader is closed");
    L41:
        if (nextNonWhitespace(false) != (-1)) goto L44;
        this.peeked = 17;
        return 17;
    L44:
        checkLenient();
        this.pos--;
        goto L46
    L36:
        if (this.strictness != Strictness.LENIENT) goto L38;
        consumeNonExecutePrefix();
    L38:
        this.stack[this.stackSize - 1] = 7;
    L88:
        r3[r4 - 1] = 4;
        if (r5 != 5) goto L99;
        int r13 = nextNonWhitespace(true);
        if (r13 == 44) goto L99;
        if (r13 == 59) goto L98;
        if (r13 != 125) goto L97;
        this.peeked = 2;
        return 2;
    L97:
        throw syntaxError("Unterminated object");
    L98:
        checkLenient();
    L99:
        int r14 = nextNonWhitespace(true);
        if (r14 == 34) goto L117;
        if (r14 != 39) goto L103;
        checkLenient();
        this.peeked = 12;
        return 12;
    L103:
        if (r14 == 125) goto L110;
        checkLenient();
        this.pos--;
        if (isLiteral((char) r14) == false) goto L109;
        this.peeked = 14;
        return 14;
    L109:
        throw syntaxError("Expected name");
    L110:
        if (r5 == 5) goto L114;
        this.peeked = 2;
        return 2;
    L114:
        throw syntaxError("Expected name");
    L117:
        this.peeked = 13;
        return 13;
    }

    public void endArray() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 4) goto L10;
        int r4 = this.stackSize;
        this.stackSize = r4 - 1;
        int[] r5 = this.pathIndices;
        int r6 = r4 - 2;
        r5[r6] = r5[r6] + 1;
        this.peeked = 0;
        return;
    L10:
        throw unexpectedTokenError("END_ARRAY");
    }

    public void endObject() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 2) goto L10;
        int r4 = this.stackSize;
        int r5 = r4 - 1;
        this.stackSize = r5;
        this.pathNames[r5] = null;
        int[] r6 = this.pathIndices;
        int r7 = r4 - 2;
        r6[r7] = r6[r7] + 1;
        this.peeked = 0;
        return;
    L10:
        throw unexpectedTokenError("END_OBJECT");
    }

    public final int getNestingLimit() {
        return this.nestingLimit;
    }

    public String getPreviousPath() {
        return getPath(true);
    }

    public final Strictness getStrictness() {
        return this.strictness;
    }

    public boolean hasNext() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 2) goto L8;
        return false;
    L8:
        if (r3 != 4) goto L10;
        return false;
    L10:
        if (r3 == 17) goto L16;
        return true;
    L16:
        return false;
    }

    public final boolean isLenient() {
        if (this.strictness != Strictness.LENIENT) goto L6;
        return true;
    L6:
        return false;
    }

    String locationString() {
        return " at line " + (this.lineNumber + 1) + " column " + ((this.pos - this.lineStart) + 1) + " path " + getPath();
    }

    public boolean nextBoolean() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 5) goto L10;
        this.peeked = 0;
        int[] r4 = this.pathIndices;
        int r5 = this.stackSize - 1;
        r4[r5] = r4[r5] + 1;
        return true;
    L10:
        if (r3 != 6) goto L14;
        this.peeked = 0;
        int[] r6 = this.pathIndices;
        int r7 = this.stackSize - 1;
        r6[r7] = r6[r7] + 1;
        return false;
    L14:
        throw unexpectedTokenError("a boolean");
    }

    public double nextDouble() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 15) goto L10;
        this.peeked = 0;
        int[] r4 = this.pathIndices;
        int r5 = this.stackSize - 1;
        r4[r5] = r4[r5] + 1;
        return this.peekedLong;
    L10:
        if (r3 != 16) goto L13;
        this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
        this.pos += this.peekedNumberLength;
    L28:
        this.peeked = 11;
        double r6 = Double.parseDouble(this.peekedString);
        if (this.strictness != Strictness.LENIENT) goto L31;
    L37:
        this.peekedString = null;
        this.peeked = 0;
        int[] r7 = this.pathIndices;
        int r8 = this.stackSize - 1;
        r7[r8] = r7[r8] + 1;
        return r6;
    L31:
        if (Double.isNaN(r6) == true) goto L36;
        if (Double.isInfinite(r6) == false) goto L37;
    L36:
        throw syntaxError("JSON forbids NaN and infinities: " + r6);
    L13:
        if (r3 != 8) goto L15;
    L24:
        if (r3 != 8) goto L26;
        char r9 = '\'';
    L27:
        this.peekedString = nextQuotedValue(r9);
        goto L28
    L26:
        r9 = TokenParser.DQUOTE;
        goto L27
    L15:
        if (r3 == 9) goto L24;
        if (r3 != 10) goto L20;
        this.peekedString = nextUnquotedValue();
        goto L28
    L20:
        if (r3 == 11) goto L28;
        throw unexpectedTokenError("a double");
    }

    public int nextInt() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 15) goto L14;
        long r4 = this.peekedLong;
        int r5 = (int) r4;
        if (r4 != r5) goto L12;
        this.peeked = 0;
        int[] r6 = this.pathIndices;
        int r7 = this.stackSize - 1;
        r6[r7] = r6[r7] + 1;
        return r5;
    L12:
        throw new NumberFormatException("Expected an int but was " + this.peekedLong + locationString());
    L14:
        if (r3 != 16) goto L17;
        this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
        this.pos += this.peekedNumberLength;
    L32:
        this.peeked = 11;
        double r8 = Double.parseDouble(this.peekedString);
        int r9 = (int) r8;
        if (r9 != r8) goto L37;
        this.peekedString = null;
        this.peeked = 0;
        int[] r10 = this.pathIndices;
        int r11 = this.stackSize - 1;
        r10[r11] = r10[r11] + 1;
        return r9;
    L37:
        throw new NumberFormatException("Expected an int but was " + this.peekedString + locationString());
    L17:
        if (r3 != 8) goto L19;
    L24:
        if (r3 != 10) goto L26;
        this.peekedString = nextUnquotedValue();
    L39:
        int r12 = Integer.parseInt(this.peekedString);     // Catch: NumberFormatException -> L38
        this.peeked = 0;     // Catch: NumberFormatException -> L38
        int[] r13 = this.pathIndices;     // Catch: NumberFormatException -> L38
        int r14 = this.stackSize - 1;     // Catch: NumberFormatException -> L38
        r13[r14] = r13[r14] + 1;     // Catch: NumberFormatException -> L38
        return r12;
    L26:
        if (r3 != 8) goto L28;
        char r15 = '\'';
    L29:
        this.peekedString = nextQuotedValue(r15);
        goto L39
    L28:
        r15 = TokenParser.DQUOTE;
        goto L29
    L19:
        if (r3 == 9) goto L24;
        if (r3 == 10) goto L24;
        throw unexpectedTokenError("an int");
    }

    public long nextLong() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 15) goto L10;
        this.peeked = 0;
        int[] r4 = this.pathIndices;
        int r5 = this.stackSize - 1;
        r4[r5] = r4[r5] + 1;
        return this.peekedLong;
    L10:
        if (r3 != 16) goto L13;
        this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
        this.pos += this.peekedNumberLength;
    L28:
        this.peeked = 11;
        double r6 = Double.parseDouble(this.peekedString);
        long r7 = (long) r6;
        if (r7 != r6) goto L33;
        this.peekedString = null;
        this.peeked = 0;
        int[] r8 = this.pathIndices;
        int r9 = this.stackSize - 1;
        r8[r9] = r8[r9] + 1;
        return r7;
    L33:
        throw new NumberFormatException("Expected a long but was " + this.peekedString + locationString());
    L13:
        if (r3 != 8) goto L15;
    L20:
        if (r3 != 10) goto L22;
        this.peekedString = nextUnquotedValue();
    L35:
        long r10 = Long.parseLong(this.peekedString);     // Catch: NumberFormatException -> L34
        this.peeked = 0;     // Catch: NumberFormatException -> L34
        int[] r11 = this.pathIndices;     // Catch: NumberFormatException -> L34
        int r12 = this.stackSize - 1;     // Catch: NumberFormatException -> L34
        r11[r12] = r11[r12] + 1;     // Catch: NumberFormatException -> L34
        return r10;
    L22:
        if (r3 != 8) goto L24;
        char r13 = '\'';
    L25:
        this.peekedString = nextQuotedValue(r13);
        goto L35
    L24:
        r13 = TokenParser.DQUOTE;
        goto L25
    L15:
        if (r3 == 9) goto L20;
        if (r3 == 10) goto L20;
        throw unexpectedTokenError("a long");
    }

    public String nextName() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 14) goto L9;
        String r4 = nextUnquotedValue();
    L14:
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = r4;
        return r4;
    L9:
        if (r3 != 12) goto L12;
        r4 = nextQuotedValue('\'');
        goto L14
    L12:
        if (r3 != 13) goto L17;
        r4 = nextQuotedValue(TokenParser.DQUOTE);
        goto L14
    L17:
        throw unexpectedTokenError("a name");
    }

    public void nextNull() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 7) goto L10;
        this.peeked = 0;
        int[] r4 = this.pathIndices;
        int r5 = this.stackSize - 1;
        r4[r5] = r4[r5] + 1;
        return;
    L10:
        throw unexpectedTokenError("null");
    }

    public String nextString() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L6;
        r3 = doPeek();
    L6:
        if (r3 != 10) goto L9;
        String r4 = nextUnquotedValue();
    L23:
        this.peeked = 0;
        int[] r5 = this.pathIndices;
        int r6 = this.stackSize - 1;
        r5[r6] = r5[r6] + 1;
        return r4;
    L9:
        if (r3 != 8) goto L12;
        r4 = nextQuotedValue('\'');
        goto L23
    L12:
        if (r3 != 9) goto L15;
        r4 = nextQuotedValue(TokenParser.DQUOTE);
        goto L23
    L15:
        if (r3 != 11) goto L18;
        r4 = this.peekedString;
        this.peekedString = null;
        goto L23
    L18:
        if (r3 != 15) goto L21;
        r4 = Long.toString(this.peekedLong);
        goto L23
    L21:
        if (r3 != 16) goto L26;
        r4 = new String(this.buffer, this.pos, this.peekedNumberLength);
        this.pos += this.peekedNumberLength;
        goto L23
    L26:
        throw unexpectedTokenError("a string");
    }

    public JsonToken peek() throws IOException {
        int r3 = this.peeked;
        if (r3 != 0) goto L5;
        r3 = doPeek();
    L5:
        switch(r3) {
            case 1: goto L27;
            case 2: goto L25;
            case 3: goto L23;
            case 4: goto L21;
            case 5: goto L19;
            case 6: goto L19;
            case 7: goto L17;
            case 8: goto L15;
            case 9: goto L15;
            case 10: goto L15;
            case 11: goto L15;
            case 12: goto L13;
            case 13: goto L13;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L11;
            case 17: goto L9;
            default: goto L7;
        };
    L7:
        throw new AssertionError();
    L9:
        return JsonToken.END_DOCUMENT;
    L11:
        return JsonToken.NUMBER;
    L13:
        return JsonToken.NAME;
    L15:
        return JsonToken.STRING;
    L17:
        return JsonToken.NULL;
    L19:
        return JsonToken.BOOLEAN;
    L21:
        return JsonToken.END_ARRAY;
    L23:
        return JsonToken.BEGIN_ARRAY;
    L25:
        return JsonToken.END_OBJECT;
    L27:
        return JsonToken.BEGIN_OBJECT;
    }

    @Deprecated
    public final void setLenient(boolean r3) {
        if (r3 == false) goto L4;
        Strictness r4 = Strictness.LENIENT;
    L5:
        setStrictness(r4);
        return;
    L4:
        r4 = Strictness.LEGACY_STRICT;
        goto L5
    }

    public final void setNestingLimit(int r4) {
        if (r4 < 0) goto L6;
        this.nestingLimit = r4;
        return;
    L6:
        throw new IllegalArgumentException("Invalid nesting limit: " + r4);
    }

    public final void setStrictness(Strictness r3) {
        Objects.requireNonNull(r3);
        this.strictness = r3;
    }

    public void skipValue() throws IOException {
        int r3 = 0;
    L3:
        int r4 = this.peeked;
        if (r4 != 0) goto L7;
        r4 = doPeek();
    L7:
        switch(r4) {
            case 1: goto L30;
            case 2: goto L27;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L31;
            case 6: goto L31;
            case 7: goto L31;
            case 8: goto L22;
            case 9: goto L21;
            case 10: goto L20;
            case 11: goto L31;
            case 12: goto L17;
            case 13: goto L14;
            case 14: goto L11;
            case 15: goto L31;
            case 16: goto L10;
            case 17: goto L9;
            default: goto L31;
        };
    L10:
        this.pos += this.peekedNumberLength;
        goto L31
    L11:
        skipUnquotedValue();
        if (r3 != 0) goto L31;
        this.pathNames[this.stackSize - 1] = "<skipped>";
        goto L31
    L14:
        skipQuotedValue(TokenParser.DQUOTE);
        if (r3 != 0) goto L31;
        this.pathNames[this.stackSize - 1] = "<skipped>";
        goto L31
    L17:
        skipQuotedValue('\'');
        if (r3 != 0) goto L31;
        this.pathNames[this.stackSize - 1] = "<skipped>";
        goto L31
    L20:
        skipUnquotedValue();
        goto L31
    L21:
        skipQuotedValue(TokenParser.DQUOTE);
        goto L31
    L22:
        skipQuotedValue('\'');
        goto L31
    L23:
        this.stackSize--;
    L24:
        r3 = r3 - 1;
        goto L31
    L25:
        push(1);
    L26:
        r3 = r3 + 1;
        goto L31
    L27:
        if (r3 != 0) goto L29;
        this.pathNames[this.stackSize - 1] = null;
    L29:
        this.stackSize--;
        goto L24
    L30:
        push(3);
    L31:
        this.peeked = 0;
        if (r3 > 0) goto L3;
        int[] r5 = this.pathIndices;
        int r6 = this.stackSize - 1;
        r5[r6] = r5[r6] + 1;
        return;
    }

    public String toString() {
        return getClass().getSimpleName() + locationString();
    }

    public String getPath() {
        return getPath(false);
    }
}
