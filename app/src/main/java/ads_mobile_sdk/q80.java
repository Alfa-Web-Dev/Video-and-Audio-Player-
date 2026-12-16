package ads_mobile_sdk;

import com.google.android.gms.net.CronetProviderInstaller;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.chromium.net.CronetProvider;

/* JADX INFO: loaded from: classes.dex */
public final class q80 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q80 f12899a = null;

    static {
        f12899a = new q80();
    }

    public q80() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        return Boolean.valueOf(Intrinsics.c(((CronetProvider) r3).getName(), CronetProviderInstaller.PROVIDER_NAME));
    }
}
