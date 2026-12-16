package androidx.test.internal.platform.reflect;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ReflectionException extends Exception {
    ReflectionException(Exception r3) {
        super("Reflection access failed", r3);
    }
}
