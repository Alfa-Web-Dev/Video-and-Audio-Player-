package ads_mobile_sdk;

import com.unity3d.services.core.properties.MadeWithUnityDetector;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class hv3 extends ys {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final List f6609r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final List f6610s = null;

    static {
        f6609r = CollectionsKt.e(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
        f6610s = CollectionsKt.e("unity");
    }

    public hv3(bz0 r3) {
        Intrinsics.h(r3, "flagValueProvider");
        super(r3);
    }
}
