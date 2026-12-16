package ads_mobile_sdk;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class y81 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f18857a;

    public y81(Map r3) {
        this.f18857a = r3;
        super(0);
    }

    public final String a() {
        return "H5 localStorage snapshot captured: " + this.f18857a.size() + " entries";
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
