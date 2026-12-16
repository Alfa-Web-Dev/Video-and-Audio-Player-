package ads_mobile_sdk;

import android.widget.ImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class cv3 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cv3 f2333a = null;

    static {
        f2333a = new cv3();
    }

    public cv3() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        return Boolean.valueOf(r3 instanceof ImageView);
    }
}
