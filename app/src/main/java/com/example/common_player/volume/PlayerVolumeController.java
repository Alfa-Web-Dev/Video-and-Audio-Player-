package com.example.common_player.volume;

import android.content.Context;
import android.media.AudioManager;
import android.media.audiofx.LoudnessEnhancer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 <2\u00020\u0001:\u0002DEB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u000fJ\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0014J\r\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0014J\r\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u0014J\r\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u0014R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010'R\u0017\u0010-\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u00101\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010.\u001a\u0004\b/\u00100R\u0016\u00102\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0011\u0010;\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b4\u00100R\u0011\u0010=\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b<\u0010,R\u0011\u0010>\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010,R\u0011\u0010A\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0011\u0010C\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bB\u0010@¨\u0006F"}, d2 = {"Lcom/example/common_player/volume/PlayerVolumeController;", "", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "audioSessionId", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "", "newPercent", "", "fromUser", "", "a", "(FZ)V", "forceRecreate", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Z)V", "d", "()V", "value", "o", "r", CampaignEx.JSON_KEY_AD_Q, "u", "notify", CmcdData.STREAMING_FORMAT_SS, "(Z)Z", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/jvm/functions/Function0;", "Landroid/media/AudioManager;", "Landroid/media/AudioManager;", "audioManager", "Landroid/media/audiofx/LoudnessEnhancer;", "c", "Landroid/media/audiofx/LoudnessEnhancer;", "enhancer", "Ljava/lang/Integer;", "enhancerSessionId", "e", "I", "f", "()I", "maxSteps", "F", "g", "()F", "percent", "percentBeforeMute", "Lcom/example/common_player/volume/PlayerVolumeController$Listener;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/example/common_player/volume/PlayerVolumeController$Listener;", "getListener", "()Lcom/example/common_player/volume/PlayerVolumeController$Listener;", "n", "(Lcom/example/common_player/volume/PlayerVolumeController$Listener;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "stepPercent", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "streamLevel", "displayLevel", "j", "()Z", "isBoosted", CampaignEx.JSON_KEY_AD_K, "isMuted", "Listener", "Companion", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PlayerVolumeController {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Companion f30524i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function0 f30525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f30526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LoudnessEnhancer f30527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f30528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f30529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f30530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f30531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Listener f30532h;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/example/common_player/volume/PlayerVolumeController$Companion;", "", "<init>", "()V", "MAX_PERCENT", "", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/example/common_player/volume/PlayerVolumeController$Listener;", "", "Lcom/example/common_player/volume/PlayerVolumeController;", "state", "", "fromUser", "", "a", "(Lcom/example/common_player/volume/PlayerVolumeController;Z)V", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Listener {
        void a(PlayerVolumeController r3, boolean r4);
    }

    static {
        f30524i = new Companion(null);
    }

    public PlayerVolumeController(Context r3, Function0 r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "audioSessionId");
        this.f30525a = r4;
        Object r5 = r3.getApplicationContext().getSystemService("audio");
        Intrinsics.f(r5, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager r6 = (AudioManager) r5;
        this.f30526b = r6;
        Integer r7 = Integer.valueOf(r6.getStreamMaxVolume(3));
        if (r7.intValue() > 0) goto L6;
        r7 = null;
    L6:
        if (r7 == null) goto L8;
        int r8 = r7.intValue();
    L9:
        this.f30529e = r8;
        this.f30531g = -1.0f;
        s(false);
        return;
    L8:
        r8 = 15;
        goto L9
    }

    private final void a(float r4, boolean r5) {
        this.f30530f = r4;
        this.f30526b.setStreamVolume(3, i(), 0);     // Catch: Throwable -> L8
    L4:
        c(this, false, 1, null);
        Listener r6 = this.f30532h;
        if (r6 == null) goto L11;
        r6.a(this, r5);
        return;
    }

    private final void b(boolean r7) {
        if (j() == true) goto L10;
        LoudnessEnhancer r8 = this.f30527c;     // Catch: Throwable -> L37
        if (r8 != null) goto L7;
        return;
    L7:
        if (r8.getEnabled() == false) goto L44;
        r8.setTargetGain(0);     // Catch: Throwable -> L37
        r8.setEnabled(false);     // Catch: Throwable -> L37
        return;
    L44:
        return;
    L10:
        Integer r3 = (Integer) this.f30525a.invoke();
        if (r3 == null) goto L45;
        int r4 = r3.intValue();
        if (r7 == false) goto L15;
    L21:
        d();
        LoudnessEnhancer r9 = new LoudnessEnhancer(r4);     // Catch: Throwable -> L24
    L25:
        this.f30527c = r9;
        this.f30528d = r3;
    L26:
        int r10 = MathKt.c(Math.log10(this.f30530f / 100.0f) * ((double) 2000));
        LoudnessEnhancer r5 = this.f30527c;     // Catch: Throwable -> L33
        if (r5 == null) goto L46;
        r5.setTargetGain(r10);     // Catch: Throwable -> L33
        if (r5.getEnabled() == true) goto L47;
        r5.setEnabled(true);     // Catch: Throwable -> L33
        goto L50
    L49:
        return;
    L47:
        return;
    L46:
        return;
    L33:
        LoudnessEnhancer r11 = this.f30527c;     // Catch: Throwable -> L37
        if (r11 == null) goto L48;
        r11.setEnabled(false);     // Catch: Throwable -> L37
        return;
    L48:
        return;
    L24:
        r9 = null;
        goto L25
    L15:
        if (this.f30527c == null) goto L21;
        Integer r12 = this.f30528d;
        if (r12 == null) goto L21;
        if (r12.intValue() == r4) goto L26;
    L45:
        return;
    }

    static /* synthetic */ void c(PlayerVolumeController r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L5;
        r4 = false;
    L5:
        r3.b(r4);
    }

    private final void d() {
        LoudnessEnhancer r3 = this.f30527c;     // Catch: Throwable -> L10
        if (r3 == null) goto L5;
        r3.setEnabled(false);     // Catch: Throwable -> L10
    L5:
        LoudnessEnhancer r4 = this.f30527c;     // Catch: Throwable -> L10
        if (r4 == null) goto L8;
        r4.release();     // Catch: Throwable -> L10
    L8:
        this.f30527c = null;
        this.f30528d = null;
    }

    public static /* synthetic */ void p(PlayerVolumeController r3, float r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L5;
        r5 = true;
    L5:
        r3.o(r4, r5);
    }

    public static /* synthetic */ boolean t(PlayerVolumeController r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = true;
    L6:
        return r3.s(r4);
    }

    public final int e() {
        return MathKt.d((this.f30530f * this.f30529e) / 100.0f);
    }

    public final int f() {
        return this.f30529e;
    }

    public final float g() {
        return this.f30530f;
    }

    public final float h() {
        return 100.0f / this.f30529e;
    }

    public final int i() {
        return MathKt.d((RangesKt.g(this.f30530f, 100.0f) * this.f30529e) / 100.0f);
    }

    public final boolean j() {
        if (this.f30530f <= 100.0f) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean k() {
        if (this.f30530f > 0.0f) goto L6;
        return true;
    L6:
        return false;
    }

    public final void l() {
        b(true);
    }

    public final void m() {
        this.f30532h = null;
        d();
    }

    public final void n(Listener r3) {
        this.f30532h = r3;
    }

    public final void o(float r3, boolean r4) {
        a(RangesKt.k(r3, 0.0f, 200.0f), r4);
    }

    public final void q() {
        a(RangesKt.d(this.f30530f - h(), 0.0f), true);
    }

    public final void r() {
        a(RangesKt.g(this.f30530f + h(), 200.0f), true);
    }

    public final boolean s(boolean r5) {
        int r3 = this.f30526b.getStreamVolume(3);     // Catch: Throwable -> L18
        float r4 = (r3 * 100.0f) / this.f30529e;
        if (j() == false) goto L10;
        if (r3 < this.f30529e) goto L10;
        r4 = this.f30530f;
    L10:
        if (r4 != this.f30530f) goto L12;
        return false;
    L12:
        this.f30530f = r4;
        c(this, false, 1, null);
        if (r5 == false) goto L17;
        Listener r6 = this.f30532h;
        if (r6 == null) goto L17;
        r6.a(this, false);
    L17:
        return true;
    L18:
        return false;
    }

    public final void u() {
        if (k() == false) goto L10;
        float r3 = this.f30531g;
        if (r3 > 0.0f) goto L8;
        r3 = h();
    L8:
        this.f30531g = -1.0f;
        a(r3, true);
        return;
    L10:
        this.f30531g = this.f30530f;
        a(0.0f, true);
    }
}
