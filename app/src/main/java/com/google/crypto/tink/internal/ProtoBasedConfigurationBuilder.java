package com.google.crypto.tink.internal;

import com.google.crypto.tink.Configuration;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoKeySerializer;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.crypto.tink.SecretKeyAccess;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ProtoBasedConfigurationBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f39171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f39172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f39173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f39174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f39175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f39176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f39177g;

    private static final class InternalProtoBasedConfiguration implements Configuration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f39178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f39179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f39180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InternalProtoKeySerializer f39181d;

        InternalProtoBasedConfiguration(Map r3, Map r4, Map r5, InternalProtoKeySerializer r6) {
            this.f39178a = Collections.unmodifiableMap(new HashMap(r3));
            this.f39179b = Collections.unmodifiableMap(new HashMap(r4));
            this.f39180c = Collections.unmodifiableMap(new HashMap(r5));
            this.f39181d = r6;
        }

        public static /* synthetic */ Object d(InternalProtoBasedConfiguration r3, WrapFunctionAndInputPrimitiveClass r4, KeysetHandleInterface.Entry r5) {
            r3.getClass();
            return r3.i(r5, WrapFunctionAndInputPrimitiveClass.a(r4));
        }

        static /* bridge */ /* synthetic */ Map e(InternalProtoBasedConfiguration r3) {
            return r3.f39178a;
        }

        static /* bridge */ /* synthetic */ Map f(InternalProtoBasedConfiguration r3) {
            return r3.f39179b;
        }

        static /* bridge */ /* synthetic */ InternalProtoKeySerializer g(InternalProtoBasedConfiguration r3) {
            return r3.f39181d;
        }

        static /* bridge */ /* synthetic */ Map h(InternalProtoBasedConfiguration r3) {
            return r3.f39180c;
        }

        private Object i(KeysetHandleInterface.Entry r4, Class r5) {
            Key r6 = r4.getKey();
            PrimitiveConstructor r3 = (PrimitiveConstructor) this.f39179b.get(new PrimitiveConstructorKey(r6.getClass(), r5, null));
            if (r3 == null) goto L7;
            return r3.a(r6);
        L7:
            throw new GeneralSecurityException("No PrimitiveConstructor registered for key class " + r6.getClass().getName() + " and primitive " + r5.getName());
        }

        private Object j(final WrapFunctionAndInputPrimitiveClass r3, KeysetHandleInterface r4) {
            return WrapFunctionAndInputPrimitiveClass.b(r3).b(r4, new u(this, r3));
        }

        @Override // com.google.crypto.tink.Configuration
        public Key a(Parameters r3, Integer r4) {
            KeyCreator r5 = (KeyCreator) this.f39178a.get(r3.getClass());
            if (r5 == null) goto L7;
            return r5.a(r3, r4);
        L7:
            throw new GeneralSecurityException("No KeyCreator registered for " + String.valueOf(r3.getClass()));
        }

        @Override // com.google.crypto.tink.Configuration
        public Object b(KeysetHandleInterface r3, Class r4) {
            WrapFunctionAndInputPrimitiveClass r5 = (WrapFunctionAndInputPrimitiveClass) this.f39180c.get(r4);
            if (r5 == null) goto L7;
            return j(r5, r3);
        L7:
            throw new GeneralSecurityException("No wrapper registered for primitive class: " + r4.getName());
        }

        @Override // com.google.crypto.tink.Configuration
        public Object c(Class r3) {
            if (r3.equals(ProtoKeySerializer.class) == true) goto L5;
            return null;
        L5:
            return r3.cast(this.f39181d);
        }
    }

    private static final class InternalProtoKeySerializer implements ProtoKeySerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f39182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f39183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f39184c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f39185d;

        InternalProtoKeySerializer(Map r3, Map r4, Map r5, Map r6) {
            this.f39182a = Collections.unmodifiableMap(new HashMap(r3));
            this.f39183b = Collections.unmodifiableMap(new HashMap(r4));
            this.f39184c = Collections.unmodifiableMap(new HashMap(r5));
            this.f39185d = Collections.unmodifiableMap(new HashMap(r6));
        }

        static /* bridge */ /* synthetic */ Map e(InternalProtoKeySerializer r3) {
            return r3.f39184c;
        }

        static /* bridge */ /* synthetic */ Map f(InternalProtoKeySerializer r3) {
            return r3.f39182a;
        }

        static /* bridge */ /* synthetic */ Map g(InternalProtoKeySerializer r3) {
            return r3.f39185d;
        }

        static /* bridge */ /* synthetic */ Map h(InternalProtoKeySerializer r3) {
            return r3.f39183b;
        }

        @Override // com.google.crypto.tink.ProtoKeySerializer
        public ProtoKeySerialization a(Key r3, SecretKeyAccess r4) {
            Class<?> r5 = r3.getClass();
            KeySerializer r6 = (KeySerializer) this.f39182a.get(r5);
            if (r6 == null) goto L7;
            return r6.a(r3, r4);
        L7:
            throw new GeneralSecurityException("No Key serializer for " + String.valueOf(r5) + " available");
        }

        @Override // com.google.crypto.tink.ProtoKeySerializer
        public ProtoParametersSerialization b(Parameters r4) {
            Class<?> r3 = r4.getClass();
            ParametersSerializer r5 = (ParametersSerializer) this.f39183b.get(r3);
            if (r5 == null) goto L7;
            return r5.b(r4);
        L7:
            throw new GeneralSecurityException("No Key Format serializer for " + String.valueOf(r3) + " available");
        }

        @Override // com.google.crypto.tink.ProtoKeySerializer
        public Key c(ProtoKeySerialization r3, SecretKeyAccess r4) {
            String r5 = r3.e();
            KeyParser r6 = (KeyParser) this.f39184c.get(r5);
            if (r6 == null) goto L7;
            return r6.c(r3, r4);
        L7:
            throw new GeneralSecurityException("No Key Parser for requested key type " + r5 + " available");
        }

        @Override // com.google.crypto.tink.ProtoKeySerializer
        public Parameters d(ProtoParametersSerialization r4) {
            String r3 = r4.c();
            ParametersParser r5 = (ParametersParser) this.f39185d.get(r3);
            if (r5 == null) goto L7;
            return r5.d(r4);
        L7:
            throw new GeneralSecurityException("No Parameters Parser for requested key type " + r3 + " available");
        }
    }

    @FunctionalInterface
    public interface KeyParser {
        Key c(ProtoKeySerialization r3, SecretKeyAccess r4);
    }

    @FunctionalInterface
    public interface KeySerializer<K extends Key> {
        ProtoKeySerialization a(Key r3, SecretKeyAccess r4);
    }

    @FunctionalInterface
    public interface ParametersParser {
        Parameters d(ProtoParametersSerialization r3);
    }

    @FunctionalInterface
    public interface ParametersSerializer<P extends Parameters> {
        ProtoParametersSerialization b(Parameters r3);
    }

    private static final class PrimitiveConstructorKey {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f39186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f39187b;

        /* synthetic */ PrimitiveConstructorKey(Class r3, Class r4, v r5) {
            this(r3, r4);
        }

        static /* bridge */ /* synthetic */ Class a(PrimitiveConstructorKey r3) {
            return r3.f39186a;
        }

        static /* bridge */ /* synthetic */ Class b(PrimitiveConstructorKey r3) {
            return r3.f39187b;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof PrimitiveConstructorKey) == true) goto L5;
            return false;
        L5:
            PrimitiveConstructorKey r5 = (PrimitiveConstructorKey) r4;
            if (r5.f39186a.equals(this.f39186a) == true) goto L8;
        L11:
            return false;
        L8:
            if (r5.f39187b.equals(this.f39187b) == false) goto L11;
            return true;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.f39186a, this.f39187b});
        }

        public String toString() {
            return this.f39186a.getSimpleName() + " with primitive type: " + this.f39187b.getSimpleName();
        }

        private PrimitiveConstructorKey(Class r3, Class r4) {
            this.f39186a = r3;
            this.f39187b = r4;
        }
    }

    @FunctionalInterface
    public interface WrapFunction<B, P> {
        Object b(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4);
    }

    private static final class WrapFunctionAndInputPrimitiveClass<B, P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f39188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WrapFunction f39189b;

        /* synthetic */ WrapFunctionAndInputPrimitiveClass(Class r3, WrapFunction r4, v r5) {
            this(r3, r4);
        }

        static /* bridge */ /* synthetic */ Class a(WrapFunctionAndInputPrimitiveClass r3) {
            return r3.f39188a;
        }

        static /* bridge */ /* synthetic */ WrapFunction b(WrapFunctionAndInputPrimitiveClass r3) {
            return r3.f39189b;
        }

        private WrapFunctionAndInputPrimitiveClass(Class r3, WrapFunction r4) {
            this.f39188a = r3;
            this.f39189b = r4;
        }
    }

    public ProtoBasedConfigurationBuilder() {
        this.f39171a = new HashMap();
        this.f39172b = new HashMap();
        this.f39173c = new HashMap();
        this.f39174d = new HashMap();
        this.f39175e = new HashMap();
        this.f39176f = new HashMap();
        this.f39177g = new HashMap();
    }

    public ProtoBasedConfigurationBuilder a(Class r3, KeyCreator r4) {
        if (this.f39171a.containsKey(r3) == true) goto L7;
        this.f39171a.put(r3, r4);
        return this;
    L7:
        throw new IllegalArgumentException("KeyCreator for " + String.valueOf(r3) + " already added.");
    }

    public ProtoBasedConfigurationBuilder b(String r3, KeyParser r4) {
        if (this.f39176f.containsKey(r3) == true) goto L7;
        this.f39176f.put(r3, r4);
        return this;
    L7:
        throw new IllegalArgumentException("KeyParser for " + r3 + " already added.");
    }

    public ProtoBasedConfigurationBuilder c(Class r3, KeySerializer r4) {
        if (this.f39174d.containsKey(r3) == true) goto L7;
        this.f39174d.put(r3, r4);
        return this;
    L7:
        throw new IllegalArgumentException("KeySerializer for " + String.valueOf(r3) + " already added.");
    }

    public ProtoBasedConfigurationBuilder d(String r3, ParametersParser r4) {
        if (this.f39177g.containsKey(r3) == true) goto L7;
        this.f39177g.put(r3, r4);
        return this;
    L7:
        throw new IllegalArgumentException("ParametersParser for " + r3 + " already added.");
    }

    public ProtoBasedConfigurationBuilder e(Class r3, ParametersSerializer r4) {
        if (this.f39175e.containsKey(r3) == true) goto L7;
        this.f39175e.put(r3, r4);
        return this;
    L7:
        throw new IllegalArgumentException("ParametersSerializer for " + String.valueOf(r3) + " already added.");
    }

    public ProtoBasedConfigurationBuilder f(PrimitiveConstructor.PrimitiveConstructionFunction r3, Class r4, Class r5) {
        PrimitiveConstructorKey r6 = new PrimitiveConstructorKey(r4, r5, null);
        if (this.f39172b.containsKey(r6) == true) goto L7;
        this.f39172b.put(r6, PrimitiveConstructor.b(r3, r4, r5));
        return this;
    L7:
        throw new IllegalArgumentException("PrimitiveConstructor for " + String.valueOf(r4) + " and primitive " + String.valueOf(r5) + " already added.");
    }

    public ProtoBasedConfigurationBuilder g(Class r4, Class r5, WrapFunction r6) {
        if (this.f39173c.containsKey(r4) == true) goto L7;
        this.f39173c.put(r4, new WrapFunctionAndInputPrimitiveClass(r5, r6, null));
        return this;
    L7:
        throw new IllegalArgumentException("PrimitiveWrapper for " + String.valueOf(r4) + " already added.");
    }

    public Configuration h() {
        InternalProtoKeySerializer r3 = new InternalProtoKeySerializer(this.f39174d, this.f39175e, this.f39176f, this.f39177g);
        return new InternalProtoBasedConfiguration(this.f39171a, this.f39172b, this.f39173c, r3);
    }

    public ProtoBasedConfigurationBuilder i(Configuration r6) {
        if ((r6 instanceof InternalProtoBasedConfiguration) == false) goto L62;
        InternalProtoBasedConfiguration r7 = (InternalProtoBasedConfiguration) r6;
        Iterator r3 = InternalProtoBasedConfiguration.e(r7).entrySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L12;
        Map.Entry r4 = (Map.Entry) r3.next();
        if (this.f39171a.containsKey(r4.getKey()) == true) goto L11;
        this.f39171a.put((Class) r4.getKey(), (KeyCreator) r4.getValue());
        goto L6
    L11:
        throw new IllegalArgumentException("KeyCreator for " + String.valueOf(r4.getKey()) + " already added.");
    L12:
        Iterator r5 = InternalProtoBasedConfiguration.f(r7).entrySet().iterator();
    L14:
        if (r5.hasNext() == false) goto L20;
        Map.Entry r8 = (Map.Entry) r5.next();
        PrimitiveConstructorKey r9 = (PrimitiveConstructorKey) r8.getKey();
        if (this.f39172b.containsKey(r9) == true) goto L19;
        this.f39172b.put(r9, (PrimitiveConstructor) r8.getValue());
        goto L14
    L19:
        throw new IllegalArgumentException("PrimitiveConstructor for " + String.valueOf(PrimitiveConstructorKey.a(r9)) + " and primitive " + String.valueOf(PrimitiveConstructorKey.b(r9)) + " already added.");
    L20:
        Iterator r10 = InternalProtoBasedConfiguration.h(r7).entrySet().iterator();
    L22:
        if (r10.hasNext() == false) goto L28;
        Map.Entry r11 = (Map.Entry) r10.next();
        Class r12 = (Class) r11.getKey();
        if (this.f39173c.containsKey(r12) == true) goto L27;
        this.f39173c.put(r12, (WrapFunctionAndInputPrimitiveClass) r11.getValue());
        goto L22
    L27:
        throw new IllegalArgumentException("PrimitiveWrapper for " + String.valueOf(r12) + " already added.");
    L28:
        Iterator r13 = InternalProtoKeySerializer.f(InternalProtoBasedConfiguration.g(r7)).entrySet().iterator();
    L30:
        if (r13.hasNext() == false) goto L36;
        Map.Entry r14 = (Map.Entry) r13.next();
        if (this.f39174d.containsKey(r14.getKey()) == true) goto L35;
        this.f39174d.put((Class) r14.getKey(), (KeySerializer) r14.getValue());
        goto L30
    L35:
        throw new IllegalArgumentException("KeySerializer for " + String.valueOf(r14.getKey()) + " already added.");
    L36:
        Iterator r15 = InternalProtoKeySerializer.h(InternalProtoBasedConfiguration.g(r7)).entrySet().iterator();
    L38:
        if (r15.hasNext() == false) goto L44;
        Map.Entry r16 = (Map.Entry) r15.next();
        if (this.f39175e.containsKey(r16.getKey()) == true) goto L43;
        this.f39175e.put((Class) r16.getKey(), (ParametersSerializer) r16.getValue());
        goto L38
    L43:
        throw new IllegalArgumentException("ParametersSerializer for " + String.valueOf(r16.getKey()) + " already added.");
    L44:
        Iterator r17 = InternalProtoKeySerializer.e(InternalProtoBasedConfiguration.g(r7)).entrySet().iterator();
    L46:
        if (r17.hasNext() == false) goto L52;
        Map.Entry r18 = (Map.Entry) r17.next();
        if (this.f39176f.containsKey(r18.getKey()) == true) goto L51;
        this.f39176f.put((String) r18.getKey(), (KeyParser) r18.getValue());
        goto L46
    L51:
        throw new IllegalArgumentException("KeyParser for " + ((String) r18.getKey()) + " already added.");
    L52:
        Iterator r19 = InternalProtoKeySerializer.g(InternalProtoBasedConfiguration.g(r7)).entrySet().iterator();
    L54:
        if (r19.hasNext() == false) goto L60;
        Map.Entry r20 = (Map.Entry) r19.next();
        if (this.f39177g.containsKey(r20.getKey()) == true) goto L59;
        this.f39177g.put((String) r20.getKey(), (ParametersParser) r20.getValue());
        goto L54
    L59:
        throw new IllegalArgumentException("ParametersParser for " + ((String) r20.getKey()) + " already added.");
    L60:
        return this;
    L62:
        throw new IllegalArgumentException("Configuration parameter must be created by a ProtoBasedConfigurationBuilder");
    }
}
