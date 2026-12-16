package com.facebook.internal;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0007R\u001e\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/facebook/internal/BundleJSONConverter;", "", "()V", "SETTERS", "", "Ljava/lang/Class;", "Lcom/facebook/internal/BundleJSONConverter$Setter;", "convertToBundle", "Landroid/os/Bundle;", "jsonObject", "Lorg/json/JSONObject;", "convertToJSON", "bundle", "Setter", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BundleJSONConverter {

    @NotNull
    public static final BundleJSONConverter INSTANCE = null;

    @NotNull
    private static final Map<Class<?>, Setter> SETTERS = null;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H&¨\u0006\f"}, d2 = {"Lcom/facebook/internal/BundleJSONConverter$Setter;", "", "setOnBundle", "", "bundle", "Landroid/os/Bundle;", "key", "", "value", "setOnJSON", "json", "Lorg/json/JSONObject;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Setter {
        void setOnBundle(@NotNull Bundle r3, @NotNull String r4, @NotNull Object r5) throws JSONException;

        void setOnJSON(@NotNull JSONObject r3, @NotNull String r4, @NotNull Object r5) throws JSONException;
    }

    static {
        INSTANCE = new BundleJSONConverter();
        HashMap r3 = new HashMap();
        SETTERS = r3;
        r3.put(Boolean.class, new AnonymousClass1());
        r3.put(Integer.class, new AnonymousClass2());
        r3.put(Long.class, new AnonymousClass3());
        r3.put(Double.class, new AnonymousClass4());
        r3.put(String.class, new AnonymousClass5());
        r3.put(String[].class, new AnonymousClass6());
        r3.put(JSONArray.class, new AnonymousClass7());
    }

    private BundleJSONConverter() {
    }

    @JvmStatic
    @NotNull
    public static final Bundle convertToBundle(@NotNull JSONObject r6) throws JSONException {
        Intrinsics.h(r6, "jsonObject");
        Bundle r3 = new Bundle();
        Iterator<String> r4 = r6.keys();
    L4:
        if (r4.hasNext() == false) goto L16;
        String r5 = r4.next();
        Object r7 = r6.get(r5);
        if (r7 == JSONObject.NULL) goto L4;
        if ((r7 instanceof JSONObject) == true) goto L10;
        Setter r8 = SETTERS.get(r7.getClass());
        if (r8 == null) goto L15;
        Intrinsics.g(r5, "key");
        Intrinsics.g(r7, "value");
        r8.setOnBundle(r3, r5, r7);
        goto L4
    L15:
        throw new IllegalArgumentException("Unsupported type: " + r7.getClass());
    L10:
        r3.putBundle(r5, convertToBundle((JSONObject) r7));
        goto L4
    L16:
        return r3;
    }

    @JvmStatic
    @NotNull
    public static final JSONObject convertToJSON(@NotNull Bundle r6) throws JSONException {
        Intrinsics.h(r6, "bundle");
        JSONObject r3 = new JSONObject();
        Iterator<String> r4 = r6.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L23;
        String r5 = r4.next();
        Object r7 = r6.get(r5);
        if (r7 == null) goto L4;
        if ((r7 instanceof List) == true) goto L10;
        if ((r7 instanceof Bundle) == true) goto L17;
        Setter r8 = SETTERS.get(r7.getClass());
        if (r8 == null) goto L22;
        Intrinsics.g(r5, "key");
        r8.setOnJSON(r3, r5, r7);
        goto L4
    L22:
        throw new IllegalArgumentException("Unsupported type: " + r7.getClass());
    L17:
        r3.put(r5, convertToJSON((Bundle) r7));
        goto L4
    L10:
        JSONArray r9 = new JSONArray();
        Iterator r10 = ((List) r7).iterator();
    L12:
        if (r10.hasNext() == false) goto L14;
        r9.put((String) r10.next());
        goto L12
    L14:
        r3.put(r5, r9);
        goto L4
    L23:
        return r3;
    }
}
