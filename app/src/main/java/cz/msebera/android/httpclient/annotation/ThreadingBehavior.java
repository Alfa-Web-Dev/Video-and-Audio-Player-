package cz.msebera.android.httpclient.annotation;

/* JADX INFO: loaded from: classes6.dex */
public final enum ThreadingBehavior extends Enum<ThreadingBehavior> {
    private static final /* synthetic */ ThreadingBehavior[] $VALUES = null;
    public static final ThreadingBehavior IMMUTABLE = null;
    public static final ThreadingBehavior IMMUTABLE_CONDITIONAL = null;
    public static final ThreadingBehavior SAFE = null;
    public static final ThreadingBehavior SAFE_CONDITIONAL = null;
    public static final ThreadingBehavior UNSAFE = null;

    static {
        ThreadingBehavior r3 = new ThreadingBehavior("IMMUTABLE", 0);
        IMMUTABLE = r3;
        ThreadingBehavior r4 = new ThreadingBehavior("IMMUTABLE_CONDITIONAL", 1);
        IMMUTABLE_CONDITIONAL = r4;
        ThreadingBehavior r5 = new ThreadingBehavior("SAFE", 2);
        SAFE = r5;
        ThreadingBehavior r6 = new ThreadingBehavior("SAFE_CONDITIONAL", 3);
        SAFE_CONDITIONAL = r6;
        ThreadingBehavior r7 = new ThreadingBehavior("UNSAFE", 4);
        UNSAFE = r7;
        $VALUES = new ThreadingBehavior[]{r3, r4, r5, r6, r7};
    }

    private ThreadingBehavior(String r3, int r4) {
        super(r3, r4);
    }

    public static ThreadingBehavior valueOf(String r3) {
        return (ThreadingBehavior) Enum.valueOf(ThreadingBehavior.class, r3);
    }

    public static ThreadingBehavior[] values() {
        return (ThreadingBehavior[]) $VALUES.clone();
    }
}
