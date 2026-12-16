package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.NumberLimits;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class JsonPrimitive extends JsonElement {
    private final Object value;

    public JsonPrimitive(Boolean r3) {
        Objects.requireNonNull(r3);
        this.value = r3;
    }

    private static boolean isIntegral(JsonPrimitive r3) {
        Object r4 = r3.value;
        if ((r4 instanceof Number) == false) goto L18;
        Number r5 = (Number) r4;
        if ((r5 instanceof BigInteger) == false) goto L7;
        return true;
    L7:
        if ((r5 instanceof Long) == false) goto L9;
        return true;
    L9:
        if ((r5 instanceof Integer) == false) goto L11;
        return true;
    L11:
        if ((r5 instanceof Short) == false) goto L13;
        return true;
    L13:
        if ((r5 instanceof Byte) == true) goto L22;
        return false;
    L22:
        return true;
    L18:
        return false;
    }

    @Override // com.google.gson.JsonElement
    public JsonPrimitive deepCopy() {
        return this;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L54:
        return false;
    L8:
        if (JsonPrimitive.class != r7.getClass()) goto L54;
        JsonPrimitive r8 = (JsonPrimitive) r7;
        if (this.value != null) goto L17;
        if (r8.value != null) goto L15;
        return true;
    L15:
        return false;
    L17:
        if (isIntegral(this) == true) goto L19;
    L31:
        Object r3 = this.value;
        if ((r3 instanceof Number) == false) goto L53;
        Object r4 = r8.value;
        if ((r4 instanceof Number) == false) goto L53;
        if ((r3 instanceof BigDecimal) == true) goto L38;
    L43:
        double r5 = getAsDouble();
        double r6 = r8.getAsDouble();
        if (r5 != r6) goto L46;
    L51:
        return true;
    L46:
        if (Double.isNaN(r5) == true) goto L48;
    L50:
        return false;
    L48:
        if (Double.isNaN(r6) == false) goto L50;
    L38:
        if ((r4 instanceof BigDecimal) == false) goto L43;
        if (getAsBigDecimal().compareTo(r8.getAsBigDecimal()) != 0) goto L42;
        return true;
    L42:
        return false;
    L53:
        return r3.equals(r8.value);
    L19:
        if (isIntegral(r8) == false) goto L31;
        if ((this.value instanceof BigInteger) == true) goto L30;
        if ((r8.value instanceof BigInteger) == true) goto L30;
        if (getAsNumber().longValue() != r8.getAsNumber().longValue()) goto L28;
        return true;
    L28:
        return false;
    L30:
        return getAsBigInteger().equals(r8.getAsBigInteger());
    }

    @Override // com.google.gson.JsonElement
    public BigDecimal getAsBigDecimal() {
        Object r3 = this.value;
        if ((r3 instanceof BigDecimal) == false) goto L7;
        return (BigDecimal) r3;
    L7:
        return NumberLimits.parseBigDecimal(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public BigInteger getAsBigInteger() {
        Object r3 = this.value;
        if ((r3 instanceof BigInteger) == false) goto L7;
        return (BigInteger) r3;
    L7:
        if (isIntegral(this) == false) goto L11;
        return BigInteger.valueOf(getAsNumber().longValue());
    L11:
        return NumberLimits.parseBigInteger(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public boolean getAsBoolean() {
        if (isBoolean() == false) goto L7;
        return ((Boolean) this.value).booleanValue();
    L7:
        return Boolean.parseBoolean(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public byte getAsByte() {
        if (isNumber() == false) goto L7;
        return getAsNumber().byteValue();
    L7:
        return Byte.parseByte(getAsString());
    }

    @Override // com.google.gson.JsonElement
    @Deprecated
    public char getAsCharacter() {
        String r3 = getAsString();
        if (r3.isEmpty() == true) goto L7;
        return r3.charAt(0);
    L7:
        throw new UnsupportedOperationException("String value is empty");
    }

    @Override // com.google.gson.JsonElement
    public double getAsDouble() {
        if (isNumber() == false) goto L7;
        return getAsNumber().doubleValue();
    L7:
        return Double.parseDouble(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public float getAsFloat() {
        if (isNumber() == false) goto L7;
        return getAsNumber().floatValue();
    L7:
        return Float.parseFloat(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public int getAsInt() {
        if (isNumber() == false) goto L7;
        return getAsNumber().intValue();
    L7:
        return Integer.parseInt(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public long getAsLong() {
        if (isNumber() == false) goto L7;
        return getAsNumber().longValue();
    L7:
        return Long.parseLong(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public Number getAsNumber() {
        Object r3 = this.value;
        if ((r3 instanceof Number) == false) goto L7;
        return (Number) r3;
    L7:
        if ((r3 instanceof String) == false) goto L11;
        return new LazilyParsedNumber((String) r3);
    L11:
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    @Override // com.google.gson.JsonElement
    public short getAsShort() {
        if (isNumber() == false) goto L7;
        return getAsNumber().shortValue();
    L7:
        return Short.parseShort(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public String getAsString() {
        Object r3 = this.value;
        if ((r3 instanceof String) == false) goto L7;
        return (String) r3;
    L7:
        if (isNumber() == false) goto L11;
        return getAsNumber().toString();
    L11:
        if (isBoolean() == false) goto L15;
        return ((Boolean) this.value).toString();
    L15:
        throw new AssertionError("Unexpected value type: " + this.value.getClass());
    }

    public int hashCode() {
        if (this.value != null) goto L7;
        return 31;
    L7:
        if (isIntegral(this) == false) goto L11;
        long r3 = getAsNumber().longValue();
    L10:
        return (int) ((r3 >>> 32) ^ r3);
    L11:
        Object r4 = this.value;
        if ((r4 instanceof Number) == false) goto L15;
        r3 = Double.doubleToLongBits(getAsNumber().doubleValue());
        goto L10
    L15:
        return r4.hashCode();
    }

    public boolean isBoolean() {
        return this.value instanceof Boolean;
    }

    public boolean isNumber() {
        return this.value instanceof Number;
    }

    public boolean isString() {
        return this.value instanceof String;
    }

    @Override // com.google.gson.JsonElement
    public /* bridge */ /* synthetic */ JsonElement deepCopy() {
        return deepCopy();
    }

    public JsonPrimitive(Number r3) {
        Objects.requireNonNull(r3);
        this.value = r3;
    }

    public JsonPrimitive(String r3) {
        Objects.requireNonNull(r3);
        this.value = r3;
    }

    public JsonPrimitive(Character r3) {
        Objects.requireNonNull(r3);
        this.value = r3.toString();
    }
}
