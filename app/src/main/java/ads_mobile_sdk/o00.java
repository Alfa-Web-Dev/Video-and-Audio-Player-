package ads_mobile_sdk;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum o00 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n00 f11306b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f11307c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o00 f11308d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o00 f11309e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o00[] f11310f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11311a;

    static {
        o00 r3 = new o00(0, "ON_CREATE", "create");
        f11308d = r3;
        o00 r4 = new o00(1, "ON_VISIBLE", "visible");
        f11309e = r4;
        o00[] r5 = {r3, r4};
        f11310f = r5;
        EnumEntries r6 = EnumEntriesKt.a(r5);
        f11306b = new n00();
        LinkedHashMap r7 = new LinkedHashMap(RangesKt.e(MapsKt.e(CollectionsKt.y(r6, 10)), 16));
        Iterator<E> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        Object r9 = r8.next();
        r7.put(((o00) r9).f11311a, r9);
        goto L4
    L6:
        f11307c = r7;
    }

    public o00(int r3, String r4, String r5) {
        super(r4, r3);
        this.f11311a = r5;
    }

    public static o00[] values() {
        return (o00[]) f11310f.clone();
    }
}
