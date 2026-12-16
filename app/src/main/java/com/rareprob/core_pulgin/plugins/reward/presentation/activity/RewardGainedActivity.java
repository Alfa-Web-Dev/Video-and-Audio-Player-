package com.rareprob.core_pulgin.plugins.reward.presentation.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rareprob.core_pulgin.R;
import com.rareprob.core_pulgin.core.utils.AppPreferencesUtils;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001a\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001d\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0019R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006%"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/presentation/activity/RewardGainedActivity;", "Lcom/rareprob/core_pulgin/plugins/reward/presentation/activity/RewardBaseActivity;", "<init>", "()V", "", "N4", "Q4", "R4", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "f", "Z", "autoClaim", "Lcom/rareprob/core_pulgin/plugins/reward/presentation/activity/RewardGainedActivity$Params;", "g", "Lkotlin/Lazy;", "M4", "()Lcom/rareprob/core_pulgin/plugins/reward/presentation/activity/RewardGainedActivity$Params;", NativeProtocol.WEB_DIALOG_PARAMS, CmcdData.STREAMING_FORMAT_HLS, "K4", "()Z", "fromReward", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "L4", "openRedeemCoin", "", "j", "J", "rewardAdCount", CampaignEx.JSON_KEY_AD_K, "Params", "Companion", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class RewardGainedActivity extends Hilt_RewardGainedActivity {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Companion f59562k = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f59563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Lazy f59564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Lazy f59565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Lazy f59566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f59567j;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00112\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/presentation/activity/RewardGainedActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/rareprob/core_pulgin/plugins/reward/presentation/activity/RewardGainedActivity$Params;", NativeProtocol.WEB_DIALOG_PARAMS, "", "fromReward", "", "rewardAdCount", "autoClaim", "openRedeemCoin", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/rareprob/core_pulgin/plugins/reward/presentation/activity/RewardGainedActivity$Params;ZJZZ)Landroid/content/Intent;", "Landroid/app/Activity;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Activity;Lcom/rareprob/core_pulgin/plugins/reward/presentation/activity/RewardGainedActivity$Params;ZJZZ)V", "", "REQUEST_CODE_REWARD_GAIN", "I", "", "PARAMS", "Ljava/lang/String;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private final Intent a(Context r3, Params r4, boolean r5, long r6, boolean r8, boolean r9) {
            Intent r7 = new Intent(r3, RewardGainedActivity.class);
            r7.putExtra(NativeProtocol.WEB_DIALOG_PARAMS, r4);
            r7.putExtra("from_reward", r5);
            r7.putExtra("reward_ad_count", r6);
            r7.putExtra("auto_claim", r8);
            r7.putExtra("open_redeem_coin", r9);
            return r7;
        }

        public final void b(Activity r3, Params r4, boolean r5, long r6, boolean r7, boolean r8) {
            Intrinsics.h(r3, "context");
            Intrinsics.h(r4, NativeProtocol.WEB_DIALOG_PARAMS);
            r3.startActivityForResult(a(r3, r4, r5, r6, r7, r8), 10000);
        }

        private Companion() {
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000eJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/presentation/activity/RewardGainedActivity$Params;", "Landroid/os/Parcelable;", "", "earnedCoins", "<init>", "(J)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Params implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Params> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f59568a;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Params> {
            public Creator() {
            }

            public final Params a(Parcel r4) {
                Intrinsics.h(r4, "parcel");
                return new Params(r4.readLong());
            }

            public final Params[] b(int r3) {
                return new Params[r3];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Params createFromParcel(Parcel r3) {
                return a(r3);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Params[] newArray(int r3) {
                return b(r3);
            }
        }

        static {
            CREATOR = new Creator();
        }

        public Params(long r3) {
            this.f59568a = r3;
        }

        public final long a() {
            return this.f59568a;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof Params) == true) goto L9;
            return false;
        L9:
            if (this.f59568a == ((Params) r8).f59568a) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return Long.hashCode(this.f59568a);
        }

        public String toString() {
            return "Params(earnedCoins=" + this.f59568a + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel r3, int r4) {
            Intrinsics.h(r3, "dest");
            r3.writeLong(this.f59568a);
        }
    }

    static {
        f59562k = new Companion(null);
    }

    public RewardGainedActivity() {
        this.f59564g = LazyKt.b(new m(this));
        this.f59565h = LazyKt.b(new n(this));
        this.f59566i = LazyKt.b(new o(this));
    }

    public static /* synthetic */ void D4(RewardGainedActivity r3, View r4) {
        S4(r3, r4);
    }

    public static /* synthetic */ boolean E4(RewardGainedActivity r3) {
        return J4(r3);
    }

    public static /* synthetic */ boolean F4(RewardGainedActivity r3) {
        return O4(r3);
    }

    public static /* synthetic */ Params G4(RewardGainedActivity r3) {
        return P4(r3);
    }

    public static /* synthetic */ void H4(RewardGainedActivity r3, View r4) {
        U4(r3, r4);
    }

    public static /* synthetic */ void I4(RewardGainedActivity r3, View r4) {
        T4(r3, r4);
    }

    private static final boolean J4(RewardGainedActivity r3) {
        return r3.getIntent().getBooleanExtra("from_reward", false);
    }

    private final boolean K4() {
        return ((Boolean) this.f59565h.getValue()).booleanValue();
    }

    private final boolean L4() {
        return ((Boolean) this.f59566i.getValue()).booleanValue();
    }

    private final Params M4() {
        return (Params) this.f59564g.getValue();
    }

    private final void N4() {
        setContentView(R.layout.reward_gained_activity);
        Q4();
        R4();
    }

    private static final boolean O4(RewardGainedActivity r3) {
        return r3.getIntent().getBooleanExtra("open_redeem_coin", false);
    }

    private static final Params P4(RewardGainedActivity r3) {
        Parcelable r4 = r3.getIntent().getParcelableExtra(NativeProtocol.WEB_DIALOG_PARAMS);
        if (r4 == null) goto L7;
        return (Params) r4;
    L7:
        throw new IllegalArgumentException("Required value was null.");
    }

    private final void Q4() {
        if (M4().a() <= 0) goto L6;
        String r3 = getResources().getQuantityString(R.plurals.core_you_have_earned_coins, (int) M4().a(), new Object[]{Long.valueOf(M4().a())});
        Intrinsics.g(r3, "getQuantityString(...)");
        ((TextView) findViewById(R.id.tvDescription)).setText(r3);
        return;
    L6:
        String r4 = getString(R.string.core_something_went_wrong_try_later);
        Intrinsics.g(r4, "getString(...)");
        Toast.makeText(this, r4, 1).show();
    }

    private final void R4() {
        ((ImageView) findViewById(R.id.ivCancelIcon)).setOnClickListener(new j(this));
        ((LinearLayout) findViewById(R.id.btnLayout)).setOnClickListener(new k(this));
        ((TextView) findViewById(R.id.tvNotNow)).setOnClickListener(new l(this));
    }

    private static final void S4(RewardGainedActivity r3, View r4) {
        r3.finish();
    }

    private static final void T4(RewardGainedActivity r9, View r10) {
        if (r9.K4() == false) goto L5;
        Intent r11 = new Intent();
        r11.putExtra("auto_claim", r9.f59563f);
        Unit r3 = Unit.f86163a;
        r9.setResult(-1, r11);
    L6:
        r9.finish();
        return;
    L5:
        String r4 = null;
        String r5 = null;
        boolean r6 = false;
        RewardActivity.f59512v.c(r9, new RewardActivity.Params(r4, r5, r6, r9.f59567j, r9.L4(), 7, null));
        goto L6
    }

    private static final void U4(RewardGainedActivity r3, View r4) {
        r3.finish();
    }

    @Override // com.rareprob.core_pulgin.plugins.reward.presentation.activity.Hilt_RewardBaseActivity, com.rocks.systemcompat.BackCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle r4) {
        super.onCreate(r4);
        N4();
        this.f59567j = getIntent().getLongExtra("reward_ad_count", 0);
        this.f59563f = getIntent().getBooleanExtra("auto_claim", false);
        AppPreferencesUtils.f58929a.k("reward_earned_screen", true, this);
    }

    @Override // com.rareprob.core_pulgin.plugins.reward.presentation.activity.Hilt_RewardBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}
