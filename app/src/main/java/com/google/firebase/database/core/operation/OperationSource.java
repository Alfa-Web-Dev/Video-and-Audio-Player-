package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.QueryParams;

/* JADX INFO: loaded from: classes4.dex */
public class OperationSource {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final OperationSource f43445d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final OperationSource f43446e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Source f43447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QueryParams f43448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f43449c;

    private static final enum Source extends Enum<Source> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Source f43450a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Source f43451b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Source[] f43452c = null;

        static {
            f43450a = new Source("User", 0);
            f43451b = new Source("Server", 1);
            f43452c = d();
        }

        private Source(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Source[] d() {
            return new Source[]{f43450a, f43451b};
        }

        public static Source valueOf(String r3) {
            return (Source) Enum.valueOf(Source.class, r3);
        }

        public static Source[] values() {
            return (Source[]) f43452c.clone();
        }
    }

    static {
        f43445d = new OperationSource(Source.f43450a, null, false);
        f43446e = new OperationSource(Source.f43451b, null, false);
    }

    public OperationSource(Source r3, QueryParams r4, boolean r5) {
        this.f43447a = r3;
        this.f43448b = r4;
        this.f43449c = r5;
        if (r5 == true) goto L5;
    L8:
        boolean r6 = true;
    L9:
        Utilities.f(r6);
        return;
    L5:
        if (c() == true) goto L8;
        r6 = false;
        goto L9
    }

    public static OperationSource a(QueryParams r3) {
        return new OperationSource(Source.f43451b, r3, true);
    }

    public QueryParams b() {
        return this.f43448b;
    }

    public boolean c() {
        if (this.f43447a != Source.f43451b) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean d() {
        if (this.f43447a != Source.f43450a) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean e() {
        return this.f43449c;
    }

    public String toString() {
        return "OperationSource{source=" + this.f43447a + ", queryParams=" + this.f43448b + ", tagged=" + this.f43449c + '}';
    }
}
