package com.google.android.gms.dynamic;

import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.RetainForClient;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
@RetainForClient
@KeepForSdk
public final class ObjectWrapper<T> extends IObjectWrapper.Stub {
    private final Object zza;

    private ObjectWrapper(Object r3) {
        this.zza = r3;
    }

    @NonNull
    @KeepForSdk
    public static <T> T unwrap(@NonNull IObjectWrapper r7) {
        if ((r7 instanceof ObjectWrapper) == true) goto L5;
        IBinder r8 = r7.asBinder();
        Field[] r3 = r8.getClass().getDeclaredFields();
        int r4 = r3.length;
        int r5 = 0;
        Field r6 = null;
        int r9 = 0;
    L7:
        if (r5 >= r4) goto L13;
        Field r10 = r3[r5];
        if (r10.isSynthetic() == true) goto L11;
        r9 = r9 + 1;
        r6 = r10;
    L11:
        r5 = r5 + 1;
        goto L7
    L13:
        if (r9 != 1) goto L27;
        Preconditions.checkNotNull(r6);
        if (r6.isAccessible() == true) goto L26;
        r6.setAccessible(true);
        return (T) r6.get(r8);
    L19:
        e = move-exception;
        throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
    L22:
        e = move-exception;
        throw new IllegalArgumentException("Binder object is null.", e);
    L26:
        throw new IllegalArgumentException("IObjectWrapper declared field not private!");
    L27:
        int r11 = r3.length;
        StringBuilder r12 = new StringBuilder(String.valueOf(r11).length() + 53);
        r12.append("Unexpected number of IObjectWrapper declared fields: ");
        r12.append(r11);
        throw new IllegalArgumentException(r12.toString());
    L5:
        return (T) ((ObjectWrapper) r7).zza;
    }

    @NonNull
    @KeepForSdk
    public static <T> IObjectWrapper wrap(@NonNull T r3) {
        return new ObjectWrapper(r3);
    }
}
