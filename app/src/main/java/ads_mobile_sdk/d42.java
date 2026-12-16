package ads_mobile_sdk;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum d42 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d42 f2520a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d42 f2521b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ d42[] f2522c = null;

    static {
        d42 r3 = new d42(SmartPlaylistEntity.ORIGIN_NATIVE, 0);
        f2520a = r3;
        d42 r4 = new d42("CUSTOM_NATIVE", 1);
        f2521b = r4;
        d42[] r5 = {r3, r4};
        f2522c = r5;
        EnumEntriesKt.a(r5);
    }

    public d42(String r3, int r4) {
        super(r3, r4);
    }

    public static d42[] values() {
        return (d42[]) f2522c.clone();
    }
}
