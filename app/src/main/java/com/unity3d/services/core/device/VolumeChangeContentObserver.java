package com.unity3d.services.core.device;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.unity3d.services.core.properties.ClientProperties;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/unity3d/services/core/device/VolumeChangeContentObserver;", "Lcom/unity3d/services/core/device/VolumeChange;", "<init>", "()V", "contentObserver", "Landroid/database/ContentObserver;", "listeners", "", "Lcom/unity3d/services/core/device/VolumeChangeListener;", "startObserving", "", "stopObserving", "registerListener", "volumeChangeListener", "unregisterListener", "clearAllListeners", "triggerListeners", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VolumeChangeContentObserver implements VolumeChange {

    @Nullable
    private ContentObserver contentObserver;

    @NotNull
    private List<VolumeChangeListener> listeners;

    public VolumeChangeContentObserver() {
        this.listeners = new ArrayList();
    }

    public static final /* synthetic */ void access$triggerListeners(VolumeChangeContentObserver r3) {
        r3.triggerListeners();
    }

    private final synchronized void triggerListeners() {
        monitor-enter(this);
        Iterator<VolumeChangeListener> r3 = this.listeners.iterator();     // Catch: Throwable -> L8
    L5:
        if (r3.hasNext() == false) goto L10;
        VolumeChangeListener r4 = r3.next();     // Catch: Throwable -> L8
        r4.onVolumeChanged(Device.getStreamVolume(r4.getStreamType()));     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.unity3d.services.core.device.VolumeChange
    public synchronized void clearAllListeners() {
        monitor-enter(this);
        this.listeners.clear();     // Catch: Throwable -> L6
        stopObserving();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.unity3d.services.core.device.VolumeChange
    public synchronized void registerListener(@NotNull VolumeChangeListener r3) {
        monitor-enter(this);
        Intrinsics.h(r3, "volumeChangeListener");     // Catch: Throwable -> L7
        if (this.listeners.contains(r3) == true) goto L9;
        startObserving();     // Catch: Throwable -> L7
        this.listeners.add(r3);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.unity3d.services.core.device.VolumeChange
    public synchronized void startObserving() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.contentObserver == null) goto L7;
        monitor-exit(this);
        return;
    L7:
        final Handler r3 = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L13
        this.contentObserver = new AnonymousClass1(this, r3);     // Catch: Throwable -> L13
        Context r4 = ClientProperties.getApplicationContext();     // Catch: Throwable -> L13
        if (r4 == null) goto L15;
        ContentResolver r5 = r4.getContentResolver();     // Catch: Throwable -> L13
        if (r5 == null) goto L15;
        Uri r6 = Settings.System.CONTENT_URI;     // Catch: Throwable -> L13
        ContentObserver r7 = this.contentObserver;     // Catch: Throwable -> L13
        Intrinsics.f(r7, "null cannot be cast to non-null type android.database.ContentObserver");     // Catch: Throwable -> L13
        r5.registerContentObserver(r6, true, r7);     // Catch: Throwable -> L13
    L15:
        monitor-exit(this);
    }

    @Override // com.unity3d.services.core.device.VolumeChange
    public synchronized void stopObserving() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.contentObserver != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        Context r3 = ClientProperties.getApplicationContext();     // Catch: Throwable -> L12
        if (r3 == null) goto L14;
        ContentResolver r4 = r3.getContentResolver();     // Catch: Throwable -> L12
        if (r4 == null) goto L14;
        ContentObserver r5 = this.contentObserver;     // Catch: Throwable -> L12
        Intrinsics.e(r5);     // Catch: Throwable -> L12
        r4.unregisterContentObserver(r5);     // Catch: Throwable -> L12
    L14:
        this.contentObserver = null;     // Catch: Throwable -> L12
        monitor-exit(this);
    }

    @Override // com.unity3d.services.core.device.VolumeChange
    public synchronized void unregisterListener(@NotNull VolumeChangeListener r3) {
        monitor-enter(this);
        Intrinsics.h(r3, "volumeChangeListener");     // Catch: Throwable -> L7
        this.listeners.remove(r3);     // Catch: Throwable -> L7
        if (this.listeners.isEmpty() == false) goto L9;
        stopObserving();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
