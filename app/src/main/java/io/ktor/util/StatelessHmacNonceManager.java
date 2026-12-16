package io.ktor.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/StatelessHmacNonceManager;", "Lio/ktor/util/NonceManager;", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StatelessHmacNonceManager implements NonceManager {

    /* JADX INFO: renamed from: io.ktor.util.StatelessHmacNonceManager$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    final class AnonymousClass1 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final AnonymousClass1 f83929i = null;

        static {
            f83929i = new AnonymousClass1();
        }

        AnonymousClass1() {
            super(0);
        }

        public final String d() {
            return CryptoKt.a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return d();
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.StatelessHmacNonceManager$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    final class AnonymousClass2 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final AnonymousClass2 f83930i = null;

        static {
            f83930i = new AnonymousClass2();
        }

        AnonymousClass2() {
            super(0);
        }

        public final String d() {
            return CryptoKt.a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return d();
        }
    }
}
