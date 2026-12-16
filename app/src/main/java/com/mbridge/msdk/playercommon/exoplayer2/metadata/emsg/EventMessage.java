package com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class EventMessage implements Metadata.Entry {
    public static final Parcelable.Creator<EventMessage> CREATOR = null;
    public final long durationMs;
    private int hashCode;
    public final long id;
    public final byte[] messageData;
    public final long presentationTimeUs;
    public final String schemeIdUri;
    public final String value;

    static {
        CREATOR = new AnonymousClass1();
    }

    public EventMessage(String r3, String r4, long r5, long r6, byte[] r7, long r8) {
        this.schemeIdUri = r3;
        this.value = r4;
        this.durationMs = r5;
        this.id = r6;
        this.messageData = r7;
        this.presentationTimeUs = r8;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if (EventMessage.class != r7.getClass()) goto L23;
        EventMessage r8 = (EventMessage) r7;
        if (this.presentationTimeUs != r8.presentationTimeUs) goto L23;
        if (this.durationMs != r8.durationMs) goto L23;
        if (this.id != r8.id) goto L23;
        if (Util.areEqual(this.schemeIdUri, r8.schemeIdUri) == false) goto L23;
        if (Util.areEqual(this.value, r8.value) == false) goto L23;
        if (Arrays.equals(this.messageData, r8.messageData) == false) goto L23;
        return true;
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L13;
        String r3 = this.schemeIdUri;
        int r4 = 0;
        if (r3 == null) goto L7;
        int r5 = r3.hashCode();
    L8:
        int r6 = (r5 + 527) * 31;
        String r7 = this.value;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        int r8 = (r6 + r4) * 31;
        long r9 = this.presentationTimeUs;
        int r10 = (r8 + ((int) (r9 ^ (r9 >>> 32)))) * 31;
        long r11 = this.durationMs;
        int r12 = (r10 + ((int) (r11 ^ (r11 >>> 32)))) * 31;
        long r13 = this.id;
        this.hashCode = ((r12 + ((int) (r13 ^ (r13 >>> 32)))) * 31) + Arrays.hashCode(this.messageData);
        goto L13
    L7:
        r5 = 0;
    L13:
        return this.hashCode;
    }

    public String toString() {
        return "EMSG: scheme=" + this.schemeIdUri + ", id=" + this.id + ", value=" + this.value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.schemeIdUri);
        r3.writeString(this.value);
        r3.writeLong(this.presentationTimeUs);
        r3.writeLong(this.durationMs);
        r3.writeLong(this.id);
        r3.writeByteArray(this.messageData);
    }

    EventMessage(Parcel r3) {
        this.schemeIdUri = r3.readString();
        this.value = r3.readString();
        this.presentationTimeUs = r3.readLong();
        this.durationMs = r3.readLong();
        this.id = r3.readLong();
        this.messageData = r3.createByteArray();
    }
}
