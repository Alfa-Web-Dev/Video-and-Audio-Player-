package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public interface MemberScope extends ResolutionScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f89832a = null;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f89833a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Function1 f89834b = null;

        static {
            f89833a = new Companion();
            f89834b = MemberScope$Companion$ALL_NAME_FILTER$1.f89835i;
        }

        private Companion() {
        }

        public final Function1 a() {
            return f89834b;
        }
    }

    public static final class DefaultImpls {
    }

    public static final class Empty extends MemberScopeImpl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Empty f89836b = null;

        static {
            f89836b = new Empty();
        }

        private Empty() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Set a() {
            return SetsKt.e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Set d() {
            return SetsKt.e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Set e() {
            return SetsKt.e();
        }
    }

    static {
        f89832a = Companion.f89833a;
    }

    Set a();

    Collection b(Name r3, LookupLocation r4);

    Collection c(Name r3, LookupLocation r4);

    Set d();

    Set e();
}
