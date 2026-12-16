package dagger.hilt.android.flags;

import android.content.Context;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.EntryPointAccessors;
import dagger.hilt.internal.Preconditions;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.util.Set;
import javax.inject.Qualifier;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentGetContextFix {

    @Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD})
    @Qualifier
    public @interface DisableFragmentGetContextFix {
    }

    @EntryPoint
    @InstallIn
    public interface FragmentGetContextFixEntryPoint {
        Set c();
    }

    @Module
    @InstallIn
    static abstract class FragmentGetContextFixModule {
    }

    public static boolean a(Context r4) {
        Set r5 = ((FragmentGetContextFixEntryPoint) EntryPointAccessors.a(r4, FragmentGetContextFixEntryPoint.class)).c();
        if (r5.size() > 1) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.c(r3, "Cannot bind the flag @DisableFragmentGetContextFix more than once.", new Object[0]);
        if (r5.isEmpty() == false) goto L10;
        return true;
    L10:
        return ((Boolean) r5.iterator().next()).booleanValue();
    L5:
        r3 = false;
        goto L6
    }
}
