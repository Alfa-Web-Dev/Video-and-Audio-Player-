package ads_mobile_sdk;

import com.facebook.internal.NativeProtocol;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class to3 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JsonObject f15567a;

    public to3(JsonObject r3) {
        this.f15567a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Iterator<Map.Entry<String, JsonElement>> r3 = this.f15567a.entrySet().iterator();
        String r4 = "";
        List r5 = null;
    L4:
        if (r3.hasNext() == false) goto L12;
        Map.Entry<String, JsonElement> r6 = r3.next();
        Intrinsics.e(r6);
        String r7 = r6.getKey();
        JsonElement r8 = r6.getValue();
        if (Intrinsics.c(r7, NativeProtocol.WEB_DIALOG_PARAMS) == true) goto L7;
        if (Intrinsics.c(r7, "csrb_errors") == false) goto L4;
        String r9 = r8.getAsString();
        Intrinsics.g(r9, "getAsString(...)");
        r5 = StringsKt.Z0(r9, new String[]{","}, false, 0, 6, null);
        goto L4
    L7:
        r4 = r8.getAsString();
        Intrinsics.g(r4, "getAsString(...)");
        goto L4
    L12:
        return new vo3(r4, r5);
    }
}
