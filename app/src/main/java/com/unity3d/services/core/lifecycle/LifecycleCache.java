package com.unity3d.services.core.lifecycle;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.unity3d.services.core.misc.Utilities;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@TargetApi(14)
public class LifecycleCache implements Application.ActivityLifecycleCallbacks, LifecycleEventObserver {
    private boolean _appActive;
    private final Set<IAppActiveListener> _appActiveListeners;
    private final Set<IAppEventListener> _appStateListeners;
    private LifecycleEvent _currentState;
    private boolean _lifecycleAppActive;
    private boolean _newLifecycle;
    private int _numStarted;

    /* JADX INFO: renamed from: com.unity3d.services.core.lifecycle.LifecycleCache$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$androidx$lifecycle$Lifecycle$Event = null;

        static {
            int[] r3 = new int[Lifecycle.Event.values().length];
            $SwitchMap$androidx$lifecycle$Lifecycle$Event = r3;
            r3[Lifecycle.Event.ON_STOP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$androidx$lifecycle$Lifecycle$Event[Lifecycle.Event.ON_START.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    LifecycleCache() {
        this._currentState = LifecycleEvent.RESUMED;
        this._appActive = true;
        this._lifecycleAppActive = true;
        this._numStarted = 0;
        this._newLifecycle = false;
        this._appActiveListeners = new HashSet();
        this._appStateListeners = new HashSet();
        startProcessLifecycleObserving();
    }

    static /* synthetic */ void access$000(LifecycleCache r3) {
        r3.registerLifecycleObserver();
    }

    private void registerLifecycleObserver() {
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
    }

    private void startProcessLifecycleObserving() {
        Utilities.runOnUiThread(new AnonymousClass1(this));
    }

    public synchronized void addActiveListener(IAppActiveListener r3) {
        monitor-enter(this);
        this._appActiveListeners.add(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void addStateListener(IAppEventListener r3) {
        monitor-enter(this);
        this._appStateListeners.add(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public LifecycleEvent getCurrentState() {
        return this._currentState;
    }

    public boolean isAppActive() {
        if (this._newLifecycle == false) goto L7;
        return this._lifecycleAppActive;
    L7:
        return this._appActive;
    }

    public void notifyActiveListeners() {
        monitor-enter(this);
        HashSet r3 = new HashSet(this._appActiveListeners);     // Catch: Throwable -> L10
        boolean r4 = this._appActive;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        Iterator r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        ((IAppActiveListener) r5.next()).onAppStateChanged(r4);
        goto L7
    L9:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void notifyStateListeners(LifecycleEvent r3) {
        monitor-enter(this);
        HashSet r4 = new HashSet(this._appStateListeners);     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        Iterator r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        ((IAppEventListener) r5.next()).onLifecycleEvent(r3);
        goto L7
    L9:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r3, Bundle r4) {
        this._currentState = LifecycleEvent.CREATED;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r3) {
        this._currentState = LifecycleEvent.DESTROYED;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r3) {
        LifecycleEvent r4 = LifecycleEvent.PAUSED;
        this._currentState = r4;
        notifyStateListeners(r4);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r3) {
        LifecycleEvent r4 = LifecycleEvent.RESUMED;
        this._currentState = r4;
        notifyStateListeners(r4);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r3, Bundle r4) {
        this._currentState = LifecycleEvent.SAVE_INSTANCE_STATE;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r3) {
        this._currentState = LifecycleEvent.STARTED;
        if (this._numStarted != 0) goto L7;
        this._appActive = true;
        if (this._newLifecycle == true) goto L7;
        notifyActiveListeners();
    L7:
        this._numStarted++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r3) {
        this._currentState = LifecycleEvent.STOPPED;
        int r4 = this._numStarted - 1;
        this._numStarted = r4;
        if (r4 > 0) goto L8;
        this._numStarted = 0;
        this._appActive = false;
        if (this._newLifecycle == true) goto L9;
        notifyActiveListeners();
        return;
    L9:
        return;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull LifecycleOwner r3, @NonNull Lifecycle.Event r4) {
        int r5 = AnonymousClass2.$SwitchMap$androidx$lifecycle$Lifecycle$Event[r4.ordinal()];
        if (r5 != 1) goto L5;
        this._lifecycleAppActive = false;
        if (this._newLifecycle == false) goto L16;
        notifyActiveListeners();
        return;
    L16:
        return;
    L5:
        if (r5 != 2) goto L17;
        this._lifecycleAppActive = true;
        if (this._newLifecycle == false) goto L15;
        notifyActiveListeners();
        return;
    L15:
        return;
    }

    public synchronized void removeActiveListener(IAppActiveListener r3) {
        monitor-enter(this);
        this._appActiveListeners.remove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void removeStateListener(IAppEventListener r3) {
        monitor-enter(this);
        this._appStateListeners.remove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
