package com.unity3d.services.core.device;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.misc.Utilities;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u0006\u0010\u000f\u001a\u00020\u000bJ\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/unity3d/services/core/device/Storage;", "Lcom/unity3d/services/core/misc/JsonStorage;", "_targetFileName", "", "type", "Lcom/unity3d/services/core/device/StorageManager$StorageType;", "<init>", "(Ljava/lang/String;Lcom/unity3d/services/core/device/StorageManager$StorageType;)V", "getType", "()Lcom/unity3d/services/core/device/StorageManager$StorageType;", "readStorage", "", "initStorage", "writeStorage", "clearStorage", "storageFileExists", "sendEvent", "", "eventType", "Lcom/unity3d/services/core/device/StorageEvent;", "value", "", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class Storage extends JsonStorage {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final MutableStateFlow<List<Function1<StorageEventInfo, Unit>>> onStorageEventCallbacks = null;

    @NotNull
    private final String _targetFileName;

    @NotNull
    private final StorageManager.StorageType type;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007J\u001a\u0010\f\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R&\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/unity3d/services/core/device/Storage$Companion;", "", "<init>", "()V", "onStorageEventCallbacks", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lkotlin/Function1;", "Lcom/unity3d/services/core/device/StorageEventInfo;", "", "addStorageEventCallback", "callback", "removeStorageEventCallback", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final void addStorageEventCallback(@NotNull Function1<? super StorageEventInfo, Unit> r4) {
            Intrinsics.h(r4, "callback");
            MutableStateFlow r3 = Storage.access$getOnStorageEventCallbacks$cp();
        L3:
            Object r5 = r3.getValue();
            if (r3.a(r5, CollectionsKt.N0((List) r5, r4)) == false) goto L3;
        }

        public final void removeStorageEventCallback(@NotNull Function1<? super StorageEventInfo, Unit> r4) {
            Intrinsics.h(r4, "callback");
            MutableStateFlow r3 = Storage.access$getOnStorageEventCallbacks$cp();
        L3:
            Object r5 = r3.getValue();
            if (r3.a(r5, CollectionsKt.J0((List) r5, r4)) == false) goto L3;
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        onStorageEventCallbacks = StateFlowKt.a(CollectionsKt.n());
    }

    public Storage(@NotNull String r3, @NotNull StorageManager.StorageType r4) {
        Intrinsics.h(r3, "_targetFileName");
        Intrinsics.h(r4, "type");
        this._targetFileName = r3;
        this.type = r4;
    }

    public static final /* synthetic */ MutableStateFlow access$getOnStorageEventCallbacks$cp() {
        return onStorageEventCallbacks;
    }

    public synchronized boolean clearStorage() {
        monitor-enter(this);
        clearData();     // Catch: Throwable -> L6
        boolean r3 = new File(this._targetFileName).delete();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final StorageManager.StorageType getType() {
        return this.type;
    }

    public final synchronized boolean initStorage() {
        monitor-enter(this);
        readStorage();     // Catch: Throwable -> L7
        super.initData();     // Catch: Throwable -> L7
        monitor-exit(this);
        return true;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized boolean readStorage() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        boolean r3 = false;
        byte[] r4 = Utilities.readFileBytes(new File(this._targetFileName));     // Catch: Throwable -> L11 Exception -> L13 FileNotFoundException -> L15
        if (r4 != null) goto L9;
        monitor-exit(this);
        return false;
    L9:
        setData(new JSONObject(new String(r4, Charsets.f90872b)));     // Catch: Throwable -> L11 Exception -> L13 FileNotFoundException -> L15
        r3 = true;
    L19:
        monitor-exit(this);
        return r3;
    L15:
        e = move-exception;
        DeviceLog.debug("Storage JSON file not found in local cache:", new Object[]{e});     // Catch: Throwable -> L11
    L13:
        e = move-exception;
        DeviceLog.debug("Failed to read storage JSON file:", new Object[]{e});     // Catch: Throwable -> L11
        goto L19
    }

    public final synchronized void sendEvent(@Nullable StorageEvent r4, @Nullable Object r5) {
        monitor-enter(this);
        List r3 = (List) onStorageEventCallbacks.getValue();     // Catch: Throwable -> L10
        if (r3.isEmpty() == true) goto L14;
        Intrinsics.e(r4);     // Catch: Throwable -> L10
        StorageEventInfo r6 = new StorageEventInfo(r4, this.type, r5);     // Catch: Throwable -> L10
        Iterator r7 = r3.iterator();     // Catch: Throwable -> L10
    L7:
        if (r7.hasNext() == false) goto L12;
        ((Function1) r7.next()).invoke(r6);     // Catch: Throwable -> L10
        goto L7
    L12:
        monitor-exit(this);
        return;
    L14:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean storageFileExists() {
        monitor-enter(this);
        boolean r3 = new File(this._targetFileName).exists();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean writeStorage() {
        monitor-enter(this);
        File r3 = new File(this._targetFileName);     // Catch: Throwable -> L8
        if (getData() == null) goto L10;
        boolean r4 = Utilities.writeFile(r3, getData().toString());     // Catch: Throwable -> L8
        monitor-exit(this);
        return r4;
    L10:
        monitor-exit(this);
        return false;
    L8:
        th = move-exception;
        throw th;
    }
}
