package com.rareprob.core_pulgin.plugins.referral.presentation;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.core.utils.Resource;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes5.dex */
@HiltViewModel
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Lcom/rareprob/core_pulgin/core/utils/Resource;", "", "Lcom/rareprob/core_pulgin/plugins/referral/domain/model/ReferralMetaData;", "result", "", "isLoading", "Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralState;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/rareprob/core_pulgin/core/utils/Resource;Z)Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralState;", "Landroid/content/Context;", "context", "", "x", "(Landroid/content/Context;)V", "Lkotlinx/coroutines/flow/MutableStateFlow;", "a", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_referralState", "Lkotlinx/coroutines/flow/StateFlow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/flow/StateFlow;", "z", "()Lkotlinx/coroutines/flow/StateFlow;", "referralState", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent;", "c", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_eventFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "d", "Lkotlinx/coroutines/flow/SharedFlow;", "w", "()Lkotlinx/coroutines/flow/SharedFlow;", "eventFlow", "UIEvent", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutableStateFlow f59231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StateFlow f59232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableSharedFlow f59233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SharedFlow f59234d;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent;", "", "<init>", "()V", "ShowSnackbar", "ShowLoader", "HideLoader", "Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent$HideLoader;", "Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent$ShowLoader;", "Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent$ShowSnackbar;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class UIEvent {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent$HideLoader;", "Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent;", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMessage", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class HideLoader extends UIEvent {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f59235a;

            public HideLoader(String r3) {
                Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
                super(null);
                this.f59235a = r3;
            }

            public boolean equals(Object r4) {
                if (this != r4) goto L6;
                return true;
            L6:
                if ((r4 instanceof HideLoader) == true) goto L9;
                return false;
            L9:
                if (Intrinsics.c(this.f59235a, ((HideLoader) r4).f59235a) == true) goto L11;
                return false;
            L11:
                return true;
            }

            public int hashCode() {
                return this.f59235a.hashCode();
            }

            public String toString() {
                return "HideLoader(message=" + this.f59235a + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent$ShowLoader;", "Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent;", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMessage", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ShowLoader extends UIEvent {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f59236a;

            public ShowLoader(String r3) {
                Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
                super(null);
                this.f59236a = r3;
            }

            public boolean equals(Object r4) {
                if (this != r4) goto L6;
                return true;
            L6:
                if ((r4 instanceof ShowLoader) == true) goto L9;
                return false;
            L9:
                if (Intrinsics.c(this.f59236a, ((ShowLoader) r4).f59236a) == true) goto L11;
                return false;
            L11:
                return true;
            }

            public int hashCode() {
                return this.f59236a.hashCode();
            }

            public String toString() {
                return "ShowLoader(message=" + this.f59236a + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent$ShowSnackbar;", "Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralViewModel$UIEvent;", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMessage", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ShowSnackbar extends UIEvent {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f59237a;

            public ShowSnackbar(String r3) {
                Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
                super(null);
                this.f59237a = r3;
            }

            public boolean equals(Object r4) {
                if (this != r4) goto L6;
                return true;
            L6:
                if ((r4 instanceof ShowSnackbar) == true) goto L9;
                return false;
            L9:
                if (Intrinsics.c(this.f59237a, ((ShowSnackbar) r4).f59237a) == true) goto L11;
                return false;
            L11:
                return true;
            }

            public int hashCode() {
                return this.f59237a.hashCode();
            }

            public String toString() {
                return "ShowSnackbar(message=" + this.f59237a + ")";
            }
        }

        public /* synthetic */ UIEvent(DefaultConstructorMarker r3) {
            this();
        }

        private UIEvent() {
        }
    }

    @Inject
    public ReferralViewModel() {
        MutableStateFlow r3 = StateFlowKt.a(new ReferralState(null, false, 3, null));
        this.f59231a = r3;
        this.f59232b = FlowKt.d(r3);
        MutableSharedFlow r4 = SharedFlowKt.b(0, 0, null, 7, null);
        this.f59233c = r4;
        this.f59234d = FlowKt.c(r4);
    }

    private final ReferralState A(Resource r3, boolean r4) {
        List r5 = (List) r3.a();
        if (r5 != null) goto L6;
        r5 = CollectionsKt.n();
    L6:
        return new ReferralState(r5, r4);
    }

    public static final /* synthetic */ MutableSharedFlow t(ReferralViewModel r3) {
        return r3.f59233c;
    }

    public static final /* synthetic */ MutableStateFlow u(ReferralViewModel r3) {
        return r3.f59231a;
    }

    public static final /* synthetic */ ReferralState v(ReferralViewModel r3, Resource r4, boolean r5) {
        return r3.A(r4, r5);
    }

    public final SharedFlow w() {
        return this.f59234d;
    }

    public final void x(Context r7) {
        BuildersKt.d(ViewModelKt.getViewModelScope(this), Dispatchers.b(), null, new ReferralViewModel$getReferralData$1(r7, this, null), 2, null);
    }

    public final StateFlow z() {
        return this.f59232b;
    }
}
