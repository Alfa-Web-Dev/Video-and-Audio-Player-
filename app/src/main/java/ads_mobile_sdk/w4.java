package ads_mobile_sdk;

import android.os.Bundle;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
public final class w4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f17364b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ay3 f17365a;

    static {
        f17364b = new KProperty[]{fl.a(w4.class, "adMetadata", "getAdMetadata()Landroid/os/Bundle;", 0)};
    }

    public w4() {
        this.f17365a = new ay3(null);
    }

    public final void a(Bundle r4) {
        this.f17365a.setValue(this, f17364b[0], r4);
    }
}
