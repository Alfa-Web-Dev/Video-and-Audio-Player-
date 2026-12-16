package com.google.api.client.extensions.android.json;

import android.annotation.TargetApi;
import android.util.JsonReader;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonParser;
import com.google.api.client.json.JsonToken;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;
import java.io.EOFException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@TargetApi(11)
class AndroidJsonParser extends JsonParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JsonReader f35016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AndroidJsonFactory f35017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f35018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JsonToken f35019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f35020e;

    /* JADX INFO: renamed from: com.google.api.client.extensions.android.json.AndroidJsonParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f35021a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f35022b = null;

        static {
            int[] r3 = new int[android.util.JsonToken.values().length];
            f35022b = r3;
            r3[android.util.JsonToken.BEGIN_ARRAY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L32:
            f35022b[android.util.JsonToken.END_ARRAY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L36:
            f35022b[android.util.JsonToken.BEGIN_OBJECT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L48:
            f35022b[android.util.JsonToken.END_OBJECT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L20
        L34:
            f35022b[android.util.JsonToken.BOOLEAN.ordinal()] = 5;     // Catch: NoSuchFieldError -> L21
        L38:
            f35022b[android.util.JsonToken.NULL.ordinal()] = 6;     // Catch: NoSuchFieldError -> L22
        L40:
            f35022b[android.util.JsonToken.STRING.ordinal()] = 7;     // Catch: NoSuchFieldError -> L23
        L44:
            f35022b[android.util.JsonToken.NUMBER.ordinal()] = 8;     // Catch: NoSuchFieldError -> L24
        L28:
            f35022b[android.util.JsonToken.NAME.ordinal()] = 9;     // Catch: NoSuchFieldError -> L25
        L13:
            int[] r4 = new int[JsonToken.values().length];
            f35021a = r4;
            r4[JsonToken.f35313a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L26
        L42:
            f35021a[JsonToken.f35315c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L27
            return;
        }
    }

    AndroidJsonParser(AndroidJsonFactory r3, JsonReader r4) {
        this.f35018c = new ArrayList();
        this.f35017b = r3;
        this.f35016a = r4;
        r4.setLenient(true);
    }

    private void checkNumber() {
        JsonToken r3 = this.f35019d;
        if (r3 != JsonToken.f35319g) goto L5;
    L8:
        boolean r4 = true;
    L9:
        Preconditions.a(r4);
        return;
    L5:
        if (r3 == JsonToken.f35320h) goto L8;
        r4 = false;
        goto L9
    }

    @Override // com.google.api.client.json.JsonParser
    public void close() {
        this.f35016a.close();
    }

    @Override // com.google.api.client.json.JsonParser
    public BigInteger getBigIntegerValue() {
        checkNumber();
        return new BigInteger(this.f35020e);
    }

    @Override // com.google.api.client.json.JsonParser
    public byte getByteValue() {
        checkNumber();
        return Byte.valueOf(this.f35020e).byteValue();
    }

    @Override // com.google.api.client.json.JsonParser
    public String getCurrentName() {
        if (this.f35018c.isEmpty() == false) goto L6;
        return null;
    L6:
        List r3 = this.f35018c;
        return (String) r3.get(r3.size() - 1);
    }

    @Override // com.google.api.client.json.JsonParser
    public JsonToken getCurrentToken() {
        return this.f35019d;
    }

    @Override // com.google.api.client.json.JsonParser
    public BigDecimal getDecimalValue() {
        checkNumber();
        return new BigDecimal(this.f35020e);
    }

    @Override // com.google.api.client.json.JsonParser
    public double getDoubleValue() {
        checkNumber();
        return Double.valueOf(this.f35020e).doubleValue();
    }

    @Override // com.google.api.client.json.JsonParser
    public JsonFactory getFactory() {
        return this.f35017b;
    }

    @Override // com.google.api.client.json.JsonParser
    public float getFloatValue() {
        checkNumber();
        return Float.valueOf(this.f35020e).floatValue();
    }

    @Override // com.google.api.client.json.JsonParser
    public int getIntValue() {
        checkNumber();
        return Integer.valueOf(this.f35020e).intValue();
    }

    @Override // com.google.api.client.json.JsonParser
    public long getLongValue() {
        checkNumber();
        return Long.valueOf(this.f35020e).longValue();
    }

    @Override // com.google.api.client.json.JsonParser
    public short getShortValue() {
        checkNumber();
        return Short.valueOf(this.f35020e).shortValue();
    }

    @Override // com.google.api.client.json.JsonParser
    public String getText() {
        return this.f35020e;
    }

    @Override // com.google.api.client.json.JsonParser
    public JsonToken nextToken() {
        JsonToken r3 = this.f35019d;
        if (r3 == null) goto L35;
        int r4 = AnonymousClass1.f35021a[r3.ordinal()];
        if (r4 != 1) goto L7;
        this.f35016a.beginArray();
        this.f35018c.add(null);
        goto L35
    L7:
        if (r4 != 2) goto L35;
        this.f35016a.beginObject();
        this.f35018c.add(null);
    L35:
        android.util.JsonToken r5 = this.f35016a.peek();     // Catch: EOFException -> L13
    L15:
        switch(AnonymousClass1.f35022b[r5.ordinal()]) {
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L30;
            case 4: goto L29;
            case 5: goto L26;
            case 6: goto L24;
            case 7: goto L23;
            case 8: goto L18;
            case 9: goto L17;
            default: goto L16;
        };
    L16:
        this.f35020e = null;
        this.f35019d = null;
    L34:
        return this.f35019d;
    L17:
        this.f35020e = this.f35016a.nextName();
        this.f35019d = JsonToken.f35317e;
        List r6 = this.f35018c;
        r6.set(r6.size() - 1, this.f35020e);
        goto L34
    L18:
        String r7 = this.f35016a.nextString();
        this.f35020e = r7;
        if (r7.indexOf(46) != (-1)) goto L21;
        JsonToken r8 = JsonToken.f35319g;
    L22:
        this.f35019d = r8;
        goto L34
    L21:
        r8 = JsonToken.f35320h;
        goto L22
    L23:
        this.f35020e = this.f35016a.nextString();
        this.f35019d = JsonToken.f35318f;
        goto L34
    L24:
        this.f35020e = "null";
        this.f35019d = JsonToken.f35323k;
        this.f35016a.nextNull();
        goto L34
    L29:
        this.f35020e = "}";
        this.f35019d = JsonToken.f35316d;
        List r9 = this.f35018c;
        r9.remove(r9.size() - 1);
        this.f35016a.endObject();
        goto L34
    L30:
        this.f35020e = "{";
        this.f35019d = JsonToken.f35315c;
        goto L34
    L31:
        this.f35020e = "]";
        this.f35019d = JsonToken.f35314b;
        List r10 = this.f35018c;
        r10.remove(r10.size() - 1);
        this.f35016a.endArray();
        goto L34
    L32:
        this.f35020e = "[";
        this.f35019d = JsonToken.f35313a;
        goto L34
    L26:
        if (this.f35016a.nextBoolean() == false) goto L28;
        this.f35020e = "true";
        this.f35019d = JsonToken.f35321i;
        goto L34
    L28:
        this.f35020e = "false";
        this.f35019d = JsonToken.f35322j;
    L13:
        r5 = android.util.JsonToken.END_DOCUMENT;
        goto L15
    }

    @Override // com.google.api.client.json.JsonParser
    public JsonParser skipChildren() {
        JsonToken r3 = this.f35019d;
        if (r3 == null) goto L12;
        int r4 = AnonymousClass1.f35021a[r3.ordinal()];
        if (r4 != 1) goto L7;
        this.f35016a.skipValue();
        this.f35020e = "]";
        this.f35019d = JsonToken.f35314b;
        goto L12
    L7:
        if (r4 != 2) goto L12;
        this.f35016a.skipValue();
        this.f35020e = "}";
        this.f35019d = JsonToken.f35316d;
        return this;
    L12:
        return this;
    }
}
