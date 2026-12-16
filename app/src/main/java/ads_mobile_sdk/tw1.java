package ads_mobile_sdk;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.common.base.Splitter;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class tw1 implements u50 {
    public tw1() {
    }

    @Override // ads_mobile_sdk.u50
    public final Object a(Map r3, Continuation r4) {
        Splitter r5 = j21.f7516a;
        j21.c("Received log message: " + r3.get(TypedValues.Custom.S_STRING));
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.B;
    }
}
