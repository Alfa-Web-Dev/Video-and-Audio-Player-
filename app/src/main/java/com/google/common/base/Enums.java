package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.io.Serializable;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class Enums {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f35697a = null;

    @GwtIncompatible
    private static final class StringConverter<T extends Enum<T>> extends Converter<String, T> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f35698b;

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object d(Object r3) {
            return i((Enum) r3);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object r3) {
            if ((r3 instanceof StringConverter) == true) goto L5;
            return false;
        L5:
            return this.f35698b.equals(((StringConverter) r3).f35698b);
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object f(Object r3) {
            return j((String) r3);
        }

        public int hashCode() {
            return this.f35698b.hashCode();
        }

        protected String i(Enum r3) {
            return r3.name();
        }

        protected Enum j(String r3) {
            return Enum.valueOf(this.f35698b, r3);
        }

        public String toString() {
            return "Enums.stringConverter(" + this.f35698b.getName() + ".class)";
        }
    }

    static {
        f35697a = new WeakHashMap();
    }
}
