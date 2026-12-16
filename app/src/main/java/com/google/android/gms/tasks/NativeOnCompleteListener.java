package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class NativeOnCompleteListener implements OnCompleteListener<Object> {
    private final long zza;

    @KeepForSdk
    public NativeOnCompleteListener(long r3) {
        this.zza = r3;
    }

    @KeepForSdk
    public static void createAndAddCallback(@NonNull Task<Object> r3, long r4) {
        r3.addOnCompleteListener(new NativeOnCompleteListener(r4));
    }

    @KeepForSdk
    public native void nativeOnComplete(long r3, @Nullable Object r4, boolean r5, boolean r6, @Nullable String r7);

    @Override // com.google.android.gms.tasks.OnCompleteListener
    @KeepForSdk
    public void onComplete(@NonNull Task<Object> r10) {
        if (r10.isSuccessful() == false) goto L6;
        Object r5 = r10.getResult();
        String r8 = null;
    L11:
        nativeOnComplete(this.zza, r5, r10.isSuccessful(), r10.isCanceled(), r8);
        return;
    L6:
        if (r10.isCanceled() == true) goto L10;
        Exception r3 = r10.getException();
        if (r3 == null) goto L10;
        r8 = r3.getMessage();
        r5 = null;
    L10:
        r5 = null;
        r8 = null;
        goto L11
    }
}
