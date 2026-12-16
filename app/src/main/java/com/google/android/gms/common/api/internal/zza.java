package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zza extends Fragment implements LifecycleFragment {
    private static final WeakHashMap zza = null;
    private final zzc zzb;

    static {
        zza = new WeakHashMap();
    }

    public zza() {
        this.zzb = new zzc();
    }

    public static zza zza(Activity r4) {
        WeakHashMap r3 = zza;
        WeakReference r5 = (WeakReference) r3.get(r4);
        if (r5 == null) goto L18;
        zza r6 = (zza) r5.get();
        if (r6 == null) goto L18;
        return r6;
    L18:
        zza r7 = (zza) r4.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");     // Catch: ClassCastException -> L15
        if (r7 != null) goto L11;
    L12:
        r7 = new zza();
        r4.getFragmentManager().beginTransaction().add(r7, "LifecycleFragmentImpl").commitAllowingStateLoss();
    L13:
        r3.put(r4, new WeakReference(r7));
        return r7;
    L11:
        if (r7.isRemoving() == false) goto L13;
    L15:
        e = move-exception;
        throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final void addCallback(String r3, @NonNull LifecycleCallback r4) {
        this.zzb.zzb(r3, r4);
    }

    @Override // android.app.Fragment
    public final void dump(String r3, @Nullable FileDescriptor r4, PrintWriter r5, @Nullable String[] r6) {
        super.dump(r3, r4, r5, r6);
        this.zzb.zzl(r3, r4, r5, r6);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    @Nullable
    public final <T extends LifecycleCallback> T getCallbackOrNull(String r3, Class<T> r4) {
        return (T) this.zzb.zza(r3, r4);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    @Nullable
    public final Activity getLifecycleActivity() {
        return getActivity();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final boolean isCreated() {
        return this.zzb.zzc();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final boolean isStarted() {
        return this.zzb.zzd();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int r3, int r4, @Nullable Intent r5) {
        super.onActivityResult(r3, r4, r5);
        this.zzb.zzh(r3, r4, r5);
    }

    @Override // android.app.Fragment
    public final void onCreate(@Nullable Bundle r3) {
        super.onCreate(r3);
        this.zzb.zze(r3);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.zzb.zzk();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.zzb.zzg();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle r3) {
        super.onSaveInstanceState(r3);
        this.zzb.zzi(r3);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.zzb.zzf();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.zzb.zzj();
    }
}
