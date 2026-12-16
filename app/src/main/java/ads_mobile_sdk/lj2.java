package ads_mobile_sdk;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum lj2 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lj2 f9532a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lj2 f9533b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final lj2 f9534c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ lj2[] f9535d = null;

    static {
        lj2 r3 = new lj2(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 0);
        f9532a = r3;
        lj2 r4 = new lj2("DISPLAY", 1);
        f9533b = r4;
        lj2 r5 = new lj2("UNKNOWN", 2);
        f9534c = r5;
        lj2[] r6 = {r3, r4, r5};
        f9535d = r6;
        EnumEntriesKt.a(r6);
    }

    public lj2(String r3, int r4) {
        super(r3, r4);
    }

    public static lj2[] values() {
        return (lj2[]) f9535d.clone();
    }
}
