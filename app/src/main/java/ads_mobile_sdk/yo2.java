package ads_mobile_sdk;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class yo2 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final yo2 f19241a = null;

    static {
        f19241a = new yo2();
    }

    public yo2() {
        super(1);
    }

    public static String a(Map.Entry r3) {
        return r3.getKey() + ":" + r3.getValue();
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((Map.Entry) r3);
    }
}
