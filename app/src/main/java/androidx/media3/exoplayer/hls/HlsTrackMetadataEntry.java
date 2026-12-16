package androidx.media3.exoplayer.hls;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class HlsTrackMetadataEntry implements Metadata.Entry {

    @Nullable
    public final String groupId;

    @Nullable
    public final String name;
    public final List<VariantInfo> variantInfos;

    public static final class VariantInfo {

        @Nullable
        public final String audioGroupId;
        public final int averageBitrate;

        @Nullable
        public final String captionGroupId;
        public final int peakBitrate;

        @Nullable
        public final String subtitleGroupId;

        @Nullable
        public final String videoGroupId;

        public VariantInfo(int r3, int r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8) {
            this.averageBitrate = r3;
            this.peakBitrate = r4;
            this.videoGroupId = r5;
            this.audioGroupId = r6;
            this.subtitleGroupId = r7;
            this.captionGroupId = r8;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L23:
            return false;
        L8:
            if (VariantInfo.class != r5.getClass()) goto L23;
            VariantInfo r6 = (VariantInfo) r5;
            if (this.averageBitrate != r6.averageBitrate) goto L23;
            if (this.peakBitrate != r6.peakBitrate) goto L23;
            if (TextUtils.equals(this.videoGroupId, r6.videoGroupId) == false) goto L23;
            if (TextUtils.equals(this.audioGroupId, r6.audioGroupId) == false) goto L23;
            if (TextUtils.equals(this.subtitleGroupId, r6.subtitleGroupId) == false) goto L23;
            if (TextUtils.equals(this.captionGroupId, r6.captionGroupId) == false) goto L23;
            return true;
        }

        public int hashCode() {
            int r3 = ((this.averageBitrate * 31) + this.peakBitrate) * 31;
            String r4 = this.videoGroupId;
            int r5 = 0;
            if (r4 == null) goto L5;
            int r6 = r4.hashCode();
        L6:
            int r7 = (r3 + r6) * 31;
            String r8 = this.audioGroupId;
            if (r8 == null) goto L9;
            int r9 = r8.hashCode();
        L10:
            int r10 = (r7 + r9) * 31;
            String r11 = this.subtitleGroupId;
            if (r11 == null) goto L13;
            int r12 = r11.hashCode();
        L14:
            int r13 = (r10 + r12) * 31;
            String r14 = this.captionGroupId;
            if (r14 == null) goto L18;
            r5 = r14.hashCode();
        L18:
            return r13 + r5;
        L13:
            r12 = 0;
            goto L14
        L9:
            r9 = 0;
            goto L10
        L5:
            r6 = 0;
            goto L6
        }
    }

    public HlsTrackMetadataEntry(@Nullable String r3, @Nullable String r4, List<VariantInfo> r5) {
        this.groupId = r3;
        this.name = r4;
        this.variantInfos = Collections.unmodifiableList(new ArrayList(r5));
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (HlsTrackMetadataEntry.class != r5.getClass()) goto L17;
        HlsTrackMetadataEntry r6 = (HlsTrackMetadataEntry) r5;
        if (TextUtils.equals(this.groupId, r6.groupId) == false) goto L17;
        if (TextUtils.equals(this.name, r6.name) == false) goto L17;
        if (this.variantInfos.equals(r6.variantInfos) == false) goto L17;
        return true;
    }

    public int hashCode() {
        String r3 = this.groupId;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = r5 * 31;
        String r7 = this.name;
        if (r7 == null) goto L10;
        r4 = r7.hashCode();
    L10:
        return ((r6 + r4) * 31) + this.variantInfos.hashCode();
    L5:
        r5 = 0;
        goto L6
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("HlsTrackMetadataEntry");
        if (this.groupId == null) goto L5;
        String r4 = " [" + this.groupId + ", " + this.name + "]";
    L6:
        r3.append(r4);
        return r3.toString();
    L5:
        r4 = "";
        goto L6
    }
}
