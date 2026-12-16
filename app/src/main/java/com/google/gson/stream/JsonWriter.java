package com.google.gson.stream;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.gson.FormattingStyle;
import com.google.gson.Strictness;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class JsonWriter implements Closeable, Flushable {
    private static final String[] HTML_SAFE_REPLACEMENT_CHARS = null;
    private static final String[] REPLACEMENT_CHARS = null;
    private static final Pattern VALID_JSON_NUMBER_PATTERN = null;
    private String deferredName;
    private String formattedColon;
    private String formattedComma;
    private FormattingStyle formattingStyle;
    private boolean htmlSafe;
    private final Writer out;
    private boolean serializeNulls;
    private int[] stack;
    private int stackSize;
    private Strictness strictness;
    private boolean usesEmptyNewlineAndIndent;

    static {
        VALID_JSON_NUMBER_PATTERN = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
        REPLACEMENT_CHARS = new String[128];
        int r3 = 0;
    L4:
        if (r3 > 31) goto L6;
        REPLACEMENT_CHARS[r3] = String.format("\\u%04x", new Object[]{Integer.valueOf(r3)});
        r3 = r3 + 1;
        goto L4
    L6:
        String[] r4 = REPLACEMENT_CHARS;
        r4[34] = "\\\"";
        r4[92] = "\\\\";
        r4[9] = "\\t";
        r4[8] = "\\b";
        r4[10] = "\\n";
        r4[13] = "\\r";
        r4[12] = "\\f";
        String[] r5 = (String[]) r4.clone();
        HTML_SAFE_REPLACEMENT_CHARS = r5;
        r5[60] = "\\u003c";
        r5[62] = "\\u003e";
        r5[38] = "\\u0026";
        r5[61] = "\\u003d";
        r5[39] = "\\u0027";
    }

    public JsonWriter(Writer r3) {
        this.stack = new int[32];
        this.stackSize = 0;
        push(6);
        this.strictness = Strictness.LEGACY_STRICT;
        this.serializeNulls = true;
        Objects.requireNonNull(r3, "out == null");
        this.out = r3;
        setFormattingStyle(FormattingStyle.COMPACT);
    }

    private static boolean alwaysCreatesValidJsonNumber(Class<? extends Number> r3) {
        if (r3 != Integer.class) goto L5;
        return true;
    L5:
        if (r3 != Long.class) goto L7;
        return true;
    L7:
        if (r3 != Byte.class) goto L9;
        return true;
    L9:
        if (r3 != Short.class) goto L11;
        return true;
    L11:
        if (r3 != BigDecimal.class) goto L13;
        return true;
    L13:
        if (r3 != BigInteger.class) goto L15;
        return true;
    L15:
        if (r3 != AtomicInteger.class) goto L17;
        return true;
    L17:
        if (r3 == AtomicLong.class) goto L29;
        return false;
    L29:
        return true;
    }

    private void beforeName() throws IOException {
        int r3 = peek();
        if (r3 != 5) goto L6;
        this.out.write(this.formattedComma);
    L7:
        newline();
        replaceTop(4);
        return;
    L6:
        if (r3 == 3) goto L7;
        throw new IllegalStateException("Nesting problem.");
    }

    private void beforeValue() throws IOException {
        int r3 = peek();
        if (r3 == 1) goto L23;
        if (r3 != 2) goto L6;
        this.out.append(this.formattedComma);
        newline();
        return;
    L6:
        if (r3 != 4) goto L8;
        this.out.append(this.formattedColon);
        replaceTop(5);
        return;
    L8:
        if (r3 == 6) goto L17;
        if (r3 != 7) goto L16;
        if (this.strictness == Strictness.LENIENT) goto L17;
        throw new IllegalStateException("JSON must have only one top-level value.");
    L16:
        throw new IllegalStateException("Nesting problem.");
    L17:
        replaceTop(7);
        return;
    L23:
        replaceTop(2);
        newline();
    }

    @CanIgnoreReturnValue
    private JsonWriter closeScope(int r3, int r4, char r5) throws IOException {
        int r6 = peek();
        if (r6 == r4) goto L9;
        if (r6 == r3) goto L9;
        throw new IllegalStateException("Nesting problem.");
    L9:
        if (this.deferredName != null) goto L16;
        this.stackSize--;
        if (r6 != r4) goto L13;
        newline();
    L13:
        this.out.write(r5);
        return this;
    L16:
        throw new IllegalStateException("Dangling name: " + this.deferredName);
    }

    private void newline() throws IOException {
        if (this.usesEmptyNewlineAndIndent == true) goto L8;
        this.out.write(this.formattingStyle.getNewline());
        int r3 = this.stackSize;
        int r4 = 1;
    L6:
        if (r4 >= r3) goto L10;
        this.out.write(this.formattingStyle.getIndent());
        r4 = r4 + 1;
        goto L6
    L10:
        return;
    }

    @CanIgnoreReturnValue
    private JsonWriter openScope(int r3, char r4) throws IOException {
        beforeValue();
        push(r3);
        this.out.write(r4);
        return this;
    }

    private int peek() {
        int r3 = this.stackSize;
        if (r3 == 0) goto L7;
        return this.stack[r3 - 1];
    L7:
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void push(int r4) {
        int r3 = this.stackSize;
        int[] r5 = this.stack;
        if (r3 != r5.length) goto L5;
        this.stack = Arrays.copyOf(r5, r3 * 2);
    L5:
        int[] r6 = this.stack;
        int r7 = this.stackSize;
        this.stackSize = r7 + 1;
        r6[r7] = r4;
    }

    private void replaceTop(int r3) {
        this.stack[this.stackSize - 1] = r3;
    }

    private void string(String r9) throws IOException {
        if (this.htmlSafe == false) goto L5;
        String[] r3 = HTML_SAFE_REPLACEMENT_CHARS;
    L6:
        this.out.write(34);
        int r4 = r9.length();
        int r5 = 0;
        int r6 = 0;
    L7:
        if (r5 >= r4) goto L23;
        char r7 = r9.charAt(r5);
        if (r7 >= 128) goto L14;
        String r8 = r3[r7];
        if (r8 == null) goto L22;
    L19:
        if (r6 >= r5) goto L21;
        this.out.write(r9, r6, r5 - r6);
    L21:
        this.out.write(r8);
        r6 = r5 + 1;
    L22:
        r5 = r5 + 1;
        goto L7
    L14:
        if (r7 != 8232) goto L17;
        r8 = "\\u2028";
        goto L19
    L17:
        if (r7 != 8233) goto L22;
        r8 = "\\u2029";
        goto L19
    L23:
        if (r6 >= r4) goto L25;
        this.out.write(r9, r6, r4 - r6);
    L25:
        this.out.write(34);
        return;
    L5:
        r3 = REPLACEMENT_CHARS;
        goto L6
    }

    private void writeDeferredName() throws IOException {
        if (this.deferredName == null) goto L6;
        beforeName();
        string(this.deferredName);
        this.deferredName = null;
        return;
    }

    @CanIgnoreReturnValue
    public JsonWriter beginArray() throws IOException {
        writeDeferredName();
        return openScope(1, '[');
    }

    @CanIgnoreReturnValue
    public JsonWriter beginObject() throws IOException {
        writeDeferredName();
        return openScope(3, '{');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
        int r3 = this.stackSize;
        if (r3 > 1) goto L10;
        if (r3 == 1) goto L6;
    L7:
        this.stackSize = 0;
        return;
    L6:
        if (this.stack[r3 - 1] == 7) goto L7;
    L10:
        throw new IOException("Incomplete document");
    }

    @CanIgnoreReturnValue
    public JsonWriter endArray() throws IOException {
        return closeScope(1, 2, ']');
    }

    @CanIgnoreReturnValue
    public JsonWriter endObject() throws IOException {
        return closeScope(3, 5, '}');
    }

    public void flush() throws IOException {
        if (this.stackSize == 0) goto L7;
        this.out.flush();
        return;
    L7:
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final FormattingStyle getFormattingStyle() {
        return this.formattingStyle;
    }

    public final boolean getSerializeNulls() {
        return this.serializeNulls;
    }

    public final Strictness getStrictness() {
        return this.strictness;
    }

    public final boolean isHtmlSafe() {
        return this.htmlSafe;
    }

    public boolean isLenient() {
        if (this.strictness != Strictness.LENIENT) goto L6;
        return true;
    L6:
        return false;
    }

    @CanIgnoreReturnValue
    public JsonWriter jsonValue(String r3) throws IOException {
        if (r3 == null) goto L4;
        writeDeferredName();
        beforeValue();
        this.out.append(r3);
        return this;
    L4:
        return nullValue();
    }

    @CanIgnoreReturnValue
    public JsonWriter name(String r3) throws IOException {
        Objects.requireNonNull(r3, "name == null");
        if (this.deferredName != null) goto L14;
        int r4 = peek();
        if (r4 != 3) goto L7;
    L11:
        this.deferredName = r3;
        return this;
    L7:
        if (r4 == 5) goto L11;
        throw new IllegalStateException("Please begin an object before writing a name.");
    L14:
        throw new IllegalStateException("Already wrote a name, expecting a value.");
    }

    @CanIgnoreReturnValue
    public JsonWriter nullValue() throws IOException {
        if (this.deferredName != null) goto L5;
    L9:
        beforeValue();
        this.out.write("null");
        return this;
    L5:
        if (this.serializeNulls == false) goto L7;
        writeDeferredName();
        goto L9
    L7:
        this.deferredName = null;
        return this;
    }

    public final void setFormattingStyle(FormattingStyle r3) {
        Objects.requireNonNull(r3);
        this.formattingStyle = r3;
        this.formattedComma = ",";
        if (r3.usesSpaceAfterSeparators() == false) goto L7;
        this.formattedColon = ": ";
        if (this.formattingStyle.getNewline().isEmpty() == false) goto L9;
        this.formattedComma = ", ";
    L9:
        if (this.formattingStyle.getNewline().isEmpty() == true) goto L11;
    L13:
        boolean r4 = false;
    L14:
        this.usesEmptyNewlineAndIndent = r4;
        return;
    L11:
        if (this.formattingStyle.getIndent().isEmpty() == false) goto L13;
        r4 = true;
        goto L14
    L7:
        this.formattedColon = ":";
        goto L9
    }

    public final void setHtmlSafe(boolean r3) {
        this.htmlSafe = r3;
    }

    public final void setIndent(String r3) {
        if (r3.isEmpty() == false) goto L6;
        setFormattingStyle(FormattingStyle.COMPACT);
        return;
    L6:
        setFormattingStyle(FormattingStyle.PRETTY.withIndent(r3));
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

    public final void setSerializeNulls(boolean r3) {
        this.serializeNulls = r3;
    }

    public final void setStrictness(Strictness r3) {
        Objects.requireNonNull(r3);
        this.strictness = r3;
    }

    @CanIgnoreReturnValue
    public JsonWriter value(String r3) throws IOException {
        if (r3 == null) goto L4;
        writeDeferredName();
        beforeValue();
        string(r3);
        return this;
    L4:
        return nullValue();
    }

    @CanIgnoreReturnValue
    public JsonWriter value(boolean r3) throws IOException {
        writeDeferredName();
        beforeValue();
        Writer r4 = this.out;
        if (r3 == false) goto L5;
        String r5 = "true";
    L6:
        r4.write(r5);
        return this;
    L5:
        r5 = "false";
        goto L6
    }

    @CanIgnoreReturnValue
    public JsonWriter value(Boolean r3) throws IOException {
        if (r3 == null) goto L4;
        writeDeferredName();
        beforeValue();
        Writer r4 = this.out;
        if (r3.booleanValue() == false) goto L8;
        String r5 = "true";
    L9:
        r4.write(r5);
        return this;
    L8:
        r5 = "false";
        goto L9
    L4:
        return nullValue();
    }

    @CanIgnoreReturnValue
    public JsonWriter value(float r4) throws IOException {
        writeDeferredName();
        if (this.strictness != Strictness.LENIENT) goto L5;
    L11:
        beforeValue();
        this.out.append(Float.toString(r4));
        return this;
    L5:
        if (Float.isNaN(r4) == true) goto L10;
        if (Float.isInfinite(r4) == false) goto L11;
    L10:
        throw new IllegalArgumentException("Numeric values must be finite, but was " + r4);
    }

    @CanIgnoreReturnValue
    public JsonWriter value(double r4) throws IOException {
        writeDeferredName();
        if (this.strictness != Strictness.LENIENT) goto L5;
    L11:
        beforeValue();
        this.out.append(Double.toString(r4));
        return this;
    L5:
        if (Double.isNaN(r4) == true) goto L10;
        if (Double.isInfinite(r4) == false) goto L11;
    L10:
        throw new IllegalArgumentException("Numeric values must be finite, but was " + r4);
    }

    @CanIgnoreReturnValue
    public JsonWriter value(long r3) throws IOException {
        writeDeferredName();
        beforeValue();
        this.out.write(Long.toString(r3));
        return this;
    }

    @CanIgnoreReturnValue
    public JsonWriter value(Number r5) throws IOException {
        if (r5 == null) goto L4;
        writeDeferredName();
        String r3 = r5.toString();
        Class<?> r6 = r5.getClass();
        if (alwaysCreatesValidJsonNumber(r6) == false) goto L8;
    L28:
        beforeValue();
        this.out.append(r3);
        return this;
    L8:
        if (r3.equals("-Infinity") == true) goto L24;
        if (r3.equals("Infinity") == true) goto L24;
        if (r3.equals("NaN") == true) goto L24;
        if (r6 == Float.class) goto L28;
        if (r6 == Double.class) goto L28;
        if (VALID_JSON_NUMBER_PATTERN.matcher(r3).matches() == true) goto L28;
        throw new IllegalArgumentException("String created by " + r6 + " is not a valid JSON number: " + r3);
    L24:
        if (this.strictness == Strictness.LENIENT) goto L28;
        throw new IllegalArgumentException("Numeric values must be finite, but was " + r3);
    L4:
        return nullValue();
    }
}
