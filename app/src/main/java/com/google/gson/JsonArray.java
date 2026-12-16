package com.google.gson;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.gson.internal.NonNullElementWrapperList;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class JsonArray extends JsonElement implements Iterable<JsonElement> {
    private final ArrayList<JsonElement> elements;

    public JsonArray() {
        this.elements = new ArrayList();
    }

    private JsonElement getAsSingleElement() {
        int r3 = this.elements.size();
        if (r3 != 1) goto L7;
        return this.elements.get(0);
    L7:
        throw new IllegalStateException("Array must have size 1, but has size " + r3);
    }

    public void add(Boolean r3) {
        ArrayList<JsonElement> r4 = this.elements;
        if (r3 != null) goto L5;
        JsonElement r5 = JsonNull.INSTANCE;
    L6:
        r4.add(r5);
        return;
    L5:
        r5 = new JsonPrimitive(r3);
        goto L6
    }

    public void addAll(JsonArray r3) {
        this.elements.addAll(r3.elements);
    }

    public List<JsonElement> asList() {
        return new NonNullElementWrapperList(this.elements);
    }

    public boolean contains(JsonElement r3) {
        return this.elements.contains(r3);
    }

    @Override // com.google.gson.JsonElement
    public /* bridge */ /* synthetic */ JsonElement deepCopy() {
        return deepCopy();
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L4;
        return true;
    L4:
        if ((r3 instanceof JsonArray) == true) goto L6;
        return false;
    L6:
        if (((JsonArray) r3).elements.equals(this.elements) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public JsonElement get(int r3) {
        return this.elements.get(r3);
    }

    @Override // com.google.gson.JsonElement
    public BigDecimal getAsBigDecimal() {
        return getAsSingleElement().getAsBigDecimal();
    }

    @Override // com.google.gson.JsonElement
    public BigInteger getAsBigInteger() {
        return getAsSingleElement().getAsBigInteger();
    }

    @Override // com.google.gson.JsonElement
    public boolean getAsBoolean() {
        return getAsSingleElement().getAsBoolean();
    }

    @Override // com.google.gson.JsonElement
    public byte getAsByte() {
        return getAsSingleElement().getAsByte();
    }

    @Override // com.google.gson.JsonElement
    @Deprecated
    public char getAsCharacter() {
        return getAsSingleElement().getAsCharacter();
    }

    @Override // com.google.gson.JsonElement
    public double getAsDouble() {
        return getAsSingleElement().getAsDouble();
    }

    @Override // com.google.gson.JsonElement
    public float getAsFloat() {
        return getAsSingleElement().getAsFloat();
    }

    @Override // com.google.gson.JsonElement
    public int getAsInt() {
        return getAsSingleElement().getAsInt();
    }

    @Override // com.google.gson.JsonElement
    public long getAsLong() {
        return getAsSingleElement().getAsLong();
    }

    @Override // com.google.gson.JsonElement
    public Number getAsNumber() {
        return getAsSingleElement().getAsNumber();
    }

    @Override // com.google.gson.JsonElement
    public short getAsShort() {
        return getAsSingleElement().getAsShort();
    }

    @Override // com.google.gson.JsonElement
    public String getAsString() {
        return getAsSingleElement().getAsString();
    }

    public int hashCode() {
        return this.elements.hashCode();
    }

    public boolean isEmpty() {
        return this.elements.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<JsonElement> iterator() {
        return this.elements.iterator();
    }

    @CanIgnoreReturnValue
    public boolean remove(JsonElement r3) {
        return this.elements.remove(r3);
    }

    @CanIgnoreReturnValue
    public JsonElement set(int r3, JsonElement r4) {
        ArrayList<JsonElement> r5 = this.elements;
        if (r4 != null) goto L6;
        r4 = JsonNull.INSTANCE;
    L6:
        return r5.set(r3, r4);
    }

    public int size() {
        return this.elements.size();
    }

    public void add(Character r3) {
        ArrayList<JsonElement> r4 = this.elements;
        if (r3 != null) goto L5;
        JsonElement r5 = JsonNull.INSTANCE;
    L6:
        r4.add(r5);
        return;
    L5:
        r5 = new JsonPrimitive(r3);
        goto L6
    }

    @Override // com.google.gson.JsonElement
    public JsonArray deepCopy() {
        if (this.elements.isEmpty() == true) goto L10;
        JsonArray r3 = new JsonArray(this.elements.size());
        Iterator<JsonElement> r4 = this.elements.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        r3.add(r4.next().deepCopy());
        goto L6
    L8:
        return r3;
    L10:
        return new JsonArray();
    }

    @CanIgnoreReturnValue
    public JsonElement remove(int r3) {
        return this.elements.remove(r3);
    }

    public JsonArray(int r3) {
        this.elements = new ArrayList(r3);
    }

    public void add(Number r3) {
        ArrayList<JsonElement> r4 = this.elements;
        if (r3 != null) goto L5;
        JsonElement r5 = JsonNull.INSTANCE;
    L6:
        r4.add(r5);
        return;
    L5:
        r5 = new JsonPrimitive(r3);
        goto L6
    }

    public void add(String r3) {
        ArrayList<JsonElement> r4 = this.elements;
        if (r3 != null) goto L5;
        JsonElement r5 = JsonNull.INSTANCE;
    L6:
        r4.add(r5);
        return;
    L5:
        r5 = new JsonPrimitive(r3);
        goto L6
    }

    public void add(JsonElement r3) {
        if (r3 != null) goto L4;
        r3 = JsonNull.INSTANCE;
    L4:
        this.elements.add(r3);
    }
}
