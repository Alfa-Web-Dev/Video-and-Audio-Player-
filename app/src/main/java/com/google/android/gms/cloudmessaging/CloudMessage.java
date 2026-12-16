package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CloudMessageCreator")
public final class CloudMessage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CloudMessage> CREATOR = null;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN = 0;

    @NonNull
    @SafeParcelable.Field(id = 1)
    final Intent zza;
    private Map zzb;

    @Target({ElementType.TYPE_PARAMETER, ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    static {
        CREATOR = new zza();
    }

    @SafeParcelable.Constructor
    @KeepForSdk
    public CloudMessage(@NonNull @SafeParcelable.Param(id = 1) Intent r3) {
        this.zza = r3;
    }

    private static int zzb(@Nullable String r3) {
        if (Objects.equals(r3, "high") == false) goto L7;
        return 1;
    L7:
        if (Objects.equals(r3, "normal") == false) goto L10;
        return 2;
    L10:
        return 0;
    }

    @Nullable
    public String getCollapseKey() {
        return this.zza.getStringExtra("collapse_key");
    }

    @NonNull
    public synchronized Map<String, String> getData() {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb != null) goto L25;
        Bundle r3 = this.zza.getExtras();     // Catch: Throwable -> L22
        ArrayMap r4 = new ArrayMap();     // Catch: Throwable -> L22
        if (r3 == null) goto L24;
        Iterator<String> r5 = r3.keySet().iterator();     // Catch: Throwable -> L22
    L10:
        if (r5.hasNext() == false) goto L24;
        String r6 = r5.next();     // Catch: Throwable -> L22
        Object r7 = r3.get(r6);     // Catch: Throwable -> L22
        if ((r7 instanceof String) == false) goto L10;
        String r8 = (String) r7;     // Catch: Throwable -> L22
        if (r6.startsWith("google.") == true) goto L10;
        if (r6.equals(TypedValues.TransitionType.S_FROM) == true) goto L10;
        if (r6.equals("message_type") == true) goto L10;
        if (r6.equals("collapse_key") == true) goto L10;
        r4.put(r6, r8);     // Catch: Throwable -> L22
    L24:
        this.zzb = r4;     // Catch: Throwable -> L22
    L25:
        Map<String, String> r9 = this.zzb;     // Catch: Throwable -> L22
        monitor-exit(this);
        return r9;
    }

    @Nullable
    public String getFrom() {
        return this.zza.getStringExtra(TypedValues.TransitionType.S_FROM);
    }

    @NonNull
    public Intent getIntent() {
        return this.zza;
    }

    @Nullable
    public String getMessageId() {
        String r3 = this.zza.getStringExtra("google.message_id");
        if (r3 == null) goto L5;
        return r3;
    L5:
        return this.zza.getStringExtra("message_id");
    }

    @Nullable
    public String getMessageType() {
        return this.zza.getStringExtra("message_type");
    }

    public int getOriginalPriority() {
        String r3 = this.zza.getStringExtra("google.original_priority");
        if (r3 != null) goto L6;
        r3 = this.zza.getStringExtra("google.priority");
    L6:
        return zzb(r3);
    }

    public int getPriority() {
        String r3 = this.zza.getStringExtra("google.delivered_priority");
        if (r3 != null) goto L10;
        if (Objects.equals(this.zza.getStringExtra("google.priority_reduced"), "1") == false) goto L8;
        return 2;
    L8:
        r3 = this.zza.getStringExtra("google.priority");
    L10:
        return zzb(r3);
    }

    @Nullable
    public byte[] getRawData() {
        return this.zza.getByteArrayExtra("rawData");
    }

    @Nullable
    public String getSenderId() {
        return this.zza.getStringExtra("google.c.sender.id");
    }

    public long getSentTime() {
        Bundle r3 = this.zza.getExtras();
        if (r3 == null) goto L5;
        Object r4 = r3.get("google.sent_time");
    L7:
        if ((r4 instanceof Long) == false) goto L11;
        return ((Long) r4).longValue();
    L11:
        if ((r4 instanceof String) == false) goto L19;
        return Long.parseLong((String) r4);
    L14:
        Log.w("CloudMessage", "Invalid sent time: ".concat(String.valueOf(r4)));
        return 0;
    L19:
        return 0;
    L5:
        r4 = null;
        goto L7
    }

    @Nullable
    public String getTo() {
        return this.zza.getStringExtra("google.to");
    }

    public int getTtl() {
        Bundle r3 = this.zza.getExtras();
        if (r3 == null) goto L5;
        Object r4 = r3.get("google.ttl");
    L7:
        if ((r4 instanceof Integer) == false) goto L11;
        return ((Integer) r4).intValue();
    L11:
        if ((r4 instanceof String) == false) goto L19;
        return Integer.parseInt((String) r4);
    L14:
        Log.w("CloudMessage", "Invalid TTL: ".concat(String.valueOf(r4)));
        return 0;
    L19:
        return 0;
    L5:
        r4 = null;
        goto L7
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, this.zza, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @Nullable
    final Integer zza() {
        if (this.zza.hasExtra("google.product_id") == true) goto L5;
        return null;
    L5:
        return Integer.valueOf(this.zza.getIntExtra("google.product_id", 0));
    }
}
