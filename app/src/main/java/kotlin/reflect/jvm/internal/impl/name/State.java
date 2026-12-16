package kotlin.reflect.jvm.internal.impl.name;

/* JADX INFO: loaded from: classes7.dex */
final enum State extends Enum<State> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final State f89381a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final State f89382b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final State f89383c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ State[] f89384d = null;

    static {
        f89381a = new State("BEGINNING", 0);
        f89382b = new State("MIDDLE", 1);
        f89383c = new State("AFTER_DOT", 2);
        f89384d = d();
    }

    private State(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ State[] d() {
        return new State[]{f89381a, f89382b, f89383c};
    }

    public static State valueOf(String r3) {
        return (State) Enum.valueOf(State.class, r3);
    }

    public static State[] values() {
        return (State[]) f89384d.clone();
    }
}
