package com.unity3d.services.core.configuration;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class InitializationNotificationCenter implements IInitializationNotificationCenter {
    private static InitializationNotificationCenter instance;
    private HashMap<Integer, IInitializationListener> _sdkListeners;

    static {
    }

    public InitializationNotificationCenter() {
        this._sdkListeners = new HashMap();
    }

    public static InitializationNotificationCenter getInstance() {
        if (instance != null) goto L6;
        instance = new InitializationNotificationCenter();
    L6:
        return instance;
    }

    @Override // com.unity3d.services.core.configuration.IInitializationNotificationCenter
    public void addListener(IInitializationListener r5) {
        HashMap<Integer, IInitializationListener> r3 = this._sdkListeners;
        monitor-enter(r3);
        if (r5 != null) goto L12;
    L8:
        monitor-exit(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    L12:
        this._sdkListeners.put(new Integer(r5.hashCode()), r5);     // Catch: Throwable -> L6
        goto L8
    }

    @Override // com.unity3d.services.core.configuration.IInitializationNotificationCenter
    public void removeListener(IInitializationListener r3) {
        HashMap<Integer, IInitializationListener> r4 = this._sdkListeners;
        monitor-enter(r4);
        if (r3 != null) goto L12;
    L8:
        monitor-exit(r4);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    L12:
        removeListener(new Integer(r3.hashCode()));     // Catch: Throwable -> L6
        goto L8
    }

    @Override // com.unity3d.services.core.configuration.IInitializationNotificationCenter
    public void triggerOnSdkInitializationFailed(String r10, ErrorState r11, int r12) {
        HashMap<Integer, IInitializationListener> r3 = this._sdkListeners;
        monitor-enter(r3);
        final String r6 = "SDK Failed to Initialize due to " + r10;     // Catch: Throwable -> L14
        DeviceLog.error(r6);     // Catch: Throwable -> L14
        ArrayList r13 = new ArrayList();     // Catch: Throwable -> L14
        Iterator<Map.Entry<Integer, IInitializationListener>> r4 = this._sdkListeners.entrySet().iterator();     // Catch: Throwable -> L14
    L6:
        if (r4.hasNext() == false) goto L18;
        final Map.Entry<Integer, IInitializationListener> r5 = r4.next();     // Catch: Throwable -> L14
        if (r5.getValue() == null) goto L16;
        final ErrorState r7 = r11;
        final int r8 = r12;
        Utilities.runOnUiThread(new AnonymousClass2(this, r5, r6, r7, r8));     // Catch: Throwable -> L12
    L17:
        r11 = r7;
        r12 = r8;
        goto L6
    L16:
        r7 = r11;
        r8 = r12;
        r13.add(r5.getKey());     // Catch: Throwable -> L12
        goto L17
    L18:
        Iterator r14 = r13.iterator();     // Catch: Throwable -> L12
    L20:
        if (r14.hasNext() == false) goto L22;
        this._sdkListeners.remove((Integer) r14.next());     // Catch: Throwable -> L12
        goto L20
    L22:
        monitor-exit(r3);     // Catch: Throwable -> L12
        return;
    L12:
        th = th;
    L13:
        Throwable r15 = th;
        monitor-exit(r3);     // Catch: Throwable -> L12
        throw r15;
    L14:
        th = th;
        goto L13
    }

    @Override // com.unity3d.services.core.configuration.IInitializationNotificationCenter
    public void triggerOnSdkInitialized() {
        HashMap<Integer, IInitializationListener> r3 = this._sdkListeners;
        monitor-enter(r3);
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L10
        Iterator<Map.Entry<Integer, IInitializationListener>> r5 = this._sdkListeners.entrySet().iterator();     // Catch: Throwable -> L10
    L6:
        if (r5.hasNext() == false) goto L13;
        final Map.Entry<Integer, IInitializationListener> r6 = r5.next();     // Catch: Throwable -> L10
        if (r6.getValue() != null) goto L9;
        r4.add(r6.getKey());     // Catch: Throwable -> L10
        goto L6
    L9:
        Utilities.runOnUiThread(new AnonymousClass1(this, r6));     // Catch: Throwable -> L10
        goto L6
    L13:
        Iterator r7 = r4.iterator();     // Catch: Throwable -> L10
    L15:
        if (r7.hasNext() == false) goto L17;
        Integer r8 = (Integer) r7.next();     // Catch: Throwable -> L10
        this._sdkListeners.remove(r8);     // Catch: Throwable -> L10
        goto L15
    L17:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void removeListener(Integer r3) {
        this._sdkListeners.remove(r3);
    }
}
