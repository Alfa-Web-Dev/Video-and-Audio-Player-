package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzcc implements SharedPreferences.Editor {
    boolean zza;
    final Set zzb;
    final Map zzc;
    final /* synthetic */ zzcd zzd;

    /* synthetic */ zzcc(zzcd r3, byte[] r4) {
        Objects.requireNonNull(r3);
        this.zzd = r3;
        this.zza = false;
        this.zzb = new HashSet();
        this.zzc = new HashMap();
    }

    private final void zza(String r3, Object r4) {
        if (r4 == null) goto L5;
        this.zzc.put(r3, r4);
        return;
    L5:
        remove(r3);
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.zza = true;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        if (this.zza == false) goto L5;
        this.zzd.zza().clear();
    L5:
        zzcd r3 = this.zzd;
        Set r4 = this.zzb;
        r3.zza().keySet().removeAll(r4);
        Map r5 = this.zzc;
        Iterator r6 = r5.entrySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        Map.Entry r7 = (Map.Entry) r6.next();
        String r8 = (String) r7.getKey();
        Object r9 = r7.getValue();
        r3.zza().put(r8, r9);
        goto L7
    L9:
        Iterator r10 = r3.zzb().iterator();
    L11:
        if (r10.hasNext() == false) goto L17;
        SharedPreferences.OnSharedPreferenceChangeListener r11 = (SharedPreferences.OnSharedPreferenceChangeListener) r10.next();
        UnmodifiableIterator r12 = Sets.p(r4, r5.keySet()).e();
    L14:
        if (r12.hasNext() == false) goto L11;
        r11.onSharedPreferenceChanged(r3, (String) r12.next());
        goto L14
    L17:
        if (this.zza == false) goto L19;
        return true;
    L19:
        if (r4.isEmpty() == true) goto L21;
        return true;
    L21:
        if (r5.isEmpty() == false) goto L31;
        return false;
    L31:
        return true;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String r3, boolean r4) {
        zza(r3, Boolean.valueOf(r4));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String r3, float r4) {
        zza(r3, Float.valueOf(r4));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String r3, int r4) {
        zza(r3, Integer.valueOf(r4));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String r3, long r4) {
        zza(r3, Long.valueOf(r4));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String r3, String r4) {
        zza(r3, r4);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String r3, Set r4) {
        zza(r3, r4);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String r3) {
        this.zzb.add(r3);
        return this;
    }
}
