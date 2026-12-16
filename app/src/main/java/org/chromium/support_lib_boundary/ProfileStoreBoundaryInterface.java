package org.chromium.support_lib_boundary;

import java.lang.reflect.InvocationHandler;
import java.util.List;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface ProfileStoreBoundaryInterface {
    boolean deleteProfile(String r3);

    List<String> getAllProfileNames();

    InvocationHandler getOrCreateProfile(String r3);

    InvocationHandler getProfile(String r3);
}
