package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import com.rareprob.adsengine.ListAdTypeShortCode;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmProtoBuf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89165a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89166b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89167c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89168d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89169e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89170f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89171g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89172h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89173i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89174j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89175k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89176l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89177m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final GeneratedMessageLite.GeneratedExtension f89178n = null;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class JvmFieldSignature extends GeneratedMessageLite implements JvmFieldSignatureOrBuilder {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final JvmFieldSignature f89179h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Parser f89180i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f89181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f89182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f89183d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89184e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f89185f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f89186g;

        public static final class Builder extends GeneratedMessageLite.Builder<JvmFieldSignature, Builder> implements JvmFieldSignatureOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f89187b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f89188c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f89189d;

            private Builder() {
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
                return t((JvmFieldSignature) r3);
            }

            public JvmFieldSignature n() {
                JvmFieldSignature r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public JvmFieldSignature o() {
                JvmFieldSignature r3 = new JvmFieldSignature(this, null);
                int r4 = this.f89187b;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                JvmFieldSignature.p(r3, this.f89188c);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                JvmFieldSignature.q(r3, this.f89189d);
                JvmFieldSignature.r(r3, r5);
                return r3;
            }

            public Builder q() {
                return r().t(o());
            }

            public Builder t(JvmFieldSignature r3) {
                if (r3 != JvmFieldSignature.t()) goto L6;
                return this;
            L6:
                if (r3.x() == false) goto L9;
                w(r3.v());
            L9:
                if (r3.w() == false) goto L11;
                v(r3.u());
            L11:
                l(i().d(JvmFieldSignature.s(r3)));
                return this;
            }

            public Builder u(CodedInputStream r3, ExtensionRegistryLite r4) {
                JvmFieldSignature r5 = null;
                JvmFieldSignature r6 = (JvmFieldSignature) JvmFieldSignature.f89180i.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                t(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                JvmFieldSignature r7 = (JvmFieldSignature) e.d();     // Catch: Throwable -> L7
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
                this.f89187b |= 2;
                this.f89189d = r3;
                return this;
            }

            public Builder w(int r3) {
                this.f89187b |= 1;
                this.f89188c = r3;
                return this;
            }
        }

        static {
            f89180i = new AnonymousClass1();
            JvmFieldSignature r3 = new JvmFieldSignature(true);
            f89179h = r3;
            r3.y();
        }

        /* synthetic */ JvmFieldSignature(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        public static Builder A(JvmFieldSignature r3) {
            return z().t(r3);
        }

        static /* synthetic */ int p(JvmFieldSignature r3, int r4) {
            r3.f89183d = r4;
            return r4;
        }

        static /* synthetic */ int q(JvmFieldSignature r3, int r4) {
            r3.f89184e = r4;
            return r4;
        }

        static /* synthetic */ int r(JvmFieldSignature r3, int r4) {
            r3.f89182c = r4;
            return r4;
        }

        static /* synthetic */ ByteString s(JvmFieldSignature r3) {
            return r3.f89181b;
        }

        public static JvmFieldSignature t() {
            return f89179h;
        }

        private void y() {
            this.f89183d = 0;
            this.f89184e = 0;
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
            if ((this.f89182c & 1) != 1) goto L6;
            r3.a0(1, this.f89183d);
        L6:
            if ((this.f89182c & 2) != 2) goto L8;
            r3.a0(2, this.f89184e);
        L8:
            r3.i0(this.f89181b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f89180i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f89186g;
            if (r3 == (-1)) goto L6;
            return r3;
        L6:
            if ((this.f89182c & 1) != 1) goto L8;
            int r4 = CodedOutputStream.o(1, this.f89183d);
        L10:
            if ((this.f89182c & 2) != 2) goto L12;
            r4 = r4 + CodedOutputStream.o(2, this.f89184e);
        L12:
            int r5 = r4 + this.f89181b.size();
            this.f89186g = r5;
            return r5;
        L8:
            r4 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f89185f;
            if (r3 != 1) goto L5;
            return true;
        L5:
            if (r3 != 0) goto L8;
            return false;
        L8:
            this.f89185f = 1;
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
            return this.f89184e;
        }

        public int v() {
            return this.f89183d;
        }

        public boolean w() {
            if ((this.f89182c & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean x() {
            if ((this.f89182c & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        /* synthetic */ JvmFieldSignature(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private JvmFieldSignature(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f89185f = -1;
            this.f89186g = -1;
            this.f89181b = r3.i();
        }

        private JvmFieldSignature(boolean r3) {
            this.f89185f = -1;
            this.f89186g = -1;
            this.f89181b = ByteString.f89396a;
        }

        private JvmFieldSignature(CodedInputStream r7, ExtensionRegistryLite r8) {
            this.f89185f = -1;
            this.f89186g = -1;
            y();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
        L3:
            if (r5 == true) goto L43;
            int r6 = r7.K();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            if (r6 == 0) goto L12;
            if (r6 != 8) goto L9;
            this.f89182c |= 1;     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            this.f89183d = r7.s();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            goto L3
        L9:
            if (r6 != 16) goto L11;
            this.f89182c |= 2;     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            this.f89184e = r7.s();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            goto L3
        L11:
            if (n(r7, r4, r8, r6) == true) goto L3;
        L12:
            r5 = true;
            goto L3
        L13:
            th = move-exception;
            r4.I();     // Catch: IOException -> L40 Throwable -> L28
        L28:
            th = move-exception;
            this.f89181b = r3.k();
            throw th;
        L27:
            this.f89181b = r3.k();
            j();
            throw th;
        L17:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L13
        L15:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L13
        L43:
            r4.I();     // Catch: IOException -> L41 Throwable -> L35
        L35:
            th = move-exception;
            this.f89181b = r3.k();
            throw th;
        L34:
            this.f89181b = r3.k();
            j();
        }
    }

    public interface JvmFieldSignatureOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class JvmMethodSignature extends GeneratedMessageLite implements JvmMethodSignatureOrBuilder {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final JvmMethodSignature f89190h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Parser f89191i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f89192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f89193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f89194d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89195e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f89196f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f89197g;

        public static final class Builder extends GeneratedMessageLite.Builder<JvmMethodSignature, Builder> implements JvmMethodSignatureOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f89198b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f89199c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f89200d;

            private Builder() {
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
                return t((JvmMethodSignature) r3);
            }

            public JvmMethodSignature n() {
                JvmMethodSignature r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public JvmMethodSignature o() {
                JvmMethodSignature r3 = new JvmMethodSignature(this, null);
                int r4 = this.f89198b;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                JvmMethodSignature.p(r3, this.f89199c);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                JvmMethodSignature.q(r3, this.f89200d);
                JvmMethodSignature.r(r3, r5);
                return r3;
            }

            public Builder q() {
                return r().t(o());
            }

            public Builder t(JvmMethodSignature r3) {
                if (r3 != JvmMethodSignature.t()) goto L6;
                return this;
            L6:
                if (r3.x() == false) goto L9;
                w(r3.v());
            L9:
                if (r3.w() == false) goto L11;
                v(r3.u());
            L11:
                l(i().d(JvmMethodSignature.s(r3)));
                return this;
            }

            public Builder u(CodedInputStream r3, ExtensionRegistryLite r4) {
                JvmMethodSignature r5 = null;
                JvmMethodSignature r6 = (JvmMethodSignature) JvmMethodSignature.f89191i.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                t(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                JvmMethodSignature r7 = (JvmMethodSignature) e.d();     // Catch: Throwable -> L7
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
                this.f89198b |= 2;
                this.f89200d = r3;
                return this;
            }

            public Builder w(int r3) {
                this.f89198b |= 1;
                this.f89199c = r3;
                return this;
            }
        }

        static {
            f89191i = new AnonymousClass1();
            JvmMethodSignature r3 = new JvmMethodSignature(true);
            f89190h = r3;
            r3.y();
        }

        /* synthetic */ JvmMethodSignature(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        public static Builder A(JvmMethodSignature r3) {
            return z().t(r3);
        }

        static /* synthetic */ int p(JvmMethodSignature r3, int r4) {
            r3.f89194d = r4;
            return r4;
        }

        static /* synthetic */ int q(JvmMethodSignature r3, int r4) {
            r3.f89195e = r4;
            return r4;
        }

        static /* synthetic */ int r(JvmMethodSignature r3, int r4) {
            r3.f89193c = r4;
            return r4;
        }

        static /* synthetic */ ByteString s(JvmMethodSignature r3) {
            return r3.f89192b;
        }

        public static JvmMethodSignature t() {
            return f89190h;
        }

        private void y() {
            this.f89194d = 0;
            this.f89195e = 0;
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
            if ((this.f89193c & 1) != 1) goto L6;
            r3.a0(1, this.f89194d);
        L6:
            if ((this.f89193c & 2) != 2) goto L8;
            r3.a0(2, this.f89195e);
        L8:
            r3.i0(this.f89192b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f89191i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f89197g;
            if (r3 == (-1)) goto L6;
            return r3;
        L6:
            if ((this.f89193c & 1) != 1) goto L8;
            int r4 = CodedOutputStream.o(1, this.f89194d);
        L10:
            if ((this.f89193c & 2) != 2) goto L12;
            r4 = r4 + CodedOutputStream.o(2, this.f89195e);
        L12:
            int r5 = r4 + this.f89192b.size();
            this.f89197g = r5;
            return r5;
        L8:
            r4 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f89196f;
            if (r3 != 1) goto L5;
            return true;
        L5:
            if (r3 != 0) goto L8;
            return false;
        L8:
            this.f89196f = 1;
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
            return this.f89195e;
        }

        public int v() {
            return this.f89194d;
        }

        public boolean w() {
            if ((this.f89193c & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean x() {
            if ((this.f89193c & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        /* synthetic */ JvmMethodSignature(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private JvmMethodSignature(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f89196f = -1;
            this.f89197g = -1;
            this.f89192b = r3.i();
        }

        private JvmMethodSignature(boolean r3) {
            this.f89196f = -1;
            this.f89197g = -1;
            this.f89192b = ByteString.f89396a;
        }

        private JvmMethodSignature(CodedInputStream r7, ExtensionRegistryLite r8) {
            this.f89196f = -1;
            this.f89197g = -1;
            y();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
        L3:
            if (r5 == true) goto L43;
            int r6 = r7.K();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            if (r6 == 0) goto L12;
            if (r6 != 8) goto L9;
            this.f89193c |= 1;     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            this.f89194d = r7.s();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            goto L3
        L9:
            if (r6 != 16) goto L11;
            this.f89193c |= 2;     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            this.f89195e = r7.s();     // Catch: Throwable -> L13 IOException -> L15 InvalidProtocolBufferException -> L17
            goto L3
        L11:
            if (n(r7, r4, r8, r6) == true) goto L3;
        L12:
            r5 = true;
            goto L3
        L13:
            th = move-exception;
            r4.I();     // Catch: IOException -> L40 Throwable -> L28
        L28:
            th = move-exception;
            this.f89192b = r3.k();
            throw th;
        L27:
            this.f89192b = r3.k();
            j();
            throw th;
        L17:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L13
        L15:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L13
        L43:
            r4.I();     // Catch: IOException -> L41 Throwable -> L35
        L35:
            th = move-exception;
            this.f89192b = r3.k();
            throw th;
        L34:
            this.f89192b = r3.k();
            j();
        }
    }

    public interface JvmMethodSignatureOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class JvmPropertySignature extends GeneratedMessageLite implements JvmPropertySignatureOrBuilder {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final JvmPropertySignature f89201k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static Parser f89202l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f89203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f89204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private JvmFieldSignature f89205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private JvmMethodSignature f89206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private JvmMethodSignature f89207f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private JvmMethodSignature f89208g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private JvmMethodSignature f89209h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte f89210i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f89211j;

        public static final class Builder extends GeneratedMessageLite.Builder<JvmPropertySignature, Builder> implements JvmPropertySignatureOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f89212b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private JvmFieldSignature f89213c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private JvmMethodSignature f89214d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private JvmMethodSignature f89215e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private JvmMethodSignature f89216f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private JvmMethodSignature f89217g;

            private Builder() {
                this.f89213c = JvmFieldSignature.t();
                this.f89214d = JvmMethodSignature.t();
                this.f89215e = JvmMethodSignature.t();
                this.f89216f = JvmMethodSignature.t();
                this.f89217g = JvmMethodSignature.t();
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
                return v((JvmPropertySignature) r3);
            }

            public JvmPropertySignature n() {
                JvmPropertySignature r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public JvmPropertySignature o() {
                JvmPropertySignature r3 = new JvmPropertySignature(this, null);
                int r4 = this.f89212b;
                int r5 = 1;
                if ((r4 & 1) == 1) goto L6;
                r5 = 0;
            L6:
                JvmPropertySignature.p(r3, this.f89213c);
                if ((r4 & 2) != 2) goto L9;
                r5 = r5 | 2;
            L9:
                JvmPropertySignature.q(r3, this.f89214d);
                if ((r4 & 4) != 4) goto L12;
                r5 = r5 | 4;
            L12:
                JvmPropertySignature.r(r3, this.f89215e);
                if ((r4 & 8) != 8) goto L15;
                r5 = r5 | 8;
            L15:
                JvmPropertySignature.s(r3, this.f89216f);
                if ((r4 & 16) != 16) goto L18;
                r5 = r5 | 16;
            L18:
                JvmPropertySignature.t(r3, this.f89217g);
                JvmPropertySignature.u(r3, r5);
                return r3;
            }

            public Builder q() {
                return r().v(o());
            }

            public Builder t(JvmMethodSignature r4) {
                if ((this.f89212b & 16) == 16) goto L5;
            L7:
                this.f89217g = r4;
            L8:
                this.f89212b |= 16;
                return this;
            L5:
                if (this.f89217g == JvmMethodSignature.t()) goto L7;
                this.f89217g = JvmMethodSignature.A(this.f89217g).t(r4).o();
                goto L8
            }

            public Builder u(JvmFieldSignature r4) {
                if ((this.f89212b & 1) == 1) goto L5;
            L7:
                this.f89213c = r4;
            L8:
                this.f89212b |= 1;
                return this;
            L5:
                if (this.f89213c == JvmFieldSignature.t()) goto L7;
                this.f89213c = JvmFieldSignature.A(this.f89213c).t(r4).o();
                goto L8
            }

            public Builder v(JvmPropertySignature r3) {
                if (r3 != JvmPropertySignature.w()) goto L6;
                return this;
            L6:
                if (r3.D() == false) goto L9;
                u(r3.y());
            L9:
                if (r3.G() == false) goto L12;
                z(r3.B());
            L12:
                if (r3.E() == false) goto L15;
                x(r3.z());
            L15:
                if (r3.F() == false) goto L18;
                y(r3.A());
            L18:
                if (r3.C() == false) goto L20;
                t(r3.x());
            L20:
                l(i().d(JvmPropertySignature.v(r3)));
                return this;
            }

            public Builder w(CodedInputStream r3, ExtensionRegistryLite r4) {
                JvmPropertySignature r5 = null;
                JvmPropertySignature r6 = (JvmPropertySignature) JvmPropertySignature.f89202l.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                v(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                JvmPropertySignature r7 = (JvmPropertySignature) e.d();     // Catch: Throwable -> L7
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

            public Builder x(JvmMethodSignature r4) {
                if ((this.f89212b & 4) == 4) goto L5;
            L7:
                this.f89215e = r4;
            L8:
                this.f89212b |= 4;
                return this;
            L5:
                if (this.f89215e == JvmMethodSignature.t()) goto L7;
                this.f89215e = JvmMethodSignature.A(this.f89215e).t(r4).o();
                goto L8
            }

            public Builder y(JvmMethodSignature r4) {
                if ((this.f89212b & 8) == 8) goto L5;
            L7:
                this.f89216f = r4;
            L8:
                this.f89212b |= 8;
                return this;
            L5:
                if (this.f89216f == JvmMethodSignature.t()) goto L7;
                this.f89216f = JvmMethodSignature.A(this.f89216f).t(r4).o();
                goto L8
            }

            public Builder z(JvmMethodSignature r4) {
                if ((this.f89212b & 2) == 2) goto L5;
            L7:
                this.f89214d = r4;
            L8:
                this.f89212b |= 2;
                return this;
            L5:
                if (this.f89214d == JvmMethodSignature.t()) goto L7;
                this.f89214d = JvmMethodSignature.A(this.f89214d).t(r4).o();
                goto L8
            }
        }

        static {
            f89202l = new AnonymousClass1();
            JvmPropertySignature r3 = new JvmPropertySignature(true);
            f89201k = r3;
            r3.H();
        }

        /* synthetic */ JvmPropertySignature(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private void H() {
            this.f89205d = JvmFieldSignature.t();
            this.f89206e = JvmMethodSignature.t();
            this.f89207f = JvmMethodSignature.t();
            this.f89208g = JvmMethodSignature.t();
            this.f89209h = JvmMethodSignature.t();
        }

        public static Builder I() {
            return Builder.m();
        }

        public static Builder J(JvmPropertySignature r3) {
            return I().v(r3);
        }

        static /* synthetic */ JvmFieldSignature p(JvmPropertySignature r3, JvmFieldSignature r4) {
            r3.f89205d = r4;
            return r4;
        }

        static /* synthetic */ JvmMethodSignature q(JvmPropertySignature r3, JvmMethodSignature r4) {
            r3.f89206e = r4;
            return r4;
        }

        static /* synthetic */ JvmMethodSignature r(JvmPropertySignature r3, JvmMethodSignature r4) {
            r3.f89207f = r4;
            return r4;
        }

        static /* synthetic */ JvmMethodSignature s(JvmPropertySignature r3, JvmMethodSignature r4) {
            r3.f89208g = r4;
            return r4;
        }

        static /* synthetic */ JvmMethodSignature t(JvmPropertySignature r3, JvmMethodSignature r4) {
            r3.f89209h = r4;
            return r4;
        }

        static /* synthetic */ int u(JvmPropertySignature r3, int r4) {
            r3.f89204c = r4;
            return r4;
        }

        static /* synthetic */ ByteString v(JvmPropertySignature r3) {
            return r3.f89203b;
        }

        public static JvmPropertySignature w() {
            return f89201k;
        }

        public JvmMethodSignature A() {
            return this.f89208g;
        }

        public JvmMethodSignature B() {
            return this.f89206e;
        }

        public boolean C() {
            if ((this.f89204c & 16) != 16) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean D() {
            if ((this.f89204c & 1) != 1) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean E() {
            if ((this.f89204c & 4) != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean F() {
            if ((this.f89204c & 8) != 8) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean G() {
            if ((this.f89204c & 2) != 2) goto L6;
            return true;
        L6:
            return false;
        }

        public Builder K() {
            return I();
        }

        public Builder L() {
            return J(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r4) {
            getSerializedSize();
            if ((this.f89204c & 1) != 1) goto L6;
            r4.d0(1, this.f89205d);
        L6:
            if ((this.f89204c & 2) != 2) goto L9;
            r4.d0(2, this.f89206e);
        L9:
            if ((this.f89204c & 4) != 4) goto L12;
            r4.d0(3, this.f89207f);
        L12:
            if ((this.f89204c & 8) != 8) goto L15;
            r4.d0(4, this.f89208g);
        L15:
            if ((this.f89204c & 16) != 16) goto L17;
            r4.d0(5, this.f89209h);
        L17:
            r4.i0(this.f89203b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f89202l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f89211j;
            if (r3 == (-1)) goto L6;
            return r3;
        L6:
            if ((this.f89204c & 1) != 1) goto L8;
            int r4 = CodedOutputStream.s(1, this.f89205d);
        L10:
            if ((this.f89204c & 2) != 2) goto L13;
            r4 = r4 + CodedOutputStream.s(2, this.f89206e);
        L13:
            if ((this.f89204c & 4) != 4) goto L16;
            r4 = r4 + CodedOutputStream.s(3, this.f89207f);
        L16:
            if ((this.f89204c & 8) != 8) goto L19;
            r4 = r4 + CodedOutputStream.s(4, this.f89208g);
        L19:
            if ((this.f89204c & 16) != 16) goto L21;
            r4 = r4 + CodedOutputStream.s(5, this.f89209h);
        L21:
            int r5 = r4 + this.f89203b.size();
            this.f89211j = r5;
            return r5;
        L8:
            r4 = 0;
            goto L10
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f89210i;
            if (r3 != 1) goto L5;
            return true;
        L5:
            if (r3 != 0) goto L8;
            return false;
        L8:
            this.f89210i = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return K();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return L();
        }

        public JvmMethodSignature x() {
            return this.f89209h;
        }

        public JvmFieldSignature y() {
            return this.f89205d;
        }

        public JvmMethodSignature z() {
            return this.f89207f;
        }

        /* synthetic */ JvmPropertySignature(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private JvmPropertySignature(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f89210i = -1;
            this.f89211j = -1;
            this.f89203b = r3.i();
        }

        private JvmPropertySignature(boolean r3) {
            this.f89210i = -1;
            this.f89211j = -1;
            this.f89203b = ByteString.f89396a;
        }

        private JvmPropertySignature(CodedInputStream r8, ExtensionRegistryLite r9) {
            this.f89210i = -1;
            this.f89211j = -1;
            H();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
        L3:
            if (r5 == true) goto L82;
            int r6 = r8.K();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            if (r6 == 0) goto L18;
            JvmMethodSignature.Builder r7 = null;
            JvmFieldSignature.Builder r10 = null;
            JvmMethodSignature.Builder r11 = null;
            JvmMethodSignature.Builder r12 = null;
            JvmMethodSignature.Builder r13 = null;
            if (r6 != 10) goto L9;
            if ((this.f89204c & 1) != 1) goto L56;
            r10 = this.f89205d.C();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
        L56:
            JvmFieldSignature r14 = (JvmFieldSignature) r8.u(JvmFieldSignature.f89180i, r9);     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            this.f89205d = r14;     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            if (r10 == null) goto L59;
            r10.t(r14);     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            this.f89205d = r10.o();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
        L59:
            this.f89204c |= 1;     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            goto L3
        L9:
            if (r6 != 18) goto L11;
            if ((this.f89204c & 2) != 2) goto L49;
            r11 = this.f89206e.C();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
        L49:
            JvmMethodSignature r15 = (JvmMethodSignature) r8.u(JvmMethodSignature.f89191i, r9);     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            this.f89206e = r15;     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            if (r11 == null) goto L52;
            r11.t(r15);     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            this.f89206e = r11.o();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
        L52:
            this.f89204c |= 2;     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            goto L3
        L11:
            if (r6 != 26) goto L13;
            if ((this.f89204c & 4) != 4) goto L42;
            r12 = this.f89207f.C();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
        L42:
            JvmMethodSignature r16 = (JvmMethodSignature) r8.u(JvmMethodSignature.f89191i, r9);     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            this.f89207f = r16;     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            if (r12 == null) goto L45;
            r12.t(r16);     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            this.f89207f = r12.o();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
        L45:
            this.f89204c |= 4;     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            goto L3
        L13:
            if (r6 != 34) goto L15;
            if ((this.f89204c & 8) != 8) goto L35;
            r13 = this.f89208g.C();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
        L35:
            JvmMethodSignature r17 = (JvmMethodSignature) r8.u(JvmMethodSignature.f89191i, r9);     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            this.f89208g = r17;     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            if (r13 == null) goto L38;
            r13.t(r17);     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            this.f89208g = r13.o();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
        L38:
            this.f89204c |= 8;     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            goto L3
        L15:
            if (r6 != 42) goto L17;
            if ((this.f89204c & 16) != 16) goto L28;
            r7 = this.f89209h.C();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
        L28:
            JvmMethodSignature r18 = (JvmMethodSignature) r8.u(JvmMethodSignature.f89191i, r9);     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            this.f89209h = r18;     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            if (r7 == null) goto L31;
            r7.t(r18);     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            this.f89209h = r7.o();     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
        L31:
            this.f89204c |= 16;     // Catch: Throwable -> L19 IOException -> L21 InvalidProtocolBufferException -> L23
            goto L3
        L17:
            if (n(r8, r4, r9, r6) == true) goto L3;
        L18:
            r5 = true;
            goto L3
        L19:
            th = move-exception;
            r4.I();     // Catch: IOException -> L79 Throwable -> L67
        L67:
            th = move-exception;
            this.f89203b = r3.k();
            throw th;
        L66:
            this.f89203b = r3.k();
            j();
            throw th;
        L23:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L19
        L21:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L19
        L82:
            r4.I();     // Catch: IOException -> L80 Throwable -> L74
        L74:
            th = move-exception;
            this.f89203b = r3.k();
            throw th;
        L73:
            this.f89203b = r3.k();
            j();
        }
    }

    public interface JvmPropertySignatureOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class StringTableTypes extends GeneratedMessageLite implements StringTableTypesOrBuilder {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final StringTableTypes f89218h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Parser f89219i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f89220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f89221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List f89222d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89223e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f89224f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f89225g;

        public static final class Builder extends GeneratedMessageLite.Builder<StringTableTypes, Builder> implements StringTableTypesOrBuilder {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f89226b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private List f89227c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private List f89228d;

            private Builder() {
                List r3 = Collections.EMPTY_LIST;
                this.f89227c = r3;
                this.f89228d = r3;
                u();
            }

            static /* synthetic */ Builder m() {
                return r();
            }

            private static Builder r() {
                return new Builder();
            }

            private void s() {
                if ((this.f89226b & 2) == 2) goto L6;
                this.f89228d = new ArrayList(this.f89228d);
                this.f89226b |= 2;
                return;
            }

            private void t() {
                if ((this.f89226b & 1) == 1) goto L6;
                this.f89227c = new ArrayList(this.f89227c);
                this.f89226b |= 1;
                return;
            }

            private void u() {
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
                return v((StringTableTypes) r3);
            }

            public StringTableTypes n() {
                StringTableTypes r3 = o();
                if (r3.isInitialized() == false) goto L6;
                return r3;
            L6:
                throw AbstractMessageLite.Builder.f(r3);
            }

            public StringTableTypes o() {
                StringTableTypes r3 = new StringTableTypes(this, null);
                if ((this.f89226b & 1) != 1) goto L5;
                this.f89227c = Collections.unmodifiableList(this.f89227c);
                this.f89226b &= -2;
            L5:
                StringTableTypes.q(r3, this.f89227c);
                if ((this.f89226b & 2) != 2) goto L8;
                this.f89228d = Collections.unmodifiableList(this.f89228d);
                this.f89226b &= -3;
            L8:
                StringTableTypes.s(r3, this.f89228d);
                return r3;
            }

            public Builder q() {
                return r().v(o());
            }

            public Builder v(StringTableTypes r3) {
                if (r3 != StringTableTypes.u()) goto L6;
                return this;
            L6:
                if (StringTableTypes.p(r3).isEmpty() == true) goto L12;
                if (this.f89227c.isEmpty() == false) goto L10;
                this.f89227c = StringTableTypes.p(r3);
                this.f89226b &= -2;
                goto L12
            L10:
                t();
                this.f89227c.addAll(StringTableTypes.p(r3));
            L12:
                if (StringTableTypes.r(r3).isEmpty() == false) goto L14;
            L17:
                l(i().d(StringTableTypes.t(r3)));
                return this;
            L14:
                if (this.f89228d.isEmpty() == false) goto L16;
                this.f89228d = StringTableTypes.r(r3);
                this.f89226b &= -3;
                goto L17
            L16:
                s();
                this.f89228d.addAll(StringTableTypes.r(r3));
                goto L17
            }

            public Builder w(CodedInputStream r3, ExtensionRegistryLite r4) {
                StringTableTypes r5 = null;
                StringTableTypes r6 = (StringTableTypes) StringTableTypes.f89219i.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                if (r6 == null) goto L6;
                v(r6);
            L6:
                return this;
            L9:
                e = move-exception;
                StringTableTypes r7 = (StringTableTypes) e.d();     // Catch: Throwable -> L7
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
        }

        public static final class Record extends GeneratedMessageLite implements RecordOrBuilder {

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private static final Record f89229n = null;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public static Parser f89230o;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ByteString f89231b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f89232c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f89233d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f89234e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f89235f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Operation f89236g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private List f89237h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f89238i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private List f89239j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private int f89240k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private byte f89241l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f89242m;

            public static final class Builder extends GeneratedMessageLite.Builder<Record, Builder> implements RecordOrBuilder {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private int f89243b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private int f89244c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private int f89245d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private Object f89246e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private Operation f89247f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private List f89248g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                private List f89249h;

                private Builder() {
                    this.f89244c = 1;
                    this.f89246e = "";
                    this.f89247f = Operation.f89250b;
                    List r3 = Collections.EMPTY_LIST;
                    this.f89248g = r3;
                    this.f89249h = r3;
                    u();
                }

                static /* synthetic */ Builder m() {
                    return r();
                }

                private static Builder r() {
                    return new Builder();
                }

                private void s() {
                    if ((this.f89243b & 32) == 32) goto L6;
                    this.f89249h = new ArrayList(this.f89249h);
                    this.f89243b |= 32;
                    return;
                }

                private void t() {
                    if ((this.f89243b & 16) == 16) goto L6;
                    this.f89248g = new ArrayList(this.f89248g);
                    this.f89243b |= 16;
                    return;
                }

                private void u() {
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
                    return v((Record) r3);
                }

                public Record n() {
                    Record r3 = o();
                    if (r3.isInitialized() == false) goto L6;
                    return r3;
                L6:
                    throw AbstractMessageLite.Builder.f(r3);
                }

                public Record o() {
                    Record r3 = new Record(this, null);
                    int r4 = this.f89243b;
                    int r5 = 1;
                    if ((r4 & 1) == 1) goto L6;
                    r5 = 0;
                L6:
                    Record.r(r3, this.f89244c);
                    if ((r4 & 2) != 2) goto L9;
                    r5 = r5 | 2;
                L9:
                    Record.s(r3, this.f89245d);
                    if ((r4 & 4) != 4) goto L12;
                    r5 = r5 | 4;
                L12:
                    Record.u(r3, this.f89246e);
                    if ((r4 & 8) != 8) goto L15;
                    r5 = r5 | 8;
                L15:
                    Record.v(r3, this.f89247f);
                    if ((this.f89243b & 16) != 16) goto L18;
                    this.f89248g = Collections.unmodifiableList(this.f89248g);
                    this.f89243b &= -17;
                L18:
                    Record.x(r3, this.f89248g);
                    if ((this.f89243b & 32) != 32) goto L21;
                    this.f89249h = Collections.unmodifiableList(this.f89249h);
                    this.f89243b &= -33;
                L21:
                    Record.z(r3, this.f89249h);
                    Record.p(r3, r5);
                    return r3;
                }

                public Builder q() {
                    return r().v(o());
                }

                public Builder v(Record r3) {
                    if (r3 != Record.A()) goto L6;
                    return this;
                L6:
                    if (r3.M() == false) goto L9;
                    z(r3.D());
                L9:
                    if (r3.L() == false) goto L12;
                    y(r3.C());
                L12:
                    if (r3.N() == false) goto L15;
                    this.f89243b |= 4;
                    this.f89246e = Record.t(r3);
                L15:
                    if (r3.K() == false) goto L18;
                    x(r3.B());
                L18:
                    if (Record.w(r3).isEmpty() == true) goto L24;
                    if (this.f89248g.isEmpty() == false) goto L22;
                    this.f89248g = Record.w(r3);
                    this.f89243b &= -17;
                    goto L24
                L22:
                    t();
                    this.f89248g.addAll(Record.w(r3));
                L24:
                    if (Record.y(r3).isEmpty() == false) goto L26;
                L29:
                    l(i().d(Record.q(r3)));
                    return this;
                L26:
                    if (this.f89249h.isEmpty() == false) goto L28;
                    this.f89249h = Record.y(r3);
                    this.f89243b &= -33;
                    goto L29
                L28:
                    s();
                    this.f89249h.addAll(Record.y(r3));
                    goto L29
                }

                public Builder w(CodedInputStream r3, ExtensionRegistryLite r4) {
                    Record r5 = null;
                    Record r6 = (Record) Record.f89230o.d(r3, r4);     // Catch: Throwable -> L7 InvalidProtocolBufferException -> L9
                    if (r6 == null) goto L6;
                    v(r6);
                L6:
                    return this;
                L9:
                    e = move-exception;
                    Record r7 = (Record) e.d();     // Catch: Throwable -> L7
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

                public Builder x(Operation r3) {
                    r3.getClass();
                    this.f89243b |= 8;
                    this.f89247f = r3;
                    return this;
                }

                public Builder y(int r3) {
                    this.f89243b |= 2;
                    this.f89245d = r3;
                    return this;
                }

                public Builder z(int r3) {
                    this.f89243b |= 1;
                    this.f89244c = r3;
                    return this;
                }
            }

            public static final enum Operation extends Enum<Operation> implements Internal.EnumLite {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final Operation f89250b = null;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public static final Operation f89251c = null;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public static final Operation f89252d = null;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private static Internal.EnumLiteMap f89253e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private static final /* synthetic */ Operation[] f89254f = null;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final int f89255a;

                static {
                    Operation r3 = new Operation(ListAdTypeShortCode.NONE, 0, 0, 0);
                    f89250b = r3;
                    Operation r4 = new Operation("INTERNAL_TO_CLASS_ID", 1, 1, 1);
                    f89251c = r4;
                    Operation r5 = new Operation("DESC_TO_CLASS_ID", 2, 2, 2);
                    f89252d = r5;
                    f89254f = new Operation[]{r3, r4, r5};
                    f89253e = new AnonymousClass1();
                }

                private Operation(String r3, int r4, int r5, int r6) {
                    super(r3, r4);
                    this.f89255a = r6;
                }

                public static Operation a(int r3) {
                    if (r3 == 0) goto L14;
                    if (r3 == 1) goto L12;
                    if (r3 == 2) goto L10;
                    return null;
                L10:
                    return f89252d;
                L12:
                    return f89251c;
                L14:
                    return f89250b;
                }

                public static Operation valueOf(String r3) {
                    return (Operation) Enum.valueOf(Operation.class, r3);
                }

                public static Operation[] values() {
                    return (Operation[]) f89254f.clone();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.f89255a;
                }
            }

            static {
                f89230o = new AnonymousClass1();
                Record r3 = new Record(true);
                f89229n = r3;
                r3.O();
            }

            /* synthetic */ Record(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
                this(r3, r4);
            }

            public static Record A() {
                return f89229n;
            }

            private void O() {
                this.f89233d = 1;
                this.f89234e = 0;
                this.f89235f = "";
                this.f89236g = Operation.f89250b;
                List r3 = Collections.EMPTY_LIST;
                this.f89237h = r3;
                this.f89239j = r3;
            }

            public static Builder P() {
                return Builder.m();
            }

            public static Builder Q(Record r3) {
                return P().v(r3);
            }

            static /* synthetic */ int p(Record r3, int r4) {
                r3.f89232c = r4;
                return r4;
            }

            static /* synthetic */ ByteString q(Record r3) {
                return r3.f89231b;
            }

            static /* synthetic */ int r(Record r3, int r4) {
                r3.f89233d = r4;
                return r4;
            }

            static /* synthetic */ int s(Record r3, int r4) {
                r3.f89234e = r4;
                return r4;
            }

            static /* synthetic */ Object t(Record r3) {
                return r3.f89235f;
            }

            static /* synthetic */ Object u(Record r3, Object r4) {
                r3.f89235f = r4;
                return r4;
            }

            static /* synthetic */ Operation v(Record r3, Operation r4) {
                r3.f89236g = r4;
                return r4;
            }

            static /* synthetic */ List w(Record r3) {
                return r3.f89237h;
            }

            static /* synthetic */ List x(Record r3, List r4) {
                r3.f89237h = r4;
                return r4;
            }

            static /* synthetic */ List y(Record r3) {
                return r3.f89239j;
            }

            static /* synthetic */ List z(Record r3, List r4) {
                r3.f89239j = r4;
                return r4;
            }

            public Operation B() {
                return this.f89236g;
            }

            public int C() {
                return this.f89234e;
            }

            public int D() {
                return this.f89233d;
            }

            public int E() {
                return this.f89239j.size();
            }

            public List F() {
                return this.f89239j;
            }

            public String G() {
                Object r3 = this.f89235f;
                if ((r3 instanceof String) == true) goto L5;
                ByteString r4 = (ByteString) r3;
                String r5 = r4.C();
                if (r4.p() == false) goto L9;
                this.f89235f = r5;
            L9:
                return r5;
            L5:
                return (String) r3;
            }

            public ByteString H() {
                Object r3 = this.f89235f;
                if ((r3 instanceof String) == false) goto L7;
                ByteString r4 = ByteString.h((String) r3);
                this.f89235f = r4;
                return r4;
            L7:
                return (ByteString) r3;
            }

            public int I() {
                return this.f89237h.size();
            }

            public List J() {
                return this.f89237h;
            }

            public boolean K() {
                if ((this.f89232c & 8) != 8) goto L6;
                return true;
            L6:
                return false;
            }

            public boolean L() {
                if ((this.f89232c & 2) != 2) goto L6;
                return true;
            L6:
                return false;
            }

            public boolean M() {
                if ((this.f89232c & 1) != 1) goto L5;
                return true;
            L5:
                return false;
            }

            public boolean N() {
                if ((this.f89232c & 4) != 4) goto L6;
                return true;
            L6:
                return false;
            }

            public Builder R() {
                return P();
            }

            public Builder S() {
                return Q(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public void b(CodedOutputStream r4) {
                getSerializedSize();
                if ((this.f89232c & 1) != 1) goto L6;
                r4.a0(1, this.f89233d);
            L6:
                if ((this.f89232c & 2) != 2) goto L9;
                r4.a0(2, this.f89234e);
            L9:
                if ((this.f89232c & 8) != 8) goto L12;
                r4.S(3, this.f89236g.getNumber());
            L12:
                if (J().size() <= 0) goto L14;
                r4.o0(34);
                r4.o0(this.f89238i);
            L14:
                int r3 = 0;
                int r5 = 0;
            L16:
                if (r5 >= this.f89237h.size()) goto L19;
                r4.b0(((Integer) this.f89237h.get(r5)).intValue());
                r5 = r5 + 1;
                goto L16
            L19:
                if (F().size() <= 0) goto L22;
                r4.o0(42);
                r4.o0(this.f89240k);
            L22:
                if (r3 >= this.f89239j.size()) goto L25;
                r4.b0(((Integer) this.f89239j.get(r3)).intValue());
                r3 = r3 + 1;
                goto L22
            L25:
                if ((this.f89232c & 4) != 4) goto L27;
                r4.O(6, H());
            L27:
                r4.i0(this.f89231b);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser getParserForType() {
                return f89230o;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int r3 = this.f89242m;
                if (r3 == (-1)) goto L5;
                return r3;
            L5:
                int r4 = 0;
                if ((this.f89232c & 1) != 1) goto L8;
                int r5 = CodedOutputStream.o(1, this.f89233d);
            L10:
                if ((this.f89232c & 2) != 2) goto L13;
                r5 = r5 + CodedOutputStream.o(2, this.f89234e);
            L13:
                if ((this.f89232c & 8) != 8) goto L15;
                r5 = r5 + CodedOutputStream.h(3, this.f89236g.getNumber());
            L15:
                int r6 = 0;
                int r7 = 0;
            L17:
                if (r6 >= this.f89237h.size()) goto L19;
                r7 = r7 + CodedOutputStream.p(((Integer) this.f89237h.get(r6)).intValue());
                r6 = r6 + 1;
                goto L17
            L19:
                int r8 = r5 + r7;
                if (J().isEmpty() == true) goto L22;
                r8 = (r8 + 1) + CodedOutputStream.p(r7);
            L22:
                this.f89238i = r7;
                int r9 = 0;
            L24:
                if (r4 >= this.f89239j.size()) goto L26;
                r9 = r9 + CodedOutputStream.p(((Integer) this.f89239j.get(r4)).intValue());
                r4 = r4 + 1;
                goto L24
            L26:
                int r10 = r8 + r9;
                if (F().isEmpty() == true) goto L29;
                r10 = (r10 + 1) + CodedOutputStream.p(r9);
            L29:
                this.f89240k = r9;
                if ((this.f89232c & 4) != 4) goto L32;
                r10 = r10 + CodedOutputStream.d(6, H());
            L32:
                int r11 = r10 + this.f89231b.size();
                this.f89242m = r11;
                return r11;
            L8:
                r5 = 0;
                goto L10
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte r3 = this.f89241l;
                if (r3 != 1) goto L5;
                return true;
            L5:
                if (r3 != 0) goto L8;
                return false;
            L8:
                this.f89241l = 1;
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
                return R();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
                return S();
            }

            /* synthetic */ Record(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
                this(r3);
            }

            private Record(GeneratedMessageLite.Builder r3) {
                super(r3);
                this.f89238i = -1;
                this.f89240k = -1;
                this.f89241l = -1;
                this.f89242m = -1;
                this.f89231b = r3.i();
            }

            private Record(boolean r3) {
                this.f89238i = -1;
                this.f89240k = -1;
                this.f89241l = -1;
                this.f89242m = -1;
                this.f89231b = ByteString.f89396a;
            }

            private Record(CodedInputStream r12, ExtensionRegistryLite r13) {
                this.f89238i = -1;
                this.f89240k = -1;
                this.f89241l = -1;
                this.f89242m = -1;
                O();
                ByteString.Output r3 = ByteString.v();
                CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
                boolean r5 = false;
                int r6 = 0;
            L4:
                if (r5 == true) goto L82;
                int r7 = r12.K();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                if (r7 == 0) goto L23;
                if (r7 != 8) goto L9;
                this.f89232c |= 1;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                this.f89233d = r12.s();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L4
            L9:
                if (r7 != 16) goto L11;
                this.f89232c |= 2;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                this.f89234e = r12.s();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L4
            L11:
                if (r7 != 24) goto L12;
                int r9 = r12.n();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                Operation r10 = Operation.a(r9);     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                if (r10 == null) goto L59;
                this.f89232c |= 8;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                this.f89236g = r10;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L4
            L59:
                r4.o0(r7);     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                r4.o0(r9);     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L4
            L12:
                if (r7 != 32) goto L14;
                if ((r6 & 16) == 16) goto L56;
                this.f89237h = new ArrayList();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                r6 = r6 | 16;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            L56:
                this.f89237h.add(Integer.valueOf(r12.s()));     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L4
            L14:
                if (r7 != 34) goto L16;
                int r8 = r12.j(r12.A());     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                if ((r6 & 16) == 16) goto L50;
                if (r12.e() <= 0) goto L50;
                this.f89237h = new ArrayList();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                r6 = r6 | 16;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            L50:
                if (r12.e() <= 0) goto L52;
                this.f89237h.add(Integer.valueOf(r12.s()));     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L50
            L52:
                r12.i(r8);     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L4
            L16:
                if (r7 != 40) goto L18;
                if ((r6 & 32) == 32) goto L43;
                this.f89239j = new ArrayList();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                r6 = r6 | 32;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            L43:
                this.f89239j.add(Integer.valueOf(r12.s()));     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L4
            L18:
                if (r7 != 42) goto L20;
                int r11 = r12.j(r12.A());     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                if ((r6 & 32) == 32) goto L37;
                if (r12.e() <= 0) goto L37;
                this.f89239j = new ArrayList();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                r6 = r6 | 32;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
            L37:
                if (r12.e() <= 0) goto L39;
                this.f89239j.add(Integer.valueOf(r12.s()));     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L37
            L39:
                r12.i(r11);     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L4
            L20:
                if (r7 != 50) goto L22;
                ByteString r14 = r12.l();     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                this.f89232c |= 4;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                this.f89235f = r14;     // Catch: Throwable -> L24 IOException -> L26 InvalidProtocolBufferException -> L28
                goto L4
            L22:
                if (n(r12, r4, r13, r7) == true) goto L4;
            L23:
                r5 = true;
                goto L4
            L24:
                th = move-exception;
                if ((r6 & 16) != 16) goto L72;
                this.f89237h = Collections.unmodifiableList(this.f89237h);
            L72:
                if ((r6 & 32) != 32) goto L97;
                this.f89239j = Collections.unmodifiableList(this.f89239j);
            L97:
                r4.I();     // Catch: IOException -> L95 Throwable -> L76
            L76:
                th = move-exception;
                this.f89231b = r3.k();
                throw th;
            L75:
                this.f89231b = r3.k();
                j();
                throw th;
            L28:
                e = move-exception;
                throw e.o(this);     // Catch: Throwable -> L24
            L26:
                e = move-exception;
                throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L24
            L82:
                if ((r6 & 16) != 16) goto L85;
                this.f89237h = Collections.unmodifiableList(this.f89237h);
            L85:
                if ((r6 & 32) != 32) goto L99;
                this.f89239j = Collections.unmodifiableList(this.f89239j);
            L99:
                r4.I();     // Catch: IOException -> L94 Throwable -> L89
            L89:
                th = move-exception;
                this.f89231b = r3.k();
                throw th;
            L88:
                this.f89231b = r3.k();
                j();
            }
        }

        public interface RecordOrBuilder extends MessageLiteOrBuilder {
        }

        static {
            f89219i = new AnonymousClass1();
            StringTableTypes r3 = new StringTableTypes(true);
            f89218h = r3;
            r3.x();
        }

        /* synthetic */ StringTableTypes(CodedInputStream r3, ExtensionRegistryLite r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        public static StringTableTypes B(InputStream r3, ExtensionRegistryLite r4) {
            return (StringTableTypes) f89219i.a(r3, r4);
        }

        static /* synthetic */ List p(StringTableTypes r3) {
            return r3.f89221c;
        }

        static /* synthetic */ List q(StringTableTypes r3, List r4) {
            r3.f89221c = r4;
            return r4;
        }

        static /* synthetic */ List r(StringTableTypes r3) {
            return r3.f89222d;
        }

        static /* synthetic */ List s(StringTableTypes r3, List r4) {
            r3.f89222d = r4;
            return r4;
        }

        static /* synthetic */ ByteString t(StringTableTypes r3) {
            return r3.f89220b;
        }

        public static StringTableTypes u() {
            return f89218h;
        }

        private void x() {
            List r3 = Collections.EMPTY_LIST;
            this.f89221c = r3;
            this.f89222d = r3;
        }

        public static Builder y() {
            return Builder.m();
        }

        public static Builder z(StringTableTypes r3) {
            return y().v(r3);
        }

        public Builder A() {
            return y();
        }

        public Builder C() {
            return z(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void b(CodedOutputStream r5) {
            getSerializedSize();
            int r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= this.f89221c.size()) goto L7;
            r5.d0(1, (MessageLite) this.f89221c.get(r4));
            r4 = r4 + 1;
            goto L4
        L7:
            if (v().size() <= 0) goto L10;
            r5.o0(42);
            r5.o0(this.f89223e);
        L10:
            if (r3 >= this.f89222d.size()) goto L12;
            r5.b0(((Integer) this.f89222d.get(r3)).intValue());
            r3 = r3 + 1;
            goto L10
        L12:
            r5.i0(this.f89220b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser getParserForType() {
            return f89219i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int r3 = this.f89225g;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            int r4 = 0;
            int r5 = 0;
            int r6 = 0;
        L7:
            if (r5 >= this.f89221c.size()) goto L9;
            r6 = r6 + CodedOutputStream.s(1, (MessageLite) this.f89221c.get(r5));
            r5 = r5 + 1;
            goto L7
        L9:
            int r7 = 0;
        L11:
            if (r4 >= this.f89222d.size()) goto L13;
            r7 = r7 + CodedOutputStream.p(((Integer) this.f89222d.get(r4)).intValue());
            r4 = r4 + 1;
            goto L11
        L13:
            int r8 = r6 + r7;
            if (v().isEmpty() == true) goto L16;
            r8 = (r8 + 1) + CodedOutputStream.p(r7);
        L16:
            this.f89223e = r7;
            int r9 = r8 + this.f89220b.size();
            this.f89225g = r9;
            return r9;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte r3 = this.f89224f;
            if (r3 != 1) goto L5;
            return true;
        L5:
            if (r3 != 0) goto L8;
            return false;
        L8:
            this.f89224f = 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return A();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return C();
        }

        public List v() {
            return this.f89222d;
        }

        public List w() {
            return this.f89221c;
        }

        /* synthetic */ StringTableTypes(GeneratedMessageLite.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private StringTableTypes(GeneratedMessageLite.Builder r3) {
            super(r3);
            this.f89223e = -1;
            this.f89224f = -1;
            this.f89225g = -1;
            this.f89220b = r3.i();
        }

        private StringTableTypes(boolean r3) {
            this.f89223e = -1;
            this.f89224f = -1;
            this.f89225g = -1;
            this.f89220b = ByteString.f89396a;
        }

        private StringTableTypes(CodedInputStream r10, ExtensionRegistryLite r11) {
            this.f89223e = -1;
            this.f89224f = -1;
            this.f89225g = -1;
            x();
            ByteString.Output r3 = ByteString.v();
            CodedOutputStream r4 = CodedOutputStream.J(r3, 1);
            boolean r5 = false;
            int r6 = 0;
        L4:
            if (r5 == true) goto L58;
            int r7 = r10.K();     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
            if (r7 == 0) goto L15;
            if (r7 != 10) goto L10;
            if ((r6 & 1) == 1) goto L38;
            this.f89221c = new ArrayList();     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
            r6 = r6 | 1;     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
        L38:
            this.f89221c.add(r10.u(Record.f89230o, r11));     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
            goto L4
        L10:
            if (r7 != 40) goto L12;
            if ((r6 & 2) == 2) goto L34;
            this.f89222d = new ArrayList();     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
            r6 = r6 | 2;     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
        L34:
            this.f89222d.add(Integer.valueOf(r10.s()));     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
            goto L4
        L12:
            if (r7 != 42) goto L14;
            int r8 = r10.j(r10.A());     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
            if ((r6 & 2) == 2) goto L28;
            if (r10.e() <= 0) goto L28;
            this.f89222d = new ArrayList();     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
            r6 = r6 | 2;     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
        L28:
            if (r10.e() <= 0) goto L30;
            this.f89222d.add(Integer.valueOf(r10.s()));     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
            goto L28
        L30:
            r10.i(r8);     // Catch: Throwable -> L16 IOException -> L18 InvalidProtocolBufferException -> L20
            goto L4
        L14:
            if (n(r10, r4, r11, r7) == true) goto L4;
        L15:
            r5 = true;
            goto L4
        L16:
            th = move-exception;
            if ((r6 & 1) != 1) goto L48;
            this.f89221c = Collections.unmodifiableList(this.f89221c);
        L48:
            if ((r6 & 2) != 2) goto L74;
            this.f89222d = Collections.unmodifiableList(this.f89222d);
        L74:
            r4.I();     // Catch: IOException -> L71 Throwable -> L52
        L52:
            th = move-exception;
            this.f89220b = r3.k();
            throw th;
        L51:
            this.f89220b = r3.k();
            j();
            throw th;
        L20:
            e = move-exception;
            throw e.o(this);     // Catch: Throwable -> L16
        L18:
            e = move-exception;
            throw new InvalidProtocolBufferException(e.getMessage()).o(this);     // Catch: Throwable -> L16
        L58:
            if ((r6 & 1) != 1) goto L61;
            this.f89221c = Collections.unmodifiableList(this.f89221c);
        L61:
            if ((r6 & 2) != 2) goto L76;
            this.f89222d = Collections.unmodifiableList(this.f89222d);
        L76:
            r4.I();     // Catch: IOException -> L70 Throwable -> L65
        L65:
            th = move-exception;
            this.f89220b = r3.k();
            throw th;
        L64:
            this.f89220b = r3.k();
            j();
        }
    }

    public interface StringTableTypesOrBuilder extends MessageLiteOrBuilder {
    }

    static {
        ProtoBuf.Constructor r3 = ProtoBuf.Constructor.F();
        JvmMethodSignature r4 = JvmMethodSignature.t();
        JvmMethodSignature r5 = JvmMethodSignature.t();
        WireFormat.FieldType r7 = WireFormat.FieldType.f89526m;
        f89165a = GeneratedMessageLite.m(r3, r4, r5, null, 100, r7, JvmMethodSignature.class);
        f89166b = GeneratedMessageLite.m(ProtoBuf.Function.Y(), JvmMethodSignature.t(), JvmMethodSignature.t(), null, 100, r7, JvmMethodSignature.class);
        ProtoBuf.Function r8 = ProtoBuf.Function.Y();
        WireFormat.FieldType r14 = WireFormat.FieldType.f89520g;
        f89167c = GeneratedMessageLite.m(r8, 0, null, null, 101, r14, Integer.class);
        f89168d = GeneratedMessageLite.m(ProtoBuf.Property.W(), JvmPropertySignature.w(), JvmPropertySignature.w(), null, 100, r7, JvmPropertySignature.class);
        f89169e = GeneratedMessageLite.m(ProtoBuf.Property.W(), 0, null, null, 101, r14, Integer.class);
        f89170f = GeneratedMessageLite.k(ProtoBuf.Type.V(), ProtoBuf.Annotation.x(), null, 100, r7, false, ProtoBuf.Annotation.class);
        f89171g = GeneratedMessageLite.m(ProtoBuf.Type.V(), Boolean.FALSE, null, null, 101, WireFormat.FieldType.f89523j, Boolean.class);
        f89172h = GeneratedMessageLite.k(ProtoBuf.TypeParameter.I(), ProtoBuf.Annotation.x(), null, 100, r7, false, ProtoBuf.Annotation.class);
        f89173i = GeneratedMessageLite.m(ProtoBuf.Class.w0(), 0, null, null, 101, r14, Integer.class);
        f89174j = GeneratedMessageLite.k(ProtoBuf.Class.w0(), ProtoBuf.Property.W(), null, 102, r7, false, ProtoBuf.Property.class);
        f89175k = GeneratedMessageLite.m(ProtoBuf.Class.w0(), 0, null, null, 103, r14, Integer.class);
        f89176l = GeneratedMessageLite.m(ProtoBuf.Class.w0(), 0, null, null, 104, r14, Integer.class);
        f89177m = GeneratedMessageLite.m(ProtoBuf.Package.I(), 0, null, null, 101, r14, Integer.class);
        f89178n = GeneratedMessageLite.k(ProtoBuf.Package.I(), ProtoBuf.Property.W(), null, 102, r7, false, ProtoBuf.Property.class);
    }

    public static void a(ExtensionRegistryLite r3) {
        r3.a(f89165a);
        r3.a(f89166b);
        r3.a(f89167c);
        r3.a(f89168d);
        r3.a(f89169e);
        r3.a(f89170f);
        r3.a(f89171g);
        r3.a(f89172h);
        r3.a(f89173i);
        r3.a(f89174j);
        r3.a(f89175k);
        r3.a(f89176l);
        r3.a(f89177m);
        r3.a(f89178n);
    }
}
