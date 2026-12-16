package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Operation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final OperationType f43437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final OperationSource f43438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Path f43439c;

    public static final enum OperationType extends Enum<OperationType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final OperationType f43440a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final OperationType f43441b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final OperationType f43442c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final OperationType f43443d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ OperationType[] f43444e = null;

        static {
            f43440a = new OperationType("Overwrite", 0);
            f43441b = new OperationType("Merge", 1);
            f43442c = new OperationType("AckUserWrite", 2);
            f43443d = new OperationType("ListenComplete", 3);
            f43444e = d();
        }

        private OperationType(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ OperationType[] d() {
            return new OperationType[]{f43440a, f43441b, f43442c, f43443d};
        }

        public static OperationType valueOf(String r3) {
            return (OperationType) Enum.valueOf(OperationType.class, r3);
        }

        public static OperationType[] values() {
            return (OperationType[]) f43444e.clone();
        }
    }

    protected Operation(OperationType r3, OperationSource r4, Path r5) {
        this.f43437a = r3;
        this.f43438b = r4;
        this.f43439c = r5;
    }

    public Path a() {
        return this.f43439c;
    }

    public OperationSource b() {
        return this.f43438b;
    }

    public OperationType c() {
        return this.f43437a;
    }

    public abstract Operation d(ChildKey r3);
}
