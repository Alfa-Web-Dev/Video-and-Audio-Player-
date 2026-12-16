package ads_mobile_sdk;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends wg2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f5220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f5221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5222e;

    public g(nv3 r3, HashSet r4, JSONObject r5, long r6) {
        super(r3);
        this.f5220c = new HashSet(r4);
        this.f5221d = r5;
        this.f5222e = r6;
    }
}
