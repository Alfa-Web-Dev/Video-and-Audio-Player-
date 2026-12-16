package com.google.firebase.encoders;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class FieldDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f43802b;

    /* JADX INFO: renamed from: com.google.firebase.encoders.FieldDescriptor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f43803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f43804b;

        Builder(String r3) {
            this.f43804b = null;
            this.f43803a = r3;
        }

        public FieldDescriptor a() {
            String r3 = this.f43803a;
            if (this.f43804b != null) goto L5;
            Map r4 = Collections.EMPTY_MAP;
        L7:
            return new FieldDescriptor(r3, r4, null);
        L5:
            r4 = Collections.unmodifiableMap(new HashMap(this.f43804b));
            goto L7
        }

        public Builder b(Annotation r3) {
            if (this.f43804b != null) goto L5;
            this.f43804b = new HashMap();
        L5:
            this.f43804b.put(r3.annotationType(), r3);
            return this;
        }
    }

    /* synthetic */ FieldDescriptor(String r3, Map r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    public static Builder a(String r3) {
        return new Builder(r3);
    }

    public static FieldDescriptor d(String r3) {
        return new FieldDescriptor(r3, Collections.EMPTY_MAP);
    }

    public String b() {
        return this.f43801a;
    }

    public Annotation c(Class r3) {
        return (Annotation) this.f43802b.get(r3);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FieldDescriptor) == true) goto L8;
        return false;
    L8:
        FieldDescriptor r6 = (FieldDescriptor) r5;
        if (this.f43801a.equals(r6.f43801a) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.f43802b.equals(r6.f43802b) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return (this.f43801a.hashCode() * 31) + this.f43802b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f43801a + ", properties=" + this.f43802b.values() + "}";
    }

    private FieldDescriptor(String r3, Map r4) {
        this.f43801a = r3;
        this.f43802b = r4;
    }
}
