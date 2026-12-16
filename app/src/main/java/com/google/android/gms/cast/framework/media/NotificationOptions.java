package com.google.android.gms.cast.framework.media;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.framework.media.internal.ResourceProvider;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.cast.zzfh;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "NotificationOptionsCreator")
@SafeParcelable.Reserved({1})
public class NotificationOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<NotificationOptions> CREATOR = null;
    public static final long SKIP_STEP_TEN_SECONDS_IN_MS = 10000;
    public static final long SKIP_STEP_THIRTY_SECONDS_IN_MS = 30000;
    private static final zzfh zza = null;
    private static final int[] zzb = null;

    @SafeParcelable.Field(getter = "getForwardTitleResId", id = 26)
    private final int zzA;

    @SafeParcelable.Field(getter = "getForward10TitleResId", id = 27)
    private final int zzB;

    @SafeParcelable.Field(getter = "getForward30TitleResId", id = 28)
    private final int zzC;

    @SafeParcelable.Field(getter = "getRewindTitleResId", id = 29)
    private final int zzD;

    @SafeParcelable.Field(getter = "getRewind10TitleResId", id = 30)
    private final int zzE;

    @SafeParcelable.Field(getter = "getRewind30TitleResId", id = 31)
    private final int zzF;

    @SafeParcelable.Field(getter = "getDisconnectTitleResId", id = 32)
    private final int zzG;

    @Nullable
    @SafeParcelable.Field(getter = "getNotificationActionsProviderAsBinder", id = 33, type = "android.os.IBinder")
    private final zzg zzH;

    @SafeParcelable.Field(getter = "isSkipToPrevSlotReserved", id = 34)
    private final boolean zzI;

    @SafeParcelable.Field(getter = "isSkipToNextSlotReserved", id = 35)
    private final boolean zzJ;

    @SafeParcelable.Field(getter = "getActions", id = 2)
    private final List zzc;

    @SafeParcelable.Field(getter = "getCompatActionIndices", id = 3)
    private final int[] zzd;

    @SafeParcelable.Field(getter = "getSkipStepMs", id = 4)
    private final long zze;

    @SafeParcelable.Field(getter = "getTargetActivityClassName", id = 5)
    private final String zzf;

    @SafeParcelable.Field(getter = "getSmallIconDrawableResId", id = 6)
    private final int zzg;

    @SafeParcelable.Field(getter = "getStopLiveStreamDrawableResId", id = 7)
    private final int zzh;

    @SafeParcelable.Field(getter = "getPauseDrawableResId", id = 8)
    private final int zzi;

    @SafeParcelable.Field(getter = "getPlayDrawableResId", id = 9)
    private final int zzj;

    @SafeParcelable.Field(getter = "getSkipNextDrawableResId", id = 10)
    private final int zzk;

    @SafeParcelable.Field(getter = "getSkipPrevDrawableResId", id = 11)
    private final int zzl;

    @SafeParcelable.Field(getter = "getForwardDrawableResId", id = 12)
    private final int zzm;

    @SafeParcelable.Field(getter = "getForward10DrawableResId", id = 13)
    private final int zzn;

    @SafeParcelable.Field(getter = "getForward30DrawableResId", id = 14)
    private final int zzo;

    @SafeParcelable.Field(getter = "getRewindDrawableResId", id = 15)
    private final int zzp;

    @SafeParcelable.Field(getter = "getRewind10DrawableResId", id = 16)
    private final int zzq;

    @SafeParcelable.Field(getter = "getRewind30DrawableResId", id = 17)
    private final int zzr;

    @SafeParcelable.Field(getter = "getDisconnectDrawableResId", id = 18)
    private final int zzs;

    @SafeParcelable.Field(getter = "getImageSizeDimenResId", id = 19)
    private final int zzt;

    @SafeParcelable.Field(getter = "getCastingToDeviceStringResId", id = 20)
    private final int zzu;

    @SafeParcelable.Field(getter = "getStopLiveStreamTitleResId", id = 21)
    private final int zzv;

    @SafeParcelable.Field(getter = "getPauseTitleResId", id = 22)
    private final int zzw;

    @SafeParcelable.Field(getter = "getPlayTitleResId", id = 23)
    private final int zzx;

    @SafeParcelable.Field(getter = "getSkipNextTitleResId", id = 24)
    private final int zzy;

    @SafeParcelable.Field(getter = "getSkipPrevTitleResId", id = 25)
    private final int zzz;

    public static final class Builder {
        private String zza;
        private List zzb;
        private NotificationActionsProvider zzc;
        private int[] zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private int zzh;
        private int zzi;
        private int zzj;
        private int zzk;
        private int zzl;
        private int zzm;
        private int zzn;
        private int zzo;
        private int zzp;
        private int zzq;
        private long zzr;
        private boolean zzs;
        private boolean zzt;

        public Builder() {
            this.zzb = NotificationOptions.zzn();
            this.zzd = NotificationOptions.zzq();
            this.zze = zza("smallIconDrawableResId");
            this.zzf = zza("stopLiveStreamDrawableResId");
            this.zzg = zza("pauseDrawableResId");
            this.zzh = zza("playDrawableResId");
            this.zzi = zza("skipNextDrawableResId");
            this.zzj = zza("skipPrevDrawableResId");
            this.zzk = zza("forwardDrawableResId");
            this.zzl = zza("forward10DrawableResId");
            this.zzm = zza("forward30DrawableResId");
            this.zzn = zza("rewindDrawableResId");
            this.zzo = zza("rewind10DrawableResId");
            this.zzp = zza("rewind30DrawableResId");
            this.zzq = zza("disconnectDrawableResId");
            this.zzr = 10000;
        }

        private static int zza(String r4) {
            int r3 = ResourceProvider.f33566a;     // Catch: Throwable -> L8
            Integer r5 = (Integer) ResourceProvider.class.getMethod("findResourceByName", new Class[]{String.class}).invoke(null, new Object[]{r4});     // Catch: Throwable -> L8
            if (r5 != null) goto L6;
            return 0;
        L6:
            return r5.intValue();
        L8:
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r35v0, types: [android.os.IBinder] */
        @NonNull
        public NotificationOptions build() {
            NotificationActionsProvider r3 = this.zzc;
            if (r3 != null) goto L6;
            zzg r4 = null;
        L5:
            ?? r35 = r4;
            return new NotificationOptions(this.zzb, this.zzd, this.zzr, this.zza, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzp, this.zzq, zza("notificationImageSizeDimenResId"), zza("castingToDeviceStringResId"), zza("stopLiveStreamStringResId"), zza("pauseStringResId"), zza("playStringResId"), zza("skipNextStringResId"), zza("skipPrevStringResId"), zza("forwardStringResId"), zza("forward10StringResId"), zza("forward30StringResId"), zza("rewindStringResId"), zza("rewind10StringResId"), zza("rewind30StringResId"), zza("disconnectStringResId"), r35, this.zzs, this.zzt);
        L6:
            r4 = r3.zza();
            goto L5
        }

        @NonNull
        public Builder setActions(@Nullable List<String> r5, @Nullable int[] r6) {
            if (r5 != null) goto L7;
            if (r6 == null) goto L7;
            throw new IllegalArgumentException("When setting actions to null, you must also set compatActionIndices to null.");
        L7:
            if (r5 == null) goto L12;
            if (r6 != null) goto L12;
            throw new IllegalArgumentException("When setting compatActionIndices to null, you must also set actions to null.");
        L12:
            if (r5 == null) goto L28;
            if (r6 == null) goto L28;
            int r3 = r6.length;
            int r4 = r5.size();
            if (r3 > r4) goto L27;
            int r7 = 0;
        L17:
            if (r7 >= r3) goto L24;
            int r8 = r6[r7];
            if (r8 < 0) goto L23;
            if (r8 >= r4) goto L23;
            r7 = r7 + 1;
        L23:
            throw new IllegalArgumentException(String.format(Locale.ROOT, "Index %d in compatActionIndices out of range: [0, %d]", new Object[]{Integer.valueOf(r8), Integer.valueOf(r4 - 1)}));
        L24:
            this.zzb = new ArrayList(r5);
            this.zzd = Arrays.copyOf(r6, r6.length);
            return this;
        L27:
            throw new IllegalArgumentException(String.format(Locale.ROOT, "Invalid number of compat actions: %d > %d.", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)}));
        L28:
            this.zzb = NotificationOptions.zzn();
            this.zzd = NotificationOptions.zzq();
            return this;
        }

        @NonNull
        public Builder setDisconnectDrawableResId(int r3) {
            this.zzq = r3;
            return this;
        }

        @NonNull
        public Builder setForward10DrawableResId(int r3) {
            this.zzl = r3;
            return this;
        }

        @NonNull
        public Builder setForward30DrawableResId(int r3) {
            this.zzm = r3;
            return this;
        }

        @NonNull
        public Builder setForwardDrawableResId(int r3) {
            this.zzk = r3;
            return this;
        }

        @NonNull
        public Builder setNotificationActionsProvider(@NonNull NotificationActionsProvider r3) {
            if (r3 == null) goto L6;
            this.zzc = r3;
            return this;
        L6:
            throw new IllegalArgumentException("notificationActionsProvider cannot be null.");
        }

        @NonNull
        public Builder setPauseDrawableResId(int r3) {
            this.zzg = r3;
            return this;
        }

        @NonNull
        public Builder setPlayDrawableResId(int r3) {
            this.zzh = r3;
            return this;
        }

        @NonNull
        public Builder setRewind10DrawableResId(int r3) {
            this.zzo = r3;
            return this;
        }

        @NonNull
        public Builder setRewind30DrawableResId(int r3) {
            this.zzp = r3;
            return this;
        }

        @NonNull
        public Builder setRewindDrawableResId(int r3) {
            this.zzn = r3;
            return this;
        }

        @NonNull
        public Builder setSkipNextDrawableResId(int r3) {
            this.zzi = r3;
            return this;
        }

        @NonNull
        public Builder setSkipPrevDrawableResId(int r3) {
            this.zzj = r3;
            return this;
        }

        @NonNull
        public Builder setSkipStepMs(long r3) {
            if (r3 <= 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkArgument(r4, "skipStepMs must be positive.");
            this.zzr = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder setSkipToNextSlotReserved(boolean r3) {
            this.zzt = r3;
            return this;
        }

        @NonNull
        public Builder setSkipToPrevSlotReserved(boolean r3) {
            this.zzs = r3;
            return this;
        }

        @NonNull
        public Builder setSmallIconDrawableResId(int r3) {
            this.zze = r3;
            return this;
        }

        @NonNull
        public Builder setStopLiveStreamDrawableResId(int r3) {
            this.zzf = r3;
            return this;
        }

        @NonNull
        public Builder setTargetActivityClassName(@NonNull String r3) {
            this.zza = r3;
            return this;
        }
    }

    static {
        zza = zzfh.zzk(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK, MediaIntentReceiver.ACTION_STOP_CASTING);
        zzb = new int[]{0, 1};
        CREATOR = new zzaa();
    }

    @SafeParcelable.Constructor
    public NotificationOptions(@NonNull @SafeParcelable.Param(id = 2) List r3, @NonNull @SafeParcelable.Param(id = 3) int[] r4, @SafeParcelable.Param(id = 4) long r5, @NonNull @SafeParcelable.Param(id = 5) String r7, @SafeParcelable.Param(id = 6) int r8, @SafeParcelable.Param(id = 7) int r9, @SafeParcelable.Param(id = 8) int r10, @SafeParcelable.Param(id = 9) int r11, @SafeParcelable.Param(id = 10) int r12, @SafeParcelable.Param(id = 11) int r13, @SafeParcelable.Param(id = 12) int r14, @SafeParcelable.Param(id = 13) int r15, @SafeParcelable.Param(id = 14) int r16, @SafeParcelable.Param(id = 15) int r17, @SafeParcelable.Param(id = 16) int r18, @SafeParcelable.Param(id = 17) int r19, @SafeParcelable.Param(id = 18) int r20, @SafeParcelable.Param(id = 19) int r21, @SafeParcelable.Param(id = 20) int r22, @SafeParcelable.Param(id = 21) int r23, @SafeParcelable.Param(id = 22) int r24, @SafeParcelable.Param(id = 23) int r25, @SafeParcelable.Param(id = 24) int r26, @SafeParcelable.Param(id = 25) int r27, @SafeParcelable.Param(id = 26) int r28, @SafeParcelable.Param(id = 27) int r29, @SafeParcelable.Param(id = 28) int r30, @SafeParcelable.Param(id = 29) int r31, @SafeParcelable.Param(id = 30) int r32, @SafeParcelable.Param(id = 31) int r33, @SafeParcelable.Param(id = 32) int r34, @Nullable @SafeParcelable.Param(id = 33) IBinder r35, @SafeParcelable.Param(id = 34) boolean r36, @SafeParcelable.Param(id = 35) boolean r37) {
        this.zzc = new ArrayList(r3);
        this.zzd = Arrays.copyOf(r4, r4.length);
        this.zze = r5;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
        this.zzi = r10;
        this.zzj = r11;
        this.zzk = r12;
        this.zzl = r13;
        this.zzm = r14;
        this.zzn = r15;
        this.zzo = r16;
        this.zzp = r17;
        this.zzq = r18;
        this.zzr = r19;
        this.zzs = r20;
        this.zzt = r21;
        this.zzu = r22;
        this.zzv = r23;
        this.zzw = r24;
        this.zzx = r25;
        this.zzy = r26;
        this.zzz = r27;
        this.zzA = r28;
        this.zzB = r29;
        this.zzC = r30;
        this.zzD = r31;
        this.zzE = r32;
        this.zzF = r33;
        this.zzG = r34;
        this.zzI = r36;
        this.zzJ = r37;
        if (r35 != null) goto L6;
        this.zzH = null;
        return;
    L6:
        IInterface r6 = r35.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
        if ((r6 instanceof zzg) == false) goto L9;
        zzg r38 = (zzg) r6;
    L10:
        this.zzH = r38;
        return;
    L9:
        r38 = new zze(r35);
        goto L10
    }

    static /* bridge */ /* synthetic */ zzfh zzn() {
        return zza;
    }

    static /* bridge */ /* synthetic */ int[] zzq() {
        return zzb;
    }

    @NonNull
    public List<String> getActions() {
        return this.zzc;
    }

    public int getCastingToDeviceStringResId() {
        return this.zzu;
    }

    @NonNull
    public int[] getCompatActionIndices() {
        int[] r3 = this.zzd;
        return Arrays.copyOf(r3, r3.length);
    }

    public int getDisconnectDrawableResId() {
        return this.zzs;
    }

    public int getForward10DrawableResId() {
        return this.zzn;
    }

    public int getForward30DrawableResId() {
        return this.zzo;
    }

    public int getForwardDrawableResId() {
        return this.zzm;
    }

    public int getPauseDrawableResId() {
        return this.zzi;
    }

    public int getPlayDrawableResId() {
        return this.zzj;
    }

    public int getRewind10DrawableResId() {
        return this.zzq;
    }

    public int getRewind30DrawableResId() {
        return this.zzr;
    }

    public int getRewindDrawableResId() {
        return this.zzp;
    }

    public int getSkipNextDrawableResId() {
        return this.zzk;
    }

    public int getSkipPrevDrawableResId() {
        return this.zzl;
    }

    public long getSkipStepMs() {
        return this.zze;
    }

    public int getSmallIconDrawableResId() {
        return this.zzg;
    }

    public int getStopLiveStreamDrawableResId() {
        return this.zzh;
    }

    public int getStopLiveStreamTitleResId() {
        return this.zzv;
    }

    @NonNull
    public String getTargetActivityClassName() {
        return this.zzf;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r6, int r7) {
        int r8 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeStringList(r6, 2, getActions(), false);
        SafeParcelWriter.writeIntArray(r6, 3, getCompatActionIndices(), false);
        SafeParcelWriter.writeLong(r6, 4, getSkipStepMs());
        SafeParcelWriter.writeString(r6, 5, getTargetActivityClassName(), false);
        SafeParcelWriter.writeInt(r6, 6, getSmallIconDrawableResId());
        SafeParcelWriter.writeInt(r6, 7, getStopLiveStreamDrawableResId());
        SafeParcelWriter.writeInt(r6, 8, getPauseDrawableResId());
        SafeParcelWriter.writeInt(r6, 9, getPlayDrawableResId());
        SafeParcelWriter.writeInt(r6, 10, getSkipNextDrawableResId());
        SafeParcelWriter.writeInt(r6, 11, getSkipPrevDrawableResId());
        SafeParcelWriter.writeInt(r6, 12, getForwardDrawableResId());
        SafeParcelWriter.writeInt(r6, 13, getForward10DrawableResId());
        SafeParcelWriter.writeInt(r6, 14, getForward30DrawableResId());
        SafeParcelWriter.writeInt(r6, 15, getRewindDrawableResId());
        SafeParcelWriter.writeInt(r6, 16, getRewind10DrawableResId());
        SafeParcelWriter.writeInt(r6, 17, getRewind30DrawableResId());
        SafeParcelWriter.writeInt(r6, 18, getDisconnectDrawableResId());
        SafeParcelWriter.writeInt(r6, 19, this.zzt);
        SafeParcelWriter.writeInt(r6, 20, getCastingToDeviceStringResId());
        SafeParcelWriter.writeInt(r6, 21, getStopLiveStreamTitleResId());
        SafeParcelWriter.writeInt(r6, 22, this.zzw);
        SafeParcelWriter.writeInt(r6, 23, this.zzx);
        SafeParcelWriter.writeInt(r6, 24, this.zzy);
        SafeParcelWriter.writeInt(r6, 25, this.zzz);
        SafeParcelWriter.writeInt(r6, 26, this.zzA);
        SafeParcelWriter.writeInt(r6, 27, this.zzB);
        SafeParcelWriter.writeInt(r6, 28, this.zzC);
        SafeParcelWriter.writeInt(r6, 29, this.zzD);
        SafeParcelWriter.writeInt(r6, 30, this.zzE);
        SafeParcelWriter.writeInt(r6, 31, this.zzF);
        SafeParcelWriter.writeInt(r6, 32, this.zzG);
        zzg r3 = this.zzH;
        if (r3 != null) goto L5;
        IBinder r4 = null;
    L6:
        SafeParcelWriter.writeIBinder(r6, 33, r4, false);
        SafeParcelWriter.writeBoolean(r6, 34, this.zzI);
        SafeParcelWriter.writeBoolean(r6, 35, this.zzJ);
        SafeParcelWriter.finishObjectHeader(r6, r8);
        return;
    L5:
        r4 = r3.asBinder();
        goto L6
    }

    public final int zza() {
        return this.zzG;
    }

    public final int zzb() {
        return this.zzB;
    }

    public final int zzc() {
        return this.zzC;
    }

    public final int zzd() {
        return this.zzA;
    }

    public final int zze() {
        return this.zzt;
    }

    public final int zzf() {
        return this.zzw;
    }

    public final int zzg() {
        return this.zzx;
    }

    public final int zzh() {
        return this.zzE;
    }

    public final int zzi() {
        return this.zzF;
    }

    public final int zzj() {
        return this.zzD;
    }

    public final int zzk() {
        return this.zzy;
    }

    public final int zzl() {
        return this.zzz;
    }

    @Nullable
    public final zzg zzm() {
        return this.zzH;
    }

    public final boolean zzo() {
        return this.zzJ;
    }

    public final boolean zzp() {
        return this.zzI;
    }
}
