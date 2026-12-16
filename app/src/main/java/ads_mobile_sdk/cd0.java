package ads_mobile_sdk;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class cd0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q14 f1913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1914c;

    public cd0(String r3, q14 r4, long r5) {
        Intrinsics.h(r3, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.h(r4, "label");
        this.f1912a = r3;
        this.f1913b = r4;
        this.f1914c = r5;
    }

    public final long a() {
        return this.f1914c;
    }
}
