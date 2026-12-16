package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class fx implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c24 f5171b;

    public fx(Context r3, c24 r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "traceLogger");
        this.f5170a = r3;
        this.f5171b = r4;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("args");
        if (r6 != null) goto L19;
        f34.a("Missing args parameter for clearLocalStorageKeys gmsg", null, 6);
        return Unit.f86163a;
    L19:
        JsonArray r7 = (JsonArray) new Gson().fromJson(r6, JsonArray.class);     // Catch: JsonParseException -> L12
        SharedPreferences r8 = PreferenceManager.getDefaultSharedPreferences(this.f5170a);     // Catch: JsonParseException -> L12
        Intrinsics.g(r8, "getDefaultSharedPreferences(...)");     // Catch: JsonParseException -> L12
        SharedPreferences.Editor r9 = r8.edit();     // Catch: JsonParseException -> L12
        Iterator<JsonElement> r10 = r7.iterator();     // Catch: JsonParseException -> L12
    L8:
        if (r10.hasNext() == false) goto L14;
        JsonElement r11 = r10.next();     // Catch: JsonParseException -> L12
        if (r11.isJsonPrimitive() == false) goto L8;
        r9.remove(r11.getAsString());     // Catch: JsonParseException -> L12
        goto L8
    L14:
        r9.apply();     // Catch: JsonParseException -> L12
    L18:
        return Unit.f86163a;
    L12:
        e = move-exception;
        f34.a("Invalid JSON data for clearLocalStorageKeys gmsg", e, 4);
        ((i24) this.f5171b).a("GMSG clear local storage keys handler", e);
        goto L18
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18716e0;
    }
}
