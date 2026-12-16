package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.errorprone.annotations.DoNotMock;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
@DoNotMock
@J2ktIncompatible
public interface Service {

    public static abstract class Listener {
        public void a(State r3, Throwable r4) {
        }

        public void b() {
        }

        public void c() {
        }

        public void d(State r3) {
        }

        public void e(State r3) {
        }
    }

    public static final enum State extends Enum<State> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f38298a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f38299b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f38300c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final State f38301d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final State f38302e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final State f38303f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ State[] f38304g = null;

        static {
            f38298a = new State("NEW", 0);
            f38299b = new State("STARTING", 1);
            f38300c = new State("RUNNING", 2);
            f38301d = new State("STOPPING", 3);
            f38302e = new State("TERMINATED", 4);
            f38303f = new State("FAILED", 5);
            f38304g = d();
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ State[] d() {
            return new State[]{f38298a, f38299b, f38300c, f38301d, f38302e, f38303f};
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) f38304g.clone();
        }
    }

    State state();
}
