package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public interface ResolutionScope {

    @SourceDebugExtension
    public static final class DefaultImpls {
        public static /* synthetic */ Collection a(ResolutionScope r3, DescriptorKindFilter r4, Function1 r5, int r6, Object r7) {
            if (r7 != null) goto L12;
            if ((r6 & 1) == 0) goto L7;
            r4 = DescriptorKindFilter.f89807o;
        L7:
            if ((r6 & 2) == 0) goto L10;
            r5 = MemberScope.f89832a.a();
        L10:
            return r3.g(r4, r5);
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
        }
    }

    ClassifierDescriptor f(Name r3, LookupLocation r4);

    Collection g(DescriptorKindFilter r3, Function1 r4);
}
