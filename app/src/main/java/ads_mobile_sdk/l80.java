package ads_mobile_sdk;

import android.util.Base64;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
public final class l80 {
    public static final JsonObject a(ua1 r7) {
        JsonObject r3 = new JsonObject();
        JsonObject r4 = new JsonObject();
        r4.addProperty("uri", r7.f15925a.toString());
        r4.addProperty("verb", r7.f15926b);
        Unit r5 = Unit.f86163a;
        r3.add("firstline", r4);
        Map r6 = r7.f15927c;
        if (r6 != null) goto L5;
    L12:
        byte[] r8 = r7.f15928d;
        if (r8 == null) goto L15;
        byte[] r9 = r8.toString().getBytes(Charsets.f90872b);
        Intrinsics.g(r9, "getBytes(...)");
        r3.addProperty("body", Base64.encodeToString(r9, 0));
    L15:
        return r3;
    L5:
        if (r6.isEmpty() == true) goto L12;
        JsonArray r10 = new JsonArray();
        Iterator r11 = r6.entrySet().iterator();
    L9:
        if (r11.hasNext() == false) goto L11;
        Map.Entry r12 = (Map.Entry) r11.next();
        String r13 = (String) r12.getKey();
        String r14 = (String) r12.getValue();
        JsonObject r15 = new JsonObject();
        r15.addProperty("name", r13);
        r15.addProperty("value", r14);
        r10.add(r15);
        goto L9
    L11:
        Unit r16 = Unit.f86163a;
        r3.add("headers", r10);
        goto L12
    }
}
