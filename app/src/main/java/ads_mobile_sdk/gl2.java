package ads_mobile_sdk;

import com.facebook.internal.AnalyticsEvents;
import com.rareprob.adsengine.ListAdTypeShortCode;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes.dex */
public final enum gl2 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gl2 f5674b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gl2 f5675c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final gl2 f5676d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ gl2[] f5677e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5678a;

    static {
        gl2 r3 = new gl2(0, SmartPlaylistEntity.ORIGIN_NATIVE, AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE);
        f5674b = r3;
        gl2 r4 = new gl2(1, "JAVASCRIPT", "javascript");
        f5675c = r4;
        gl2 r5 = new gl2(2, ListAdTypeShortCode.NONE, "none");
        f5676d = r5;
        f5677e = new gl2[]{r3, r4, r5};
    }

    public gl2(int r3, String r4, String r5) {
        super(r4, r3);
        this.f5678a = r5;
    }

    public static gl2[] values() {
        return (gl2[]) f5677e.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f5678a;
    }
}
