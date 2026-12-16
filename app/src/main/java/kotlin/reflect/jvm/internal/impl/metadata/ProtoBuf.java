package kotlin.reflect.jvm.internal.impl.metadata;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import com.google.android.gms.cast.MediaError;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ProtocolStringList;

/* JADX INFO: loaded from: classes7.dex */
public final class ProtoBuf {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Annotation extends GeneratedMessageLite implements AnnotationOrBuilder {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Annotation f88563h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Parser f88564i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f88565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f88566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88567d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f88568e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f88569f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f88570g;

        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private static final Argument f88571h = null;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public static Parser f88572i;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ByteString f88573b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f88574c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88575d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Value f88576e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private byte f88577f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f88578g;

            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private int f88579b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private int f88580c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private Value f88581d;

                private Builder() {
                    this.f88581d = Value.J();
                    s();
                }

                static /* synthetic */ Builder m() {
                    return r();
                }

                private static Builder r() {
                    return new Builder();
                }

                private void s() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                    return u(r3, r4);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                public /* bridge */ /* synthetic */ MessageLite build() {
                    return n();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                    return q();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                public /* bridge */ /* synthetic */ Object clone() {
                    return q();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                    return u(r3, r4);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                    return q();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                    return t((Argument) r3);
                }

                public Argument n() {
                    Argument r3 = o();
                    if (r3.isInitialized() == false) goto L6;
                    return r3;
                L6:
                    throw AbstractMessageLite.Builder.f(r3);
                }

                public Argument o() {
                    Argument r3 = new Argument(this, null);
                    int r4 = this.f88579b;
                    int r5 = 1;
                    if ((r4 & 1) == 1) goto L6;
                    r5 = 0;
                L6:
                    Argument.p(r3, this.f88580c);
                    if ((r4 & 2) != 2) goto L9;
                    r5 = r5 | 2;
                L9:
                    Argument.q(r3, this.f88581d);
                    Argument.r(r3, r5);
                    return r3;
                }

                public Builder q() {
                    return r().t(o());
                }

                public Builder t(Argument r3) {
                    if (r3 != Argument.t()) goto L6;
                    return this;
                L6:
                    if (r3.w() == false) goto L9;
                    w(r3.u());
                L9:
                    if (r3.x() == false) goto L11;
                    v(r3.v());
                L11:
                    l(i().d(Argument.s(r3)));
                    return this;
                }

                public Builder u(CodedInputStream r3, ExtensionRegistryLite r4) {
                    Argument r5 = null;
                    Argument r6 = (Argument) Argument.f88572i.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                    if (r6 == null) goto L6;
                    t(r6);
                L6:
                    return this;
                L9:
                    e = move-exception;
                    Argument r7 = (Argument) e.d();     // Catch: Throwable -> L7
                    throw e;     // Catch: Throwable -> L12
                L12:
                    th = th;
                    r5 = r7;
                L14:
                    if (r5 == null) goto L16;
                    t(r5);
                L16:
                    throw th;
                L7:
                    th = th;
                    goto L14
                }

                public Builder v(Value r4) {
                    if ((this.f88579b & 2) == 2) goto L5;
                L7:
                    this.f88581d = r4;
                L8:
                    this.f88579b |= 2;
                    return this;
                L5:
                    if (this.f88581d == Value.J()) goto L7;
                    this.f88581d = Value.d0(this.f88581d).v(r4).o();
                    goto L8
                }

                public Builder w(int r3) {
                    this.f88579b |= 1;
                    this.f88580c = r3;
                    return this;
                }
            }

            public static final class Value extends GeneratedMessageLite implements ValueOrBuilder {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                private static final Value f88582q = null;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                public static Parser f88583r;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final ByteString f88584b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private int f88585c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private Type f88586d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private long f88587e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private float f88588f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private double f88589g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                private int f88590h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                private int f88591i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                private int f88592j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                private Annotation f88593k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                private List f88594l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                private int f88595m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                private int f88596n;

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                private byte f88597o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                private int f88598p;

                public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ValueOrBuilder {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private int f88599b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private Type f88600c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    private long f88601d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    private float f88602e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    private double f88603f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    private int f88604g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    private int f88605h;

                    /* JADX INFO: renamed from: i, reason: collision with root package name */
                    private int f88606i;

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    private Annotation f88607j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    private List f88608k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    private int f88609l;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    private int f88610m;

                    private Builder() {
                        this.f88600c = Type.f88611b;
                        this.f88607j = Annotation.x();
                        this.f88608k = Collections.EMPTY_LIST;
                        t();
                    }

                    static /* synthetic */ Builder m() {
                        return r();
                    }

                    private static Builder r() {
                        return new Builder();
                    }

                    private void s() {
                        if ((this.f88599b & 256) == 256) goto L6;
                        this.f88608k = new ArrayList(this.f88608k);
                        this.f88599b |= 256;
                        return;
                    }

                    private void t() {
                    }

                    public Builder A(int r3) {
                        this.f88599b |= 64;
                        this.f88606i = r3;
                        return this;
                    }

                    public Builder B(int r3) {
                        this.f88599b |= 1024;
                        this.f88610m = r3;
                        return this;
                    }

                    public Builder C(float r3) {
                        this.f88599b |= 4;
                        this.f88602e = r3;
                        return this;
                    }

                    public Builder D(long r3) {
                        this.f88599b |= 2;
                        this.f88601d = r3;
                        return this;
                    }

                    public Builder E(int r3) {
                        this.f88599b |= 16;
                        this.f88604g = r3;
                        return this;
                    }

                    public Builder F(Type r3) {
                        r3.getClass();
                        this.f88599b |= 1;
                        this.f88600c = r3;
                        return this;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                    public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                        return w(r3, r4);
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                    public /* bridge */ /* synthetic */ MessageLite build() {
                        return n();
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                    public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                        return q();
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                    public /* bridge */ /* synthetic */ Object clone() {
                        return q();
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                    public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                        return w(r3, r4);
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                    public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                        return q();
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                    public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                        return v((Value) r3);
                    }

                    public Value n() {
                        Value r3 = o();
                        if (r3.isInitialized() == false) goto L6;
                        return r3;
                    L6:
                        throw AbstractMessageLite.Builder.f(r3);
                    }

                    public Value o() {
                        Value r3 = new Value(this, null);
                        int r4 = this.f88599b;
                        int r5 = 1;
                        if ((r4 & 1) == 1) goto L6;
                        r5 = 0;
                    L6:
                        Value.p(r3, this.f88600c);
                        if ((r4 & 2) != 2) goto L9;
                        r5 = r5 | 2;
                    L9:
                        Value.q(r3, this.f88601d);
                        if ((r4 & 4) != 4) goto L12;
                        r5 = r5 | 4;
                    L12:
                        Value.r(r3, this.f88602e);
                        if ((r4 & 8) != 8) goto L15;
                        r5 = r5 | 8;
                    L15:
                        Value.s(r3, this.f88603f);
                        if ((r4 & 16) != 16) goto L18;
                        r5 = r5 | 16;
                    L18:
                        Value.t(r3, this.f88604g);
                        if ((r4 & 32) != 32) goto L21;
                        r5 = r5 | 32;
                    L21:
                        Value.u(r3, this.f88605h);
                        if ((r4 & 64) != 64) goto L24;
                        r5 = r5 | 64;
                    L24:
                        Value.v(r3, this.f88606i);
                        if ((r4 & 128) != 128) goto L27;
                        r5 = r5 | 128;
                    L27:
                        Value.w(r3, this.f88607j);
                        if ((this.f88599b & 256) != 256) goto L30;
                        this.f88608k = Collections.unmodifiableList(this.f88608k);
                        this.f88599b &= -257;
                    L30:
                        Value.y(r3, this.f88608k);
                        if ((r4 & 512) != 512) goto L33;
                        r5 = r5 | 256;
                    L33:
                        Value.z(r3, this.f88609l);
                        if ((r4 & 1024) != 1024) goto L36;
                        r5 = r5 | 512;
                    L36:
                        Value.A(r3, this.f88610m);
                        Value.B(r3, r5);
                        return r3;
                    }

                    public Builder q() {
                        return r().v(o());
                    }

                    public Builder u(Annotation r4) {
                        if ((this.f88599b & 128) == 128) goto L5;
                    L7:
                        this.f88607j = r4;
                    L8:
                        this.f88599b |= 128;
                        return this;
                    L5:
                        if (this.f88607j == Annotation.x()) goto L7;
                        this.f88607j = Annotation.C(this.f88607j).u(r4).o();
                        goto L8
                    }

                    public Builder v(Value r3) {
                        if (r3 != Value.J()) goto L6;
                        return this;
                    L6:
                        if (r3.a0() == false) goto L9;
                        F(r3.Q());
                    L9:
                        if (r3.Y() == false) goto L12;
                        D(r3.O());
                    L12:
                        if (r3.X() == false) goto L15;
                        C(r3.N());
                    L15:
                        if (r3.U() == false) goto L18;
                        z(r3.K());
                    L18:
                        if (r3.Z() == false) goto L21;
                        E(r3.P());
                    L21:
                        if (r3.T() == false) goto L24;
                        y(r3.I());
                    L24:
                        if (r3.V() == false) goto L27;
                        A(r3.L());
                    L27:
                        if (r3.R() == false) goto L30;
                        u(r3.D());
                    L30:
                        if (Value.x(r3).isEmpty() == true) goto L36;
                        if (this.f88608k.isEmpty() == false) goto L34;
                        this.f88608k = Value.x(r3);
                        this.f88599b &= -257;
                        goto L36
                    L34:
                        s();
                        this.f88608k.addAll(Value.x(r3));
                    L36:
                        if (r3.S() == false) goto L39;
                        x(r3.E());
                    L39:
                        if (r3.W() == false) goto L41;
                        B(r3.M());
                    L41:
                        l(i().d(Value.C(r3)));
                        return this;
                    }

                    public Builder w(CodedInputStream r3, ExtensionRegistryLite r4) {
                        Value r5 = null;
                        Value r6 = (Value) Value.f88583r.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                        if (r6 == null) goto L6;
                        v(r6);
                    L6:
                        return this;
                    L9:
                        e = move-exception;
                        Value r7 = (Value) e.d();     // Catch: Throwable -> L7
                        throw e;     // Catch: Throwable -> L12
                    L12:
                        th = th;
                        r5 = r7;
                    L14:
                        if (r5 == null) goto L16;
                        v(r5);
                    L16:
                        throw th;
                    L7:
                        th = th;
                        goto L14
                    }

                    public Builder x(int r3) {
                        this.f88599b |= 512;
                        this.f88609l = r3;
                        return this;
                    }

                    public Builder y(int r3) {
                        this.f88599b |= 32;
                        this.f88605h = r3;
                        return this;
                    }

                    public Builder z(double r3) {
                        this.f88599b |= 8;
                        this.f88603f = r3;
                        return this;
                    }
                }

                public static final enum Type extends Enum<Type> implements Internal.EnumLite {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public static final Type f88611b = null;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public static final Type f88612c = null;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public static final Type f88613d = null;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public static final Type f88614e = null;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public static final Type f88615f = null;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public static final Type f88616g = null;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    public static final Type f88617h = null;

                    /* JADX INFO: renamed from: i, reason: collision with root package name */
                    public static final Type f88618i = null;

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    public static final Type f88619j = null;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    public static final Type f88620k = null;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    public static final Type f88621l = null;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    public static final Type f88622m = null;

                    /* JADX INFO: renamed from: n, reason: collision with root package name */
                    public static final Type f88623n = null;

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    private static Internal.EnumLiteMap f88624o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    private static final /* synthetic */ Type[] f88625p = null;

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    private final int f88626a;

                    static {
                        Type r3 = new Type("BYTE", 0, 0, 0);
                        f88611b = r3;
                        Type r4 = new Type("CHAR", 1, 1, 1);
                        f88612c = r4;
                        Type r5 = new Type("SHORT", 2, 2, 2);
                        f88613d = r5;
                        Type r6 = new Type("INT", 3, 3, 3);
                        f88614e = r6;
                        Type r7 = new Type("LONG", 4, 4, 4);
                        f88615f = r7;
                        Type r8 = new Type("FLOAT", 5, 5, 5);
                        f88616g = r8;
                        Type r9 = new Type("DOUBLE", 6, 6, 6);
                        f88617h = r9;
                        Type r10 = new Type("BOOLEAN", 7, 7, 7);
                        f88618i = r10;
                        Type r11 = new Type("STRING", 8, 8, 8);
                        f88619j = r11;
                        Type r12 = new Type("CLASS", 9, 9, 9);
                        f88620k = r12;
                        Type r13 = new Type("ENUM", 10, 10, 10);
                        f88621l = r13;
                        Type r14 = new Type("ANNOTATION", 11, 11, 11);
                        f88622m = r14;
                        Type r15 = new Type("ARRAY", 12, 12, 12);
                        f88623n = r15;
                        f88625p = new Type[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15};
                        f88624o = new AnonymousClass1();
                    }

                    private Type(String r3, int r4, int r5, int r6) {
                        super(r3, r4);
                        this.f88626a = r6;
                    }

                    public static Type a(int r3) {
                        switch(r3) {
                            case 0: goto L30;
                            case 1: goto L28;
                            case 2: goto L26;
                            case 3: goto L24;
                            case 4: goto L22;
                            case 5: goto L20;
                            case 6: goto L18;
                            case 7: goto L16;
                            case 8: goto L14;
                            case 9: goto L12;
                            case 10: goto L10;
                            case 11: goto L8;
                            case 12: goto L6;
                            default: goto L3;
                        };
                    L3:
                        return null;
                    L6:
                        return f88623n;
                    L8:
                        return f88622m;
                    L10:
                        return f88621l;
                    L12:
                        return f88620k;
                    L14:
                        return f88619j;
                    L16:
                        return f88618i;
                    L18:
                        return f88617h;
                    L20:
                        return f88616g;
                    L22:
                        return f88615f;
                    L24:
                        return f88614e;
                    L26:
                        return f88613d;
                    L28:
                        return f88612c;
                    L30:
                        return f88611b;
                    }

                    public static Type valueOf(String r3) {
                        return (Type) Enum.valueOf(Type.class, r3);
                    }

                    public static Type[] values() {
                        return (Type[]) f88625p.clone();
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.f88626a;
                    }
                }

                static {
                    f88583r = new AnonymousClass1();
                    Value r3 = new Value(true);
                    f88582q = r3;
                    r3.b0();
                }

                /* synthetic */ Value(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
                    this(r3, r4);
                }

                static /* synthetic */ int A(Value r3, int r4) {
                    r3.f88596n = r4;
                    return r4;
                }

                static /* synthetic */ int B(Value r3, int r4) {
                    r3.f88585c = r4;
                    return r4;
                }

                static /* synthetic */ ByteString C(Value r3) {
                    return r3.f88584b;
                }

                public static Value J() {
                    return f88582q;
                }

                private void b0() {
                    this.f88586d = Type.f88611b;
                    this.f88587e = 0;
                    this.f88588f = 0.0f;
                    this.f88589g = 0.0d;
                    this.f88590h = 0;
                    this.f88591i = 0;
                    this.f88592j = 0;
                    this.f88593k = Annotation.x();
                    this.f88594l = Collections.EMPTY_LIST;
                    this.f88595m = 0;
                    this.f88596n = 0;
                }

                public static Builder c0() {
                    return Builder.m();
                }

                public static Builder d0(Value r3) {
                    return c0().v(r3);
                }

                static /* synthetic */ Type p(Value r3, Type r4) {
                    r3.f88586d = r4;
                    return r4;
                }

                static /* synthetic */ long q(Value r3, long r4) {
                    r3.f88587e = r4;
                    return r4;
                }

                static /* synthetic */ float r(Value r3, float r4) {
                    r3.f88588f = r4;
                    return r4;
                }

                static /* synthetic */ double s(Value r3, double r4) {
                    r3.f88589g = r4;
                    return r4;
                }

                static /* synthetic */ int t(Value r3, int r4) {
                    r3.f88590h = r4;
                    return r4;
                }

                static /* synthetic */ int u(Value r3, int r4) {
                    r3.f88591i = r4;
                    return r4;
                }

                static /* synthetic */ int v(Value r3, int r4) {
                    r3.f88592j = r4;
                    return r4;
                }

                static /* synthetic */ Annotation w(Value r3, Annotation r4) {
                    r3.f88593k = r4;
                    return r4;
                }

                static /* synthetic */ List x(Value r3) {
                    return r3.f88594l;
                }

                static /* synthetic */ List y(Value r3, List r4) {
                    r3.f88594l = r4;
                    return r4;
                }

                static /* synthetic */ int z(Value r3, int r4) {
                    r3.f88595m = r4;
                    return r4;
                }

                public Annotation D() {
                    return this.f88593k;
                }

                public int E() {
                    return this.f88595m;
                }

                public Value F(int r3) {
                    return (Value) this.f88594l.get(r3);
                }

                public int G() {
                    return this.f88594l.size();
                }

                public List H() {
                    return this.f88594l;
                }

                public int I() {
                    return this.f88591i;
                }

                public double K() {
                    return this.f88589g;
                }

                public int L() {
                    return this.f88592j;
                }

                public int M() {
                    return this.f88596n;
                }

                public float N() {
                    return this.f88588f;
                }

                public long O() {
                    return this.f88587e;
                }

                public int P() {
                    return this.f88590h;
                }

                public Type Q() {
                    return this.f88586d;
                }

                public boolean R() {
                    if ((this.f88585c & 128) != 128) goto L6;
                    return true;
                L6:
                    return false;
                }

                public boolean S() {
                    if ((this.f88585c & 256) != 256) goto L6;
                    return true;
                L6:
                    return false;
                }

                public boolean T() {
                    if ((this.f88585c & 32) != 32) goto L6;
                    return true;
                L6:
                    return false;
                }

                public boolean U() {
                    if ((this.f88585c & 8) != 8) goto L6;
                    return true;
                L6:
                    return false;
                }

                public boolean V() {
                    if ((this.f88585c & 64) != 64) goto L6;
                    return true;
                L6:
                    return false;
                }

                public boolean W() {
                    if ((this.f88585c & 512) != 512) goto L6;
                    return true;
                L6:
                    return false;
                }

                public boolean X() {
                    if ((this.f88585c & 4) != 4) goto L6;
                    return true;
                L6:
                    return false;
                }

                public boolean Y() {
                    if ((this.f88585c & 2) != 2) goto L6;
                    return true;
                L6:
                    return false;
                }

                public boolean Z() {
                    if ((this.f88585c & 16) != 16) goto L6;
                    return true;
                L6:
                    return false;
                }

                public boolean a0() {
                    if ((this.f88585c & 1) != 1) goto L5;
                    return true;
                L5:
                    return false;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public void b(CodedOutputStream r6) {
                    getSerializedSize();
                    if ((this.f88585c & 1) != 1) goto L6;
                    r6.S(1, this.f88586d.getNumber());
                L6:
                    if ((this.f88585c & 2) != 2) goto L9;
                    r6.t0(2, this.f88587e);
                L9:
                    if ((this.f88585c & 4) != 4) goto L12;
                    r6.W(3, this.f88588f);
                L12:
                    if ((this.f88585c & 8) != 8) goto L15;
                    r6.Q(4, this.f88589g);
                L15:
                    if ((this.f88585c & 16) != 16) goto L18;
                    r6.a0(5, this.f88590h);
                L18:
                    if ((this.f88585c & 32) != 32) goto L21;
                    r6.a0(6, this.f88591i);
                L21:
                    if ((this.f88585c & 64) != 64) goto L24;
                    r6.a0(7, this.f88592j);
                L24:
                    if ((this.f88585c & 128) != 128) goto L26;
                    r6.d0(8, this.f88593k);
                L26:
                    int r3 = 0;
                L28:
                    if (r3 >= this.f88594l.size()) goto L31;
                    r6.d0(9, (MessageLite) this.f88594l.get(r3));
                    r3 = r3 + 1;
                    goto L28
                L31:
                    if ((this.f88585c & 512) != 512) goto L34;
                    r6.a0(10, this.f88596n);
                L34:
                    if ((this.f88585c & 256) != 256) goto L36;
                    r6.a0(11, this.f88595m);
                L36:
                    r6.i0(this.f88584b);
                }

                public Builder e0() {
                    return c0();
                }

                public Builder f0() {
                    return d0(this);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public Parser getParserForType() {
                    return f88583r;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public int getSerializedSize() {
                    int r3 = this.f88598p;
                    if (r3 == (-1)) goto L5;
                    return r3;
                L5:
                    int r4 = 0;
                    if ((this.f88585c & 1) != 1) goto L8;
                    int r5 = CodedOutputStream.h(1, this.f88586d.getNumber());
                L10:
                    if ((this.f88585c & 2) != 2) goto L13;
                    r5 = r5 + CodedOutputStream.A(2, this.f88587e);
                L13:
                    if ((this.f88585c & 4) != 4) goto L16;
                    r5 = r5 + CodedOutputStream.l(3, this.f88588f);
                L16:
                    if ((this.f88585c & 8) != 8) goto L19;
                    r5 = r5 + CodedOutputStream.f(4, this.f88589g);
                L19:
                    if ((this.f88585c & 16) != 16) goto L22;
                    r5 = r5 + CodedOutputStream.o(5, this.f88590h);
                L22:
                    if ((this.f88585c & 32) != 32) goto L25;
                    r5 = r5 + CodedOutputStream.o(6, this.f88591i);
                L25:
                    if ((this.f88585c & 64) != 64) goto L28;
                    r5 = r5 + CodedOutputStream.o(7, this.f88592j);
                L28:
                    if ((this.f88585c & 128) != 128) goto L31;
                    r5 = r5 + CodedOutputStream.s(8, this.f88593k);
                L31:
                    if (r4 >= this.f88594l.size()) goto L34;
                    r5 = r5 + CodedOutputStream.s(9, (MessageLite) this.f88594l.get(r4));
                    r4 = r4 + 1;
                    goto L31
                L34:
                    if ((this.f88585c & 512) != 512) goto L37;
                    r5 = r5 + CodedOutputStream.o(10, this.f88596n);
                L37:
                    if ((this.f88585c & 256) != 256) goto L39;
                    r5 = r5 + CodedOutputStream.o(11, this.f88595m);
                L39:
                    int r6 = r5 + this.f88584b.size();
                    this.f88598p = r6;
                    return r6;
                L8:
                    r5 = 0;
                    goto L10
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    byte r3 = this.f88597o;
                    if (r3 != 1) goto L6;
                    return true;
                L6:
                    if (r3 != 0) goto L9;
                    return false;
                L9:
                    if (R() == true) goto L11;
                L14:
                    int r4 = 0;
                L16:
                    if (r4 >= G()) goto L22;
                    if (F(r4).isInitialized() == false) goto L19;
                    r4 = r4 + 1;
                    goto L16
                L19:
                    this.f88597o = 0;
                    return false;
                L22:
                    this.f88597o = 1;
                    return true;
                L11:
                    if (D().isInitialized() == true) goto L14;
                    this.f88597o = 0;
                    return false;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
                    return e0();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
                    return f0();
                }

                /* synthetic */ Value(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
                    this(r3);
                }

                private Value(GeneratedMessageLite.Builder r3) {
                    super(r3);
                    this.f88597o = -1;
                    this.f88598p = -1;
                    this.f88584b = r3.i();
                }

                private Value(boolean r3) {
                    this.f88597o = -1;
                    this.f88598p = -1;
                    this.f88584b = ByteString.f89396a;
                }

                private Value(CodedInputStream r10, ExtensionRegistryLite r11) {
                    this.f88597o = -1;
                    this.f88598p = -1;
                    b0();
                    ByteString.Output r3 = ByteString.v();
                    CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
                    boolean r5 = false;
                    char r6 = 0;
                L4:
                    if (r5 == true) goto L56;
                    int r7 = r10.K();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    switch(r7) {
                        case 0: goto L9;
                        case 8: goto L36;
                        case 16: goto L35;
                        case 29: goto L34;
                        case 33: goto L33;
                        case 40: goto L32;
                        case 48: goto L31;
                        case 56: goto L30;
                        case 66: goto L23;
                        case 74: goto L19;
                        case 80: goto L17;
                        case 88: goto L16;
                        default: goto L8;
                    };     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                L9:
                    r5 = true;
                    goto L4
                L16:
                    this.f88585c |= 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88595m = r10.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L17:
                    this.f88585c |= 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88596n = r10.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L19:
                    if ((r6 & 256) == 256) goto L21;
                    this.f88594l = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    r6 = 256;
                L21:
                    this.f88594l.add(r10.u(f88583r, r11));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L23:
                    if ((this.f88585c & 128) != 128) goto L25;
                    Builder r8 = this.f88593k.E();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                L26:
                    Annotation r9 = (Annotation) r10.u(Annotation.f88564i, r11);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88593k = r9;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    if (r8 == null) goto L29;
                    r8.u(r9);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88593k = r8.o();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                L29:
                    this.f88585c |= 128;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L25:
                    r8 = null;
                    goto L26
                L30:
                    this.f88585c |= 64;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88592j = r10.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L31:
                    this.f88585c |= 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88591i = r10.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L32:
                    this.f88585c |= 16;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88590h = r10.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L33:
                    this.f88585c |= 8;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88589g = r10.m();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L34:
                    this.f88585c |= 4;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88588f = r10.q();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L35:
                    this.f88585c |= 2;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88587e = r10.H();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L36:
                    int r12 = r10.n();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    Type r13 = Type.a(r12);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    if (r13 == null) goto L38;
                    this.f88585c |= 1;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    this.f88586d = r13;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L38:
                    r4.o0(r7);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    r4.o0(r12);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
                    goto L4
                L8:
                    if (n(r10, r4, r11, r7) == true) goto L4;
                L10:
                    th = move-exception;
                    if ((r6 & 256) != 256) goto L68;
                    this.f88594l = Collections.unmodifiableList(this.f88594l);
                L68:
                    r4.I();     // Catch: IOException -> L66 Throwable -> L50
                L50:
                    th = move-exception;
                    this.f88584b = r3.k();
                    throw th;
                L49:
                    this.f88584b = r3.k();
                    j();
                    throw th;
                L14:
                    e = move-exception;
                    throw e.o(this);     // Catch: Throwable -> L10
                L12:
                    e = move-exception;
                    throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L10
                L56:
                    if ((r6 & 256) != 256) goto L70;
                    this.f88594l = Collections.unmodifiableList(this.f88594l);
                L70:
                    r4.I();     // Catch: IOException -> L65 Throwable -> L60
                L60:
                    th = move-exception;
                    this.f88584b = r3.k();
                    throw th;
                L59:
                    this.f88584b = r3.k();
                    j();
                }
            }

            public interface ValueOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                f88572i = new AnonymousClass1();
                Argument r3 = new Argument(true);
                f88571h = r3;
                r3.y();
            }

            /* synthetic */ Argument(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
                this(r3, r4);
            }

            public static Builder A(Argument r3) {
                return z().t(r3);
            }

            static /* synthetic */ int p(Argument r3, int r4) {
                r3.f88575d = r4;
                return r4;
            }

            static /* synthetic */ Value q(Argument r3, Value r4) {
                r3.f88576e = r4;
                return r4;
            }

            static /* synthetic */ int r(Argument r3, int r4) {
                r3.f88574c = r4;
                return r4;
            }

            static /* synthetic */ ByteString s(Argument r3) {
                return r3.f88573b;
            }

            public static Argument t() {
                return f88571h;
            }

            private void y() {
                this.f88575d = 0;
                this.f88576e = Value.J();
            }

            public static Builder z() {
                return Builder.m();
            }

            public Builder B() {
                return z();
            }

            public Builder C() {
                return A(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public void b(CodedOutputStream r3) {
                getSerializedSize();
                if ((this.f88574c & 1) != 1) goto L6;
                r3.a0(1, this.f88575d);
            L6:
                if ((this.f88574c & 2) != 2) goto L8;
                r3.d0(2, this.f88576e);
            L8:
                r3.i0(this.f88573b);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f88572i;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int r3 = this.f88578g;
                if (r3 == (-1)) goto L6;
                return r3;
            L6:
                if ((this.f88574c & 1) != 1) goto L8;
                int r4 = CodedOutputStream.o(1, this.f88575d);
            L10:
                if ((this.f88574c & 2) != 2) goto L12;
                r4 = r4 + CodedOutputStream.s(2, this.f88576e);
            L12:
                int r5 = r4 + this.f88573b.size();
                this.f88578g = r5;
                return r5;
            L8:
                r4 = 0;
                goto L10
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte r3 = this.f88577f;
                if (r3 != 1) goto L6;
                return true;
            L6:
                if (r3 != 0) goto L9;
                return false;
            L9:
                if (w() == true) goto L13;
                this.f88577f = 0;
                return false;
            L13:
                if (x() == true) goto L17;
                this.f88577f = 0;
                return false;
            L17:
                if (v().isInitialized() == true) goto L20;
                this.f88577f = 0;
                return false;
            L20:
                this.f88577f = 1;
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
                return B();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
                return C();
            }

            public int u() {
                return this.f88575d;
            }

            public Value v() {
                return this.f88576e;
            }

            public boolean w() {
                if ((this.f88574c & 1) != 1) goto L5;
                return true;
            L5:
                return false;
            }

            public boolean x() {
                if ((this.f88574c & 2) != 2) goto L6;
                return true;
            L6:
                return false;
            }

            /* synthetic */ Argument(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
                this(r3);
            }

            private Argument(GeneratedMessageLite.Builder r3) {
                super(r3);
                this.f88577f = -1;
                this.f88578g = -1;
                this.f88573b = r3.i();
            }

            private Argument(boolean r3) {
                this.f88577f = -1;
                this.f88578g = -1;
                this.f88573b = ByteString.f89396a;
            }

            private Argument(CodedInputStream r8, ExtensionRegistryLite r9) {
                this.f88577f = -1;
                this.f88578g = -1;
                y();
                ByteString.Output r3 = ByteString.v();
                CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
                boolean r5 = false;
            L3:
                if (r5 == true) goto L53;
                int r6 = r8.K();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
                if (r6 == 0) goto L12;
                if (r6 != 8) goto L9;
                this.f88574c |= 1;     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
                this.f88575d = r8.s();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
                goto L3
            L9:
                if (r6 != 18) goto L11;
                if ((this.f88574c & 2) != 2) goto L22;
                Value.Builder r7 = this.f88576e.f0();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            L23:
                Value r10 = (Value) r8.u(Value.f88583r, r9);     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
                this.f88576e = r10;     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
                if (r7 == null) goto L26;
                r7.v(r10);     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
                this.f88576e = r7.o();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            L26:
                this.f88574c |= 2;     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
                goto L3
            L22:
                r7 = null;
                goto L23
            L11:
                if (n(r8, r4, r9, r6) == true) goto L3;
            L12:
                r5 = true;
                goto L3
            L13:
                th = move-exception;
                r4.I();     // Catch: IOException -> L47 Throwable -> L35
            L35:
                th = move-exception;
                this.f88573b = r3.k();
                throw th;
            L34:
                this.f88573b = r3.k();
                j();
                throw th;
            L17:
                e = move-exception;
                throw e.o(this);     // Catch: Throwable -> L13
            L15:
                e = move-exception;
                throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L13
            L53:
                r4.I();     // Catch: IOException -> L48 Throwable -> L42
            L42:
                th = move-exception;
                this.f88573b = r3.k();
                throw th;
            L41:
                this.f88573b = r3.k();
                j();
            }
        }

        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        public static final class Builder extends GeneratedMessageLite.Builder<Annotation, Builder> implements AnnotationOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f88627b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f88628c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private List f88629d;

            private Builder() {
                this.f88629d = Collections.EMPTY_LIST;
                t();
            }

            static /* synthetic */ Builder m() {
                return r();
            }

            private static Builder r() {
                return new Builder();
            }

            private void s() {
                if ((this.f88627b & 2) == 2) goto L6;
                this.f88629d = new ArrayList(this.f88629d);
                this.f88627b |= 2;
                return;
            }

            private void t() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return n();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return u((Annotation) r3);
            }

            public Annotation n() {
                Annotation r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public Annotation o() {
                Annotation r3 = new Annotation(this, null);
                int r4 = 1;
                if ((this.f88627b & 1) == 1) goto L6;
                r4 = 0;
            L6:
                Annotation.p(r3, this.f88628c);
                if ((this.f88627b & 2) != 2) goto L9;
                this.f88629d = Collections.unmodifiableList(this.f88629d);
                this.f88627b &= -3;
            L9:
                Annotation.r(r3, this.f88629d);
                Annotation.s(r3, r4);
                return r3;
            }

            public Builder q() {
                return r().u(o());
            }

            public Builder u(Annotation r3) {
                if (r3 != Annotation.x()) goto L6;
                return this;
            L6:
                if (r3.z() == false) goto L9;
                w(r3.y());
            L9:
                if (Annotation.q(r3).isEmpty() == false) goto L11;
            L14:
                l(i().d(Annotation.t(r3)));
                return this;
            L11:
                if (this.f88629d.isEmpty() == false) goto L13;
                this.f88629d = Annotation.q(r3);
                this.f88627b &= -3;
                goto L14
            L13:
                s();
                this.f88629d.addAll(Annotation.q(r3));
                goto L14
            }

            public Builder v(CodedInputStream r3, ExtensionRegistryLite r4) {
                Annotation r5 = null;
                Annotation r6 = (Annotation) Annotation.f88564i.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                u(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                Annotation r7 = (Annotation) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                u(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder w(int r3) {
                this.f88627b |= 1;
                this.f88628c = r3;
                return this;
            }
        }

        static {
            f88564i = new AnonymousClass1();
            Annotation r3 = new Annotation(true);
            f88563h = r3;
            r3.A();
        }

        /* synthetic */ Annotation(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private void A() {
            this.f88567d = 0;
            this.f88568e = Collections.EMPTY_LIST;
        }

        public static Builder B() {
            return Builder.m();
        }

        public static Builder C(Annotation r3) {
            return B().u(r3);
        }

        static /* synthetic */ int p(Annotation r3, int r4) {
            r3.f88567d = r4;
            return r4;
        }

        static /* synthetic */ List q(Annotation r3) {
            return r3.f88568e;
        }

        static /* synthetic */ List r(Annotation r3, List r4) {
            r3.f88568e = r4;
            return r4;
        }

        static /* synthetic */ int s(Annotation r3, int r4) {
            r3.f88566c = r4;
            return r4;
        }

        static /* synthetic */ ByteString t(Annotation r3) {
            return r3.f88565b;
        }

        public static Annotation x() {
            return f88563h;
        }

        public Builder D() {
            return B();
        }

        public Builder E() {
            return C(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r4) {
            getSerializedSize();
            if ((this.f88566c & 1) != 1) goto L5;
            r4.a0(1, this.f88567d);
        L5:
            int r3 = 0;
        L7:
            if (r3 >= this.f88568e.size()) goto L9;
            r4.d0(2, (MessageLite) this.f88568e.get(r3));
            r3 = r3 + 1;
            goto L7
        L9:
            r4.i0(this.f88565b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88564i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88570g;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f88566c & 1) != 1) goto L8;
            int r5 = CodedOutputStream.o(1, this.f88567d);
        L10:
            if (r4 >= this.f88568e.size()) goto L12;
            r5 = r5 + CodedOutputStream.s(2, (MessageLite) this.f88568e.get(r4));
            r4 = r4 + 1;
            goto L10
        L12:
            int r6 = r5 + this.f88565b.size();
            this.f88570g = r6;
            return r6;
        L8:
            r5 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88569f;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L9;
            return false;
        L9:
            if (z() == true) goto L12;
            this.f88569f = 0;
            return false;
        L12:
            int r4 = 0;
        L14:
            if (r4 >= v()) goto L20;
            if (u(r4).isInitialized() == false) goto L17;
            r4 = r4 + 1;
            goto L14
        L17:
            this.f88569f = 0;
            return false;
        L20:
            this.f88569f = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return D();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return E();
        }

        public Argument u(int r3) {
            return (Argument) this.f88568e.get(r3);
        }

        public int v() {
            return this.f88568e.size();
        }

        public List w() {
            return this.f88568e;
        }

        public int y() {
            return this.f88567d;
        }

        public boolean z() {
            if ((this.f88566c & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        /* synthetic */ Annotation(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Annotation(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f88569f = -1;
            this.f88570g = -1;
            this.f88565b = r3.i();
        }

        private Annotation(boolean r3) {
            this.f88569f = -1;
            this.f88570g = -1;
            this.f88565b = ByteString.f89396a;
        }

        private Annotation(CodedInputStream r9, ExtensionRegistryLite r10) {
            this.f88569f = -1;
            this.f88570g = -1;
            A();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            char r6 = 0;
        L4:
            if (r5 == true) goto L41;
            int r7 = r9.K();     // Catch: Throwable -> L14 IOException -> L16 InvalidProtocolBufferException -> L18
            if (r7 == 0) goto L13;
            if (r7 != 8) goto L10;
            this.f88566c |= 1;     // Catch: Throwable -> L14 IOException -> L16 InvalidProtocolBufferException -> L18
            this.f88567d = r9.s();     // Catch: Throwable -> L14 IOException -> L16 InvalidProtocolBufferException -> L18
            goto L4
        L10:
            if (r7 != 18) goto L12;
            if ((r6 & 2) == 2) goto L23;
            this.f88568e = new ArrayList();     // Catch: Throwable -> L14 IOException -> L16 InvalidProtocolBufferException -> L18
            r6 = 2;
        L23:
            this.f88568e.add(r9.u(Argument.f88572i, r10));     // Catch: Throwable -> L14 IOException -> L16 InvalidProtocolBufferException -> L18
            goto L4
        L12:
            if (n(r9, r4, r10, r7) == true) goto L4;
        L13:
            r5 = true;
            goto L4
        L14:
            th = move-exception;
            if ((r6 & 2) != 2) goto L53;
            this.f88568e = Collections.unmodifiableList(this.f88568e);
        L53:
            r4.I();     // Catch: IOException -> L51 Throwable -> L35
        L35:
            th = move-exception;
            this.f88565b = r3.k();
            throw th;
        L34:
            this.f88565b = r3.k();
            j();
            throw th;
        L18:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L14
        L16:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L14
        L41:
            if ((r6 & 2) != 2) goto L55;
            this.f88568e = Collections.unmodifiableList(this.f88568e);
        L55:
            r4.I();     // Catch: IOException -> L50 Throwable -> L45
        L45:
            th = move-exception;
            this.f88565b = r3.k();
            throw th;
        L44:
            this.f88565b = r3.k();
            j();
        }
    }

    public interface AnnotationOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class Class extends GeneratedMessageLite.ExtendableMessage<Class> implements ClassOrBuilder {
        private static final Class K = null;
        public static Parser L;
        private List A;
        private int B;
        private List C;
        private List D;
        private int E;
        private TypeTable F;
        private List G;
        private VersionRequirementTable H;
        private byte I;
        private int J;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f88630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88631d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88632e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f88633f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f88634g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List f88635h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List f88636i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f88637j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f88638k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List f88639l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f88640m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private List f88641n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private List f88642o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f88643p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private List f88644q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f88645r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f88646s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List f88647t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private List f88648u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List f88649v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f88650w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f88651x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private Type f88652y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f88653z;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Class, Builder> implements ClassOrBuilder {
            private List A;
            private VersionRequirementTable B;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88654d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f88655e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f88656f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f88657g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private List f88658h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private List f88659i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private List f88660j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private List f88661k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private List f88662l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private List f88663m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private List f88664n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private List f88665o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private List f88666p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private List f88667q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private List f88668r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private List f88669s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private int f88670t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private Type f88671u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private int f88672v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private List f88673w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private List f88674x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private List f88675y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private TypeTable f88676z;

            private Builder() {
                this.f88655e = 6;
                List r3 = Collections.EMPTY_LIST;
                this.f88658h = r3;
                this.f88659i = r3;
                this.f88660j = r3;
                this.f88661k = r3;
                this.f88662l = r3;
                this.f88663m = r3;
                this.f88664n = r3;
                this.f88665o = r3;
                this.f88666p = r3;
                this.f88667q = r3;
                this.f88668r = r3;
                this.f88669s = r3;
                this.f88671u = Type.V();
                this.f88673w = r3;
                this.f88674x = r3;
                this.f88675y = r3;
                this.f88676z = TypeTable.u();
                this.A = r3;
                this.B = VersionRequirementTable.s();
                P();
            }

            private void A() {
                if ((this.f88654d & 8192) == 8192) goto L6;
                this.f88668r = new ArrayList(this.f88668r);
                this.f88654d |= 8192;
                return;
            }

            private void B() {
                if ((this.f88654d & 1024) == 1024) goto L6;
                this.f88665o = new ArrayList(this.f88665o);
                this.f88654d |= 1024;
                return;
            }

            private void C() {
                if ((this.f88654d & 262144) == 262144) goto L6;
                this.f88673w = new ArrayList(this.f88673w);
                this.f88654d |= 262144;
                return;
            }

            private void D() {
                if ((this.f88654d & 1048576) == 1048576) goto L6;
                this.f88675y = new ArrayList(this.f88675y);
                this.f88654d |= 1048576;
                return;
            }

            private void E() {
                if ((this.f88654d & 524288) == 524288) goto L6;
                this.f88674x = new ArrayList(this.f88674x);
                this.f88654d |= 524288;
                return;
            }

            private void F() {
                if ((this.f88654d & 64) == 64) goto L6;
                this.f88661k = new ArrayList(this.f88661k);
                this.f88654d |= 64;
                return;
            }

            private void G() {
                if ((this.f88654d & 2048) == 2048) goto L6;
                this.f88666p = new ArrayList(this.f88666p);
                this.f88654d |= 2048;
                return;
            }

            private void J() {
                if ((this.f88654d & 16384) == 16384) goto L6;
                this.f88669s = new ArrayList(this.f88669s);
                this.f88654d |= 16384;
                return;
            }

            private void K() {
                if ((this.f88654d & 32) == 32) goto L6;
                this.f88660j = new ArrayList(this.f88660j);
                this.f88654d |= 32;
                return;
            }

            private void L() {
                if ((this.f88654d & 16) == 16) goto L6;
                this.f88659i = new ArrayList(this.f88659i);
                this.f88654d |= 16;
                return;
            }

            private void M() {
                if ((this.f88654d & 4096) == 4096) goto L6;
                this.f88667q = new ArrayList(this.f88667q);
                this.f88654d |= 4096;
                return;
            }

            private void N() {
                if ((this.f88654d & 8) == 8) goto L6;
                this.f88658h = new ArrayList(this.f88658h);
                this.f88654d |= 8;
                return;
            }

            private void O() {
                if ((this.f88654d & 4194304) == 4194304) goto L6;
                this.A = new ArrayList(this.A);
                this.f88654d |= 4194304;
                return;
            }

            private void P() {
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
                if ((this.f88654d & 512) == 512) goto L6;
                this.f88664n = new ArrayList(this.f88664n);
                this.f88654d |= 512;
                return;
            }

            private void y() {
                if ((this.f88654d & 256) == 256) goto L6;
                this.f88663m = new ArrayList(this.f88663m);
                this.f88654d |= 256;
                return;
            }

            private void z() {
                if ((this.f88654d & 128) == 128) goto L6;
                this.f88662l = new ArrayList(this.f88662l);
                this.f88654d |= 128;
                return;
            }

            public Builder Q(Class r3) {
                if (r3 != Class.w0()) goto L6;
                return this;
            L6:
                if (r3.j1() == false) goto L9;
                W(r3.B0());
            L9:
                if (r3.k1() == false) goto L12;
                X(r3.C0());
            L12:
                if (r3.i1() == false) goto L15;
                V(r3.o0());
            L15:
                if (Class.Y(r3).isEmpty() == true) goto L21;
                if (this.f88658h.isEmpty() == false) goto L19;
                this.f88658h = Class.Y(r3);
                this.f88654d &= -9;
                goto L21
            L19:
                N();
                this.f88658h.addAll(Class.Y(r3));
            L21:
                if (Class.a0(r3).isEmpty() == true) goto L27;
                if (this.f88659i.isEmpty() == false) goto L25;
                this.f88659i = Class.a0(r3);
                this.f88654d &= -17;
                goto L27
            L25:
                L();
                this.f88659i.addAll(Class.a0(r3));
            L27:
                if (Class.c0(r3).isEmpty() == true) goto L33;
                if (this.f88660j.isEmpty() == false) goto L31;
                this.f88660j = Class.c0(r3);
                this.f88654d &= -33;
                goto L33
            L31:
                K();
                this.f88660j.addAll(Class.c0(r3));
            L33:
                if (Class.e0(r3).isEmpty() == true) goto L39;
                if (this.f88661k.isEmpty() == false) goto L37;
                this.f88661k = Class.e0(r3);
                this.f88654d &= -65;
                goto L39
            L37:
                F();
                this.f88661k.addAll(Class.e0(r3));
            L39:
                if (Class.g0(r3).isEmpty() == true) goto L45;
                if (this.f88662l.isEmpty() == false) goto L43;
                this.f88662l = Class.g0(r3);
                this.f88654d &= -129;
                goto L45
            L43:
                z();
                this.f88662l.addAll(Class.g0(r3));
            L45:
                if (Class.i0(r3).isEmpty() == true) goto L51;
                if (this.f88663m.isEmpty() == false) goto L49;
                this.f88663m = Class.i0(r3);
                this.f88654d &= -257;
                goto L51
            L49:
                y();
                this.f88663m.addAll(Class.i0(r3));
            L51:
                if (Class.k0(r3).isEmpty() == true) goto L57;
                if (this.f88664n.isEmpty() == false) goto L55;
                this.f88664n = Class.k0(r3);
                this.f88654d &= -513;
                goto L57
            L55:
                x();
                this.f88664n.addAll(Class.k0(r3));
            L57:
                if (Class.m0(r3).isEmpty() == true) goto L63;
                if (this.f88665o.isEmpty() == false) goto L61;
                this.f88665o = Class.m0(r3);
                this.f88654d &= -1025;
                goto L63
            L61:
                B();
                this.f88665o.addAll(Class.m0(r3));
            L63:
                if (Class.y(r3).isEmpty() == true) goto L69;
                if (this.f88666p.isEmpty() == false) goto L67;
                this.f88666p = Class.y(r3);
                this.f88654d &= -2049;
                goto L69
            L67:
                G();
                this.f88666p.addAll(Class.y(r3));
            L69:
                if (Class.A(r3).isEmpty() == true) goto L75;
                if (this.f88667q.isEmpty() == false) goto L73;
                this.f88667q = Class.A(r3);
                this.f88654d &= -4097;
                goto L75
            L73:
                M();
                this.f88667q.addAll(Class.A(r3));
            L75:
                if (Class.C(r3).isEmpty() == true) goto L81;
                if (this.f88668r.isEmpty() == false) goto L79;
                this.f88668r = Class.C(r3);
                this.f88654d &= -8193;
                goto L81
            L79:
                A();
                this.f88668r.addAll(Class.C(r3));
            L81:
                if (Class.E(r3).isEmpty() == true) goto L87;
                if (this.f88669s.isEmpty() == false) goto L85;
                this.f88669s = Class.E(r3);
                this.f88654d &= -16385;
                goto L87
            L85:
                J();
                this.f88669s.addAll(Class.E(r3));
            L87:
                if (r3.l1() == false) goto L90;
                Y(r3.G0());
            L90:
                if (r3.m1() == false) goto L93;
                S(r3.H0());
            L93:
                if (r3.n1() == false) goto L96;
                Z(r3.I0());
            L96:
                if (Class.J(r3).isEmpty() == true) goto L102;
                if (this.f88673w.isEmpty() == false) goto L100;
                this.f88673w = Class.J(r3);
                this.f88654d &= -262145;
                goto L102
            L100:
                C();
                this.f88673w.addAll(Class.J(r3));
            L102:
                if (Class.L(r3).isEmpty() == true) goto L108;
                if (this.f88674x.isEmpty() == false) goto L106;
                this.f88674x = Class.L(r3);
                this.f88654d &= -524289;
                goto L108
            L106:
                E();
                this.f88674x.addAll(Class.L(r3));
            L108:
                if (Class.N(r3).isEmpty() == true) goto L114;
                if (this.f88675y.isEmpty() == false) goto L112;
                this.f88675y = Class.N(r3);
                this.f88654d &= -1048577;
                goto L114
            L112:
                D();
                this.f88675y.addAll(Class.N(r3));
            L114:
                if (r3.o1() == false) goto L117;
                T(r3.f1());
            L117:
                if (Class.Q(r3).isEmpty() == true) goto L123;
                if (this.A.isEmpty() == false) goto L121;
                this.A = Class.Q(r3);
                this.f88654d &= -4194305;
                goto L123
            L121:
                O();
                this.A.addAll(Class.Q(r3));
            L123:
                if (r3.p1() == false) goto L125;
                U(r3.h1());
            L125:
                r(r3);
                l(i().d(Class.U(r3)));
                return this;
            }

            public Builder R(CodedInputStream r3, ExtensionRegistryLite r4) {
                Class r5 = null;
                Class r6 = (Class) Class.L.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                Q(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                Class r7 = (Class) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                Q(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder S(Type r4) {
                if ((this.f88654d & 65536) == 65536) goto L5;
            L7:
                this.f88671u = r4;
            L8:
                this.f88654d |= 65536;
                return this;
            L5:
                if (this.f88671u == Type.V()) goto L7;
                this.f88671u = Type.w0(this.f88671u).B(r4).u();
                goto L8
            }

            public Builder T(TypeTable r4) {
                if ((this.f88654d & 2097152) == 2097152) goto L5;
            L7:
                this.f88676z = r4;
            L8:
                this.f88654d |= 2097152;
                return this;
            L5:
                if (this.f88676z == TypeTable.u()) goto L7;
                this.f88676z = TypeTable.C(this.f88676z).u(r4).o();
                goto L8
            }

            public Builder U(VersionRequirementTable r4) {
                if ((this.f88654d & 8388608) == 8388608) goto L5;
            L7:
                this.B = r4;
            L8:
                this.f88654d |= 8388608;
                return this;
            L5:
                if (this.B == VersionRequirementTable.s()) goto L7;
                this.B = VersionRequirementTable.x(this.B).u(r4).o();
                goto L8
            }

            public Builder V(int r3) {
                this.f88654d |= 4;
                this.f88657g = r3;
                return this;
            }

            public Builder W(int r3) {
                this.f88654d |= 1;
                this.f88655e = r3;
                return this;
            }

            public Builder X(int r3) {
                this.f88654d |= 2;
                this.f88656f = r3;
                return this;
            }

            public Builder Y(int r3) {
                this.f88654d |= 32768;
                this.f88670t = r3;
                return this;
            }

            public Builder Z(int r3) {
                this.f88654d |= 131072;
                this.f88672v = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return R(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return R(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return Q((Class) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public Class t() {
                Class r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public Class u() {
                Class r3 = new Class(this, null);
                int r4 = this.f88654d;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                Class.V(r3, this.f88655e);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                Class.W(r3, this.f88656f);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 4;
            L12:
                Class.X(r3, this.f88657g);
                if ((this.f88654d & 8) != 8) goto L15;
                this.f88658h = Collections.unmodifiableList(this.f88658h);
                this.f88654d &= -9;
            L15:
                Class.Z(r3, this.f88658h);
                if ((this.f88654d & 16) != 16) goto L18;
                this.f88659i = Collections.unmodifiableList(this.f88659i);
                this.f88654d &= -17;
            L18:
                Class.b0(r3, this.f88659i);
                if ((this.f88654d & 32) != 32) goto L21;
                this.f88660j = Collections.unmodifiableList(this.f88660j);
                this.f88654d &= -33;
            L21:
                Class.d0(r3, this.f88660j);
                if ((this.f88654d & 64) != 64) goto L24;
                this.f88661k = Collections.unmodifiableList(this.f88661k);
                this.f88654d &= -65;
            L24:
                Class.f0(r3, this.f88661k);
                if ((this.f88654d & 128) != 128) goto L27;
                this.f88662l = Collections.unmodifiableList(this.f88662l);
                this.f88654d &= -129;
            L27:
                Class.h0(r3, this.f88662l);
                if ((this.f88654d & 256) != 256) goto L30;
                this.f88663m = Collections.unmodifiableList(this.f88663m);
                this.f88654d &= -257;
            L30:
                Class.j0(r3, this.f88663m);
                if ((this.f88654d & 512) != 512) goto L33;
                this.f88664n = Collections.unmodifiableList(this.f88664n);
                this.f88654d &= -513;
            L33:
                Class.l0(r3, this.f88664n);
                if ((this.f88654d & 1024) != 1024) goto L36;
                this.f88665o = Collections.unmodifiableList(this.f88665o);
                this.f88654d &= -1025;
            L36:
                Class.n0(r3, this.f88665o);
                if ((this.f88654d & 2048) != 2048) goto L39;
                this.f88666p = Collections.unmodifiableList(this.f88666p);
                this.f88654d &= -2049;
            L39:
                Class.z(r3, this.f88666p);
                if ((this.f88654d & 4096) != 4096) goto L42;
                this.f88667q = Collections.unmodifiableList(this.f88667q);
                this.f88654d &= -4097;
            L42:
                Class.B(r3, this.f88667q);
                if ((this.f88654d & 8192) != 8192) goto L45;
                this.f88668r = Collections.unmodifiableList(this.f88668r);
                this.f88654d &= -8193;
            L45:
                Class.D(r3, this.f88668r);
                if ((this.f88654d & 16384) != 16384) goto L48;
                this.f88669s = Collections.unmodifiableList(this.f88669s);
                this.f88654d &= -16385;
            L48:
                Class.F(r3, this.f88669s);
                if ((r4 & 32768) != 32768) goto L51;
                r5 = r5 | 8;
            L51:
                Class.G(r3, this.f88670t);
                if ((r4 & 65536) != 65536) goto L54;
                r5 = r5 | 16;
            L54:
                Class.H(r3, this.f88671u);
                if ((r4 & 131072) != 131072) goto L57;
                r5 = r5 | 32;
            L57:
                Class.I(r3, this.f88672v);
                if ((this.f88654d & 262144) != 262144) goto L60;
                this.f88673w = Collections.unmodifiableList(this.f88673w);
                this.f88654d &= -262145;
            L60:
                Class.K(r3, this.f88673w);
                if ((this.f88654d & 524288) != 524288) goto L63;
                this.f88674x = Collections.unmodifiableList(this.f88674x);
                this.f88654d &= -524289;
            L63:
                Class.M(r3, this.f88674x);
                if ((this.f88654d & 1048576) != 1048576) goto L66;
                this.f88675y = Collections.unmodifiableList(this.f88675y);
                this.f88654d &= -1048577;
            L66:
                Class.O(r3, this.f88675y);
                if ((r4 & 2097152) != 2097152) goto L69;
                r5 = r5 | 64;
            L69:
                Class.P(r3, this.f88676z);
                if ((this.f88654d & 4194304) != 4194304) goto L72;
                this.A = Collections.unmodifiableList(this.A);
                this.f88654d &= -4194305;
            L72:
                Class.R(r3, this.A);
                if ((r4 & 8388608) != 8388608) goto L75;
                r5 = r5 | 128;
            L75:
                Class.S(r3, this.B);
                Class.T(r3, r5);
                return r3;
            }

            public Builder v() {
                return w().Q(u());
            }
        }

        public static final enum Kind extends Enum<Kind> implements Internal.EnumLite {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final Kind f88677b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final Kind f88678c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final Kind f88679d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final Kind f88680e = null;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public static final Kind f88681f = null;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public static final Kind f88682g = null;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public static final Kind f88683h = null;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private static Internal.EnumLiteMap f88684i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private static final /* synthetic */ Kind[] f88685j = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f88686a;

            static {
                Kind r3 = new Kind("CLASS", 0, 0, 0);
                f88677b = r3;
                Kind r4 = new Kind("INTERFACE", 1, 1, 1);
                f88678c = r4;
                Kind r5 = new Kind("ENUM_CLASS", 2, 2, 2);
                f88679d = r5;
                Kind r6 = new Kind("ENUM_ENTRY", 3, 3, 3);
                f88680e = r6;
                Kind r7 = new Kind("ANNOTATION_CLASS", 4, 4, 4);
                f88681f = r7;
                Kind r8 = new Kind("OBJECT", 5, 5, 5);
                f88682g = r8;
                Kind r9 = new Kind("COMPANION_OBJECT", 6, 6, 6);
                f88683h = r9;
                f88685j = new Kind[]{r3, r4, r5, r6, r7, r8, r9};
                f88684i = new AnonymousClass1();
            }

            private Kind(String r3, int r4, int r5, int r6) {
                super(r3, r4);
                this.f88686a = r6;
            }

            public static Kind a(int r3) {
                switch(r3) {
                    case 0: goto L18;
                    case 1: goto L16;
                    case 2: goto L14;
                    case 3: goto L12;
                    case 4: goto L10;
                    case 5: goto L8;
                    case 6: goto L6;
                    default: goto L3;
                };
            L3:
                return null;
            L6:
                return f88683h;
            L8:
                return f88682g;
            L10:
                return f88681f;
            L12:
                return f88680e;
            L14:
                return f88679d;
            L16:
                return f88678c;
            L18:
                return f88677b;
            }

            public static Kind valueOf(String r3) {
                return (Kind) Enum.valueOf(Kind.class, r3);
            }

            public static Kind[] values() {
                return (Kind[]) f88685j.clone();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f88686a;
            }
        }

        static {
            L = new AnonymousClass1();
            Class r3 = new Class(true);
            K = r3;
            r3.q1();
        }

        /* synthetic */ Class(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ List A(Class r3) {
            return r3.f88647t;
        }

        static /* synthetic */ List B(Class r3, List r4) {
            r3.f88647t = r4;
            return r4;
        }

        static /* synthetic */ List C(Class r3) {
            return r3.f88648u;
        }

        static /* synthetic */ List D(Class r3, List r4) {
            r3.f88648u = r4;
            return r4;
        }

        static /* synthetic */ List E(Class r3) {
            return r3.f88649v;
        }

        static /* synthetic */ List F(Class r3, List r4) {
            r3.f88649v = r4;
            return r4;
        }

        static /* synthetic */ int G(Class r3, int r4) {
            r3.f88651x = r4;
            return r4;
        }

        static /* synthetic */ Type H(Class r3, Type r4) {
            r3.f88652y = r4;
            return r4;
        }

        static /* synthetic */ int I(Class r3, int r4) {
            r3.f88653z = r4;
            return r4;
        }

        static /* synthetic */ List J(Class r3) {
            return r3.A;
        }

        static /* synthetic */ List K(Class r3, List r4) {
            r3.A = r4;
            return r4;
        }

        static /* synthetic */ List L(Class r3) {
            return r3.C;
        }

        static /* synthetic */ List M(Class r3, List r4) {
            r3.C = r4;
            return r4;
        }

        static /* synthetic */ List N(Class r3) {
            return r3.D;
        }

        static /* synthetic */ List O(Class r3, List r4) {
            r3.D = r4;
            return r4;
        }

        static /* synthetic */ TypeTable P(Class r3, TypeTable r4) {
            r3.F = r4;
            return r4;
        }

        static /* synthetic */ List Q(Class r3) {
            return r3.G;
        }

        static /* synthetic */ List R(Class r3, List r4) {
            r3.G = r4;
            return r4;
        }

        static /* synthetic */ VersionRequirementTable S(Class r3, VersionRequirementTable r4) {
            r3.H = r4;
            return r4;
        }

        static /* synthetic */ int T(Class r3, int r4) {
            r3.f88631d = r4;
            return r4;
        }

        static /* synthetic */ ByteString U(Class r3) {
            return r3.f88630c;
        }

        static /* synthetic */ int V(Class r3, int r4) {
            r3.f88632e = r4;
            return r4;
        }

        static /* synthetic */ int W(Class r3, int r4) {
            r3.f88633f = r4;
            return r4;
        }

        static /* synthetic */ int X(Class r3, int r4) {
            r3.f88634g = r4;
            return r4;
        }

        static /* synthetic */ List Y(Class r3) {
            return r3.f88635h;
        }

        static /* synthetic */ List Z(Class r3, List r4) {
            r3.f88635h = r4;
            return r4;
        }

        static /* synthetic */ List a0(Class r3) {
            return r3.f88636i;
        }

        static /* synthetic */ List b0(Class r3, List r4) {
            r3.f88636i = r4;
            return r4;
        }

        static /* synthetic */ List c0(Class r3) {
            return r3.f88637j;
        }

        static /* synthetic */ List d0(Class r3, List r4) {
            r3.f88637j = r4;
            return r4;
        }

        static /* synthetic */ List e0(Class r3) {
            return r3.f88639l;
        }

        static /* synthetic */ List f0(Class r3, List r4) {
            r3.f88639l = r4;
            return r4;
        }

        static /* synthetic */ List g0(Class r3) {
            return r3.f88641n;
        }

        static /* synthetic */ List h0(Class r3, List r4) {
            r3.f88641n = r4;
            return r4;
        }

        static /* synthetic */ List i0(Class r3) {
            return r3.f88642o;
        }

        static /* synthetic */ List j0(Class r3, List r4) {
            r3.f88642o = r4;
            return r4;
        }

        static /* synthetic */ List k0(Class r3) {
            return r3.f88644q;
        }

        static /* synthetic */ List l0(Class r3, List r4) {
            r3.f88644q = r4;
            return r4;
        }

        static /* synthetic */ List m0(Class r3) {
            return r3.f88645r;
        }

        static /* synthetic */ List n0(Class r3, List r4) {
            r3.f88645r = r4;
            return r4;
        }

        private void q1() {
            this.f88632e = 6;
            this.f88633f = 0;
            this.f88634g = 0;
            List r3 = Collections.EMPTY_LIST;
            this.f88635h = r3;
            this.f88636i = r3;
            this.f88637j = r3;
            this.f88639l = r3;
            this.f88641n = r3;
            this.f88642o = r3;
            this.f88644q = r3;
            this.f88645r = r3;
            this.f88646s = r3;
            this.f88647t = r3;
            this.f88648u = r3;
            this.f88649v = r3;
            this.f88651x = 0;
            this.f88652y = Type.V();
            this.f88653z = 0;
            this.A = r3;
            this.C = r3;
            this.D = r3;
            this.F = TypeTable.u();
            this.G = r3;
            this.H = VersionRequirementTable.s();
        }

        public static Builder r1() {
            return Builder.s();
        }

        public static Builder s1(Class r3) {
            return r1().Q(r3);
        }

        public static Class u1(InputStream r3, ExtensionRegistryLite r4) {
            return (Class) L.b(r3, r4);
        }

        public static Class w0() {
            return K;
        }

        static /* synthetic */ List y(Class r3) {
            return r3.f88646s;
        }

        static /* synthetic */ List z(Class r3, List r4) {
            r3.f88646s = r4;
            return r4;
        }

        public List A0() {
            return this.f88648u;
        }

        public int B0() {
            return this.f88632e;
        }

        public int C0() {
            return this.f88633f;
        }

        public Function D0(int r3) {
            return (Function) this.f88645r.get(r3);
        }

        public int E0() {
            return this.f88645r.size();
        }

        public List F0() {
            return this.f88645r;
        }

        public int G0() {
            return this.f88651x;
        }

        public Type H0() {
            return this.f88652y;
        }

        public int I0() {
            return this.f88653z;
        }

        public int J0() {
            return this.A.size();
        }

        public List K0() {
            return this.A;
        }

        public Type L0(int r3) {
            return (Type) this.C.get(r3);
        }

        public int M0() {
            return this.C.size();
        }

        public int N0() {
            return this.D.size();
        }

        public List O0() {
            return this.D;
        }

        public List P0() {
            return this.C;
        }

        public List Q0() {
            return this.f88639l;
        }

        public Property R0(int r3) {
            return (Property) this.f88646s.get(r3);
        }

        public int S0() {
            return this.f88646s.size();
        }

        public List T0() {
            return this.f88646s;
        }

        public List U0() {
            return this.f88649v;
        }

        public Type V0(int r3) {
            return (Type) this.f88636i.get(r3);
        }

        public int W0() {
            return this.f88636i.size();
        }

        public List X0() {
            return this.f88637j;
        }

        public List Y0() {
            return this.f88636i;
        }

        public TypeAlias Z0(int r3) {
            return (TypeAlias) this.f88647t.get(r3);
        }

        public int a1() {
            return this.f88647t.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r8) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            if ((this.f88631d & 1) != 1) goto L6;
            r8.a0(1, this.f88632e);
        L6:
            if (X0().size() <= 0) goto L8;
            r8.o0(18);
            r8.o0(this.f88638k);
        L8:
            int r4 = 0;
            int r5 = 0;
        L10:
            if (r5 >= this.f88637j.size()) goto L13;
            r8.b0(((Integer) this.f88637j.get(r5)).intValue());
            r5 = r5 + 1;
            goto L10
        L13:
            if ((this.f88631d & 2) != 2) goto L16;
            r8.a0(3, this.f88633f);
        L16:
            if ((this.f88631d & 4) != 4) goto L18;
            r8.a0(4, this.f88634g);
        L18:
            int r6 = 0;
        L20:
            if (r6 >= this.f88635h.size()) goto L22;
            r8.d0(5, (MessageLite) this.f88635h.get(r6));
            r6 = r6 + 1;
            goto L20
        L22:
            int r7 = 0;
        L24:
            if (r7 >= this.f88636i.size()) goto L27;
            r8.d0(6, (MessageLite) this.f88636i.get(r7));
            r7 = r7 + 1;
            goto L24
        L27:
            if (Q0().size() <= 0) goto L29;
            r8.o0(58);
            r8.o0(this.f88640m);
        L29:
            int r9 = 0;
        L31:
            if (r9 >= this.f88639l.size()) goto L33;
            r8.b0(((Integer) this.f88639l.get(r9)).intValue());
            r9 = r9 + 1;
            goto L31
        L33:
            int r10 = 0;
        L35:
            if (r10 >= this.f88644q.size()) goto L37;
            r8.d0(8, (MessageLite) this.f88644q.get(r10));
            r10 = r10 + 1;
            goto L35
        L37:
            int r11 = 0;
        L39:
            if (r11 >= this.f88645r.size()) goto L41;
            r8.d0(9, (MessageLite) this.f88645r.get(r11));
            r11 = r11 + 1;
            goto L39
        L41:
            int r12 = 0;
        L43:
            if (r12 >= this.f88646s.size()) goto L45;
            r8.d0(10, (MessageLite) this.f88646s.get(r12));
            r12 = r12 + 1;
            goto L43
        L45:
            int r13 = 0;
        L47:
            if (r13 >= this.f88647t.size()) goto L49;
            r8.d0(11, (MessageLite) this.f88647t.get(r13));
            r13 = r13 + 1;
            goto L47
        L49:
            int r14 = 0;
        L51:
            if (r14 >= this.f88648u.size()) goto L54;
            r8.d0(13, (MessageLite) this.f88648u.get(r14));
            r14 = r14 + 1;
            goto L51
        L54:
            if (U0().size() <= 0) goto L56;
            r8.o0(130);
            r8.o0(this.f88650w);
        L56:
            int r15 = 0;
        L58:
            if (r15 >= this.f88649v.size()) goto L61;
            r8.b0(((Integer) this.f88649v.get(r15)).intValue());
            r15 = r15 + 1;
            goto L58
        L61:
            if ((this.f88631d & 8) != 8) goto L64;
            r8.a0(17, this.f88651x);
        L64:
            if ((this.f88631d & 16) != 16) goto L67;
            r8.d0(18, this.f88652y);
        L67:
            if ((this.f88631d & 32) != 32) goto L69;
            r8.a0(19, this.f88653z);
        L69:
            int r16 = 0;
        L71:
            if (r16 >= this.f88641n.size()) goto L74;
            r8.d0(20, (MessageLite) this.f88641n.get(r16));
            r16 = r16 + 1;
            goto L71
        L74:
            if (u0().size() <= 0) goto L76;
            r8.o0(170);
            r8.o0(this.f88643p);
        L76:
            int r17 = 0;
        L78:
            if (r17 >= this.f88642o.size()) goto L81;
            r8.b0(((Integer) this.f88642o.get(r17)).intValue());
            r17 = r17 + 1;
            goto L78
        L81:
            if (K0().size() <= 0) goto L83;
            r8.o0(178);
            r8.o0(this.B);
        L83:
            int r18 = 0;
        L85:
            if (r18 >= this.A.size()) goto L87;
            r8.b0(((Integer) this.A.get(r18)).intValue());
            r18 = r18 + 1;
            goto L85
        L87:
            int r19 = 0;
        L89:
            if (r19 >= this.C.size()) goto L92;
            r8.d0(23, (MessageLite) this.C.get(r19));
            r19 = r19 + 1;
            goto L89
        L92:
            if (O0().size() <= 0) goto L94;
            r8.o0(194);
            r8.o0(this.E);
        L94:
            int r20 = 0;
        L96:
            if (r20 >= this.D.size()) goto L99;
            r8.b0(((Integer) this.D.get(r20)).intValue());
            r20 = r20 + 1;
            goto L96
        L99:
            if ((this.f88631d & 64) != 64) goto L102;
            r8.d0(30, this.F);
        L102:
            if (r4 >= this.G.size()) goto L105;
            r8.a0(31, ((Integer) this.G.get(r4)).intValue());
            r4 = r4 + 1;
            goto L102
        L105:
            if ((this.f88631d & 128) != 128) goto L107;
            r8.d0(32, this.H);
        L107:
            r3.a(19000, r8);
            r8.i0(this.f88630c);
        }

        public List b1() {
            return this.f88647t;
        }

        public TypeParameter c1(int r3) {
            return (TypeParameter) this.f88635h.get(r3);
        }

        public int d1() {
            return this.f88635h.size();
        }

        public List e1() {
            return this.f88635h;
        }

        public TypeTable f1() {
            return this.F;
        }

        public List g1() {
            return this.G;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return x0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return L;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.J;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f88631d & 1) != 1) goto L8;
            int r5 = CodedOutputStream.o(1, this.f88632e);
        L9:
            int r6 = 0;
            int r7 = 0;
        L11:
            if (r6 >= this.f88637j.size()) goto L13;
            r7 = r7 + CodedOutputStream.p(((Integer) this.f88637j.get(r6)).intValue());
            r6 = r6 + 1;
            goto L11
        L13:
            int r8 = r5 + r7;
            if (X0().isEmpty() == true) goto L16;
            r8 = (r8 + 1) + CodedOutputStream.p(r7);
        L16:
            this.f88638k = r7;
            if ((this.f88631d & 2) != 2) goto L20;
            r8 = r8 + CodedOutputStream.o(3, this.f88633f);
        L20:
            if ((this.f88631d & 4) != 4) goto L22;
            r8 = r8 + CodedOutputStream.o(4, this.f88634g);
        L22:
            int r9 = 0;
        L24:
            if (r9 >= this.f88635h.size()) goto L26;
            r8 = r8 + CodedOutputStream.s(5, (MessageLite) this.f88635h.get(r9));
            r9 = r9 + 1;
            goto L24
        L26:
            int r10 = 0;
        L28:
            if (r10 >= this.f88636i.size()) goto L30;
            r8 = r8 + CodedOutputStream.s(6, (MessageLite) this.f88636i.get(r10));
            r10 = r10 + 1;
            goto L28
        L30:
            int r11 = 0;
            int r12 = 0;
        L32:
            if (r11 >= this.f88639l.size()) goto L34;
            r12 = r12 + CodedOutputStream.p(((Integer) this.f88639l.get(r11)).intValue());
            r11 = r11 + 1;
            goto L32
        L34:
            int r13 = r8 + r12;
            if (Q0().isEmpty() == true) goto L37;
            r13 = (r13 + 1) + CodedOutputStream.p(r12);
        L37:
            this.f88640m = r12;
            int r14 = 0;
        L39:
            if (r14 >= this.f88644q.size()) goto L41;
            r13 = r13 + CodedOutputStream.s(8, (MessageLite) this.f88644q.get(r14));
            r14 = r14 + 1;
            goto L39
        L41:
            int r15 = 0;
        L43:
            if (r15 >= this.f88645r.size()) goto L45;
            r13 = r13 + CodedOutputStream.s(9, (MessageLite) this.f88645r.get(r15));
            r15 = r15 + 1;
            goto L43
        L45:
            int r16 = 0;
        L47:
            if (r16 >= this.f88646s.size()) goto L49;
            r13 = r13 + CodedOutputStream.s(10, (MessageLite) this.f88646s.get(r16));
            r16 = r16 + 1;
            goto L47
        L49:
            int r17 = 0;
        L51:
            if (r17 >= this.f88647t.size()) goto L53;
            r13 = r13 + CodedOutputStream.s(11, (MessageLite) this.f88647t.get(r17));
            r17 = r17 + 1;
            goto L51
        L53:
            int r18 = 0;
        L55:
            if (r18 >= this.f88648u.size()) goto L57;
            r13 = r13 + CodedOutputStream.s(13, (MessageLite) this.f88648u.get(r18));
            r18 = r18 + 1;
            goto L55
        L57:
            int r19 = 0;
            int r20 = 0;
        L59:
            if (r19 >= this.f88649v.size()) goto L61;
            r20 = r20 + CodedOutputStream.p(((Integer) this.f88649v.get(r19)).intValue());
            r19 = r19 + 1;
            goto L59
        L61:
            int r21 = r13 + r20;
            if (U0().isEmpty() == true) goto L64;
            r21 = (r21 + 2) + CodedOutputStream.p(r20);
        L64:
            this.f88650w = r20;
            if ((this.f88631d & 8) != 8) goto L68;
            r21 = r21 + CodedOutputStream.o(17, this.f88651x);
        L68:
            if ((this.f88631d & 16) != 16) goto L71;
            r21 = r21 + CodedOutputStream.s(18, this.f88652y);
        L71:
            if ((this.f88631d & 32) != 32) goto L73;
            r21 = r21 + CodedOutputStream.o(19, this.f88653z);
        L73:
            int r22 = 0;
        L75:
            if (r22 >= this.f88641n.size()) goto L77;
            r21 = r21 + CodedOutputStream.s(20, (MessageLite) this.f88641n.get(r22));
            r22 = r22 + 1;
            goto L75
        L77:
            int r23 = 0;
            int r24 = 0;
        L79:
            if (r23 >= this.f88642o.size()) goto L81;
            r24 = r24 + CodedOutputStream.p(((Integer) this.f88642o.get(r23)).intValue());
            r23 = r23 + 1;
            goto L79
        L81:
            int r25 = r21 + r24;
            if (u0().isEmpty() == true) goto L84;
            r25 = (r25 + 2) + CodedOutputStream.p(r24);
        L84:
            this.f88643p = r24;
            int r26 = 0;
            int r27 = 0;
        L86:
            if (r26 >= this.A.size()) goto L88;
            r27 = r27 + CodedOutputStream.p(((Integer) this.A.get(r26)).intValue());
            r26 = r26 + 1;
            goto L86
        L88:
            int r28 = r25 + r27;
            if (K0().isEmpty() == true) goto L91;
            r28 = (r28 + 2) + CodedOutputStream.p(r27);
        L91:
            this.B = r27;
            int r29 = 0;
        L93:
            if (r29 >= this.C.size()) goto L95;
            r28 = r28 + CodedOutputStream.s(23, (MessageLite) this.C.get(r29));
            r29 = r29 + 1;
            goto L93
        L95:
            int r30 = 0;
            int r31 = 0;
        L97:
            if (r30 >= this.D.size()) goto L99;
            r31 = r31 + CodedOutputStream.p(((Integer) this.D.get(r30)).intValue());
            r30 = r30 + 1;
            goto L97
        L99:
            int r32 = r28 + r31;
            if (O0().isEmpty() == true) goto L102;
            r32 = (r32 + 2) + CodedOutputStream.p(r31);
        L102:
            this.E = r31;
            if ((this.f88631d & 64) != 64) goto L105;
            r32 = r32 + CodedOutputStream.s(30, this.F);
        L105:
            int r33 = 0;
        L107:
            if (r4 >= this.G.size()) goto L109;
            r33 = r33 + CodedOutputStream.p(((Integer) this.G.get(r4)).intValue());
            r4 = r4 + 1;
            goto L107
        L109:
            int r34 = (r32 + r33) + (g1().size() * 2);
            if ((this.f88631d & 128) != 128) goto L112;
            r34 = r34 + CodedOutputStream.s(32, this.H);
        L112:
            int r35 = (r34 + r()) + this.f88630c.size();
            this.J = r35;
            return r35;
        L8:
            r5 = 0;
            goto L9
        }

        public VersionRequirementTable h1() {
            return this.H;
        }

        public boolean i1() {
            if ((this.f88631d & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.I;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L9;
            return false;
        L9:
            if (k1() == true) goto L12;
            this.I = 0;
            return false;
        L12:
            int r4 = 0;
        L14:
            if (r4 >= d1()) goto L20;
            if (c1(r4).isInitialized() == false) goto L17;
            r4 = r4 + 1;
            goto L14
        L17:
            this.I = 0;
            return false;
        L20:
            int r5 = 0;
        L22:
            if (r5 >= W0()) goto L28;
            if (V0(r5).isInitialized() == false) goto L25;
            r5 = r5 + 1;
            goto L22
        L25:
            this.I = 0;
            return false;
        L28:
            int r6 = 0;
        L30:
            if (r6 >= t0()) goto L36;
            if (s0(r6).isInitialized() == false) goto L33;
            r6 = r6 + 1;
            goto L30
        L33:
            this.I = 0;
            return false;
        L36:
            int r7 = 0;
        L38:
            if (r7 >= q0()) goto L44;
            if (p0(r7).isInitialized() == false) goto L41;
            r7 = r7 + 1;
            goto L38
        L41:
            this.I = 0;
            return false;
        L44:
            int r8 = 0;
        L46:
            if (r8 >= E0()) goto L52;
            if (D0(r8).isInitialized() == false) goto L49;
            r8 = r8 + 1;
            goto L46
        L49:
            this.I = 0;
            return false;
        L52:
            int r9 = 0;
        L54:
            if (r9 >= S0()) goto L60;
            if (R0(r9).isInitialized() == false) goto L57;
            r9 = r9 + 1;
            goto L54
        L57:
            this.I = 0;
            return false;
        L60:
            int r10 = 0;
        L62:
            if (r10 >= a1()) goto L68;
            if (Z0(r10).isInitialized() == false) goto L65;
            r10 = r10 + 1;
            goto L62
        L65:
            this.I = 0;
            return false;
        L68:
            int r11 = 0;
        L70:
            if (r11 >= z0()) goto L77;
            if (y0(r11).isInitialized() == false) goto L73;
            r11 = r11 + 1;
            goto L70
        L73:
            this.I = 0;
            return false;
        L77:
            if (m1() == true) goto L79;
        L82:
            int r12 = 0;
        L84:
            if (r12 >= M0()) goto L91;
            if (L0(r12).isInitialized() == false) goto L87;
            r12 = r12 + 1;
            goto L84
        L87:
            this.I = 0;
            return false;
        L91:
            if (o1() == false) goto L97;
            if (f1().isInitialized() == true) goto L97;
            this.I = 0;
            return false;
        L97:
            if (q() == true) goto L100;
            this.I = 0;
            return false;
        L100:
            this.I = 1;
            return true;
        L79:
            if (H0().isInitialized() == true) goto L82;
            this.I = 0;
            return false;
        }

        public boolean j1() {
            if ((this.f88631d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean k1() {
            if ((this.f88631d & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean l1() {
            if ((this.f88631d & 8) != 8) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean m1() {
            if ((this.f88631d & 16) != 16) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean n1() {
            if ((this.f88631d & 32) != 32) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return t1();
        }

        public int o0() {
            return this.f88634g;
        }

        public boolean o1() {
            if ((this.f88631d & 64) != 64) goto L6;
            return true;
        L6:
            return false;
        }

        public Constructor p0(int r3) {
            return (Constructor) this.f88644q.get(r3);
        }

        public boolean p1() {
            if ((this.f88631d & 128) != 128) goto L6;
            return true;
        L6:
            return false;
        }

        public int q0() {
            return this.f88644q.size();
        }

        public List r0() {
            return this.f88644q;
        }

        public Type s0(int r3) {
            return (Type) this.f88641n.get(r3);
        }

        public int t0() {
            return this.f88641n.size();
        }

        public Builder t1() {
            return r1();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return v1();
        }

        public List u0() {
            return this.f88642o;
        }

        public List v0() {
            return this.f88641n;
        }

        public Builder v1() {
            return s1(this);
        }

        public Class x0() {
            return K;
        }

        public EnumEntry y0(int r3) {
            return (EnumEntry) this.f88648u.get(r3);
        }

        public int z0() {
            return this.f88648u.size();
        }

        /* synthetic */ Class(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Class(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f88638k = -1;
            this.f88640m = -1;
            this.f88643p = -1;
            this.f88650w = -1;
            this.B = -1;
            this.E = -1;
            this.I = -1;
            this.J = -1;
            this.f88630c = r3.i();
        }

        private Class(boolean r3) {
            this.f88638k = -1;
            this.f88640m = -1;
            this.f88643p = -1;
            this.f88650w = -1;
            this.B = -1;
            this.E = -1;
            this.I = -1;
            this.J = -1;
            this.f88630c = ByteString.f89396a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Class(CodedInputStream r22, ExtensionRegistryLite r23) {
            this.f88638k = -1;
            this.f88640m = -1;
            this.f88643p = -1;
            this.f88650w = -1;
            this.B = -1;
            this.E = -1;
            this.I = -1;
            this.J = -1;
            q1();
            ByteString.Output r3 = ByteString.v();
            boolean r4 = true;
            CodedOutputStream r5 = CodedOutputStream.J(r3, 1);
            boolean r6 = false;
            int r7 = 0;
        L3:
            boolean r16 = r4;
            if (r6 == true) goto L237;
            int r15 = r22.K();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            Cloneable r19 = null;
            switch(r15) {
                case 0: goto L9;
                case 8: goto L175;
                case 16: goto L172;
                case 18: goto L162;
                case 24: goto L161;
                case 32: goto L160;
                case 42: goto L157;
                case 50: goto L153;
                case 56: goto L149;
                case 58: goto L139;
                case 66: goto L136;
                case 74: goto L132;
                case 82: goto L128;
                case 90: goto L124;
                case 106: goto L120;
                case 128: goto L116;
                case 130: goto L106;
                case 136: goto L105;
                case 146: goto L99;
                case 152: goto L97;
                case 162: goto L94;
                case 168: goto L90;
                case 170: goto L80;
                case 176: goto L77;
                case 178: goto L67;
                case 186: goto L64;
                case 192: goto L60;
                case 194: goto L50;
                case 242: goto L44;
                case 248: goto L40;
                case 250: goto L30;
                case 258: goto L299;
                default: goto L8;
            };     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L9:
            r6 = r16;
        L176:
            r4 = r16;
            goto L3
        L30:
            int r8 = r22.j(r22.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if ((r7 & 4194304) == 4194304) goto L36;
            if (r22.e() <= 0) goto L36;
            this.G = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 4194304;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L36:
            if (r22.e() <= 0) goto L38;
            this.G.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L36
        L38:
            r22.i(r8);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L50:
            int r9 = r22.j(r22.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if ((r7 & 1048576) == 1048576) goto L56;
            if (r22.e() <= 0) goto L56;
            this.D = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 1048576;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L56:
            if (r22.e() <= 0) goto L58;
            this.D.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L56
        L58:
            r22.i(r9);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L67:
            int r10 = r22.j(r22.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if ((r7 & 262144) == 262144) goto L73;
            if (r22.e() <= 0) goto L73;
            this.A = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 262144;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L73:
            if (r22.e() <= 0) goto L75;
            this.A.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L73
        L75:
            r22.i(r10);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L80:
            int r11 = r22.j(r22.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if ((r7 & 256) == 256) goto L86;
            if (r22.e() <= 0) goto L86;
            this.f88642o = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L86:
            if (r22.e() <= 0) goto L88;
            this.f88642o.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L86
        L88:
            r22.i(r11);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L97:
            this.f88631d |= 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88653z = r22.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L105:
            this.f88631d |= 8;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88651x = r22.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L106:
            int r12 = r22.j(r22.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if ((r7 & 16384) == 16384) goto L112;
            if (r22.e() <= 0) goto L112;
            this.f88649v = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 16384;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L112:
            if (r22.e() <= 0) goto L114;
            this.f88649v.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L112
        L114:
            r22.i(r12);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L139:
            int r13 = r22.j(r22.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if ((r7 & 64) == 64) goto L145;
            if (r22.e() <= 0) goto L145;
            this.f88639l = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 64;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L145:
            if (r22.e() <= 0) goto L147;
            this.f88639l.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L145
        L147:
            r22.i(r13);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L160:
            this.f88631d |= 4;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88634g = r22.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L161:
            this.f88631d |= 2;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88633f = r22.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L162:
            int r14 = r22.j(r22.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if ((r7 & 32) == 32) goto L168;
            if (r22.e() <= 0) goto L168;
            this.f88637j = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L168:
            if (r22.e() <= 0) goto L170;
            this.f88637j.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L168
        L170:
            r22.i(r14);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L175:
            this.f88631d |= 1;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88632e = r22.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L299:
        L18:
            if ((this.f88631d & 128) != 128) goto L20;
            r19 = this.H.z();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L20:
            VersionRequirementTable.Builder r17 = r19;
            VersionRequirementTable r18 = (VersionRequirementTable) r22.u(VersionRequirementTable.f89092g, r23);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.H = r18;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r17 == 0) goto L23;
            r17.u(r18);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.H = r17.o();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L23:
            this.f88631d |= 128;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L28:
            e = e;
        L180:
            throw e.o(this);     // Catch: Throwable -> L10
        L26:
            e = e;
        L178:
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L10
        L24:
            th = th;
        L182:
            if ((r7 & 32) != 32) goto L185;
            this.f88637j = Collections.unmodifiableList(this.f88637j);
        L185:
            if ((r7 & 8) != 8) goto L188;
            this.f88635h = Collections.unmodifiableList(this.f88635h);
        L188:
            if ((r7 & 16) != 16) goto L191;
            this.f88636i = Collections.unmodifiableList(this.f88636i);
        L191:
            if ((r7 & 64) != 64) goto L194;
            this.f88639l = Collections.unmodifiableList(this.f88639l);
        L194:
            if ((r7 & 512) != 512) goto L197;
            this.f88644q = Collections.unmodifiableList(this.f88644q);
        L197:
            if ((r7 & 1024) != 1024) goto L200;
            this.f88645r = Collections.unmodifiableList(this.f88645r);
        L200:
            if ((r7 & 2048) != 2048) goto L203;
            this.f88646s = Collections.unmodifiableList(this.f88646s);
        L203:
            if ((r7 & 4096) != 4096) goto L206;
            this.f88647t = Collections.unmodifiableList(this.f88647t);
        L206:
            if ((r7 & 8192) != 8192) goto L209;
            this.f88648u = Collections.unmodifiableList(this.f88648u);
        L209:
            if ((r7 & 16384) != 16384) goto L212;
            this.f88649v = Collections.unmodifiableList(this.f88649v);
        L212:
            if ((r7 & 128) != 128) goto L215;
            this.f88641n = Collections.unmodifiableList(this.f88641n);
        L215:
            if ((r7 & 256) != 256) goto L218;
            this.f88642o = Collections.unmodifiableList(this.f88642o);
        L218:
            if ((r7 & 262144) != 262144) goto L221;
            this.A = Collections.unmodifiableList(this.A);
        L221:
            if ((r7 & 524288) != 524288) goto L224;
            this.C = Collections.unmodifiableList(this.C);
        L224:
            if ((r7 & 1048576) != 1048576) goto L227;
            this.D = Collections.unmodifiableList(this.D);
        L227:
            if ((r7 & 4194304) != 4194304) goto L297;
            this.G = Collections.unmodifiableList(this.G);
        L297:
            r5.I();     // Catch: IOException -> L291 Throwable -> L231
        L231:
            th = move-exception;
            this.f88630c = r3.k();
            throw th;
        L230:
            this.f88630c = r3.k();
            j();
            throw th;
        L8:
            if (n(r22, r5, r23, r15) == true) goto L176;
        L40:
            if ((r7 & 4194304) == 4194304) goto L42;
            this.G = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 4194304;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L42:
            this.G.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L44:
            if ((this.f88631d & 64) != 64) goto L46;
            r19 = this.F.E();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L46:
            TypeTable.Builder r20 = r19;
            TypeTable r110 = (TypeTable) r22.u(TypeTable.f89031i, r23);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.F = r110;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r20 == 0) goto L49;
            r20.u(r110);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.F = r20.o();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L49:
            this.f88631d |= 64;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L60:
            if ((r7 & 1048576) == 1048576) goto L62;
            this.D = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 1048576;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L62:
            this.D.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L64:
            if ((r7 & 524288) == 524288) goto L66;
            this.C = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 524288;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L66:
            this.C.add(r22.u(Type.f88925v, r23));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L77:
            if ((r7 & 262144) == 262144) goto L79;
            this.A = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 262144;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L79:
            this.A.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L90:
            if ((r7 & 256) == 256) goto L92;
            this.f88642o = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L92:
            this.f88642o.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L94:
            if ((r7 & 128) == 128) goto L96;
            this.f88641n = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 128;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L96:
            this.f88641n.add(r22.u(Type.f88925v, r23));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L99:
            if ((this.f88631d & 16) != 16) goto L101;
            r19 = this.f88652y.y0();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L101:
            Type.Builder r21 = r19;
            Type r111 = (Type) r22.u(Type.f88925v, r23);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88652y = r111;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r21 == 0) goto L104;
            r21.B(r111);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88652y = r21.u();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L104:
            this.f88631d |= 16;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L116:
            if ((r7 & 16384) == 16384) goto L118;
            this.f88649v = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 16384;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L118:
            this.f88649v.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L120:
            if ((r7 & 8192) == 8192) goto L122;
            this.f88648u = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 8192;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L122:
            this.f88648u.add(r22.u(EnumEntry.f88736i, r23));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L124:
            if ((r7 & 4096) == 4096) goto L126;
            this.f88647t = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 4096;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L126:
            this.f88647t.add(r22.u(TypeAlias.f88980q, r23));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L128:
            if ((r7 & 2048) == 2048) goto L130;
            this.f88646s = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 2048;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L130:
            this.f88646s.add(r22.u(Property.f88854w, r23));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L132:
            if ((r7 & 1024) == 1024) goto L134;
            this.f88645r = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 1024;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L134:
            this.f88645r.add(r22.u(Function.f88772w, r23));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L136:
            if ((r7 & 512) == 512) goto L138;
            this.f88644q = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L138:
            this.f88644q.add(r22.u(Constructor.f88688k, r23));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L149:
            if ((r7 & 64) == 64) goto L151;
            this.f88639l = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 64;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L151:
            this.f88639l.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L153:
            if ((r7 & 16) == 16) goto L155;
            this.f88636i = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 16;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L155:
            this.f88636i.add(r22.u(Type.f88925v, r23));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L157:
            if ((r7 & 8) == 8) goto L159;
            this.f88635h = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 8;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L159:
            this.f88635h.add(r22.u(TypeParameter.f89005o, r23));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L172:
            if ((r7 & 32) == 32) goto L174;
            this.f88637j = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r7 = r7 | 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L174:
            this.f88637j.add(Integer.valueOf(r22.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L176
        L10:
            th = th;
        L14:
            e = e;
        L12:
            e = e;
            goto L178
        L237:
            if ((r7 & 32) != 32) goto L240;
            this.f88637j = Collections.unmodifiableList(this.f88637j);
        L240:
            if ((r7 & 8) != 8) goto L243;
            this.f88635h = Collections.unmodifiableList(this.f88635h);
        L243:
            if ((r7 & 16) != 16) goto L246;
            this.f88636i = Collections.unmodifiableList(this.f88636i);
        L246:
            if ((r7 & 64) != 64) goto L249;
            this.f88639l = Collections.unmodifiableList(this.f88639l);
        L249:
            if ((r7 & 512) != 512) goto L252;
            this.f88644q = Collections.unmodifiableList(this.f88644q);
        L252:
            if ((r7 & 1024) != 1024) goto L255;
            this.f88645r = Collections.unmodifiableList(this.f88645r);
        L255:
            if ((r7 & 2048) != 2048) goto L258;
            this.f88646s = Collections.unmodifiableList(this.f88646s);
        L258:
            if ((r7 & 4096) != 4096) goto L261;
            this.f88647t = Collections.unmodifiableList(this.f88647t);
        L261:
            if ((r7 & 8192) != 8192) goto L264;
            this.f88648u = Collections.unmodifiableList(this.f88648u);
        L264:
            if ((r7 & 16384) != 16384) goto L267;
            this.f88649v = Collections.unmodifiableList(this.f88649v);
        L267:
            if ((r7 & 128) != 128) goto L270;
            this.f88641n = Collections.unmodifiableList(this.f88641n);
        L270:
            if ((r7 & 256) != 256) goto L273;
            this.f88642o = Collections.unmodifiableList(this.f88642o);
        L273:
            if ((r7 & 262144) != 262144) goto L276;
            this.A = Collections.unmodifiableList(this.A);
        L276:
            if ((r7 & 524288) != 524288) goto L279;
            this.C = Collections.unmodifiableList(this.C);
        L279:
            if ((r7 & 1048576) != 1048576) goto L282;
            this.D = Collections.unmodifiableList(this.D);
        L282:
            if ((r7 & 4194304) != 4194304) goto L295;
            this.G = Collections.unmodifiableList(this.G);
        L295:
            r5.I();     // Catch: IOException -> L292 Throwable -> L286
        L286:
            th = move-exception;
            this.f88630c = r3.k();
            throw th;
        L285:
            this.f88630c = r3.k();
            j();
        }
    }

    public interface ClassOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final class Constructor extends GeneratedMessageLite.ExtendableMessage<Constructor> implements ConstructorOrBuilder {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Constructor f88687j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static Parser f88688k;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f88689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88690d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88691e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f88692f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List f88693g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte f88694h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f88695i;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Constructor, Builder> implements ConstructorOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88696d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f88697e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private List f88698f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private List f88699g;

            private Builder() {
                this.f88697e = 6;
                List r3 = Collections.EMPTY_LIST;
                this.f88698f = r3;
                this.f88699g = r3;
                z();
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
                if ((this.f88696d & 2) == 2) goto L6;
                this.f88698f = new ArrayList(this.f88698f);
                this.f88696d |= 2;
                return;
            }

            private void y() {
                if ((this.f88696d & 4) == 4) goto L6;
                this.f88699g = new ArrayList(this.f88699g);
                this.f88696d |= 4;
                return;
            }

            private void z() {
            }

            public Builder A(Constructor r3) {
                if (r3 != Constructor.F()) goto L6;
                return this;
            L6:
                if (r3.M() == false) goto L9;
                C(r3.H());
            L9:
                if (Constructor.z(r3).isEmpty() == true) goto L15;
                if (this.f88698f.isEmpty() == false) goto L13;
                this.f88698f = Constructor.z(r3);
                this.f88696d &= -3;
                goto L15
            L13:
                x();
                this.f88698f.addAll(Constructor.z(r3));
            L15:
                if (Constructor.B(r3).isEmpty() == false) goto L17;
            L20:
                r(r3);
                l(i().d(Constructor.E(r3)));
                return this;
            L17:
                if (this.f88699g.isEmpty() == false) goto L19;
                this.f88699g = Constructor.B(r3);
                this.f88696d &= -5;
                goto L20
            L19:
                y();
                this.f88699g.addAll(Constructor.B(r3));
                goto L20
            }

            public Builder B(CodedInputStream r3, ExtensionRegistryLite r4) {
                Constructor r5 = null;
                Constructor r6 = (Constructor) Constructor.f88688k.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                A(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                Constructor r7 = (Constructor) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                A(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder C(int r3) {
                this.f88696d |= 1;
                this.f88697e = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return B(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return B(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return A((Constructor) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public Constructor t() {
                Constructor r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public Constructor u() {
                Constructor r3 = new Constructor(this, null);
                int r4 = 1;
                if ((this.f88696d & 1) == 1) goto L6;
                r4 = 0;
            L6:
                Constructor.y(r3, this.f88697e);
                if ((this.f88696d & 2) != 2) goto L9;
                this.f88698f = Collections.unmodifiableList(this.f88698f);
                this.f88696d &= -3;
            L9:
                Constructor.A(r3, this.f88698f);
                if ((this.f88696d & 4) != 4) goto L12;
                this.f88699g = Collections.unmodifiableList(this.f88699g);
                this.f88696d &= -5;
            L12:
                Constructor.C(r3, this.f88699g);
                Constructor.D(r3, r4);
                return r3;
            }

            public Builder v() {
                return w().A(u());
            }
        }

        static {
            f88688k = new AnonymousClass1();
            Constructor r3 = new Constructor(true);
            f88687j = r3;
            r3.N();
        }

        /* synthetic */ Constructor(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ List A(Constructor r3, List r4) {
            r3.f88692f = r4;
            return r4;
        }

        static /* synthetic */ List B(Constructor r3) {
            return r3.f88693g;
        }

        static /* synthetic */ List C(Constructor r3, List r4) {
            r3.f88693g = r4;
            return r4;
        }

        static /* synthetic */ int D(Constructor r3, int r4) {
            r3.f88690d = r4;
            return r4;
        }

        static /* synthetic */ ByteString E(Constructor r3) {
            return r3.f88689c;
        }

        public static Constructor F() {
            return f88687j;
        }

        private void N() {
            this.f88691e = 6;
            List r3 = Collections.EMPTY_LIST;
            this.f88692f = r3;
            this.f88693g = r3;
        }

        public static Builder O() {
            return Builder.s();
        }

        public static Builder P(Constructor r3) {
            return O().A(r3);
        }

        static /* synthetic */ int y(Constructor r3, int r4) {
            r3.f88691e = r4;
            return r4;
        }

        static /* synthetic */ List z(Constructor r3) {
            return r3.f88692f;
        }

        public Constructor G() {
            return f88687j;
        }

        public int H() {
            return this.f88691e;
        }

        public ValueParameter I(int r3) {
            return (ValueParameter) this.f88692f.get(r3);
        }

        public int J() {
            return this.f88692f.size();
        }

        public List K() {
            return this.f88692f;
        }

        public List L() {
            return this.f88693g;
        }

        public boolean M() {
            if ((this.f88690d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public Builder Q() {
            return O();
        }

        public Builder R() {
            return P(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r6) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            if ((this.f88690d & 1) != 1) goto L5;
            r6.a0(1, this.f88691e);
        L5:
            int r4 = 0;
            int r5 = 0;
        L7:
            if (r5 >= this.f88692f.size()) goto L10;
            r6.d0(2, (MessageLite) this.f88692f.get(r5));
            r5 = r5 + 1;
        L10:
            if (r4 >= this.f88693g.size()) goto L12;
            r6.a0(31, ((Integer) this.f88693g.get(r4)).intValue());
            r4 = r4 + 1;
            goto L10
        L12:
            r3.a(19000, r6);
            r6.i0(this.f88689c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return G();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88688k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88695i;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f88690d & 1) != 1) goto L8;
            int r5 = CodedOutputStream.o(1, this.f88691e);
        L9:
            int r6 = 0;
        L11:
            if (r6 >= this.f88692f.size()) goto L13;
            r5 = r5 + CodedOutputStream.s(2, (MessageLite) this.f88692f.get(r6));
            r6 = r6 + 1;
            goto L11
        L13:
            int r7 = 0;
        L15:
            if (r4 >= this.f88693g.size()) goto L17;
            r7 = r7 + CodedOutputStream.p(((Integer) this.f88693g.get(r4)).intValue());
            r4 = r4 + 1;
            goto L15
        L17:
            int r8 = (((r5 + r7) + (L().size() * 2)) + r()) + this.f88689c.size();
            this.f88695i = r8;
            return r8;
        L8:
            r5 = 0;
            goto L9
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88694h;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L8;
            return false;
        L8:
            int r4 = 0;
        L10:
            if (r4 >= J()) goto L17;
            if (I(r4).isInitialized() == false) goto L13;
            r4 = r4 + 1;
            goto L10
        L13:
            this.f88694h = 0;
            return false;
        L17:
            if (q() == true) goto L20;
            this.f88694h = 0;
            return false;
        L20:
            this.f88694h = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return Q();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return R();
        }

        /* synthetic */ Constructor(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Constructor(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f88694h = -1;
            this.f88695i = -1;
            this.f88689c = r3.i();
        }

        private Constructor(boolean r3) {
            this.f88694h = -1;
            this.f88695i = -1;
            this.f88689c = ByteString.f89396a;
        }

        private Constructor(CodedInputStream r11, ExtensionRegistryLite r12) {
            this.f88694h = -1;
            this.f88695i = -1;
            N();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            int r6 = 0;
        L4:
            if (r5 == true) goto L61;
            int r7 = r11.K();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            if (r7 == 0) goto L17;
            if (r7 != 8) goto L10;
            this.f88690d |= 1;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88691e = r11.s();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L10:
            if (r7 != 18) goto L12;
            if ((r6 & 2) == 2) goto L40;
            this.f88692f = new ArrayList();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            r6 = r6 | 2;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L40:
            this.f88692f.add(r11.u(ValueParameter.f89042n, r12));     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L12:
            if (r7 != 248) goto L14;
            if ((r6 & 4) == 4) goto L36;
            this.f88693g = new ArrayList();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            r6 = r6 | 4;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L36:
            this.f88693g.add(Integer.valueOf(r11.s()));     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L14:
            if (r7 != 250) goto L16;
            int r8 = r11.j(r11.A());     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            if ((r6 & 4) == 4) goto L30;
            if (r11.e() <= 0) goto L30;
            this.f88693g = new ArrayList();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            r6 = r6 | 4;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L30:
            if (r11.e() <= 0) goto L32;
            this.f88693g.add(Integer.valueOf(r11.s()));     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L30
        L32:
            r11.i(r8);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L16:
            if (n(r11, r4, r12, r7) == true) goto L4;
        L17:
            r5 = true;
            goto L4
        L18:
            th = move-exception;
            if ((r6 & 2) != 2) goto L51;
            this.f88692f = Collections.unmodifiableList(this.f88692f);
        L51:
            if ((r6 & 4) != 4) goto L77;
            this.f88693g = Collections.unmodifiableList(this.f88693g);
        L77:
            r4.I();     // Catch: IOException -> L74 Throwable -> L55
        L55:
            th = move-exception;
            this.f88689c = r3.k();
            throw th;
        L54:
            this.f88689c = r3.k();
            j();
            throw th;
        L22:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L18
        L20:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L18
        L61:
            if ((r6 & 2) != 2) goto L64;
            this.f88692f = Collections.unmodifiableList(this.f88692f);
        L64:
            if ((r6 & 4) != 4) goto L79;
            this.f88693g = Collections.unmodifiableList(this.f88693g);
        L79:
            r4.I();     // Catch: IOException -> L73 Throwable -> L68
        L68:
            th = move-exception;
            this.f88689c = r3.k();
            throw th;
        L67:
            this.f88689c = r3.k();
            j();
        }
    }

    public interface ConstructorOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final class Contract extends GeneratedMessageLite implements ContractOrBuilder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Contract f88700f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static Parser f88701g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f88702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f88703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f88704d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88705e;

        public static final class Builder extends GeneratedMessageLite.Builder<Contract, Builder> implements ContractOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f88706b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private List f88707c;

            private Builder() {
                this.f88707c = Collections.EMPTY_LIST;
                t();
            }

            static /* synthetic */ Builder m() {
                return r();
            }

            private static Builder r() {
                return new Builder();
            }

            private void s() {
                if ((this.f88706b & 1) == 1) goto L6;
                this.f88707c = new ArrayList(this.f88707c);
                this.f88706b |= 1;
                return;
            }

            private void t() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return n();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return u((Contract) r3);
            }

            public Contract n() {
                Contract r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public Contract o() {
                Contract r3 = new Contract(this, null);
                if ((this.f88706b & 1) != 1) goto L5;
                this.f88707c = Collections.unmodifiableList(this.f88707c);
                this.f88706b &= -2;
            L5:
                Contract.q(r3, this.f88707c);
                return r3;
            }

            public Builder q() {
                return r().u(o());
            }

            public Builder u(Contract r3) {
                if (r3 != Contract.s()) goto L6;
                return this;
            L6:
                if (Contract.p(r3).isEmpty() == false) goto L8;
            L11:
                l(i().d(Contract.r(r3)));
                return this;
            L8:
                if (this.f88707c.isEmpty() == false) goto L10;
                this.f88707c = Contract.p(r3);
                this.f88706b &= -2;
                goto L11
            L10:
                s();
                this.f88707c.addAll(Contract.p(r3));
                goto L11
            }

            public Builder v(CodedInputStream r3, ExtensionRegistryLite r4) {
                Contract r5 = null;
                Contract r6 = (Contract) Contract.f88701g.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                u(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                Contract r7 = (Contract) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                u(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }
        }

        static {
            f88701g = new AnonymousClass1();
            Contract r3 = new Contract(true);
            f88700f = r3;
            r3.v();
        }

        /* synthetic */ Contract(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ List p(Contract r3) {
            return r3.f88703c;
        }

        static /* synthetic */ List q(Contract r3, List r4) {
            r3.f88703c = r4;
            return r4;
        }

        static /* synthetic */ ByteString r(Contract r3) {
            return r3.f88702b;
        }

        public static Contract s() {
            return f88700f;
        }

        private void v() {
            this.f88703c = Collections.EMPTY_LIST;
        }

        public static Builder w() {
            return Builder.m();
        }

        public static Builder x(Contract r3) {
            return w().u(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r4) {
            getSerializedSize();
            int r3 = 0;
        L4:
            if (r3 >= this.f88703c.size()) goto L6;
            r4.d0(1, (MessageLite) this.f88703c.get(r3));
            r3 = r3 + 1;
            goto L4
        L6:
            r4.i0(this.f88702b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88701g;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88705e;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            int r5 = 0;
        L7:
            if (r4 >= this.f88703c.size()) goto L9;
            r5 = r5 + CodedOutputStream.s(1, (MessageLite) this.f88703c.get(r4));
            r4 = r4 + 1;
            goto L7
        L9:
            int r6 = r5 + this.f88702b.size();
            this.f88705e = r6;
            return r6;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88704d;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L8;
            return false;
        L8:
            int r4 = 0;
        L10:
            if (r4 >= u()) goto L16;
            if (t(r4).isInitialized() == false) goto L13;
            r4 = r4 + 1;
            goto L10
        L13:
            this.f88704d = 0;
            return false;
        L16:
            this.f88704d = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return y();
        }

        public Effect t(int r3) {
            return (Effect) this.f88703c.get(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return z();
        }

        public int u() {
            return this.f88703c.size();
        }

        public Builder y() {
            return w();
        }

        public Builder z() {
            return x(this);
        }

        /* synthetic */ Contract(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Contract(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f88704d = -1;
            this.f88705e = -1;
            this.f88702b = r3.i();
        }

        private Contract(boolean r3) {
            this.f88704d = -1;
            this.f88705e = -1;
            this.f88702b = ByteString.f89396a;
        }

        private Contract(CodedInputStream r8, ExtensionRegistryLite r9) {
            this.f88704d = -1;
            this.f88705e = -1;
            v();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            boolean r6 = false;
        L3:
            if (r5 == true) goto L34;
            int r7 = r8.K();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            if (r7 == 0) goto L10;
            if (r7 != 10) goto L9;
            if (r6 == true) goto L19;
            this.f88703c = new ArrayList();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            r6 = true;
        L19:
            this.f88703c.add(r8.u(Effect.f88709k, r9));     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            goto L3
        L9:
            if (n(r8, r4, r9, r7) == true) goto L3;
        L10:
            r5 = true;
            goto L3
        L11:
            th = move-exception;
            if (r6 != true) goto L47;
            this.f88703c = Collections.unmodifiableList(this.f88703c);
        L47:
            r4.I();     // Catch: IOException -> L44 Throwable -> L29
        L29:
            th = move-exception;
            this.f88702b = r3.k();
            throw th;
        L28:
            this.f88702b = r3.k();
            j();
            throw th;
        L15:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L11
        L13:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L11
        L34:
            if (r6 != true) goto L49;
            this.f88703c = Collections.unmodifiableList(this.f88703c);
        L49:
            r4.I();     // Catch: IOException -> L43 Throwable -> L38
        L38:
            th = move-exception;
            this.f88702b = r3.k();
            throw th;
        L37:
            this.f88702b = r3.k();
            j();
        }
    }

    public interface ContractOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class Effect extends GeneratedMessageLite implements EffectOrBuilder {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Effect f88708j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static Parser f88709k;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f88710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f88711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private EffectType f88712d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f88713e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Expression f88714f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private InvocationKind f88715g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte f88716h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f88717i;

        public static final class Builder extends GeneratedMessageLite.Builder<Effect, Builder> implements EffectOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f88718b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private EffectType f88719c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private List f88720d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Expression f88721e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private InvocationKind f88722f;

            private Builder() {
                this.f88719c = EffectType.f88723b;
                this.f88720d = Collections.EMPTY_LIST;
                this.f88721e = Expression.D();
                this.f88722f = InvocationKind.f88729b;
                t();
            }

            static /* synthetic */ Builder m() {
                return r();
            }

            private static Builder r() {
                return new Builder();
            }

            private void s() {
                if ((this.f88718b & 2) == 2) goto L6;
                this.f88720d = new ArrayList(this.f88720d);
                this.f88718b |= 2;
                return;
            }

            private void t() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return w(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return n();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return w(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return v((Effect) r3);
            }

            public Effect n() {
                Effect r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public Effect o() {
                Effect r3 = new Effect(this, null);
                int r4 = this.f88718b;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                Effect.p(r3, this.f88719c);
                if ((this.f88718b & 2) != 2) goto L9;
                this.f88720d = Collections.unmodifiableList(this.f88720d);
                this.f88718b &= -3;
            L9:
                Effect.r(r3, this.f88720d);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 2;
            L12:
                Effect.s(r3, this.f88721e);
                if ((r4 & 8) != 8) goto L15;
                r5 = r5 | 4;
            L15:
                Effect.t(r3, this.f88722f);
                Effect.u(r3, r5);
                return r3;
            }

            public Builder q() {
                return r().v(o());
            }

            public Builder u(Expression r4) {
                if ((this.f88718b & 4) == 4) goto L5;
            L7:
                this.f88721e = r4;
            L8:
                this.f88718b |= 4;
                return this;
            L5:
                if (this.f88721e == Expression.D()) goto L7;
                this.f88721e = Expression.R(this.f88721e).v(r4).o();
                goto L8
            }

            public Builder v(Effect r3) {
                if (r3 != Effect.x()) goto L6;
                return this;
            L6:
                if (r3.D() == false) goto L9;
                x(r3.A());
            L9:
                if (Effect.q(r3).isEmpty() == true) goto L15;
                if (this.f88720d.isEmpty() == false) goto L13;
                this.f88720d = Effect.q(r3);
                this.f88718b &= -3;
                goto L15
            L13:
                s();
                this.f88720d.addAll(Effect.q(r3));
            L15:
                if (r3.C() == false) goto L18;
                u(r3.w());
            L18:
                if (r3.E() == false) goto L20;
                y(r3.B());
            L20:
                l(i().d(Effect.v(r3)));
                return this;
            }

            public Builder w(CodedInputStream r3, ExtensionRegistryLite r4) {
                Effect r5 = null;
                Effect r6 = (Effect) Effect.f88709k.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                v(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                Effect r7 = (Effect) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                v(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder x(EffectType r3) {
                r3.getClass();
                this.f88718b |= 1;
                this.f88719c = r3;
                return this;
            }

            public Builder y(InvocationKind r3) {
                r3.getClass();
                this.f88718b |= 8;
                this.f88722f = r3;
                return this;
            }
        }

        public static final enum EffectType extends Enum<EffectType> implements Internal.EnumLite {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final EffectType f88723b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final EffectType f88724c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final EffectType f88725d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static Internal.EnumLiteMap f88726e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ EffectType[] f88727f = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f88728a;

            static {
                EffectType r3 = new EffectType("RETURNS_CONSTANT", 0, 0, 0);
                f88723b = r3;
                EffectType r4 = new EffectType("CALLS", 1, 1, 1);
                f88724c = r4;
                EffectType r5 = new EffectType("RETURNS_NOT_NULL", 2, 2, 2);
                f88725d = r5;
                f88727f = new EffectType[]{r3, r4, r5};
                f88726e = new AnonymousClass1();
            }

            private EffectType(String r3, int r4, int r5, int r6) {
                super(r3, r4);
                this.f88728a = r6;
            }

            public static EffectType a(int r3) {
                if (r3 == 0) goto L14;
                if (r3 == 1) goto L12;
                if (r3 == 2) goto L10;
                return null;
            L10:
                return f88725d;
            L12:
                return f88724c;
            L14:
                return f88723b;
            }

            public static EffectType valueOf(String r3) {
                return (EffectType) Enum.valueOf(EffectType.class, r3);
            }

            public static EffectType[] values() {
                return (EffectType[]) f88727f.clone();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f88728a;
            }
        }

        public static final enum InvocationKind extends Enum<InvocationKind> implements Internal.EnumLite {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final InvocationKind f88729b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final InvocationKind f88730c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final InvocationKind f88731d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static Internal.EnumLiteMap f88732e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ InvocationKind[] f88733f = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f88734a;

            static {
                InvocationKind r3 = new InvocationKind("AT_MOST_ONCE", 0, 0, 0);
                f88729b = r3;
                InvocationKind r4 = new InvocationKind("EXACTLY_ONCE", 1, 1, 1);
                f88730c = r4;
                InvocationKind r5 = new InvocationKind("AT_LEAST_ONCE", 2, 2, 2);
                f88731d = r5;
                f88733f = new InvocationKind[]{r3, r4, r5};
                f88732e = new AnonymousClass1();
            }

            private InvocationKind(String r3, int r4, int r5, int r6) {
                super(r3, r4);
                this.f88734a = r6;
            }

            public static InvocationKind a(int r3) {
                if (r3 == 0) goto L14;
                if (r3 == 1) goto L12;
                if (r3 == 2) goto L10;
                return null;
            L10:
                return f88731d;
            L12:
                return f88730c;
            L14:
                return f88729b;
            }

            public static InvocationKind valueOf(String r3) {
                return (InvocationKind) Enum.valueOf(InvocationKind.class, r3);
            }

            public static InvocationKind[] values() {
                return (InvocationKind[]) f88733f.clone();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f88734a;
            }
        }

        static {
            f88709k = new AnonymousClass1();
            Effect r3 = new Effect(true);
            f88708j = r3;
            r3.F();
        }

        /* synthetic */ Effect(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private void F() {
            this.f88712d = EffectType.f88723b;
            this.f88713e = Collections.EMPTY_LIST;
            this.f88714f = Expression.D();
            this.f88715g = InvocationKind.f88729b;
        }

        public static Builder G() {
            return Builder.m();
        }

        public static Builder H(Effect r3) {
            return G().v(r3);
        }

        static /* synthetic */ EffectType p(Effect r3, EffectType r4) {
            r3.f88712d = r4;
            return r4;
        }

        static /* synthetic */ List q(Effect r3) {
            return r3.f88713e;
        }

        static /* synthetic */ List r(Effect r3, List r4) {
            r3.f88713e = r4;
            return r4;
        }

        static /* synthetic */ Expression s(Effect r3, Expression r4) {
            r3.f88714f = r4;
            return r4;
        }

        static /* synthetic */ InvocationKind t(Effect r3, InvocationKind r4) {
            r3.f88715g = r4;
            return r4;
        }

        static /* synthetic */ int u(Effect r3, int r4) {
            r3.f88711c = r4;
            return r4;
        }

        static /* synthetic */ ByteString v(Effect r3) {
            return r3.f88710b;
        }

        public static Effect x() {
            return f88708j;
        }

        public EffectType A() {
            return this.f88712d;
        }

        public InvocationKind B() {
            return this.f88715g;
        }

        public boolean C() {
            if ((this.f88711c & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean D() {
            if ((this.f88711c & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean E() {
            if ((this.f88711c & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public Builder I() {
            return G();
        }

        public Builder J() {
            return H(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r4) {
            getSerializedSize();
            if ((this.f88711c & 1) != 1) goto L5;
            r4.S(1, this.f88712d.getNumber());
        L5:
            int r3 = 0;
        L7:
            if (r3 >= this.f88713e.size()) goto L10;
            r4.d0(2, (MessageLite) this.f88713e.get(r3));
            r3 = r3 + 1;
            goto L7
        L10:
            if ((this.f88711c & 2) != 2) goto L13;
            r4.d0(3, this.f88714f);
        L13:
            if ((this.f88711c & 4) != 4) goto L15;
            r4.S(4, this.f88715g.getNumber());
        L15:
            r4.i0(this.f88710b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88709k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88717i;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f88711c & 1) != 1) goto L8;
            int r5 = CodedOutputStream.h(1, this.f88712d.getNumber());
        L10:
            if (r4 >= this.f88713e.size()) goto L13;
            r5 = r5 + CodedOutputStream.s(2, (MessageLite) this.f88713e.get(r4));
            r4 = r4 + 1;
            goto L10
        L13:
            if ((this.f88711c & 2) != 2) goto L16;
            r5 = r5 + CodedOutputStream.s(3, this.f88714f);
        L16:
            if ((this.f88711c & 4) != 4) goto L18;
            r5 = r5 + CodedOutputStream.h(4, this.f88715g.getNumber());
        L18:
            int r6 = r5 + this.f88710b.size();
            this.f88717i = r6;
            return r6;
        L8:
            r5 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88716h;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L8;
            return false;
        L8:
            int r4 = 0;
        L10:
            if (r4 >= z()) goto L17;
            if (y(r4).isInitialized() == false) goto L13;
            r4 = r4 + 1;
            goto L10
        L13:
            this.f88716h = 0;
            return false;
        L17:
            if (C() == true) goto L19;
        L22:
            this.f88716h = 1;
            return true;
        L19:
            if (w().isInitialized() == true) goto L22;
            this.f88716h = 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return I();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return J();
        }

        public Expression w() {
            return this.f88714f;
        }

        public Expression y(int r3) {
            return (Expression) this.f88713e.get(r3);
        }

        public int z() {
            return this.f88713e.size();
        }

        /* synthetic */ Effect(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Effect(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f88716h = -1;
            this.f88717i = -1;
            this.f88710b = r3.i();
        }

        private Effect(boolean r3) {
            this.f88716h = -1;
            this.f88717i = -1;
            this.f88710b = ByteString.f89396a;
        }

        private Effect(CodedInputStream r10, ExtensionRegistryLite r11) {
            this.f88716h = -1;
            this.f88717i = -1;
            F();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            char r6 = 0;
        L4:
            if (r5 == true) goto L60;
            int r7 = r10.K();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            if (r7 == 0) goto L17;
            if (r7 != 8) goto L10;
            int r8 = r10.n();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            EffectType r9 = EffectType.a(r8);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            if (r9 == null) goto L42;
            this.f88711c |= 1;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88712d = r9;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L42:
            r4.o0(r7);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            r4.o0(r8);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L10:
            if (r7 != 18) goto L12;
            if ((r6 & 2) == 2) goto L39;
            this.f88713e = new ArrayList();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            r6 = 2;
        L39:
            this.f88713e.add(r10.u(Expression.f88745n, r11));     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L12:
            if (r7 != 26) goto L14;
            if ((this.f88711c & 2) != 2) goto L31;
            Expression.Builder r12 = this.f88714f.T();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L32:
            Expression r13 = (Expression) r10.u(Expression.f88745n, r11);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88714f = r13;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            if (r12 == null) goto L35;
            r12.v(r13);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88714f = r12.o();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L35:
            this.f88711c |= 2;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L31:
            r12 = null;
            goto L32
        L14:
            if (r7 != 32) goto L16;
            int r14 = r10.n();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            InvocationKind r15 = InvocationKind.a(r14);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            if (r15 == null) goto L26;
            this.f88711c |= 4;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88715g = r15;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L26:
            r4.o0(r7);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            r4.o0(r14);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L16:
            if (n(r10, r4, r11, r7) == true) goto L4;
        L17:
            r5 = true;
            goto L4
        L18:
            th = move-exception;
            if ((r6 & 2) != 2) goto L75;
            this.f88713e = Collections.unmodifiableList(this.f88713e);
        L75:
            r4.I();     // Catch: IOException -> L70 Throwable -> L54
        L54:
            th = move-exception;
            this.f88710b = r3.k();
            throw th;
        L53:
            this.f88710b = r3.k();
            j();
            throw th;
        L22:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L18
        L20:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L18
        L60:
            if ((r6 & 2) != 2) goto L72;
            this.f88713e = Collections.unmodifiableList(this.f88713e);
        L72:
            r4.I();     // Catch: IOException -> L69 Throwable -> L64
        L64:
            th = move-exception;
            this.f88710b = r3.k();
            throw th;
        L63:
            this.f88710b = r3.k();
            j();
        }
    }

    public interface EffectOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class EnumEntry extends GeneratedMessageLite.ExtendableMessage<EnumEntry> implements EnumEntryOrBuilder {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final EnumEntry f88735h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Parser f88736i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f88737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88739e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f88740f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f88741g;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<EnumEntry, Builder> implements EnumEntryOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88742d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f88743e;

            private Builder() {
                x();
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
            }

            public Builder A(int r3) {
                this.f88742d |= 1;
                this.f88743e = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return z(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return z(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return y((EnumEntry) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public EnumEntry t() {
                EnumEntry r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public EnumEntry u() {
                EnumEntry r3 = new EnumEntry(this, null);
                int r4 = 1;
                if ((this.f88742d & 1) == 1) goto L6;
                r4 = 0;
            L6:
                EnumEntry.y(r3, this.f88743e);
                EnumEntry.z(r3, r4);
                return r3;
            }

            public Builder v() {
                return w().y(u());
            }

            public Builder y(EnumEntry r3) {
                if (r3 != EnumEntry.B()) goto L6;
                return this;
            L6:
                if (r3.E() == false) goto L8;
                A(r3.D());
            L8:
                r(r3);
                l(i().d(EnumEntry.A(r3)));
                return this;
            }

            public Builder z(CodedInputStream r3, ExtensionRegistryLite r4) {
                EnumEntry r5 = null;
                EnumEntry r6 = (EnumEntry) EnumEntry.f88736i.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                y(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                EnumEntry r7 = (EnumEntry) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                y(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }
        }

        static {
            f88736i = new AnonymousClass1();
            EnumEntry r3 = new EnumEntry(true);
            f88735h = r3;
            r3.F();
        }

        /* synthetic */ EnumEntry(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ ByteString A(EnumEntry r3) {
            return r3.f88737c;
        }

        public static EnumEntry B() {
            return f88735h;
        }

        private void F() {
            this.f88739e = 0;
        }

        public static Builder G() {
            return Builder.s();
        }

        public static Builder H(EnumEntry r3) {
            return G().y(r3);
        }

        static /* synthetic */ int y(EnumEntry r3, int r4) {
            r3.f88739e = r4;
            return r4;
        }

        static /* synthetic */ int z(EnumEntry r3, int r4) {
            r3.f88738d = r4;
            return r4;
        }

        public EnumEntry C() {
            return f88735h;
        }

        public int D() {
            return this.f88739e;
        }

        public boolean E() {
            if ((this.f88738d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public Builder I() {
            return G();
        }

        public Builder J() {
            return H(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r4) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            if ((this.f88738d & 1) != 1) goto L5;
            r4.a0(1, this.f88739e);
        L5:
            r3.a(200, r4);
            r4.i0(this.f88737c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return C();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88736i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88741g;
            if (r3 == (-1)) goto L6;
            return r3;
        L6:
            if ((this.f88738d & 1) != 1) goto L8;
            int r4 = CodedOutputStream.o(1, this.f88739e);
        L9:
            int r5 = (r4 + r()) + this.f88737c.size();
            this.f88741g = r5;
            return r5;
        L8:
            r4 = 0;
            goto L9
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88740f;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L9;
            return false;
        L9:
            if (q() == true) goto L12;
            this.f88740f = 0;
            return false;
        L12:
            this.f88740f = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return I();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return J();
        }

        /* synthetic */ EnumEntry(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private EnumEntry(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f88740f = -1;
            this.f88741g = -1;
            this.f88737c = r3.i();
        }

        private EnumEntry(boolean r3) {
            this.f88740f = -1;
            this.f88741g = -1;
            this.f88737c = ByteString.f89396a;
        }

        private EnumEntry(CodedInputStream r7, ExtensionRegistryLite r8) {
            this.f88740f = -1;
            this.f88741g = -1;
            F();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
        L3:
            if (r5 == true) goto L41;
            int r6 = r7.K();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            if (r6 == 0) goto L10;
            if (r6 != 8) goto L9;
            this.f88738d |= 1;     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            this.f88739e = r7.s();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            goto L3
        L9:
            if (n(r7, r4, r8, r6) == true) goto L3;
        L10:
            r5 = true;
            goto L3
        L11:
            th = move-exception;
            r4.I();     // Catch: IOException -> L37 Throwable -> L25
        L25:
            th = move-exception;
            this.f88737c = r3.k();
            throw th;
        L24:
            this.f88737c = r3.k();
            j();
            throw th;
        L15:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L11
        L13:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L11
        L41:
            r4.I();     // Catch: IOException -> L38 Throwable -> L32
        L32:
            th = move-exception;
            this.f88737c = r3.k();
            throw th;
        L31:
            this.f88737c = r3.k();
            j();
        }
    }

    public interface EnumEntryOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final class Expression extends GeneratedMessageLite implements ExpressionOrBuilder {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final Expression f88744m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static Parser f88745n;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f88746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f88747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88748d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88749e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ConstantValue f88750f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Type f88751g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f88752h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List f88753i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f88754j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private byte f88755k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f88756l;

        public static final class Builder extends GeneratedMessageLite.Builder<Expression, Builder> implements ExpressionOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f88757b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f88758c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88759d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private ConstantValue f88760e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Type f88761f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f88762g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private List f88763h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private List f88764i;

            private Builder() {
                this.f88760e = ConstantValue.f88765b;
                this.f88761f = Type.V();
                List r3 = Collections.EMPTY_LIST;
                this.f88763h = r3;
                this.f88764i = r3;
                u();
            }

            static /* synthetic */ Builder m() {
                return r();
            }

            private static Builder r() {
                return new Builder();
            }

            private void s() {
                if ((this.f88757b & 32) == 32) goto L6;
                this.f88763h = new ArrayList(this.f88763h);
                this.f88757b |= 32;
                return;
            }

            private void t() {
                if ((this.f88757b & 64) == 64) goto L6;
                this.f88764i = new ArrayList(this.f88764i);
                this.f88757b |= 64;
                return;
            }

            private void u() {
            }

            public Builder A(int r3) {
                this.f88757b |= 16;
                this.f88762g = r3;
                return this;
            }

            public Builder B(int r3) {
                this.f88757b |= 2;
                this.f88759d = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return w(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return n();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return w(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return v((Expression) r3);
            }

            public Expression n() {
                Expression r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public Expression o() {
                Expression r3 = new Expression(this, null);
                int r4 = this.f88757b;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                Expression.p(r3, this.f88758c);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                Expression.q(r3, this.f88759d);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 4;
            L12:
                Expression.r(r3, this.f88760e);
                if ((r4 & 8) != 8) goto L15;
                r5 = r5 | 8;
            L15:
                Expression.s(r3, this.f88761f);
                if ((r4 & 16) != 16) goto L18;
                r5 = r5 | 16;
            L18:
                Expression.t(r3, this.f88762g);
                if ((this.f88757b & 32) != 32) goto L21;
                this.f88763h = Collections.unmodifiableList(this.f88763h);
                this.f88757b &= -33;
            L21:
                Expression.v(r3, this.f88763h);
                if ((this.f88757b & 64) != 64) goto L24;
                this.f88764i = Collections.unmodifiableList(this.f88764i);
                this.f88757b &= -65;
            L24:
                Expression.x(r3, this.f88764i);
                Expression.y(r3, r5);
                return r3;
            }

            public Builder q() {
                return r().v(o());
            }

            public Builder v(Expression r3) {
                if (r3 != Expression.D()) goto L6;
                return this;
            L6:
                if (r3.L() == false) goto L9;
                z(r3.E());
            L9:
                if (r3.O() == false) goto L12;
                B(r3.J());
            L12:
                if (r3.K() == false) goto L15;
                y(r3.C());
            L15:
                if (r3.M() == false) goto L18;
                x(r3.F());
            L18:
                if (r3.N() == false) goto L21;
                A(r3.G());
            L21:
                if (Expression.u(r3).isEmpty() == true) goto L27;
                if (this.f88763h.isEmpty() == false) goto L25;
                this.f88763h = Expression.u(r3);
                this.f88757b &= -33;
                goto L27
            L25:
                s();
                this.f88763h.addAll(Expression.u(r3));
            L27:
                if (Expression.w(r3).isEmpty() == false) goto L29;
            L32:
                l(i().d(Expression.z(r3)));
                return this;
            L29:
                if (this.f88764i.isEmpty() == false) goto L31;
                this.f88764i = Expression.w(r3);
                this.f88757b &= -65;
                goto L32
            L31:
                t();
                this.f88764i.addAll(Expression.w(r3));
                goto L32
            }

            public Builder w(CodedInputStream r3, ExtensionRegistryLite r4) {
                Expression r5 = null;
                Expression r6 = (Expression) Expression.f88745n.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                v(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                Expression r7 = (Expression) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                v(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder x(Type r4) {
                if ((this.f88757b & 8) == 8) goto L5;
            L7:
                this.f88761f = r4;
            L8:
                this.f88757b |= 8;
                return this;
            L5:
                if (this.f88761f == Type.V()) goto L7;
                this.f88761f = Type.w0(this.f88761f).B(r4).u();
                goto L8
            }

            public Builder y(ConstantValue r3) {
                r3.getClass();
                this.f88757b |= 4;
                this.f88760e = r3;
                return this;
            }

            public Builder z(int r3) {
                this.f88757b |= 1;
                this.f88758c = r3;
                return this;
            }
        }

        public static final enum ConstantValue extends Enum<ConstantValue> implements Internal.EnumLite {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final ConstantValue f88765b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final ConstantValue f88766c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final ConstantValue f88767d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static Internal.EnumLiteMap f88768e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ ConstantValue[] f88769f = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f88770a;

            static {
                ConstantValue r3 = new ConstantValue("TRUE", 0, 0, 0);
                f88765b = r3;
                ConstantValue r4 = new ConstantValue("FALSE", 1, 1, 1);
                f88766c = r4;
                ConstantValue r5 = new ConstantValue("NULL", 2, 2, 2);
                f88767d = r5;
                f88769f = new ConstantValue[]{r3, r4, r5};
                f88768e = new AnonymousClass1();
            }

            private ConstantValue(String r3, int r4, int r5, int r6) {
                super(r3, r4);
                this.f88770a = r6;
            }

            public static ConstantValue a(int r3) {
                if (r3 == 0) goto L14;
                if (r3 == 1) goto L12;
                if (r3 == 2) goto L10;
                return null;
            L10:
                return f88767d;
            L12:
                return f88766c;
            L14:
                return f88765b;
            }

            public static ConstantValue valueOf(String r3) {
                return (ConstantValue) Enum.valueOf(ConstantValue.class, r3);
            }

            public static ConstantValue[] values() {
                return (ConstantValue[]) f88769f.clone();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f88770a;
            }
        }

        static {
            f88745n = new AnonymousClass1();
            Expression r3 = new Expression(true);
            f88744m = r3;
            r3.P();
        }

        /* synthetic */ Expression(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        public static Expression D() {
            return f88744m;
        }

        private void P() {
            this.f88748d = 0;
            this.f88749e = 0;
            this.f88750f = ConstantValue.f88765b;
            this.f88751g = Type.V();
            this.f88752h = 0;
            List r3 = Collections.EMPTY_LIST;
            this.f88753i = r3;
            this.f88754j = r3;
        }

        public static Builder Q() {
            return Builder.m();
        }

        public static Builder R(Expression r3) {
            return Q().v(r3);
        }

        static /* synthetic */ int p(Expression r3, int r4) {
            r3.f88748d = r4;
            return r4;
        }

        static /* synthetic */ int q(Expression r3, int r4) {
            r3.f88749e = r4;
            return r4;
        }

        static /* synthetic */ ConstantValue r(Expression r3, ConstantValue r4) {
            r3.f88750f = r4;
            return r4;
        }

        static /* synthetic */ Type s(Expression r3, Type r4) {
            r3.f88751g = r4;
            return r4;
        }

        static /* synthetic */ int t(Expression r3, int r4) {
            r3.f88752h = r4;
            return r4;
        }

        static /* synthetic */ List u(Expression r3) {
            return r3.f88753i;
        }

        static /* synthetic */ List v(Expression r3, List r4) {
            r3.f88753i = r4;
            return r4;
        }

        static /* synthetic */ List w(Expression r3) {
            return r3.f88754j;
        }

        static /* synthetic */ List x(Expression r3, List r4) {
            r3.f88754j = r4;
            return r4;
        }

        static /* synthetic */ int y(Expression r3, int r4) {
            r3.f88747c = r4;
            return r4;
        }

        static /* synthetic */ ByteString z(Expression r3) {
            return r3.f88746b;
        }

        public Expression A(int r3) {
            return (Expression) this.f88753i.get(r3);
        }

        public int B() {
            return this.f88753i.size();
        }

        public ConstantValue C() {
            return this.f88750f;
        }

        public int E() {
            return this.f88748d;
        }

        public Type F() {
            return this.f88751g;
        }

        public int G() {
            return this.f88752h;
        }

        public Expression H(int r3) {
            return (Expression) this.f88754j.get(r3);
        }

        public int I() {
            return this.f88754j.size();
        }

        public int J() {
            return this.f88749e;
        }

        public boolean K() {
            if ((this.f88747c & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean L() {
            if ((this.f88747c & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean M() {
            if ((this.f88747c & 8) != 8) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean N() {
            if ((this.f88747c & 16) != 16) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean O() {
            if ((this.f88747c & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public Builder S() {
            return Q();
        }

        public Builder T() {
            return R(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r5) {
            getSerializedSize();
            if ((this.f88747c & 1) != 1) goto L6;
            r5.a0(1, this.f88748d);
        L6:
            if ((this.f88747c & 2) != 2) goto L9;
            r5.a0(2, this.f88749e);
        L9:
            if ((this.f88747c & 4) != 4) goto L12;
            r5.S(3, this.f88750f.getNumber());
        L12:
            if ((this.f88747c & 8) != 8) goto L15;
            r5.d0(4, this.f88751g);
        L15:
            if ((this.f88747c & 16) != 16) goto L17;
            r5.a0(5, this.f88752h);
        L17:
            int r3 = 0;
            int r4 = 0;
        L19:
            if (r4 >= this.f88753i.size()) goto L22;
            r5.d0(6, (MessageLite) this.f88753i.get(r4));
            r4 = r4 + 1;
        L22:
            if (r3 >= this.f88754j.size()) goto L24;
            r5.d0(7, (MessageLite) this.f88754j.get(r3));
            r3 = r3 + 1;
            goto L22
        L24:
            r5.i0(this.f88746b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88745n;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88756l;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f88747c & 1) != 1) goto L8;
            int r5 = CodedOutputStream.o(1, this.f88748d);
        L10:
            if ((this.f88747c & 2) != 2) goto L13;
            r5 = r5 + CodedOutputStream.o(2, this.f88749e);
        L13:
            if ((this.f88747c & 4) != 4) goto L16;
            r5 = r5 + CodedOutputStream.h(3, this.f88750f.getNumber());
        L16:
            if ((this.f88747c & 8) != 8) goto L19;
            r5 = r5 + CodedOutputStream.s(4, this.f88751g);
        L19:
            if ((this.f88747c & 16) != 16) goto L21;
            r5 = r5 + CodedOutputStream.o(5, this.f88752h);
        L21:
            int r6 = 0;
        L23:
            if (r6 >= this.f88753i.size()) goto L26;
            r5 = r5 + CodedOutputStream.s(6, (MessageLite) this.f88753i.get(r6));
            r6 = r6 + 1;
        L26:
            if (r4 >= this.f88754j.size()) goto L28;
            r5 = r5 + CodedOutputStream.s(7, (MessageLite) this.f88754j.get(r4));
            r4 = r4 + 1;
            goto L26
        L28:
            int r7 = r5 + this.f88746b.size();
            this.f88756l = r7;
            return r7;
        L8:
            r5 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88755k;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L9;
            return false;
        L9:
            if (M() == true) goto L11;
        L14:
            int r4 = 0;
        L16:
            if (r4 >= B()) goto L22;
            if (A(r4).isInitialized() == false) goto L19;
            r4 = r4 + 1;
            goto L16
        L19:
            this.f88755k = 0;
            return false;
        L22:
            int r5 = 0;
        L24:
            if (r5 >= I()) goto L30;
            if (H(r5).isInitialized() == false) goto L27;
            r5 = r5 + 1;
            goto L24
        L27:
            this.f88755k = 0;
            return false;
        L30:
            this.f88755k = 1;
            return true;
        L11:
            if (F().isInitialized() == true) goto L14;
            this.f88755k = 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return S();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return T();
        }

        /* synthetic */ Expression(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Expression(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f88755k = -1;
            this.f88756l = -1;
            this.f88746b = r3.i();
        }

        private Expression(boolean r3) {
            this.f88755k = -1;
            this.f88756l = -1;
            this.f88746b = ByteString.f89396a;
        }

        private Expression(CodedInputStream r12, ExtensionRegistryLite r13) {
            this.f88755k = -1;
            this.f88756l = -1;
            P();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            int r6 = 0;
        L4:
            if (r5 == true) goto L72;
            int r7 = r12.K();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            if (r7 == 0) goto L23;
            if (r7 != 8) goto L10;
            this.f88747c |= 1;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            this.f88748d = r12.s();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            goto L4
        L10:
            if (r7 != 16) goto L12;
            this.f88747c |= 2;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            this.f88749e = r12.s();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            goto L4
        L12:
            if (r7 != 24) goto L14;
            int r8 = r12.n();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            ConstantValue r9 = ConstantValue.a(r8);     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            if (r9 == null) goto L49;
            this.f88747c |= 4;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            this.f88750f = r9;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            goto L4
        L49:
            r4.o0(r7);     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            r4.o0(r8);     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            goto L4
        L14:
            if (r7 != 34) goto L16;
            if ((this.f88747c & 8) != 8) goto L42;
            Type.Builder r10 = this.f88751g.y0();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
        L43:
            Type r11 = (Type) r12.u(Type.f88925v, r13);     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            this.f88751g = r11;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            if (r10 == null) goto L46;
            r10.B(r11);     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            this.f88751g = r10.u();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
        L46:
            this.f88747c |= 8;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            goto L4
        L42:
            r10 = null;
            goto L43
        L16:
            if (r7 != 40) goto L18;
            this.f88747c |= 16;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            this.f88752h = r12.s();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            goto L4
        L18:
            if (r7 != 50) goto L20;
            if ((r6 & 32) == 32) goto L37;
            this.f88753i = new ArrayList();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            r6 = r6 | 32;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
        L37:
            this.f88753i.add(r12.u(f88745n, r13));     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            goto L4
        L20:
            if (r7 != 58) goto L22;
            if ((r6 & 64) == 64) goto L33;
            this.f88754j = new ArrayList();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            r6 = r6 | 64;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
        L33:
            this.f88754j.add(r12.u(f88745n, r13));     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            goto L4
        L22:
            if (n(r12, r4, r13, r7) == true) goto L4;
        L23:
            r5 = true;
            goto L4
        L24:
            th = move-exception;
            if ((r6 & 32) != 32) goto L62;
            this.f88753i = Collections.unmodifiableList(this.f88753i);
        L62:
            if ((r6 & 64) != 64) goto L90;
            this.f88754j = Collections.unmodifiableList(this.f88754j);
        L90:
            r4.I();     // Catch: IOException -> L85 Throwable -> L66
        L66:
            th = move-exception;
            this.f88746b = r3.k();
            throw th;
        L65:
            this.f88746b = r3.k();
            j();
            throw th;
        L28:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L24
        L26:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L24
        L72:
            if ((r6 & 32) != 32) goto L75;
            this.f88753i = Collections.unmodifiableList(this.f88753i);
        L75:
            if ((r6 & 64) != 64) goto L87;
            this.f88754j = Collections.unmodifiableList(this.f88754j);
        L87:
            r4.I();     // Catch: IOException -> L84 Throwable -> L79
        L79:
            th = move-exception;
            this.f88746b = r3.k();
            throw th;
        L78:
            this.f88746b = r3.k();
            j();
        }
    }

    public interface ExpressionOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class Function extends GeneratedMessageLite.ExtendableMessage<Function> implements FunctionOrBuilder {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final Function f88771v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static Parser f88772w;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f88773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88774d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88775e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f88776f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f88777g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Type f88778h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f88779i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f88780j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Type f88781k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f88782l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List f88783m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private List f88784n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f88785o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private List f88786p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private TypeTable f88787q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f88788r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Contract f88789s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private byte f88790t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f88791u;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Function, Builder> implements FunctionOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88792d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f88793e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f88794f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f88795g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private Type f88796h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f88797i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private List f88798j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private Type f88799k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f88800l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private List f88801m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private List f88802n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private List f88803o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private TypeTable f88804p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private List f88805q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private Contract f88806r;

            private Builder() {
                this.f88793e = 6;
                this.f88794f = 6;
                this.f88796h = Type.V();
                List r3 = Collections.EMPTY_LIST;
                this.f88798j = r3;
                this.f88799k = Type.V();
                this.f88801m = r3;
                this.f88802n = r3;
                this.f88803o = r3;
                this.f88804p = TypeTable.u();
                this.f88805q = r3;
                this.f88806r = Contract.s();
                C();
            }

            private void A() {
                if ((this.f88792d & 1024) == 1024) goto L6;
                this.f88803o = new ArrayList(this.f88803o);
                this.f88792d |= 1024;
                return;
            }

            private void B() {
                if ((this.f88792d & 4096) == 4096) goto L6;
                this.f88805q = new ArrayList(this.f88805q);
                this.f88792d |= 4096;
                return;
            }

            private void C() {
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
                if ((this.f88792d & 512) == 512) goto L6;
                this.f88802n = new ArrayList(this.f88802n);
                this.f88792d |= 512;
                return;
            }

            private void y() {
                if ((this.f88792d & 256) == 256) goto L6;
                this.f88801m = new ArrayList(this.f88801m);
                this.f88792d |= 256;
                return;
            }

            private void z() {
                if ((this.f88792d & 32) == 32) goto L6;
                this.f88798j = new ArrayList(this.f88798j);
                this.f88792d |= 32;
                return;
            }

            public Builder D(Contract r4) {
                if ((this.f88792d & 8192) == 8192) goto L5;
            L7:
                this.f88806r = r4;
            L8:
                this.f88792d |= 8192;
                return this;
            L5:
                if (this.f88806r == Contract.s()) goto L7;
                this.f88806r = Contract.x(this.f88806r).u(r4).o();
                goto L8
            }

            public Builder E(Function r3) {
                if (r3 != Function.Y()) goto L6;
                return this;
            L6:
                if (r3.q0() == false) goto L9;
                L(r3.a0());
            L9:
                if (r3.s0() == false) goto L12;
                N(r3.c0());
            L12:
                if (r3.r0() == false) goto L15;
                M(r3.b0());
            L15:
                if (r3.v0() == false) goto L18;
                J(r3.f0());
            L18:
                if (r3.w0() == false) goto L21;
                P(r3.g0());
            L21:
                if (Function.D(r3).isEmpty() == true) goto L27;
                if (this.f88798j.isEmpty() == false) goto L25;
                this.f88798j = Function.D(r3);
                this.f88792d &= -33;
                goto L27
            L25:
                z();
                this.f88798j.addAll(Function.D(r3));
            L27:
                if (r3.t0() == false) goto L30;
                G(r3.d0());
            L30:
                if (r3.u0() == false) goto L33;
                O(r3.e0());
            L33:
                if (Function.H(r3).isEmpty() == true) goto L39;
                if (this.f88801m.isEmpty() == false) goto L37;
                this.f88801m = Function.H(r3);
                this.f88792d &= -257;
                goto L39
            L37:
                y();
                this.f88801m.addAll(Function.H(r3));
            L39:
                if (Function.J(r3).isEmpty() == true) goto L45;
                if (this.f88802n.isEmpty() == false) goto L43;
                this.f88802n = Function.J(r3);
                this.f88792d &= -513;
                goto L45
            L43:
                x();
                this.f88802n.addAll(Function.J(r3));
            L45:
                if (Function.L(r3).isEmpty() == true) goto L51;
                if (this.f88803o.isEmpty() == false) goto L49;
                this.f88803o = Function.L(r3);
                this.f88792d &= -1025;
                goto L51
            L49:
                A();
                this.f88803o.addAll(Function.L(r3));
            L51:
                if (r3.x0() == false) goto L54;
                K(r3.k0());
            L54:
                if (Function.O(r3).isEmpty() == true) goto L60;
                if (this.f88805q.isEmpty() == false) goto L58;
                this.f88805q = Function.O(r3);
                this.f88792d &= -4097;
                goto L60
            L58:
                B();
                this.f88805q.addAll(Function.O(r3));
            L60:
                if (r3.p0() == false) goto L62;
                D(r3.X());
            L62:
                r(r3);
                l(i().d(Function.S(r3)));
                return this;
            }

            public Builder F(CodedInputStream r3, ExtensionRegistryLite r4) {
                Function r5 = null;
                Function r6 = (Function) Function.f88772w.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                E(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                Function r7 = (Function) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                E(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder G(Type r4) {
                if ((this.f88792d & 64) == 64) goto L5;
            L7:
                this.f88799k = r4;
            L8:
                this.f88792d |= 64;
                return this;
            L5:
                if (this.f88799k == Type.V()) goto L7;
                this.f88799k = Type.w0(this.f88799k).B(r4).u();
                goto L8
            }

            public Builder J(Type r4) {
                if ((this.f88792d & 8) == 8) goto L5;
            L7:
                this.f88796h = r4;
            L8:
                this.f88792d |= 8;
                return this;
            L5:
                if (this.f88796h == Type.V()) goto L7;
                this.f88796h = Type.w0(this.f88796h).B(r4).u();
                goto L8
            }

            public Builder K(TypeTable r4) {
                if ((this.f88792d & 2048) == 2048) goto L5;
            L7:
                this.f88804p = r4;
            L8:
                this.f88792d |= 2048;
                return this;
            L5:
                if (this.f88804p == TypeTable.u()) goto L7;
                this.f88804p = TypeTable.C(this.f88804p).u(r4).o();
                goto L8
            }

            public Builder L(int r3) {
                this.f88792d |= 1;
                this.f88793e = r3;
                return this;
            }

            public Builder M(int r3) {
                this.f88792d |= 4;
                this.f88795g = r3;
                return this;
            }

            public Builder N(int r3) {
                this.f88792d |= 2;
                this.f88794f = r3;
                return this;
            }

            public Builder O(int r3) {
                this.f88792d |= 128;
                this.f88800l = r3;
                return this;
            }

            public Builder P(int r3) {
                this.f88792d |= 16;
                this.f88797i = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return F(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return F(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return E((Function) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public Function t() {
                Function r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public Function u() {
                Function r3 = new Function(this, null);
                int r4 = this.f88792d;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                Function.y(r3, this.f88793e);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                Function.z(r3, this.f88794f);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 4;
            L12:
                Function.A(r3, this.f88795g);
                if ((r4 & 8) != 8) goto L15;
                r5 = r5 | 8;
            L15:
                Function.B(r3, this.f88796h);
                if ((r4 & 16) != 16) goto L18;
                r5 = r5 | 16;
            L18:
                Function.C(r3, this.f88797i);
                if ((this.f88792d & 32) != 32) goto L21;
                this.f88798j = Collections.unmodifiableList(this.f88798j);
                this.f88792d &= -33;
            L21:
                Function.E(r3, this.f88798j);
                if ((r4 & 64) != 64) goto L24;
                r5 = r5 | 32;
            L24:
                Function.F(r3, this.f88799k);
                if ((r4 & 128) != 128) goto L27;
                r5 = r5 | 64;
            L27:
                Function.G(r3, this.f88800l);
                if ((this.f88792d & 256) != 256) goto L30;
                this.f88801m = Collections.unmodifiableList(this.f88801m);
                this.f88792d &= -257;
            L30:
                Function.I(r3, this.f88801m);
                if ((this.f88792d & 512) != 512) goto L33;
                this.f88802n = Collections.unmodifiableList(this.f88802n);
                this.f88792d &= -513;
            L33:
                Function.K(r3, this.f88802n);
                if ((this.f88792d & 1024) != 1024) goto L36;
                this.f88803o = Collections.unmodifiableList(this.f88803o);
                this.f88792d &= -1025;
            L36:
                Function.M(r3, this.f88803o);
                if ((r4 & 2048) != 2048) goto L39;
                r5 = r5 | 128;
            L39:
                Function.N(r3, this.f88804p);
                if ((this.f88792d & 4096) != 4096) goto L42;
                this.f88805q = Collections.unmodifiableList(this.f88805q);
                this.f88792d &= -4097;
            L42:
                Function.P(r3, this.f88805q);
                if ((r4 & 8192) != 8192) goto L45;
                r5 = r5 | 256;
            L45:
                Function.Q(r3, this.f88806r);
                Function.R(r3, r5);
                return r3;
            }

            public Builder v() {
                return w().E(u());
            }
        }

        static {
            f88772w = new AnonymousClass1();
            Function r3 = new Function(true);
            f88771v = r3;
            r3.y0();
        }

        /* synthetic */ Function(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ int A(Function r3, int r4) {
            r3.f88777g = r4;
            return r4;
        }

        public static Builder A0(Function r3) {
            return z0().E(r3);
        }

        static /* synthetic */ Type B(Function r3, Type r4) {
            r3.f88778h = r4;
            return r4;
        }

        static /* synthetic */ int C(Function r3, int r4) {
            r3.f88779i = r4;
            return r4;
        }

        public static Function C0(InputStream r3, ExtensionRegistryLite r4) {
            return (Function) f88772w.b(r3, r4);
        }

        static /* synthetic */ List D(Function r3) {
            return r3.f88780j;
        }

        static /* synthetic */ List E(Function r3, List r4) {
            r3.f88780j = r4;
            return r4;
        }

        static /* synthetic */ Type F(Function r3, Type r4) {
            r3.f88781k = r4;
            return r4;
        }

        static /* synthetic */ int G(Function r3, int r4) {
            r3.f88782l = r4;
            return r4;
        }

        static /* synthetic */ List H(Function r3) {
            return r3.f88783m;
        }

        static /* synthetic */ List I(Function r3, List r4) {
            r3.f88783m = r4;
            return r4;
        }

        static /* synthetic */ List J(Function r3) {
            return r3.f88784n;
        }

        static /* synthetic */ List K(Function r3, List r4) {
            r3.f88784n = r4;
            return r4;
        }

        static /* synthetic */ List L(Function r3) {
            return r3.f88786p;
        }

        static /* synthetic */ List M(Function r3, List r4) {
            r3.f88786p = r4;
            return r4;
        }

        static /* synthetic */ TypeTable N(Function r3, TypeTable r4) {
            r3.f88787q = r4;
            return r4;
        }

        static /* synthetic */ List O(Function r3) {
            return r3.f88788r;
        }

        static /* synthetic */ List P(Function r3, List r4) {
            r3.f88788r = r4;
            return r4;
        }

        static /* synthetic */ Contract Q(Function r3, Contract r4) {
            r3.f88789s = r4;
            return r4;
        }

        static /* synthetic */ int R(Function r3, int r4) {
            r3.f88774d = r4;
            return r4;
        }

        static /* synthetic */ ByteString S(Function r3) {
            return r3.f88773c;
        }

        public static Function Y() {
            return f88771v;
        }

        static /* synthetic */ int y(Function r3, int r4) {
            r3.f88775e = r4;
            return r4;
        }

        private void y0() {
            this.f88775e = 6;
            this.f88776f = 6;
            this.f88777g = 0;
            this.f88778h = Type.V();
            this.f88779i = 0;
            List r3 = Collections.EMPTY_LIST;
            this.f88780j = r3;
            this.f88781k = Type.V();
            this.f88782l = 0;
            this.f88783m = r3;
            this.f88784n = r3;
            this.f88786p = r3;
            this.f88787q = TypeTable.u();
            this.f88788r = r3;
            this.f88789s = Contract.s();
        }

        static /* synthetic */ int z(Function r3, int r4) {
            r3.f88776f = r4;
            return r4;
        }

        public static Builder z0() {
            return Builder.s();
        }

        public Builder B0() {
            return z0();
        }

        public Builder D0() {
            return A0(this);
        }

        public Type T(int r3) {
            return (Type) this.f88783m.get(r3);
        }

        public int U() {
            return this.f88783m.size();
        }

        public List V() {
            return this.f88784n;
        }

        public List W() {
            return this.f88783m;
        }

        public Contract X() {
            return this.f88789s;
        }

        public Function Z() {
            return f88771v;
        }

        public int a0() {
            return this.f88775e;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r9) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            if ((this.f88774d & 2) != 2) goto L6;
            r9.a0(1, this.f88776f);
        L6:
            if ((this.f88774d & 4) != 4) goto L9;
            r9.a0(2, this.f88777g);
        L9:
            if ((this.f88774d & 8) != 8) goto L11;
            r9.d0(3, this.f88778h);
        L11:
            int r4 = 0;
            int r5 = 0;
        L13:
            if (r5 >= this.f88780j.size()) goto L16;
            r9.d0(4, (MessageLite) this.f88780j.get(r5));
            r5 = r5 + 1;
            goto L13
        L16:
            if ((this.f88774d & 32) != 32) goto L18;
            r9.d0(5, this.f88781k);
        L18:
            int r6 = 0;
        L20:
            if (r6 >= this.f88786p.size()) goto L23;
            r9.d0(6, (MessageLite) this.f88786p.get(r6));
            r6 = r6 + 1;
            goto L20
        L23:
            if ((this.f88774d & 16) != 16) goto L26;
            r9.a0(7, this.f88779i);
        L26:
            if ((this.f88774d & 64) != 64) goto L29;
            r9.a0(8, this.f88782l);
        L29:
            if ((this.f88774d & 1) != 1) goto L31;
            r9.a0(9, this.f88775e);
        L31:
            int r7 = 0;
        L33:
            if (r7 >= this.f88783m.size()) goto L36;
            r9.d0(10, (MessageLite) this.f88783m.get(r7));
            r7 = r7 + 1;
            goto L33
        L36:
            if (V().size() <= 0) goto L38;
            r9.o0(90);
            r9.o0(this.f88785o);
        L38:
            int r8 = 0;
        L40:
            if (r8 >= this.f88784n.size()) goto L43;
            r9.b0(((Integer) this.f88784n.get(r8)).intValue());
            r8 = r8 + 1;
            goto L40
        L43:
            if ((this.f88774d & 128) != 128) goto L46;
            r9.d0(30, this.f88787q);
        L46:
            if (r4 >= this.f88788r.size()) goto L49;
            r9.a0(31, ((Integer) this.f88788r.get(r4)).intValue());
            r4 = r4 + 1;
            goto L46
        L49:
            if ((this.f88774d & 256) != 256) goto L51;
            r9.d0(32, this.f88789s);
        L51:
            r3.a(19000, r9);
            r9.i0(this.f88773c);
        }

        public int b0() {
            return this.f88777g;
        }

        public int c0() {
            return this.f88776f;
        }

        public Type d0() {
            return this.f88781k;
        }

        public int e0() {
            return this.f88782l;
        }

        public Type f0() {
            return this.f88778h;
        }

        public int g0() {
            return this.f88779i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return Z();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88772w;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88791u;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f88774d & 2) != 2) goto L8;
            int r5 = CodedOutputStream.o(1, this.f88776f);
        L10:
            if ((this.f88774d & 4) != 4) goto L13;
            r5 = r5 + CodedOutputStream.o(2, this.f88777g);
        L13:
            if ((this.f88774d & 8) != 8) goto L15;
            r5 = r5 + CodedOutputStream.s(3, this.f88778h);
        L15:
            int r6 = 0;
        L17:
            if (r6 >= this.f88780j.size()) goto L20;
            r5 = r5 + CodedOutputStream.s(4, (MessageLite) this.f88780j.get(r6));
            r6 = r6 + 1;
            goto L17
        L20:
            if ((this.f88774d & 32) != 32) goto L22;
            r5 = r5 + CodedOutputStream.s(5, this.f88781k);
        L22:
            int r7 = 0;
        L24:
            if (r7 >= this.f88786p.size()) goto L27;
            r5 = r5 + CodedOutputStream.s(6, (MessageLite) this.f88786p.get(r7));
            r7 = r7 + 1;
            goto L24
        L27:
            if ((this.f88774d & 16) != 16) goto L30;
            r5 = r5 + CodedOutputStream.o(7, this.f88779i);
        L30:
            if ((this.f88774d & 64) != 64) goto L33;
            r5 = r5 + CodedOutputStream.o(8, this.f88782l);
        L33:
            if ((this.f88774d & 1) != 1) goto L35;
            r5 = r5 + CodedOutputStream.o(9, this.f88775e);
        L35:
            int r8 = 0;
        L37:
            if (r8 >= this.f88783m.size()) goto L39;
            r5 = r5 + CodedOutputStream.s(10, (MessageLite) this.f88783m.get(r8));
            r8 = r8 + 1;
            goto L37
        L39:
            int r9 = 0;
            int r10 = 0;
        L41:
            if (r9 >= this.f88784n.size()) goto L43;
            r10 = r10 + CodedOutputStream.p(((Integer) this.f88784n.get(r9)).intValue());
            r9 = r9 + 1;
            goto L41
        L43:
            int r11 = r5 + r10;
            if (V().isEmpty() == true) goto L46;
            r11 = (r11 + 1) + CodedOutputStream.p(r10);
        L46:
            this.f88785o = r10;
            if ((this.f88774d & 128) != 128) goto L49;
            r11 = r11 + CodedOutputStream.s(30, this.f88787q);
        L49:
            int r12 = 0;
        L51:
            if (r4 >= this.f88788r.size()) goto L53;
            r12 = r12 + CodedOutputStream.p(((Integer) this.f88788r.get(r4)).intValue());
            r4 = r4 + 1;
            goto L51
        L53:
            int r13 = (r11 + r12) + (o0().size() * 2);
            if ((this.f88774d & 256) != 256) goto L56;
            r13 = r13 + CodedOutputStream.s(32, this.f88789s);
        L56:
            int r14 = (r13 + r()) + this.f88773c.size();
            this.f88791u = r14;
            return r14;
        L8:
            r5 = 0;
            goto L10
        }

        public TypeParameter h0(int r3) {
            return (TypeParameter) this.f88780j.get(r3);
        }

        public int i0() {
            return this.f88780j.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88790t;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L9;
            return false;
        L9:
            if (r0() == true) goto L13;
            this.f88790t = 0;
            return false;
        L13:
            if (v0() == true) goto L15;
        L18:
            int r4 = 0;
        L20:
            if (r4 >= i0()) goto L27;
            if (h0(r4).isInitialized() == false) goto L23;
            r4 = r4 + 1;
            goto L20
        L23:
            this.f88790t = 0;
            return false;
        L27:
            if (t0() == true) goto L29;
        L32:
            int r5 = 0;
        L34:
            if (r5 >= U()) goto L40;
            if (T(r5).isInitialized() == false) goto L37;
            r5 = r5 + 1;
            goto L34
        L37:
            this.f88790t = 0;
            return false;
        L40:
            int r6 = 0;
        L42:
            if (r6 >= m0()) goto L49;
            if (l0(r6).isInitialized() == false) goto L45;
            r6 = r6 + 1;
            goto L42
        L45:
            this.f88790t = 0;
            return false;
        L49:
            if (x0() == false) goto L55;
            if (k0().isInitialized() == true) goto L55;
            this.f88790t = 0;
            return false;
        L55:
            if (p0() == false) goto L61;
            if (X().isInitialized() == true) goto L61;
            this.f88790t = 0;
            return false;
        L61:
            if (q() == true) goto L64;
            this.f88790t = 0;
            return false;
        L64:
            this.f88790t = 1;
            return true;
        L29:
            if (d0().isInitialized() == true) goto L32;
            this.f88790t = 0;
            return false;
        L15:
            if (f0().isInitialized() == true) goto L18;
            this.f88790t = 0;
            return false;
        }

        public List j0() {
            return this.f88780j;
        }

        public TypeTable k0() {
            return this.f88787q;
        }

        public ValueParameter l0(int r3) {
            return (ValueParameter) this.f88786p.get(r3);
        }

        public int m0() {
            return this.f88786p.size();
        }

        public List n0() {
            return this.f88786p;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return B0();
        }

        public List o0() {
            return this.f88788r;
        }

        public boolean p0() {
            if ((this.f88774d & 256) != 256) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean q0() {
            if ((this.f88774d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean r0() {
            if ((this.f88774d & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean s0() {
            if ((this.f88774d & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean t0() {
            if ((this.f88774d & 32) != 32) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return D0();
        }

        public boolean u0() {
            if ((this.f88774d & 64) != 64) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean v0() {
            if ((this.f88774d & 8) != 8) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean w0() {
            if ((this.f88774d & 16) != 16) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean x0() {
            if ((this.f88774d & 128) != 128) goto L6;
            return true;
        L6:
            return false;
        }

        /* synthetic */ Function(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Function(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f88785o = -1;
            this.f88790t = -1;
            this.f88791u = -1;
            this.f88773c = r3.i();
        }

        private Function(boolean r3) {
            this.f88785o = -1;
            this.f88790t = -1;
            this.f88791u = -1;
            this.f88773c = ByteString.f89396a;
        }

        private Function(CodedInputStream r14, ExtensionRegistryLite r15) {
            this.f88785o = -1;
            this.f88790t = -1;
            this.f88791u = -1;
            y0();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            int r6 = 0;
        L4:
            if (r5 == true) goto L115;
            int r10 = r14.K();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            Type.Builder r11 = null;
            Contract.Builder r12 = null;
            TypeTable.Builder r13 = null;
            Type.Builder r16 = null;
            switch(r10) {
                case 0: goto L9;
                case 8: goto L86;
                case 16: goto L85;
                case 26: goto L79;
                case 34: goto L74;
                case 42: goto L68;
                case 50: goto L63;
                case 56: goto L62;
                case 64: goto L61;
                case 72: goto L60;
                case 82: goto L56;
                case 88: goto L52;
                case 90: goto L43;
                case 242: goto L37;
                case 248: goto L32;
                case 250: goto L23;
                case 258: goto L17;
                default: goto L8;
            };     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L9:
            r5 = true;
            goto L4
        L17:
            if ((this.f88774d & 256) != 256) goto L19;
            r12 = this.f88789s.z();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L19:
            Contract r17 = (Contract) r14.u(Contract.f88701g, r15);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88789s = r17;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r12 == null) goto L22;
            r12.u(r17);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88789s = r12.o();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L22:
            this.f88774d |= 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L23:
            int r18 = r14.j(r14.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            int r19 = (r6 == true ? 1 : 0) & 4096;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r19 == 4096) goto L29;
            r6 = r6;
            if (r14.e() <= 0) goto L29;
            this.f88788r = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 4096;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L29:
            if (r14.e() <= 0) goto L31;
            this.f88788r.add(Integer.valueOf(r14.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L29
        L31:
            r14.i(r18);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L32:
            int r110 = (r6 == true ? 1 : 0) & 4096;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r110 == 4096) goto L35;
            this.f88788r = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 4096;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L35:
            this.f88788r.add(Integer.valueOf(r14.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L37:
            if ((this.f88774d & 128) != 128) goto L39;
            r13 = this.f88787q.E();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L39:
            TypeTable r111 = (TypeTable) r14.u(TypeTable.f89031i, r15);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88787q = r111;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r13 == null) goto L42;
            r13.u(r111);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88787q = r13.o();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L42:
            this.f88774d |= 128;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L43:
            int r112 = r14.j(r14.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            int r113 = (r6 == true ? 1 : 0) & 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r113 == 512) goto L49;
            r6 = r6;
            if (r14.e() <= 0) goto L49;
            this.f88784n = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L49:
            if (r14.e() <= 0) goto L51;
            this.f88784n.add(Integer.valueOf(r14.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L49
        L51:
            r14.i(r112);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L52:
            int r114 = (r6 == true ? 1 : 0) & 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r114 == 512) goto L55;
            this.f88784n = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L55:
            this.f88784n.add(Integer.valueOf(r14.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L56:
            int r115 = (r6 == true ? 1 : 0) & 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r115 == 256) goto L59;
            this.f88783m = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L59:
            this.f88783m.add(r14.u(Type.f88925v, r15));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L60:
            this.f88774d |= 1;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88775e = r14.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L61:
            this.f88774d |= 64;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88782l = r14.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L62:
            this.f88774d |= 16;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88779i = r14.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L63:
            int r116 = (r6 == true ? 1 : 0) & 1024;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r116 == 1024) goto L66;
            this.f88786p = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 1024;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L66:
            this.f88786p.add(r14.u(ValueParameter.f89042n, r15));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L68:
            if ((this.f88774d & 32) != 32) goto L70;
            r16 = this.f88781k.y0();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L70:
            Type r117 = (Type) r14.u(Type.f88925v, r15);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88781k = r117;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r16 == null) goto L73;
            r16.B(r117);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88781k = r16.u();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L73:
            this.f88774d |= 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L74:
            int r118 = (r6 == true ? 1 : 0) & 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r118 == 32) goto L77;
            this.f88780j = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L77:
            this.f88780j.add(r14.u(TypeParameter.f89005o, r15));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L79:
            if ((this.f88774d & 8) != 8) goto L81;
            r11 = this.f88778h.y0();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L81:
            Type r119 = (Type) r14.u(Type.f88925v, r15);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88778h = r119;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r11 == null) goto L84;
            r11.B(r119);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88778h = r11.u();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L84:
            this.f88774d |= 8;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L85:
            this.f88774d |= 4;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88777g = r14.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L86:
            this.f88774d |= 2;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88776f = r14.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L8:
            if (n(r14, r4, r15, r10) == true) goto L4;
        L10:
            th = move-exception;
            if (((r6 == true ? 1 : 0) & 32) != 32) goto L96;
            this.f88780j = Collections.unmodifiableList(this.f88780j);
        L96:
            if (((r6 == true ? 1 : 0) & 1024) != 1024) goto L99;
            this.f88786p = Collections.unmodifiableList(this.f88786p);
        L99:
            if (((r6 == true ? 1 : 0) & 256) != 256) goto L102;
            this.f88783m = Collections.unmodifiableList(this.f88783m);
        L102:
            if (((r6 == true ? 1 : 0) & 512) != 512) goto L105;
            this.f88784n = Collections.unmodifiableList(this.f88784n);
        L105:
            if (((r6 == true ? 1 : 0) & 4096) != 4096) goto L140;
            this.f88788r = Collections.unmodifiableList(this.f88788r);
        L140:
            r4.I();     // Catch: IOException -> L137 Throwable -> L109
        L109:
            th = move-exception;
            this.f88773c = r3.k();
            throw th;
        L108:
            this.f88773c = r3.k();
            j();
            throw th;
        L14:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L10
        L12:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L10
        L115:
            if (((r6 == true ? 1 : 0) & 32) != 32) goto L118;
            this.f88780j = Collections.unmodifiableList(this.f88780j);
        L118:
            if (((r6 == true ? 1 : 0) & 1024) != 1024) goto L121;
            this.f88786p = Collections.unmodifiableList(this.f88786p);
        L121:
            if (((r6 == true ? 1 : 0) & 256) != 256) goto L124;
            this.f88783m = Collections.unmodifiableList(this.f88783m);
        L124:
            if (((r6 == true ? 1 : 0) & 512) != 512) goto L127;
            this.f88784n = Collections.unmodifiableList(this.f88784n);
        L127:
            if (((r6 == true ? 1 : 0) & 4096) != 4096) goto L142;
            this.f88788r = Collections.unmodifiableList(this.f88788r);
        L142:
            r4.I();     // Catch: IOException -> L136 Throwable -> L131
        L131:
            th = move-exception;
            this.f88773c = r3.k();
            throw th;
        L130:
            this.f88773c = r3.k();
            j();
        }
    }

    public interface FunctionOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final enum MemberKind extends Enum<MemberKind> implements Internal.EnumLite {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MemberKind f88807b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final MemberKind f88808c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final MemberKind f88809d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final MemberKind f88810e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Internal.EnumLiteMap f88811f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ MemberKind[] f88812g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f88813a;

        static {
            MemberKind r3 = new MemberKind("DECLARATION", 0, 0, 0);
            f88807b = r3;
            MemberKind r4 = new MemberKind("FAKE_OVERRIDE", 1, 1, 1);
            f88808c = r4;
            MemberKind r5 = new MemberKind("DELEGATION", 2, 2, 2);
            f88809d = r5;
            MemberKind r6 = new MemberKind("SYNTHESIZED", 3, 3, 3);
            f88810e = r6;
            f88812g = new MemberKind[]{r3, r4, r5, r6};
            f88811f = new AnonymousClass1();
        }

        private MemberKind(String r3, int r4, int r5, int r6) {
            super(r3, r4);
            this.f88813a = r6;
        }

        public static MemberKind a(int r3) {
            if (r3 == 0) goto L18;
            if (r3 == 1) goto L16;
            if (r3 == 2) goto L14;
            if (r3 == 3) goto L12;
            return null;
        L12:
            return f88810e;
        L14:
            return f88809d;
        L16:
            return f88808c;
        L18:
            return f88807b;
        }

        public static MemberKind valueOf(String r3) {
            return (MemberKind) Enum.valueOf(MemberKind.class, r3);
        }

        public static MemberKind[] values() {
            return (MemberKind[]) f88812g.clone();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f88813a;
        }
    }

    public static final enum Modality extends Enum<Modality> implements Internal.EnumLite {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Modality f88814b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Modality f88815c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Modality f88816d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Modality f88817e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Internal.EnumLiteMap f88818f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ Modality[] f88819g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f88820a;

        static {
            Modality r3 = new Modality("FINAL", 0, 0, 0);
            f88814b = r3;
            Modality r4 = new Modality("OPEN", 1, 1, 1);
            f88815c = r4;
            Modality r5 = new Modality("ABSTRACT", 2, 2, 2);
            f88816d = r5;
            Modality r6 = new Modality("SEALED", 3, 3, 3);
            f88817e = r6;
            f88819g = new Modality[]{r3, r4, r5, r6};
            f88818f = new AnonymousClass1();
        }

        private Modality(String r3, int r4, int r5, int r6) {
            super(r3, r4);
            this.f88820a = r6;
        }

        public static Modality a(int r3) {
            if (r3 == 0) goto L18;
            if (r3 == 1) goto L16;
            if (r3 == 2) goto L14;
            if (r3 == 3) goto L12;
            return null;
        L12:
            return f88817e;
        L14:
            return f88816d;
        L16:
            return f88815c;
        L18:
            return f88814b;
        }

        public static Modality valueOf(String r3) {
            return (Modality) Enum.valueOf(Modality.class, r3);
        }

        public static Modality[] values() {
            return (Modality[]) f88819g.clone();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f88820a;
        }
    }

    public static final class Package extends GeneratedMessageLite.ExtendableMessage<Package> implements PackageOrBuilder {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final Package f88821l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static Parser f88822m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f88823c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88824d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f88825e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f88826f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List f88827g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private TypeTable f88828h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private VersionRequirementTable f88829i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte f88830j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f88831k;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Package, Builder> implements PackageOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88832d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private List f88833e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private List f88834f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private List f88835g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private TypeTable f88836h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private VersionRequirementTable f88837i;

            private Builder() {
                List r3 = Collections.EMPTY_LIST;
                this.f88833e = r3;
                this.f88834f = r3;
                this.f88835g = r3;
                this.f88836h = TypeTable.u();
                this.f88837i = VersionRequirementTable.s();
                A();
            }

            private void A() {
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
                if ((this.f88832d & 1) == 1) goto L6;
                this.f88833e = new ArrayList(this.f88833e);
                this.f88832d |= 1;
                return;
            }

            private void y() {
                if ((this.f88832d & 2) == 2) goto L6;
                this.f88834f = new ArrayList(this.f88834f);
                this.f88832d |= 2;
                return;
            }

            private void z() {
                if ((this.f88832d & 4) == 4) goto L6;
                this.f88835g = new ArrayList(this.f88835g);
                this.f88832d |= 4;
                return;
            }

            public Builder B(Package r3) {
                if (r3 != Package.I()) goto L6;
                return this;
            L6:
                if (Package.y(r3).isEmpty() == true) goto L12;
                if (this.f88833e.isEmpty() == false) goto L10;
                this.f88833e = Package.y(r3);
                this.f88832d &= -2;
                goto L12
            L10:
                x();
                this.f88833e.addAll(Package.y(r3));
            L12:
                if (Package.A(r3).isEmpty() == true) goto L18;
                if (this.f88834f.isEmpty() == false) goto L16;
                this.f88834f = Package.A(r3);
                this.f88832d &= -3;
                goto L18
            L16:
                y();
                this.f88834f.addAll(Package.A(r3));
            L18:
                if (Package.C(r3).isEmpty() == true) goto L24;
                if (this.f88835g.isEmpty() == false) goto L22;
                this.f88835g = Package.C(r3);
                this.f88832d &= -5;
                goto L24
            L22:
                z();
                this.f88835g.addAll(Package.C(r3));
            L24:
                if (r3.V() == false) goto L27;
                D(r3.T());
            L27:
                if (r3.W() == false) goto L29;
                E(r3.U());
            L29:
                r(r3);
                l(i().d(Package.H(r3)));
                return this;
            }

            public Builder C(CodedInputStream r3, ExtensionRegistryLite r4) {
                Package r5 = null;
                Package r6 = (Package) Package.f88822m.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                B(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                Package r7 = (Package) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                B(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder D(TypeTable r4) {
                if ((this.f88832d & 8) == 8) goto L5;
            L7:
                this.f88836h = r4;
            L8:
                this.f88832d |= 8;
                return this;
            L5:
                if (this.f88836h == TypeTable.u()) goto L7;
                this.f88836h = TypeTable.C(this.f88836h).u(r4).o();
                goto L8
            }

            public Builder E(VersionRequirementTable r4) {
                if ((this.f88832d & 16) == 16) goto L5;
            L7:
                this.f88837i = r4;
            L8:
                this.f88832d |= 16;
                return this;
            L5:
                if (this.f88837i == VersionRequirementTable.s()) goto L7;
                this.f88837i = VersionRequirementTable.x(this.f88837i).u(r4).o();
                goto L8
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return C(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return C(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return B((Package) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public Package t() {
                Package r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public Package u() {
                Package r3 = new Package(this, null);
                int r4 = this.f88832d;
                int r5 = 1;
                if ((r4 & 1) != 1) goto L5;
                this.f88833e = Collections.unmodifiableList(this.f88833e);
                this.f88832d &= -2;
            L5:
                Package.z(r3, this.f88833e);
                if ((this.f88832d & 2) != 2) goto L8;
                this.f88834f = Collections.unmodifiableList(this.f88834f);
                this.f88832d &= -3;
            L8:
                Package.B(r3, this.f88834f);
                if ((this.f88832d & 4) != 4) goto L11;
                this.f88835g = Collections.unmodifiableList(this.f88835g);
                this.f88832d &= -5;
            L11:
                Package.D(r3, this.f88835g);
                if ((r4 & 8) == 8) goto L15;
                r5 = 0;
            L15:
                Package.E(r3, this.f88836h);
                if ((r4 & 16) != 16) goto L18;
                r5 = r5 | 2;
            L18:
                Package.F(r3, this.f88837i);
                Package.G(r3, r5);
                return r3;
            }

            public Builder v() {
                return w().B(u());
            }
        }

        static {
            f88822m = new AnonymousClass1();
            Package r3 = new Package(true);
            f88821l = r3;
            r3.X();
        }

        /* synthetic */ Package(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ List A(Package r3) {
            return r3.f88826f;
        }

        static /* synthetic */ List B(Package r3, List r4) {
            r3.f88826f = r4;
            return r4;
        }

        static /* synthetic */ List C(Package r3) {
            return r3.f88827g;
        }

        static /* synthetic */ List D(Package r3, List r4) {
            r3.f88827g = r4;
            return r4;
        }

        static /* synthetic */ TypeTable E(Package r3, TypeTable r4) {
            r3.f88828h = r4;
            return r4;
        }

        static /* synthetic */ VersionRequirementTable F(Package r3, VersionRequirementTable r4) {
            r3.f88829i = r4;
            return r4;
        }

        static /* synthetic */ int G(Package r3, int r4) {
            r3.f88824d = r4;
            return r4;
        }

        static /* synthetic */ ByteString H(Package r3) {
            return r3.f88823c;
        }

        public static Package I() {
            return f88821l;
        }

        private void X() {
            List r3 = Collections.EMPTY_LIST;
            this.f88825e = r3;
            this.f88826f = r3;
            this.f88827g = r3;
            this.f88828h = TypeTable.u();
            this.f88829i = VersionRequirementTable.s();
        }

        public static Builder Y() {
            return Builder.s();
        }

        public static Builder Z(Package r3) {
            return Y().B(r3);
        }

        public static Package b0(InputStream r3, ExtensionRegistryLite r4) {
            return (Package) f88822m.b(r3, r4);
        }

        static /* synthetic */ List y(Package r3) {
            return r3.f88825e;
        }

        static /* synthetic */ List z(Package r3, List r4) {
            r3.f88825e = r4;
            return r4;
        }

        public Package J() {
            return f88821l;
        }

        public Function K(int r3) {
            return (Function) this.f88825e.get(r3);
        }

        public int L() {
            return this.f88825e.size();
        }

        public List M() {
            return this.f88825e;
        }

        public Property N(int r3) {
            return (Property) this.f88826f.get(r3);
        }

        public int O() {
            return this.f88826f.size();
        }

        public List P() {
            return this.f88826f;
        }

        public TypeAlias Q(int r3) {
            return (TypeAlias) this.f88827g.get(r3);
        }

        public int R() {
            return this.f88827g.size();
        }

        public List S() {
            return this.f88827g;
        }

        public TypeTable T() {
            return this.f88828h;
        }

        public VersionRequirementTable U() {
            return this.f88829i;
        }

        public boolean V() {
            if ((this.f88824d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean W() {
            if ((this.f88824d & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public Builder a0() {
            return Y();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r6) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            int r4 = 0;
            int r5 = 0;
        L4:
            if (r5 >= this.f88825e.size()) goto L6;
            r6.d0(3, (MessageLite) this.f88825e.get(r5));
            r5 = r5 + 1;
            goto L4
        L6:
            int r7 = 0;
        L8:
            if (r7 >= this.f88826f.size()) goto L11;
            r6.d0(4, (MessageLite) this.f88826f.get(r7));
            r7 = r7 + 1;
        L11:
            if (r4 >= this.f88827g.size()) goto L14;
            r6.d0(5, (MessageLite) this.f88827g.get(r4));
            r4 = r4 + 1;
            goto L11
        L14:
            if ((this.f88824d & 1) != 1) goto L17;
            r6.d0(30, this.f88828h);
        L17:
            if ((this.f88824d & 2) != 2) goto L19;
            r6.d0(32, this.f88829i);
        L19:
            r3.a(200, r6);
            r6.i0(this.f88823c);
        }

        public Builder c0() {
            return Z(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return J();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88822m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88831k;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            int r5 = 0;
            int r6 = 0;
        L7:
            if (r5 >= this.f88825e.size()) goto L9;
            r6 = r6 + CodedOutputStream.s(3, (MessageLite) this.f88825e.get(r5));
            r5 = r5 + 1;
            goto L7
        L9:
            int r7 = 0;
        L11:
            if (r7 >= this.f88826f.size()) goto L14;
            r6 = r6 + CodedOutputStream.s(4, (MessageLite) this.f88826f.get(r7));
            r7 = r7 + 1;
        L14:
            if (r4 >= this.f88827g.size()) goto L17;
            r6 = r6 + CodedOutputStream.s(5, (MessageLite) this.f88827g.get(r4));
            r4 = r4 + 1;
            goto L14
        L17:
            if ((this.f88824d & 1) != 1) goto L20;
            r6 = r6 + CodedOutputStream.s(30, this.f88828h);
        L20:
            if ((this.f88824d & 2) != 2) goto L22;
            r6 = r6 + CodedOutputStream.s(32, this.f88829i);
        L22:
            int r8 = (r6 + r()) + this.f88823c.size();
            this.f88831k = r8;
            return r8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88830j;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L8;
            return false;
        L8:
            int r4 = 0;
        L10:
            if (r4 >= L()) goto L16;
            if (K(r4).isInitialized() == false) goto L13;
            r4 = r4 + 1;
            goto L10
        L13:
            this.f88830j = 0;
            return false;
        L16:
            int r5 = 0;
        L18:
            if (r5 >= O()) goto L24;
            if (N(r5).isInitialized() == false) goto L21;
            r5 = r5 + 1;
            goto L18
        L21:
            this.f88830j = 0;
            return false;
        L24:
            int r6 = 0;
        L26:
            if (r6 >= R()) goto L33;
            if (Q(r6).isInitialized() == false) goto L29;
            r6 = r6 + 1;
            goto L26
        L29:
            this.f88830j = 0;
            return false;
        L33:
            if (V() == false) goto L39;
            if (T().isInitialized() == true) goto L39;
            this.f88830j = 0;
            return false;
        L39:
            if (q() == true) goto L42;
            this.f88830j = 0;
            return false;
        L42:
            this.f88830j = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return a0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return c0();
        }

        /* synthetic */ Package(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Package(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f88830j = -1;
            this.f88831k = -1;
            this.f88823c = r3.i();
        }

        private Package(boolean r3) {
            this.f88830j = -1;
            this.f88831k = -1;
            this.f88823c = ByteString.f89396a;
        }

        private Package(CodedInputStream r11, ExtensionRegistryLite r12) {
            this.f88830j = -1;
            this.f88831k = -1;
            X();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            int r6 = 0;
        L4:
            if (r5 == true) goto L74;
            int r7 = r11.K();     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            if (r7 == 0) goto L19;
            if (r7 != 26) goto L10;
            int r8 = (r6 == true ? 1 : 0) & 1;     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            r6 = r6;
            if (r8 == 1) goto L51;
            this.f88825e = new ArrayList();     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            r6 = (r6 == true ? 1 : 0) | 1;     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
        L51:
            this.f88825e.add(r11.u(Function.f88772w, r12));     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            goto L4
        L10:
            if (r7 != 34) goto L12;
            int r9 = (r6 == true ? 1 : 0) & 2;     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            r6 = r6;
            if (r9 == 2) goto L47;
            this.f88826f = new ArrayList();     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            r6 = (r6 == true ? 1 : 0) | 2;     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
        L47:
            this.f88826f.add(r11.u(Property.f88854w, r12));     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            goto L4
        L12:
            if (r7 != 42) goto L13;
            int r10 = (r6 == true ? 1 : 0) & 4;     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            r6 = r6;
            if (r10 == 4) goto L43;
            this.f88827g = new ArrayList();     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            r6 = (r6 == true ? 1 : 0) | 4;     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
        L43:
            this.f88827g.add(r11.u(TypeAlias.f88980q, r12));     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            goto L4
        L13:
            VersionRequirementTable.Builder r13 = null;
            TypeTable.Builder r14 = null;
            if (r7 != 242) goto L16;
            if ((this.f88824d & 1) != 1) goto L36;
            r14 = this.f88828h.E();     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
        L36:
            TypeTable r15 = (TypeTable) r11.u(TypeTable.f89031i, r12);     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            this.f88828h = r15;     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            if (r14 == null) goto L39;
            r14.u(r15);     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            this.f88828h = r14.o();     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
        L39:
            this.f88824d |= 1;     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            goto L4
        L16:
            if (r7 != 258) goto L18;
            if ((this.f88824d & 2) != 2) goto L29;
            r13 = this.f88829i.z();     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
        L29:
            VersionRequirementTable r16 = (VersionRequirementTable) r11.u(VersionRequirementTable.f89092g, r12);     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            this.f88829i = r16;     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            if (r13 == null) goto L32;
            r13.u(r16);     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            this.f88829i = r13.o();     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
        L32:
            this.f88824d |= 2;     // Catch: Throwable -> L20 IOException -> L22 InvalidProtocolBufferException -> L24
            goto L4
        L18:
            if (n(r11, r4, r12, r7) == true) goto L4;
        L19:
            r5 = true;
            goto L4
        L20:
            th = move-exception;
            if (((r6 == true ? 1 : 0) & 1) != 1) goto L61;
            this.f88825e = Collections.unmodifiableList(this.f88825e);
        L61:
            if (((r6 == true ? 1 : 0) & 2) != 2) goto L64;
            this.f88826f = Collections.unmodifiableList(this.f88826f);
        L64:
            if (((r6 == true ? 1 : 0) & 4) != 4) goto L92;
            this.f88827g = Collections.unmodifiableList(this.f88827g);
        L92:
            r4.I();     // Catch: IOException -> L90 Throwable -> L68
        L68:
            th = move-exception;
            this.f88823c = r3.k();
            throw th;
        L67:
            this.f88823c = r3.k();
            j();
            throw th;
        L24:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L20
        L22:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L20
        L74:
            if (((r6 == true ? 1 : 0) & 1) != 1) goto L77;
            this.f88825e = Collections.unmodifiableList(this.f88825e);
        L77:
            if (((r6 == true ? 1 : 0) & 2) != 2) goto L80;
            this.f88826f = Collections.unmodifiableList(this.f88826f);
        L80:
            if (((r6 == true ? 1 : 0) & 4) != 4) goto L95;
            this.f88827g = Collections.unmodifiableList(this.f88827g);
        L95:
            r4.I();     // Catch: IOException -> L89 Throwable -> L84
        L84:
            th = move-exception;
            this.f88823c = r3.k();
            throw th;
        L83:
            this.f88823c = r3.k();
            j();
        }
    }

    public static final class PackageFragment extends GeneratedMessageLite.ExtendableMessage<PackageFragment> implements PackageFragmentOrBuilder {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final PackageFragment f88838k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static Parser f88839l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f88840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88841d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private StringTable f88842e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private QualifiedNameTable f88843f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Package f88844g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List f88845h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte f88846i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f88847j;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<PackageFragment, Builder> implements PackageFragmentOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88848d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private StringTable f88849e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private QualifiedNameTable f88850f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Package f88851g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private List f88852h;

            private Builder() {
                this.f88849e = StringTable.s();
                this.f88850f = QualifiedNameTable.s();
                this.f88851g = Package.I();
                this.f88852h = Collections.EMPTY_LIST;
                y();
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
                if ((this.f88848d & 8) == 8) goto L6;
                this.f88852h = new ArrayList(this.f88852h);
                this.f88848d |= 8;
                return;
            }

            private void y() {
            }

            public Builder A(CodedInputStream r3, ExtensionRegistryLite r4) {
                PackageFragment r5 = null;
                PackageFragment r6 = (PackageFragment) PackageFragment.f88839l.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                z(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                PackageFragment r7 = (PackageFragment) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                z(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder B(Package r4) {
                if ((this.f88848d & 4) == 4) goto L5;
            L7:
                this.f88851g = r4;
            L8:
                this.f88848d |= 4;
                return this;
            L5:
                if (this.f88851g == Package.I()) goto L7;
                this.f88851g = Package.Z(this.f88851g).B(r4).u();
                goto L8
            }

            public Builder C(QualifiedNameTable r4) {
                if ((this.f88848d & 2) == 2) goto L5;
            L7:
                this.f88850f = r4;
            L8:
                this.f88848d |= 2;
                return this;
            L5:
                if (this.f88850f == QualifiedNameTable.s()) goto L7;
                this.f88850f = QualifiedNameTable.x(this.f88850f).u(r4).o();
                goto L8
            }

            public Builder D(StringTable r4) {
                if ((this.f88848d & 1) == 1) goto L5;
            L7:
                this.f88849e = r4;
            L8:
                this.f88848d |= 1;
                return this;
            L5:
                if (this.f88849e == StringTable.s()) goto L7;
                this.f88849e = StringTable.x(this.f88849e).u(r4).o();
                goto L8
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return A(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return A(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return z((PackageFragment) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public PackageFragment t() {
                PackageFragment r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public PackageFragment u() {
                PackageFragment r3 = new PackageFragment(this, null);
                int r4 = this.f88848d;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                PackageFragment.y(r3, this.f88849e);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                PackageFragment.z(r3, this.f88850f);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 4;
            L12:
                PackageFragment.A(r3, this.f88851g);
                if ((this.f88848d & 8) != 8) goto L15;
                this.f88852h = Collections.unmodifiableList(this.f88852h);
                this.f88848d &= -9;
            L15:
                PackageFragment.C(r3, this.f88852h);
                PackageFragment.D(r3, r5);
                return r3;
            }

            public Builder v() {
                return w().z(u());
            }

            public Builder z(PackageFragment r3) {
                if (r3 != PackageFragment.I()) goto L6;
                return this;
            L6:
                if (r3.P() == false) goto L9;
                D(r3.M());
            L9:
                if (r3.O() == false) goto L12;
                C(r3.L());
            L12:
                if (r3.N() == false) goto L15;
                B(r3.K());
            L15:
                if (PackageFragment.B(r3).isEmpty() == false) goto L17;
            L20:
                r(r3);
                l(i().d(PackageFragment.E(r3)));
                return this;
            L17:
                if (this.f88852h.isEmpty() == false) goto L19;
                this.f88852h = PackageFragment.B(r3);
                this.f88848d &= -9;
                goto L20
            L19:
                x();
                this.f88852h.addAll(PackageFragment.B(r3));
                goto L20
            }
        }

        static {
            f88839l = new AnonymousClass1();
            PackageFragment r3 = new PackageFragment(true);
            f88838k = r3;
            r3.Q();
        }

        /* synthetic */ PackageFragment(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ Package A(PackageFragment r3, Package r4) {
            r3.f88844g = r4;
            return r4;
        }

        static /* synthetic */ List B(PackageFragment r3) {
            return r3.f88845h;
        }

        static /* synthetic */ List C(PackageFragment r3, List r4) {
            r3.f88845h = r4;
            return r4;
        }

        static /* synthetic */ int D(PackageFragment r3, int r4) {
            r3.f88841d = r4;
            return r4;
        }

        static /* synthetic */ ByteString E(PackageFragment r3) {
            return r3.f88840c;
        }

        public static PackageFragment I() {
            return f88838k;
        }

        private void Q() {
            this.f88842e = StringTable.s();
            this.f88843f = QualifiedNameTable.s();
            this.f88844g = Package.I();
            this.f88845h = Collections.EMPTY_LIST;
        }

        public static Builder R() {
            return Builder.s();
        }

        public static Builder S(PackageFragment r3) {
            return R().z(r3);
        }

        public static PackageFragment U(InputStream r3, ExtensionRegistryLite r4) {
            return (PackageFragment) f88839l.b(r3, r4);
        }

        static /* synthetic */ StringTable y(PackageFragment r3, StringTable r4) {
            r3.f88842e = r4;
            return r4;
        }

        static /* synthetic */ QualifiedNameTable z(PackageFragment r3, QualifiedNameTable r4) {
            r3.f88843f = r4;
            return r4;
        }

        public Class F(int r3) {
            return (Class) this.f88845h.get(r3);
        }

        public int G() {
            return this.f88845h.size();
        }

        public List H() {
            return this.f88845h;
        }

        public PackageFragment J() {
            return f88838k;
        }

        public Package K() {
            return this.f88844g;
        }

        public QualifiedNameTable L() {
            return this.f88843f;
        }

        public StringTable M() {
            return this.f88842e;
        }

        public boolean N() {
            if ((this.f88841d & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean O() {
            if ((this.f88841d & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean P() {
            if ((this.f88841d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public Builder T() {
            return R();
        }

        public Builder V() {
            return S(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r5) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            if ((this.f88841d & 1) != 1) goto L6;
            r5.d0(1, this.f88842e);
        L6:
            if ((this.f88841d & 2) != 2) goto L9;
            r5.d0(2, this.f88843f);
        L9:
            if ((this.f88841d & 4) != 4) goto L11;
            r5.d0(3, this.f88844g);
        L11:
            int r4 = 0;
        L13:
            if (r4 >= this.f88845h.size()) goto L15;
            r5.d0(4, (MessageLite) this.f88845h.get(r4));
            r4 = r4 + 1;
            goto L13
        L15:
            r3.a(200, r5);
            r5.i0(this.f88840c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return J();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88839l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88847j;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f88841d & 1) != 1) goto L8;
            int r5 = CodedOutputStream.s(1, this.f88842e);
        L10:
            if ((this.f88841d & 2) != 2) goto L13;
            r5 = r5 + CodedOutputStream.s(2, this.f88843f);
        L13:
            if ((this.f88841d & 4) != 4) goto L16;
            r5 = r5 + CodedOutputStream.s(3, this.f88844g);
        L16:
            if (r4 >= this.f88845h.size()) goto L18;
            r5 = r5 + CodedOutputStream.s(4, (MessageLite) this.f88845h.get(r4));
            r4 = r4 + 1;
            goto L16
        L18:
            int r6 = (r5 + r()) + this.f88840c.size();
            this.f88847j = r6;
            return r6;
        L8:
            r5 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88846i;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L9;
            return false;
        L9:
            if (O() == false) goto L15;
            if (L().isInitialized() == true) goto L15;
            this.f88846i = 0;
            return false;
        L15:
            if (N() == true) goto L17;
        L20:
            int r4 = 0;
        L22:
            if (r4 >= G()) goto L29;
            if (F(r4).isInitialized() == false) goto L25;
            r4 = r4 + 1;
            goto L22
        L25:
            this.f88846i = 0;
            return false;
        L29:
            if (q() == true) goto L32;
            this.f88846i = 0;
            return false;
        L32:
            this.f88846i = 1;
            return true;
        L17:
            if (K().isInitialized() == true) goto L20;
            this.f88846i = 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return T();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return V();
        }

        /* synthetic */ PackageFragment(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private PackageFragment(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f88846i = -1;
            this.f88847j = -1;
            this.f88840c = r3.i();
        }

        private PackageFragment(boolean r3) {
            this.f88846i = -1;
            this.f88847j = -1;
            this.f88840c = ByteString.f89396a;
        }

        private PackageFragment(CodedInputStream r10, ExtensionRegistryLite r11) {
            this.f88846i = -1;
            this.f88847j = -1;
            Q();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            char r6 = 0;
        L4:
            if (r5 == true) goto L65;
            int r7 = r10.K();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            if (r7 == 0) goto L17;
            Package.Builder r8 = null;
            StringTable.Builder r9 = null;
            QualifiedNameTable.Builder r12 = null;
            if (r7 != 10) goto L10;
            if ((this.f88841d & 1) != 1) goto L45;
            r9 = this.f88842e.z();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L45:
            StringTable r13 = (StringTable) r10.u(StringTable.f88917g, r11);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88842e = r13;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            if (r9 == null) goto L48;
            r9.u(r13);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88842e = r9.o();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L48:
            this.f88841d |= 1;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L10:
            if (r7 != 18) goto L12;
            if ((this.f88841d & 2) != 2) goto L38;
            r12 = this.f88843f.z();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L38:
            QualifiedNameTable r14 = (QualifiedNameTable) r10.u(QualifiedNameTable.f88890g, r11);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88843f = r14;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            if (r12 == null) goto L41;
            r12.u(r14);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88843f = r12.o();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L41:
            this.f88841d |= 2;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L12:
            if (r7 != 26) goto L14;
            if ((this.f88841d & 4) != 4) goto L31;
            r8 = this.f88844g.c0();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L31:
            Package r15 = (Package) r10.u(Package.f88822m, r11);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88844g = r15;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            if (r8 == null) goto L34;
            r8.B(r15);     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            this.f88844g = r8.u();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
        L34:
            this.f88841d |= 4;     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L14:
            if (r7 != 34) goto L16;
            int r16 = (r6 == true ? 1 : 0) & '\b';     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            r6 = r6;
            if (r16 == 8) goto L27;
            this.f88845h = new ArrayList();     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            r6 = '\b';
        L27:
            this.f88845h.add(r10.u(Class.L, r11));     // Catch: Throwable -> L18 IOException -> L20 InvalidProtocolBufferException -> L22
            goto L4
        L16:
            if (n(r10, r4, r11, r7) == true) goto L4;
        L17:
            r5 = true;
            goto L4
        L18:
            th = move-exception;
            if (((r6 == true ? 1 : 0) & '\b') != 8) goto L80;
            this.f88845h = Collections.unmodifiableList(this.f88845h);
        L80:
            r4.I();     // Catch: IOException -> L75 Throwable -> L59
        L59:
            th = move-exception;
            this.f88840c = r3.k();
            throw th;
        L58:
            this.f88840c = r3.k();
            j();
            throw th;
        L22:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L18
        L20:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L18
        L65:
            if (((r6 == true ? 1 : 0) & '\b') != 8) goto L77;
            this.f88845h = Collections.unmodifiableList(this.f88845h);
        L77:
            r4.I();     // Catch: IOException -> L74 Throwable -> L69
        L69:
            th = move-exception;
            this.f88840c = r3.k();
            throw th;
        L68:
            this.f88840c = r3.k();
            j();
        }
    }

    public interface PackageFragmentOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface PackageOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final class Property extends GeneratedMessageLite.ExtendableMessage<Property> implements PropertyOrBuilder {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final Property f88853v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static Parser f88854w;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f88855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88856d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88857e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f88858f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f88859g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Type f88860h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f88861i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f88862j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Type f88863k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f88864l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List f88865m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private List f88866n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f88867o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private ValueParameter f88868p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f88869q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f88870r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f88871s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private byte f88872t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f88873u;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Property, Builder> implements PropertyOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88874d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f88875e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f88876f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f88877g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private Type f88878h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f88879i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private List f88880j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private Type f88881k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f88882l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private List f88883m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private List f88884n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private ValueParameter f88885o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f88886p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f88887q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private List f88888r;

            private Builder() {
                this.f88875e = 518;
                this.f88876f = 2054;
                this.f88878h = Type.V();
                List r3 = Collections.EMPTY_LIST;
                this.f88880j = r3;
                this.f88881k = Type.V();
                this.f88883m = r3;
                this.f88884n = r3;
                this.f88885o = ValueParameter.G();
                this.f88888r = r3;
                B();
            }

            private void A() {
                if ((this.f88874d & 8192) == 8192) goto L6;
                this.f88888r = new ArrayList(this.f88888r);
                this.f88874d |= 8192;
                return;
            }

            private void B() {
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
                if ((this.f88874d & 512) == 512) goto L6;
                this.f88884n = new ArrayList(this.f88884n);
                this.f88874d |= 512;
                return;
            }

            private void y() {
                if ((this.f88874d & 256) == 256) goto L6;
                this.f88883m = new ArrayList(this.f88883m);
                this.f88874d |= 256;
                return;
            }

            private void z() {
                if ((this.f88874d & 32) == 32) goto L6;
                this.f88880j = new ArrayList(this.f88880j);
                this.f88874d |= 32;
                return;
            }

            public Builder C(Property r3) {
                if (r3 != Property.W()) goto L6;
                return this;
            L6:
                if (r3.m0() == false) goto L9;
                J(r3.Y());
            L9:
                if (r3.p0() == false) goto L12;
                M(r3.b0());
            L12:
                if (r3.o0() == false) goto L15;
                L(r3.a0());
            L15:
                if (r3.s0() == false) goto L18;
                F(r3.e0());
            L18:
                if (r3.t0() == false) goto L21;
                O(r3.f0());
            L21:
                if (Property.D(r3).isEmpty() == true) goto L27;
                if (this.f88880j.isEmpty() == false) goto L25;
                this.f88880j = Property.D(r3);
                this.f88874d &= -33;
                goto L27
            L25:
                z();
                this.f88880j.addAll(Property.D(r3));
            L27:
                if (r3.q0() == false) goto L30;
                E(r3.c0());
            L30:
                if (r3.r0() == false) goto L33;
                N(r3.d0());
            L33:
                if (Property.H(r3).isEmpty() == true) goto L39;
                if (this.f88883m.isEmpty() == false) goto L37;
                this.f88883m = Property.H(r3);
                this.f88874d &= -257;
                goto L39
            L37:
                y();
                this.f88883m.addAll(Property.H(r3));
            L39:
                if (Property.J(r3).isEmpty() == true) goto L45;
                if (this.f88884n.isEmpty() == false) goto L43;
                this.f88884n = Property.J(r3);
                this.f88874d &= -513;
                goto L45
            L43:
                x();
                this.f88884n.addAll(Property.J(r3));
            L45:
                if (r3.v0() == false) goto L48;
                G(r3.h0());
            L48:
                if (r3.n0() == false) goto L51;
                K(r3.Z());
            L51:
                if (r3.u0() == false) goto L54;
                P(r3.g0());
            L54:
                if (Property.O(r3).isEmpty() == false) goto L56;
            L59:
                r(r3);
                l(i().d(Property.R(r3)));
                return this;
            L56:
                if (this.f88888r.isEmpty() == false) goto L58;
                this.f88888r = Property.O(r3);
                this.f88874d &= -8193;
                goto L59
            L58:
                A();
                this.f88888r.addAll(Property.O(r3));
                goto L59
            }

            public Builder D(CodedInputStream r3, ExtensionRegistryLite r4) {
                Property r5 = null;
                Property r6 = (Property) Property.f88854w.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                C(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                Property r7 = (Property) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                C(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder E(Type r4) {
                if ((this.f88874d & 64) == 64) goto L5;
            L7:
                this.f88881k = r4;
            L8:
                this.f88874d |= 64;
                return this;
            L5:
                if (this.f88881k == Type.V()) goto L7;
                this.f88881k = Type.w0(this.f88881k).B(r4).u();
                goto L8
            }

            public Builder F(Type r4) {
                if ((this.f88874d & 8) == 8) goto L5;
            L7:
                this.f88878h = r4;
            L8:
                this.f88874d |= 8;
                return this;
            L5:
                if (this.f88878h == Type.V()) goto L7;
                this.f88878h = Type.w0(this.f88878h).B(r4).u();
                goto L8
            }

            public Builder G(ValueParameter r4) {
                if ((this.f88874d & 1024) == 1024) goto L5;
            L7:
                this.f88885o = r4;
            L8:
                this.f88874d |= 1024;
                return this;
            L5:
                if (this.f88885o == ValueParameter.G()) goto L7;
                this.f88885o = ValueParameter.W(this.f88885o).y(r4).u();
                goto L8
            }

            public Builder J(int r3) {
                this.f88874d |= 1;
                this.f88875e = r3;
                return this;
            }

            public Builder K(int r3) {
                this.f88874d |= 2048;
                this.f88886p = r3;
                return this;
            }

            public Builder L(int r3) {
                this.f88874d |= 4;
                this.f88877g = r3;
                return this;
            }

            public Builder M(int r3) {
                this.f88874d |= 2;
                this.f88876f = r3;
                return this;
            }

            public Builder N(int r3) {
                this.f88874d |= 128;
                this.f88882l = r3;
                return this;
            }

            public Builder O(int r3) {
                this.f88874d |= 16;
                this.f88879i = r3;
                return this;
            }

            public Builder P(int r3) {
                this.f88874d |= 4096;
                this.f88887q = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return D(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return D(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return C((Property) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public Property t() {
                Property r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public Property u() {
                Property r3 = new Property(this, null);
                int r4 = this.f88874d;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                Property.y(r3, this.f88875e);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                Property.z(r3, this.f88876f);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 4;
            L12:
                Property.A(r3, this.f88877g);
                if ((r4 & 8) != 8) goto L15;
                r5 = r5 | 8;
            L15:
                Property.B(r3, this.f88878h);
                if ((r4 & 16) != 16) goto L18;
                r5 = r5 | 16;
            L18:
                Property.C(r3, this.f88879i);
                if ((this.f88874d & 32) != 32) goto L21;
                this.f88880j = Collections.unmodifiableList(this.f88880j);
                this.f88874d &= -33;
            L21:
                Property.E(r3, this.f88880j);
                if ((r4 & 64) != 64) goto L24;
                r5 = r5 | 32;
            L24:
                Property.F(r3, this.f88881k);
                if ((r4 & 128) != 128) goto L27;
                r5 = r5 | 64;
            L27:
                Property.G(r3, this.f88882l);
                if ((this.f88874d & 256) != 256) goto L30;
                this.f88883m = Collections.unmodifiableList(this.f88883m);
                this.f88874d &= -257;
            L30:
                Property.I(r3, this.f88883m);
                if ((this.f88874d & 512) != 512) goto L33;
                this.f88884n = Collections.unmodifiableList(this.f88884n);
                this.f88874d &= -513;
            L33:
                Property.K(r3, this.f88884n);
                if ((r4 & 1024) != 1024) goto L36;
                r5 = r5 | 128;
            L36:
                Property.L(r3, this.f88885o);
                if ((r4 & 2048) != 2048) goto L39;
                r5 = r5 | 256;
            L39:
                Property.M(r3, this.f88886p);
                if ((r4 & 4096) != 4096) goto L42;
                r5 = r5 | 512;
            L42:
                Property.N(r3, this.f88887q);
                if ((this.f88874d & 8192) != 8192) goto L45;
                this.f88888r = Collections.unmodifiableList(this.f88888r);
                this.f88874d &= -8193;
            L45:
                Property.P(r3, this.f88888r);
                Property.Q(r3, r5);
                return r3;
            }

            public Builder v() {
                return w().C(u());
            }
        }

        static {
            f88854w = new AnonymousClass1();
            Property r3 = new Property(true);
            f88853v = r3;
            r3.w0();
        }

        /* synthetic */ Property(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ int A(Property r3, int r4) {
            r3.f88859g = r4;
            return r4;
        }

        static /* synthetic */ Type B(Property r3, Type r4) {
            r3.f88860h = r4;
            return r4;
        }

        static /* synthetic */ int C(Property r3, int r4) {
            r3.f88861i = r4;
            return r4;
        }

        static /* synthetic */ List D(Property r3) {
            return r3.f88862j;
        }

        static /* synthetic */ List E(Property r3, List r4) {
            r3.f88862j = r4;
            return r4;
        }

        static /* synthetic */ Type F(Property r3, Type r4) {
            r3.f88863k = r4;
            return r4;
        }

        static /* synthetic */ int G(Property r3, int r4) {
            r3.f88864l = r4;
            return r4;
        }

        static /* synthetic */ List H(Property r3) {
            return r3.f88865m;
        }

        static /* synthetic */ List I(Property r3, List r4) {
            r3.f88865m = r4;
            return r4;
        }

        static /* synthetic */ List J(Property r3) {
            return r3.f88866n;
        }

        static /* synthetic */ List K(Property r3, List r4) {
            r3.f88866n = r4;
            return r4;
        }

        static /* synthetic */ ValueParameter L(Property r3, ValueParameter r4) {
            r3.f88868p = r4;
            return r4;
        }

        static /* synthetic */ int M(Property r3, int r4) {
            r3.f88869q = r4;
            return r4;
        }

        static /* synthetic */ int N(Property r3, int r4) {
            r3.f88870r = r4;
            return r4;
        }

        static /* synthetic */ List O(Property r3) {
            return r3.f88871s;
        }

        static /* synthetic */ List P(Property r3, List r4) {
            r3.f88871s = r4;
            return r4;
        }

        static /* synthetic */ int Q(Property r3, int r4) {
            r3.f88856d = r4;
            return r4;
        }

        static /* synthetic */ ByteString R(Property r3) {
            return r3.f88855c;
        }

        public static Property W() {
            return f88853v;
        }

        private void w0() {
            this.f88857e = 518;
            this.f88858f = 2054;
            this.f88859g = 0;
            this.f88860h = Type.V();
            this.f88861i = 0;
            List r3 = Collections.EMPTY_LIST;
            this.f88862j = r3;
            this.f88863k = Type.V();
            this.f88864l = 0;
            this.f88865m = r3;
            this.f88866n = r3;
            this.f88868p = ValueParameter.G();
            this.f88869q = 0;
            this.f88870r = 0;
            this.f88871s = r3;
        }

        public static Builder x0() {
            return Builder.s();
        }

        static /* synthetic */ int y(Property r3, int r4) {
            r3.f88857e = r4;
            return r4;
        }

        public static Builder y0(Property r3) {
            return x0().C(r3);
        }

        static /* synthetic */ int z(Property r3, int r4) {
            r3.f88858f = r4;
            return r4;
        }

        public Builder A0() {
            return y0(this);
        }

        public Type S(int r3) {
            return (Type) this.f88865m.get(r3);
        }

        public int T() {
            return this.f88865m.size();
        }

        public List U() {
            return this.f88866n;
        }

        public List V() {
            return this.f88865m;
        }

        public Property X() {
            return f88853v;
        }

        public int Y() {
            return this.f88857e;
        }

        public int Z() {
            return this.f88869q;
        }

        public int a0() {
            return this.f88859g;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r8) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            if ((this.f88856d & 2) != 2) goto L6;
            r8.a0(1, this.f88858f);
        L6:
            if ((this.f88856d & 4) != 4) goto L9;
            r8.a0(2, this.f88859g);
        L9:
            if ((this.f88856d & 8) != 8) goto L11;
            r8.d0(3, this.f88860h);
        L11:
            int r4 = 0;
            int r5 = 0;
        L13:
            if (r5 >= this.f88862j.size()) goto L16;
            r8.d0(4, (MessageLite) this.f88862j.get(r5));
            r5 = r5 + 1;
            goto L13
        L16:
            if ((this.f88856d & 32) != 32) goto L19;
            r8.d0(5, this.f88863k);
        L19:
            if ((this.f88856d & 128) != 128) goto L22;
            r8.d0(6, this.f88868p);
        L22:
            if ((this.f88856d & 256) != 256) goto L25;
            r8.a0(7, this.f88869q);
        L25:
            if ((this.f88856d & 512) != 512) goto L28;
            r8.a0(8, this.f88870r);
        L28:
            if ((this.f88856d & 16) != 16) goto L31;
            r8.a0(9, this.f88861i);
        L31:
            if ((this.f88856d & 64) != 64) goto L34;
            r8.a0(10, this.f88864l);
        L34:
            if ((this.f88856d & 1) != 1) goto L36;
            r8.a0(11, this.f88857e);
        L36:
            int r6 = 0;
        L38:
            if (r6 >= this.f88865m.size()) goto L41;
            r8.d0(12, (MessageLite) this.f88865m.get(r6));
            r6 = r6 + 1;
            goto L38
        L41:
            if (U().size() <= 0) goto L43;
            r8.o0(106);
            r8.o0(this.f88867o);
        L43:
            int r7 = 0;
        L45:
            if (r7 >= this.f88866n.size()) goto L48;
            r8.b0(((Integer) this.f88866n.get(r7)).intValue());
            r7 = r7 + 1;
        L48:
            if (r4 >= this.f88871s.size()) goto L50;
            r8.a0(31, ((Integer) this.f88871s.get(r4)).intValue());
            r4 = r4 + 1;
            goto L48
        L50:
            r3.a(19000, r8);
            r8.i0(this.f88855c);
        }

        public int b0() {
            return this.f88858f;
        }

        public Type c0() {
            return this.f88863k;
        }

        public int d0() {
            return this.f88864l;
        }

        public Type e0() {
            return this.f88860h;
        }

        public int f0() {
            return this.f88861i;
        }

        public int g0() {
            return this.f88870r;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return X();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88854w;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88873u;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f88856d & 2) != 2) goto L8;
            int r5 = CodedOutputStream.o(1, this.f88858f);
        L10:
            if ((this.f88856d & 4) != 4) goto L13;
            r5 = r5 + CodedOutputStream.o(2, this.f88859g);
        L13:
            if ((this.f88856d & 8) != 8) goto L15;
            r5 = r5 + CodedOutputStream.s(3, this.f88860h);
        L15:
            int r6 = 0;
        L17:
            if (r6 >= this.f88862j.size()) goto L20;
            r5 = r5 + CodedOutputStream.s(4, (MessageLite) this.f88862j.get(r6));
            r6 = r6 + 1;
            goto L17
        L20:
            if ((this.f88856d & 32) != 32) goto L23;
            r5 = r5 + CodedOutputStream.s(5, this.f88863k);
        L23:
            if ((this.f88856d & 128) != 128) goto L26;
            r5 = r5 + CodedOutputStream.s(6, this.f88868p);
        L26:
            if ((this.f88856d & 256) != 256) goto L29;
            r5 = r5 + CodedOutputStream.o(7, this.f88869q);
        L29:
            if ((this.f88856d & 512) != 512) goto L32;
            r5 = r5 + CodedOutputStream.o(8, this.f88870r);
        L32:
            if ((this.f88856d & 16) != 16) goto L35;
            r5 = r5 + CodedOutputStream.o(9, this.f88861i);
        L35:
            if ((this.f88856d & 64) != 64) goto L38;
            r5 = r5 + CodedOutputStream.o(10, this.f88864l);
        L38:
            if ((this.f88856d & 1) != 1) goto L40;
            r5 = r5 + CodedOutputStream.o(11, this.f88857e);
        L40:
            int r7 = 0;
        L42:
            if (r7 >= this.f88865m.size()) goto L44;
            r5 = r5 + CodedOutputStream.s(12, (MessageLite) this.f88865m.get(r7));
            r7 = r7 + 1;
            goto L42
        L44:
            int r8 = 0;
            int r9 = 0;
        L46:
            if (r8 >= this.f88866n.size()) goto L48;
            r9 = r9 + CodedOutputStream.p(((Integer) this.f88866n.get(r8)).intValue());
            r8 = r8 + 1;
            goto L46
        L48:
            int r10 = r5 + r9;
            if (U().isEmpty() == true) goto L51;
            r10 = (r10 + 1) + CodedOutputStream.p(r9);
        L51:
            this.f88867o = r9;
            int r11 = 0;
        L53:
            if (r4 >= this.f88871s.size()) goto L55;
            r11 = r11 + CodedOutputStream.p(((Integer) this.f88871s.get(r4)).intValue());
            r4 = r4 + 1;
            goto L53
        L55:
            int r12 = (((r10 + r11) + (l0().size() * 2)) + r()) + this.f88855c.size();
            this.f88873u = r12;
            return r12;
        L8:
            r5 = 0;
            goto L10
        }

        public ValueParameter h0() {
            return this.f88868p;
        }

        public TypeParameter i0(int r3) {
            return (TypeParameter) this.f88862j.get(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88872t;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L9;
            return false;
        L9:
            if (o0() == true) goto L13;
            this.f88872t = 0;
            return false;
        L13:
            if (s0() == true) goto L15;
        L18:
            int r4 = 0;
        L20:
            if (r4 >= j0()) goto L27;
            if (i0(r4).isInitialized() == false) goto L23;
            r4 = r4 + 1;
            goto L20
        L23:
            this.f88872t = 0;
            return false;
        L27:
            if (q0() == true) goto L29;
        L32:
            int r5 = 0;
        L34:
            if (r5 >= T()) goto L41;
            if (S(r5).isInitialized() == false) goto L37;
            r5 = r5 + 1;
            goto L34
        L37:
            this.f88872t = 0;
            return false;
        L41:
            if (v0() == false) goto L47;
            if (h0().isInitialized() == true) goto L47;
            this.f88872t = 0;
            return false;
        L47:
            if (q() == true) goto L50;
            this.f88872t = 0;
            return false;
        L50:
            this.f88872t = 1;
            return true;
        L29:
            if (c0().isInitialized() == true) goto L32;
            this.f88872t = 0;
            return false;
        L15:
            if (e0().isInitialized() == true) goto L18;
            this.f88872t = 0;
            return false;
        }

        public int j0() {
            return this.f88862j.size();
        }

        public List k0() {
            return this.f88862j;
        }

        public List l0() {
            return this.f88871s;
        }

        public boolean m0() {
            if ((this.f88856d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean n0() {
            if ((this.f88856d & 256) != 256) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return z0();
        }

        public boolean o0() {
            if ((this.f88856d & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean p0() {
            if ((this.f88856d & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean q0() {
            if ((this.f88856d & 32) != 32) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean r0() {
            if ((this.f88856d & 64) != 64) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean s0() {
            if ((this.f88856d & 8) != 8) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean t0() {
            if ((this.f88856d & 16) != 16) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return A0();
        }

        public boolean u0() {
            if ((this.f88856d & 512) != 512) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean v0() {
            if ((this.f88856d & 128) != 128) goto L6;
            return true;
        L6:
            return false;
        }

        public Builder z0() {
            return x0();
        }

        /* synthetic */ Property(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Property(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f88867o = -1;
            this.f88872t = -1;
            this.f88873u = -1;
            this.f88855c = r3.i();
        }

        private Property(boolean r3) {
            this.f88867o = -1;
            this.f88872t = -1;
            this.f88873u = -1;
            this.f88855c = ByteString.f89396a;
        }

        private Property(CodedInputStream r13, ExtensionRegistryLite r14) {
            this.f88867o = -1;
            this.f88872t = -1;
            this.f88873u = -1;
            w0();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            int r6 = 0;
        L4:
            if (r5 == true) goto L103;
            int r9 = r13.K();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            Type.Builder r10 = null;
            ValueParameter.Builder r11 = null;
            Type.Builder r12 = null;
            switch(r9) {
                case 0: goto L9;
                case 8: goto L77;
                case 16: goto L76;
                case 26: goto L70;
                case 34: goto L65;
                case 42: goto L59;
                case 50: goto L52;
                case 56: goto L50;
                case 64: goto L49;
                case 72: goto L48;
                case 80: goto L47;
                case 88: goto L46;
                case 98: goto L42;
                case 104: goto L38;
                case 106: goto L29;
                case 248: goto L25;
                case 250: goto L16;
                default: goto L8;
            };     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L9:
            r5 = true;
            goto L4
        L16:
            int r15 = r13.j(r13.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            int r16 = (r6 == true ? 1 : 0) & 8192;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r16 == 8192) goto L22;
            r6 = r6;
            if (r13.e() <= 0) goto L22;
            this.f88871s = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 8192;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L22:
            if (r13.e() <= 0) goto L24;
            this.f88871s.add(Integer.valueOf(r13.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L22
        L24:
            r13.i(r15);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L25:
            int r17 = (r6 == true ? 1 : 0) & 8192;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r17 == 8192) goto L28;
            this.f88871s = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 8192;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L28:
            this.f88871s.add(Integer.valueOf(r13.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L29:
            int r18 = r13.j(r13.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            int r19 = (r6 == true ? 1 : 0) & 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r19 == 512) goto L35;
            r6 = r6;
            if (r13.e() <= 0) goto L35;
            this.f88866n = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L35:
            if (r13.e() <= 0) goto L37;
            this.f88866n.add(Integer.valueOf(r13.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L35
        L37:
            r13.i(r18);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L38:
            int r20 = (r6 == true ? 1 : 0) & 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r20 == 512) goto L41;
            this.f88866n = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L41:
            this.f88866n.add(Integer.valueOf(r13.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L42:
            int r21 = (r6 == true ? 1 : 0) & 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r21 == 256) goto L45;
            this.f88865m = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L45:
            this.f88865m.add(r13.u(Type.f88925v, r14));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L46:
            this.f88856d |= 1;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88857e = r13.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L47:
            this.f88856d |= 64;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88864l = r13.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L48:
            this.f88856d |= 16;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88861i = r13.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L49:
            this.f88856d |= 512;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88870r = r13.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L50:
            this.f88856d |= 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88869q = r13.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L52:
            if ((this.f88856d & 128) != 128) goto L54;
            r11 = this.f88868p.Y();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L54:
            ValueParameter r22 = (ValueParameter) r13.u(ValueParameter.f89042n, r14);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88868p = r22;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r11 == null) goto L57;
            r11.y(r22);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88868p = r11.u();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L57:
            this.f88856d |= 128;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L59:
            if ((this.f88856d & 32) != 32) goto L61;
            r12 = this.f88863k.y0();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L61:
            Type r23 = (Type) r13.u(Type.f88925v, r14);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88863k = r23;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r12 == null) goto L64;
            r12.B(r23);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88863k = r12.u();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L64:
            this.f88856d |= 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L65:
            int r24 = (r6 == true ? 1 : 0) & 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6;
            if (r24 == 32) goto L68;
            this.f88862j = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = (r6 == true ? 1 : 0) | 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L68:
            this.f88862j.add(r13.u(TypeParameter.f89005o, r14));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L70:
            if ((this.f88856d & 8) != 8) goto L72;
            r10 = this.f88860h.y0();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L72:
            Type r25 = (Type) r13.u(Type.f88925v, r14);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88860h = r25;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r10 == null) goto L75;
            r10.B(r25);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88860h = r10.u();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L75:
            this.f88856d |= 8;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L76:
            this.f88856d |= 4;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88859g = r13.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L77:
            this.f88856d |= 2;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88858f = r13.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L8:
            if (n(r13, r4, r14, r9) == true) goto L4;
        L10:
            th = move-exception;
            if (((r6 == true ? 1 : 0) & 32) != 32) goto L87;
            this.f88862j = Collections.unmodifiableList(this.f88862j);
        L87:
            if (((r6 == true ? 1 : 0) & 256) != 256) goto L90;
            this.f88865m = Collections.unmodifiableList(this.f88865m);
        L90:
            if (((r6 == true ? 1 : 0) & 512) != 512) goto L93;
            this.f88866n = Collections.unmodifiableList(this.f88866n);
        L93:
            if (((r6 == true ? 1 : 0) & 8192) != 8192) goto L125;
            this.f88871s = Collections.unmodifiableList(this.f88871s);
        L125:
            r4.I();     // Catch: IOException -> L122 Throwable -> L97
        L97:
            th = move-exception;
            this.f88855c = r3.k();
            throw th;
        L96:
            this.f88855c = r3.k();
            j();
            throw th;
        L14:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L10
        L12:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L10
        L103:
            if (((r6 == true ? 1 : 0) & 32) != 32) goto L106;
            this.f88862j = Collections.unmodifiableList(this.f88862j);
        L106:
            if (((r6 == true ? 1 : 0) & 256) != 256) goto L109;
            this.f88865m = Collections.unmodifiableList(this.f88865m);
        L109:
            if (((r6 == true ? 1 : 0) & 512) != 512) goto L112;
            this.f88866n = Collections.unmodifiableList(this.f88866n);
        L112:
            if (((r6 == true ? 1 : 0) & 8192) != 8192) goto L127;
            this.f88871s = Collections.unmodifiableList(this.f88871s);
        L127:
            r4.I();     // Catch: IOException -> L121 Throwable -> L116
        L116:
            th = move-exception;
            this.f88855c = r3.k();
            throw th;
        L115:
            this.f88855c = r3.k();
            j();
        }
    }

    public interface PropertyOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final class QualifiedNameTable extends GeneratedMessageLite implements QualifiedNameTableOrBuilder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final QualifiedNameTable f88889f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static Parser f88890g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f88891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f88892c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f88893d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88894e;

        public static final class Builder extends GeneratedMessageLite.Builder<QualifiedNameTable, Builder> implements QualifiedNameTableOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f88895b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private List f88896c;

            private Builder() {
                this.f88896c = Collections.EMPTY_LIST;
                t();
            }

            static /* synthetic */ Builder m() {
                return r();
            }

            private static Builder r() {
                return new Builder();
            }

            private void s() {
                if ((this.f88895b & 1) == 1) goto L6;
                this.f88896c = new ArrayList(this.f88896c);
                this.f88895b |= 1;
                return;
            }

            private void t() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return n();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return u((QualifiedNameTable) r3);
            }

            public QualifiedNameTable n() {
                QualifiedNameTable r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public QualifiedNameTable o() {
                QualifiedNameTable r3 = new QualifiedNameTable(this, null);
                if ((this.f88895b & 1) != 1) goto L5;
                this.f88896c = Collections.unmodifiableList(this.f88896c);
                this.f88895b &= -2;
            L5:
                QualifiedNameTable.q(r3, this.f88896c);
                return r3;
            }

            public Builder q() {
                return r().u(o());
            }

            public Builder u(QualifiedNameTable r3) {
                if (r3 != QualifiedNameTable.s()) goto L6;
                return this;
            L6:
                if (QualifiedNameTable.p(r3).isEmpty() == false) goto L8;
            L11:
                l(i().d(QualifiedNameTable.r(r3)));
                return this;
            L8:
                if (this.f88896c.isEmpty() == false) goto L10;
                this.f88896c = QualifiedNameTable.p(r3);
                this.f88895b &= -2;
                goto L11
            L10:
                s();
                this.f88896c.addAll(QualifiedNameTable.p(r3));
                goto L11
            }

            public Builder v(CodedInputStream r3, ExtensionRegistryLite r4) {
                QualifiedNameTable r5 = null;
                QualifiedNameTable r6 = (QualifiedNameTable) QualifiedNameTable.f88890g.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                u(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                QualifiedNameTable r7 = (QualifiedNameTable) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                u(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }
        }

        public static final class QualifiedName extends GeneratedMessageLite implements QualifiedNameOrBuilder {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private static final QualifiedName f88897i = null;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public static Parser f88898j;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ByteString f88899b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f88900c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88901d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f88902e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Kind f88903f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private byte f88904g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private int f88905h;

            public static final class Builder extends GeneratedMessageLite.Builder<QualifiedName, Builder> implements QualifiedNameOrBuilder {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private int f88906b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private int f88907c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private int f88908d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private Kind f88909e;

                private Builder() {
                    this.f88907c = -1;
                    this.f88909e = Kind.f88911c;
                    s();
                }

                static /* synthetic */ Builder m() {
                    return r();
                }

                private static Builder r() {
                    return new Builder();
                }

                private void s() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                    return u(r3, r4);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                public /* bridge */ /* synthetic */ MessageLite build() {
                    return n();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                    return q();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                public /* bridge */ /* synthetic */ Object clone() {
                    return q();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                    return u(r3, r4);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                    return q();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                    return t((QualifiedName) r3);
                }

                public QualifiedName n() {
                    QualifiedName r3 = o();
                    if (r3.isInitialized() == false) goto L6;
                    return r3;
                L6:
                    throw AbstractMessageLite.Builder.f(r3);
                }

                public QualifiedName o() {
                    QualifiedName r3 = new QualifiedName(this, null);
                    int r4 = this.f88906b;
                    int r5 = 1;
                    if ((r4 & 1) == 1) goto L6;
                    r5 = 0;
                L6:
                    QualifiedName.t(r3, this.f88907c);
                    if ((r4 & 2) != 2) goto L9;
                    r5 = r5 | 2;
                L9:
                    QualifiedName.p(r3, this.f88908d);
                    if ((r4 & 4) != 4) goto L12;
                    r5 = r5 | 4;
                L12:
                    QualifiedName.q(r3, this.f88909e);
                    QualifiedName.r(r3, r5);
                    return r3;
                }

                public Builder q() {
                    return r().t(o());
                }

                public Builder t(QualifiedName r3) {
                    if (r3 != QualifiedName.u()) goto L6;
                    return this;
                L6:
                    if (r3.z() == false) goto L9;
                    w(r3.w());
                L9:
                    if (r3.A() == false) goto L12;
                    x(r3.x());
                L12:
                    if (r3.y() == false) goto L14;
                    v(r3.v());
                L14:
                    l(i().d(QualifiedName.s(r3)));
                    return this;
                }

                public Builder u(CodedInputStream r3, ExtensionRegistryLite r4) {
                    QualifiedName r5 = null;
                    QualifiedName r6 = (QualifiedName) QualifiedName.f88898j.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                    if (r6 == null) goto L6;
                    t(r6);
                L6:
                    return this;
                L9:
                    e = move-exception;
                    QualifiedName r7 = (QualifiedName) e.d();     // Catch: Throwable -> L7
                    throw e;     // Catch: Throwable -> L12
                L12:
                    th = th;
                    r5 = r7;
                L14:
                    if (r5 == null) goto L16;
                    t(r5);
                L16:
                    throw th;
                L7:
                    th = th;
                    goto L14
                }

                public Builder v(Kind r3) {
                    r3.getClass();
                    this.f88906b |= 4;
                    this.f88909e = r3;
                    return this;
                }

                public Builder w(int r3) {
                    this.f88906b |= 1;
                    this.f88907c = r3;
                    return this;
                }

                public Builder x(int r3) {
                    this.f88906b |= 2;
                    this.f88908d = r3;
                    return this;
                }
            }

            public static final enum Kind extends Enum<Kind> implements Internal.EnumLite {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final Kind f88910b = null;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public static final Kind f88911c = null;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public static final Kind f88912d = null;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private static Internal.EnumLiteMap f88913e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private static final /* synthetic */ Kind[] f88914f = null;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final int f88915a;

                static {
                    Kind r3 = new Kind("CLASS", 0, 0, 0);
                    f88910b = r3;
                    Kind r4 = new Kind("PACKAGE", 1, 1, 1);
                    f88911c = r4;
                    Kind r5 = new Kind("LOCAL", 2, 2, 2);
                    f88912d = r5;
                    f88914f = new Kind[]{r3, r4, r5};
                    f88913e = new AnonymousClass1();
                }

                private Kind(String r3, int r4, int r5, int r6) {
                    super(r3, r4);
                    this.f88915a = r6;
                }

                public static Kind a(int r3) {
                    if (r3 == 0) goto L14;
                    if (r3 == 1) goto L12;
                    if (r3 == 2) goto L10;
                    return null;
                L10:
                    return f88912d;
                L12:
                    return f88911c;
                L14:
                    return f88910b;
                }

                public static Kind valueOf(String r3) {
                    return (Kind) Enum.valueOf(Kind.class, r3);
                }

                public static Kind[] values() {
                    return (Kind[]) f88914f.clone();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.f88915a;
                }
            }

            static {
                f88898j = new AnonymousClass1();
                QualifiedName r3 = new QualifiedName(true);
                f88897i = r3;
                r3.B();
            }

            /* synthetic */ QualifiedName(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
                this(r3, r4);
            }

            private void B() {
                this.f88901d = -1;
                this.f88902e = 0;
                this.f88903f = Kind.f88911c;
            }

            public static Builder C() {
                return Builder.m();
            }

            public static Builder D(QualifiedName r3) {
                return C().t(r3);
            }

            static /* synthetic */ int p(QualifiedName r3, int r4) {
                r3.f88902e = r4;
                return r4;
            }

            static /* synthetic */ Kind q(QualifiedName r3, Kind r4) {
                r3.f88903f = r4;
                return r4;
            }

            static /* synthetic */ int r(QualifiedName r3, int r4) {
                r3.f88900c = r4;
                return r4;
            }

            static /* synthetic */ ByteString s(QualifiedName r3) {
                return r3.f88899b;
            }

            static /* synthetic */ int t(QualifiedName r3, int r4) {
                r3.f88901d = r4;
                return r4;
            }

            public static QualifiedName u() {
                return f88897i;
            }

            public boolean A() {
                if ((this.f88900c & 2) != 2) goto L6;
                return true;
            L6:
                return false;
            }

            public Builder E() {
                return C();
            }

            public Builder F() {
                return D(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public void b(CodedOutputStream r3) {
                getSerializedSize();
                if ((this.f88900c & 1) != 1) goto L6;
                r3.a0(1, this.f88901d);
            L6:
                if ((this.f88900c & 2) != 2) goto L9;
                r3.a0(2, this.f88902e);
            L9:
                if ((this.f88900c & 4) != 4) goto L11;
                r3.S(3, this.f88903f.getNumber());
            L11:
                r3.i0(this.f88899b);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f88898j;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int r3 = this.f88905h;
                if (r3 == (-1)) goto L6;
                return r3;
            L6:
                if ((this.f88900c & 1) != 1) goto L8;
                int r4 = CodedOutputStream.o(1, this.f88901d);
            L10:
                if ((this.f88900c & 2) != 2) goto L13;
                r4 = r4 + CodedOutputStream.o(2, this.f88902e);
            L13:
                if ((this.f88900c & 4) != 4) goto L15;
                r4 = r4 + CodedOutputStream.h(3, this.f88903f.getNumber());
            L15:
                int r5 = r4 + this.f88899b.size();
                this.f88905h = r5;
                return r5;
            L8:
                r4 = 0;
                goto L10
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte r3 = this.f88904g;
                if (r3 != 1) goto L6;
                return true;
            L6:
                if (r3 != 0) goto L9;
                return false;
            L9:
                if (A() == true) goto L12;
                this.f88904g = 0;
                return false;
            L12:
                this.f88904g = 1;
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
                return E();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
                return F();
            }

            public Kind v() {
                return this.f88903f;
            }

            public int w() {
                return this.f88901d;
            }

            public int x() {
                return this.f88902e;
            }

            public boolean y() {
                if ((this.f88900c & 4) != 4) goto L6;
                return true;
            L6:
                return false;
            }

            public boolean z() {
                if ((this.f88900c & 1) != 1) goto L5;
                return true;
            L5:
                return false;
            }

            /* synthetic */ QualifiedName(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
                this(r3);
            }

            private QualifiedName(GeneratedMessageLite.Builder r3) {
                super(r3);
                this.f88904g = -1;
                this.f88905h = -1;
                this.f88899b = r3.i();
            }

            private QualifiedName(boolean r3) {
                this.f88904g = -1;
                this.f88905h = -1;
                this.f88899b = ByteString.f89396a;
            }

            private QualifiedName(CodedInputStream r8, ExtensionRegistryLite r9) {
                this.f88904g = -1;
                this.f88905h = -1;
                B();
                ByteString.Output r3 = ByteString.v();
                CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
                boolean r5 = false;
            L3:
                if (r5 == true) goto L50;
                int r6 = r8.K();     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                if (r6 == 0) goto L14;
                if (r6 != 8) goto L9;
                this.f88900c |= 1;     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                this.f88901d = r8.s();     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                goto L3
            L9:
                if (r6 != 16) goto L11;
                this.f88900c |= 2;     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                this.f88902e = r8.s();     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                goto L3
            L11:
                if (r6 != 24) goto L13;
                int r7 = r8.n();     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                Kind r10 = Kind.a(r7);     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                if (r10 == null) goto L23;
                this.f88900c |= 4;     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                this.f88903f = r10;     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                goto L3
            L23:
                r4.o0(r6);     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                r4.o0(r7);     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                goto L3
            L13:
                if (n(r8, r4, r9, r6) == true) goto L3;
            L14:
                r5 = true;
                goto L3
            L15:
                th = move-exception;
                r4.I();     // Catch: IOException -> L46 Throwable -> L34
            L34:
                th = move-exception;
                this.f88899b = r3.k();
                throw th;
            L33:
                this.f88899b = r3.k();
                j();
                throw th;
            L19:
                e = move-exception;
                throw e.o(this);     // Catch: Throwable -> L15
            L17:
                e = move-exception;
                throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L15
            L50:
                r4.I();     // Catch: IOException -> L47 Throwable -> L41
            L41:
                th = move-exception;
                this.f88899b = r3.k();
                throw th;
            L40:
                this.f88899b = r3.k();
                j();
            }
        }

        public interface QualifiedNameOrBuilder extends MessageLiteOrBuilder {
        }

        static {
            f88890g = new AnonymousClass1();
            QualifiedNameTable r3 = new QualifiedNameTable(true);
            f88889f = r3;
            r3.v();
        }

        /* synthetic */ QualifiedNameTable(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ List p(QualifiedNameTable r3) {
            return r3.f88892c;
        }

        static /* synthetic */ List q(QualifiedNameTable r3, List r4) {
            r3.f88892c = r4;
            return r4;
        }

        static /* synthetic */ ByteString r(QualifiedNameTable r3) {
            return r3.f88891b;
        }

        public static QualifiedNameTable s() {
            return f88889f;
        }

        private void v() {
            this.f88892c = Collections.EMPTY_LIST;
        }

        public static Builder w() {
            return Builder.m();
        }

        public static Builder x(QualifiedNameTable r3) {
            return w().u(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r4) {
            getSerializedSize();
            int r3 = 0;
        L4:
            if (r3 >= this.f88892c.size()) goto L6;
            r4.d0(1, (MessageLite) this.f88892c.get(r3));
            r3 = r3 + 1;
            goto L4
        L6:
            r4.i0(this.f88891b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88890g;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88894e;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            int r5 = 0;
        L7:
            if (r4 >= this.f88892c.size()) goto L9;
            r5 = r5 + CodedOutputStream.s(1, (MessageLite) this.f88892c.get(r4));
            r4 = r4 + 1;
            goto L7
        L9:
            int r6 = r5 + this.f88891b.size();
            this.f88894e = r6;
            return r6;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88893d;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L8;
            return false;
        L8:
            int r4 = 0;
        L10:
            if (r4 >= u()) goto L16;
            if (t(r4).isInitialized() == false) goto L13;
            r4 = r4 + 1;
            goto L10
        L13:
            this.f88893d = 0;
            return false;
        L16:
            this.f88893d = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return y();
        }

        public QualifiedName t(int r3) {
            return (QualifiedName) this.f88892c.get(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return z();
        }

        public int u() {
            return this.f88892c.size();
        }

        public Builder y() {
            return w();
        }

        public Builder z() {
            return x(this);
        }

        /* synthetic */ QualifiedNameTable(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private QualifiedNameTable(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f88893d = -1;
            this.f88894e = -1;
            this.f88891b = r3.i();
        }

        private QualifiedNameTable(boolean r3) {
            this.f88893d = -1;
            this.f88894e = -1;
            this.f88891b = ByteString.f89396a;
        }

        private QualifiedNameTable(CodedInputStream r8, ExtensionRegistryLite r9) {
            this.f88893d = -1;
            this.f88894e = -1;
            v();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            boolean r6 = false;
        L3:
            if (r5 == true) goto L34;
            int r7 = r8.K();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            if (r7 == 0) goto L10;
            if (r7 != 10) goto L9;
            if (r6 == true) goto L19;
            this.f88892c = new ArrayList();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            r6 = true;
        L19:
            this.f88892c.add(r8.u(QualifiedName.f88898j, r9));     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            goto L3
        L9:
            if (n(r8, r4, r9, r7) == true) goto L3;
        L10:
            r5 = true;
            goto L3
        L11:
            th = move-exception;
            if (r6 != true) goto L47;
            this.f88892c = Collections.unmodifiableList(this.f88892c);
        L47:
            r4.I();     // Catch: IOException -> L44 Throwable -> L29
        L29:
            th = move-exception;
            this.f88891b = r3.k();
            throw th;
        L28:
            this.f88891b = r3.k();
            j();
            throw th;
        L15:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L11
        L13:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L11
        L34:
            if (r6 != true) goto L49;
            this.f88892c = Collections.unmodifiableList(this.f88892c);
        L49:
            r4.I();     // Catch: IOException -> L43 Throwable -> L38
        L38:
            th = move-exception;
            this.f88891b = r3.k();
            throw th;
        L37:
            this.f88891b = r3.k();
            j();
        }
    }

    public interface QualifiedNameTableOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class StringTable extends GeneratedMessageLite implements StringTableOrBuilder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final StringTable f88916f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static Parser f88917g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f88918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private LazyStringList f88919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f88920d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88921e;

        public static final class Builder extends GeneratedMessageLite.Builder<StringTable, Builder> implements StringTableOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f88922b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private LazyStringList f88923c;

            private Builder() {
                this.f88923c = LazyStringArrayList.f89462b;
                t();
            }

            static /* synthetic */ Builder m() {
                return r();
            }

            private static Builder r() {
                return new Builder();
            }

            private void s() {
                if ((this.f88922b & 1) == 1) goto L6;
                this.f88923c = new LazyStringArrayList(this.f88923c);
                this.f88922b |= 1;
                return;
            }

            private void t() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return n();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return u((StringTable) r3);
            }

            public StringTable n() {
                StringTable r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public StringTable o() {
                StringTable r3 = new StringTable(this, null);
                if ((this.f88922b & 1) != 1) goto L5;
                this.f88923c = this.f88923c.getUnmodifiableView();
                this.f88922b &= -2;
            L5:
                StringTable.q(r3, this.f88923c);
                return r3;
            }

            public Builder q() {
                return r().u(o());
            }

            public Builder u(StringTable r3) {
                if (r3 != StringTable.s()) goto L6;
                return this;
            L6:
                if (StringTable.p(r3).isEmpty() == false) goto L8;
            L11:
                l(i().d(StringTable.r(r3)));
                return this;
            L8:
                if (this.f88923c.isEmpty() == false) goto L10;
                this.f88923c = StringTable.p(r3);
                this.f88922b &= -2;
                goto L11
            L10:
                s();
                this.f88923c.addAll(StringTable.p(r3));
                goto L11
            }

            public Builder v(CodedInputStream r3, ExtensionRegistryLite r4) {
                StringTable r5 = null;
                StringTable r6 = (StringTable) StringTable.f88917g.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                u(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                StringTable r7 = (StringTable) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                u(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }
        }

        static {
            f88917g = new AnonymousClass1();
            StringTable r3 = new StringTable(true);
            f88916f = r3;
            r3.v();
        }

        /* synthetic */ StringTable(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ LazyStringList p(StringTable r3) {
            return r3.f88919c;
        }

        static /* synthetic */ LazyStringList q(StringTable r3, LazyStringList r4) {
            r3.f88919c = r4;
            return r4;
        }

        static /* synthetic */ ByteString r(StringTable r3) {
            return r3.f88918b;
        }

        public static StringTable s() {
            return f88916f;
        }

        private void v() {
            this.f88919c = LazyStringArrayList.f89462b;
        }

        public static Builder w() {
            return Builder.m();
        }

        public static Builder x(StringTable r3) {
            return w().u(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r4) {
            getSerializedSize();
            int r3 = 0;
        L4:
            if (r3 >= this.f88919c.size()) goto L6;
            r4.O(1, this.f88919c.getByteString(r3));
            r3 = r3 + 1;
            goto L4
        L6:
            r4.i0(this.f88918b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88917g;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88921e;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            int r5 = 0;
        L7:
            if (r4 >= this.f88919c.size()) goto L9;
            r5 = r5 + CodedOutputStream.e(this.f88919c.getByteString(r4));
            r4 = r4 + 1;
            goto L7
        L9:
            int r6 = (r5 + u().size()) + this.f88918b.size();
            this.f88921e = r6;
            return r6;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88920d;
            if (r3 != 1) goto L5;
            return true;
        L5:
            if (r3 != 0) goto L8;
            return false;
        L8:
            this.f88920d = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return y();
        }

        public String t(int r3) {
            return this.f88919c.get(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return z();
        }

        public ProtocolStringList u() {
            return this.f88919c;
        }

        public Builder y() {
            return w();
        }

        public Builder z() {
            return x(this);
        }

        /* synthetic */ StringTable(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private StringTable(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f88920d = -1;
            this.f88921e = -1;
            this.f88918b = r3.i();
        }

        private StringTable(boolean r3) {
            this.f88920d = -1;
            this.f88921e = -1;
            this.f88918b = ByteString.f89396a;
        }

        private StringTable(CodedInputStream r8, ExtensionRegistryLite r9) {
            this.f88920d = -1;
            this.f88921e = -1;
            v();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            boolean r6 = false;
        L3:
            if (r5 == true) goto L35;
            int r7 = r8.K();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            if (r7 == 0) goto L10;
            if (r7 != 10) goto L9;
            ByteString r10 = r8.l();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            if (r6 == true) goto L20;
            this.f88919c = new LazyStringArrayList();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            r6 = true;
        L20:
            this.f88919c.B0(r10);     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            goto L3
        L9:
            if (n(r8, r4, r9, r7) == true) goto L3;
        L10:
            r5 = true;
            goto L3
        L11:
            th = move-exception;
            if (r6 != true) goto L48;
            this.f88919c = this.f88919c.getUnmodifiableView();
        L48:
            r4.I();     // Catch: IOException -> L45 Throwable -> L30
        L30:
            th = move-exception;
            this.f88918b = r3.k();
            throw th;
        L29:
            this.f88918b = r3.k();
            j();
            throw th;
        L15:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L11
        L13:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L11
        L35:
            if (r6 != true) goto L50;
            this.f88919c = this.f88919c.getUnmodifiableView();
        L50:
            r4.I();     // Catch: IOException -> L44 Throwable -> L39
        L39:
            th = move-exception;
            this.f88918b = r3.k();
            throw th;
        L38:
            this.f88918b = r3.k();
            j();
        }
    }

    public interface StringTableOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class Type extends GeneratedMessageLite.ExtendableMessage<Type> implements TypeOrBuilder {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final Type f88924u = null;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static Parser f88925v;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f88926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f88928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f88929f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f88930g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Type f88931h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f88932i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f88933j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f88934k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f88935l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f88936m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Type f88937n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f88938o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Type f88939p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f88940q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f88941r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private byte f88942s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f88943t;

        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private static final Argument f88944i = null;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public static Parser f88945j;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ByteString f88946b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f88947c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Projection f88948d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Type f88949e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f88950f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private byte f88951g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private int f88952h;

            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private int f88953b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private Projection f88954c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private Type f88955d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private int f88956e;

                private Builder() {
                    this.f88954c = Projection.f88959d;
                    this.f88955d = Type.V();
                    s();
                }

                static /* synthetic */ Builder m() {
                    return r();
                }

                private static Builder r() {
                    return new Builder();
                }

                private void s() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                    return u(r3, r4);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                public /* bridge */ /* synthetic */ MessageLite build() {
                    return n();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                    return q();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                public /* bridge */ /* synthetic */ Object clone() {
                    return q();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                    return u(r3, r4);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                    return q();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                    return t((Argument) r3);
                }

                public Argument n() {
                    Argument r3 = o();
                    if (r3.isInitialized() == false) goto L6;
                    return r3;
                L6:
                    throw AbstractMessageLite.Builder.f(r3);
                }

                public Argument o() {
                    Argument r3 = new Argument(this, null);
                    int r4 = this.f88953b;
                    int r5 = 1;
                    if ((r4 & 1) == 1) goto L6;
                    r5 = 0;
                L6:
                    Argument.p(r3, this.f88954c);
                    if ((r4 & 2) != 2) goto L9;
                    r5 = r5 | 2;
                L9:
                    Argument.q(r3, this.f88955d);
                    if ((r4 & 4) != 4) goto L12;
                    r5 = r5 | 4;
                L12:
                    Argument.r(r3, this.f88956e);
                    Argument.s(r3, r5);
                    return r3;
                }

                public Builder q() {
                    return r().t(o());
                }

                public Builder t(Argument r3) {
                    if (r3 != Argument.u()) goto L6;
                    return this;
                L6:
                    if (r3.y() == false) goto L9;
                    w(r3.v());
                L9:
                    if (r3.z() == false) goto L12;
                    v(r3.w());
                L12:
                    if (r3.A() == false) goto L14;
                    x(r3.x());
                L14:
                    l(i().d(Argument.t(r3)));
                    return this;
                }

                public Builder u(CodedInputStream r3, ExtensionRegistryLite r4) {
                    Argument r5 = null;
                    Argument r6 = (Argument) Argument.f88945j.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                    if (r6 == null) goto L6;
                    t(r6);
                L6:
                    return this;
                L9:
                    e = move-exception;
                    Argument r7 = (Argument) e.d();     // Catch: Throwable -> L7
                    throw e;     // Catch: Throwable -> L12
                L12:
                    th = th;
                    r5 = r7;
                L14:
                    if (r5 == null) goto L16;
                    t(r5);
                L16:
                    throw th;
                L7:
                    th = th;
                    goto L14
                }

                public Builder v(Type r4) {
                    if ((this.f88953b & 2) == 2) goto L5;
                L7:
                    this.f88955d = r4;
                L8:
                    this.f88953b |= 2;
                    return this;
                L5:
                    if (this.f88955d == Type.V()) goto L7;
                    this.f88955d = Type.w0(this.f88955d).B(r4).u();
                    goto L8
                }

                public Builder w(Projection r3) {
                    r3.getClass();
                    this.f88953b |= 1;
                    this.f88954c = r3;
                    return this;
                }

                public Builder x(int r3) {
                    this.f88953b |= 4;
                    this.f88956e = r3;
                    return this;
                }
            }

            public static final enum Projection extends Enum<Projection> implements Internal.EnumLite {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final Projection f88957b = null;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public static final Projection f88958c = null;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public static final Projection f88959d = null;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public static final Projection f88960e = null;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private static Internal.EnumLiteMap f88961f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private static final /* synthetic */ Projection[] f88962g = null;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final int f88963a;

                static {
                    Projection r3 = new Projection(HlsMediaPlaylist.Interstitial.SNAP_TYPE_IN, 0, 0, 0);
                    f88957b = r3;
                    Projection r4 = new Projection(HlsMediaPlaylist.Interstitial.SNAP_TYPE_OUT, 1, 1, 1);
                    f88958c = r4;
                    Projection r5 = new Projection("INV", 2, 2, 2);
                    f88959d = r5;
                    Projection r6 = new Projection("STAR", 3, 3, 3);
                    f88960e = r6;
                    f88962g = new Projection[]{r3, r4, r5, r6};
                    f88961f = new AnonymousClass1();
                }

                private Projection(String r3, int r4, int r5, int r6) {
                    super(r3, r4);
                    this.f88963a = r6;
                }

                public static Projection a(int r3) {
                    if (r3 == 0) goto L18;
                    if (r3 == 1) goto L16;
                    if (r3 == 2) goto L14;
                    if (r3 == 3) goto L12;
                    return null;
                L12:
                    return f88960e;
                L14:
                    return f88959d;
                L16:
                    return f88958c;
                L18:
                    return f88957b;
                }

                public static Projection valueOf(String r3) {
                    return (Projection) Enum.valueOf(Projection.class, r3);
                }

                public static Projection[] values() {
                    return (Projection[]) f88962g.clone();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.f88963a;
                }
            }

            static {
                f88945j = new AnonymousClass1();
                Argument r3 = new Argument(true);
                f88944i = r3;
                r3.B();
            }

            /* synthetic */ Argument(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
                this(r3, r4);
            }

            private void B() {
                this.f88948d = Projection.f88959d;
                this.f88949e = Type.V();
                this.f88950f = 0;
            }

            public static Builder C() {
                return Builder.m();
            }

            public static Builder D(Argument r3) {
                return C().t(r3);
            }

            static /* synthetic */ Projection p(Argument r3, Projection r4) {
                r3.f88948d = r4;
                return r4;
            }

            static /* synthetic */ Type q(Argument r3, Type r4) {
                r3.f88949e = r4;
                return r4;
            }

            static /* synthetic */ int r(Argument r3, int r4) {
                r3.f88950f = r4;
                return r4;
            }

            static /* synthetic */ int s(Argument r3, int r4) {
                r3.f88947c = r4;
                return r4;
            }

            static /* synthetic */ ByteString t(Argument r3) {
                return r3.f88946b;
            }

            public static Argument u() {
                return f88944i;
            }

            public boolean A() {
                if ((this.f88947c & 4) != 4) goto L6;
                return true;
            L6:
                return false;
            }

            public Builder E() {
                return C();
            }

            public Builder F() {
                return D(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public void b(CodedOutputStream r3) {
                getSerializedSize();
                if ((this.f88947c & 1) != 1) goto L6;
                r3.S(1, this.f88948d.getNumber());
            L6:
                if ((this.f88947c & 2) != 2) goto L9;
                r3.d0(2, this.f88949e);
            L9:
                if ((this.f88947c & 4) != 4) goto L11;
                r3.a0(3, this.f88950f);
            L11:
                r3.i0(this.f88946b);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f88945j;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int r3 = this.f88952h;
                if (r3 == (-1)) goto L6;
                return r3;
            L6:
                if ((this.f88947c & 1) != 1) goto L8;
                int r4 = CodedOutputStream.h(1, this.f88948d.getNumber());
            L10:
                if ((this.f88947c & 2) != 2) goto L13;
                r4 = r4 + CodedOutputStream.s(2, this.f88949e);
            L13:
                if ((this.f88947c & 4) != 4) goto L15;
                r4 = r4 + CodedOutputStream.o(3, this.f88950f);
            L15:
                int r5 = r4 + this.f88946b.size();
                this.f88952h = r5;
                return r5;
            L8:
                r4 = 0;
                goto L10
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte r3 = this.f88951g;
                if (r3 != 1) goto L6;
                return true;
            L6:
                if (r3 != 0) goto L9;
                return false;
            L9:
                if (z() == true) goto L11;
            L14:
                this.f88951g = 1;
                return true;
            L11:
                if (w().isInitialized() == true) goto L14;
                this.f88951g = 0;
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
                return E();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
                return F();
            }

            public Projection v() {
                return this.f88948d;
            }

            public Type w() {
                return this.f88949e;
            }

            public int x() {
                return this.f88950f;
            }

            public boolean y() {
                if ((this.f88947c & 1) != 1) goto L5;
                return true;
            L5:
                return false;
            }

            public boolean z() {
                if ((this.f88947c & 2) != 2) goto L6;
                return true;
            L6:
                return false;
            }

            /* synthetic */ Argument(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
                this(r3);
            }

            private Argument(GeneratedMessageLite.Builder r3) {
                super(r3);
                this.f88951g = -1;
                this.f88952h = -1;
                this.f88946b = r3.i();
            }

            private Argument(boolean r3) {
                this.f88951g = -1;
                this.f88952h = -1;
                this.f88946b = ByteString.f89396a;
            }

            private Argument(CodedInputStream r8, ExtensionRegistryLite r9) {
                this.f88951g = -1;
                this.f88952h = -1;
                B();
                ByteString.Output r3 = ByteString.v();
                CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
                boolean r5 = false;
            L3:
                if (r5 == true) goto L59;
                int r6 = r8.K();     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                if (r6 == 0) goto L14;
                if (r6 != 8) goto L9;
                int r7 = r8.n();     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                Projection r10 = Projection.a(r7);     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                if (r10 == null) goto L32;
                this.f88947c |= 1;     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                this.f88948d = r10;     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                goto L3
            L32:
                r4.o0(r6);     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                r4.o0(r7);     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                goto L3
            L9:
                if (r6 != 18) goto L11;
                if ((this.f88947c & 2) != 2) goto L25;
                Builder r11 = this.f88949e.y0();     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
            L26:
                Type r12 = (Type) r8.u(Type.f88925v, r9);     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                this.f88949e = r12;     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                if (r11 == null) goto L29;
                r11.B(r12);     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                this.f88949e = r11.u();     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
            L29:
                this.f88947c |= 2;     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                goto L3
            L25:
                r11 = null;
                goto L26
            L11:
                if (r6 != 24) goto L13;
                this.f88947c |= 4;     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                this.f88950f = r8.s();     // Catch: Throwable -> L15 IOException -> L17 InvalidProtocolBufferException -> L19
                goto L3
            L13:
                if (n(r8, r4, r9, r6) == true) goto L3;
            L14:
                r5 = true;
                goto L3
            L15:
                th = move-exception;
                r4.I();     // Catch: IOException -> L53 Throwable -> L41
            L41:
                th = move-exception;
                this.f88946b = r3.k();
                throw th;
            L40:
                this.f88946b = r3.k();
                j();
                throw th;
            L19:
                e = move-exception;
                throw e.o(this);     // Catch: Throwable -> L15
            L17:
                e = move-exception;
                throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L15
            L59:
                r4.I();     // Catch: IOException -> L54 Throwable -> L48
            L48:
                th = move-exception;
                this.f88946b = r3.k();
                throw th;
            L47:
                this.f88946b = r3.k();
                j();
            }
        }

        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Type, Builder> implements TypeOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88964d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private List f88965e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f88966f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f88967g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private Type f88968h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f88969i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private int f88970j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private int f88971k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f88972l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f88973m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private Type f88974n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f88975o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private Type f88976p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f88977q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f88978r;

            private Builder() {
                this.f88965e = Collections.EMPTY_LIST;
                this.f88968h = Type.V();
                this.f88974n = Type.V();
                this.f88976p = Type.V();
                y();
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
                if ((this.f88964d & 1) == 1) goto L6;
                this.f88965e = new ArrayList(this.f88965e);
                this.f88964d |= 1;
                return;
            }

            private void y() {
            }

            public Builder A(Type r4) {
                if ((this.f88964d & 8) == 8) goto L5;
            L7:
                this.f88968h = r4;
            L8:
                this.f88964d |= 8;
                return this;
            L5:
                if (this.f88968h == Type.V()) goto L7;
                this.f88968h = Type.w0(this.f88968h).B(r4).u();
                goto L8
            }

            public Builder B(Type r3) {
                if (r3 != Type.V()) goto L6;
                return this;
            L6:
                if (Type.y(r3).isEmpty() == true) goto L12;
                if (this.f88965e.isEmpty() == false) goto L10;
                this.f88965e = Type.y(r3);
                this.f88964d &= -2;
                goto L12
            L10:
                x();
                this.f88965e.addAll(Type.y(r3));
            L12:
                if (r3.o0() == false) goto L15;
                L(r3.b0());
            L15:
                if (r3.l0() == false) goto L18;
                J(r3.Y());
            L18:
                if (r3.m0() == false) goto L21;
                A(r3.Z());
            L21:
                if (r3.n0() == false) goto L24;
                K(r3.a0());
            L24:
                if (r3.j0() == false) goto L27;
                F(r3.U());
            L27:
                if (r3.s0() == false) goto L30;
                O(r3.f0());
            L30:
                if (r3.t0() == false) goto L33;
                P(r3.g0());
            L33:
                if (r3.r0() == false) goto L36;
                N(r3.e0());
            L36:
                if (r3.p0() == false) goto L39;
                D(r3.c0());
            L39:
                if (r3.q0() == false) goto L42;
                M(r3.d0());
            L42:
                if (r3.h0() == false) goto L45;
                z(r3.P());
            L45:
                if (r3.i0() == false) goto L48;
                E(r3.Q());
            L48:
                if (r3.k0() == false) goto L50;
                G(r3.X());
            L50:
                r(r3);
                l(i().d(Type.O(r3)));
                return this;
            }

            public Builder C(CodedInputStream r3, ExtensionRegistryLite r4) {
                Type r5 = null;
                Type r6 = (Type) Type.f88925v.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                B(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                Type r7 = (Type) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                B(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder D(Type r4) {
                if ((this.f88964d & 512) == 512) goto L5;
            L7:
                this.f88974n = r4;
            L8:
                this.f88964d |= 512;
                return this;
            L5:
                if (this.f88974n == Type.V()) goto L7;
                this.f88974n = Type.w0(this.f88974n).B(r4).u();
                goto L8
            }

            public Builder E(int r3) {
                this.f88964d |= 4096;
                this.f88977q = r3;
                return this;
            }

            public Builder F(int r3) {
                this.f88964d |= 32;
                this.f88970j = r3;
                return this;
            }

            public Builder G(int r3) {
                this.f88964d |= 8192;
                this.f88978r = r3;
                return this;
            }

            public Builder J(int r3) {
                this.f88964d |= 4;
                this.f88967g = r3;
                return this;
            }

            public Builder K(int r3) {
                this.f88964d |= 16;
                this.f88969i = r3;
                return this;
            }

            public Builder L(boolean r3) {
                this.f88964d |= 2;
                this.f88966f = r3;
                return this;
            }

            public Builder M(int r3) {
                this.f88964d |= 1024;
                this.f88975o = r3;
                return this;
            }

            public Builder N(int r3) {
                this.f88964d |= 256;
                this.f88973m = r3;
                return this;
            }

            public Builder O(int r3) {
                this.f88964d |= 64;
                this.f88971k = r3;
                return this;
            }

            public Builder P(int r3) {
                this.f88964d |= 128;
                this.f88972l = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return C(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return C(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return B((Type) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public Type t() {
                Type r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public Type u() {
                Type r3 = new Type(this, null);
                int r4 = this.f88964d;
                int r5 = 1;
                if ((r4 & 1) != 1) goto L5;
                this.f88965e = Collections.unmodifiableList(this.f88965e);
                this.f88964d &= -2;
            L5:
                Type.z(r3, this.f88965e);
                if ((r4 & 2) == 2) goto L9;
                r5 = 0;
            L9:
                Type.A(r3, this.f88966f);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 2;
            L12:
                Type.B(r3, this.f88967g);
                if ((r4 & 8) != 8) goto L15;
                r5 = r5 | 4;
            L15:
                Type.C(r3, this.f88968h);
                if ((r4 & 16) != 16) goto L18;
                r5 = r5 | 8;
            L18:
                Type.D(r3, this.f88969i);
                if ((r4 & 32) != 32) goto L21;
                r5 = r5 | 16;
            L21:
                Type.E(r3, this.f88970j);
                if ((r4 & 64) != 64) goto L24;
                r5 = r5 | 32;
            L24:
                Type.F(r3, this.f88971k);
                if ((r4 & 128) != 128) goto L27;
                r5 = r5 | 64;
            L27:
                Type.G(r3, this.f88972l);
                if ((r4 & 256) != 256) goto L30;
                r5 = r5 | 128;
            L30:
                Type.H(r3, this.f88973m);
                if ((r4 & 512) != 512) goto L33;
                r5 = r5 | 256;
            L33:
                Type.I(r3, this.f88974n);
                if ((r4 & 1024) != 1024) goto L36;
                r5 = r5 | 512;
            L36:
                Type.J(r3, this.f88975o);
                if ((r4 & 2048) != 2048) goto L39;
                r5 = r5 | 1024;
            L39:
                Type.K(r3, this.f88976p);
                if ((r4 & 4096) != 4096) goto L42;
                r5 = r5 | 2048;
            L42:
                Type.L(r3, this.f88977q);
                if ((r4 & 8192) != 8192) goto L45;
                r5 = r5 | 4096;
            L45:
                Type.M(r3, this.f88978r);
                Type.N(r3, r5);
                return r3;
            }

            public Builder v() {
                return w().B(u());
            }

            public Builder z(Type r4) {
                if ((this.f88964d & 2048) == 2048) goto L5;
            L7:
                this.f88976p = r4;
            L8:
                this.f88964d |= 2048;
                return this;
            L5:
                if (this.f88976p == Type.V()) goto L7;
                this.f88976p = Type.w0(this.f88976p).B(r4).u();
                goto L8
            }
        }

        static {
            f88925v = new AnonymousClass1();
            Type r3 = new Type(true);
            f88924u = r3;
            r3.u0();
        }

        /* synthetic */ Type(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ boolean A(Type r3, boolean r4) {
            r3.f88929f = r4;
            return r4;
        }

        static /* synthetic */ int B(Type r3, int r4) {
            r3.f88930g = r4;
            return r4;
        }

        static /* synthetic */ Type C(Type r3, Type r4) {
            r3.f88931h = r4;
            return r4;
        }

        static /* synthetic */ int D(Type r3, int r4) {
            r3.f88932i = r4;
            return r4;
        }

        static /* synthetic */ int E(Type r3, int r4) {
            r3.f88933j = r4;
            return r4;
        }

        static /* synthetic */ int F(Type r3, int r4) {
            r3.f88934k = r4;
            return r4;
        }

        static /* synthetic */ int G(Type r3, int r4) {
            r3.f88935l = r4;
            return r4;
        }

        static /* synthetic */ int H(Type r3, int r4) {
            r3.f88936m = r4;
            return r4;
        }

        static /* synthetic */ Type I(Type r3, Type r4) {
            r3.f88937n = r4;
            return r4;
        }

        static /* synthetic */ int J(Type r3, int r4) {
            r3.f88938o = r4;
            return r4;
        }

        static /* synthetic */ Type K(Type r3, Type r4) {
            r3.f88939p = r4;
            return r4;
        }

        static /* synthetic */ int L(Type r3, int r4) {
            r3.f88940q = r4;
            return r4;
        }

        static /* synthetic */ int M(Type r3, int r4) {
            r3.f88941r = r4;
            return r4;
        }

        static /* synthetic */ int N(Type r3, int r4) {
            r3.f88927d = r4;
            return r4;
        }

        static /* synthetic */ ByteString O(Type r3) {
            return r3.f88926c;
        }

        public static Type V() {
            return f88924u;
        }

        private void u0() {
            this.f88928e = Collections.EMPTY_LIST;
            this.f88929f = false;
            this.f88930g = 0;
            this.f88931h = V();
            this.f88932i = 0;
            this.f88933j = 0;
            this.f88934k = 0;
            this.f88935l = 0;
            this.f88936m = 0;
            this.f88937n = V();
            this.f88938o = 0;
            this.f88939p = V();
            this.f88940q = 0;
            this.f88941r = 0;
        }

        public static Builder v0() {
            return Builder.s();
        }

        public static Builder w0(Type r3) {
            return v0().B(r3);
        }

        static /* synthetic */ List y(Type r3) {
            return r3.f88928e;
        }

        static /* synthetic */ List z(Type r3, List r4) {
            r3.f88928e = r4;
            return r4;
        }

        public Type P() {
            return this.f88939p;
        }

        public int Q() {
            return this.f88940q;
        }

        public Argument R(int r3) {
            return (Argument) this.f88928e.get(r3);
        }

        public int S() {
            return this.f88928e.size();
        }

        public List T() {
            return this.f88928e;
        }

        public int U() {
            return this.f88933j;
        }

        public Type W() {
            return f88924u;
        }

        public int X() {
            return this.f88941r;
        }

        public int Y() {
            return this.f88930g;
        }

        public Type Z() {
            return this.f88931h;
        }

        public int a0() {
            return this.f88932i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r6) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            if ((this.f88927d & 4096) != 4096) goto L5;
            r6.a0(1, this.f88941r);
        L5:
            int r4 = 0;
        L7:
            if (r4 >= this.f88928e.size()) goto L10;
            r6.d0(2, (MessageLite) this.f88928e.get(r4));
            r4 = r4 + 1;
            goto L7
        L10:
            if ((this.f88927d & 1) != 1) goto L13;
            r6.L(3, this.f88929f);
        L13:
            if ((this.f88927d & 2) != 2) goto L16;
            r6.a0(4, this.f88930g);
        L16:
            if ((this.f88927d & 4) != 4) goto L19;
            r6.d0(5, this.f88931h);
        L19:
            if ((this.f88927d & 16) != 16) goto L22;
            r6.a0(6, this.f88933j);
        L22:
            if ((this.f88927d & 32) != 32) goto L25;
            r6.a0(7, this.f88934k);
        L25:
            if ((this.f88927d & 8) != 8) goto L28;
            r6.a0(8, this.f88932i);
        L28:
            if ((this.f88927d & 64) != 64) goto L31;
            r6.a0(9, this.f88935l);
        L31:
            if ((this.f88927d & 256) != 256) goto L34;
            r6.d0(10, this.f88937n);
        L34:
            if ((this.f88927d & 512) != 512) goto L37;
            r6.a0(11, this.f88938o);
        L37:
            if ((this.f88927d & 128) != 128) goto L40;
            r6.a0(12, this.f88936m);
        L40:
            if ((this.f88927d & 1024) != 1024) goto L43;
            r6.d0(13, this.f88939p);
        L43:
            if ((this.f88927d & 2048) != 2048) goto L45;
            r6.a0(14, this.f88940q);
        L45:
            r3.a(200, r6);
            r6.i0(this.f88926c);
        }

        public boolean b0() {
            return this.f88929f;
        }

        public Type c0() {
            return this.f88937n;
        }

        public int d0() {
            return this.f88938o;
        }

        public int e0() {
            return this.f88936m;
        }

        public int f0() {
            return this.f88934k;
        }

        public int g0() {
            return this.f88935l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return W();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88925v;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88943t;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f88927d & 4096) != 4096) goto L8;
            int r5 = CodedOutputStream.o(1, this.f88941r);
        L10:
            if (r4 >= this.f88928e.size()) goto L13;
            r5 = r5 + CodedOutputStream.s(2, (MessageLite) this.f88928e.get(r4));
            r4 = r4 + 1;
            goto L10
        L13:
            if ((this.f88927d & 1) != 1) goto L16;
            r5 = r5 + CodedOutputStream.a(3, this.f88929f);
        L16:
            if ((this.f88927d & 2) != 2) goto L19;
            r5 = r5 + CodedOutputStream.o(4, this.f88930g);
        L19:
            if ((this.f88927d & 4) != 4) goto L22;
            r5 = r5 + CodedOutputStream.s(5, this.f88931h);
        L22:
            if ((this.f88927d & 16) != 16) goto L25;
            r5 = r5 + CodedOutputStream.o(6, this.f88933j);
        L25:
            if ((this.f88927d & 32) != 32) goto L28;
            r5 = r5 + CodedOutputStream.o(7, this.f88934k);
        L28:
            if ((this.f88927d & 8) != 8) goto L31;
            r5 = r5 + CodedOutputStream.o(8, this.f88932i);
        L31:
            if ((this.f88927d & 64) != 64) goto L34;
            r5 = r5 + CodedOutputStream.o(9, this.f88935l);
        L34:
            if ((this.f88927d & 256) != 256) goto L37;
            r5 = r5 + CodedOutputStream.s(10, this.f88937n);
        L37:
            if ((this.f88927d & 512) != 512) goto L40;
            r5 = r5 + CodedOutputStream.o(11, this.f88938o);
        L40:
            if ((this.f88927d & 128) != 128) goto L43;
            r5 = r5 + CodedOutputStream.o(12, this.f88936m);
        L43:
            if ((this.f88927d & 1024) != 1024) goto L46;
            r5 = r5 + CodedOutputStream.s(13, this.f88939p);
        L46:
            if ((this.f88927d & 2048) != 2048) goto L48;
            r5 = r5 + CodedOutputStream.o(14, this.f88940q);
        L48:
            int r6 = (r5 + r()) + this.f88926c.size();
            this.f88943t = r6;
            return r6;
        L8:
            r5 = 0;
            goto L10
        }

        public boolean h0() {
            if ((this.f88927d & 1024) != 1024) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean i0() {
            if ((this.f88927d & 2048) != 2048) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88942s;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L8;
            return false;
        L8:
            int r4 = 0;
        L10:
            if (r4 >= S()) goto L17;
            if (R(r4).isInitialized() == false) goto L13;
            r4 = r4 + 1;
            goto L10
        L13:
            this.f88942s = 0;
            return false;
        L17:
            if (m0() == false) goto L23;
            if (Z().isInitialized() == true) goto L23;
            this.f88942s = 0;
            return false;
        L23:
            if (p0() == false) goto L29;
            if (c0().isInitialized() == true) goto L29;
            this.f88942s = 0;
            return false;
        L29:
            if (h0() == false) goto L35;
            if (P().isInitialized() == true) goto L35;
            this.f88942s = 0;
            return false;
        L35:
            if (q() == true) goto L38;
            this.f88942s = 0;
            return false;
        L38:
            this.f88942s = 1;
            return true;
        }

        public boolean j0() {
            if ((this.f88927d & 16) != 16) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean k0() {
            if ((this.f88927d & 4096) != 4096) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean l0() {
            if ((this.f88927d & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean m0() {
            if ((this.f88927d & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean n0() {
            if ((this.f88927d & 8) != 8) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return x0();
        }

        public boolean o0() {
            if ((this.f88927d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean p0() {
            if ((this.f88927d & 256) != 256) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean q0() {
            if ((this.f88927d & 512) != 512) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean r0() {
            if ((this.f88927d & 128) != 128) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean s0() {
            if ((this.f88927d & 32) != 32) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean t0() {
            if ((this.f88927d & 64) != 64) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return y0();
        }

        public Builder x0() {
            return v0();
        }

        public Builder y0() {
            return w0(this);
        }

        /* synthetic */ Type(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Type(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f88942s = -1;
            this.f88943t = -1;
            this.f88926c = r3.i();
        }

        private Type(boolean r3) {
            this.f88942s = -1;
            this.f88943t = -1;
            this.f88926c = ByteString.f89396a;
        }

        private Type(CodedInputStream r9, ExtensionRegistryLite r10) {
            this.f88942s = -1;
            this.f88943t = -1;
            u0();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            boolean r6 = false;
        L3:
            if (r5 == true) goto L63;
            int r7 = r9.K();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            Builder r8 = null;
            switch(r7) {
                case 0: goto L8;
                case 8: goto L48;
                case 18: goto L45;
                case 24: goto L44;
                case 32: goto L43;
                case 42: goto L37;
                case 48: goto L35;
                case 56: goto L34;
                case 64: goto L33;
                case 72: goto L32;
                case 82: goto L26;
                case 88: goto L24;
                case 96: goto L23;
                case 106: goto L17;
                case 112: goto L15;
                default: goto L7;
            };     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
        L8:
            r5 = true;
            goto L3
        L15:
            this.f88927d |= 2048;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88940q = r9.s();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L17:
            if ((this.f88927d & 1024) != 1024) goto L19;
            r8 = this.f88939p.y0();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
        L19:
            Type r11 = (Type) r9.u(f88925v, r10);     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88939p = r11;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            if (r8 == null) goto L22;
            r8.B(r11);     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88939p = r8.u();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
        L22:
            this.f88927d |= 1024;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L23:
            this.f88927d |= 128;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88936m = r9.s();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L24:
            this.f88927d |= 512;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88938o = r9.s();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L26:
            if ((this.f88927d & 256) != 256) goto L28;
            r8 = this.f88937n.y0();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
        L28:
            Type r12 = (Type) r9.u(f88925v, r10);     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88937n = r12;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            if (r8 == null) goto L31;
            r8.B(r12);     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88937n = r8.u();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
        L31:
            this.f88927d |= 256;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L32:
            this.f88927d |= 64;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88935l = r9.s();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L33:
            this.f88927d |= 8;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88932i = r9.s();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L34:
            this.f88927d |= 32;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88934k = r9.s();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L35:
            this.f88927d |= 16;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88933j = r9.s();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L37:
            if ((this.f88927d & 4) != 4) goto L39;
            r8 = this.f88931h.y0();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
        L39:
            Type r13 = (Type) r9.u(f88925v, r10);     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88931h = r13;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            if (r8 == null) goto L42;
            r8.B(r13);     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88931h = r8.u();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
        L42:
            this.f88927d |= 4;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L43:
            this.f88927d |= 2;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88930g = r9.s();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L44:
            this.f88927d |= 1;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88929f = r9.k();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L45:
            if (r6 == true) goto L47;
            this.f88928e = new ArrayList();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            r6 = true;
        L47:
            this.f88928e.add(r9.u(Argument.f88945j, r10));     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L48:
            this.f88927d |= 4096;     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            this.f88941r = r9.s();     // Catch: Throwable -> L9 IOException -> L11 InvalidProtocolBufferException -> L13
            goto L3
        L7:
            if (n(r9, r4, r10, r7) == true) goto L3;
        L9:
            th = move-exception;
            if (r6 != true) goto L76;
            this.f88928e = Collections.unmodifiableList(this.f88928e);
        L76:
            r4.I();     // Catch: IOException -> L73 Throwable -> L58
        L58:
            th = move-exception;
            this.f88926c = r3.k();
            throw th;
        L57:
            this.f88926c = r3.k();
            j();
            throw th;
        L13:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L9
        L11:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L9
        L63:
            if (r6 != true) goto L78;
            this.f88928e = Collections.unmodifiableList(this.f88928e);
        L78:
            r4.I();     // Catch: IOException -> L72 Throwable -> L67
        L67:
            th = move-exception;
            this.f88926c = r3.k();
            throw th;
        L66:
            this.f88926c = r3.k();
            j();
        }
    }

    public static final class TypeAlias extends GeneratedMessageLite.ExtendableMessage<TypeAlias> implements TypeAliasOrBuilder {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final TypeAlias f88979p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static Parser f88980q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f88981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88982d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88983e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f88984f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List f88985g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Type f88986h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f88987i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Type f88988j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f88989k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List f88990l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List f88991m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private byte f88992n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f88993o;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeAlias, Builder> implements TypeAliasOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f88994d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f88995e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f88996f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private List f88997g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private Type f88998h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f88999i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private Type f89000j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private int f89001k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private List f89002l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private List f89003m;

            private Builder() {
                this.f88995e = 6;
                List r3 = Collections.EMPTY_LIST;
                this.f88997g = r3;
                this.f88998h = Type.V();
                this.f89000j = Type.V();
                this.f89002l = r3;
                this.f89003m = r3;
                A();
            }

            private void A() {
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
                if ((this.f88994d & 128) == 128) goto L6;
                this.f89002l = new ArrayList(this.f89002l);
                this.f88994d |= 128;
                return;
            }

            private void y() {
                if ((this.f88994d & 4) == 4) goto L6;
                this.f88997g = new ArrayList(this.f88997g);
                this.f88994d |= 4;
                return;
            }

            private void z() {
                if ((this.f88994d & 256) == 256) goto L6;
                this.f89003m = new ArrayList(this.f89003m);
                this.f88994d |= 256;
                return;
            }

            public Builder B(Type r4) {
                if ((this.f88994d & 32) == 32) goto L5;
            L7:
                this.f89000j = r4;
            L8:
                this.f88994d |= 32;
                return this;
            L5:
                if (this.f89000j == Type.V()) goto L7;
                this.f89000j = Type.w0(this.f89000j).B(r4).u();
                goto L8
            }

            public Builder C(TypeAlias r3) {
                if (r3 != TypeAlias.P()) goto L6;
                return this;
            L6:
                if (r3.d0() == false) goto L9;
                G(r3.T());
            L9:
                if (r3.e0() == false) goto L12;
                J(r3.U());
            L12:
                if (TypeAlias.A(r3).isEmpty() == true) goto L18;
                if (this.f88997g.isEmpty() == false) goto L16;
                this.f88997g = TypeAlias.A(r3);
                this.f88994d &= -5;
                goto L18
            L16:
                y();
                this.f88997g.addAll(TypeAlias.A(r3));
            L18:
                if (r3.f0() == false) goto L21;
                E(r3.Y());
            L21:
                if (r3.g0() == false) goto L24;
                K(r3.Z());
            L24:
                if (r3.b0() == false) goto L27;
                B(r3.R());
            L27:
                if (r3.c0() == false) goto L30;
                F(r3.S());
            L30:
                if (TypeAlias.G(r3).isEmpty() == true) goto L36;
                if (this.f89002l.isEmpty() == false) goto L34;
                this.f89002l = TypeAlias.G(r3);
                this.f88994d &= -129;
                goto L36
            L34:
                x();
                this.f89002l.addAll(TypeAlias.G(r3));
            L36:
                if (TypeAlias.I(r3).isEmpty() == false) goto L38;
            L41:
                r(r3);
                l(i().d(TypeAlias.L(r3)));
                return this;
            L38:
                if (this.f89003m.isEmpty() == false) goto L40;
                this.f89003m = TypeAlias.I(r3);
                this.f88994d &= -257;
                goto L41
            L40:
                z();
                this.f89003m.addAll(TypeAlias.I(r3));
                goto L41
            }

            public Builder D(CodedInputStream r3, ExtensionRegistryLite r4) {
                TypeAlias r5 = null;
                TypeAlias r6 = (TypeAlias) TypeAlias.f88980q.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                C(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                TypeAlias r7 = (TypeAlias) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                C(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder E(Type r4) {
                if ((this.f88994d & 8) == 8) goto L5;
            L7:
                this.f88998h = r4;
            L8:
                this.f88994d |= 8;
                return this;
            L5:
                if (this.f88998h == Type.V()) goto L7;
                this.f88998h = Type.w0(this.f88998h).B(r4).u();
                goto L8
            }

            public Builder F(int r3) {
                this.f88994d |= 64;
                this.f89001k = r3;
                return this;
            }

            public Builder G(int r3) {
                this.f88994d |= 1;
                this.f88995e = r3;
                return this;
            }

            public Builder J(int r3) {
                this.f88994d |= 2;
                this.f88996f = r3;
                return this;
            }

            public Builder K(int r3) {
                this.f88994d |= 16;
                this.f88999i = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return D(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return D(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return C((TypeAlias) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public TypeAlias t() {
                TypeAlias r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public TypeAlias u() {
                TypeAlias r3 = new TypeAlias(this, null);
                int r4 = this.f88994d;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                TypeAlias.y(r3, this.f88995e);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                TypeAlias.z(r3, this.f88996f);
                if ((this.f88994d & 4) != 4) goto L12;
                this.f88997g = Collections.unmodifiableList(this.f88997g);
                this.f88994d &= -5;
            L12:
                TypeAlias.B(r3, this.f88997g);
                if ((r4 & 8) != 8) goto L15;
                r5 = r5 | 4;
            L15:
                TypeAlias.C(r3, this.f88998h);
                if ((r4 & 16) != 16) goto L18;
                r5 = r5 | 8;
            L18:
                TypeAlias.D(r3, this.f88999i);
                if ((r4 & 32) != 32) goto L21;
                r5 = r5 | 16;
            L21:
                TypeAlias.E(r3, this.f89000j);
                if ((r4 & 64) != 64) goto L24;
                r5 = r5 | 32;
            L24:
                TypeAlias.F(r3, this.f89001k);
                if ((this.f88994d & 128) != 128) goto L27;
                this.f89002l = Collections.unmodifiableList(this.f89002l);
                this.f88994d &= -129;
            L27:
                TypeAlias.H(r3, this.f89002l);
                if ((this.f88994d & 256) != 256) goto L30;
                this.f89003m = Collections.unmodifiableList(this.f89003m);
                this.f88994d &= -257;
            L30:
                TypeAlias.J(r3, this.f89003m);
                TypeAlias.K(r3, r5);
                return r3;
            }

            public Builder v() {
                return w().C(u());
            }
        }

        static {
            f88980q = new AnonymousClass1();
            TypeAlias r3 = new TypeAlias(true);
            f88979p = r3;
            r3.h0();
        }

        /* synthetic */ TypeAlias(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ List A(TypeAlias r3) {
            return r3.f88985g;
        }

        static /* synthetic */ List B(TypeAlias r3, List r4) {
            r3.f88985g = r4;
            return r4;
        }

        static /* synthetic */ Type C(TypeAlias r3, Type r4) {
            r3.f88986h = r4;
            return r4;
        }

        static /* synthetic */ int D(TypeAlias r3, int r4) {
            r3.f88987i = r4;
            return r4;
        }

        static /* synthetic */ Type E(TypeAlias r3, Type r4) {
            r3.f88988j = r4;
            return r4;
        }

        static /* synthetic */ int F(TypeAlias r3, int r4) {
            r3.f88989k = r4;
            return r4;
        }

        static /* synthetic */ List G(TypeAlias r3) {
            return r3.f88990l;
        }

        static /* synthetic */ List H(TypeAlias r3, List r4) {
            r3.f88990l = r4;
            return r4;
        }

        static /* synthetic */ List I(TypeAlias r3) {
            return r3.f88991m;
        }

        static /* synthetic */ List J(TypeAlias r3, List r4) {
            r3.f88991m = r4;
            return r4;
        }

        static /* synthetic */ int K(TypeAlias r3, int r4) {
            r3.f88982d = r4;
            return r4;
        }

        static /* synthetic */ ByteString L(TypeAlias r3) {
            return r3.f88981c;
        }

        public static TypeAlias P() {
            return f88979p;
        }

        private void h0() {
            this.f88983e = 6;
            this.f88984f = 0;
            List r3 = Collections.EMPTY_LIST;
            this.f88985g = r3;
            this.f88986h = Type.V();
            this.f88987i = 0;
            this.f88988j = Type.V();
            this.f88989k = 0;
            this.f88990l = r3;
            this.f88991m = r3;
        }

        public static Builder i0() {
            return Builder.s();
        }

        public static Builder j0(TypeAlias r3) {
            return i0().C(r3);
        }

        public static TypeAlias l0(InputStream r3, ExtensionRegistryLite r4) {
            return (TypeAlias) f88980q.a(r3, r4);
        }

        static /* synthetic */ int y(TypeAlias r3, int r4) {
            r3.f88983e = r4;
            return r4;
        }

        static /* synthetic */ int z(TypeAlias r3, int r4) {
            r3.f88984f = r4;
            return r4;
        }

        public Annotation M(int r3) {
            return (Annotation) this.f88990l.get(r3);
        }

        public int N() {
            return this.f88990l.size();
        }

        public List O() {
            return this.f88990l;
        }

        public TypeAlias Q() {
            return f88979p;
        }

        public Type R() {
            return this.f88988j;
        }

        public int S() {
            return this.f88989k;
        }

        public int T() {
            return this.f88983e;
        }

        public int U() {
            return this.f88984f;
        }

        public TypeParameter V(int r3) {
            return (TypeParameter) this.f88985g.get(r3);
        }

        public int W() {
            return this.f88985g.size();
        }

        public List X() {
            return this.f88985g;
        }

        public Type Y() {
            return this.f88986h;
        }

        public int Z() {
            return this.f88987i;
        }

        public List a0() {
            return this.f88991m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r6) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            if ((this.f88982d & 1) != 1) goto L6;
            r6.a0(1, this.f88983e);
        L6:
            if ((this.f88982d & 2) != 2) goto L8;
            r6.a0(2, this.f88984f);
        L8:
            int r4 = 0;
            int r5 = 0;
        L10:
            if (r5 >= this.f88985g.size()) goto L13;
            r6.d0(3, (MessageLite) this.f88985g.get(r5));
            r5 = r5 + 1;
            goto L10
        L13:
            if ((this.f88982d & 4) != 4) goto L16;
            r6.d0(4, this.f88986h);
        L16:
            if ((this.f88982d & 8) != 8) goto L19;
            r6.a0(5, this.f88987i);
        L19:
            if ((this.f88982d & 16) != 16) goto L22;
            r6.d0(6, this.f88988j);
        L22:
            if ((this.f88982d & 32) != 32) goto L24;
            r6.a0(7, this.f88989k);
        L24:
            int r7 = 0;
        L26:
            if (r7 >= this.f88990l.size()) goto L29;
            r6.d0(8, (MessageLite) this.f88990l.get(r7));
            r7 = r7 + 1;
        L29:
            if (r4 >= this.f88991m.size()) goto L31;
            r6.a0(31, ((Integer) this.f88991m.get(r4)).intValue());
            r4 = r4 + 1;
            goto L29
        L31:
            r3.a(200, r6);
            r6.i0(this.f88981c);
        }

        public boolean b0() {
            if ((this.f88982d & 16) != 16) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean c0() {
            if ((this.f88982d & 32) != 32) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean d0() {
            if ((this.f88982d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean e0() {
            if ((this.f88982d & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean f0() {
            if ((this.f88982d & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean g0() {
            if ((this.f88982d & 8) != 8) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return Q();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f88980q;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f88993o;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f88982d & 1) != 1) goto L8;
            int r5 = CodedOutputStream.o(1, this.f88983e);
        L10:
            if ((this.f88982d & 2) != 2) goto L12;
            r5 = r5 + CodedOutputStream.o(2, this.f88984f);
        L12:
            int r6 = 0;
        L14:
            if (r6 >= this.f88985g.size()) goto L17;
            r5 = r5 + CodedOutputStream.s(3, (MessageLite) this.f88985g.get(r6));
            r6 = r6 + 1;
            goto L14
        L17:
            if ((this.f88982d & 4) != 4) goto L20;
            r5 = r5 + CodedOutputStream.s(4, this.f88986h);
        L20:
            if ((this.f88982d & 8) != 8) goto L23;
            r5 = r5 + CodedOutputStream.o(5, this.f88987i);
        L23:
            if ((this.f88982d & 16) != 16) goto L26;
            r5 = r5 + CodedOutputStream.s(6, this.f88988j);
        L26:
            if ((this.f88982d & 32) != 32) goto L28;
            r5 = r5 + CodedOutputStream.o(7, this.f88989k);
        L28:
            int r7 = 0;
        L30:
            if (r7 >= this.f88990l.size()) goto L32;
            r5 = r5 + CodedOutputStream.s(8, (MessageLite) this.f88990l.get(r7));
            r7 = r7 + 1;
            goto L30
        L32:
            int r8 = 0;
        L34:
            if (r4 >= this.f88991m.size()) goto L36;
            r8 = r8 + CodedOutputStream.p(((Integer) this.f88991m.get(r4)).intValue());
            r4 = r4 + 1;
            goto L34
        L36:
            int r9 = (((r5 + r8) + (a0().size() * 2)) + r()) + this.f88981c.size();
            this.f88993o = r9;
            return r9;
        L8:
            r5 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f88992n;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L9;
            return false;
        L9:
            if (e0() == true) goto L12;
            this.f88992n = 0;
            return false;
        L12:
            int r4 = 0;
        L14:
            if (r4 >= W()) goto L21;
            if (V(r4).isInitialized() == false) goto L17;
            r4 = r4 + 1;
            goto L14
        L17:
            this.f88992n = 0;
            return false;
        L21:
            if (f0() == false) goto L27;
            if (Y().isInitialized() == true) goto L27;
            this.f88992n = 0;
            return false;
        L27:
            if (b0() == true) goto L29;
        L32:
            int r5 = 0;
        L34:
            if (r5 >= N()) goto L41;
            if (M(r5).isInitialized() == false) goto L37;
            r5 = r5 + 1;
            goto L34
        L37:
            this.f88992n = 0;
            return false;
        L41:
            if (q() == true) goto L44;
            this.f88992n = 0;
            return false;
        L44:
            this.f88992n = 1;
            return true;
        L29:
            if (R().isInitialized() == true) goto L32;
            this.f88992n = 0;
            return false;
        }

        public Builder k0() {
            return i0();
        }

        public Builder m0() {
            return j0(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return k0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return m0();
        }

        /* synthetic */ TypeAlias(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private TypeAlias(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f88992n = -1;
            this.f88993o = -1;
            this.f88981c = r3.i();
        }

        private TypeAlias(boolean r3) {
            this.f88992n = -1;
            this.f88993o = -1;
            this.f88981c = ByteString.f89396a;
        }

        private TypeAlias(CodedInputStream r12, ExtensionRegistryLite r13) {
            this.f88992n = -1;
            this.f88993o = -1;
            h0();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            int r6 = 0;
        L4:
            if (r5 == true) goto L77;
            int r8 = r12.K();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            Type.Builder r9 = null;
            switch(r8) {
                case 0: goto L9;
                case 8: goto L54;
                case 16: goto L53;
                case 26: goto L50;
                case 34: goto L43;
                case 40: goto L41;
                case 50: goto L35;
                case 56: goto L33;
                case 66: goto L30;
                case 248: goto L26;
                case 250: goto L16;
                default: goto L8;
            };     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L9:
            r5 = true;
            goto L4
        L16:
            int r10 = r12.j(r12.A());     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if ((r6 & 256) == 256) goto L22;
            if (r12.e() <= 0) goto L22;
            this.f88991m = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6 | 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L22:
            if (r12.e() <= 0) goto L24;
            this.f88991m.add(Integer.valueOf(r12.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L22
        L24:
            r12.i(r10);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L26:
            if ((r6 & 256) == 256) goto L28;
            this.f88991m = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6 | 256;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L28:
            this.f88991m.add(Integer.valueOf(r12.s()));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L30:
            if ((r6 & 128) == 128) goto L32;
            this.f88990l = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6 | 128;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L32:
            this.f88990l.add(r12.u(Annotation.f88564i, r13));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L33:
            this.f88982d |= 32;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88989k = r12.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L35:
            if ((this.f88982d & 16) != 16) goto L37;
            r9 = this.f88988j.y0();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L37:
            Type r11 = (Type) r12.u(Type.f88925v, r13);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88988j = r11;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r9 == null) goto L40;
            r9.B(r11);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88988j = r9.u();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L40:
            this.f88982d |= 16;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L41:
            this.f88982d |= 8;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88987i = r12.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L43:
            if ((this.f88982d & 4) != 4) goto L45;
            r9 = this.f88986h.y0();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L45:
            Type r14 = (Type) r12.u(Type.f88925v, r13);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88986h = r14;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            if (r9 == null) goto L48;
            r9.B(r14);     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88986h = r9.u();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L48:
            this.f88982d |= 4;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L50:
            if ((r6 & 4) == 4) goto L52;
            this.f88985g = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            r6 = r6 | 4;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
        L52:
            this.f88985g.add(r12.u(TypeParameter.f89005o, r13));     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L53:
            this.f88982d |= 2;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88984f = r12.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L54:
            this.f88982d |= 1;     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            this.f88983e = r12.s();     // Catch: Throwable -> L10 IOException -> L12 InvalidProtocolBufferException -> L14
            goto L4
        L8:
            if (n(r12, r4, r13, r8) == true) goto L4;
        L10:
            th = move-exception;
            if ((r6 & 4) != 4) goto L64;
            this.f88985g = Collections.unmodifiableList(this.f88985g);
        L64:
            if ((r6 & 128) != 128) goto L67;
            this.f88990l = Collections.unmodifiableList(this.f88990l);
        L67:
            if ((r6 & 256) != 256) goto L95;
            this.f88991m = Collections.unmodifiableList(this.f88991m);
        L95:
            r4.I();     // Catch: IOException -> L93 Throwable -> L71
        L71:
            th = move-exception;
            this.f88981c = r3.k();
            throw th;
        L70:
            this.f88981c = r3.k();
            j();
            throw th;
        L14:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L10
        L12:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L10
        L77:
            if ((r6 & 4) != 4) goto L80;
            this.f88985g = Collections.unmodifiableList(this.f88985g);
        L80:
            if ((r6 & 128) != 128) goto L83;
            this.f88990l = Collections.unmodifiableList(this.f88990l);
        L83:
            if ((r6 & 256) != 256) goto L98;
            this.f88991m = Collections.unmodifiableList(this.f88991m);
        L98:
            r4.I();     // Catch: IOException -> L92 Throwable -> L87
        L87:
            th = move-exception;
            this.f88981c = r3.k();
            throw th;
        L86:
            this.f88981c = r3.k();
            j();
        }
    }

    public interface TypeAliasOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface TypeOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final class TypeParameter extends GeneratedMessageLite.ExtendableMessage<TypeParameter> implements TypeParameterOrBuilder {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final TypeParameter f89004n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static Parser f89005o;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f89006c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f89007d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89008e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f89009f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f89010g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Variance f89011h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List f89012i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f89013j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f89014k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private byte f89015l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f89016m;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeParameter, Builder> implements TypeParameterOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f89017d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f89018e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f89019f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private boolean f89020g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private Variance f89021h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private List f89022i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private List f89023j;

            private Builder() {
                this.f89021h = Variance.f89026d;
                List r3 = Collections.EMPTY_LIST;
                this.f89022i = r3;
                this.f89023j = r3;
                z();
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
                if ((this.f89017d & 32) == 32) goto L6;
                this.f89023j = new ArrayList(this.f89023j);
                this.f89017d |= 32;
                return;
            }

            private void y() {
                if ((this.f89017d & 16) == 16) goto L6;
                this.f89022i = new ArrayList(this.f89022i);
                this.f89017d |= 16;
                return;
            }

            private void z() {
            }

            public Builder A(TypeParameter r3) {
                if (r3 != TypeParameter.I()) goto L6;
                return this;
            L6:
                if (r3.S() == false) goto L9;
                C(r3.K());
            L9:
                if (r3.T() == false) goto L12;
                D(r3.L());
            L12:
                if (r3.U() == false) goto L15;
                E(r3.M());
            L15:
                if (r3.V() == false) goto L18;
                F(r3.R());
            L18:
                if (TypeParameter.C(r3).isEmpty() == true) goto L24;
                if (this.f89022i.isEmpty() == false) goto L22;
                this.f89022i = TypeParameter.C(r3);
                this.f89017d &= -17;
                goto L24
            L22:
                y();
                this.f89022i.addAll(TypeParameter.C(r3));
            L24:
                if (TypeParameter.E(r3).isEmpty() == false) goto L26;
            L29:
                r(r3);
                l(i().d(TypeParameter.H(r3)));
                return this;
            L26:
                if (this.f89023j.isEmpty() == false) goto L28;
                this.f89023j = TypeParameter.E(r3);
                this.f89017d &= -33;
                goto L29
            L28:
                x();
                this.f89023j.addAll(TypeParameter.E(r3));
                goto L29
            }

            public Builder B(CodedInputStream r3, ExtensionRegistryLite r4) {
                TypeParameter r5 = null;
                TypeParameter r6 = (TypeParameter) TypeParameter.f89005o.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                A(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                TypeParameter r7 = (TypeParameter) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                A(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder C(int r3) {
                this.f89017d |= 1;
                this.f89018e = r3;
                return this;
            }

            public Builder D(int r3) {
                this.f89017d |= 2;
                this.f89019f = r3;
                return this;
            }

            public Builder E(boolean r3) {
                this.f89017d |= 4;
                this.f89020g = r3;
                return this;
            }

            public Builder F(Variance r3) {
                r3.getClass();
                this.f89017d |= 8;
                this.f89021h = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return B(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return B(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return A((TypeParameter) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public TypeParameter t() {
                TypeParameter r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public TypeParameter u() {
                TypeParameter r3 = new TypeParameter(this, null);
                int r4 = this.f89017d;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                TypeParameter.y(r3, this.f89018e);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                TypeParameter.z(r3, this.f89019f);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 4;
            L12:
                TypeParameter.A(r3, this.f89020g);
                if ((r4 & 8) != 8) goto L15;
                r5 = r5 | 8;
            L15:
                TypeParameter.B(r3, this.f89021h);
                if ((this.f89017d & 16) != 16) goto L18;
                this.f89022i = Collections.unmodifiableList(this.f89022i);
                this.f89017d &= -17;
            L18:
                TypeParameter.D(r3, this.f89022i);
                if ((this.f89017d & 32) != 32) goto L21;
                this.f89023j = Collections.unmodifiableList(this.f89023j);
                this.f89017d &= -33;
            L21:
                TypeParameter.F(r3, this.f89023j);
                TypeParameter.G(r3, r5);
                return r3;
            }

            public Builder v() {
                return w().A(u());
            }
        }

        public static final enum Variance extends Enum<Variance> implements Internal.EnumLite {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final Variance f89024b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final Variance f89025c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final Variance f89026d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static Internal.EnumLiteMap f89027e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ Variance[] f89028f = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f89029a;

            static {
                Variance r3 = new Variance(HlsMediaPlaylist.Interstitial.SNAP_TYPE_IN, 0, 0, 0);
                f89024b = r3;
                Variance r4 = new Variance(HlsMediaPlaylist.Interstitial.SNAP_TYPE_OUT, 1, 1, 1);
                f89025c = r4;
                Variance r5 = new Variance("INV", 2, 2, 2);
                f89026d = r5;
                f89028f = new Variance[]{r3, r4, r5};
                f89027e = new AnonymousClass1();
            }

            private Variance(String r3, int r4, int r5, int r6) {
                super(r3, r4);
                this.f89029a = r6;
            }

            public static Variance a(int r3) {
                if (r3 == 0) goto L14;
                if (r3 == 1) goto L12;
                if (r3 == 2) goto L10;
                return null;
            L10:
                return f89026d;
            L12:
                return f89025c;
            L14:
                return f89024b;
            }

            public static Variance valueOf(String r3) {
                return (Variance) Enum.valueOf(Variance.class, r3);
            }

            public static Variance[] values() {
                return (Variance[]) f89028f.clone();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f89029a;
            }
        }

        static {
            f89005o = new AnonymousClass1();
            TypeParameter r3 = new TypeParameter(true);
            f89004n = r3;
            r3.W();
        }

        /* synthetic */ TypeParameter(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ boolean A(TypeParameter r3, boolean r4) {
            r3.f89010g = r4;
            return r4;
        }

        static /* synthetic */ Variance B(TypeParameter r3, Variance r4) {
            r3.f89011h = r4;
            return r4;
        }

        static /* synthetic */ List C(TypeParameter r3) {
            return r3.f89012i;
        }

        static /* synthetic */ List D(TypeParameter r3, List r4) {
            r3.f89012i = r4;
            return r4;
        }

        static /* synthetic */ List E(TypeParameter r3) {
            return r3.f89013j;
        }

        static /* synthetic */ List F(TypeParameter r3, List r4) {
            r3.f89013j = r4;
            return r4;
        }

        static /* synthetic */ int G(TypeParameter r3, int r4) {
            r3.f89007d = r4;
            return r4;
        }

        static /* synthetic */ ByteString H(TypeParameter r3) {
            return r3.f89006c;
        }

        public static TypeParameter I() {
            return f89004n;
        }

        private void W() {
            this.f89008e = 0;
            this.f89009f = 0;
            this.f89010g = false;
            this.f89011h = Variance.f89026d;
            List r3 = Collections.EMPTY_LIST;
            this.f89012i = r3;
            this.f89013j = r3;
        }

        public static Builder X() {
            return Builder.s();
        }

        public static Builder Y(TypeParameter r3) {
            return X().A(r3);
        }

        static /* synthetic */ int y(TypeParameter r3, int r4) {
            r3.f89008e = r4;
            return r4;
        }

        static /* synthetic */ int z(TypeParameter r3, int r4) {
            r3.f89009f = r4;
            return r4;
        }

        public TypeParameter J() {
            return f89004n;
        }

        public int K() {
            return this.f89008e;
        }

        public int L() {
            return this.f89009f;
        }

        public boolean M() {
            return this.f89010g;
        }

        public Type N(int r3) {
            return (Type) this.f89012i.get(r3);
        }

        public int O() {
            return this.f89012i.size();
        }

        public List P() {
            return this.f89013j;
        }

        public List Q() {
            return this.f89012i;
        }

        public Variance R() {
            return this.f89011h;
        }

        public boolean S() {
            if ((this.f89007d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean T() {
            if ((this.f89007d & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean U() {
            if ((this.f89007d & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean V() {
            if ((this.f89007d & 8) != 8) goto L6;
            return true;
        L6:
            return false;
        }

        public Builder Z() {
            return X();
        }

        public Builder a0() {
            return Y(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r6) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            if ((this.f89007d & 1) != 1) goto L6;
            r6.a0(1, this.f89008e);
        L6:
            if ((this.f89007d & 2) != 2) goto L9;
            r6.a0(2, this.f89009f);
        L9:
            if ((this.f89007d & 4) != 4) goto L12;
            r6.L(3, this.f89010g);
        L12:
            if ((this.f89007d & 8) != 8) goto L14;
            r6.S(4, this.f89011h.getNumber());
        L14:
            int r4 = 0;
            int r5 = 0;
        L16:
            if (r5 >= this.f89012i.size()) goto L19;
            r6.d0(5, (MessageLite) this.f89012i.get(r5));
            r5 = r5 + 1;
            goto L16
        L19:
            if (P().size() <= 0) goto L22;
            r6.o0(50);
            r6.o0(this.f89014k);
        L22:
            if (r4 >= this.f89013j.size()) goto L24;
            r6.b0(((Integer) this.f89013j.get(r4)).intValue());
            r4 = r4 + 1;
            goto L22
        L24:
            r3.a(1000, r6);
            r6.i0(this.f89006c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return J();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f89005o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f89016m;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            if ((this.f89007d & 1) != 1) goto L8;
            int r5 = CodedOutputStream.o(1, this.f89008e);
        L10:
            if ((this.f89007d & 2) != 2) goto L13;
            r5 = r5 + CodedOutputStream.o(2, this.f89009f);
        L13:
            if ((this.f89007d & 4) != 4) goto L16;
            r5 = r5 + CodedOutputStream.a(3, this.f89010g);
        L16:
            if ((this.f89007d & 8) != 8) goto L18;
            r5 = r5 + CodedOutputStream.h(4, this.f89011h.getNumber());
        L18:
            int r6 = 0;
        L20:
            if (r6 >= this.f89012i.size()) goto L22;
            r5 = r5 + CodedOutputStream.s(5, (MessageLite) this.f89012i.get(r6));
            r6 = r6 + 1;
            goto L20
        L22:
            int r7 = 0;
        L24:
            if (r4 >= this.f89013j.size()) goto L26;
            r7 = r7 + CodedOutputStream.p(((Integer) this.f89013j.get(r4)).intValue());
            r4 = r4 + 1;
            goto L24
        L26:
            int r8 = r5 + r7;
            if (P().isEmpty() == true) goto L29;
            r8 = (r8 + 1) + CodedOutputStream.p(r7);
        L29:
            this.f89014k = r7;
            int r9 = (r8 + r()) + this.f89006c.size();
            this.f89016m = r9;
            return r9;
        L8:
            r5 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f89015l;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L9;
            return false;
        L9:
            if (S() == true) goto L13;
            this.f89015l = 0;
            return false;
        L13:
            if (T() == true) goto L16;
            this.f89015l = 0;
            return false;
        L16:
            int r4 = 0;
        L18:
            if (r4 >= O()) goto L25;
            if (N(r4).isInitialized() == false) goto L21;
            r4 = r4 + 1;
            goto L18
        L21:
            this.f89015l = 0;
            return false;
        L25:
            if (q() == true) goto L28;
            this.f89015l = 0;
            return false;
        L28:
            this.f89015l = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return Z();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return a0();
        }

        /* synthetic */ TypeParameter(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private TypeParameter(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f89014k = -1;
            this.f89015l = -1;
            this.f89016m = -1;
            this.f89006c = r3.i();
        }

        private TypeParameter(boolean r3) {
            this.f89014k = -1;
            this.f89015l = -1;
            this.f89016m = -1;
            this.f89006c = ByteString.f89396a;
        }

        private TypeParameter(CodedInputStream r12, ExtensionRegistryLite r13) {
            this.f89014k = -1;
            this.f89015l = -1;
            this.f89016m = -1;
            W();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            int r6 = 0;
        L4:
            if (r5 == true) goto L71;
            int r7 = r12.K();     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            if (r7 == 0) goto L21;
            if (r7 != 8) goto L9;
            this.f89007d |= 1;     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            this.f89008e = r12.s();     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            goto L4
        L9:
            if (r7 != 16) goto L11;
            this.f89007d |= 2;     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            this.f89009f = r12.s();     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            goto L4
        L11:
            if (r7 != 24) goto L12;
            this.f89007d |= 4;     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            this.f89010g = r12.k();     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            goto L4
        L12:
            if (r7 != 32) goto L14;
            int r9 = r12.n();     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            Variance r10 = Variance.a(r9);     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            if (r10 == null) goto L47;
            this.f89007d |= 8;     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            this.f89011h = r10;     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            goto L4
        L47:
            r4.o0(r7);     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            r4.o0(r9);     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            goto L4
        L14:
            if (r7 != 42) goto L16;
            if ((r6 & 16) == 16) goto L44;
            this.f89012i = new ArrayList();     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            r6 = r6 | 16;     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
        L44:
            this.f89012i.add(r12.u(Type.f88925v, r13));     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            goto L4
        L16:
            if (r7 != 48) goto L18;
            if ((r6 & 32) == 32) goto L40;
            this.f89013j = new ArrayList();     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            r6 = r6 | 32;     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
        L40:
            this.f89013j.add(Integer.valueOf(r12.s()));     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            goto L4
        L18:
            if (r7 != 50) goto L20;
            int r8 = r12.j(r12.A());     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            if ((r6 & 32) == 32) goto L34;
            if (r12.e() <= 0) goto L34;
            this.f89013j = new ArrayList();     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            r6 = r6 | 32;     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
        L34:
            if (r12.e() <= 0) goto L36;
            this.f89013j.add(Integer.valueOf(r12.s()));     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            goto L34
        L36:
            r12.i(r8);     // Catch: Throwable -> L22 IOException -> L24 InvalidProtocolBufferException -> L26
            goto L4
        L20:
            if (n(r12, r4, r13, r7) == true) goto L4;
        L21:
            r5 = true;
            goto L4
        L22:
            th = move-exception;
            if ((r6 & 16) != 16) goto L61;
            this.f89012i = Collections.unmodifiableList(this.f89012i);
        L61:
            if ((r6 & 32) != 32) goto L87;
            this.f89013j = Collections.unmodifiableList(this.f89013j);
        L87:
            r4.I();     // Catch: IOException -> L84 Throwable -> L65
        L65:
            th = move-exception;
            this.f89006c = r3.k();
            throw th;
        L64:
            this.f89006c = r3.k();
            j();
            throw th;
        L26:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L22
        L24:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L22
        L71:
            if ((r6 & 16) != 16) goto L74;
            this.f89012i = Collections.unmodifiableList(this.f89012i);
        L74:
            if ((r6 & 32) != 32) goto L89;
            this.f89013j = Collections.unmodifiableList(this.f89013j);
        L89:
            r4.I();     // Catch: IOException -> L83 Throwable -> L78
        L78:
            th = move-exception;
            this.f89006c = r3.k();
            throw th;
        L77:
            this.f89006c = r3.k();
            j();
        }
    }

    public interface TypeParameterOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final class TypeTable extends GeneratedMessageLite implements TypeTableOrBuilder {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final TypeTable f89030h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Parser f89031i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f89032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f89033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List f89034d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89035e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f89036f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f89037g;

        public static final class Builder extends GeneratedMessageLite.Builder<TypeTable, Builder> implements TypeTableOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f89038b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private List f89039c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f89040d;

            private Builder() {
                this.f89039c = Collections.EMPTY_LIST;
                this.f89040d = -1;
                t();
            }

            static /* synthetic */ Builder m() {
                return r();
            }

            private static Builder r() {
                return new Builder();
            }

            private void s() {
                if ((this.f89038b & 1) == 1) goto L6;
                this.f89039c = new ArrayList(this.f89039c);
                this.f89038b |= 1;
                return;
            }

            private void t() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return n();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return u((TypeTable) r3);
            }

            public TypeTable n() {
                TypeTable r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public TypeTable o() {
                TypeTable r3 = new TypeTable(this, null);
                int r4 = this.f89038b;
                int r5 = 1;
                if ((r4 & 1) != 1) goto L5;
                this.f89039c = Collections.unmodifiableList(this.f89039c);
                this.f89038b &= -2;
            L5:
                TypeTable.q(r3, this.f89039c);
                if ((r4 & 2) == 2) goto L9;
                r5 = 0;
            L9:
                TypeTable.r(r3, this.f89040d);
                TypeTable.s(r3, r5);
                return r3;
            }

            public Builder q() {
                return r().u(o());
            }

            public Builder u(TypeTable r3) {
                if (r3 != TypeTable.u()) goto L6;
                return this;
            L6:
                if (TypeTable.p(r3).isEmpty() == true) goto L12;
                if (this.f89039c.isEmpty() == false) goto L10;
                this.f89039c = TypeTable.p(r3);
                this.f89038b &= -2;
                goto L12
            L10:
                s();
                this.f89039c.addAll(TypeTable.p(r3));
            L12:
                if (r3.z() == false) goto L14;
                w(r3.v());
            L14:
                l(i().d(TypeTable.t(r3)));
                return this;
            }

            public Builder v(CodedInputStream r3, ExtensionRegistryLite r4) {
                TypeTable r5 = null;
                TypeTable r6 = (TypeTable) TypeTable.f89031i.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                u(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                TypeTable r7 = (TypeTable) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                u(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder w(int r3) {
                this.f89038b |= 2;
                this.f89040d = r3;
                return this;
            }
        }

        static {
            f89031i = new AnonymousClass1();
            TypeTable r3 = new TypeTable(true);
            f89030h = r3;
            r3.A();
        }

        /* synthetic */ TypeTable(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private void A() {
            this.f89034d = Collections.EMPTY_LIST;
            this.f89035e = -1;
        }

        public static Builder B() {
            return Builder.m();
        }

        public static Builder C(TypeTable r3) {
            return B().u(r3);
        }

        static /* synthetic */ List p(TypeTable r3) {
            return r3.f89034d;
        }

        static /* synthetic */ List q(TypeTable r3, List r4) {
            r3.f89034d = r4;
            return r4;
        }

        static /* synthetic */ int r(TypeTable r3, int r4) {
            r3.f89035e = r4;
            return r4;
        }

        static /* synthetic */ int s(TypeTable r3, int r4) {
            r3.f89033c = r4;
            return r4;
        }

        static /* synthetic */ ByteString t(TypeTable r3) {
            return r3.f89032b;
        }

        public static TypeTable u() {
            return f89030h;
        }

        public Builder D() {
            return B();
        }

        public Builder E() {
            return C(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r4) {
            getSerializedSize();
            int r3 = 0;
        L4:
            if (r3 >= this.f89034d.size()) goto L7;
            r4.d0(1, (MessageLite) this.f89034d.get(r3));
            r3 = r3 + 1;
            goto L4
        L7:
            if ((this.f89033c & 1) != 1) goto L9;
            r4.a0(2, this.f89035e);
        L9:
            r4.i0(this.f89032b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f89031i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f89037g;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            int r5 = 0;
        L7:
            if (r4 >= this.f89034d.size()) goto L10;
            r5 = r5 + CodedOutputStream.s(1, (MessageLite) this.f89034d.get(r4));
            r4 = r4 + 1;
            goto L7
        L10:
            if ((this.f89033c & 1) != 1) goto L12;
            r5 = r5 + CodedOutputStream.o(2, this.f89035e);
        L12:
            int r6 = r5 + this.f89032b.size();
            this.f89037g = r6;
            return r6;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f89036f;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L8;
            return false;
        L8:
            int r4 = 0;
        L10:
            if (r4 >= x()) goto L16;
            if (w(r4).isInitialized() == false) goto L13;
            r4 = r4 + 1;
            goto L10
        L13:
            this.f89036f = 0;
            return false;
        L16:
            this.f89036f = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return D();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return E();
        }

        public int v() {
            return this.f89035e;
        }

        public Type w(int r3) {
            return (Type) this.f89034d.get(r3);
        }

        public int x() {
            return this.f89034d.size();
        }

        public List y() {
            return this.f89034d;
        }

        public boolean z() {
            if ((this.f89033c & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        /* synthetic */ TypeTable(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private TypeTable(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f89036f = -1;
            this.f89037g = -1;
            this.f89032b = r3.i();
        }

        private TypeTable(boolean r3) {
            this.f89036f = -1;
            this.f89037g = -1;
            this.f89032b = ByteString.f89396a;
        }

        private TypeTable(CodedInputStream r8, ExtensionRegistryLite r9) {
            this.f89036f = -1;
            this.f89037g = -1;
            A();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            boolean r6 = false;
        L3:
            if (r5 == true) goto L37;
            int r7 = r8.K();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            if (r7 == 0) goto L12;
            if (r7 != 10) goto L9;
            if (r6 == true) goto L22;
            this.f89034d = new ArrayList();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            r6 = true;
        L22:
            this.f89034d.add(r8.u(Type.f88925v, r9));     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            goto L3
        L9:
            if (r7 != 16) goto L11;
            this.f89033c |= 1;     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            this.f89035e = r8.s();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            goto L3
        L11:
            if (n(r8, r4, r9, r7) == true) goto L3;
        L12:
            r5 = true;
            goto L3
        L13:
            th = move-exception;
            if (r6 != true) goto L49;
            this.f89034d = Collections.unmodifiableList(this.f89034d);
        L49:
            r4.I();     // Catch: IOException -> L47 Throwable -> L32
        L32:
            th = move-exception;
            this.f89032b = r3.k();
            throw th;
        L31:
            this.f89032b = r3.k();
            j();
            throw th;
        L17:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L13
        L15:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L13
        L37:
            if (r6 != true) goto L51;
            this.f89034d = Collections.unmodifiableList(this.f89034d);
        L51:
            r4.I();     // Catch: IOException -> L46 Throwable -> L41
        L41:
            th = move-exception;
            this.f89032b = r3.k();
            throw th;
        L40:
            this.f89032b = r3.k();
            j();
        }
    }

    public interface TypeTableOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class ValueParameter extends GeneratedMessageLite.ExtendableMessage<ValueParameter> implements ValueParameterOrBuilder {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final ValueParameter f89041m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static Parser f89042n;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f89043c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f89044d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89045e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f89046f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Type f89047g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f89048h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Type f89049i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f89050j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private byte f89051k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f89052l;

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<ValueParameter, Builder> implements ValueParameterOrBuilder {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f89053d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f89054e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f89055f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Type f89056g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private int f89057h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private Type f89058i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private int f89059j;

            private Builder() {
                this.f89056g = Type.V();
                this.f89058i = Type.V();
                x();
            }

            static /* synthetic */ Builder s() {
                return w();
            }

            private static Builder w() {
                return new Builder();
            }

            private void x() {
            }

            public Builder A(Type r4) {
                if ((this.f89053d & 4) == 4) goto L5;
            L7:
                this.f89056g = r4;
            L8:
                this.f89053d |= 4;
                return this;
            L5:
                if (this.f89056g == Type.V()) goto L7;
                this.f89056g = Type.w0(this.f89056g).B(r4).u();
                goto L8
            }

            public Builder B(Type r4) {
                if ((this.f89053d & 16) == 16) goto L5;
            L7:
                this.f89058i = r4;
            L8:
                this.f89053d |= 16;
                return this;
            L5:
                if (this.f89058i == Type.V()) goto L7;
                this.f89058i = Type.w0(this.f89058i).B(r4).u();
                goto L8
            }

            public Builder C(int r3) {
                this.f89053d |= 1;
                this.f89054e = r3;
                return this;
            }

            public Builder D(int r3) {
                this.f89053d |= 2;
                this.f89055f = r3;
                return this;
            }

            public Builder E(int r3) {
                this.f89053d |= 8;
                this.f89057h = r3;
                return this;
            }

            public Builder F(int r3) {
                this.f89053d |= 32;
                this.f89059j = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return z(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return t();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return z(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return v();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return y((ValueParameter) r3);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.ExtendableBuilder o() {
                return v();
            }

            public ValueParameter t() {
                ValueParameter r3 = u();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public ValueParameter u() {
                ValueParameter r3 = new ValueParameter(this, null);
                int r4 = this.f89053d;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                ValueParameter.y(r3, this.f89054e);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                ValueParameter.z(r3, this.f89055f);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 4;
            L12:
                ValueParameter.A(r3, this.f89056g);
                if ((r4 & 8) != 8) goto L15;
                r5 = r5 | 8;
            L15:
                ValueParameter.B(r3, this.f89057h);
                if ((r4 & 16) != 16) goto L18;
                r5 = r5 | 16;
            L18:
                ValueParameter.C(r3, this.f89058i);
                if ((r4 & 32) != 32) goto L21;
                r5 = r5 | 32;
            L21:
                ValueParameter.D(r3, this.f89059j);
                ValueParameter.E(r3, r5);
                return r3;
            }

            public Builder v() {
                return w().y(u());
            }

            public Builder y(ValueParameter r3) {
                if (r3 != ValueParameter.G()) goto L6;
                return this;
            L6:
                if (r3.O() == false) goto L9;
                C(r3.I());
            L9:
                if (r3.P() == false) goto L12;
                D(r3.J());
            L12:
                if (r3.Q() == false) goto L15;
                A(r3.K());
            L15:
                if (r3.R() == false) goto L18;
                E(r3.L());
            L18:
                if (r3.S() == false) goto L21;
                B(r3.M());
            L21:
                if (r3.T() == false) goto L23;
                F(r3.N());
            L23:
                r(r3);
                l(i().d(ValueParameter.F(r3)));
                return this;
            }

            public Builder z(CodedInputStream r3, ExtensionRegistryLite r4) {
                ValueParameter r5 = null;
                ValueParameter r6 = (ValueParameter) ValueParameter.f89042n.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                y(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                ValueParameter r7 = (ValueParameter) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                y(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }
        }

        static {
            f89042n = new AnonymousClass1();
            ValueParameter r3 = new ValueParameter(true);
            f89041m = r3;
            r3.U();
        }

        /* synthetic */ ValueParameter(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ Type A(ValueParameter r3, Type r4) {
            r3.f89047g = r4;
            return r4;
        }

        static /* synthetic */ int B(ValueParameter r3, int r4) {
            r3.f89048h = r4;
            return r4;
        }

        static /* synthetic */ Type C(ValueParameter r3, Type r4) {
            r3.f89049i = r4;
            return r4;
        }

        static /* synthetic */ int D(ValueParameter r3, int r4) {
            r3.f89050j = r4;
            return r4;
        }

        static /* synthetic */ int E(ValueParameter r3, int r4) {
            r3.f89044d = r4;
            return r4;
        }

        static /* synthetic */ ByteString F(ValueParameter r3) {
            return r3.f89043c;
        }

        public static ValueParameter G() {
            return f89041m;
        }

        private void U() {
            this.f89045e = 0;
            this.f89046f = 0;
            this.f89047g = Type.V();
            this.f89048h = 0;
            this.f89049i = Type.V();
            this.f89050j = 0;
        }

        public static Builder V() {
            return Builder.s();
        }

        public static Builder W(ValueParameter r3) {
            return V().y(r3);
        }

        static /* synthetic */ int y(ValueParameter r3, int r4) {
            r3.f89045e = r4;
            return r4;
        }

        static /* synthetic */ int z(ValueParameter r3, int r4) {
            r3.f89046f = r4;
            return r4;
        }

        public ValueParameter H() {
            return f89041m;
        }

        public int I() {
            return this.f89045e;
        }

        public int J() {
            return this.f89046f;
        }

        public Type K() {
            return this.f89047g;
        }

        public int L() {
            return this.f89048h;
        }

        public Type M() {
            return this.f89049i;
        }

        public int N() {
            return this.f89050j;
        }

        public boolean O() {
            if ((this.f89044d & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean P() {
            if ((this.f89044d & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean Q() {
            if ((this.f89044d & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean R() {
            if ((this.f89044d & 8) != 8) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean S() {
            if ((this.f89044d & 16) != 16) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean T() {
            if ((this.f89044d & 32) != 32) goto L6;
            return true;
        L6:
            return false;
        }

        public Builder X() {
            return V();
        }

        public Builder Y() {
            return W(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r5) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage.ExtensionWriter r3 = w();
            if ((this.f89044d & 1) != 1) goto L6;
            r5.a0(1, this.f89045e);
        L6:
            if ((this.f89044d & 2) != 2) goto L9;
            r5.a0(2, this.f89046f);
        L9:
            if ((this.f89044d & 4) != 4) goto L12;
            r5.d0(3, this.f89047g);
        L12:
            if ((this.f89044d & 16) != 16) goto L15;
            r5.d0(4, this.f89049i);
        L15:
            if ((this.f89044d & 8) != 8) goto L18;
            r5.a0(5, this.f89048h);
        L18:
            if ((this.f89044d & 32) != 32) goto L20;
            r5.a0(6, this.f89050j);
        L20:
            r3.a(200, r5);
            r5.i0(this.f89043c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return H();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f89042n;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f89052l;
            if (r3 == (-1)) goto L6;
            return r3;
        L6:
            if ((this.f89044d & 1) != 1) goto L8;
            int r4 = CodedOutputStream.o(1, this.f89045e);
        L10:
            if ((this.f89044d & 2) != 2) goto L13;
            r4 = r4 + CodedOutputStream.o(2, this.f89046f);
        L13:
            if ((this.f89044d & 4) != 4) goto L16;
            r4 = r4 + CodedOutputStream.s(3, this.f89047g);
        L16:
            if ((this.f89044d & 16) != 16) goto L19;
            r4 = r4 + CodedOutputStream.s(4, this.f89049i);
        L19:
            if ((this.f89044d & 8) != 8) goto L22;
            r4 = r4 + CodedOutputStream.o(5, this.f89048h);
        L22:
            if ((this.f89044d & 32) != 32) goto L24;
            r4 = r4 + CodedOutputStream.o(6, this.f89050j);
        L24:
            int r5 = (r4 + r()) + this.f89043c.size();
            this.f89052l = r5;
            return r5;
        L8:
            r4 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f89051k;
            if (r3 != 1) goto L6;
            return true;
        L6:
            if (r3 != 0) goto L9;
            return false;
        L9:
            if (P() == true) goto L13;
            this.f89051k = 0;
            return false;
        L13:
            if (Q() == false) goto L19;
            if (K().isInitialized() == true) goto L19;
            this.f89051k = 0;
            return false;
        L19:
            if (S() == false) goto L25;
            if (M().isInitialized() == true) goto L25;
            this.f89051k = 0;
            return false;
        L25:
            if (q() == true) goto L28;
            this.f89051k = 0;
            return false;
        L28:
            this.f89051k = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return X();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return Y();
        }

        /* synthetic */ ValueParameter(GeneratedMessageLite.ExtendableBuilder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private ValueParameter(GeneratedMessageLite.ExtendableBuilder r3) {
            super(r3);
            this.f89051k = -1;
            this.f89052l = -1;
            this.f89043c = r3.i();
        }

        private ValueParameter(boolean r3) {
            this.f89051k = -1;
            this.f89052l = -1;
            this.f89043c = ByteString.f89396a;
        }

        private ValueParameter(CodedInputStream r10, ExtensionRegistryLite r11) {
            this.f89051k = -1;
            this.f89052l = -1;
            U();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
        L3:
            if (r5 == true) goto L67;
            int r6 = r10.K();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            if (r6 == 0) goto L20;
            if (r6 != 8) goto L9;
            this.f89044d |= 1;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89045e = r10.s();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L9:
            if (r6 != 16) goto L10;
            this.f89044d |= 2;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89046f = r10.s();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L10:
            Type.Builder r8 = null;
            if (r6 != 26) goto L13;
            if ((this.f89044d & 4) != 4) goto L39;
            r8 = this.f89047g.y0();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
        L39:
            Type r7 = (Type) r10.u(Type.f88925v, r11);     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89047g = r7;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            if (r8 == null) goto L42;
            r8.B(r7);     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89047g = r8.u();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
        L42:
            this.f89044d |= 4;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L13:
            if (r6 != 34) goto L15;
            if ((this.f89044d & 16) != 16) goto L32;
            r8 = this.f89049i.y0();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
        L32:
            Type r9 = (Type) r10.u(Type.f88925v, r11);     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89049i = r9;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            if (r8 == null) goto L35;
            r8.B(r9);     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89049i = r8.u();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
        L35:
            this.f89044d |= 16;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L15:
            if (r6 != 40) goto L17;
            this.f89044d |= 8;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89048h = r10.s();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L17:
            if (r6 != 48) goto L19;
            this.f89044d |= 32;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89050j = r10.s();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L19:
            if (n(r10, r4, r11, r6) == true) goto L3;
        L20:
            r5 = true;
            goto L3
        L21:
            th = move-exception;
            r4.I();     // Catch: IOException -> L64 Throwable -> L52
        L52:
            th = move-exception;
            this.f89043c = r3.k();
            throw th;
        L51:
            this.f89043c = r3.k();
            j();
            throw th;
        L25:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L21
        L23:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L21
        L67:
            r4.I();     // Catch: IOException -> L65 Throwable -> L59
        L59:
            th = move-exception;
            this.f89043c = r3.k();
            throw th;
        L58:
            this.f89043c = r3.k();
            j();
        }
    }

    public interface ValueParameterOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final class VersionRequirement extends GeneratedMessageLite implements VersionRequirementOrBuilder {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final VersionRequirement f89060l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static Parser f89061m;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f89062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f89063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f89064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89065e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Level f89066f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f89067g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f89068h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private VersionKind f89069i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte f89070j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f89071k;

        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirement, Builder> implements VersionRequirementOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f89072b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f89073c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f89074d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Level f89075e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f89076f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f89077g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private VersionKind f89078h;

            private Builder() {
                this.f89075e = Level.f89080c;
                this.f89078h = VersionKind.f89085b;
                s();
            }

            static /* synthetic */ Builder m() {
                return r();
            }

            private static Builder r() {
                return new Builder();
            }

            private void s() {
            }

            public Builder A(VersionKind r3) {
                r3.getClass();
                this.f89072b |= 32;
                this.f89078h = r3;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return u(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return n();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return u(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return t((VersionRequirement) r3);
            }

            public VersionRequirement n() {
                VersionRequirement r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public VersionRequirement o() {
                VersionRequirement r3 = new VersionRequirement(this, null);
                int r4 = this.f89072b;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                VersionRequirement.p(r3, this.f89073c);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                VersionRequirement.q(r3, this.f89074d);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 4;
            L12:
                VersionRequirement.r(r3, this.f89075e);
                if ((r4 & 8) != 8) goto L15;
                r5 = r5 | 8;
            L15:
                VersionRequirement.s(r3, this.f89076f);
                if ((r4 & 16) != 16) goto L18;
                r5 = r5 | 16;
            L18:
                VersionRequirement.t(r3, this.f89077g);
                if ((r4 & 32) != 32) goto L21;
                r5 = r5 | 32;
            L21:
                VersionRequirement.u(r3, this.f89078h);
                VersionRequirement.v(r3, r5);
                return r3;
            }

            public Builder q() {
                return r().t(o());
            }

            public Builder t(VersionRequirement r3) {
                if (r3 != VersionRequirement.x()) goto L6;
                return this;
            L6:
                if (r3.H() == false) goto L9;
                y(r3.B());
            L9:
                if (r3.I() == false) goto L12;
                z(r3.C());
            L12:
                if (r3.F() == false) goto L15;
                w(r3.z());
            L15:
                if (r3.E() == false) goto L18;
                v(r3.y());
            L18:
                if (r3.G() == false) goto L21;
                x(r3.A());
            L21:
                if (r3.J() == false) goto L23;
                A(r3.D());
            L23:
                l(i().d(VersionRequirement.w(r3)));
                return this;
            }

            public Builder u(CodedInputStream r3, ExtensionRegistryLite r4) {
                VersionRequirement r5 = null;
                VersionRequirement r6 = (VersionRequirement) VersionRequirement.f89061m.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                t(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                VersionRequirement r7 = (VersionRequirement) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                t(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }

            public Builder v(int r3) {
                this.f89072b |= 8;
                this.f89076f = r3;
                return this;
            }

            public Builder w(Level r3) {
                r3.getClass();
                this.f89072b |= 4;
                this.f89075e = r3;
                return this;
            }

            public Builder x(int r3) {
                this.f89072b |= 16;
                this.f89077g = r3;
                return this;
            }

            public Builder y(int r3) {
                this.f89072b |= 1;
                this.f89073c = r3;
                return this;
            }

            public Builder z(int r3) {
                this.f89072b |= 2;
                this.f89074d = r3;
                return this;
            }
        }

        public static final enum Level extends Enum<Level> implements Internal.EnumLite {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final Level f89079b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final Level f89080c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final Level f89081d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static Internal.EnumLiteMap f89082e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ Level[] f89083f = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f89084a;

            static {
                Level r3 = new Level("WARNING", 0, 0, 0);
                f89079b = r3;
                Level r4 = new Level(MediaError.ERROR_TYPE_ERROR, 1, 1, 1);
                f89080c = r4;
                Level r5 = new Level("HIDDEN", 2, 2, 2);
                f89081d = r5;
                f89083f = new Level[]{r3, r4, r5};
                f89082e = new AnonymousClass1();
            }

            private Level(String r3, int r4, int r5, int r6) {
                super(r3, r4);
                this.f89084a = r6;
            }

            public static Level a(int r3) {
                if (r3 == 0) goto L14;
                if (r3 == 1) goto L12;
                if (r3 == 2) goto L10;
                return null;
            L10:
                return f89081d;
            L12:
                return f89080c;
            L14:
                return f89079b;
            }

            public static Level valueOf(String r3) {
                return (Level) Enum.valueOf(Level.class, r3);
            }

            public static Level[] values() {
                return (Level[]) f89083f.clone();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f89084a;
            }
        }

        public static final enum VersionKind extends Enum<VersionKind> implements Internal.EnumLite {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final VersionKind f89085b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final VersionKind f89086c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final VersionKind f89087d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static Internal.EnumLiteMap f89088e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ VersionKind[] f89089f = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f89090a;

            static {
                VersionKind r3 = new VersionKind("LANGUAGE_VERSION", 0, 0, 0);
                f89085b = r3;
                VersionKind r4 = new VersionKind("COMPILER_VERSION", 1, 1, 1);
                f89086c = r4;
                VersionKind r5 = new VersionKind("API_VERSION", 2, 2, 2);
                f89087d = r5;
                f89089f = new VersionKind[]{r3, r4, r5};
                f89088e = new AnonymousClass1();
            }

            private VersionKind(String r3, int r4, int r5, int r6) {
                super(r3, r4);
                this.f89090a = r6;
            }

            public static VersionKind a(int r3) {
                if (r3 == 0) goto L14;
                if (r3 == 1) goto L12;
                if (r3 == 2) goto L10;
                return null;
            L10:
                return f89087d;
            L12:
                return f89086c;
            L14:
                return f89085b;
            }

            public static VersionKind valueOf(String r3) {
                return (VersionKind) Enum.valueOf(VersionKind.class, r3);
            }

            public static VersionKind[] values() {
                return (VersionKind[]) f89089f.clone();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f89090a;
            }
        }

        static {
            f89061m = new AnonymousClass1();
            VersionRequirement r3 = new VersionRequirement(true);
            f89060l = r3;
            r3.K();
        }

        /* synthetic */ VersionRequirement(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private void K() {
            this.f89064d = 0;
            this.f89065e = 0;
            this.f89066f = Level.f89080c;
            this.f89067g = 0;
            this.f89068h = 0;
            this.f89069i = VersionKind.f89085b;
        }

        public static Builder L() {
            return Builder.m();
        }

        public static Builder M(VersionRequirement r3) {
            return L().t(r3);
        }

        static /* synthetic */ int p(VersionRequirement r3, int r4) {
            r3.f89064d = r4;
            return r4;
        }

        static /* synthetic */ int q(VersionRequirement r3, int r4) {
            r3.f89065e = r4;
            return r4;
        }

        static /* synthetic */ Level r(VersionRequirement r3, Level r4) {
            r3.f89066f = r4;
            return r4;
        }

        static /* synthetic */ int s(VersionRequirement r3, int r4) {
            r3.f89067g = r4;
            return r4;
        }

        static /* synthetic */ int t(VersionRequirement r3, int r4) {
            r3.f89068h = r4;
            return r4;
        }

        static /* synthetic */ VersionKind u(VersionRequirement r3, VersionKind r4) {
            r3.f89069i = r4;
            return r4;
        }

        static /* synthetic */ int v(VersionRequirement r3, int r4) {
            r3.f89063c = r4;
            return r4;
        }

        static /* synthetic */ ByteString w(VersionRequirement r3) {
            return r3.f89062b;
        }

        public static VersionRequirement x() {
            return f89060l;
        }

        public int A() {
            return this.f89068h;
        }

        public int B() {
            return this.f89064d;
        }

        public int C() {
            return this.f89065e;
        }

        public VersionKind D() {
            return this.f89069i;
        }

        public boolean E() {
            if ((this.f89063c & 8) != 8) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean F() {
            if ((this.f89063c & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean G() {
            if ((this.f89063c & 16) != 16) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean H() {
            if ((this.f89063c & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean I() {
            if ((this.f89063c & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean J() {
            if ((this.f89063c & 32) != 32) goto L6;
            return true;
        L6:
            return false;
        }

        public Builder N() {
            return L();
        }

        public Builder O() {
            return M(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r4) {
            getSerializedSize();
            if ((this.f89063c & 1) != 1) goto L6;
            r4.a0(1, this.f89064d);
        L6:
            if ((this.f89063c & 2) != 2) goto L9;
            r4.a0(2, this.f89065e);
        L9:
            if ((this.f89063c & 4) != 4) goto L12;
            r4.S(3, this.f89066f.getNumber());
        L12:
            if ((this.f89063c & 8) != 8) goto L15;
            r4.a0(4, this.f89067g);
        L15:
            if ((this.f89063c & 16) != 16) goto L18;
            r4.a0(5, this.f89068h);
        L18:
            if ((this.f89063c & 32) != 32) goto L20;
            r4.S(6, this.f89069i.getNumber());
        L20:
            r4.i0(this.f89062b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f89061m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f89071k;
            if (r3 == (-1)) goto L6;
            return r3;
        L6:
            if ((this.f89063c & 1) != 1) goto L8;
            int r4 = CodedOutputStream.o(1, this.f89064d);
        L10:
            if ((this.f89063c & 2) != 2) goto L13;
            r4 = r4 + CodedOutputStream.o(2, this.f89065e);
        L13:
            if ((this.f89063c & 4) != 4) goto L16;
            r4 = r4 + CodedOutputStream.h(3, this.f89066f.getNumber());
        L16:
            if ((this.f89063c & 8) != 8) goto L19;
            r4 = r4 + CodedOutputStream.o(4, this.f89067g);
        L19:
            if ((this.f89063c & 16) != 16) goto L22;
            r4 = r4 + CodedOutputStream.o(5, this.f89068h);
        L22:
            if ((this.f89063c & 32) != 32) goto L24;
            r4 = r4 + CodedOutputStream.h(6, this.f89069i.getNumber());
        L24:
            int r5 = r4 + this.f89062b.size();
            this.f89071k = r5;
            return r5;
        L8:
            r4 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f89070j;
            if (r3 != 1) goto L5;
            return true;
        L5:
            if (r3 != 0) goto L8;
            return false;
        L8:
            this.f89070j = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return N();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return O();
        }

        public int y() {
            return this.f89067g;
        }

        public Level z() {
            return this.f89066f;
        }

        /* synthetic */ VersionRequirement(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private VersionRequirement(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f89070j = -1;
            this.f89071k = -1;
            this.f89062b = r3.i();
        }

        private VersionRequirement(boolean r3) {
            this.f89070j = -1;
            this.f89071k = -1;
            this.f89062b = ByteString.f89396a;
        }

        private VersionRequirement(CodedInputStream r9, ExtensionRegistryLite r10) {
            this.f89070j = -1;
            this.f89071k = -1;
            K();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
        L3:
            if (r5 == true) goto L61;
            int r6 = r9.K();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            if (r6 == 0) goto L20;
            if (r6 != 8) goto L9;
            this.f89063c |= 1;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89064d = r9.s();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L9:
            if (r6 != 16) goto L11;
            this.f89063c |= 2;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89065e = r9.s();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L11:
            if (r6 != 24) goto L13;
            int r7 = r9.n();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            Level r8 = Level.a(r7);     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            if (r8 == null) goto L35;
            this.f89063c |= 4;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89066f = r8;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L35:
            r4.o0(r6);     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            r4.o0(r7);     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L13:
            if (r6 != 32) goto L15;
            this.f89063c |= 8;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89067g = r9.s();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L15:
            if (r6 != 40) goto L17;
            this.f89063c |= 16;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89068h = r9.s();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L17:
            if (r6 != 48) goto L19;
            int r11 = r9.n();     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            VersionKind r12 = VersionKind.a(r11);     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            if (r12 == null) goto L29;
            this.f89063c |= 32;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            this.f89069i = r12;     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L29:
            r4.o0(r6);     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            r4.o0(r11);     // Catch: Throwable -> L21 IOException -> L23 InvalidProtocolBufferException -> L25
            goto L3
        L19:
            if (n(r9, r4, r10, r6) == true) goto L3;
        L20:
            r5 = true;
            goto L3
        L21:
            th = move-exception;
            r4.I();     // Catch: IOException -> L58 Throwable -> L46
        L46:
            th = move-exception;
            this.f89062b = r3.k();
            throw th;
        L45:
            this.f89062b = r3.k();
            j();
            throw th;
        L25:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L21
        L23:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L21
        L61:
            r4.I();     // Catch: IOException -> L59 Throwable -> L53
        L53:
            th = move-exception;
            this.f89062b = r3.k();
            throw th;
        L52:
            this.f89062b = r3.k();
            j();
        }
    }

    public interface VersionRequirementOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class VersionRequirementTable extends GeneratedMessageLite implements VersionRequirementTableOrBuilder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final VersionRequirementTable f89091f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static Parser f89092g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f89093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f89094c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f89095d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89096e;

        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirementTable, Builder> implements VersionRequirementTableOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f89097b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private List f89098c;

            private Builder() {
                this.f89098c = Collections.EMPTY_LIST;
                t();
            }

            static /* synthetic */ Builder m() {
                return r();
            }

            private static Builder r() {
                return new Builder();
            }

            private void s() {
                if ((this.f89097b & 1) == 1) goto L6;
                this.f89098c = new ArrayList(this.f89098c);
                this.f89097b |= 1;
                return;
            }

            private void t() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return n();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder e(CodedInputStream r3, ExtensionRegistryLite r4) {
                return v(r3, r4);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder g() {
                return q();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public /* bridge */ /* synthetic */ GeneratedMessageLite.Builder j(GeneratedMessageLite r3) {
                return u((VersionRequirementTable) r3);
            }

            public VersionRequirementTable n() {
                VersionRequirementTable r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public VersionRequirementTable o() {
                VersionRequirementTable r3 = new VersionRequirementTable(this, null);
                if ((this.f89097b & 1) != 1) goto L5;
                this.f89098c = Collections.unmodifiableList(this.f89098c);
                this.f89097b &= -2;
            L5:
                VersionRequirementTable.q(r3, this.f89098c);
                return r3;
            }

            public Builder q() {
                return r().u(o());
            }

            public Builder u(VersionRequirementTable r3) {
                if (r3 != VersionRequirementTable.s()) goto L6;
                return this;
            L6:
                if (VersionRequirementTable.p(r3).isEmpty() == false) goto L8;
            L11:
                l(i().d(VersionRequirementTable.r(r3)));
                return this;
            L8:
                if (this.f89098c.isEmpty() == false) goto L10;
                this.f89098c = VersionRequirementTable.p(r3);
                this.f89097b &= -2;
                goto L11
            L10:
                s();
                this.f89098c.addAll(VersionRequirementTable.p(r3));
                goto L11
            }

            public Builder v(CodedInputStream r3, ExtensionRegistryLite r4) {
                VersionRequirementTable r5 = null;
                VersionRequirementTable r6 = (VersionRequirementTable) VersionRequirementTable.f89092g.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                u(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                VersionRequirementTable r7 = (VersionRequirementTable) e.d();     // Catch: Throwable -> L7
                throw e;     // Catch: Throwable -> L12
            L12:
                th = th;
                r5 = r7;
            L14:
                if (r5 == null) goto L16;
                u(r5);
            L16:
                throw th;
            L7:
                th = th;
                goto L14
            }
        }

        static {
            f89092g = new AnonymousClass1();
            VersionRequirementTable r3 = new VersionRequirementTable(true);
            f89091f = r3;
            r3.v();
        }

        /* synthetic */ VersionRequirementTable(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ List p(VersionRequirementTable r3) {
            return r3.f89094c;
        }

        static /* synthetic */ List q(VersionRequirementTable r3, List r4) {
            r3.f89094c = r4;
            return r4;
        }

        static /* synthetic */ ByteString r(VersionRequirementTable r3) {
            return r3.f89093b;
        }

        public static VersionRequirementTable s() {
            return f89091f;
        }

        private void v() {
            this.f89094c = Collections.EMPTY_LIST;
        }

        public static Builder w() {
            return Builder.m();
        }

        public static Builder x(VersionRequirementTable r3) {
            return w().u(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r4) {
            getSerializedSize();
            int r3 = 0;
        L4:
            if (r3 >= this.f89094c.size()) goto L6;
            r4.d0(1, (MessageLite) this.f89094c.get(r3));
            r3 = r3 + 1;
            goto L4
        L6:
            r4.i0(this.f89093b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f89092g;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f89096e;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            int r5 = 0;
        L7:
            if (r4 >= this.f89094c.size()) goto L9;
            r5 = r5 + CodedOutputStream.s(1, (MessageLite) this.f89094c.get(r4));
            r4 = r4 + 1;
            goto L7
        L9:
            int r6 = r5 + this.f89093b.size();
            this.f89096e = r6;
            return r6;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f89095d;
            if (r3 != 1) goto L5;
            return true;
        L5:
            if (r3 != 0) goto L8;
            return false;
        L8:
            this.f89095d = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return y();
        }

        public int t() {
            return this.f89094c.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return z();
        }

        public List u() {
            return this.f89094c;
        }

        public Builder y() {
            return w();
        }

        public Builder z() {
            return x(this);
        }

        /* synthetic */ VersionRequirementTable(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private VersionRequirementTable(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f89095d = -1;
            this.f89096e = -1;
            this.f89093b = r3.i();
        }

        private VersionRequirementTable(boolean r3) {
            this.f89095d = -1;
            this.f89096e = -1;
            this.f89093b = ByteString.f89396a;
        }

        private VersionRequirementTable(CodedInputStream r8, ExtensionRegistryLite r9) {
            this.f89095d = -1;
            this.f89096e = -1;
            v();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            boolean r6 = false;
        L3:
            if (r5 == true) goto L34;
            int r7 = r8.K();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            if (r7 == 0) goto L10;
            if (r7 != 10) goto L9;
            if (r6 == true) goto L19;
            this.f89094c = new ArrayList();     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            r6 = true;
        L19:
            this.f89094c.add(r8.u(VersionRequirement.f89061m, r9));     // Catch: Throwable -> L11 IOException -> L13 InvalidProtocolBufferException -> L15
            goto L3
        L9:
            if (n(r8, r4, r9, r7) == true) goto L3;
        L10:
            r5 = true;
            goto L3
        L11:
            th = move-exception;
            if (r6 != true) goto L47;
            this.f89094c = Collections.unmodifiableList(this.f89094c);
        L47:
            r4.I();     // Catch: IOException -> L44 Throwable -> L29
        L29:
            th = move-exception;
            this.f89093b = r3.k();
            throw th;
        L28:
            this.f89093b = r3.k();
            j();
            throw th;
        L15:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L11
        L13:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L11
        L34:
            if (r6 != true) goto L49;
            this.f89094c = Collections.unmodifiableList(this.f89094c);
        L49:
            r4.I();     // Catch: IOException -> L43 Throwable -> L38
        L38:
            th = move-exception;
            this.f89093b = r3.k();
            throw th;
        L37:
            this.f89093b = r3.k();
            j();
        }
    }

    public interface VersionRequirementTableOrBuilder extends MessageLiteOrBuilder {
    }

    public static final enum Visibility extends Enum<Visibility> implements Internal.EnumLite {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Visibility f89099b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Visibility f89100c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Visibility f89101d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Visibility f89102e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Visibility f89103f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Visibility f89104g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static Internal.EnumLiteMap f89105h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ Visibility[] f89106i = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f89107a;

        static {
            Visibility r3 = new Visibility("INTERNAL", 0, 0, 0);
            f89099b = r3;
            Visibility r4 = new Visibility("PRIVATE", 1, 1, 1);
            f89100c = r4;
            Visibility r5 = new Visibility("PROTECTED", 2, 2, 2);
            f89101d = r5;
            Visibility r6 = new Visibility("PUBLIC", 3, 3, 3);
            f89102e = r6;
            Visibility r7 = new Visibility("PRIVATE_TO_THIS", 4, 4, 4);
            f89103f = r7;
            Visibility r8 = new Visibility("LOCAL", 5, 5, 5);
            f89104g = r8;
            f89106i = new Visibility[]{r3, r4, r5, r6, r7, r8};
            f89105h = new AnonymousClass1();
        }

        private Visibility(String r3, int r4, int r5, int r6) {
            super(r3, r4);
            this.f89107a = r6;
        }

        public static Visibility a(int r3) {
            if (r3 == 0) goto L26;
            if (r3 == 1) goto L24;
            if (r3 == 2) goto L22;
            if (r3 == 3) goto L20;
            if (r3 == 4) goto L18;
            if (r3 == 5) goto L16;
            return null;
        L16:
            return f89104g;
        L18:
            return f89103f;
        L20:
            return f89102e;
        L22:
            return f89101d;
        L24:
            return f89100c;
        L26:
            return f89099b;
        }

        public static Visibility valueOf(String r3) {
            return (Visibility) Enum.valueOf(Visibility.class, r3);
        }

        public static Visibility[] values() {
            return (Visibility[]) f89106i.clone();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f89107a;
        }
    }
}
