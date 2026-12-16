package com.fasterxml.jackson.core.base;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ParserMinimalBase extends JsonParser {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected JsonToken f31874b;

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.base.ParserMinimalBase$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31875a = null;

        static {
            int[] r3 = new int[JsonToken.values().length];
            f31875a = r3;
            r3[JsonToken.f31820e.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L28:
            f31875a[JsonToken.f31822g.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L34:
            f31875a[JsonToken.f31821f.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L46:
            f31875a[JsonToken.f31823h.ordinal()] = 4;     // Catch: NoSuchFieldError -> L18
        L30:
            f31875a[JsonToken.f31827l.ordinal()] = 5;     // Catch: NoSuchFieldError -> L19
        L36:
            f31875a[JsonToken.f31829n.ordinal()] = 6;     // Catch: NoSuchFieldError -> L20
        L40:
            f31875a[JsonToken.f31830o.ordinal()] = 7;     // Catch: NoSuchFieldError -> L21
        L42:
            f31875a[JsonToken.f31831p.ordinal()] = 8;     // Catch: NoSuchFieldError -> L22
        L26:
            f31875a[JsonToken.f31825j.ordinal()] = 9;     // Catch: NoSuchFieldError -> L23
        L32:
            f31875a[JsonToken.f31826k.ordinal()] = 10;     // Catch: NoSuchFieldError -> L24
        L38:
            f31875a[JsonToken.f31828m.ordinal()] = 11;     // Catch: NoSuchFieldError -> L25
            return;
        }
    }

    protected ParserMinimalBase() {
    }

    protected static final String K(int r5) {
        char r3 = (char) r5;
        if (Character.isISOControl(r3) == false) goto L7;
        return "(CTRL-CHAR, code " + r5 + ")";
    L7:
        if (r5 <= 255) goto L11;
        return "'" + r3 + "' (code " + r5 + " / 0x" + Integer.toHexString(r5) + ")";
    L11:
        return "'" + r3 + "' (code " + r5 + ")";
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public abstract String B();

    protected final void B0(String r3, Throwable r4) {
        throw J(r3, r4);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public abstract JsonToken H();

    @Override // com.fasterxml.jackson.core.JsonParser
    public JsonParser I() {
        JsonToken r3 = this.f31874b;
        if (r3 != JsonToken.f31820e) goto L5;
    L7:
        int r4 = 1;
    L8:
        JsonToken r5 = H();
        if (r5 == null) goto L10;
        int r6 = AnonymousClass1.f31875a[r5.ordinal()];
        if (r6 == 1) goto L24;
        if (r6 == 2) goto L24;
        if (r6 == 3) goto L21;
        if (r6 != 4) goto L8;
    L21:
        r4 = r4 - 1;
        if (r4 != 0) goto L8;
    L23:
        return this;
    L24:
        r4 = r4 + 1;
        goto L8
    L10:
        M();
        return this;
    L5:
        if (r3 == JsonToken.f31822g) goto L7;
        goto L7
    }

    protected final JsonParseException J(String r3, Throwable r4) {
        return new JsonParseException(r3, k(), r4);
    }

    protected abstract void M();

    protected char O(char r3) {
        if (D(JsonParser.Feature.f31804g) == false) goto L6;
    L9:
        return r3;
    L6:
        if (r3 == '\'') goto L8;
    L10:
        U("Unrecognized character escape " + K(r3));
        return r3;
    L8:
        if (D(JsonParser.Feature.f31802e) == false) goto L10;
        goto L9
    }

    protected final void U(String r3) {
        throw b(r3);
    }

    protected void V() {
        X(" in " + this.f31874b);
    }

    protected void X(String r3) {
        U("Unexpected end-of-input" + r3);
    }

    protected void a0() {
        X(" in a value");
    }

    protected void h0(int r3, String r4) {
        String r5 = "Unexpected character (" + K(r3) + ")";
        if (r4 == null) goto L5;
        r5 = r5 + ": " + r4;
    L5:
        U(r5);
    }

    protected final void i0() {
        throw new RuntimeException("Internal error: this code path should never get executed");
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public JsonToken m() {
        return this.f31874b;
    }

    protected void s0(int r3) {
        U("Illegal character (" + K((char) r3) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
    }

    protected void w0(int r3, String r4) {
        if (D(JsonParser.Feature.f31803f) == true) goto L5;
    L8:
        U("Illegal unquoted character (" + K((char) r3) + "): has to be escaped using backslash to be included in " + r4);
        return;
    L5:
        if (r3 >= 32) goto L8;
    }
}
