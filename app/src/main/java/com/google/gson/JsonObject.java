package com.google.gson;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class JsonObject extends JsonElement {
    private final LinkedTreeMap<String, JsonElement> members;

    public JsonObject() {
        this.members = new LinkedTreeMap(false);
    }

    public void add(String r3, JsonElement r4) {
        LinkedTreeMap<String, JsonElement> r5 = this.members;
        if (r4 != null) goto L5;
        r4 = JsonNull.INSTANCE;
    L5:
        r5.put(r3, r4);
    }

    public void addProperty(String r3, String r4) {
        if (r4 != null) goto L4;
        JsonElement r5 = JsonNull.INSTANCE;
    L5:
        add(r3, r5);
        return;
    L4:
        r5 = new JsonPrimitive(r4);
        goto L5
    }

    public Map<String, JsonElement> asMap() {
        return this.members;
    }

    @Override // com.google.gson.JsonElement
    public /* bridge */ /* synthetic */ JsonElement deepCopy() {
        return deepCopy();
    }

    public Set<Map.Entry<String, JsonElement>> entrySet() {
        return this.members.entrySet();
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L4;
        return true;
    L4:
        if ((r3 instanceof JsonObject) == true) goto L6;
        return false;
    L6:
        if (((JsonObject) r3).members.equals(this.members) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public JsonElement get(String r3) {
        return this.members.get(r3);
    }

    public JsonArray getAsJsonArray(String r3) {
        return (JsonArray) this.members.get(r3);
    }

    public JsonObject getAsJsonObject(String r3) {
        return (JsonObject) this.members.get(r3);
    }

    public JsonPrimitive getAsJsonPrimitive(String r3) {
        return (JsonPrimitive) this.members.get(r3);
    }

    public boolean has(String r3) {
        return this.members.containsKey(r3);
    }

    public int hashCode() {
        return this.members.hashCode();
    }

    public boolean isEmpty() {
        return this.members.isEmpty();
    }

    public Set<String> keySet() {
        return this.members.keySet();
    }

    @CanIgnoreReturnValue
    public JsonElement remove(String r3) {
        return this.members.remove(r3);
    }

    public int size() {
        return this.members.size();
    }

    public void addProperty(String r3, Number r4) {
        if (r4 != null) goto L4;
        JsonElement r5 = JsonNull.INSTANCE;
    L5:
        add(r3, r5);
        return;
    L4:
        r5 = new JsonPrimitive(r4);
        goto L5
    }

    @Override // com.google.gson.JsonElement
    public JsonObject deepCopy() {
        JsonObject r3 = new JsonObject();
        Iterator<Map.Entry<String, JsonElement>> r4 = this.members.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<String, JsonElement> r5 = r4.next();
        r3.add(r5.getKey(), r5.getValue().deepCopy());
        goto L4
    L6:
        return r3;
    }

    public void addProperty(String r3, Boolean r4) {
        if (r4 != null) goto L4;
        JsonElement r5 = JsonNull.INSTANCE;
    L5:
        add(r3, r5);
        return;
    L4:
        r5 = new JsonPrimitive(r4);
        goto L5
    }

    public void addProperty(String r3, Character r4) {
        if (r4 != null) goto L4;
        JsonElement r5 = JsonNull.INSTANCE;
    L5:
        add(r3, r5);
        return;
    L4:
        r5 = new JsonPrimitive(r4);
        goto L5
    }
}
