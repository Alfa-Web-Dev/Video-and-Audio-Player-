package com.google.android.gms.cast.internal;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.google.android.gms.cast.AdBreakStatus;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaLiveSeekableRange;
import com.google.android.gms.cast.MediaLoadRequestData;
import com.google.android.gms.cast.MediaQueueItem;
import com.google.android.gms.cast.MediaSeekOptions;
import com.google.android.gms.cast.MediaStatus;
import com.google.android.gms.cast.RemoteMediaPlayer;
import com.google.android.gms.cast.TextTrackStyle;
import com.google.android.gms.cast.internal.media.MediaCommon;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.jaudiotagger.tag.id3.ID3v24Frames;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaq extends zzd {
    public static final String zzb = null;

    @VisibleForTesting
    final zzav zzc;

    @VisibleForTesting
    final zzav zzd;

    @VisibleForTesting
    final zzav zze;

    @VisibleForTesting
    final zzav zzf;

    @VisibleForTesting
    final zzav zzg;

    @VisibleForTesting
    final zzav zzh;

    @VisibleForTesting
    final zzav zzi;

    @VisibleForTesting
    final zzav zzj;

    @VisibleForTesting
    final zzav zzk;

    @VisibleForTesting
    final zzav zzl;

    @VisibleForTesting
    final zzav zzm;

    @VisibleForTesting
    final zzav zzn;

    @VisibleForTesting
    final zzav zzo;

    @VisibleForTesting
    final zzav zzp;

    @VisibleForTesting
    final zzav zzq;

    @VisibleForTesting
    final zzav zzr;

    @VisibleForTesting
    final zzav zzs;

    @VisibleForTesting
    final zzav zzt;

    @VisibleForTesting
    final zzav zzu;
    private long zzv;

    @Nullable
    private MediaStatus zzw;

    @Nullable
    private Long zzx;
    private zzan zzy;
    private int zzz;

    static {
        int r3 = CastUtils.zza;
        zzb = "urn:x-cast:com.google.cast.media";
    }

    public zzaq(@Nullable String r21) {
        super(zzb, "MediaControlChannel", null);
        this.zzz = -1;
        zzav r3 = new zzav(86400000);
        this.zzc = r3;
        zzav r4 = new zzav(86400000);
        this.zzd = r4;
        zzav r5 = new zzav(86400000);
        this.zze = r5;
        zzav r6 = new zzav(86400000);
        this.zzf = r6;
        zzav r7 = new zzav(10000);
        this.zzg = r7;
        zzav r8 = new zzav(86400000);
        this.zzh = r8;
        zzav r9 = new zzav(86400000);
        this.zzi = r9;
        zzav r10 = new zzav(86400000);
        this.zzj = r10;
        zzav r11 = new zzav(86400000);
        this.zzk = r11;
        zzav r12 = new zzav(86400000);
        this.zzl = r12;
        zzav r13 = new zzav(86400000);
        this.zzm = r13;
        zzav r14 = new zzav(86400000);
        this.zzn = r14;
        zzav r15 = new zzav(86400000);
        this.zzo = r15;
        zzav r16 = new zzav(86400000);
        this.zzp = r16;
        zzav r17 = new zzav(86400000);
        this.zzq = r17;
        zzav r18 = new zzav(86400000);
        this.zzs = r18;
        this.zzr = new zzav(86400000);
        zzav r19 = new zzav(86400000);
        this.zzt = r19;
        zzav r110 = new zzav(86400000);
        this.zzu = r110;
        zzc(r3);
        zzc(r4);
        zzc(r5);
        zzc(r6);
        zzc(r7);
        zzc(r8);
        zzc(r9);
        zzc(r10);
        zzc(r11);
        zzc(r12);
        zzc(r13);
        zzc(r14);
        zzc(r15);
        zzc(r16);
        zzc(r17);
        zzc(r18);
        zzc(r18);
        zzc(r19);
        zzc(r110);
        zzT();
    }

    static /* bridge */ /* synthetic */ zzan zzM(zzaq r3) {
        return r3.zzy;
    }

    static /* bridge */ /* synthetic */ void zzN(zzaq r3, Long r4) {
        r3.zzx = null;
    }

    private final long zzR(double r6, long r8, long r10) {
        long r3 = SystemClock.elapsedRealtime() - this.zzv;
        if (r3 >= 0) goto L6;
        r3 = 0;
    L6:
        if (r3 != 0) goto L8;
        return r8;
    L8:
        long r9 = r8 + ((long) (r3 * r6));
        if (r10 <= 0) goto L14;
        if (r9 <= r10) goto L14;
        return r10;
    L14:
        if (r9 < 0) goto L16;
        return r9;
    L16:
        return 0;
    }

    private static zzap zzS(JSONObject r4) {
        MediaError r3 = MediaError.zza(r4);
        zzap r5 = new zzap();
        int r6 = CastUtils.zza;
        if (r4.has("customData") == false) goto L5;
        JSONObject r7 = r4.optJSONObject("customData");
    L6:
        r5.zza = r7;
        r5.zzb = r3;
        return r5;
    L5:
        r7 = null;
        goto L6
    }

    private final void zzT() {
        this.zzv = 0;
        this.zzw = null;
        Iterator r3 = zza().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((zzav) r3.next()).zzc(2002);
        goto L4
    }

    private final void zzU(JSONObject r3, String r4) {
        if (r3.has("sequenceNumber") == false) goto L6;
        this.zzz = r3.optInt("sequenceNumber", -1);
        return;
    L6:
        this.zza.w(r4.concat(" message is missing a sequence number."), new Object[0]);
    }

    private final void zzV() {
        zzan r3 = this.zzy;
        if (r3 == null) goto L6;
        r3.zzc();
        return;
    }

    private final void zzW() {
        zzan r3 = this.zzy;
        if (r3 == null) goto L6;
        r3.zzd();
        return;
    }

    private final void zzX() {
        zzan r3 = this.zzy;
        if (r3 == null) goto L6;
        r3.zzk();
        return;
    }

    private final void zzY() {
        zzan r3 = this.zzy;
        if (r3 == null) goto L6;
        r3.zzm();
        return;
    }

    private final boolean zzZ() {
        if (this.zzz == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Nullable
    private static int[] zzaa(JSONArray r3) throws JSONException {
        if (r3 != null) goto L5;
        return null;
    L5:
        int[] r4 = new int[r3.length()];
        int r5 = 0;
    L7:
        if (r5 >= r3.length()) goto L9;
        r4[r5] = r3.getInt(r5);
        r5 = r5 + 1;
        goto L7
    L9:
        return r4;
    }

    static /* bridge */ /* synthetic */ int zzi(zzaq r3) {
        return r3.zzz;
    }

    public final long zzA(zzat r15, int r16, long r17, @Nullable MediaQueueItem[] r19, int r20, @Nullable Boolean r21, @Nullable Integer r22, @Nullable JSONObject r23) throws IllegalArgumentException, IllegalStateException, zzao {
        if (r17 != (-1)) goto L5;
    L9:
        JSONObject r8 = new JSONObject();
        long r9 = zzd();
        r8.put("requestId", r9);     // Catch: JSONException -> L37
        r8.put("type", "QUEUE_UPDATE");     // Catch: JSONException -> L37
        r8.put("mediaSessionId", zzn());     // Catch: JSONException -> L37
        if (r16 == 0) goto L13;
        r8.put("currentItemId", r16);     // Catch: JSONException -> L37
    L13:
        if (r20 == 0) goto L15;
        r8.put("jump", r20);     // Catch: JSONException -> L37
    L15:
        if (r19 != null) goto L17;
    L23:
        if (r21 == null) goto L25;
        r8.put("shuffle", r21);     // Catch: JSONException -> L37
    L25:
        String r3 = MediaCommon.zza(r22);     // Catch: JSONException -> L37
        if (r3 == null) goto L28;
        r8.put("repeatMode", r3);     // Catch: JSONException -> L37
    L28:
        if (r17 == (-1)) goto L30;
        r8.put("currentTime", CastUtils.millisecToSec(r17));     // Catch: JSONException -> L37
    L30:
        if (r23 == null) goto L33;
        r8.put("customData", r23);     // Catch: JSONException -> L37
    L33:
        if (zzZ() == false) goto L35;
        r8.put("sequenceNumber", this.zzz);     // Catch: JSONException -> L37
        goto L35
    L17:
        if (r19.length <= 0) goto L23;
        JSONArray r4 = new JSONArray();     // Catch: JSONException -> L37
        int r5 = 0;
    L20:
        if (r5 >= r19.length) goto L22;
        r4.put(r5, r19[r5].toJson());     // Catch: JSONException -> L37
        r5 = r5 + 1;     // Catch: JSONException -> L37
        goto L20
    L22:
        r8.put("items", r4);     // Catch: JSONException -> L37
    L35:
        zzg(r8.toString(), r9, null);
        this.zzn.zzb(r9, new zzam(this, r15));
        return r9;
    L5:
        if (r17 >= 0) goto L9;
        throw new IllegalArgumentException("playPosition cannot be negative: " + r17);
    }

    public final long zzB(zzat r8) throws IllegalStateException {
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L8
        r3.put("type", "GET_STATUS");     // Catch: JSONException -> L8
        MediaStatus r5 = this.zzw;     // Catch: JSONException -> L8
        if (r5 == null) goto L6;
        r3.put("mediaSessionId", r5.zzb());     // Catch: JSONException -> L8
    L6:
        zzg(r3.toString(), r4, null);
        this.zzj.zzb(r4, r8);
        return r4;
    }

    public final long zzC(zzat r9, MediaSeekOptions r10) throws IllegalStateException, zzao {
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        if (r10.isSeekToInfinite() == false) goto L5;
        long r5 = 4294967296000L;
    L19:
        r3.put("requestId", r4);     // Catch: JSONException -> L18
        r3.put("type", ID3v24Frames.FRAME_ID_SEEK);     // Catch: JSONException -> L18
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L18
        r3.put("currentTime", CastUtils.millisecToSec(r5));     // Catch: JSONException -> L18
        if (r10.getResumeState() != 1) goto L11;
        r3.put("resumeState", "PLAYBACK_START");     // Catch: JSONException -> L18
    L14:
        if (r10.getCustomData() == null) goto L16;
        r3.put("customData", r10.getCustomData());     // Catch: JSONException -> L18
        goto L16
    L11:
        if (r10.getResumeState() != 2) goto L14;
        r3.put("resumeState", "PLAYBACK_PAUSE");     // Catch: JSONException -> L18
    L16:
        zzg(r3.toString(), r4, null);
        this.zzx = Long.valueOf(r5);
        this.zzg.zzb(r4, new zzal(this, r9));
        return r4;
    L5:
        r5 = r10.getPosition();
        goto L19
    }

    public final long zzD(zzat r8, long[] r9) throws IllegalStateException, zzao {
        if (r9 == null) goto L12;
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L13
        r3.put("type", "EDIT_TRACKS_INFO");     // Catch: JSONException -> L13
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L13
        JSONArray r5 = new JSONArray();     // Catch: JSONException -> L13
        int r6 = 0;
    L6:
        if (r6 >= r9.length) goto L8;
        r5.put(r6, r9[r6]);     // Catch: JSONException -> L13
        r6 = r6 + 1;     // Catch: JSONException -> L13
        goto L6
    L8:
        r3.put("activeTrackIds", r5);     // Catch: JSONException -> L13
    L9:
        zzg(r3.toString(), r4, null);
        this.zzk.zzb(r4, r8);
        return r4;
    L12:
        throw new IllegalArgumentException("trackIds cannot be null");
    }

    public final long zzE(zzat r6, double r7, @Nullable JSONObject r9) throws IllegalStateException, zzao {
        if (this.zzw == null) goto L11;
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L12
        r3.put("type", "SET_PLAYBACK_RATE");     // Catch: JSONException -> L12
        r3.put("playbackRate", r7);     // Catch: JSONException -> L12
        Preconditions.checkNotNull(this.zzw, "mediaStatus should not be null");     // Catch: JSONException -> L12
        r3.put("mediaSessionId", this.zzw.zzb());     // Catch: JSONException -> L12
        if (r9 == null) goto L8;
        r3.put("customData", r9);     // Catch: JSONException -> L12
    L8:
        zzg(r3.toString(), r4, null);
        this.zzt.zzb(r4, r6);
        return r4;
    L11:
        throw new zzao();
    }

    public final long zzF(zzat r7, boolean r8, @Nullable JSONObject r9) throws IllegalStateException, zzao {
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L8
        r3.put("type", "SET_VOLUME");     // Catch: JSONException -> L8
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L8
        JSONObject r5 = new JSONObject();     // Catch: JSONException -> L8
        r5.put("muted", r8);     // Catch: JSONException -> L8
        r3.put(MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, r5);     // Catch: JSONException -> L8
        if (r9 == null) goto L6;
        r3.put("customData", r9);     // Catch: JSONException -> L8
    L6:
        zzg(r3.toString(), r4, null);
        this.zzi.zzb(r4, r7);
        return r4;
    }

    public final long zzG(zzat r7, double r8, @Nullable JSONObject r10) throws IllegalStateException, zzao, IllegalArgumentException {
        if (Double.isInfinite(r8) == true) goto L13;
        if (Double.isNaN(r8) == true) goto L13;
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L14
        r3.put("type", "SET_VOLUME");     // Catch: JSONException -> L14
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L14
        JSONObject r5 = new JSONObject();     // Catch: JSONException -> L14
        r5.put("level", r8);     // Catch: JSONException -> L14
        r3.put(MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, r5);     // Catch: JSONException -> L14
        if (r10 == null) goto L10;
        r3.put("customData", r10);     // Catch: JSONException -> L14
    L10:
        zzg(r3.toString(), r4, null);
        this.zzh.zzb(r4, r7);
        return r4;
    L13:
        throw new IllegalArgumentException("Volume cannot be " + r8);
    }

    public final long zzH(zzat r6, TextTrackStyle r7) throws IllegalStateException, zzao {
        if (r7 == null) goto L8;
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L9
        r3.put("type", "EDIT_TRACKS_INFO");     // Catch: JSONException -> L9
        r3.put("textTrackStyle", r7.zza());     // Catch: JSONException -> L9
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L9
    L5:
        zzg(r3.toString(), r4, null);
        this.zzl.zzb(r4, r6);
        return r4;
    L8:
        throw new IllegalArgumentException("trackStyle cannot be null");
    }

    public final long zzI(zzat r8) throws IllegalStateException, zzao {
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L5
        r3.put("type", "SKIP_AD");     // Catch: JSONException -> L5
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L5
    L7:
        zzg(r3.toString(), r4, null);
        this.zzu.zzb(r4, r8);
        return r4;
    L5:
        e = move-exception;
        this.zza.w(String.format(Locale.ROOT, "Error creating SkipAd message: %s", new Object[]{e.getMessage()}), new Object[0]);
        goto L7
    }

    public final long zzJ(zzat r7, @Nullable JSONObject r8) throws IllegalStateException, zzao {
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L8
        r3.put("type", "STOP");     // Catch: JSONException -> L8
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L8
        if (r8 == null) goto L6;
        r3.put("customData", r8);     // Catch: JSONException -> L8
    L6:
        zzg(r3.toString(), r4, null);
        this.zzf.zzb(r4, r7);
        return r4;
    }

    @Nullable
    public final MediaInfo zzK() {
        MediaStatus r3 = this.zzw;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getMediaInfo();
    }

    @Nullable
    public final MediaStatus zzL() {
        return this.zzw;
    }

    public final void zzO(String r11) {
        this.zza.d("message received: %s", new Object[]{r11});
        JSONObject r3 = new JSONObject(r11);     // Catch: JSONException -> L15
        String r4 = r3.getString("type");     // Catch: JSONException -> L15
        long r5 = r3.optLong("requestId", -1);     // Catch: JSONException -> L15
        int r9 = 0;
        switch(r4.hashCode()) {
            case -1830647528: goto L138;
            case -1790231854: goto L128;
            case -1125000185: goto L121;
            case -262628938: goto L117;
            case 66247144: goto L106;
            case 154411710: goto L77;
            case 431600379: goto L70;
            case 823510221: goto L18;
            case 2107149050: goto L8;
            default: goto L172;
        };
    L172:
        return;
    L8:
        if (r4.equals("QUEUE_ITEM_IDS") == false) goto L163;
        this.zzq.zzd(r5, 0, null);     // Catch: JSONException -> L15
        zzU(r3, "QUEUE_ITEM_IDS");     // Catch: JSONException -> L15
        if (this.zzy == null) goto L154;
        int[] r6 = zzaa(r3.getJSONArray("itemIds"));     // Catch: JSONException -> L15
        if (r6 == null) goto L155;
        this.zzy.zze(r6);     // Catch: JSONException -> L15
        return;
    L155:
        return;
    L154:
        return;
    L163:
        return;
    L18:
        if (r4.equals("MEDIA_STATUS") == false) goto L164;
        JSONArray r7 = r3.getJSONArray("status");     // Catch: JSONException -> L15
        if (r7.length() <= 0) goto L63;
        JSONObject r8 = r7.getJSONObject(0);     // Catch: JSONException -> L15
        boolean r10 = this.zzc.zzf(r5);     // Catch: JSONException -> L15
        int r12 = 1;
        if (this.zzh.zze() == false) goto L26;
        if (this.zzh.zzf(r5) == true) goto L26;
    L31:
        if (r10 == true) goto L36;
        MediaStatus r13 = this.zzw;     // Catch: JSONException -> L15
        if (r13 == null) goto L36;
        int r14 = r13.zza(r8, r12);     // Catch: JSONException -> L15
    L38:
        if ((r14 & 1) == 0) goto L41;
        this.zzv = SystemClock.elapsedRealtime();     // Catch: JSONException -> L15
        this.zzz = -1;     // Catch: JSONException -> L15
        zzY();     // Catch: JSONException -> L15
    L41:
        if ((r14 & 2) == 0) goto L44;
        this.zzv = SystemClock.elapsedRealtime();     // Catch: JSONException -> L15
        zzY();     // Catch: JSONException -> L15
    L44:
        if ((r14 & 128) == 0) goto L47;
        this.zzv = SystemClock.elapsedRealtime();     // Catch: JSONException -> L15
    L47:
        if ((r14 & 4) == 0) goto L50;
        zzV();     // Catch: JSONException -> L15
    L50:
        if ((r14 & 8) == 0) goto L53;
        zzX();     // Catch: JSONException -> L15
    L53:
        if ((r14 & 16) == 0) goto L56;
        zzW();     // Catch: JSONException -> L15
    L56:
        if ((r14 & 32) == 0) goto L61;
        this.zzv = SystemClock.elapsedRealtime();     // Catch: JSONException -> L15
        zzan r15 = this.zzy;     // Catch: JSONException -> L15
        if (r15 == null) goto L61;
        r15.zza();     // Catch: JSONException -> L15
    L61:
        if ((r14 & 64) == 0) goto L64;
        this.zzv = SystemClock.elapsedRealtime();     // Catch: JSONException -> L15
        zzY();     // Catch: JSONException -> L15
    L64:
        Iterator r16 = zza().iterator();     // Catch: JSONException -> L15
    L66:
        if (r16.hasNext() == false) goto L160;
        ((zzav) r16.next()).zzd(r5, 0, null);     // Catch: JSONException -> L15
        goto L66
    L160:
        return;
    L36:
        this.zzw = new MediaStatus(r8);     // Catch: JSONException -> L15
        this.zzv = SystemClock.elapsedRealtime();     // Catch: JSONException -> L15
        r14 = 127;
    L26:
        if (this.zzi.zze() == true) goto L28;
    L30:
        r12 = 0;
        goto L31
    L28:
        if (this.zzi.zzf(r5) == true) goto L30;
    L63:
        this.zzw = null;     // Catch: JSONException -> L15
        zzY();     // Catch: JSONException -> L15
        zzV();     // Catch: JSONException -> L15
        zzX();     // Catch: JSONException -> L15
        zzW();     // Catch: JSONException -> L15
        goto L64
    L164:
        return;
    L70:
        if (r4.equals(MediaError.ERROR_TYPE_INVALID_PLAYER_STATE) == false) goto L165;
        this.zza.w("received unexpected error: Invalid Player State.", new Object[0]);     // Catch: JSONException -> L15
        Iterator r17 = zza().iterator();     // Catch: JSONException -> L15
    L73:
        if (r17.hasNext() == false) goto L161;
        ((zzav) r17.next()).zzd(r5, 2100, zzS(r3));     // Catch: JSONException -> L15
        goto L73
    L161:
        return;
    L165:
        return;
    L77:
        if (r4.equals("QUEUE_CHANGE") == false) goto L166;
        this.zzs.zzd(r5, 0, null);     // Catch: JSONException -> L15
        zzU(r3, "QUEUE_CHANGE");     // Catch: JSONException -> L15
        if (this.zzy == null) goto L156;
        String r18 = r3.getString("changeType");     // Catch: JSONException -> L15
        int[] r19 = zzaa(r3.getJSONArray("itemIds"));     // Catch: JSONException -> L15
        int r20 = r3.optInt("insertBefore", 0);     // Catch: JSONException -> L15
        if (r19 != null) goto L83;
        return;
    L83:
        switch(r18.hashCode()) {
            case -2130463047: goto L102;
            case -1881281404: goto L98;
            case -1785516855: goto L90;
            case 1122976047: goto L86;
            default: goto L153;
        };
    L153:
        return;
    L86:
        if (r18.equals("ITEMS_CHANGE") == false) goto L149;
        this.zzy.zzj(r19);     // Catch: JSONException -> L15
        return;
    L149:
        return;
    L90:
        if (r18.equals("UPDATE") == false) goto L150;
        int[] r21 = zzaa(r3.getJSONArray("itemIds"));     // Catch: JSONException -> L15
        Preconditions.checkNotNull(r21, "A list of item IDs is expected in a QUEUE UPDATE message.");     // Catch: JSONException -> L15
        JSONArray r22 = r3.optJSONArray("reorderItemIds");     // Catch: JSONException -> L15
        if (r22 == null) goto L95;
        List r23 = CastUtils.zzd(r21);     // Catch: JSONException -> L15
        int r24 = r3.optInt("insertBefore", 0);     // Catch: JSONException -> L15
        this.zzy.zzi(r23, CastUtils.zzd((int[]) Preconditions.checkNotNull(zzaa(r22))), r24);     // Catch: JSONException -> L15
        return;
    L95:
        this.zzy.zze(r21);     // Catch: JSONException -> L15
        return;
    L150:
        return;
    L98:
        if (r18.equals("REMOVE") == false) goto L151;
        this.zzy.zzh(r19);     // Catch: JSONException -> L15
        return;
    L151:
        return;
    L102:
        if (r18.equals("INSERT") == false) goto L152;
        this.zzy.zzf(r19, r20);     // Catch: JSONException -> L15
        return;
    L152:
        return;
    L156:
        return;
    L166:
        return;
    L106:
        if (r4.equals(MediaError.ERROR_TYPE_ERROR) == false) goto L167;
        Iterator r25 = zza().iterator();     // Catch: JSONException -> L15
    L109:
        if (r25.hasNext() == false) goto L112;
        ((zzav) r25.next()).zzd(r5, 2100, zzS(r3));     // Catch: JSONException -> L15
        goto L109
    L112:
        if (this.zzy == null) goto L158;
        this.zzy.zzb(MediaError.zza(r3));     // Catch: JSONException -> L15
        return;
    L158:
        return;
    L167:
        return;
    L117:
        if (r4.equals(MediaError.ERROR_TYPE_LOAD_FAILED) == false) goto L168;
        this.zzc.zzd(r5, 2100, zzS(r3));     // Catch: JSONException -> L15
        return;
    L168:
        return;
    L121:
        if (r4.equals("INVALID_REQUEST") == false) goto L169;
        this.zza.w("received unexpected error: Invalid Request.", new Object[0]);     // Catch: JSONException -> L15
        Iterator r26 = zza().iterator();     // Catch: JSONException -> L15
    L124:
        if (r26.hasNext() == false) goto L162;
        ((zzav) r26.next()).zzd(r5, 2001, zzS(r3));     // Catch: JSONException -> L15
        goto L124
    L162:
        return;
    L169:
        return;
    L128:
        if (r4.equals("QUEUE_ITEMS") == false) goto L170;
        this.zzr.zzd(r5, 0, null);     // Catch: JSONException -> L15
        zzU(r3, "QUEUE_ITEMS");     // Catch: JSONException -> L15
        if (this.zzy == null) goto L159;
        JSONArray r27 = r3.getJSONArray("items");     // Catch: JSONException -> L15
        MediaQueueItem[] r28 = new MediaQueueItem[r27.length()];     // Catch: JSONException -> L15
    L133:
        if (r9 >= r27.length()) goto L135;
        r28[r9] = new MediaQueueItem.Builder(r27.getJSONObject(r9)).build();     // Catch: JSONException -> L15
        r9 = r9 + 1;     // Catch: JSONException -> L15
        goto L133
    L135:
        this.zzy.zzg(r28);     // Catch: JSONException -> L15
        return;
    L159:
        return;
    L170:
        return;
    L138:
        if (r4.equals(MediaError.ERROR_TYPE_LOAD_CANCELLED) == false) goto L171;
        this.zzc.zzd(r5, RemoteMediaPlayer.STATUS_CANCELED, zzS(r3));     // Catch: JSONException -> L15
        return;
    L171:
        return;
    L15:
        e = move-exception;
        this.zza.w("Message is malformed (%s); ignoring: %s", new Object[]{e.getMessage(), r11});
    }

    public final void zzP(long r4, int r6) {
        Iterator r3 = zza().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((zzav) r3.next()).zzd(r4, r6, null);
        goto L4
    }

    public final void zzQ(zzan r3) {
        this.zzy = r3;
    }

    @Override // com.google.android.gms.cast.internal.zzp
    public final void zzf() {
        zzb();
        zzT();
    }

    public final long zzj() {
        if (this.zzv == 0) goto L19;
        MediaStatus r3 = this.zzw;
        if (r3 == null) goto L19;
        AdBreakStatus r4 = r3.getAdBreakStatus();
        if (r4 != null) goto L10;
        return 0;
    L10:
        double r5 = r3.getPlaybackRate();
        if (r5 != 0.0d) goto L14;
        r5 = 1.0d;
    L14:
        if (r3.getPlayerState() == 2) goto L16;
        double r8 = 0.0d;
    L18:
        return zzR(r8, r4.getCurrentBreakClipTimeInMs(), 0);
    L16:
        r8 = r5;
    L19:
        return 0;
    }

    public final long zzk() {
        MediaStatus r3 = this.zzw;
        if (r3 != null) goto L5;
        return 0;
    L5:
        MediaLiveSeekableRange r4 = r3.getLiveSeekableRange();
        if (r4 != null) goto L8;
        return 0;
    L8:
        long r6 = r4.getEndTime();
        if (r4.isLiveDone() == false) goto L11;
        return r6;
    L11:
        return zzR(1.0d, r6, -1);
    }

    public final long zzl() {
        MediaStatus r3 = this.zzw;
        if (r3 != null) goto L5;
        return 0;
    L5:
        MediaLiveSeekableRange r4 = r3.getLiveSeekableRange();
        if (r4 != null) goto L8;
        return 0;
    L8:
        long r6 = r4.getStartTime();
        if (r4.isMovingWindow() == false) goto L12;
        r6 = zzR(1.0d, r6, -1);
    L12:
        if (r4.isLiveDone() == true) goto L14;
        return r6;
    L14:
        return Math.min(r6, r4.getEndTime());
    }

    public final long zzm() {
        MediaInfo r3 = zzK();
        if (r3 == null) goto L32;
        MediaStatus r4 = this.zzw;
        if (r4 == null) goto L32;
        Long r5 = this.zzx;
        if (r5 == null) goto L22;
        if (r5.equals(4294967296000L) == false) goto L20;
        if (this.zzw.getLiveSeekableRange() == null) goto L16;
        return Math.min(r5.longValue(), zzk());
    L16:
        if (zzo() < 0) goto L20;
        return Math.min(r5.longValue(), zzo());
    L20:
        return r5.longValue();
    L22:
        if (this.zzv != 0) goto L24;
        return 0;
    L24:
        double r6 = r4.getPlaybackRate();
        long r8 = r4.getStreamPosition();
        int r7 = r4.getPlayerState();
        if (r6 != 0.0d) goto L27;
    L31:
        return r8;
    L27:
        if (r7 != 2) goto L31;
        return zzR(r6, r8, r3.getStreamDuration());
    L32:
        return 0;
    }

    public final long zzn() throws zzao {
        MediaStatus r3 = this.zzw;
        if (r3 == null) goto L7;
        return r3.zzb();
    L7:
        throw new zzao();
    }

    public final long zzo() {
        MediaInfo r3 = zzK();
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.getStreamDuration();
    }

    public final long zzp(zzat r5, MediaLoadRequestData r6) throws IllegalStateException, IllegalArgumentException {
        if (r6.getMediaInfo() == null) goto L5;
    L9:
        JSONObject r7 = r6.toJson();
        if (r7 == null) goto L16;
        long r3 = zzd();
        r7.put("requestId", r3);     // Catch: JSONException -> L17
        r7.put("type", "LOAD");     // Catch: JSONException -> L17
    L13:
        zzg(r7.toString(), r3, null);
        this.zzc.zzb(r3, r5);
        return r3;
    L16:
        throw new IllegalArgumentException("Failed to jsonify the load request due to malformed request");
    L5:
        if (r6.getQueueData() != null) goto L9;
        throw new IllegalArgumentException("MediaInfo and MediaQueueData should not be both null");
    }

    public final long zzq(zzat r7, @Nullable JSONObject r8) throws IllegalStateException, zzao {
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L8
        r3.put("type", "PAUSE");     // Catch: JSONException -> L8
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L8
        if (r8 == null) goto L6;
        r3.put("customData", r8);     // Catch: JSONException -> L8
    L6:
        zzg(r3.toString(), r4, null);
        this.zzd.zzb(r4, r7);
        return r4;
    }

    public final long zzr(zzat r7, @Nullable JSONObject r8) throws IllegalStateException, zzao {
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L8
        r3.put("type", "PLAY");     // Catch: JSONException -> L8
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L8
        if (r8 == null) goto L6;
        r3.put("customData", r8);     // Catch: JSONException -> L8
    L6:
        zzg(r3.toString(), r4, null);
        this.zze.zzb(r4, r7);
        return r4;
    }

    public final long zzs(@Nullable String r5, @Nullable List r6) throws IllegalStateException {
        long r3 = zzd();
        JSONObject r7 = new JSONObject();
        r7.put("requestId", r3);     // Catch: JSONException -> L6
        r7.put("type", "PRECACHE");     // Catch: JSONException -> L6
        r7.put("precacheData", r5);     // Catch: JSONException -> L6
    L4:
        zzg(r7.toString(), r3, null);
        return r3;
    }

    public final long zzt(zzat r7, int r8, int r9, int r10) throws zzao, IllegalArgumentException {
        if (r9 <= 0) goto L6;
        if (r10 != 0) goto L6;
        r10 = 0;
    L8:
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L18
        r3.put("type", "QUEUE_GET_ITEM_RANGE");     // Catch: JSONException -> L18
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L18
        r3.put("itemId", r8);     // Catch: JSONException -> L18
        if (r9 <= 0) goto L12;
        r3.put("nextCount", r9);     // Catch: JSONException -> L18
    L12:
        if (r10 <= 0) goto L14;
        r3.put("prevCount", r10);     // Catch: JSONException -> L18
    L14:
        zzg(r3.toString(), r4, null);
        this.zzs.zzb(r4, r7);
        return r4;
    L6:
        if (r9 != 0) goto L17;
        if (r10 > 0) goto L8;
    L17:
        throw new IllegalArgumentException("Exactly one of nextCount and prevCount must be positive and the other must be zero");
    }

    public final long zzu(zzat r7) throws zzao, IllegalStateException {
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L6
        r3.put("type", "QUEUE_GET_ITEM_IDS");     // Catch: JSONException -> L6
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L6
    L4:
        zzg(r3.toString(), r4, null);
        this.zzq.zzb(r4, r7);
        return r4;
    }

    public final long zzv(zzat r8, int[] r9) throws zzao, IllegalArgumentException {
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L9
        r3.put("type", "QUEUE_GET_ITEMS");     // Catch: JSONException -> L9
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L9
        JSONArray r5 = new JSONArray();     // Catch: JSONException -> L9
        int r6 = r9.length;     // Catch: JSONException -> L9
        int r7 = 0;
    L4:
        if (r7 >= r6) goto L6;
        r5.put(r9[r7]);     // Catch: JSONException -> L9
        r7 = r7 + 1;     // Catch: JSONException -> L9
        goto L4
    L6:
        r3.put("itemIds", r5);     // Catch: JSONException -> L9
    L7:
        zzg(r3.toString(), r4, null);
        this.zzr.zzb(r4, r8);
        return r4;
    }

    public final long zzw(zzat r8, MediaQueueItem[] r9, int r10, int r11, int r12, long r13, @Nullable JSONObject r15) throws IllegalStateException, zzao, IllegalArgumentException {
        if (r9 == null) goto L33;
        if (r9.length == 0) goto L33;
        if (r13 != (-1)) goto L8;
    L12:
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L34
        r3.put("type", "QUEUE_INSERT");     // Catch: JSONException -> L34
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L34
        JSONArray r5 = new JSONArray();     // Catch: JSONException -> L34
        int r6 = 0;
    L15:
        if (r6 >= r9.length) goto L17;
        r5.put(r6, r9[r6].toJson());     // Catch: JSONException -> L34
        r6 = r6 + 1;     // Catch: JSONException -> L34
        goto L15
    L17:
        r3.put("items", r5);     // Catch: JSONException -> L34
        if (r10 == 0) goto L21;
        r3.put("insertBefore", r10);     // Catch: JSONException -> L34
    L21:
        if (r12 == (-1)) goto L23;
        r3.put("currentItemIndex", 0);     // Catch: JSONException -> L34
    L23:
        if (r13 == (-1)) goto L25;
        r3.put("currentTime", CastUtils.millisecToSec(r13));     // Catch: JSONException -> L34
    L25:
        if (r15 == null) goto L28;
        r3.put("customData", r15);     // Catch: JSONException -> L34
    L28:
        if (zzZ() == false) goto L30;
        r3.put("sequenceNumber", this.zzz);     // Catch: JSONException -> L34
    L30:
        zzg(r3.toString(), r4, null);
        this.zzm.zzb(r4, new zzam(this, r8));
        return r4;
    L8:
        if (r13 >= 0) goto L12;
        throw new IllegalArgumentException("playPosition can not be negative: " + r13);
    L33:
        throw new IllegalArgumentException("itemsToInsert must not be null or empty.");
    }

    public final long zzx(zzat r7, MediaQueueItem[] r8, int r9, int r10, long r11, @Nullable JSONObject r13) throws IllegalStateException, IllegalArgumentException {
        if (r8 == null) goto L36;
        int r3 = r8.length;
        if (r3 == 0) goto L36;
        if (r9 < 0) goto L34;
        if (r9 >= r3) goto L34;
        if (r11 != (-1)) goto L10;
    L14:
        JSONObject r4 = new JSONObject();
        long r5 = zzd();
        this.zzc.zzb(r5, r7);
        r4.put("requestId", r5);     // Catch: JSONException -> L37
        r4.put("type", "QUEUE_LOAD");     // Catch: JSONException -> L37
        JSONArray r12 = new JSONArray();     // Catch: JSONException -> L37
        int r6 = 0;
    L17:
        if (r6 >= r8.length) goto L19;
        r12.put(r6, r8[r6].toJson());     // Catch: JSONException -> L37
        r6 = r6 + 1;     // Catch: JSONException -> L37
        goto L17
    L19:
        r4.put("items", r12);     // Catch: JSONException -> L37
        String r14 = MediaCommon.zza(Integer.valueOf(r10));     // Catch: JSONException -> L37
        if (r14 == null) goto L30;
        r4.put("repeatMode", r14);     // Catch: JSONException -> L37
        r4.put("startIndex", r9);     // Catch: JSONException -> L37
        if (r11 == (-1)) goto L24;
        r4.put("currentTime", CastUtils.millisecToSec(r11));     // Catch: JSONException -> L37
    L24:
        if (r13 == null) goto L27;
        r4.put("customData", r13);     // Catch: JSONException -> L37
    L27:
        if (zzZ() == false) goto L31;
        r4.put("sequenceNumber", this.zzz);     // Catch: JSONException -> L37
        goto L31
    L30:
        throw new IllegalArgumentException("Invalid repeat mode: " + r10);     // Catch: JSONException -> L37
    L31:
        zzg(r4.toString(), r5, null);
        return r5;
    L10:
        if (r11 >= 0) goto L14;
        throw new IllegalArgumentException("playPosition can not be negative: " + r11);
    L34:
        throw new IllegalArgumentException("Invalid startIndex: " + r9);
    L36:
        throw new IllegalArgumentException("items must not be null or empty.");
    }

    public final long zzy(zzat r7, int[] r8, @Nullable JSONObject r9) throws IllegalStateException, zzao, IllegalArgumentException {
        if (r8 == null) goto L19;
        if (r8.length == 0) goto L19;
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L20
        r3.put("type", "QUEUE_REMOVE");     // Catch: JSONException -> L20
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L20
        JSONArray r5 = new JSONArray();     // Catch: JSONException -> L20
        int r6 = 0;
    L8:
        if (r6 >= r8.length) goto L10;
        r5.put(r6, r8[r6]);     // Catch: JSONException -> L20
        r6 = r6 + 1;     // Catch: JSONException -> L20
        goto L8
    L10:
        r3.put("itemIds", r5);     // Catch: JSONException -> L20
        if (r9 == null) goto L14;
        r3.put("customData", r9);     // Catch: JSONException -> L20
    L14:
        if (zzZ() == false) goto L16;
        r3.put("sequenceNumber", this.zzz);     // Catch: JSONException -> L20
    L16:
        zzg(r3.toString(), r4, null);
        this.zzo.zzb(r4, new zzam(this, r7));
        return r4;
    L19:
        throw new IllegalArgumentException("itemIdsToRemove must not be null or empty.");
    }

    public final long zzz(zzat r7, int[] r8, int r9, @Nullable JSONObject r10) throws IllegalStateException, zzao, IllegalArgumentException {
        if (r8 == null) goto L21;
        if (r8.length == 0) goto L21;
        JSONObject r3 = new JSONObject();
        long r4 = zzd();
        r3.put("requestId", r4);     // Catch: JSONException -> L22
        r3.put("type", "QUEUE_REORDER");     // Catch: JSONException -> L22
        r3.put("mediaSessionId", zzn());     // Catch: JSONException -> L22
        JSONArray r5 = new JSONArray();     // Catch: JSONException -> L22
        int r6 = 0;
    L8:
        if (r6 >= r8.length) goto L10;
        r5.put(r6, r8[r6]);     // Catch: JSONException -> L22
        r6 = r6 + 1;     // Catch: JSONException -> L22
        goto L8
    L10:
        r3.put("itemIds", r5);     // Catch: JSONException -> L22
        if (r9 == 0) goto L13;
        r3.put("insertBefore", r9);     // Catch: JSONException -> L22
    L13:
        if (r10 == null) goto L16;
        r3.put("customData", r10);     // Catch: JSONException -> L22
    L16:
        if (zzZ() == false) goto L18;
        r3.put("sequenceNumber", this.zzz);     // Catch: JSONException -> L22
    L18:
        zzg(r3.toString(), r4, null);
        this.zzp.zzb(r4, new zzam(this, r7));
        return r4;
    L21:
        throw new IllegalArgumentException("itemIdsToReorder must not be null or empty.");
    }
}
