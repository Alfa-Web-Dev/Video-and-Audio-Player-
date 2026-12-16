package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CastDeviceCreator")
@SafeParcelable.Reserved({1})
public class CastDevice extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final int CAPABILITY_AUDIO_IN = 8;
    public static final int CAPABILITY_AUDIO_OUT = 4;
    public static final int CAPABILITY_MULTIZONE_GROUP = 32;
    public static final int CAPABILITY_VIDEO_IN = 2;
    public static final int CAPABILITY_VIDEO_OUT = 1;

    @NonNull
    public static final Parcelable.Creator<CastDevice> CREATOR = null;

    @SafeParcelable.Field(id = 3)
    final String zza;

    @SafeParcelable.Field(getter = "getDeviceIdRaw", id = 2)
    private final String zzb;
    private InetAddress zzc;

    @SafeParcelable.Field(getter = "getFriendlyName", id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getModelName", id = 5)
    private final String zze;

    @SafeParcelable.Field(getter = "getDeviceVersion", id = 6)
    private final String zzf;

    @SafeParcelable.Field(getter = "getServicePort", id = 7)
    private final int zzg;

    @SafeParcelable.Field(getter = "getIcons", id = 8)
    private final List zzh;

    @SafeParcelable.Field(getter = "getCapabilities", id = 9)
    private final int zzi;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getStatus", id = 10)
    private final int zzj;

    @SafeParcelable.Field(getter = "getServiceInstanceName", id = 11)
    private final String zzk;

    @Nullable
    @SafeParcelable.Field(getter = "getReceiverMetricsId", id = 12)
    private final String zzl;

    @SafeParcelable.Field(getter = "getRcnEnabledStatus", id = 13)
    private final int zzm;

    @Nullable
    @SafeParcelable.Field(getter = "getHotspotBssid", id = 14)
    private final String zzn;

    @SafeParcelable.Field(getter = "getIpLowestTwoBytes", id = 15)
    private final byte[] zzo;

    @Nullable
    @SafeParcelable.Field(getter = "getCloudDeviceId", id = 16)
    private final String zzp;

    @SafeParcelable.Field(getter = "isCloudOnlyDevice", id = 17)
    private final boolean zzq;

    @Nullable
    @SafeParcelable.Field(getter = "getCastEurekaInfo", id = 18)
    private final com.google.android.gms.cast.internal.zzz zzr;

    static {
        CREATOR = new zzs();
    }

    @SafeParcelable.Constructor
    CastDevice(@SafeParcelable.Param(id = 2) String r3, @Nullable @SafeParcelable.Param(id = 3) String r4, @SafeParcelable.Param(id = 4) String r5, @SafeParcelable.Param(id = 5) String r6, @SafeParcelable.Param(id = 6) String r7, @SafeParcelable.Param(id = 7) int r8, @SafeParcelable.Param(id = 8) List r9, @SafeParcelable.Param(id = 9) int r10, @SafeParcelable.Param(id = 10) int r11, @SafeParcelable.Param(id = 11) String r12, @Nullable @SafeParcelable.Param(id = 12) String r13, @SafeParcelable.Param(id = 13) int r14, @Nullable @SafeParcelable.Param(id = 14) String r15, @SafeParcelable.Param(id = 15) byte[] r16, @Nullable @SafeParcelable.Param(id = 16) String r17, @SafeParcelable.Param(id = 17) boolean r18, @Nullable @SafeParcelable.Param(id = 18) com.google.android.gms.cast.internal.zzz r19) {
        this.zzb = zzd(r3);
        String r20 = zzd(r4);
        this.zza = r20;
        if (TextUtils.isEmpty(r20) == false) goto L13;
    L8:
        this.zzd = zzd(r5);
        this.zze = zzd(r6);
        this.zzf = zzd(r7);
        this.zzg = r8;
        if (r9 != null) goto L11;
        r9 = new ArrayList();
    L11:
        this.zzh = r9;
        this.zzi = r10;
        this.zzj = r11;
        this.zzk = zzd(r12);
        this.zzl = r13;
        this.zzm = r14;
        this.zzn = r15;
        this.zzo = r16;
        this.zzp = r17;
        this.zzq = r18;
        this.zzr = r19;
        return;
    L13:
        this.zzc = InetAddress.getByName(r20);     // Catch: UnknownHostException -> L6
    L6:
        e = move-exception;
        Log.i("CastDevice", "Unable to convert host address (" + this.zza + ") to ipaddress: " + e.getMessage());
        goto L8
    }

    @Nullable
    public static CastDevice getFromBundle(@Nullable Bundle r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ClassLoader r4 = CastDevice.class.getClassLoader();
        if (r4 != null) goto L8;
        return null;
    L8:
        r3.setClassLoader(r4);
        return (CastDevice) r3.getParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE");
    }

    private static String zzd(@Nullable String r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3;
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CastDevice) == true) goto L8;
        return false;
    L8:
        CastDevice r6 = (CastDevice) r5;
        String r3 = this.zzb;
        if (r3 != null) goto L15;
        if (r6.zzb != null) goto L13;
        return true;
    L13:
        return false;
    L15:
        if (CastUtils.zze(r3, r6.zzb) == true) goto L17;
    L57:
        return false;
    L17:
        if (CastUtils.zze(this.zzc, r6.zzc) == false) goto L57;
        if (CastUtils.zze(this.zze, r6.zze) == false) goto L57;
        if (CastUtils.zze(this.zzd, r6.zzd) == false) goto L57;
        if (CastUtils.zze(this.zzf, r6.zzf) == false) goto L57;
        if (this.zzg != r6.zzg) goto L57;
        if (CastUtils.zze(this.zzh, r6.zzh) == false) goto L57;
        if (this.zzi != r6.zzi) goto L57;
        if (this.zzj != r6.zzj) goto L57;
        if (CastUtils.zze(this.zzk, r6.zzk) == false) goto L57;
        if (CastUtils.zze(Integer.valueOf(this.zzm), Integer.valueOf(r6.zzm)) == false) goto L57;
        if (CastUtils.zze(this.zzn, r6.zzn) == false) goto L57;
        if (CastUtils.zze(this.zzl, r6.zzl) == false) goto L57;
        if (CastUtils.zze(this.zzf, r6.getDeviceVersion()) == false) goto L57;
        if (this.zzg != r6.getServicePort()) goto L57;
        byte[] r4 = this.zzo;
        if (r4 != null) goto L49;
        if (r6.zzo != null) goto L49;
    L51:
        if (CastUtils.zze(this.zzp, r6.zzp) == false) goto L57;
        if (this.zzq != r6.zzq) goto L57;
        if (CastUtils.zze(zzb(), r6.zzb()) == false) goto L57;
        return true;
    L49:
        if (Arrays.equals(r4, r6.zzo) == false) goto L57;
        goto L57
    }

    @NonNull
    public String getDeviceId() {
        if (this.zzb.startsWith("__cast_nearby__") == false) goto L7;
        return this.zzb.substring(16);
    L7:
        return this.zzb;
    }

    @NonNull
    public String getDeviceVersion() {
        return this.zzf;
    }

    @NonNull
    public String getFriendlyName() {
        return this.zzd;
    }

    @Nullable
    public WebImage getIcon(int r9, int r10) {
        WebImage r3 = null;
        if (this.zzh.isEmpty() == false) goto L6;
        return null;
    L6:
        if (r9 <= 0) goto L36;
        if (r10 <= 0) goto L36;
        Iterator r4 = this.zzh.iterator();
        WebImage r5 = null;
    L11:
        if (r4.hasNext() == false) goto L29;
        WebImage r6 = (WebImage) r4.next();
        int r7 = r6.getWidth();
        int r8 = r6.getHeight();
        if (r7 < r9) goto L21;
        if (r8 < r10) goto L21;
        if (r3 == null) goto L20;
        if (r3.getWidth() <= r7) goto L11;
        if (r3.getHeight() <= r8) goto L11;
    L20:
        r3 = r6;
    L21:
        if (r7 >= r9) goto L11;
        if (r8 >= r10) goto L11;
        if (r5 == null) goto L28;
        if (r5.getWidth() >= r7) goto L11;
        if (r5.getHeight() >= r8) goto L11;
    L28:
        r5 = r6;
        goto L11
    L29:
        if (r3 == null) goto L31;
        return r3;
    L31:
        if (r5 == null) goto L34;
        return r5;
    L34:
        return (WebImage) this.zzh.get(0);
    L36:
        return (WebImage) this.zzh.get(0);
    }

    @NonNull
    public List<WebImage> getIcons() {
        return Collections.unmodifiableList(this.zzh);
    }

    @NonNull
    public InetAddress getInetAddress() {
        return this.zzc;
    }

    @Nullable
    @Deprecated
    public Inet4Address getIpAddress() {
        if (hasIPv4Address() == true) goto L5;
        return null;
    L5:
        return (Inet4Address) this.zzc;
    }

    @NonNull
    public String getModelName() {
        return this.zze;
    }

    public int getServicePort() {
        return this.zzg;
    }

    public boolean hasCapabilities(@NonNull int[] r4) {
        if (r4 == null) goto L13;
        int r3 = 0;
    L6:
        if (r3 >= r4.length) goto L11;
        if (hasCapability(r4[r3]) == false) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    L13:
        return false;
    }

    public boolean hasCapability(int r3) {
        if ((this.zzi & r3) != r3) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean hasIPv4Address() {
        return getInetAddress() instanceof Inet4Address;
    }

    public boolean hasIPv6Address() {
        return getInetAddress() instanceof Inet6Address;
    }

    public boolean hasIcons() {
        if (this.zzh.isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }

    public int hashCode() {
        String r3 = this.zzb;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public boolean isOnLocalNetwork() {
        if (this.zzb.startsWith("__cast_nearby__") == false) goto L5;
        return false;
    L5:
        if (this.zzq == true) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isSameDevice(@NonNull CastDevice r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(getDeviceId()) == true) goto L17;
        if (getDeviceId().startsWith("__cast_ble__") == true) goto L17;
        if (TextUtils.isEmpty(r4.getDeviceId()) == true) goto L17;
        if (r4.getDeviceId().startsWith("__cast_ble__") == true) goto L17;
        return CastUtils.zze(getDeviceId(), r4.getDeviceId());
    L17:
        if (TextUtils.isEmpty(this.zzn) == false) goto L19;
    L22:
        return false;
    L19:
        if (TextUtils.isEmpty(r4.zzn) == true) goto L22;
        return CastUtils.zze(this.zzn, r4.zzn);
    }

    public void putInBundle(@NonNull Bundle r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", this);
    }

    @NonNull
    public String toString() {
        Locale r3 = Locale.ROOT;
        String r4 = this.zzd;
        if (TextUtils.isEmpty(r4) == true) goto L11;
        int r5 = r4.length();
        if (r5 > 2) goto L9;
        if (r5 != 2) goto L8;
        r4 = "xx";
        goto L11
    L8:
        r4 = "x";
        goto L11
    L9:
        r4 = String.format(r3, "%c%d%c", new Object[]{Character.valueOf(r4.charAt(0)), Integer.valueOf(r5 - 2), Character.valueOf(r4.charAt(r5 - 1))});
    L11:
        return String.format(r3, "\"%s\" (%s)", new Object[]{r4, this.zzb});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, this.zzb, false);
        SafeParcelWriter.writeString(r5, 3, this.zza, false);
        SafeParcelWriter.writeString(r5, 4, getFriendlyName(), false);
        SafeParcelWriter.writeString(r5, 5, getModelName(), false);
        SafeParcelWriter.writeString(r5, 6, getDeviceVersion(), false);
        SafeParcelWriter.writeInt(r5, 7, getServicePort());
        SafeParcelWriter.writeTypedList(r5, 8, getIcons(), false);
        SafeParcelWriter.writeInt(r5, 9, this.zzi);
        SafeParcelWriter.writeInt(r5, 10, this.zzj);
        SafeParcelWriter.writeString(r5, 11, this.zzk, false);
        SafeParcelWriter.writeString(r5, 12, this.zzl, false);
        SafeParcelWriter.writeInt(r5, 13, this.zzm);
        SafeParcelWriter.writeString(r5, 14, this.zzn, false);
        SafeParcelWriter.writeByteArray(r5, 15, this.zzo, false);
        SafeParcelWriter.writeString(r5, 16, this.zzp, false);
        SafeParcelWriter.writeBoolean(r5, 17, this.zzq);
        SafeParcelWriter.writeParcelable(r5, 18, zzb(), r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @ShowFirstParty
    public final int zza() {
        return this.zzi;
    }

    @Nullable
    public final com.google.android.gms.cast.internal.zzz zzb() {
        if (this.zzr != null) goto L10;
        boolean r3 = hasCapability(32);
        boolean r4 = hasCapability(64);
        if (r3 == true) goto L8;
        if (r4 == false) goto L10;
    L8:
        return com.google.android.gms.cast.internal.zzy.zza(1);
    L10:
        return this.zzr;
    }

    @Nullable
    @ShowFirstParty
    public final String zzc() {
        return this.zzl;
    }
}
