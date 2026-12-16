package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final enum BoundType extends Enum<BoundType> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BoundType f36186b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BoundType f36187c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ BoundType[] f36188d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f36189a;

    static {
        f36186b = new BoundType("OPEN", 0, false);
        f36187c = new BoundType("CLOSED", 1, true);
        f36188d = d();
    }

    private BoundType(String r3, int r4, boolean r5) {
        super(r3, r4);
        this.f36189a = r5;
    }

    private static /* synthetic */ BoundType[] d() {
        return new BoundType[]{f36186b, f36187c};
    }

    static BoundType f(boolean r3) {
        if (r3 == false) goto L6;
        return f36187c;
    L6:
        return f36186b;
    }

    public static BoundType valueOf(String r3) {
        return (BoundType) Enum.valueOf(BoundType.class, r3);
    }

    public static BoundType[] values() {
        return (BoundType[]) f36188d.clone();
    }
}
