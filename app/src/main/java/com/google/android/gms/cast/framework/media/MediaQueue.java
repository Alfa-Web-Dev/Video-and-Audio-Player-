package com.google.android.gms.cast.framework.media;

import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import android.util.SparseIntArray;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.cast.MediaQueueItem;
import com.google.android.gms.cast.MediaStatus;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.cast.zzdy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
@MainThread
public class MediaQueue {

    @VisibleForTesting
    long zza;

    @VisibleForTesting
    List zzb;

    @VisibleForTesting
    final SparseIntArray zzc;

    @VisibleForTesting
    LruCache zzd;

    @VisibleForTesting
    final List zze;

    @VisibleForTesting
    final Deque zzf;
    private final Logger zzg;
    private final RemoteMediaClient zzh;
    private final int zzi;
    private final Handler zzj;
    private final TimerTask zzk;

    @Nullable
    private PendingResult zzl;

    @Nullable
    private PendingResult zzm;
    private final Set zzn;

    public static abstract class Callback {
        public Callback() {
        }

        public void itemsInsertedInRange(int r3, int r4) {
        }

        public void itemsReloaded() {
        }

        public void itemsRemovedAtIndexes(@NonNull int[] r3) {
        }

        public void itemsReorderedAtIndexes(@NonNull List<Integer> r3, int r4) {
        }

        public void itemsUpdatedAtIndexes(@NonNull int[] r3) {
        }

        public void mediaQueueChanged() {
        }

        public void mediaQueueWillChange() {
        }
    }

    @VisibleForTesting
    MediaQueue(RemoteMediaClient r3, int r4, int r5) {
        this.zzn = Collections.synchronizedSet(new HashSet());
        this.zzg = new Logger("MediaQueue");
        this.zzh = r3;
        this.zzi = Math.max(20, 1);
        this.zzb = new ArrayList();
        this.zzc = new SparseIntArray();
        this.zze = new ArrayList();
        this.zzf = new ArrayDeque(20);
        this.zzj = new zzdy(Looper.getMainLooper());
        this.zzk = new zzq(this);
        r3.registerCallback(new zzs(this));
        zzt(20);
        this.zza = zzp();
        zzo();
    }

    static /* bridge */ /* synthetic */ long zza(MediaQueue r3) {
        return r3.zzp();
    }

    static /* bridge */ /* synthetic */ Logger zzb(MediaQueue r3) {
        return r3.zzg;
    }

    static /* bridge */ /* synthetic */ void zzc(MediaQueue r3) {
        r3.zzu();
    }

    static /* bridge */ /* synthetic */ void zzd(MediaQueue r3) {
        r3.zzv();
    }

    static /* bridge */ /* synthetic */ void zze(MediaQueue r3, int r4, int r5) {
        Set r6 = r3.zzn;
        monitor-enter(r6);
        Iterator r7 = r3.zzn.iterator();     // Catch: Throwable -> L8
    L6:
        if (r7.hasNext() == false) goto L10;
        ((Callback) r7.next()).itemsInsertedInRange(r4, r5);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r6);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ void zzf(MediaQueue r3, int[] r4) {
        Set r5 = r3.zzn;
        monitor-enter(r5);
        Iterator r6 = r3.zzn.iterator();     // Catch: Throwable -> L8
    L6:
        if (r6.hasNext() == false) goto L10;
        ((Callback) r6.next()).itemsRemovedAtIndexes(r4);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r5);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ void zzg(MediaQueue r3, List r4, int r5) {
        Set r6 = r3.zzn;
        monitor-enter(r6);
        Iterator r7 = r3.zzn.iterator();     // Catch: Throwable -> L8
    L6:
        if (r7.hasNext() == false) goto L10;
        ((Callback) r7.next()).itemsReorderedAtIndexes(r4, r5);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r6);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ void zzh(MediaQueue r3, int[] r4) {
        r3.zzw(r4);
    }

    static /* bridge */ /* synthetic */ void zzi(MediaQueue r3) {
        r3.zzx();
    }

    static /* bridge */ /* synthetic */ void zzj(final MediaQueue r4) {
        if (r4.zzf.isEmpty() == false) goto L6;
        return;
    L6:
        if (r4.zzl == null) goto L8;
        return;
    L8:
        if (r4.zza == 0) goto L12;
        PendingResult r3 = r4.zzh.zzj(CastUtils.zzf(r4.zzf));
        r4.zzl = r3;
        r3.setResultCallback(new zzp(r4));
        r4.zzf.clear();
        return;
    }

    static /* bridge */ /* synthetic */ void zzk(MediaQueue r3) {
        r3.zzc.clear();
        int r4 = 0;
    L4:
        if (r4 >= r3.zzb.size()) goto L6;
        int r5 = ((Integer) r3.zzb.get(r4)).intValue();
        r3.zzc.put(r5, r4);
        r4 = r4 + 1;
        goto L4
    }

    private final long zzp() {
        MediaStatus r3 = this.zzh.getMediaStatus();
        if (r3 != null) goto L5;
        return 0;
    L5:
        if (r3.zzd() == false) goto L8;
        return 0;
    L8:
        return r3.zzb();
    }

    private final void zzq() {
        this.zzj.removeCallbacks(this.zzk);
    }

    private final void zzr() {
        PendingResult r3 = this.zzm;
        if (r3 == null) goto L6;
        r3.cancel();
        this.zzm = null;
        return;
    }

    private final void zzs() {
        PendingResult r3 = this.zzl;
        if (r3 == null) goto L6;
        r3.cancel();
        this.zzl = null;
        return;
    }

    private final void zzt(int r3) {
        this.zzd = new zzr(this, r3);
    }

    private final void zzu() {
        Set r3 = this.zzn;
        monitor-enter(r3);
        Iterator r4 = this.zzn.iterator();     // Catch: Throwable -> L8
    L6:
        if (r4.hasNext() == false) goto L10;
        ((Callback) r4.next()).mediaQueueChanged();     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private final void zzv() {
        Set r3 = this.zzn;
        monitor-enter(r3);
        Iterator r4 = this.zzn.iterator();     // Catch: Throwable -> L8
    L6:
        if (r4.hasNext() == false) goto L10;
        ((Callback) r4.next()).itemsReloaded();     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private final void zzw(int[] r4) {
        Set r3 = this.zzn;
        monitor-enter(r3);
        Iterator r5 = this.zzn.iterator();     // Catch: Throwable -> L8
    L6:
        if (r5.hasNext() == false) goto L10;
        ((Callback) r5.next()).itemsUpdatedAtIndexes(r4);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private final void zzx() {
        Set r3 = this.zzn;
        monitor-enter(r3);
        Iterator r4 = this.zzn.iterator();     // Catch: Throwable -> L8
    L6:
        if (r4.hasNext() == false) goto L10;
        ((Callback) r4.next()).mediaQueueWillChange();     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private final void zzy() {
        zzq();
        this.zzj.postDelayed(this.zzk, 500);
    }

    @NonNull
    public PendingResult<RemoteMediaClient.MediaChannelResult> fetchMoreItemsRelativeToIndex(int r5, int r6, int r7) {
        Preconditions.checkMainThread("Must be called from the main thread.");
        if (this.zza == 0) goto L5;
        int r8 = itemIdAtIndex(r5);
        if (r8 != 0) goto L11;
        return RemoteMediaClient.zzf(2001, "index out of bound");
    L11:
        return this.zzh.zzh(r8, r6, r7);
    L5:
        return RemoteMediaClient.zzf(2100, "No active media session");
    }

    @Nullable
    public MediaQueueItem getItemAtIndex(int r3) {
        Preconditions.checkMainThread("Must be called from the main thread.");
        return getItemAtIndex(r3, true);
    }

    public int getItemCount() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        return this.zzb.size();
    }

    @NonNull
    public int[] getItemIds() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        return CastUtils.zzf(this.zzb);
    }

    public int indexOfItemWithId(int r3) {
        Preconditions.checkMainThread("Must be called from the main thread.");
        return this.zzc.get(r3, -1);
    }

    public int itemIdAtIndex(int r3) {
        Preconditions.checkMainThread("Must be called from the main thread.");
        if (r3 >= 0) goto L5;
        return 0;
    L5:
        if (r3 < this.zzb.size()) goto L7;
        return 0;
    L7:
        return ((Integer) this.zzb.get(r3)).intValue();
    }

    public void registerCallback(@NonNull Callback r3) {
        Preconditions.checkMainThread("Must be called from the main thread.");
        this.zzn.add(r3);
    }

    public void setCacheCapacity(int r7) {
        Preconditions.checkMainThread("Must be called from the main thread.");
        LruCache r3 = this.zzd;
        ArrayList r4 = new ArrayList();
        zzt(r7);
        int r5 = r3.size();
        Iterator r6 = r3.snapshot().entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L13;
        Map.Entry r8 = (Map.Entry) r6.next();
        if (r5 <= r7) goto L10;
        int r9 = this.zzc.get(((Integer) r8.getKey()).intValue(), -1);
        if (r9 == (-1)) goto L11;
        r4.add(Integer.valueOf(r9));
    L11:
        r5 = r5 - 1;
        goto L4
    L10:
        this.zzd.put((Integer) r8.getKey(), (MediaQueueItem) r8.getValue());
        goto L11
    L13:
        if (r4.isEmpty() == false) goto L15;
        return;
    L15:
        Collections.sort(r4);
        zzx();
        zzw(CastUtils.zzf(r4));
        zzu();
    }

    public void unregisterCallback(@NonNull Callback r3) {
        Preconditions.checkMainThread("Must be called from the main thread.");
        this.zzn.remove(r3);
    }

    public final void zzl() {
        zzx();
        this.zzb.clear();
        this.zzc.clear();
        this.zzd.evictAll();
        this.zze.clear();
        zzq();
        this.zzf.clear();
        zzr();
        zzs();
        zzv();
        zzu();
    }

    @VisibleForTesting
    final void zzm(RemoteMediaClient.MediaChannelResult r3) {
        Status r4 = r3.getStatus();
        int r5 = r4.getStatusCode();
        if (r5 == 0) goto L5;
        this.zzg.w(String.format("Error fetching queue item ids, statusCode=%s, statusMessage=%s", new Object[]{Integer.valueOf(r5), r4.getStatusMessage()}), new Object[0]);
    L5:
        this.zzm = null;
        if (this.zzf.isEmpty() == true) goto L9;
        zzy();
        return;
    }

    @VisibleForTesting
    final void zzn(RemoteMediaClient.MediaChannelResult r3) {
        Status r4 = r3.getStatus();
        int r5 = r4.getStatusCode();
        if (r5 == 0) goto L5;
        this.zzg.w(String.format("Error fetching queue items, statusCode=%s, statusMessage=%s", new Object[]{Integer.valueOf(r5), r4.getStatusMessage()}), new Object[0]);
    L5:
        this.zzl = null;
        if (this.zzf.isEmpty() == true) goto L9;
        zzy();
        return;
    }

    @VisibleForTesting
    public final void zzo() {
        Preconditions.checkMainThread("Must be called from the main thread.");
        if (this.zza != 0) goto L6;
        return;
    L6:
        if (this.zzm == null) goto L8;
        return;
    L8:
        zzr();
        zzs();
        PendingResult r3 = this.zzh.zzi();
        this.zzm = r3;
        r3.setResultCallback(new zzo(this));
    }

    @Nullable
    public MediaQueueItem getItemAtIndex(int r3, boolean r4) {
        Preconditions.checkMainThread("Must be called from the main thread.");
        if (r3 >= 0) goto L5;
        return null;
    L5:
        if (r3 >= this.zzb.size()) goto L20;
        Integer r5 = (Integer) this.zzb.get(r3);
        r5.intValue();
        MediaQueueItem r6 = (MediaQueueItem) this.zzd.get(r5);
        if (r6 != null) goto L16;
        if (r4 == false) goto L16;
        if (this.zzf.contains(r5) == true) goto L16;
    L13:
        if (this.zzf.size() < this.zzi) goto L15;
        this.zzf.removeFirst();
        goto L13
    L15:
        this.zzf.add(r5);
        zzy();
    L16:
        return r6;
    L20:
        return null;
    }
}
