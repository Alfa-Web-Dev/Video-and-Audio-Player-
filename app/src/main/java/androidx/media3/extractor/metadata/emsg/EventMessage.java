package androidx.media3.extractor.metadata.emsg;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class EventMessage implements Metadata.Entry {
    private static final Format ID3_FORMAT = null;

    @VisibleForTesting
    public static final String ID3_SCHEME_ID_AOM = "https://aomedia.org/emsg/ID3";
    private static final String ID3_SCHEME_ID_APPLE = "https://developer.apple.com/streaming/emsg-id3";
    private static final Format SCTE35_FORMAT = null;

    @VisibleForTesting
    public static final String SCTE35_SCHEME_ID = "urn:scte:scte35:2014:bin";
    public final long durationMs;
    private int hashCode;
    public final long id;
    public final byte[] messageData;
    public final String schemeIdUri;
    public final String value;

    static {
        ID3_FORMAT = new Format.Builder().setSampleMimeType("application/id3").build();
        SCTE35_FORMAT = new Format.Builder().setSampleMimeType("application/x-scte35").build();
    }

    public EventMessage(String r3, String r4, long r5, long r6, byte[] r7) {
        this.schemeIdUri = r3;
        this.value = r4;
        this.durationMs = r5;
        this.id = r6;
        this.messageData = r7;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L21:
        return false;
    L8:
        if (EventMessage.class != r7.getClass()) goto L21;
        EventMessage r8 = (EventMessage) r7;
        if (this.durationMs != r8.durationMs) goto L21;
        if (this.id != r8.id) goto L21;
        if (Objects.equals(this.schemeIdUri, r8.schemeIdUri) == false) goto L21;
        if (Objects.equals(this.value, r8.value) == false) goto L21;
        if (Arrays.equals(this.messageData, r8.messageData) == false) goto L21;
        return true;
    }

    @Override // androidx.media3.common.Metadata.Entry
    @Nullable
    public byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) goto L5;
        return null;
    L5:
        return this.messageData;
    }

    @Override // androidx.media3.common.Metadata.Entry
    @Nullable
    public Format getWrappedMetadataFormat() {
        String r3 = this.schemeIdUri;
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1468477611: goto L14;
            case -795945609: goto L10;
            case 1303648457: goto L6;
            default: goto L17;
        };
    L17:
        switch(r4) {
            case 0: goto L23;
            case 1: goto L21;
            case 2: goto L21;
            default: goto L18;
        };
    L18:
        return null;
    L21:
        return ID3_FORMAT;
    L23:
        return SCTE35_FORMAT;
    L6:
        if (r3.equals(ID3_SCHEME_ID_APPLE) == false) goto L17;
        r4 = 2;
        goto L17
    L10:
        if (r3.equals(ID3_SCHEME_ID_AOM) == false) goto L17;
        r4 = 1;
        goto L17
    L14:
        if (r3.equals(SCTE35_SCHEME_ID) == false) goto L17;
        r4 = 0;
        goto L17
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L13;
        String r3 = this.schemeIdUri;
        int r4 = 0;
        if (r3 == null) goto L7;
        int r5 = r3.hashCode();
    L8:
        int r6 = (527 + r5) * 31;
        String r7 = this.value;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        long r8 = this.durationMs;
        int r9 = (((r6 + r4) * 31) + ((int) (r8 ^ (r8 >>> 32)))) * 31;
        long r10 = this.id;
        this.hashCode = ((r9 + ((int) (r10 ^ (r10 >>> 32)))) * 31) + Arrays.hashCode(this.messageData);
        goto L13
    L7:
        r5 = 0;
    L13:
        return this.hashCode;
    }

    public String toString() {
        return "EMSG: scheme=" + this.schemeIdUri + ", id=" + this.id + ", durationMs=" + this.durationMs + ", value=" + this.value;
    }
}
