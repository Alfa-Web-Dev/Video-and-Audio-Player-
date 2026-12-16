package com.google.common.graph;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class GraphConstants {

    static final enum Presence extends Enum<Presence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Presence f37336a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ Presence[] f37337b = null;

        static {
            f37336a = new Presence("EDGE_EXISTS", 0);
            f37337b = d();
        }

        private Presence(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Presence[] d() {
            return new Presence[]{f37336a};
        }

        public static Presence valueOf(String r3) {
            return (Presence) Enum.valueOf(Presence.class, r3);
        }

        public static Presence[] values() {
            return (Presence[]) f37337b.clone();
        }
    }
}
