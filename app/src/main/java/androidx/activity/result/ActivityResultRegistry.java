package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.MainThread;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 72\u00020\u0001:\u0003678B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J#\u0010\u0015\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u0002H\u0017H\u0007¢\u0006\u0002\u0010\u001aJ\"\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007J8\u0010\u001e\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u0002H\u0017\u0018\u00010\u0006H\u0002J\b\u0010 \u001a\u00020\nH\u0002JG\u0010!\u001a\u00020\u0012\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u00172\u0006\u0010\u0018\u001a\u00020\n2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H\u00170$2\u0006\u0010%\u001a\u0002H\"2\b\u0010&\u001a\u0004\u0018\u00010'H'¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u000fJB\u0010-\u001a\b\u0012\u0004\u0012\u0002H\"0.\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u00172\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H\u00170$2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H\u001700JJ\u0010-\u001a\b\u0012\u0004\u0012\u0002H\"0.\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u00172\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u00101\u001a\u0002022\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H\u00170$2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H\u001700J\u0010\u00103\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0015\u00104\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0001¢\u0006\u0002\b5R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry;", "", "()V", "keyToCallback", "", "", "Landroidx/activity/result/ActivityResultRegistry$CallbackAndContract;", "keyToLifecycleContainers", "Landroidx/activity/result/ActivityResultRegistry$LifecycleContainer;", "keyToRc", "", "launchedKeys", "", "parsedPendingResults", "pendingResults", "Landroid/os/Bundle;", "rcToKey", "bindRcKey", "", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "key", "dispatchResult", "", "O", "requestCode", "result", "(ILjava/lang/Object;)Z", "resultCode", "data", "Landroid/content/Intent;", "doDispatch", "callbackAndContract", "generateRandomNumber", "onLaunch", "I", "contract", "Landroidx/activity/result/contract/ActivityResultContract;", "input", "options", "Landroidx/core/app/ActivityOptionsCompat;", "(ILandroidx/activity/result/contract/ActivityResultContract;Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V", "onRestoreInstanceState", "savedInstanceState", "onSaveInstanceState", "outState", "register", "Landroidx/activity/result/ActivityResultLauncher;", "callback", "Landroidx/activity/result/ActivityResultCallback;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "registerKey", "unregister", "unregister$activity_release", "CallbackAndContract", "Companion", "LifecycleContainer", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public abstract class ActivityResultRegistry {

    @NotNull
    private static final Companion Companion = null;
    private static final int INITIAL_REQUEST_CODE_VALUE = 65536;

    @NotNull
    private static final String KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";

    @NotNull
    private static final String KEY_COMPONENT_ACTIVITY_PENDING_RESULTS = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";

    @NotNull
    private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";

    @NotNull
    private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_RCS = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";

    @NotNull
    private static final String LOG_TAG = "ActivityResultRegistry";

    @NotNull
    private final transient Map<String, CallbackAndContract<?>> keyToCallback;

    @NotNull
    private final Map<String, LifecycleContainer> keyToLifecycleContainers;

    @NotNull
    private final Map<String, Integer> keyToRc;

    @NotNull
    private final List<String> launchedKeys;

    @NotNull
    private final Map<String, Object> parsedPendingResults;

    @NotNull
    private final Bundle pendingResults;

    @NotNull
    private final Map<Integer, String> rcToKey;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0005\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry$CallbackAndContract;", "O", "", "callback", "Landroidx/activity/result/ActivityResultCallback;", "contract", "Landroidx/activity/result/contract/ActivityResultContract;", "(Landroidx/activity/result/ActivityResultCallback;Landroidx/activity/result/contract/ActivityResultContract;)V", "getCallback", "()Landroidx/activity/result/ActivityResultCallback;", "getContract", "()Landroidx/activity/result/contract/ActivityResultContract;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class CallbackAndContract<O> {

        @NotNull
        private final ActivityResultCallback<O> callback;

        @NotNull
        private final ActivityResultContract<?, O> contract;

        public CallbackAndContract(@NotNull ActivityResultCallback<O> r3, @NotNull ActivityResultContract<?, O> r4) {
            Intrinsics.h(r3, "callback");
            Intrinsics.h(r4, "contract");
            this.callback = r3;
            this.contract = r4;
        }

        @NotNull
        public final ActivityResultCallback<O> getCallback() {
            return this.callback;
        }

        @NotNull
        public final ActivityResultContract<?, O> getContract() {
            return this.contract;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry$Companion;", "", "()V", "INITIAL_REQUEST_CODE_VALUE", "", ActivityResultRegistry.KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS, "", "KEY_COMPONENT_ACTIVITY_PENDING_RESULTS", ActivityResultRegistry.KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS, ActivityResultRegistry.KEY_COMPONENT_ACTIVITY_REGISTERED_RCS, "LOG_TAG", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry$LifecycleContainer;", "", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/lifecycle/Lifecycle;)V", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "observers", "", "Landroidx/lifecycle/LifecycleEventObserver;", "addObserver", "", "observer", "clearObservers", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    private static final class LifecycleContainer {

        @NotNull
        private final Lifecycle lifecycle;

        @NotNull
        private final List<LifecycleEventObserver> observers;

        public LifecycleContainer(@NotNull Lifecycle r3) {
            Intrinsics.h(r3, "lifecycle");
            this.lifecycle = r3;
            this.observers = new ArrayList();
        }

        public final void addObserver(@NotNull LifecycleEventObserver r3) {
            Intrinsics.h(r3, "observer");
            this.lifecycle.addObserver(r3);
            this.observers.add(r3);
        }

        public final void clearObservers() {
            Iterator<T> r3 = this.observers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            LifecycleEventObserver r4 = (LifecycleEventObserver) r3.next();
            this.lifecycle.removeObserver(r4);
            goto L4
        L6:
            this.observers.clear();
        }

        @NotNull
        public final Lifecycle getLifecycle() {
            return this.lifecycle;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public ActivityResultRegistry() {
        this.rcToKey = new LinkedHashMap();
        this.keyToRc = new LinkedHashMap();
        this.keyToLifecycleContainers = new LinkedHashMap();
        this.launchedKeys = new ArrayList();
        this.keyToCallback = new LinkedHashMap();
        this.parsedPendingResults = new LinkedHashMap();
        this.pendingResults = new Bundle();
    }

    public static /* synthetic */ void a(ActivityResultRegistry r3, String r4, ActivityResultCallback r5, ActivityResultContract r6, LifecycleOwner r7, Lifecycle.Event r8) {
        register$lambda$1(r3, r4, r5, r6, r7, r8);
    }

    public static final /* synthetic */ Map access$getKeyToRc$p(ActivityResultRegistry r3) {
        return r3.keyToRc;
    }

    public static final /* synthetic */ List access$getLaunchedKeys$p(ActivityResultRegistry r3) {
        return r3.launchedKeys;
    }

    private final void bindRcKey(int r3, String r4) {
        Integer r5 = Integer.valueOf(r3);
        this.rcToKey.put(r5, r4);
        Integer r6 = Integer.valueOf(r3);
        this.keyToRc.put(r4, r6);
    }

    private final <O> void doDispatch(String r3, int r4, Intent r5, CallbackAndContract<O> r6) {
        if (r6 == null) goto L4;
        ActivityResultCallback<O> r7 = r6.getCallback();
    L5:
        if (r7 != null) goto L7;
    L10:
        this.parsedPendingResults.remove(r3);
        this.pendingResults.putParcelable(r3, new ActivityResult(r4, r5));
        return;
    L7:
        if (this.launchedKeys.contains(r3) == false) goto L10;
        r6.getCallback().onActivityResult(r6.getContract().parseResult(r4, r5));
        this.launchedKeys.remove(r3);
        return;
    L4:
        r7 = null;
        goto L5
    }

    private final int generateRandomNumber() {
        Iterator r3 = SequencesKt.o(AnonymousClass1.INSTANCE).iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        Number r4 = (Number) r3.next();
        int r5 = r4.intValue();
        if (this.rcToKey.containsKey(Integer.valueOf(r5)) == true) goto L4;
        return r4.intValue();
    L10:
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    private static final void register$lambda$1(ActivityResultRegistry r3, String r4, ActivityResultCallback r5, ActivityResultContract r6, LifecycleOwner r7, Lifecycle.Event r8) {
        Intrinsics.h(r7, "<anonymous parameter 0>");
        Intrinsics.h(r8, NotificationCompat.CATEGORY_EVENT);
        if (Lifecycle.Event.ON_START != r8) goto L12;
        r3.keyToCallback.put(r4, new CallbackAndContract(r5, r6));
        if (r3.parsedPendingResults.containsKey(r4) == false) goto L7;
        Object r9 = r3.parsedPendingResults.get(r4);
        r3.parsedPendingResults.remove(r4);
        r5.onActivityResult(r9);
    L7:
        ActivityResult r10 = (ActivityResult) BundleCompat.getParcelable(r3.pendingResults, r4, ActivityResult.class);
        if (r10 == null) goto L19;
        r3.pendingResults.remove(r4);
        r5.onActivityResult(r6.parseResult(r10.getResultCode(), r10.getData()));
        return;
    L19:
        return;
    L12:
        if (Lifecycle.Event.ON_STOP != r8) goto L16;
        r3.keyToCallback.remove(r4);
        return;
    L16:
        if (Lifecycle.Event.ON_DESTROY != r8) goto L20;
        r3.unregister$activity_release(r4);
        return;
    }

    private final void registerKey(String r3) {
        if (this.keyToRc.get(r3) == null) goto L5;
        return;
    L5:
        bindRcKey(generateRandomNumber(), r3);
    }

    @MainThread
    public final boolean dispatchResult(int r3, int r4, @Nullable Intent r5) {
        String r6 = this.rcToKey.get(Integer.valueOf(r3));
        if (r6 != null) goto L6;
        return false;
    L6:
        doDispatch(r6, r4, r5, this.keyToCallback.get(r6));
        return true;
    }

    @MainThread
    public abstract <I, O> void onLaunch(int r3, @NotNull ActivityResultContract<I, O> r4, I r5, @Nullable ActivityOptionsCompat r6);

    public final void onRestoreInstanceState(@Nullable Bundle r7) {
        if (r7 == null) goto L27;
        ArrayList<Integer> r3 = r7.getIntegerArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_RCS);
        ArrayList<String> r4 = r7.getStringArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS);
        if (r4 == null) goto L22;
        if (r3 == null) goto L28;
        ArrayList<String> r5 = r7.getStringArrayList(KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS);
        if (r5 == null) goto L11;
        this.launchedKeys.addAll(r5);
    L11:
        Bundle r8 = r7.getBundle(KEY_COMPONENT_ACTIVITY_PENDING_RESULTS);
        if (r8 == null) goto L14;
        this.pendingResults.putAll(r8);
    L14:
        int r9 = r4.size();
        int r6 = 0;
    L15:
        if (r6 >= r9) goto L29;
        String r10 = r4.get(r6);
        if (this.keyToRc.containsKey(r10) == false) goto L21;
        Integer r11 = this.keyToRc.remove(r10);
        if (this.pendingResults.containsKey(r10) == true) goto L21;
        TypeIntrinsics.d(this.rcToKey).remove(r11);
    L21:
        Integer r12 = r3.get(r6);
        Intrinsics.g(r12, "rcs[i]");
        int r13 = r12.intValue();
        String r14 = r4.get(r6);
        Intrinsics.g(r14, "keys[i]");
        bindRcKey(r13, r14);
        r6 = r6 + 1;
        goto L15
    L29:
        return;
    L28:
        return;
    L22:
        return;
    }

    public final void onSaveInstanceState(@NotNull Bundle r3) {
        Intrinsics.h(r3, "outState");
        r3.putIntegerArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_RCS, new ArrayList(this.keyToRc.values()));
        r3.putStringArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS, new ArrayList(this.keyToRc.keySet()));
        r3.putStringArrayList(KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS, new ArrayList(this.launchedKeys));
        r3.putBundle(KEY_COMPONENT_ACTIVITY_PENDING_RESULTS, new Bundle(this.pendingResults));
    }

    @NotNull
    public final <I, O> ActivityResultLauncher<I> register(@NotNull final String r4, @NotNull LifecycleOwner r5, @NotNull final ActivityResultContract<I, O> r6, @NotNull final ActivityResultCallback<O> r7) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "lifecycleOwner");
        Intrinsics.h(r6, "contract");
        Intrinsics.h(r7, "callback");
        Lifecycle r3 = r5.getLifecycle();
        if (r3.getCurrentState().isAtLeast(Lifecycle.State.STARTED) == true) goto L10;
        registerKey(r4);
        LifecycleContainer r8 = this.keyToLifecycleContainers.get(r4);
        if (r8 != null) goto L7;
        r8 = new LifecycleContainer(r3);
    L7:
        r8.addObserver(new c(this, r4, r7, r6));
        this.keyToLifecycleContainers.put(r4, r8);
        return new AnonymousClass2(this, r4, r6);
    L10:
        throw new IllegalStateException(("LifecycleOwner " + r5 + " is attempting to register while current state is " + r3.getCurrentState() + ". LifecycleOwners must call register before they are STARTED.").toString());
    }

    @MainThread
    public final void unregister$activity_release(@NotNull String r6) {
        Intrinsics.h(r6, "key");
        if (this.launchedKeys.contains(r6) == true) goto L7;
        Integer r3 = this.keyToRc.remove(r6);
        if (r3 == null) goto L7;
        this.rcToKey.remove(r3);
    L7:
        this.keyToCallback.remove(r6);
        if (this.parsedPendingResults.containsKey(r6) == false) goto L11;
        Log.w(LOG_TAG, "Dropping pending result for request " + r6 + ": " + this.parsedPendingResults.get(r6));
        this.parsedPendingResults.remove(r6);
    L11:
        if (this.pendingResults.containsKey(r6) == false) goto L13;
        Log.w(LOG_TAG, "Dropping pending result for request " + r6 + ": " + ((ActivityResult) BundleCompat.getParcelable(this.pendingResults, r6, ActivityResult.class)));
        this.pendingResults.remove(r6);
    L13:
        LifecycleContainer r4 = this.keyToLifecycleContainers.get(r6);
        if (r4 == null) goto L17;
        r4.clearObservers();
        this.keyToLifecycleContainers.remove(r6);
        return;
    }

    @MainThread
    public final <O> boolean dispatchResult(int r3, O r4) {
        String r5 = this.rcToKey.get(Integer.valueOf(r3));
        if (r5 != null) goto L6;
        return false;
    L6:
        CallbackAndContract<?> r6 = this.keyToCallback.get(r5);
        if (r6 == null) goto L9;
        ActivityResultCallback<?> r7 = r6.getCallback();
    L10:
        if (r7 != null) goto L12;
        this.pendingResults.remove(r5);
        this.parsedPendingResults.put(r5, r4);
        return true;
    L12:
        ActivityResultCallback<?> r8 = r6.getCallback();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (this.launchedKeys.remove(r5) == false) goto L18;
        r8.onActivityResult(r4);
        return true;
    L18:
        return true;
    L9:
        r7 = null;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final <I, O> ActivityResultLauncher<I> register(@NotNull final String r3, @NotNull final ActivityResultContract<I, O> r4, @NotNull ActivityResultCallback<O> r5) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "contract");
        Intrinsics.h(r5, "callback");
        registerKey(r3);
        this.keyToCallback.put(r3, new CallbackAndContract(r5, r4));
        if (this.parsedPendingResults.containsKey(r3) == false) goto L5;
        Object r6 = this.parsedPendingResults.get(r3);
        this.parsedPendingResults.remove(r3);
        r5.onActivityResult(r6);
    L5:
        ActivityResult r7 = (ActivityResult) BundleCompat.getParcelable(this.pendingResults, r3, ActivityResult.class);
        if (r7 == null) goto L9;
        this.pendingResults.remove(r3);
        r5.onActivityResult(r4.parseResult(r7.getResultCode(), r7.getData()));
    L9:
        return new AnonymousClass3(this, r3, r4);
    }
}
