package kotlin.reflect.jvm.internal.impl.incremental.components;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class Position implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f87853c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Position f87854d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87856b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Position a() {
            return Position.d();
        }

        private Companion() {
        }
    }

    static {
        f87853c = new Companion(null);
        f87854d = new Position(-1, -1);
    }

    public Position(int r3, int r4) {
        this.f87855a = r3;
        this.f87856b = r4;
    }

    public static final /* synthetic */ Position d() {
        return f87854d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Position) == true) goto L8;
        return false;
    L8:
        Position r6 = (Position) r5;
        if (this.f87855a == r6.f87855a) goto L12;
        return false;
    L12:
        if (this.f87856b == r6.f87856b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f87855a) * 31) + Integer.hashCode(this.f87856b);
    }

    public String toString() {
        return "Position(line=" + this.f87855a + ", column=" + this.f87856b + ')';
    }
}
