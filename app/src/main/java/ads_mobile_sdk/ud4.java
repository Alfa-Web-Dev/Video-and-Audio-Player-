package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class ud4 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c24 f15997b;

    public ud4(Context r3, c24 r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "traceLogger");
        this.f15996a = r3;
        this.f15997b = r4;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r7, Map r8, Continuation r9) {
        String r10 = (String) r8.get("args");
        if (r10 != null) goto L41;
        f34.a("Missing args parameter for writeToLocalStorage gmsg", null, 6);
        return Unit.f86163a;
    L41:
        JsonObject r11 = JsonParser.parseString(r10).getAsJsonObject();     // Catch: JsonParseException -> L15
        SharedPreferences r12 = PreferenceManager.getDefaultSharedPreferences(this.f15996a);     // Catch: JsonParseException -> L15
        Intrinsics.g(r12, "getDefaultSharedPreferences(...)");     // Catch: JsonParseException -> L15
        SharedPreferences.Editor r13 = r12.edit();     // Catch: JsonParseException -> L15
        Iterator<Map.Entry<String, JsonElement>> r14 = r11.entrySet().iterator();     // Catch: JsonParseException -> L15
    L8:
        if (r14.hasNext() == false) goto L36;
        Map.Entry<String, JsonElement> r3 = r14.next();     // Catch: JsonParseException -> L15
        Intrinsics.e(r3);     // Catch: JsonParseException -> L15
        String r4 = r3.getKey();     // Catch: JsonParseException -> L15
        JsonElement r5 = r3.getValue();     // Catch: JsonParseException -> L15
        if (r5.isJsonPrimitive() == false) goto L8;
        JsonPrimitive r6 = r5.getAsJsonPrimitive();     // Catch: JsonParseException -> L15
        if (r6.isBoolean() == true) goto L14;
        if (r6.isString() == true) goto L19;
        if (r6.isNumber() == false) goto L8;
        String r15 = r6.getAsString();     // Catch: JsonParseException -> L15
        Intrinsics.e(r15);     // Catch: JsonParseException -> L15
        if (StringsKt.g0(r15, ".", false, 2, null) == true) goto L35;
        if (StringsKt.g0(r15, "e", false, 2, null) == true) goto L35;
        if (StringsKt.g0(r15, ExifInterface.LONGITUDE_EAST, false, 2, null) == true) goto L35;
        long r16 = r6.getAsLong();     // Catch: JsonParseException -> L15
        if ((-2147483648L) > r16) goto L34;
        if (r16 > 2147483647L) goto L34;
        r13.putInt(r4, (int) r16);     // Catch: JsonParseException -> L15
    L34:
        r13.putLong(r4, r16);     // Catch: JsonParseException -> L15
    L35:
        r13.putFloat(r4, r6.getAsFloat());     // Catch: JsonParseException -> L15
        goto L8
    L19:
        r13.putString(r4, r6.getAsString());     // Catch: JsonParseException -> L15
        goto L8
    L14:
        r13.putBoolean(r4, r6.getAsBoolean());     // Catch: JsonParseException -> L15
        goto L8
    L36:
        r13.apply();     // Catch: JsonParseException -> L15
    L40:
        return Unit.f86163a;
    L15:
        e = move-exception;
        f34.a("Invalid JSON data for writeToLocalStorage gmsg", e, 4);
        ((i24) this.f15997b).a("GMSG write local storage KV pairs handler", e);
        goto L40
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18714d0;
    }
}
