package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.BackEventCompat;
import androidx.annotation.CallSuper;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.R;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rareprob.adsengine.ListAdTypeShortCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000 92\u00020\u0001:\u00049:;<B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0000¢\u0006\u0002\b\u0012J#\u0010\u0013\u001a\u00020\u00102\u0011\u0010\u0014\u001a\r\u0012\t\u0012\u00070\f¢\u0006\u0002\b\u00160\u00152\u0006\u0010\u0017\u001a\u00020\bH&J \u0010\u0018\u001a\u00020\u00102\u0011\u0010\u0014\u001a\r\u0012\t\u0012\u00070\f¢\u0006\u0002\b\u00160\u0015H\u0010¢\u0006\u0002\b\u0019J\u0006\u0010\u001a\u001a\u00020\u0010J \u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0016\u0010\"\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!J\u000e\u0010#\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!J\u000e\u0010$\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!J\u000e\u0010%\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!J\u0006\u0010&\u001a\u00020\u0010J\u0012\u0010'\u001a\u0004\u0018\u00010\f2\u0006\u0010(\u001a\u00020)H\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010\f2\u0006\u0010(\u001a\u00020)H\u0002J\u0006\u0010+\u001a\u00020\u0010J\u0006\u0010,\u001a\u00020\u0010J\u0010\u0010-\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!J\u0016\u0010.\u001a\u00020\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0016\u00100\u001a\u00020\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0006\u00101\u001a\u00020\bJ\u0006\u00102\u001a\u00020\u0010J\u000e\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u000205J\u001b\u00106\u001a\u00020\u00102\u0011\u0010\u0014\u001a\r\u0012\t\u0012\u00070\f¢\u0006\u0002\b\u00160\u0015H\u0002J\b\u00107\u001a\u00020\u0010H\u0002J\u000e\u00108\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Landroidx/fragment/app/SpecialEffectsController;", "", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "getContainer", "()Landroid/view/ViewGroup;", "isContainerPostponed", "", "operationDirectionIsPop", "pendingOperations", "", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "runningNonSeekableTransition", "runningOperations", "applyContainerChangesToOperation", "", "operation", "applyContainerChangesToOperation$fragment_release", "collectEffects", "operations", "", "Lkotlin/jvm/JvmSuppressWildcards;", "isPop", "commitEffects", "commitEffects$fragment_release", "completeBack", "enqueue", "finalState", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "lifecycleImpact", "Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "fragmentStateManager", "Landroidx/fragment/app/FragmentStateManager;", "enqueueAdd", "enqueueHide", "enqueueRemove", "enqueueShow", "executePendingOperations", "findPendingOperation", "fragment", "Landroidx/fragment/app/Fragment;", "findRunningOperation", "forceCompleteAllOperations", "forcePostponedExecutePendingOperations", "getAwaitingCompletionLifecycleImpact", "isOperationSeekable", "newPendingOperations", "isOperationTransitioning", "isPendingExecute", "markPostponedState", "processProgress", "backEvent", "Landroidx/activity/BackEventCompat;", "processStart", "updateFinalState", "updateOperationDirection", "Companion", "Effect", "FragmentStateManagerOperation", "Operation", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public abstract class SpecialEffectsController {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final ViewGroup container;
    private boolean isContainerPostponed;
    private boolean operationDirectionIsPop;

    @NotNull
    private final List<Operation> pendingOperations;
    private boolean runningNonSeekableTransition;

    @NotNull
    private final List<Operation> runningOperations;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Companion;", "", "()V", "getOrCreateController", "Landroidx/fragment/app/SpecialEffectsController;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "factory", "Landroidx/fragment/app/SpecialEffectsControllerFactory;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @JvmStatic
        @NotNull
        public final SpecialEffectsController getOrCreateController(@NotNull ViewGroup r3, @NotNull FragmentManager r4) {
            Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
            Intrinsics.h(r4, "fragmentManager");
            SpecialEffectsControllerFactory r5 = r4.getSpecialEffectsControllerFactory();
            Intrinsics.g(r5, "fragmentManager.specialEffectsControllerFactory");
            return getOrCreateController(r3, r5);
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final SpecialEffectsController getOrCreateController(@NotNull ViewGroup r3, @NotNull SpecialEffectsControllerFactory r4) {
            Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
            Intrinsics.h(r4, "factory");
            Object r5 = r3.getTag(R.id.special_effects_controller_view_tag);
            if ((r5 instanceof SpecialEffectsController) == true) goto L5;
            SpecialEffectsController r6 = r4.createController(r3);
            Intrinsics.g(r6, "factory.createController(container)");
            r3.setTag(R.id.special_effects_controller_view_tag, r6);
            return r6;
        L5:
            return (SpecialEffectsController) r5;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Effect;", "", "()V", "isCancelled", "", "isSeekingSupported", "()Z", "isStarted", "cancel", "", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onCancel", "onCommit", "onProgress", "backEvent", "Landroidx/activity/BackEventCompat;", "onStart", "performStart", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class Effect {
        private boolean isCancelled;
        private final boolean isSeekingSupported;
        private boolean isStarted;

        public Effect() {
        }

        public final void cancel(@NotNull ViewGroup r3) {
            Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
            if (this.isCancelled == true) goto L5;
            onCancel(r3);
        L5:
            this.isCancelled = true;
        }

        public boolean isSeekingSupported() {
            return this.isSeekingSupported;
        }

        public void onCancel(@NotNull ViewGroup r3) {
            Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
        }

        public void onCommit(@NotNull ViewGroup r3) {
            Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
        }

        public void onProgress(@NotNull BackEventCompat r3, @NotNull ViewGroup r4) {
            Intrinsics.h(r3, "backEvent");
            Intrinsics.h(r4, TtmlNode.RUBY_CONTAINER);
        }

        public void onStart(@NotNull ViewGroup r3) {
            Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
        }

        public final void performStart(@NotNull ViewGroup r3) {
            Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
            if (this.isStarted == true) goto L5;
            onStart(r3);
        L5:
            this.isStarted = true;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\r\u0010\t\u001a\u00020\nH\u0010¢\u0006\u0002\b\u000bJ\b\u0010\f\u001a\u00020\nH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation;", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "finalState", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "lifecycleImpact", "Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "fragmentStateManager", "Landroidx/fragment/app/FragmentStateManager;", "(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;Landroidx/fragment/app/FragmentStateManager;)V", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "", "complete$fragment_release", "onStart", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class FragmentStateManagerOperation extends Operation {

        @NotNull
        private final FragmentStateManager fragmentStateManager;

        public FragmentStateManagerOperation(@NotNull Operation.State r3, @NotNull Operation.LifecycleImpact r4, @NotNull FragmentStateManager r5) {
            Intrinsics.h(r3, "finalState");
            Intrinsics.h(r4, "lifecycleImpact");
            Intrinsics.h(r5, "fragmentStateManager");
            Fragment r6 = r5.getFragment();
            Intrinsics.g(r6, "fragmentStateManager.fragment");
            super(r3, r4, r6);
            this.fragmentStateManager = r5;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void complete$fragment_release() {
            super.complete$fragment_release();
            getFragment().mTransitioning = false;
            this.fragmentStateManager.moveToExpectedState();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void onStart() {
            if (isStarted() == true) goto L30;
            super.onStart();
            if (getLifecycleImpact() != Operation.LifecycleImpact.ADDING) goto L23;
            Fragment r3 = this.fragmentStateManager.getFragment();
            Intrinsics.g(r3, "fragmentStateManager.fragment");
            View r4 = r3.mView.findFocus();
            if (r4 == null) goto L12;
            r3.setFocusedView(r4);
            if (FragmentManager.isLoggingEnabled(2) == false) goto L12;
            Log.v(FragmentManager.TAG, "requestFocus: Saved focused view " + r4 + " for Fragment " + r3);
        L12:
            View r5 = getFragment().requireView();
            Intrinsics.g(r5, "this.fragment.requireView()");
            if (r5.getParent() != null) goto L16;
            this.fragmentStateManager.addViewToContainer();
            r5.setAlpha(0.0f);
        L16:
            if (r5.getAlpha() == 0.0f) goto L18;
        L20:
            r5.setAlpha(r3.getPostOnViewCreatedAlpha());
            return;
        L18:
            if (r5.getVisibility() != 0) goto L20;
            r5.setVisibility(4);
            goto L20
        L23:
            if (getLifecycleImpact() != Operation.LifecycleImpact.REMOVING) goto L29;
            Fragment r6 = this.fragmentStateManager.getFragment();
            Intrinsics.g(r6, "fragmentStateManager.fragment");
            View r7 = r6.requireView();
            Intrinsics.g(r7, "fragment.requireView()");
            if (FragmentManager.isLoggingEnabled(2) == false) goto L27;
            Log.v(FragmentManager.TAG, "Clearing focus " + r7.findFocus() + " on view " + r7 + " for Fragment " + r6);
        L27:
            r7.clearFocus();
            return;
        L29:
            return;
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001:\u000267B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\rJ\u000e\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020\u000bJ\u000e\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020.J\r\u0010/\u001a\u00020(H\u0011¢\u0006\u0002\b0J\u000e\u00101\u001a\u00020(2\u0006\u0010+\u001a\u00020\u000bJ\u0016\u00102\u001a\u00020(2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005J\b\u00103\u001a\u00020(H\u0017J\b\u00104\u001a\u000205H\u0016R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u001e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR$\u0010 \u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u001cR\u001e\u0010\"\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00068"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation;", "", "finalState", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "lifecycleImpact", "Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "fragment", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;Landroidx/fragment/app/Fragment;)V", "_effects", "", "Landroidx/fragment/app/SpecialEffectsController$Effect;", "completionListeners", "Ljava/lang/Runnable;", "effects", "", "getEffects$fragment_release", "()Ljava/util/List;", "getFinalState", "()Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "setFinalState", "(Landroidx/fragment/app/SpecialEffectsController$Operation$State;)V", "getFragment", "()Landroidx/fragment/app/Fragment;", "isAwaitingContainerChanges", "", "()Z", "setAwaitingContainerChanges", "(Z)V", "<set-?>", "isCanceled", "isComplete", "isSeeking", "setSeeking$fragment_release", "isStarted", "getLifecycleImpact", "()Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "setLifecycleImpact", "(Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;)V", "addCompletionListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addEffect", "effect", "cancel", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "complete$fragment_release", "completeEffect", "mergeWith", "onStart", InAppPurchaseConstants.METHOD_TO_STRING, "", "LifecycleImpact", "State", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static class Operation {

        @NotNull
        private final List<Effect> _effects;

        @NotNull
        private final List<Runnable> completionListeners;

        @NotNull
        private final List<Effect> effects;

        @NotNull
        private State finalState;

        @NotNull
        private final Fragment fragment;
        private boolean isAwaitingContainerChanges;
        private boolean isCanceled;
        private boolean isComplete;
        private boolean isSeeking;
        private boolean isStarted;

        @NotNull
        private LifecycleImpact lifecycleImpact;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "", "(Ljava/lang/String;I)V", ListAdTypeShortCode.NONE, "ADDING", "REMOVING", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final enum LifecycleImpact extends Enum<LifecycleImpact> {
            private static final /* synthetic */ LifecycleImpact[] $VALUES = null;
            public static final LifecycleImpact ADDING = null;
            public static final LifecycleImpact NONE = null;
            public static final LifecycleImpact REMOVING = null;

            private static final /* synthetic */ LifecycleImpact[] $values() {
                return new LifecycleImpact[]{NONE, ADDING, REMOVING};
            }

            static {
                NONE = new LifecycleImpact(ListAdTypeShortCode.NONE, 0);
                ADDING = new LifecycleImpact("ADDING", 1);
                REMOVING = new LifecycleImpact("REMOVING", 2);
                $VALUES = $values();
            }

            private LifecycleImpact(String r3, int r4) {
                super(r3, r4);
            }

            public static LifecycleImpact valueOf(String r3) {
                return (LifecycleImpact) Enum.valueOf(LifecycleImpact.class, r3);
            }

            public static LifecycleImpact[] values() {
                return (LifecycleImpact[]) $VALUES.clone();
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "", "(Ljava/lang/String;I)V", "applyState", "", "view", "Landroid/view/View;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "REMOVED", "VISIBLE", "GONE", "INVISIBLE", "Companion", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final enum State extends Enum<State> {
            private static final /* synthetic */ State[] $VALUES = null;

            @NotNull
            public static final Companion Companion = null;
            public static final State GONE = null;
            public static final State INVISIBLE = null;
            public static final State REMOVED = null;
            public static final State VISIBLE = null;

            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\n\u0010\u0007\u001a\u00020\u0004*\u00020\b¨\u0006\t"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State$Companion;", "", "()V", TypedValues.TransitionType.S_FROM, "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "visibility", "", "asOperationState", "Landroid/view/View;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                    this();
                }

                @NotNull
                public final State asOperationState(@NotNull View r3) {
                    Intrinsics.h(r3, "<this>");
                    if (r3.getAlpha() != 0.0f) goto L9;
                    if (r3.getVisibility() != 0) goto L9;
                    return State.INVISIBLE;
                L9:
                    return from(r3.getVisibility());
                }

                @JvmStatic
                @NotNull
                public final State from(int r4) {
                    if (r4 == 0) goto L14;
                    if (r4 == 4) goto L12;
                    if (r4 != 8) goto L10;
                    return State.GONE;
                L10:
                    throw new IllegalArgumentException("Unknown visibility " + r4);
                L12:
                    return State.INVISIBLE;
                L14:
                    return State.VISIBLE;
                }

                private Companion() {
                }
            }

            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

                static {
                    int[] r3 = new int[State.values().length];
                    r3[State.REMOVED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
                L13:
                    r3[State.VISIBLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
                L19:
                    r3[State.GONE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
                L15:
                    r3[State.INVISIBLE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
                L7:
                    $EnumSwitchMapping$0 = r3;
                }
            }

            private static final /* synthetic */ State[] $values() {
                return new State[]{REMOVED, VISIBLE, GONE, INVISIBLE};
            }

            static {
                REMOVED = new State("REMOVED", 0);
                VISIBLE = new State("VISIBLE", 1);
                GONE = new State("GONE", 2);
                INVISIBLE = new State("INVISIBLE", 3);
                $VALUES = $values();
                Companion = new Companion(null);
            }

            private State(String r3, int r4) {
                super(r3, r4);
            }

            @JvmStatic
            @NotNull
            public static final State from(int r3) {
                return Companion.from(r3);
            }

            public static State valueOf(String r3) {
                return (State) Enum.valueOf(State.class, r3);
            }

            public static State[] values() {
                return (State[]) $VALUES.clone();
            }

            public final void applyState(@NotNull View r6, @NotNull ViewGroup r7) {
                Intrinsics.h(r6, "view");
                Intrinsics.h(r7, TtmlNode.RUBY_CONTAINER);
                int r3 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
                ViewGroup r4 = null;
                if (r3 != 1) goto L5;
                ViewParent r8 = r6.getParent();
                if ((r8 instanceof ViewGroup) == false) goto L37;
                r4 = (ViewGroup) r8;
            L37:
                if (r4 != null) goto L39;
                return;
            L39:
                if (FragmentManager.isLoggingEnabled(2) == false) goto L41;
                Log.v(FragmentManager.TAG, "SpecialEffectsController: Removing view " + r6 + " from container " + r4);
            L41:
                r4.removeView(r6);
                return;
            L5:
                if (r3 == 2) goto L22;
                if (r3 == 3) goto L17;
                if (r3 == 4) goto L12;
                return;
            L12:
                if (FragmentManager.isLoggingEnabled(2) == false) goto L14;
                Log.v(FragmentManager.TAG, "SpecialEffectsController: Setting view " + r6 + " to INVISIBLE");
            L14:
                r6.setVisibility(4);
                return;
            L17:
                if (FragmentManager.isLoggingEnabled(2) == false) goto L19;
                Log.v(FragmentManager.TAG, "SpecialEffectsController: Setting view " + r6 + " to GONE");
            L19:
                r6.setVisibility(8);
                return;
            L22:
                if (FragmentManager.isLoggingEnabled(2) == false) goto L24;
                Log.v(FragmentManager.TAG, "SpecialEffectsController: Setting view " + r6 + " to VISIBLE");
            L24:
                ViewParent r5 = r6.getParent();
                if ((r5 instanceof ViewGroup) == false) goto L27;
                r4 = (ViewGroup) r5;
            L27:
                if (r4 == null) goto L29;
            L32:
                r6.setVisibility(0);
                return;
            L29:
                if (FragmentManager.isLoggingEnabled(2) == false) goto L31;
                Log.v(FragmentManager.TAG, "SpecialEffectsController: Adding view " + r6 + " to Container " + r7);
            L31:
                r7.addView(r6);
                goto L32
            }
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                int[] r3 = new int[LifecycleImpact.values().length];
                r3[LifecycleImpact.ADDING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
            L11:
                r3[LifecycleImpact.REMOVING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
            L15:
                r3[LifecycleImpact.NONE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
            L6:
                $EnumSwitchMapping$0 = r3;
            }
        }

        public Operation(@NotNull State r3, @NotNull LifecycleImpact r4, @NotNull Fragment r5) {
            Intrinsics.h(r3, "finalState");
            Intrinsics.h(r4, "lifecycleImpact");
            Intrinsics.h(r5, "fragment");
            this.finalState = r3;
            this.lifecycleImpact = r4;
            this.fragment = r5;
            this.completionListeners = new ArrayList();
            this.isAwaitingContainerChanges = true;
            ArrayList r6 = new ArrayList();
            this._effects = r6;
            this.effects = r6;
        }

        public final void addCompletionListener(@NotNull Runnable r3) {
            Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.completionListeners.add(r3);
        }

        public final void addEffect(@NotNull Effect r3) {
            Intrinsics.h(r3, "effect");
            this._effects.add(r3);
        }

        public final void cancel(@NotNull ViewGroup r3) {
            Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
            this.isStarted = false;
            if (this.isCanceled == true) goto L13;
            this.isCanceled = true;
            if (this._effects.isEmpty() == false) goto L9;
            complete$fragment_release();
            return;
        L9:
            Iterator r4 = CollectionsKt.j1(this.effects).iterator();
        L11:
            if (r4.hasNext() == false) goto L15;
            ((Effect) r4.next()).cancel(r3);
            goto L11
        L15:
            return;
        }

        @CallSuper
        public void complete$fragment_release() {
            this.isStarted = false;
            if (this.isComplete == false) goto L6;
            return;
        L6:
            if (FragmentManager.isLoggingEnabled(2) == false) goto L8;
            Log.v(FragmentManager.TAG, "SpecialEffectsController: " + this + " has called complete.");
        L8:
            this.isComplete = true;
            Iterator<T> r3 = this.completionListeners.iterator();
        L10:
            if (r3.hasNext() == false) goto L14;
            ((Runnable) r3.next()).run();
            goto L10
        }

        public final void completeEffect(@NotNull Effect r3) {
            Intrinsics.h(r3, "effect");
            if (this._effects.remove(r3) == true) goto L5;
            return;
        L5:
            if (this._effects.isEmpty() == false) goto L9;
            complete$fragment_release();
            return;
        }

        @NotNull
        public final List<Effect> getEffects$fragment_release() {
            return this.effects;
        }

        @NotNull
        public final State getFinalState() {
            return this.finalState;
        }

        @NotNull
        public final Fragment getFragment() {
            return this.fragment;
        }

        @NotNull
        public final LifecycleImpact getLifecycleImpact() {
            return this.lifecycleImpact;
        }

        public final boolean isAwaitingContainerChanges() {
            return this.isAwaitingContainerChanges;
        }

        public final boolean isCanceled() {
            return this.isCanceled;
        }

        public final boolean isComplete() {
            return this.isComplete;
        }

        public final boolean isSeeking() {
            return this.isSeeking;
        }

        public final boolean isStarted() {
            return this.isStarted;
        }

        public final void mergeWith(@NotNull State r6, @NotNull LifecycleImpact r7) {
            Intrinsics.h(r6, "finalState");
            Intrinsics.h(r7, "lifecycleImpact");
            int r8 = WhenMappings.$EnumSwitchMapping$0[r7.ordinal()];
            if (r8 == 1) goto L22;
            if (r8 == 2) goto L17;
            if (r8 == 3) goto L10;
            return;
        L10:
            if (this.finalState != State.REMOVED) goto L12;
            return;
        L12:
            if (FragmentManager.isLoggingEnabled(2) == false) goto L14;
            Log.v(FragmentManager.TAG, "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = " + this.finalState + " -> " + r6 + '.');
        L14:
            this.finalState = r6;
            return;
        L17:
            if (FragmentManager.isLoggingEnabled(2) == false) goto L19;
            Log.v(FragmentManager.TAG, "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = " + this.finalState + " -> REMOVED. mLifecycleImpact  = " + this.lifecycleImpact + " to REMOVING.");
        L19:
            this.finalState = State.REMOVED;
            this.lifecycleImpact = LifecycleImpact.REMOVING;
            this.isAwaitingContainerChanges = true;
            return;
        L22:
            if (this.finalState == State.REMOVED) goto L24;
            return;
        L24:
            if (FragmentManager.isLoggingEnabled(2) == false) goto L26;
            Log.v(FragmentManager.TAG, "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.lifecycleImpact + " to ADDING.");
        L26:
            this.finalState = State.VISIBLE;
            this.lifecycleImpact = LifecycleImpact.ADDING;
            this.isAwaitingContainerChanges = true;
        }

        @CallSuper
        public void onStart() {
            this.isStarted = true;
        }

        public final void setAwaitingContainerChanges(boolean r3) {
            this.isAwaitingContainerChanges = r3;
        }

        public final void setFinalState(@NotNull State r3) {
            Intrinsics.h(r3, "<set-?>");
            this.finalState = r3;
        }

        public final void setLifecycleImpact(@NotNull LifecycleImpact r3) {
            Intrinsics.h(r3, "<set-?>");
            this.lifecycleImpact = r3;
        }

        public final void setSeeking$fragment_release(boolean r3) {
            this.isSeeking = r3;
        }

        @NotNull
        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.finalState + " lifecycleImpact = " + this.lifecycleImpact + " fragment = " + this.fragment + '}';
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[Operation.LifecycleImpact.values().length];
            r3[Operation.LifecycleImpact.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            $EnumSwitchMapping$0 = r3;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public SpecialEffectsController(@NotNull ViewGroup r3) {
        Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
        this.container = r3;
        this.pendingOperations = new ArrayList();
        this.runningOperations = new ArrayList();
    }

    public static /* synthetic */ void a(SpecialEffectsController r3, FragmentStateManagerOperation r4) {
        enqueue$lambda$4$lambda$2(r3, r4);
    }

    public static /* synthetic */ void b(SpecialEffectsController r3, FragmentStateManagerOperation r4) {
        enqueue$lambda$4$lambda$3(r3, r4);
    }

    private final void enqueue(Operation.State r4, Operation.LifecycleImpact r5, FragmentStateManager r6) {
        List<Operation> r3 = this.pendingOperations;
        monitor-enter(r3);
        Fragment r7 = r6.getFragment();     // Catch: Throwable -> L9
        Intrinsics.g(r7, "fragmentStateManager.fragment");     // Catch: Throwable -> L9
        Operation r8 = findPendingOperation(r7);     // Catch: Throwable -> L9
        if (r8 == null) goto L7;
    L12:
        if (r8 == null) goto L16;
        r8.mergeWith(r4, r5);     // Catch: Throwable -> L9
        monitor-exit(r3);
        return;
    L16:
        final FragmentStateManagerOperation r9 = new FragmentStateManagerOperation(r4, r5, r6);     // Catch: Throwable -> L9
        this.pendingOperations.add(r9);     // Catch: Throwable -> L9
        r9.addCompletionListener(new w(this, r9));     // Catch: Throwable -> L9
        r9.addCompletionListener(new x(this, r9));     // Catch: Throwable -> L9
        Unit r10 = Unit.f86163a;     // Catch: Throwable -> L9
        monitor-exit(r3);
        return;
    L7:
        if (r6.getFragment().mTransitioning == false) goto L11;
        Fragment r11 = r6.getFragment();     // Catch: Throwable -> L9
        Intrinsics.g(r11, "fragmentStateManager.fragment");     // Catch: Throwable -> L9
        r8 = findRunningOperation(r11);     // Catch: Throwable -> L9
        goto L12
    L11:
        r8 = null;
    L9:
        th = move-exception;
        throw th;
    }

    private static final void enqueue$lambda$4$lambda$2(SpecialEffectsController r3, FragmentStateManagerOperation r4) {
        Intrinsics.h(r3, "this$0");
        Intrinsics.h(r4, "$operation");
        if (r3.pendingOperations.contains(r4) == false) goto L6;
        Operation.State r5 = r4.getFinalState();
        View r6 = r4.getFragment().mView;
        Intrinsics.g(r6, "operation.fragment.mView");
        r5.applyState(r6, r3.container);
        return;
    }

    private static final void enqueue$lambda$4$lambda$3(SpecialEffectsController r3, FragmentStateManagerOperation r4) {
        Intrinsics.h(r3, "this$0");
        Intrinsics.h(r4, "$operation");
        r3.pendingOperations.remove(r4);
        r3.runningOperations.remove(r4);
    }

    private final Operation findPendingOperation(Fragment r5) {
        Iterator<T> r3 = this.pendingOperations.iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        Object r4 = r3.next();
        Operation r6 = (Operation) r4;
        if (Intrinsics.c(r6.getFragment(), r5) == false) goto L4;
        if (r6.isCanceled() == true) goto L4;
    L12:
        return (Operation) r4;
    L10:
        r4 = null;
        goto L12
    }

    private final Operation findRunningOperation(Fragment r5) {
        Iterator<T> r3 = this.runningOperations.iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        Object r4 = r3.next();
        Operation r6 = (Operation) r4;
        if (Intrinsics.c(r6.getFragment(), r5) == false) goto L4;
        if (r6.isCanceled() == true) goto L4;
    L12:
        return (Operation) r4;
    L10:
        r4 = null;
        goto L12
    }

    @JvmStatic
    @NotNull
    public static final SpecialEffectsController getOrCreateController(@NotNull ViewGroup r3, @NotNull FragmentManager r4) {
        return Companion.getOrCreateController(r3, r4);
    }

    private final boolean isOperationSeekable(List<Operation> r6) {
        List<Operation> r7 = r6;
        Iterator<T> r3 = r7.iterator();
    L3:
        boolean r4 = true;
    L5:
        if (r3.hasNext() == false) goto L19;
        Operation r5 = (Operation) r3.next();
        if (r5.getEffects$fragment_release().isEmpty() == true) goto L18;
        List<Effect> r8 = r5.getEffects$fragment_release();
        if ((r8 instanceof Collection) == true) goto L11;
    L13:
        Iterator<T> r9 = r8.iterator();
    L15:
        if (r9.hasNext() == false) goto L3;
        if (((Effect) r9.next()).isSeekingSupported() == true) goto L15;
    L11:
        if (r8.isEmpty() == false) goto L13;
    L18:
        r4 = false;
        goto L5
    L19:
        if (r4 == false) goto L27;
        ArrayList r10 = new ArrayList();
        Iterator<T> r11 = r7.iterator();
    L22:
        if (r11.hasNext() == false) goto L25;
        CollectionsKt.D(r10, ((Operation) r11.next()).getEffects$fragment_release());
        goto L22
    L25:
        if (r10.isEmpty() == true) goto L27;
        return true;
    L27:
        return false;
    }

    private final boolean isOperationTransitioning(List<Operation> r3) {
        Iterator<T> r4 = r3.iterator();
        boolean r5 = true;
    L4:
        if (r4.hasNext() == false) goto L8;
        if (((Operation) r4.next()).getFragment().mTransitioning == true) goto L4;
        r5 = false;
        goto L4
    L8:
        return r5;
    }

    private final void processStart(List<Operation> r5) {
        int r3 = r5.size();
        int r4 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r5.get(r6).onStart();
        r6 = r6 + 1;
        goto L3
    L5:
        ArrayList r7 = new ArrayList();
        Iterator<T> r8 = r5.iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        CollectionsKt.D(r7, ((Operation) r8.next()).getEffects$fragment_release());
        goto L7
    L9:
        List r9 = CollectionsKt.j1(CollectionsKt.o1(r7));
        int r10 = r9.size();
    L10:
        if (r4 >= r10) goto L12;
        ((Effect) r9.get(r4)).performStart(this.container);
        r4 = r4 + 1;
        goto L10
    }

    private final void updateFinalState() {
        Iterator<Operation> r3 = this.pendingOperations.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        Operation r4 = r3.next();
        if (r4.getLifecycleImpact() != Operation.LifecycleImpact.ADDING) goto L4;
        View r5 = r4.getFragment().requireView();
        Intrinsics.g(r5, "fragment.requireView()");
        r4.mergeWith(Operation.State.Companion.from(r5.getVisibility()), Operation.LifecycleImpact.NONE);
        goto L4
    }

    public final void applyContainerChangesToOperation$fragment_release(@NotNull Operation r4) {
        Intrinsics.h(r4, "operation");
        if (r4.isAwaitingContainerChanges() == false) goto L6;
        Operation.State r3 = r4.getFinalState();
        View r5 = r4.getFragment().requireView();
        Intrinsics.g(r5, "operation.fragment.requireView()");
        r3.applyState(r5, this.container);
        r4.setAwaitingContainerChanges(false);
        return;
    }

    public abstract void collectEffects(@NotNull List<Operation> r3, boolean r4);

    public void commitEffects$fragment_release(@NotNull List<Operation> r7) {
        Intrinsics.h(r7, "operations");
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r7.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        CollectionsKt.D(r3, ((Operation) r4.next()).getEffects$fragment_release());
        goto L4
    L6:
        List r5 = CollectionsKt.j1(CollectionsKt.o1(r3));
        int r6 = r5.size();
        int r8 = 0;
        int r9 = 0;
    L7:
        if (r9 >= r6) goto L9;
        ((Effect) r5.get(r9)).onCommit(this.container);
        r9 = r9 + 1;
        goto L7
    L9:
        int r10 = r7.size();
        int r11 = 0;
    L10:
        if (r11 >= r10) goto L12;
        applyContainerChangesToOperation$fragment_release(r7.get(r11));
        r11 = r11 + 1;
        goto L10
    L12:
        List r12 = CollectionsKt.j1(r7);
        int r13 = r12.size();
    L13:
        if (r8 >= r13) goto L18;
        Operation r14 = (Operation) r12.get(r8);
        if (r14.getEffects$fragment_release().isEmpty() == false) goto L17;
        r14.complete$fragment_release();
    L17:
        r8 = r8 + 1;
        goto L13
    }

    public final void completeBack() {
        if (FragmentManager.isLoggingEnabled(3) == false) goto L5;
        Log.d(FragmentManager.TAG, "SpecialEffectsController: Completing Back ");
    L5:
        processStart(this.runningOperations);
        commitEffects$fragment_release(this.runningOperations);
    }

    public final void enqueueAdd(@NotNull Operation.State r3, @NotNull FragmentStateManager r4) {
        Intrinsics.h(r3, "finalState");
        Intrinsics.h(r4, "fragmentStateManager");
        if (FragmentManager.isLoggingEnabled(2) == false) goto L5;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Enqueuing add operation for fragment " + r4.getFragment());
    L5:
        enqueue(r3, Operation.LifecycleImpact.ADDING, r4);
    }

    public final void enqueueHide(@NotNull FragmentStateManager r3) {
        Intrinsics.h(r3, "fragmentStateManager");
        if (FragmentManager.isLoggingEnabled(2) == false) goto L5;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Enqueuing hide operation for fragment " + r3.getFragment());
    L5:
        enqueue(Operation.State.GONE, Operation.LifecycleImpact.NONE, r3);
    }

    public final void enqueueRemove(@NotNull FragmentStateManager r3) {
        Intrinsics.h(r3, "fragmentStateManager");
        if (FragmentManager.isLoggingEnabled(2) == false) goto L5;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Enqueuing remove operation for fragment " + r3.getFragment());
    L5:
        enqueue(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, r3);
    }

    public final void enqueueShow(@NotNull FragmentStateManager r3) {
        Intrinsics.h(r3, "fragmentStateManager");
        if (FragmentManager.isLoggingEnabled(2) == false) goto L5;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Enqueuing show operation for fragment " + r3.getFragment());
    L5:
        enqueue(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, r3);
    }

    public final void executePendingOperations() {
        if (this.isContainerPostponed == false) goto L6;
        return;
    L6:
        if (this.container.isAttachedToWindow() == true) goto L9;
        forceCompleteAllOperations();
        this.operationDirectionIsPop = false;
        return;
    L9:
        List<Operation> r3 = this.pendingOperations;
        monitor-enter(r3);
        List r4 = CollectionsKt.m1(this.runningOperations);     // Catch: Throwable -> L19
        this.runningOperations.clear();     // Catch: Throwable -> L19
        Iterator r5 = r4.iterator();     // Catch: Throwable -> L19
    L12:
        boolean r6 = true;
        if (r5.hasNext() == false) goto L23;
        Operation r7 = (Operation) r5.next();     // Catch: Throwable -> L19
        if (this.pendingOperations.isEmpty() == false) goto L17;
    L21:
        r6 = false;
    L22:
        r7.setSeeking$fragment_release(r6);     // Catch: Throwable -> L19
        goto L12
    L17:
        if (r7.getFragment().mTransitioning == false) goto L21;
    L23:
        Iterator r8 = r4.iterator();     // Catch: Throwable -> L19
    L25:
        if (r8.hasNext() == false) goto L40;
        Operation r9 = (Operation) r8.next();     // Catch: Throwable -> L19
        if (this.runningNonSeekableTransition == false) goto L33;
        if (FragmentManager.isLoggingEnabled(2) == false) goto L31;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Completing non-seekable operation " + r9);     // Catch: Throwable -> L19
    L31:
        r9.complete$fragment_release();     // Catch: Throwable -> L19
    L36:
        this.runningNonSeekableTransition = false;     // Catch: Throwable -> L19
        if (r9.isComplete() == true) goto L25;
        this.runningOperations.add(r9);     // Catch: Throwable -> L19
        goto L25
    L33:
        if (FragmentManager.isLoggingEnabled(2) == false) goto L35;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Cancelling operation " + r9);     // Catch: Throwable -> L19
    L35:
        r9.cancel(this.container);     // Catch: Throwable -> L19
        goto L36
    L40:
        if (this.pendingOperations.isEmpty() == true) goto L65;
        updateFinalState();     // Catch: Throwable -> L19
        List<Operation> r10 = CollectionsKt.m1(this.pendingOperations);     // Catch: Throwable -> L19
        if (r10.isEmpty() == false) goto L45;
        monitor-exit(r3);
        return;
    L45:
        this.pendingOperations.clear();     // Catch: Throwable -> L19
        this.runningOperations.addAll(r10);     // Catch: Throwable -> L19
        if (FragmentManager.isLoggingEnabled(2) == false) goto L48;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Executing pending operations");     // Catch: Throwable -> L19
    L48:
        collectEffects(r10, this.operationDirectionIsPop);     // Catch: Throwable -> L19
        boolean r11 = isOperationSeekable(r10);     // Catch: Throwable -> L19
        boolean r12 = isOperationTransitioning(r10);     // Catch: Throwable -> L19
        if (r12 == false) goto L52;
        if (r11 == true) goto L52;
    L53:
        this.runningNonSeekableTransition = r6;     // Catch: Throwable -> L19
        if (FragmentManager.isLoggingEnabled(2) == false) goto L56;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Operation seekable = " + r11 + " \ntransition = " + r12);     // Catch: Throwable -> L19
    L56:
        if (r12 == true) goto L58;
        processStart(r10);     // Catch: Throwable -> L19
        commitEffects$fragment_release(r10);     // Catch: Throwable -> L19
    L62:
        this.operationDirectionIsPop = false;     // Catch: Throwable -> L19
        if (FragmentManager.isLoggingEnabled(2) == false) goto L65;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Finished executing pending operations");     // Catch: Throwable -> L19
        goto L65
    L58:
        if (r11 == false) goto L62;
        processStart(r10);     // Catch: Throwable -> L19
        int r13 = r10.size();     // Catch: Throwable -> L19
        int r14 = 0;
    L60:
        if (r14 >= r13) goto L62;
        applyContainerChangesToOperation$fragment_release(r10.get(r14));     // Catch: Throwable -> L19
        r14 = r14 + 1;     // Catch: Throwable -> L19
    L52:
        r6 = false;
    L65:
        Unit r15 = Unit.f86163a;     // Catch: Throwable -> L19
        monitor-exit(r3);
        return;
    L19:
        th = move-exception;
        throw th;
    }

    public final void forceCompleteAllOperations() {
        if (FragmentManager.isLoggingEnabled(2) == false) goto L5;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Forcing all operations to complete");
    L5:
        boolean r3 = this.container.isAttachedToWindow();
        List<Operation> r4 = this.pendingOperations;
        monitor-enter(r4);
        updateFinalState();     // Catch: Throwable -> L11
        processStart(this.pendingOperations);     // Catch: Throwable -> L11
        List r5 = CollectionsKt.m1(this.runningOperations);     // Catch: Throwable -> L11
        Iterator r6 = r5.iterator();     // Catch: Throwable -> L11
    L9:
        if (r6.hasNext() == false) goto L13;
        ((Operation) r6.next()).setSeeking$fragment_release(false);     // Catch: Throwable -> L11
        goto L9
    L13:
        Iterator r7 = r5.iterator();     // Catch: Throwable -> L11
    L15:
        if (r7.hasNext() == false) goto L23;
        Operation r8 = (Operation) r7.next();     // Catch: Throwable -> L11
        if (FragmentManager.isLoggingEnabled(2) == false) goto L22;
        if (r3 == false) goto L20;
        String r9 = "";
    L21:
        Log.v(FragmentManager.TAG, "SpecialEffectsController: " + r9 + "Cancelling running operation " + r8);     // Catch: Throwable -> L11
        goto L22
    L20:
        r9 = "Container " + this.container + " is not attached to window. ";     // Catch: Throwable -> L11
    L22:
        r8.cancel(this.container);     // Catch: Throwable -> L11
        goto L15
    L23:
        List r10 = CollectionsKt.m1(this.pendingOperations);     // Catch: Throwable -> L11
        Iterator r11 = r10.iterator();     // Catch: Throwable -> L11
    L25:
        if (r11.hasNext() == false) goto L27;
        ((Operation) r11.next()).setSeeking$fragment_release(false);     // Catch: Throwable -> L11
        goto L25
    L27:
        Iterator r12 = r10.iterator();     // Catch: Throwable -> L11
    L29:
        if (r12.hasNext() == false) goto L37;
        Operation r13 = (Operation) r12.next();     // Catch: Throwable -> L11
        if (FragmentManager.isLoggingEnabled(2) == false) goto L36;
        if (r3 == false) goto L34;
        String r14 = "";
    L35:
        Log.v(FragmentManager.TAG, "SpecialEffectsController: " + r14 + "Cancelling pending operation " + r13);     // Catch: Throwable -> L11
        goto L36
    L34:
        r14 = "Container " + this.container + " is not attached to window. ";     // Catch: Throwable -> L11
    L36:
        r13.cancel(this.container);     // Catch: Throwable -> L11
        goto L29
    L37:
        Unit r15 = Unit.f86163a;     // Catch: Throwable -> L11
        monitor-exit(r4);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final void forcePostponedExecutePendingOperations() {
        if (this.isContainerPostponed == true) goto L5;
        return;
    L5:
        if (FragmentManager.isLoggingEnabled(2) == false) goto L7;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Forcing postponed operations");
    L7:
        this.isContainerPostponed = false;
        executePendingOperations();
    }

    @Nullable
    public final Operation.LifecycleImpact getAwaitingCompletionLifecycleImpact(@NotNull FragmentStateManager r5) {
        Intrinsics.h(r5, "fragmentStateManager");
        Fragment r6 = r5.getFragment();
        Intrinsics.g(r6, "fragmentStateManager.fragment");
        Operation r3 = findPendingOperation(r6);
        Operation.LifecycleImpact r4 = null;
        if (r3 == null) goto L5;
        Operation.LifecycleImpact r7 = r3.getLifecycleImpact();
    L6:
        Operation r8 = findRunningOperation(r6);
        if (r8 == null) goto L10;
        r4 = r8.getLifecycleImpact();
    L10:
        if (r7 != null) goto L12;
        int r9 = -1;
    L13:
        if (r9 != (-1)) goto L15;
    L17:
        return r4;
    L15:
        if (r9 == 1) goto L17;
        return r7;
    L12:
        r9 = WhenMappings.$EnumSwitchMapping$0[r7.ordinal()];
        goto L13
    L5:
        r7 = null;
        goto L6
    }

    @NotNull
    public final ViewGroup getContainer() {
        return this.container;
    }

    public final boolean isPendingExecute() {
        return !this.pendingOperations.isEmpty();
    }

    public final void markPostponedState() {
        List<Operation> r3 = this.pendingOperations;
        monitor-enter(r3);
        updateFinalState();     // Catch: Throwable -> L11
        List<Operation> r4 = this.pendingOperations;     // Catch: Throwable -> L11
        ListIterator<Operation> r5 = r4.listIterator(r4.size());     // Catch: Throwable -> L11
    L5:
        Fragment r6 = null;
        if (r5.hasPrevious() == false) goto L13;
        Operation r7 = r5.previous();     // Catch: Throwable -> L11
        Operation r8 = r7;     // Catch: Throwable -> L11
        Operation.State.Companion r9 = Operation.State.Companion;     // Catch: Throwable -> L11
        View r10 = r8.getFragment().mView;     // Catch: Throwable -> L11
        Intrinsics.g(r10, "operation.fragment.mView");     // Catch: Throwable -> L11
        Operation.State r11 = r9.asOperationState(r10);     // Catch: Throwable -> L11
        Operation.State r12 = r8.getFinalState();     // Catch: Throwable -> L11
        Operation.State r13 = Operation.State.VISIBLE;     // Catch: Throwable -> L11
        if (r12 != r13) goto L5;
        if (r11 == r13) goto L5;
    L14:
        Operation r14 = r7;     // Catch: Throwable -> L11
        if (r14 == null) goto L17;
        r6 = r14.getFragment();     // Catch: Throwable -> L11
    L17:
        if (r6 == null) goto L19;
        boolean r15 = r6.isPostponed();     // Catch: Throwable -> L11
    L20:
        this.isContainerPostponed = r15;     // Catch: Throwable -> L11
        Unit r16 = Unit.f86163a;     // Catch: Throwable -> L11
        monitor-exit(r3);
        return;
    L19:
        r15 = false;
        goto L20
    L13:
        r7 = null;
    L11:
        th = move-exception;
        throw th;
    }

    public final void processProgress(@NotNull BackEventCompat r6) {
        Intrinsics.h(r6, "backEvent");
        if (FragmentManager.isLoggingEnabled(2) == false) goto L5;
        Log.v(FragmentManager.TAG, "SpecialEffectsController: Processing Progress " + r6.getProgress());
    L5:
        List<Operation> r3 = this.runningOperations;
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        CollectionsKt.D(r4, ((Operation) r5.next()).getEffects$fragment_release());
        goto L7
    L9:
        List r7 = CollectionsKt.j1(CollectionsKt.o1(r4));
        int r8 = r7.size();
        int r9 = 0;
    L10:
        if (r9 >= r8) goto L12;
        ((Effect) r7.get(r9)).onProgress(r6, this.container);
        r9 = r9 + 1;
        goto L10
    }

    public final void updateOperationDirection(boolean r3) {
        this.operationDirectionIsPop = r3;
    }

    @JvmStatic
    @NotNull
    public static final SpecialEffectsController getOrCreateController(@NotNull ViewGroup r3, @NotNull SpecialEffectsControllerFactory r4) {
        return Companion.getOrCreateController(r3, r4);
    }
}
