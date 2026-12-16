package ads_mobile_sdk;

import com.facebook.internal.AnalyticsEvents;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes.dex */
public final enum ba extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ba f1029b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ba f1030c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ba[] f1031d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1032a;

    static {
        ba r3 = new ba(0, "HTML", "html");
        f1029b = r3;
        ba r4 = new ba(1, SmartPlaylistEntity.ORIGIN_NATIVE, AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE);
        ba r5 = new ba(2, "JAVASCRIPT", "javascript");
        f1030c = r5;
        f1031d = new ba[]{r3, r4, r5};
    }

    public ba(int r3, String r4, String r5) {
        super(r4, r3);
        this.f1032a = r5;
    }

    public static ba[] values() {
        return (ba[]) f1031d.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f1032a;
    }
}
