package com.google.firebase.database.core.view;

/* JADX INFO: loaded from: classes4.dex */
public interface Event {

    public static final enum EventType extends Enum<EventType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EventType f43545a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final EventType f43546b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final EventType f43547c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final EventType f43548d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final EventType f43549e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ EventType[] f43550f = null;

        static {
            f43545a = new EventType("CHILD_REMOVED", 0);
            f43546b = new EventType("CHILD_ADDED", 1);
            f43547c = new EventType("CHILD_MOVED", 2);
            f43548d = new EventType("CHILD_CHANGED", 3);
            f43549e = new EventType("VALUE", 4);
            f43550f = d();
        }

        private EventType(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ EventType[] d() {
            return new EventType[]{f43545a, f43546b, f43547c, f43548d, f43549e};
        }

        public static EventType valueOf(String r3) {
            return (EventType) Enum.valueOf(EventType.class, r3);
        }

        public static EventType[] values() {
            return (EventType[]) f43550f.clone();
        }
    }

    void a();

    String toString();
}
