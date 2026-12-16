package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.Looper;
import androidx.mediarouter.media.MediaRouteSelector;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.gms.cast.CastMediaControlIntent;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzay extends MediaRouter.Callback {
    private static final Logger zzb = null;
    public final zzaw zza;
    private final Set zzc;
    private final Map zzd;
    private final LinkedHashSet zze;
    private final zzax zzf;

    static {
        zzb = new Logger("MRDiscoveryCallback");
    }

    public zzay(Context r3) {
        this.zzf = new zzax(r3);
        this.zzd = Collections.synchronizedMap(new HashMap());
        this.zze = new LinkedHashSet();
        this.zzc = Collections.synchronizedSet(new LinkedHashSet());
        this.zza = new zzaw(this);
    }

    @Override // androidx.mediarouter.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter r3, MediaRouter.RouteInfo r4) {
        zzb.d("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        zzf(r4, true);
    }

    @Override // androidx.mediarouter.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter r3, MediaRouter.RouteInfo r4) {
        zzb.d("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        zzf(r4, true);
    }

    @Override // androidx.mediarouter.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter r4, MediaRouter.RouteInfo r5) {
        zzb.d("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        zzf(r5, false);
    }

    public final void zza(List r8) {
        zzb.d("SetRouteDiscovery for " + r8.size() + " IDs", new Object[0]);
        LinkedHashSet r3 = new LinkedHashSet();
        Iterator r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        r3.add(zzen.zza((String) r9.next()));
        goto L4
    L6:
        zzb.d("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.zzd.keySet())), new Object[0]);
        HashMap r10 = new HashMap();
        Map r4 = this.zzd;
        monitor-enter(r4);
        Iterator r5 = r3.iterator();     // Catch: Throwable -> L14
    L10:
        if (r5.hasNext() == false) goto L16;
        String r6 = (String) r5.next();     // Catch: Throwable -> L14
        zzav r7 = (zzav) this.zzd.get(zzen.zza(r6));     // Catch: Throwable -> L14
        if (r7 == null) goto L10;
        r10.put(r6, r7);     // Catch: Throwable -> L14
        goto L10
    L16:
        this.zzd.clear();     // Catch: Throwable -> L14
        this.zzd.putAll(r10);     // Catch: Throwable -> L14
        monitor-exit(r4);     // Catch: Throwable -> L14
        zzb.d("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.zzd.keySet())), new Object[0]);
        LinkedHashSet r11 = this.zze;
        monitor-enter(r11);
        this.zze.clear();     // Catch: Throwable -> L24
        this.zze.addAll(r3);     // Catch: Throwable -> L24
        monitor-exit(r11);     // Catch: Throwable -> L24
        zzb();
        return;
    L24:
        th = move-exception;
        throw th;
    L14:
        th = move-exception;
        throw th;
    }

    final void zzb() {
        Logger r3 = zzb;
        r3.d("Starting RouteDiscovery with " + this.zze.size() + " IDs", new Object[0]);
        r3.d("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.zzd.keySet())), new Object[0]);
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        zzc();
        return;
    L6:
        new zzdy(Looper.getMainLooper()).post(new zzau(this));
    }

    final void zzc() {
        this.zzf.zzb(this);
        LinkedHashSet r3 = this.zze;
        monitor-enter(r3);
        Iterator r4 = this.zze.iterator();     // Catch: Throwable -> L10
    L6:
        if (r4.hasNext() == false) goto L13;
        String r5 = (String) r4.next();     // Catch: Throwable -> L10
        MediaRouteSelector r6 = new MediaRouteSelector.Builder().addControlCategory(CastMediaControlIntent.categoryForCast(r5)).build();     // Catch: Throwable -> L10
        if (((zzav) this.zzd.get(r5)) != null) goto L12;
        this.zzd.put(r5, new zzav(r6));     // Catch: Throwable -> L10
    L12:
        zzb.d("Adding mediaRouter callback for control category " + CastMediaControlIntent.categoryForCast(r5), new Object[0]);     // Catch: Throwable -> L10
        this.zzf.zza().addCallback(r6, this, 4);     // Catch: Throwable -> L10
        goto L6
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L10
        zzb.d("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.zzd.keySet())), new Object[0]);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void zzd() {
        zzb.d("Stopping RouteDiscovery.", new Object[0]);
        this.zzd.clear();
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        this.zzf.zzb(this);
        return;
    L6:
        new zzdy(Looper.getMainLooper()).post(new zzat(this));
    }

    final void zze() {
        this.zzf.zzb(this);
    }

    @VisibleForTesting
    public final void zzf(MediaRouter.RouteInfo r10, boolean r11) {
        Logger r3 = zzb;
        r3.d("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", new Object[]{Boolean.valueOf(r11), r10});
        Map r4 = this.zzd;
        monitor-enter(r4);
        r3.d("appIdToRouteInfo has these appId route keys: " + String.valueOf(this.zzd.keySet()), new Object[0]);     // Catch: Throwable -> L13
        Iterator r5 = this.zzd.entrySet().iterator();     // Catch: Throwable -> L13
        boolean r6 = false;
    L6:
        if (r5.hasNext() == false) goto L19;
        Map.Entry r7 = (Map.Entry) r5.next();     // Catch: Throwable -> L13
        String r8 = (String) r7.getKey();     // Catch: Throwable -> L13
        zzav r9 = (zzav) r7.getValue();     // Catch: Throwable -> L13
        if (r10.matchesSelector(r9.zzb) == false) goto L6;
        if (r11 == false) goto L16;
        Logger r12 = zzb;     // Catch: Throwable -> L13
        r12.d("Adding/updating route for appId " + r8, new Object[0]);     // Catch: Throwable -> L13
        boolean r13 = r9.zza.add(r10);     // Catch: Throwable -> L13
        if (r13 == true) goto L15;
        r12.w("Route " + String.valueOf(r10) + " already exists for appId " + r8, new Object[0]);     // Catch: Throwable -> L13
    L15:
        r6 = r13;
        goto L6
    L16:
        Logger r14 = zzb;     // Catch: Throwable -> L13
        r14.d("Removing route for appId " + r8, new Object[0]);     // Catch: Throwable -> L13
        r13 = r9.zza.remove(r10);     // Catch: Throwable -> L13
        if (r13 == true) goto L15;
        r14.w("Route " + String.valueOf(r10) + " already removed from appId " + r8, new Object[0]);     // Catch: Throwable -> L13
        goto L15
    L19:
        monitor-exit(r4);     // Catch: Throwable -> L13
        if (r6 == false) goto L50;
        zzb.d("Invoking callback.onRouteUpdated.", new Object[0]);
        Set r15 = this.zzc;
        monitor-enter(r15);
        HashMap r16 = new HashMap();     // Catch: Throwable -> L42
        Map r17 = this.zzd;     // Catch: Throwable -> L42
        monitor-enter(r17);     // Catch: Throwable -> L42
        Iterator r18 = this.zzd.keySet().iterator();     // Catch: Throwable -> L31
    L27:
        if (r18.hasNext() == false) goto L37;
        String r19 = (String) r18.next();     // Catch: Throwable -> L31
        zzav r20 = (zzav) this.zzd.get(zzen.zza(r19));     // Catch: Throwable -> L31
        if (r20 != null) goto L33;
        zzfl r21 = zzfl.zzk();     // Catch: Throwable -> L31
    L35:
        if (r21.isEmpty() == true) goto L27;
        r16.put(r19, r21);     // Catch: Throwable -> L31
        goto L27
    L33:
        r21 = zzfl.zzj(r20.zza);     // Catch: Throwable -> L31
        goto L35
    L37:
        monitor-exit(r17);     // Catch: Throwable -> L31
        zzfk.zzc(r16.entrySet());     // Catch: Throwable -> L42
        Iterator r110 = this.zzc.iterator();     // Catch: Throwable -> L42
    L40:
        if (r110.hasNext() == false) goto L44;
        ((com.google.android.gms.cast.framework.zzaw) r110.next()).zza();     // Catch: Throwable -> L42
        goto L40
    L44:
        monitor-exit(r15);     // Catch: Throwable -> L42
        return;
    L31:
        th = move-exception;
        throw th;     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        throw th;
    L50:
        return;
    L13:
        th = move-exception;
        throw th;
    }
}
