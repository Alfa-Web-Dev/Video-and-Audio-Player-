package ads_mobile_sdk;

import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
public final class ka3 {
    public ka3() {
    }

    public static ma3 a(String r3) {
        Intrinsics.h(r3, IjkMediaMeta.IJKM_KEY_FORMAT);
        LinkedHashMap r4 = ma3.f10161c;
        String r5 = r3.toLowerCase(Locale.ROOT);
        Intrinsics.g(r5, "toLowerCase(...)");
        return (ma3) r4.get(r5);
    }
}
