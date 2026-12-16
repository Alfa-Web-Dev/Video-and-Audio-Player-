package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MapMaker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f36678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f36679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f36680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    MapMakerInternalMap.Strength f36681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    MapMakerInternalMap.Strength f36682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Equivalence f36683f;

    static final enum Dummy extends Enum<Dummy> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Dummy f36684a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ Dummy[] f36685b = null;

        static {
            f36684a = new Dummy("VALUE", 0);
            f36685b = d();
        }

        private Dummy(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Dummy[] d() {
            return new Dummy[]{f36684a};
        }

        public static Dummy valueOf(String r3) {
            return (Dummy) Enum.valueOf(Dummy.class, r3);
        }

        public static Dummy[] values() {
            return (Dummy[]) f36685b.clone();
        }
    }

    public MapMaker() {
        this.f36679b = -1;
        this.f36680c = -1;
    }

    public MapMaker a(int r6) {
        int r3 = this.f36680c;
        boolean r4 = false;
        if (r3 != (-1)) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.C(r5, "concurrency level was already set to %s", r3);
        if (r6 <= 0) goto L9;
        r4 = true;
    L9:
        Preconditions.d(r4);
        this.f36680c = r6;
        return this;
    L5:
        r5 = false;
        goto L6
    }

    int b() {
        int r3 = this.f36680c;
        if (r3 != (-1)) goto L6;
        return 4;
    L6:
        return r3;
    }

    int c() {
        int r3 = this.f36679b;
        if (r3 != (-1)) goto L6;
        return 16;
    L6:
        return r3;
    }

    Equivalence d() {
        return (Equivalence) MoreObjects.a(this.f36683f, e().h());
    }

    MapMakerInternalMap.Strength e() {
        return (MapMakerInternalMap.Strength) MoreObjects.a(this.f36681d, MapMakerInternalMap.Strength.f36722a);
    }

    MapMakerInternalMap.Strength f() {
        return (MapMakerInternalMap.Strength) MoreObjects.a(this.f36682e, MapMakerInternalMap.Strength.f36722a);
    }

    public MapMaker g(int r6) {
        int r3 = this.f36679b;
        boolean r4 = false;
        if (r3 != (-1)) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.C(r5, "initial capacity was already set to %s", r3);
        if (r6 < 0) goto L9;
        r4 = true;
    L9:
        Preconditions.d(r4);
        this.f36679b = r6;
        return this;
    L5:
        r5 = false;
        goto L6
    }

    MapMaker h(Equivalence r5) {
        Equivalence r3 = this.f36683f;
        if (r3 != null) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.F(r4, "key equivalence was already set to %s", r3);
        this.f36683f = (Equivalence) Preconditions.t(r5);
        this.f36678a = true;
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public ConcurrentMap i() {
        if (this.f36678a == true) goto L7;
        return new ConcurrentHashMap(c(), 0.75f, b());
    L7:
        return MapMakerInternalMap.b(this);
    }

    MapMaker j(MapMakerInternalMap.Strength r5) {
        MapMakerInternalMap.Strength r3 = this.f36681d;
        if (r3 != null) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.F(r4, "Key strength was already set to %s", r3);
        this.f36681d = (MapMakerInternalMap.Strength) Preconditions.t(r5);
        if (r5 == MapMakerInternalMap.Strength.f36722a) goto L9;
        this.f36678a = true;
    L9:
        return this;
    L5:
        r4 = false;
        goto L6
    }

    MapMaker k(MapMakerInternalMap.Strength r5) {
        MapMakerInternalMap.Strength r3 = this.f36682e;
        if (r3 != null) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.F(r4, "Value strength was already set to %s", r3);
        this.f36682e = (MapMakerInternalMap.Strength) Preconditions.t(r5);
        if (r5 == MapMakerInternalMap.Strength.f36722a) goto L9;
        this.f36678a = true;
    L9:
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public MapMaker l() {
        return j(MapMakerInternalMap.Strength.f36723b);
    }

    public String toString() {
        MoreObjects.ToStringHelper r3 = MoreObjects.c(this);
        int r4 = this.f36679b;
        if (r4 == (-1)) goto L5;
        r3.b("initialCapacity", r4);
    L5:
        int r5 = this.f36680c;
        if (r5 == (-1)) goto L8;
        r3.b("concurrencyLevel", r5);
    L8:
        MapMakerInternalMap.Strength r6 = this.f36681d;
        if (r6 == null) goto L11;
        r3.d("keyStrength", Ascii.f(r6.toString()));
    L11:
        MapMakerInternalMap.Strength r7 = this.f36682e;
        if (r7 == null) goto L15;
        r3.d("valueStrength", Ascii.f(r7.toString()));
    L15:
        if (this.f36683f == null) goto L18;
        r3.j("keyEquivalence");
    L18:
        return r3.toString();
    }
}
