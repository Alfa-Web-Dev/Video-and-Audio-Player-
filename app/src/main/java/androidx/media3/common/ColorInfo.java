package androidx.media3.common;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ColorInfo {
    private static final String FIELD_CHROMA_BITDEPTH = null;
    private static final String FIELD_COLOR_RANGE = null;
    private static final String FIELD_COLOR_SPACE = null;
    private static final String FIELD_COLOR_TRANSFER = null;
    private static final String FIELD_HDR_STATIC_INFO = null;
    private static final String FIELD_LUMA_BITDEPTH = null;
    public static final ColorInfo SDR_BT709_LIMITED = null;
    public static final ColorInfo SRGB_BT709_FULL = null;
    public final int chromaBitdepth;
    public final int colorRange;
    public final int colorSpace;
    public final int colorTransfer;
    private int hashCode;

    @Nullable
    public final byte[] hdrStaticInfo;
    public final int lumaBitdepth;

    /* JADX INFO: renamed from: androidx.media3.common.ColorInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private int chromaBitdepth;
        private int colorRange;
        private int colorSpace;
        private int colorTransfer;

        @Nullable
        private byte[] hdrStaticInfo;
        private int lumaBitdepth;

        /* synthetic */ Builder(ColorInfo r3, AnonymousClass1 r4) {
            this(r3);
        }

        public ColorInfo build() {
            return new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, this.hdrStaticInfo, this.lumaBitdepth, this.chromaBitdepth, null);
        }

        @CanIgnoreReturnValue
        public Builder setChromaBitdepth(int r3) {
            this.chromaBitdepth = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setColorRange(int r3) {
            this.colorRange = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setColorSpace(int r3) {
            this.colorSpace = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setColorTransfer(int r3) {
            this.colorTransfer = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setHdrStaticInfo(@Nullable byte[] r3) {
            this.hdrStaticInfo = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setLumaBitdepth(int r3) {
            this.lumaBitdepth = r3;
            return this;
        }

        public Builder() {
            this.colorSpace = -1;
            this.colorRange = -1;
            this.colorTransfer = -1;
            this.lumaBitdepth = -1;
            this.chromaBitdepth = -1;
        }

        private Builder(ColorInfo r3) {
            this.colorSpace = r3.colorSpace;
            this.colorRange = r3.colorRange;
            this.colorTransfer = r3.colorTransfer;
            this.hdrStaticInfo = r3.hdrStaticInfo;
            this.lumaBitdepth = r3.lumaBitdepth;
            this.chromaBitdepth = r3.chromaBitdepth;
        }
    }

    static {
        SDR_BT709_LIMITED = new Builder().setColorSpace(1).setColorRange(2).setColorTransfer(3).build();
        SRGB_BT709_FULL = new Builder().setColorSpace(1).setColorRange(1).setColorTransfer(2).build();
        FIELD_COLOR_SPACE = Util.intToStringMaxRadix(0);
        FIELD_COLOR_RANGE = Util.intToStringMaxRadix(1);
        FIELD_COLOR_TRANSFER = Util.intToStringMaxRadix(2);
        FIELD_HDR_STATIC_INFO = Util.intToStringMaxRadix(3);
        FIELD_LUMA_BITDEPTH = Util.intToStringMaxRadix(4);
        FIELD_CHROMA_BITDEPTH = Util.intToStringMaxRadix(5);
    }

    /* synthetic */ ColorInfo(int r3, int r4, int r5, byte[] r6, int r7, int r8, AnonymousClass1 r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    private static String chromaBitdepthToString(int r3) {
        if (r3 != (-1)) goto L5;
        return "NA";
    L5:
        return r3 + "bit Chroma";
    }

    private static String colorRangeToString(int r3) {
        if (r3 != (-1)) goto L5;
        return "Unset color range";
    L5:
        if (r3 != 1) goto L7;
        return "Full range";
    L7:
        if (r3 != 2) goto L9;
        return "Limited range";
    L9:
        return "Undefined color range " + r3;
    }

    public static int colorSpaceToIsoColorPrimaries(int r3) {
        if (r3 != 2) goto L5;
        return 5;
    L5:
        if (r3 == 6) goto L8;
        return 1;
    L8:
        return 9;
    }

    public static int colorSpaceToIsoMatrixCoefficients(int r3) {
        if (r3 == 2) goto L9;
        if (r3 == 6) goto L7;
        return 1;
    L7:
        return 9;
    L9:
        return 6;
    }

    private static String colorSpaceToString(int r3) {
        if (r3 != (-1)) goto L5;
        return "Unset color space";
    L5:
        if (r3 != 6) goto L7;
        return "BT2020";
    L7:
        if (r3 != 1) goto L9;
        return "BT709";
    L9:
        if (r3 != 2) goto L11;
        return "BT601";
    L11:
        return "Undefined color space " + r3;
    }

    public static int colorTransferToIsoTransferCharacteristics(int r3) {
        if (r3 != 1) goto L5;
        return 8;
    L5:
        if (r3 != 2) goto L7;
        return 13;
    L7:
        if (r3 != 6) goto L9;
        return 16;
    L9:
        if (r3 != 7) goto L11;
        return 18;
    L11:
        if (r3 == 10) goto L13;
        return 1;
    L13:
        return 4;
    }

    private static String colorTransferToString(int r3) {
        if (r3 != (-1)) goto L5;
        return "Unset color transfer";
    L5:
        if (r3 != 10) goto L7;
        return "Gamma 2.2";
    L7:
        if (r3 != 1) goto L9;
        return "Linear";
    L9:
        if (r3 != 2) goto L11;
        return "sRGB";
    L11:
        if (r3 != 3) goto L13;
        return "SDR SMPTE 170M";
    L13:
        if (r3 != 6) goto L15;
        return "ST2084 PQ";
    L15:
        if (r3 != 7) goto L17;
        return "HLG";
    L17:
        return "Undefined color transfer " + r3;
    }

    public static ColorInfo fromBundle(Bundle r8) {
        return new ColorInfo(r8.getInt(FIELD_COLOR_SPACE, -1), r8.getInt(FIELD_COLOR_RANGE, -1), r8.getInt(FIELD_COLOR_TRANSFER, -1), r8.getByteArray(FIELD_HDR_STATIC_INFO), r8.getInt(FIELD_LUMA_BITDEPTH, -1), r8.getInt(FIELD_CHROMA_BITDEPTH, -1));
    }

    @EnsuresNonNullIf
    public static boolean isEquivalentToAssumedSdrDefault(@Nullable ColorInfo r4) {
        if (r4 != null) goto L5;
        return true;
    L5:
        int r3 = r4.colorSpace;
        if (r3 == (-1)) goto L9;
        if (r3 == 1) goto L9;
        if (r3 == 2) goto L9;
        return false;
    L9:
        int r5 = r4.colorRange;
        if (r5 == (-1)) goto L12;
        if (r5 == 2) goto L12;
        return false;
    L12:
        int r6 = r4.colorTransfer;
        if (r6 == (-1)) goto L17;
        if (r6 == 3) goto L17;
        return false;
    L17:
        if (r4.hdrStaticInfo != null) goto L29;
        int r7 = r4.chromaBitdepth;
        if (r7 == (-1)) goto L21;
        if (r7 == 8) goto L21;
        return false;
    L21:
        int r8 = r4.lumaBitdepth;
        if (r8 == (-1)) goto L24;
        if (r8 == 8) goto L24;
        return false;
    L24:
        return true;
    L29:
        return false;
    }

    public static boolean isTransferHdr(@Nullable ColorInfo r3) {
        if (r3 == null) goto L9;
        int r4 = r3.colorTransfer;
        if (r4 != 7) goto L6;
        return true;
    L6:
        if (r4 != 6) goto L12;
        return true;
    L12:
        return false;
    L9:
        return false;
    }

    @Pure
    public static int isoColorPrimariesToColorSpace(int r3) {
        if (r3 != 1) goto L5;
        return 1;
    L5:
        if (r3 != 9) goto L7;
        return 6;
    L7:
        if (r3 != 4) goto L9;
        return 2;
    L9:
        if (r3 == 5) goto L19;
        if (r3 != 6) goto L12;
        return 2;
    L12:
        if (r3 == 7) goto L21;
        return -1;
    L21:
        return 2;
    L19:
        return 2;
    }

    @Pure
    public static int isoTransferCharacteristicsToColorTransfer(int r3) {
        if (r3 != 1) goto L5;
        return 3;
    L5:
        if (r3 != 4) goto L7;
        return 10;
    L7:
        if (r3 != 13) goto L9;
        return 2;
    L9:
        if (r3 != 16) goto L11;
        return 6;
    L11:
        if (r3 == 18) goto L16;
        if (r3 == 6) goto L24;
        if (r3 == 7) goto L25;
        return -1;
    L25:
        return 3;
    L24:
        return 3;
    L16:
        return 7;
    }

    private static String lumaBitdepthToString(int r3) {
        if (r3 != (-1)) goto L5;
        return "NA";
    L5:
        return r3 + "bit Luma";
    }

    public Builder buildUpon() {
        return new Builder(this, null);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L23:
        return false;
    L8:
        if (ColorInfo.class != r5.getClass()) goto L23;
        ColorInfo r6 = (ColorInfo) r5;
        if (this.colorSpace != r6.colorSpace) goto L23;
        if (this.colorRange != r6.colorRange) goto L23;
        if (this.colorTransfer != r6.colorTransfer) goto L23;
        if (Arrays.equals(this.hdrStaticInfo, r6.hdrStaticInfo) == false) goto L23;
        if (this.lumaBitdepth != r6.lumaBitdepth) goto L23;
        if (this.chromaBitdepth != r6.chromaBitdepth) goto L23;
        return true;
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L6;
        this.hashCode = ((((((((((527 + this.colorSpace) * 31) + this.colorRange) * 31) + this.colorTransfer) * 31) + Arrays.hashCode(this.hdrStaticInfo)) * 31) + this.lumaBitdepth) * 31) + this.chromaBitdepth;
    L6:
        return this.hashCode;
    }

    public boolean isBitdepthValid() {
        if (this.lumaBitdepth != (-1)) goto L5;
        return false;
    L5:
        if (this.chromaBitdepth == (-1)) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isDataSpaceValid() {
        if (this.colorSpace != (-1)) goto L5;
        return false;
    L5:
        if (this.colorRange != (-1)) goto L7;
        return false;
    L7:
        if (this.colorTransfer == (-1)) goto L13;
        return true;
    L13:
        return false;
    }

    public boolean isValid() {
        if (isBitdepthValid() == false) goto L5;
        return true;
    L5:
        if (isDataSpaceValid() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        r3.putInt(FIELD_COLOR_SPACE, this.colorSpace);
        r3.putInt(FIELD_COLOR_RANGE, this.colorRange);
        r3.putInt(FIELD_COLOR_TRANSFER, this.colorTransfer);
        r3.putByteArray(FIELD_HDR_STATIC_INFO, this.hdrStaticInfo);
        r3.putInt(FIELD_LUMA_BITDEPTH, this.lumaBitdepth);
        r3.putInt(FIELD_CHROMA_BITDEPTH, this.chromaBitdepth);
        return r3;
    }

    public String toLogString() {
        if (isDataSpaceValid() == false) goto L5;
        String r3 = Util.formatInvariant("%s/%s/%s", new Object[]{colorSpaceToString(this.colorSpace), colorRangeToString(this.colorRange), colorTransferToString(this.colorTransfer)});
    L7:
        if (isBitdepthValid() == false) goto L9;
        String r4 = this.lumaBitdepth + "/" + this.chromaBitdepth;
    L11:
        return r3 + "/" + r4;
    L9:
        r4 = "NA/NA";
        goto L11
    L5:
        r3 = "NA/NA/NA";
        goto L7
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("ColorInfo(");
        r3.append(colorSpaceToString(this.colorSpace));
        r3.append(", ");
        r3.append(colorRangeToString(this.colorRange));
        r3.append(", ");
        r3.append(colorTransferToString(this.colorTransfer));
        r3.append(", ");
        if (this.hdrStaticInfo == null) goto L5;
        boolean r4 = true;
    L6:
        r3.append(r4);
        r3.append(", ");
        r3.append(lumaBitdepthToString(this.lumaBitdepth));
        r3.append(", ");
        r3.append(chromaBitdepthToString(this.chromaBitdepth));
        r3.append(")");
        return r3.toString();
    L5:
        r4 = false;
        goto L6
    }

    private ColorInfo(int r3, int r4, int r5, @Nullable byte[] r6, int r7, int r8) {
        this.colorSpace = r3;
        this.colorRange = r4;
        this.colorTransfer = r5;
        this.hdrStaticInfo = r6;
        this.lumaBitdepth = r7;
        this.chromaBitdepth = r8;
    }
}
