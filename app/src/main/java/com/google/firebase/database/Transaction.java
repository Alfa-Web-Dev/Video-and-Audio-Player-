package com.google.firebase.database;

import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes4.dex */
public class Transaction {

    /* JADX INFO: renamed from: com.google.firebase.database.Transaction$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface Handler {
        void a(DatabaseError r3, boolean r4, DataSnapshot r5);

        Result b(MutableData r3);
    }

    public static class Result {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f42900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Node f42901b;

        /* synthetic */ Result(boolean r3, Node r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        public Node a() {
            return this.f42901b;
        }

        public boolean b() {
            return this.f42900a;
        }

        private Result(boolean r3, Node r4) {
            this.f42900a = r3;
            this.f42901b = r4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Result a() {
        return new Result(false, null, 0 == true ? 1 : 0);
    }
}
