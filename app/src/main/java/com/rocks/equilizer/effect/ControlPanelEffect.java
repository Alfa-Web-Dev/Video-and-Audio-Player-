package com.rocks.equilizer.effect;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.audiofx.BassBoost;
import android.media.audiofx.Equalizer;
import android.media.audiofx.Virtualizer;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\n\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002OPB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ?\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J7\u0010%\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010&J1\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b(\u0010)R$\u0010,\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00110*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010+R$\u0010-\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00150*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010+R$\u0010.\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00190*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010+R$\u00100\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010/0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010+R$\u00101\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010+R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00103R\u0014\u00106\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00105R\u0014\u00107\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00103R\u0014\u00108\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00103R\u001c\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u000102098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010:R\u0016\u0010=\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00103R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00105R\u001e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u000102098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010:R\u001e\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/rocks/equilizer/effect/ControlPanelEffect;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "packageName", "", "audioSession", "Lcom/rocks/equilizer/effect/ControlPanelEffect$Key;", "key", "", "value", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Ljava/lang/String;ILcom/rocks/equilizer/effect/ControlPanelEffect$Key;Z)V", "Landroid/media/audiofx/Virtualizer;", CmcdData.STREAMING_FORMAT_HLS, "(I)Landroid/media/audiofx/Virtualizer;", "g", "Landroid/media/audiofx/BassBoost;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Landroid/media/audiofx/BassBoost;", "a", "Landroid/media/audiofx/Equalizer;", "e", "(I)Landroid/media/audiofx/Equalizer;", "d", "Lcom/rocks/equilizer/effect/ControlPanelEffect$ControlMode;", "c", "(I)Lcom/rocks/equilizer/effect/ControlPanelEffect$ControlMode;", "arg0", "arg1", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/Context;Ljava/lang/String;ILcom/rocks/equilizer/effect/ControlPanelEffect$Key;II)V", "arg", "j", "(Landroid/content/Context;Ljava/lang/String;ILcom/rocks/equilizer/effect/ControlPanelEffect$Key;I)V", "", "f", "(Landroid/content/Context;Ljava/lang/String;ILcom/rocks/equilizer/effect/ControlPanelEffect$Key;)[I", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "mVirtualizerInstances", "mBassBoostInstances", "mEQInstances", "Landroid/media/audiofx/PresetReverb;", "mPresetReverbInstances", "mPackageSessions", "", "[S", "EQUALIZER_BAND_LEVEL_RANGE_DEFAULT", "[I", "EQUALIZER_CENTER_FREQ_DEFAULT", "EQUALIZER_PRESET_CIEXTREME_BAND_LEVEL", "EQUALIZER_PRESET_USER_BAND_LEVEL_DEFAULT", "", "[[S", "EQUALIZER_PRESET_OPENSL_ES_BAND_LEVEL_DEFAULT", CmcdData.STREAM_TYPE_LIVE, "mEQBandLevelRange", "", CmcdData.OBJECT_TYPE_MANIFEST, ExifInterface.LATITUDE_SOUTH, "mEQNumBands", "n", "mEQCenterFreq", "o", "mEQPresetOpenSLESBandLevel", "p", "[Ljava/lang/String;", "mEQPresetNames", CampaignEx.JSON_KEY_AD_Q, "Ljava/lang/Object;", "mEQInitLock", "r", "I", "DUMMY_ARGUMENT", "ControlMode", "Key", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ControlPanelEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ControlPanelEffect f61004a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f61005b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap f61006c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentHashMap f61007d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentHashMap f61008e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentHashMap f61009f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final short[] f61010g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f61011h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final short[] f61012i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final short[] f61013j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final short[][] f61014k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static short[] f61015l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static short f61016m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int[] f61017n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static short[][] f61018o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String[] f61019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object f61020q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f61021r = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/rocks/equilizer/effect/ControlPanelEffect$ControlMode;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum ControlMode extends Enum<ControlMode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ControlMode f61022a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ControlMode f61023b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ ControlMode[] f61024c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f61025d = null;

        static {
            f61022a = new ControlMode("CONTROL_EFFECTS", 0);
            f61023b = new ControlMode("CONTROL_PREFERENCES", 1);
            ControlMode[] r3 = d();
            f61024c = r3;
            f61025d = EnumEntriesKt.a(r3);
        }

        private ControlMode(String r3, int r4) {
            super(r3, r4);
        }

        private static final /* synthetic */ ControlMode[] d() {
            return new ControlMode[]{f61022a, f61023b};
        }

        public static ControlMode valueOf(String r3) {
            return (ControlMode) Enum.valueOf(ControlMode.class, r3);
        }

        public static ControlMode[] values() {
            return (ControlMode[]) f61024c.clone();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lcom/rocks/equilizer/effect/ControlPanelEffect$Key;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "p", CampaignEx.JSON_KEY_AD_Q, "r", CmcdData.STREAMING_FORMAT_SS, "t", "u", "v", "w", "x", "y", "z", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Key extends Enum<Key> {
        private static final /* synthetic */ Key[] A = null;
        private static final /* synthetic */ EnumEntries B = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Key f61026a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Key f61027b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Key f61028c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Key f61029d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Key f61030e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Key f61031f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Key f61032g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Key f61033h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Key f61034i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Key f61035j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final Key f61036k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final Key f61037l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final Key f61038m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final Key f61039n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final Key f61040o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Key f61041p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Key f61042q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final Key f61043r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final Key f61044s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final Key f61045t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final Key f61046u = null;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final Key f61047v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final Key f61048w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final Key f61049x = null;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final Key f61050y = null;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final Key f61051z = null;

        static {
            f61026a = new Key("global_enabled", 0);
            f61027b = new Key("virt_enabled", 1);
            f61028c = new Key("virt_strength_supported", 2);
            f61029d = new Key("virt_strength", 3);
            f61030e = new Key("virt_type", 4);
            f61031f = new Key("bb_enabled", 5);
            f61032g = new Key("bb_strength", 6);
            f61033h = new Key("te_enabled", 7);
            f61034i = new Key("te_strength", 8);
            f61035j = new Key("avl_enabled", 9);
            f61036k = new Key("lm_enabled", 10);
            f61037l = new Key("lm_strength", 11);
            f61038m = new Key("eq_enabled", 12);
            f61039n = new Key("eq_num_bands", 13);
            f61040o = new Key("eq_level_range", 14);
            f61041p = new Key("eq_center_freq", 15);
            f61042q = new Key("eq_band_level", 16);
            f61043r = new Key("eq_num_presets", 17);
            f61044s = new Key("eq_preset_name", 18);
            f61045t = new Key("eq_preset_user_band_level", 19);
            f61046u = new Key("eq_preset_user_band_level_default", 20);
            f61047v = new Key("eq_preset_opensl_es_band_level", 21);
            f61048w = new Key("eq_preset_ci_extreme_band_level", 22);
            f61049x = new Key("eq_current_preset", 23);
            f61050y = new Key("pr_enabled", 24);
            f61051z = new Key("pr_current_preset", 25);
            Key[] r3 = d();
            A = r3;
            B = EnumEntriesKt.a(r3);
        }

        private Key(String r3, int r4) {
            super(r3, r4);
        }

        private static final /* synthetic */ Key[] d() {
            return new Key[]{f61026a, f61027b, f61028c, f61029d, f61030e, f61031f, f61032g, f61033h, f61034i, f61035j, f61036k, f61037l, f61038m, f61039n, f61040o, f61041p, f61042q, f61043r, f61044s, f61045t, f61046u, f61047v, f61048w, f61049x, f61050y, f61051z};
        }

        public static Key valueOf(String r3) {
            return (Key) Enum.valueOf(Key.class, r3);
        }

        public static Key[] values() {
            return (Key[]) A.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61052a = null;

        static {
            int[] r3 = new int[Key.values().length];
            r3[Key.f61026a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L21
        L55:
            r3[Key.f61027b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L22
        L67:
            r3[Key.f61031f.ordinal()] = 3;     // Catch: NoSuchFieldError -> L23
        L41:
            r3[Key.f61038m.ordinal()] = 4;     // Catch: NoSuchFieldError -> L24
        L43:
            r3[Key.f61050y.ordinal()] = 5;     // Catch: NoSuchFieldError -> L25
        L51:
            r3[Key.f61029d.ordinal()] = 6;     // Catch: NoSuchFieldError -> L26
        L61:
            r3[Key.f61032g.ordinal()] = 7;     // Catch: NoSuchFieldError -> L27
        L47:
            r3[Key.f61042q.ordinal()] = 8;     // Catch: NoSuchFieldError -> L28
        L57:
            r3[Key.f61049x.ordinal()] = 9;     // Catch: NoSuchFieldError -> L29
        L59:
            r3[Key.f61045t.ordinal()] = 10;     // Catch: NoSuchFieldError -> L30
        L39:
            r3[Key.f61046u.ordinal()] = 11;     // Catch: NoSuchFieldError -> L31
        L53:
            r3[Key.f61048w.ordinal()] = 12;     // Catch: NoSuchFieldError -> L32
        L65:
            r3[Key.f61051z.ordinal()] = 13;     // Catch: NoSuchFieldError -> L33
        L37:
            r3[Key.f61030e.ordinal()] = 14;     // Catch: NoSuchFieldError -> L34
        L45:
            r3[Key.f61040o.ordinal()] = 15;     // Catch: NoSuchFieldError -> L35
        L63:
            r3[Key.f61041p.ordinal()] = 16;     // Catch: NoSuchFieldError -> L36
        L19:
            f61052a = r3;
        }
    }

    static {
        f61004a = new ControlPanelEffect();
        f61005b = new ConcurrentHashMap(16, 0.75f, 2);
        f61006c = new ConcurrentHashMap(16, 0.75f, 2);
        f61007d = new ConcurrentHashMap(16, 0.75f, 2);
        f61008e = new ConcurrentHashMap(16, 0.75f, 2);
        f61009f = new ConcurrentHashMap(16, 0.75f, 2);
        short[] r3 = {-1500, 1500};
        f61010g = r3;
        int[] r4 = {ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS, 230000, 910000, 3600000, 14000000};
        f61011h = r4;
        f61012i = new short[]{0, 800, 400, 100, 1000};
        f61013j = new short[]{0, 0, 0, 0, 0};
        short[][] r5 = new short[0][];
        f61014k = r5;
        f61015l = r3;
        f61016m = 5;
        f61017n = r4;
        f61018o = r5;
        f61019p = new String[0];
        f61020q = new Object();
        f61021r = -1;
    }

    private ControlPanelEffect() {
    }

    private final BassBoost a(int r6) {
        BassBoost r3 = b(r6);
        if (r3 == null) goto L19;
    L17:
        Intrinsics.e(r3);
        return r3;
    L19:
        BassBoost r4 = new BassBoost(0, r6);     // Catch: RuntimeException -> L8 UnsupportedOperationException -> L10 IllegalArgumentException -> L12
        BassBoost r7 = (BassBoost) f61006c.putIfAbsent(Integer.valueOf(r6), r4);     // Catch: RuntimeException -> L8 UnsupportedOperationException -> L10 IllegalArgumentException -> L12
        if (r7 != null) goto L7;
        r3 = r4;
        goto L17
    L7:
        r3 = r7;
        goto L17
    L12:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "BassBoost: " + e);
    L10:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "BassBoost: " + e);
    L8:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "BassBoost: " + e);
        goto L17
    }

    private final BassBoost b(int r3) {
        return (BassBoost) f61006c.get(Integer.valueOf(r3));
    }

    private final Equalizer d(int r6) {
        Equalizer r3 = e(r6);
        if (r3 == null) goto L19;
    L17:
        Intrinsics.e(r3);
        return r3;
    L19:
        Equalizer r4 = new Equalizer(0, r6);     // Catch: RuntimeException -> L8 UnsupportedOperationException -> L10 IllegalArgumentException -> L12
        Equalizer r7 = (Equalizer) f61007d.putIfAbsent(Integer.valueOf(r6), r4);     // Catch: RuntimeException -> L8 UnsupportedOperationException -> L10 IllegalArgumentException -> L12
        if (r7 != null) goto L7;
        r3 = r4;
        goto L17
    L7:
        r3 = r7;
        goto L17
    L12:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "Equalizer: " + e);
    L10:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "Equalizer: " + e);
    L8:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "Equalizer: " + e);
        goto L17
    }

    private final Equalizer e(int r3) {
        return (Equalizer) f61007d.get(Integer.valueOf(r3));
    }

    private final Virtualizer g(int r6) {
        Virtualizer r3 = h(r6);
        if (r3 == null) goto L19;
    L17:
        Intrinsics.e(r3);
        return r3;
    L19:
        Virtualizer r4 = new Virtualizer(0, r6);     // Catch: RuntimeException -> L8 UnsupportedOperationException -> L10 IllegalArgumentException -> L12
        Virtualizer r7 = (Virtualizer) f61005b.putIfAbsent(Integer.valueOf(r6), r4);     // Catch: RuntimeException -> L8 UnsupportedOperationException -> L10 IllegalArgumentException -> L12
        if (r7 != null) goto L7;
        r3 = r4;
        goto L17
    L7:
        r3 = r7;
        goto L17
    L12:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "Virtualizer: " + e);
    L10:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "Virtualizer: " + e);
    L8:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "Virtualizer: " + e);
        goto L17
    }

    private final Virtualizer h(int r3) {
        return (Virtualizer) f61005b.get(Integer.valueOf(r3));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void i(Context r16, String r17, int r18, Key r19, boolean r20) {
        Intrinsics.h(r16, "context");
        Intrinsics.h(r19, "key");
        boolean r6 = false;
        int r7 = 0;
        SharedPreferences r10 = r16.getSharedPreferences(r17, 0);     // Catch: RuntimeException -> L13
        ControlPanelEffect r3 = f61004a;     // Catch: RuntimeException -> L13
        ControlMode r4 = r3.c(r18);     // Catch: RuntimeException -> L13
        Key r5 = Key.f61026a;     // Catch: RuntimeException -> L13
        if (r19 != r5) goto L38;
        if (r20 != true) goto L26;
        if (r4 != ControlMode.f61022a) goto L24;
        Virtualizer r8 = r3.g(r18);     // Catch: RuntimeException -> L13
        if (r8 == null) goto L15;
        r8.setEnabled(r10.getBoolean(Key.f61027b.toString(), true));     // Catch: RuntimeException -> L13
        short r9 = r8.getRoundedStrength();     // Catch: RuntimeException -> L13
        Key r11 = Key.f61029d;     // Catch: RuntimeException -> L13
        r3.j(r16, r17, r18, r11, r10.getInt(r11.toString(), r9));     // Catch: RuntimeException -> L13
    L15:
        BassBoost r12 = r3.a(r18);     // Catch: RuntimeException -> L13
        if (r12 == null) goto L18;
        r12.setEnabled(r10.getBoolean(Key.f61031f.toString(), true));     // Catch: RuntimeException -> L13
        Key r13 = Key.f61032g;     // Catch: RuntimeException -> L13
        Context r14 = r16;
        String r15 = r17;
        r3.j(r14, r15, r18, r13, r10.getInt(r13.toString(), 667));     // Catch: RuntimeException -> L13
    L19:
        Equalizer r21 = r3.d(r18);     // Catch: RuntimeException -> L13
        if (r21 == null) goto L24;
        r21.setEnabled(r10.getBoolean(Key.f61038m.toString(), true));     // Catch: RuntimeException -> L13
        int[] r110 = r3.f(r14, r15, r18, Key.f61042q);     // Catch: RuntimeException -> L13
        Intrinsics.e(r110);     // Catch: RuntimeException -> L13
        int r111 = r110.length;     // Catch: RuntimeException -> L13
    L22:
        if (r7 >= r111) goto L24;
        f61004a.k(r14, r15, r18, Key.f61042q, r110[r7], r7);     // Catch: RuntimeException -> L13
        r7 = r7 + 1;     // Catch: RuntimeException -> L13
        r14 = r16;
        r15 = r17;
        goto L22
    L18:
        r14 = r16;
        r15 = r17;
    L24:
        Log.v("MusicFXControlPanelEffect", "processingEnabled=true");     // Catch: RuntimeException -> L13
        r6 = true;
    L63:
        SharedPreferences.Editor r22 = r10.edit();     // Catch: RuntimeException -> L13
        r22.putBoolean(r19.toString(), r6);     // Catch: RuntimeException -> L13
        r22.apply();     // Catch: RuntimeException -> L13
        return;
    L26:
        if (r4 != ControlMode.f61022a) goto L36;
        Virtualizer r23 = r3.h(r18);     // Catch: RuntimeException -> L13
        if (r23 == null) goto L30;
        f61005b.remove(Integer.valueOf(r18), r23);     // Catch: RuntimeException -> L13
        r23.setEnabled(false);     // Catch: RuntimeException -> L13
        r23.release();     // Catch: RuntimeException -> L13
    L30:
        BassBoost r24 = r3.b(r18);     // Catch: RuntimeException -> L13
        if (r24 == null) goto L33;
        f61006c.remove(Integer.valueOf(r18), r24);     // Catch: RuntimeException -> L13
        r24.setEnabled(false);     // Catch: RuntimeException -> L13
        r24.release();     // Catch: RuntimeException -> L13
    L33:
        Equalizer r25 = r3.e(r18);     // Catch: RuntimeException -> L13
        if (r25 == null) goto L36;
        f61007d.remove(Integer.valueOf(r18), r25);     // Catch: RuntimeException -> L13
        r25.setEnabled(false);     // Catch: RuntimeException -> L13
        r25.release();     // Catch: RuntimeException -> L13
    L36:
        Log.v("MusicFXControlPanelEffect", "processingEnabled=false");     // Catch: RuntimeException -> L13
        goto L63
    L38:
        if (r4 == ControlMode.f61022a) goto L40;
    L62:
        r6 = r20;
        goto L63
    L40:
        if (r10.getBoolean(r5.toString(), false) != true) goto L62;
        int r26 = WhenMappings.f61052a[r19.ordinal()];     // Catch: RuntimeException -> L13
        if (r26 == 1) goto L62;
        if (r26 != 2) goto L46;
        Virtualizer r27 = r3.g(r18);     // Catch: RuntimeException -> L13
        if (r27 == null) goto L62;
        r27.setEnabled(r20);     // Catch: RuntimeException -> L13
        r6 = r27.getEnabled();     // Catch: RuntimeException -> L13
        goto L63
    L46:
        if (r26 != 3) goto L48;
        BassBoost r28 = r3.a(r18);     // Catch: RuntimeException -> L13
        if (r28 == null) goto L62;
        r28.setEnabled(r20);     // Catch: RuntimeException -> L13
        r6 = r28.getEnabled();     // Catch: RuntimeException -> L13
        goto L63
    L48:
        if (r26 != 4) goto L50;
        Equalizer r29 = r3.d(r18);     // Catch: RuntimeException -> L13
        if (r29 == null) goto L62;
        r29.setEnabled(r20);     // Catch: RuntimeException -> L13
        r6 = r29.getEnabled();     // Catch: RuntimeException -> L13
        goto L63
    L50:
        if (r26 == 5) goto L62;
        Log.e("MusicFXControlPanelEffect", "Unknown/unsupported key " + r19);     // Catch: RuntimeException -> L13
        return;
    L13:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "setParameterBoolean: " + r19 + "; " + r20 + "; " + e);
    }

    public final ControlMode c(int r3) {
        if (r3 != (-4)) goto L7;
        return ControlMode.f61023b;
    L7:
        return ControlMode.f61022a;
    }

    public final int[] f(Context r5, String r6, int r7, Key r8) {
        Intrinsics.h(r5, "context");
        Intrinsics.h(r8, "key");
        SharedPreferences r9 = r5.getSharedPreferences(r6, 0);
    L7:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "getParameterIntArray: " + r8 + "; " + e);
        return null;
    L4:
        switch(WhenMappings.f61052a[r8.ordinal()]) {
            case 8: goto L10;
            case 9: goto L5;
            case 10: goto L10;
            case 11: goto L10;
            case 12: goto L10;
            case 13: goto L5;
            case 14: goto L5;
            case 15: goto L9;
            case 16: goto L10;
            default: goto L5;
        };     // Catch: RuntimeException -> L7
    L5:
        Log.e("MusicFXControlPanelEffect", "getParameterIntArray: Unknown/unsupported key " + r8);     // Catch: RuntimeException -> L7
        return null;
    L9:
        int[] r10 = new int[2];     // Catch: RuntimeException -> L7
    L11:
        int r3 = r10.length;     // Catch: RuntimeException -> L7
        int r4 = 0;
    L12:
        if (r4 >= r3) goto L15;
        StringBuilder r11 = new StringBuilder();     // Catch: RuntimeException -> L7
        r11.append(r8);     // Catch: RuntimeException -> L7
        r11.append(r4);     // Catch: RuntimeException -> L7
        r10[r4] = r9.getInt(r11.toString(), 0);     // Catch: RuntimeException -> L7
        r4 = r4 + 1;
        goto L12
    L15:
        return r10;
    L10:
        r10 = new int[r9.getInt(Key.f61039n.toString(), 0)];     // Catch: RuntimeException -> L7
        goto L11
    }

    public final void j(Context r9, String r10, int r11, Key r12, int r13) {
        Intrinsics.h(r9, "context");
        Intrinsics.h(r12, "key");
        k(r9, r10, r11, r12, r13, f61021r);
    }

    public final void k(Context r17, String r18, int r19, Key r20, int r21, int r22) {
        Intrinsics.h(r17, "context");
        Intrinsics.h(r20, "key");
        String r7 = r20.toString();
        SharedPreferences r3 = r17.getSharedPreferences(r18, 0);     // Catch: RuntimeException -> L10
        SharedPreferences.Editor r9 = r3.edit();     // Catch: RuntimeException -> L10
        if (c(r19) != ControlMode.f61022a) goto L48;
        switch(WhenMappings.f61052a[r20.ordinal()]) {
            case 6: goto L44;
            case 7: goto L41;
            case 8: goto L35;
            case 9: goto L18;
            case 10: goto L13;
            case 11: goto L13;
            case 12: goto L13;
            case 13: goto L15;
            default: goto L8;
        };     // Catch: RuntimeException -> L10
    L8:
        Log.e("MusicFXControlPanelEffect", "setParameterInt: Unknown/unsupported key " + r20);     // Catch: RuntimeException -> L10
        return;
    L15:
        int r4 = r21;
    L70:
        r9.putInt(r7, r4);     // Catch: RuntimeException -> L10
        r9.apply();     // Catch: RuntimeException -> L10
        return;
    L18:
        Equalizer r5 = d(r19);     // Catch: RuntimeException -> L10
        if (r5 == null) goto L15;
        short r10 = (short) r21;     // Catch: RuntimeException -> L10
        int r11 = r3.getInt(Key.f61039n.toString(), 5);     // Catch: RuntimeException -> L10
        int r12 = r3.getInt(Key.f61043r.toString(), 0);     // Catch: RuntimeException -> L10
        if (r10 >= r12) goto L23;
        r5.usePreset(r10);     // Catch: RuntimeException -> L10
        r4 = r5.getCurrentPreset();     // Catch: RuntimeException -> L10
    L31:
        short r8 = 0;
    L32:
        if (r8 >= r11) goto L70;
        short r13 = r5.getBandLevel(r8);     // Catch: RuntimeException -> L10
        Key r14 = Key.f61042q;     // Catch: RuntimeException -> L10
        StringBuilder r15 = new StringBuilder();     // Catch: RuntimeException -> L10
        r15.append(r14);     // Catch: RuntimeException -> L10
        r15.append(r8);     // Catch: RuntimeException -> L10
        r9.putInt(r15.toString(), r13);     // Catch: RuntimeException -> L10
        r8 = (short) (r8 + 1);     // Catch: RuntimeException -> L10
        goto L32
    L23:
        short[] r16 = Arrays.copyOf(f61012i, r11);     // Catch: RuntimeException -> L10
        Intrinsics.g(r16, "copyOf(...)");     // Catch: RuntimeException -> L10
        short[] r110 = Arrays.copyOf(f61013j, r11);     // Catch: RuntimeException -> L10
        Intrinsics.g(r110, "copyOf(...)");     // Catch: RuntimeException -> L10
        short r111 = 0;
    L24:
        if (r111 >= r11) goto L30;
        if (r10 != r12) goto L28;
        Key r23 = Key.f61048w;     // Catch: RuntimeException -> L10
        StringBuilder r112 = new StringBuilder();     // Catch: RuntimeException -> L10
        r112.append(r23);     // Catch: RuntimeException -> L10
        r112.append(r111);     // Catch: RuntimeException -> L10
        int r24 = r3.getInt(r112.toString(), r16[r111]);     // Catch: RuntimeException -> L10
    L29:
        r5.setBandLevel(r111, (short) r24);     // Catch: RuntimeException -> L10
        r111 = (short) (r111 + 1);     // Catch: RuntimeException -> L10
        r10 = r10;
        goto L24
    L28:
        Key r25 = Key.f61045t;     // Catch: RuntimeException -> L10
        StringBuilder r113 = new StringBuilder();     // Catch: RuntimeException -> L10
        r113.append(r25);     // Catch: RuntimeException -> L10
        r113.append(r111);     // Catch: RuntimeException -> L10
        r24 = r3.getInt(r113.toString(), r110[r111]);     // Catch: RuntimeException -> L10
        goto L29
    L30:
        r4 = r21;
        goto L31
    L41:
        BassBoost r6 = a(r19);     // Catch: RuntimeException -> L10
        if (r6 == null) goto L15;
        r6.setStrength((short) r21);     // Catch: RuntimeException -> L10
        r4 = r6.getRoundedStrength();     // Catch: RuntimeException -> L10
        goto L70
    L44:
        Virtualizer r26 = g(r19);     // Catch: RuntimeException -> L10
        if (r26 == null) goto L15;
        r26.setStrength((short) r21);     // Catch: RuntimeException -> L10
        r4 = r26.getRoundedStrength();     // Catch: RuntimeException -> L10
        goto L70
    L13:
        if (r22 == f61021r) goto L17;
        r7 = r7 + ((short) r22);     // Catch: RuntimeException -> L10
        goto L15
    L17:
        throw new IllegalArgumentException("Dummy arg passed.");     // Catch: RuntimeException -> L10
    L35:
        if (r22 == f61021r) goto L40;
        short r27 = (short) r22;     // Catch: RuntimeException -> L10
        r7 = r7 + r27;     // Catch: RuntimeException -> L10
        Equalizer r28 = d(r19);     // Catch: RuntimeException -> L10
        if (r28 == null) goto L15;
        r28.setBandLevel(r27, (short) r21);     // Catch: RuntimeException -> L10
        short r29 = r28.getBandLevel(r27);     // Catch: RuntimeException -> L10
        Key r30 = Key.f61045t;     // Catch: RuntimeException -> L10
        StringBuilder r114 = new StringBuilder();     // Catch: RuntimeException -> L10
        r114.append(r30);     // Catch: RuntimeException -> L10
        r114.append(r27);     // Catch: RuntimeException -> L10
        r9.putInt(r114.toString(), r29);     // Catch: RuntimeException -> L10
        r4 = r29;
        goto L70
    L40:
        throw new IllegalArgumentException("Dummy arg passed.");     // Catch: RuntimeException -> L10
    L48:
        switch(WhenMappings.f61052a[r20.ordinal()]) {
            case 6: goto L15;
            case 7: goto L15;
            case 8: goto L66;
            case 9: goto L56;
            case 10: goto L52;
            case 11: goto L52;
            case 12: goto L52;
            case 13: goto L15;
            case 14: goto L15;
            default: goto L49;
        };     // Catch: RuntimeException -> L10
    L49:
        Log.e("MusicFXControlPanelEffect", "setParameterInt: Unknown/unsupported key " + r20);     // Catch: RuntimeException -> L10
        return;
    L56:
        short r31 = (short) r21;     // Catch: RuntimeException -> L10
        int r32 = r3.getInt(Key.f61039n.toString(), 5);     // Catch: RuntimeException -> L10
        short r115 = 0;
        int r116 = r3.getInt(Key.f61043r.toString(), 0);     // Catch: RuntimeException -> L10
        Object[] r117 = Arrays.copyOf(f61014k, r32);     // Catch: RuntimeException -> L10
        Intrinsics.g(r117, "copyOf(...)");     // Catch: RuntimeException -> L10
        short[][] r118 = (short[][]) r117;     // Catch: RuntimeException -> L10
        short[] r119 = Arrays.copyOf(f61012i, r32);     // Catch: RuntimeException -> L10
        Intrinsics.g(r119, "copyOf(...)");     // Catch: RuntimeException -> L10
        short[] r120 = Arrays.copyOf(f61013j, r32);     // Catch: RuntimeException -> L10
        Intrinsics.g(r120, "copyOf(...)");     // Catch: RuntimeException -> L10
    L57:
        if (r115 >= r32) goto L15;
        if (r31 >= r116) goto L61;
        String r33 = Key.f61047v + r31 + "_" + r115;     // Catch: RuntimeException -> L10
        short[] r121 = r118[r31];     // Catch: RuntimeException -> L10
        Intrinsics.e(r121);     // Catch: RuntimeException -> L10
        int r34 = r3.getInt(r33, r121[r115]);     // Catch: RuntimeException -> L10
    L60:
        short r35 = (short) r34;     // Catch: RuntimeException -> L10
        Key r122 = Key.f61042q;     // Catch: RuntimeException -> L10
        SharedPreferences r123 = r3;
        StringBuilder r36 = new StringBuilder();     // Catch: RuntimeException -> L10
        r36.append(r122);     // Catch: RuntimeException -> L10
        r36.append(r115);     // Catch: RuntimeException -> L10
        r9.putInt(r36.toString(), r35);     // Catch: RuntimeException -> L10
        r115 = (short) (r115 + 1);     // Catch: RuntimeException -> L10
        r3 = r123;
        goto L57
    L61:
        if (r31 != r116) goto L63;
        Key r37 = Key.f61048w;     // Catch: RuntimeException -> L10
        StringBuilder r124 = new StringBuilder();     // Catch: RuntimeException -> L10
        r124.append(r37);     // Catch: RuntimeException -> L10
        r124.append(r115);     // Catch: RuntimeException -> L10
        r34 = r3.getInt(r124.toString(), r119[r115]);     // Catch: RuntimeException -> L10
        goto L60
    L63:
        Key r38 = Key.f61045t;     // Catch: RuntimeException -> L10
        StringBuilder r125 = new StringBuilder();     // Catch: RuntimeException -> L10
        r125.append(r38);     // Catch: RuntimeException -> L10
        r125.append(r115);     // Catch: RuntimeException -> L10
        r34 = r3.getInt(r125.toString(), r120[r115]);     // Catch: RuntimeException -> L10
        goto L60
    L52:
        if (r22 == f61021r) goto L55;
        r7 = r7 + ((short) r22);     // Catch: RuntimeException -> L10
        goto L15
    L55:
        throw new IllegalArgumentException("Dummy arg passed.");     // Catch: RuntimeException -> L10
    L66:
        if (r22 == f61021r) goto L69;
        short r39 = (short) r22;     // Catch: RuntimeException -> L10
        r7 = r7 + r39;     // Catch: RuntimeException -> L10
        Key r40 = Key.f61045t;     // Catch: RuntimeException -> L10
        StringBuilder r41 = new StringBuilder();     // Catch: RuntimeException -> L10
        r41.append(r40);     // Catch: RuntimeException -> L10
        r41.append(r39);     // Catch: RuntimeException -> L10
        r9.putInt(r41.toString(), r21);     // Catch: RuntimeException -> L10
        goto L15
    L69:
        throw new IllegalArgumentException("Dummy arg passed.");     // Catch: RuntimeException -> L10
    L10:
        e = move-exception;
        Log.e("MusicFXControlPanelEffect", "setParameterInt: " + r20 + "; " + r21 + "; " + r22 + "; " + e);
    }
}
