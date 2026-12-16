package ads_mobile_sdk;

import com.google.android.gms.cast.MediaError;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum n84 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ n84[] f10693a = null;

    static {
        n84[] r3 = {new n84(MediaError.ERROR_TYPE_ERROR, 0), new n84("WARNING", 1)};
        f10693a = r3;
        EnumEntriesKt.a(r3);
    }

    public n84(String r3, int r4) {
        super(r3, r4);
    }

    public static n84[] values() {
        return (n84[]) f10693a.clone();
    }
}
