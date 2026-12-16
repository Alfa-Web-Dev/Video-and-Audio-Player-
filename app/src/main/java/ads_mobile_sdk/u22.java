package ads_mobile_sdk;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class u22 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f15769b;

    public u22(String r3, Uri r4) {
        this.f15768a = r3;
        this.f15769b = r4;
        super(0);
    }

    public final String a() {
        return "Saved " + this.f15768a + " to " + this.f15769b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
