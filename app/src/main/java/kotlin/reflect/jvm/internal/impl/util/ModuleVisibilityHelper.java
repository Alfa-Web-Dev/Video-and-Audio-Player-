package kotlin.reflect.jvm.internal.impl.util;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public interface ModuleVisibilityHelper {

    public static final class EMPTY implements ModuleVisibilityHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EMPTY f90570a = null;

        static {
            f90570a = new EMPTY();
        }

        private EMPTY() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.ModuleVisibilityHelper
        public boolean a(DeclarationDescriptor r3, DeclarationDescriptor r4) {
            Intrinsics.h(r3, "what");
            Intrinsics.h(r4, TypedValues.TransitionType.S_FROM);
            return true;
        }
    }

    boolean a(DeclarationDescriptor r3, DeclarationDescriptor r4);
}
