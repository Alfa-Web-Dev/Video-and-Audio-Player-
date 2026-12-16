package com.afollestad.materialdialogs;

/* JADX INFO: loaded from: classes2.dex */
public final enum StackingBehavior extends Enum<StackingBehavior> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StackingBehavior f22293a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final StackingBehavior f22294b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final StackingBehavior f22295c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ StackingBehavior[] f22296d = null;

    static {
        StackingBehavior r3 = new StackingBehavior("ALWAYS", 0);
        f22293a = r3;
        StackingBehavior r4 = new StackingBehavior("ADAPTIVE", 1);
        f22294b = r4;
        StackingBehavior r5 = new StackingBehavior("NEVER", 2);
        f22295c = r5;
        f22296d = new StackingBehavior[]{r3, r4, r5};
    }

    private StackingBehavior(String r3, int r4) {
        super(r3, r4);
    }

    public static StackingBehavior valueOf(String r3) {
        return (StackingBehavior) Enum.valueOf(StackingBehavior.class, r3);
    }

    public static StackingBehavior[] values() {
        return (StackingBehavior[]) f22296d.clone();
    }
}
