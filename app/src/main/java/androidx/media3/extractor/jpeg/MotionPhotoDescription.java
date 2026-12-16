package androidx.media3.extractor.jpeg;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.metadata.MotionPhotoMetadata;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class MotionPhotoDescription {
    public final List<ContainerItem> items;
    public final long photoPresentationTimestampUs;

    public static final class ContainerItem {
        public final long length;
        public final String mime;
        public final long padding;
        public final String semantic;

        public ContainerItem(String r3, String r4, long r5, long r6) {
            this.mime = r3;
            this.semantic = r4;
            this.length = r5;
            this.padding = r6;
        }
    }

    public MotionPhotoDescription(long r3, List<ContainerItem> r4) {
        this.photoPresentationTimestampUs = r3;
        this.items = r4;
    }

    @Nullable
    public MotionPhotoMetadata getMotionPhotoMetadata(long r22) {
        MotionPhotoMetadata r3 = null;
        if (this.items.size() >= 2) goto L5;
        return null;
    L5:
        boolean r4 = true;
        int r5 = this.items.size() - 1;
        long r6 = r22;
        long r9 = -1;
        long r11 = -1;
        long r15 = -1;
        long r17 = -1;
    L6:
        if (r5 < 0) goto L25;
        ContainerItem r8 = this.items.get(r5);
        if (r8.mime.equals("video/mp4") == false) goto L10;
    L13:
        boolean r13 = r4;
    L14:
        if (r5 != 0) goto L17;
        r6 = r6 - r8.padding;
        long r7 = 0;
    L16:
        long r19 = r6;
        r6 = r7;
        if (r13 == true) goto L20;
    L22:
        if (r5 != 0) goto L24;
        r11 = r19;
        r9 = r6;
    L24:
        r5 = r5 - 1;
        r3 = r3;
        r4 = true;
        goto L6
    L20:
        if (r6 == r19) goto L22;
        r17 = r19 - r6;
        r15 = r6;
        goto L22
    L17:
        r7 = r6 - r8.length;
        goto L16
    L10:
        if (r8.mime.equals(MimeTypes.VIDEO_QUICK_TIME) == true) goto L13;
        r13 = false;
        goto L14
    L25:
        MotionPhotoMetadata r14 = r3;
        if (r15 != (-1)) goto L28;
    L36:
        return r14;
    L28:
        if (r17 == (-1)) goto L36;
        if (r9 == (-1)) goto L36;
        if (r11 == (-1)) goto L36;
        return new MotionPhotoMetadata(r9, r11, this.photoPresentationTimestampUs, r15, r17);
    }
}
