package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.Beta;
import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@GwtCompatible
public final class Enums {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f35393a = null;

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Enums$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class StringConverter<T extends Enum<T>> extends Converter<String, T> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f35394b;

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object d(Object r3) {
            return g((Enum) r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter, com.google.api.client.repackaged.com.google.common.base.Function
        public boolean equals(Object r3) {
            if ((r3 instanceof StringConverter) == true) goto L5;
            return false;
        L5:
            return this.f35394b.equals(((StringConverter) r3).f35394b);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object f(Object r3) {
            return h((String) r3);
        }

        protected String g(Enum r3) {
            return r3.name();
        }

        protected Enum h(String r3) {
            return Enum.valueOf(this.f35394b, r3);
        }

        public int hashCode() {
            return this.f35394b.hashCode();
        }

        public String toString() {
            return "Enums.stringConverter(" + this.f35394b.getName() + ".class)";
        }
    }

    private static final class ValueOfFunction<T extends Enum<T>> implements Function<String, T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f35395a;

        public Enum a(String r3) {
            return Enum.valueOf(this.f35395a, r3);
        L4:
            return null;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Function
        public /* bridge */ /* synthetic */ Object apply(Object r3) {
            return a((String) r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Function
        public boolean equals(Object r3) {
            if ((r3 instanceof ValueOfFunction) == true) goto L5;
            return false;
        L5:
            if (this.f35395a.equals(((ValueOfFunction) r3).f35395a) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            return this.f35395a.hashCode();
        }

        public String toString() {
            return "Enums.valueOf(" + this.f35395a + ")";
        }
    }

    static {
        f35393a = new WeakHashMap();
    }
}
