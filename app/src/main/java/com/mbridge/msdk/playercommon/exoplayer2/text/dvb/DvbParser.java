package com.mbridge.msdk.playercommon.exoplayer2.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class DvbParser {
    private static final int DATA_TYPE_24_TABLE_DATA = 32;
    private static final int DATA_TYPE_28_TABLE_DATA = 33;
    private static final int DATA_TYPE_2BP_CODE_STRING = 16;
    private static final int DATA_TYPE_48_TABLE_DATA = 34;
    private static final int DATA_TYPE_4BP_CODE_STRING = 17;
    private static final int DATA_TYPE_8BP_CODE_STRING = 18;
    private static final int DATA_TYPE_END_LINE = 240;
    private static final int OBJECT_CODING_PIXELS = 0;
    private static final int OBJECT_CODING_STRING = 1;
    private static final int PAGE_STATE_NORMAL = 0;
    private static final int REGION_DEPTH_4_BIT = 2;
    private static final int REGION_DEPTH_8_BIT = 3;
    private static final int SEGMENT_TYPE_CLUT_DEFINITION = 18;
    private static final int SEGMENT_TYPE_DISPLAY_DEFINITION = 20;
    private static final int SEGMENT_TYPE_OBJECT_DATA = 19;
    private static final int SEGMENT_TYPE_PAGE_COMPOSITION = 16;
    private static final int SEGMENT_TYPE_REGION_COMPOSITION = 17;
    private static final String TAG = "DvbParser";
    private static final byte[] defaultMap2To4 = null;
    private static final byte[] defaultMap2To8 = null;
    private static final byte[] defaultMap4To8 = null;
    private Bitmap bitmap;
    private final Canvas canvas;
    private final ClutDefinition defaultClutDefinition;
    private final DisplayDefinition defaultDisplayDefinition;
    private final Paint defaultPaint;
    private final Paint fillRegionPaint;
    private final SubtitleService subtitleService;

    private static final class ClutDefinition {
        public final int[] clutEntries2Bit;
        public final int[] clutEntries4Bit;
        public final int[] clutEntries8Bit;
        public final int id;

        public ClutDefinition(int r3, int[] r4, int[] r5, int[] r6) {
            this.id = r3;
            this.clutEntries2Bit = r4;
            this.clutEntries4Bit = r5;
            this.clutEntries8Bit = r6;
        }
    }

    private static final class DisplayDefinition {
        public final int height;
        public final int horizontalPositionMaximum;
        public final int horizontalPositionMinimum;
        public final int verticalPositionMaximum;
        public final int verticalPositionMinimum;
        public final int width;

        public DisplayDefinition(int r3, int r4, int r5, int r6, int r7, int r8) {
            this.width = r3;
            this.height = r4;
            this.horizontalPositionMinimum = r5;
            this.horizontalPositionMaximum = r6;
            this.verticalPositionMinimum = r7;
            this.verticalPositionMaximum = r8;
        }
    }

    private static final class ObjectData {
        public final byte[] bottomFieldData;
        public final int id;
        public final boolean nonModifyingColorFlag;
        public final byte[] topFieldData;

        public ObjectData(int r3, boolean r4, byte[] r5, byte[] r6) {
            this.id = r3;
            this.nonModifyingColorFlag = r4;
            this.topFieldData = r5;
            this.bottomFieldData = r6;
        }
    }

    private static final class PageComposition {
        public final SparseArray<PageRegion> regions;
        public final int state;
        public final int timeOutSecs;
        public final int version;

        public PageComposition(int r3, int r4, int r5, SparseArray<PageRegion> r6) {
            this.timeOutSecs = r3;
            this.version = r4;
            this.state = r5;
            this.regions = r6;
        }
    }

    private static final class PageRegion {
        public final int horizontalAddress;
        public final int verticalAddress;

        public PageRegion(int r3, int r4) {
            this.horizontalAddress = r3;
            this.verticalAddress = r4;
        }
    }

    private static final class RegionComposition {
        public final int clutId;
        public final int depth;
        public final boolean fillFlag;
        public final int height;
        public final int id;
        public final int levelOfCompatibility;
        public final int pixelCode2Bit;
        public final int pixelCode4Bit;
        public final int pixelCode8Bit;
        public final SparseArray<RegionObject> regionObjects;
        public final int width;

        public RegionComposition(int r3, boolean r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, SparseArray<RegionObject> r13) {
            this.id = r3;
            this.fillFlag = r4;
            this.width = r5;
            this.height = r6;
            this.levelOfCompatibility = r7;
            this.depth = r8;
            this.clutId = r9;
            this.pixelCode8Bit = r10;
            this.pixelCode4Bit = r11;
            this.pixelCode2Bit = r12;
            this.regionObjects = r13;
        }

        public void mergeFrom(RegionComposition r5) {
            if (r5 == null) goto L8;
            SparseArray<RegionObject> r6 = r5.regionObjects;
            int r3 = 0;
        L6:
            if (r3 >= r6.size()) goto L10;
            this.regionObjects.put(r6.keyAt(r3), r6.valueAt(r3));
            r3 = r3 + 1;
            goto L6
        L10:
            return;
        }
    }

    private static final class RegionObject {
        public final int backgroundPixelCode;
        public final int foregroundPixelCode;
        public final int horizontalPosition;
        public final int provider;
        public final int type;
        public final int verticalPosition;

        public RegionObject(int r3, int r4, int r5, int r6, int r7, int r8) {
            this.type = r3;
            this.provider = r4;
            this.horizontalPosition = r5;
            this.verticalPosition = r6;
            this.foregroundPixelCode = r7;
            this.backgroundPixelCode = r8;
        }
    }

    private static final class SubtitleService {
        public final SparseArray<ClutDefinition> ancillaryCluts;
        public final SparseArray<ObjectData> ancillaryObjects;
        public final int ancillaryPageId;
        public final SparseArray<ClutDefinition> cluts;
        public DisplayDefinition displayDefinition;
        public final SparseArray<ObjectData> objects;
        public PageComposition pageComposition;
        public final SparseArray<RegionComposition> regions;
        public final int subtitlePageId;

        public SubtitleService(int r3, int r4) {
            this.regions = new SparseArray();
            this.cluts = new SparseArray();
            this.objects = new SparseArray();
            this.ancillaryCluts = new SparseArray();
            this.ancillaryObjects = new SparseArray();
            this.subtitlePageId = r3;
            this.ancillaryPageId = r4;
        }

        public void reset() {
            this.regions.clear();
            this.cluts.clear();
            this.objects.clear();
            this.ancillaryCluts.clear();
            this.ancillaryObjects.clear();
            this.displayDefinition = null;
            this.pageComposition = null;
        }
    }

    static {
        defaultMap2To4 = new byte[]{0, 7, 8, 15};
        defaultMap2To8 = new byte[]{0, 119, -120, -1};
        defaultMap4To8 = new byte[]{0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    }

    public DvbParser(int r9, int r10) {
        Paint r3 = new Paint();
        this.defaultPaint = r3;
        r3.setStyle(Paint.Style.FILL_AND_STROKE);
        r3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        r3.setPathEffect(null);
        Paint r4 = new Paint();
        this.fillRegionPaint = r4;
        r4.setStyle(Paint.Style.FILL);
        r4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        r4.setPathEffect(null);
        this.canvas = new Canvas();
        this.defaultDisplayDefinition = new DisplayDefinition(AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 575, 0, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0, 575);
        this.defaultClutDefinition = new ClutDefinition(0, generateDefault2BitClutEntries(), generateDefault4BitClutEntries(), generateDefault8BitClutEntries());
        this.subtitleService = new SubtitleService(r9, r10);
    }

    private static byte[] buildClutMapTable(int r3, int r4, ParsableBitArray r5) {
        byte[] r6 = new byte[r3];
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L5;
        r6[r7] = (byte) r5.readBits(r4);
        r7 = r7 + 1;
        goto L3
    L5:
        return r6;
    }

    private static int[] generateDefault2BitClutEntries() {
        return new int[]{0, -1, ViewCompat.MEASURED_STATE_MASK, -8421505};
    }

    private static int[] generateDefault4BitClutEntries() {
        int[] r3 = new int[16];
        r3[0] = 0;
        int r4 = 1;
    L3:
        if (r4 >= 16) goto L33;
        if (r4 < 8) goto L7;
        int r6 = 127;
        if ((r4 & 1) == 0) goto L22;
        int r5 = 127;
    L24:
        if ((r4 & 2) == 0) goto L26;
        int r7 = 127;
    L28:
        if ((r4 & 4) != 0) goto L31;
        r6 = 0;
    L31:
        r3[r4] = getColor(255, r5, r7, r6);
    L32:
        r4 = r4 + 1;
        goto L3
    L26:
        r7 = 0;
        goto L28
    L22:
        r5 = 0;
        goto L24
    L7:
        if ((r4 & 1) == 0) goto L9;
        int r8 = 255;
    L11:
        if ((r4 & 2) == 0) goto L13;
        int r9 = 255;
    L15:
        if ((r4 & 4) == 0) goto L17;
        int r10 = 255;
    L18:
        r3[r4] = getColor(255, r8, r9, r10);
        goto L32
    L17:
        r10 = 0;
        goto L18
    L13:
        r9 = 0;
        goto L15
    L9:
        r8 = 0;
        goto L11
    L33:
        return r3;
    }

    private static int[] generateDefault8BitClutEntries() {
        int[] r3 = new int[256];
        r3[0] = 0;
        int r4 = 0;
    L3:
        if (r4 >= 256) goto L129;
        int r5 = 255;
        if (r4 < 8) goto L7;
        int r6 = r4 & 136;
        int r7 = 170;
        int r8 = 85;
        if (r6 == 0) goto L104;
        if (r6 == 8) goto L79;
        int r9 = 43;
        if (r6 == 128) goto L54;
        if (r6 != 136) goto L128;
        if ((r4 & 1) == 0) goto L31;
        int r10 = 43;
    L33:
        if ((r4 & 16) == 0) goto L35;
        int r11 = 85;
    L36:
        int r12 = r10 + r11;
        if ((r4 & 2) == 0) goto L39;
        int r13 = 43;
    L41:
        if ((r4 & 32) == 0) goto L43;
        int r14 = 85;
    L44:
        int r15 = r13 + r14;
        if ((r4 & 4) != 0) goto L49;
        r9 = 0;
    L49:
        if ((r4 & 64) != 0) goto L52;
        r8 = 0;
    L52:
        r3[r4] = getColor(255, r12, r15, r9 + r8);
        goto L128
    L43:
        r14 = 0;
        goto L44
    L39:
        r13 = 0;
        goto L41
    L35:
        r11 = 0;
        goto L36
    L31:
        r10 = 0;
    L128:
        r4 = r4 + 1;
        goto L3
    L54:
        if ((r4 & 1) == 0) goto L56;
        int r16 = 43;
    L57:
        int r17 = r16 + 127;
        if ((r4 & 16) == 0) goto L60;
        int r18 = 85;
    L61:
        int r19 = r17 + r18;
        if ((r4 & 2) == 0) goto L64;
        int r20 = 43;
    L65:
        int r21 = r20 + 127;
        if ((r4 & 32) == 0) goto L68;
        int r110 = 85;
    L69:
        int r22 = r21 + r110;
        if ((r4 & 4) != 0) goto L73;
        r9 = 0;
    L73:
        int r23 = r9 + 127;
        if ((r4 & 64) != 0) goto L77;
        r8 = 0;
    L77:
        r3[r4] = getColor(255, r19, r22, r23 + r8);
        goto L128
    L68:
        r110 = 0;
        goto L69
    L64:
        r20 = 0;
        goto L65
    L60:
        r18 = 0;
        goto L61
    L56:
        r16 = 0;
        goto L57
    L79:
        if ((r4 & 1) == 0) goto L81;
        int r24 = 85;
    L83:
        if ((r4 & 16) == 0) goto L85;
        int r25 = 170;
    L86:
        int r26 = r24 + r25;
        if ((r4 & 2) == 0) goto L89;
        int r27 = 85;
    L91:
        if ((r4 & 32) == 0) goto L93;
        int r28 = 170;
    L94:
        int r29 = r27 + r28;
        if ((r4 & 4) != 0) goto L99;
        r8 = 0;
    L99:
        if ((r4 & 64) != 0) goto L102;
        r7 = 0;
    L102:
        r3[r4] = getColor(127, r26, r29, r8 + r7);
        goto L128
    L93:
        r28 = 0;
        goto L94
    L89:
        r27 = 0;
        goto L91
    L85:
        r25 = 0;
        goto L86
    L81:
        r24 = 0;
        goto L83
    L104:
        if ((r4 & 1) == 0) goto L106;
        int r30 = 85;
    L108:
        if ((r4 & 16) == 0) goto L110;
        int r31 = 170;
    L111:
        int r32 = r30 + r31;
        if ((r4 & 2) == 0) goto L114;
        int r33 = 85;
    L116:
        if ((r4 & 32) == 0) goto L118;
        int r34 = 170;
    L119:
        int r35 = r33 + r34;
        if ((r4 & 4) != 0) goto L124;
        r8 = 0;
    L124:
        if ((r4 & 64) != 0) goto L127;
        r7 = 0;
    L127:
        r3[r4] = getColor(255, r32, r35, r8 + r7);
        goto L128
    L118:
        r34 = 0;
        goto L119
    L114:
        r33 = 0;
        goto L116
    L110:
        r31 = 0;
        goto L111
    L106:
        r30 = 0;
        goto L108
    L7:
        if ((r4 & 1) == 0) goto L9;
        int r36 = 255;
    L11:
        if ((r4 & 2) == 0) goto L13;
        int r37 = 255;
    L15:
        if ((r4 & 4) != 0) goto L18;
        r5 = 0;
    L18:
        r3[r4] = getColor(63, r36, r37, r5);
        goto L128
    L13:
        r37 = 0;
        goto L15
    L9:
        r36 = 0;
        goto L11
    L129:
        return r3;
    }

    private static int getColor(int r3, int r4, int r5, int r6) {
        return (((r3 << 24) | (r4 << 16)) | (r5 << 8)) | r6;
    }

    private static int paint2BitPixelCodeString(ParsableBitArray r9, int[] r10, byte[] r11, int r12, int r13, Paint r14, Canvas r15) {
        boolean r3 = false;
    L3:
        int r4 = r9.readBits(2);
        if (r4 == 0) goto L7;
        r3 = r3;
        int r8 = 1;
    L25:
        if (r8 == 0) goto L30;
        if (r14 == null) goto L30;
        if (r11 == null) goto L29;
        r4 = r11[r4];
    L29:
        r14.setColor(r10[r4]);
        r15.drawRect(r12, r13, r12 + r8, 1 + r13, r14);
    L30:
        r12 = r12 + r8;
        if (r3 == true) goto L32;
        r3 = r3;
        goto L3
    L32:
        return r12;
    L7:
        if (r9.readBit() == false) goto L11;
        int r5 = r9.readBits(3) + 3;
        int r6 = r9.readBits(2);
    L9:
        r3 = r3;
        r8 = r5;
        r4 = r6;
        goto L25
    L11:
        if (r9.readBit() == false) goto L14;
        r8 = 1;
    L13:
        r4 = 0;
        goto L25
    L14:
        int r7 = r9.readBits(2);
        if (r7 == 0) goto L24;
        if (r7 == 1) goto L23;
        if (r7 == 2) goto L22;
        if (r7 == 3) goto L21;
        r3 = r3;
    L20:
        r4 = 0;
        r8 = 0;
        goto L25
    L21:
        r5 = r9.readBits(8) + 29;
        r6 = r9.readBits(2);
        goto L9
    L22:
        r5 = r9.readBits(4) + 12;
        r6 = r9.readBits(2);
        goto L9
    L23:
        r8 = 2;
        goto L13
    L24:
        r3 = true;
        goto L20
    }

    private static int paint4BitPixelCodeString(ParsableBitArray r9, int[] r10, byte[] r11, int r12, int r13, Paint r14, Canvas r15) {
        boolean r3 = false;
    L3:
        int r4 = r9.readBits(4);
        if (r4 == 0) goto L7;
        r3 = r3;
        int r8 = 1;
    L28:
        if (r8 == 0) goto L33;
        if (r14 == null) goto L33;
        if (r11 == null) goto L32;
        r4 = r11[r4];
    L32:
        r14.setColor(r10[r4]);
        r15.drawRect(r12, r13, r12 + r8, 1 + r13, r14);
    L33:
        r12 = r12 + r8;
        if (r3 == true) goto L35;
        r3 = r3;
        goto L3
    L35:
        return r12;
    L7:
        if (r9.readBit() == true) goto L15;
        int r5 = r9.readBits(3);
        if (r5 == 0) goto L12;
        r8 = r5 + 2;
    L11:
        r4 = 0;
        goto L28
    L12:
        r3 = true;
    L13:
        r4 = 0;
        r8 = 0;
        goto L28
    L15:
        if (r9.readBit() == true) goto L18;
        int r6 = r9.readBits(2) + 4;
        int r7 = r9.readBits(4);
    L17:
        r3 = r3;
        r8 = r6;
        r4 = r7;
        goto L28
    L18:
        int r16 = r9.readBits(2);
        if (r16 == 0) goto L27;
        if (r16 == 1) goto L26;
        if (r16 == 2) goto L25;
        if (r16 == 3) goto L24;
        r3 = r3;
        goto L13
    L24:
        r6 = r9.readBits(8) + 25;
        r7 = r9.readBits(4);
        goto L17
    L25:
        r6 = r9.readBits(4) + 9;
        r7 = r9.readBits(4);
        goto L17
    L26:
        r4 = 0;
        r8 = 2;
        r3 = r3;
        goto L28
    L27:
        r8 = 1;
        goto L11
    }

    private static int paint8BitPixelCodeString(ParsableBitArray r9, int[] r10, byte[] r11, int r12, int r13, Paint r14, Canvas r15) {
        boolean r3 = false;
    L3:
        int r4 = r9.readBits(8);
        if (r4 == 0) goto L7;
        boolean r7 = r3;
        int r8 = 1;
    L13:
        if (r8 == 0) goto L18;
        if (r14 == null) goto L18;
        if (r11 == null) goto L17;
        r4 = r11[r4];
    L17:
        r14.setColor(r10[r4]);
        r15.drawRect(r12, r13, r12 + r8, 1 + r13, r14);
    L18:
        r12 = r12 + r8;
        if (r7 == true) goto L20;
        r3 = r7;
        goto L3
    L20:
        return r12;
    L7:
        if (r9.readBit() == true) goto L12;
        int r5 = r9.readBits(7);
        if (r5 == 0) goto L11;
        r7 = r3;
        r8 = r5;
        r4 = 0;
        goto L13
    L11:
        r7 = true;
        r4 = 0;
        r8 = 0;
        goto L13
    L12:
        r7 = r3;
        r8 = r9.readBits(7);
        r4 = r9.readBits(8);
        goto L13
    }

    private static void paintPixelDataSubBlock(byte[] r8, int[] r9, int r10, int r11, int r12, Paint r13, Canvas r14) {
        ParsableBitArray r3 = new ParsableBitArray(r8);
        byte[] r7 = null;
        int r4 = r11;
        int r5 = r12;
        byte[] r15 = null;
    L4:
        if (r3.bitsLeft() == 0) goto L37;
        int r6 = r3.readBits(8);
        if (r6 != 240) goto L8;
        r5 = r5 + 2;
        r4 = r11;
        goto L4
    L8:
        switch(r6) {
            case 16: goto L23;
            case 17: goto L16;
            case 18: goto L15;
            default: goto L10;
        };
    L15:
        r4 = paint8BitPixelCodeString(r3, r9, null, r4, r5, r13, r14);
        goto L4
    L16:
        int[] r16 = r9;
        Paint r17 = r13;
        Canvas r18 = r14;
        if (r10 != 3) goto L20;
        byte[] r19 = defaultMap4To8;
    L21:
        r4 = paint4BitPixelCodeString(r3, r16, r19, r4, r5, r17, r18);
        r3.byteAlign();
        r13 = r17;
        r9 = r16;
    L22:
        r14 = r18;
        goto L4
    L20:
        r19 = null;
        goto L21
    L23:
        int[] r20 = r9;
        Paint r21 = r13;
        r18 = r14;
        if (r10 != 3) goto L30;
        if (r15 != null) goto L28;
        byte[] r110 = defaultMap2To8;
    L27:
        byte[] r22 = r110;
    L35:
        r4 = paint2BitPixelCodeString(r3, r20, r22, r4, r5, r21, r18);
        r3.byteAlign();
        r9 = r20;
        r13 = r21;
        goto L22
    L28:
        r22 = r15;
        goto L35
    L30:
        if (r10 != 2) goto L34;
        if (r7 != null) goto L33;
        r110 = defaultMap2To4;
        goto L27
    L33:
        r22 = r7;
        goto L35
    L34:
        r22 = null;
        goto L35
    L10:
        switch(r6) {
            case 32: goto L14;
            case 33: goto L13;
            case 34: goto L12;
            default: goto L4;
        };
    L12:
        r15 = buildClutMapTable(16, 8, r3);
        goto L4
    L13:
        r15 = buildClutMapTable(4, 8, r3);
        goto L4
    L14:
        r7 = buildClutMapTable(4, 4, r3);
        goto L4
    }

    private static void paintPixelDataSubBlocks(ObjectData r7, ClutDefinition r8, int r9, int r10, int r11, Paint r12, Canvas r13) {
        if (r9 != 3) goto L7;
        int[] r14 = r8.clutEntries8Bit;
    L5:
        int[] r3 = r14;
        paintPixelDataSubBlock(r7.topFieldData, r3, r9, r10, r11, r12, r13);
        paintPixelDataSubBlock(r7.bottomFieldData, r3, r9, r10, r11 + 1, r12, r13);
        return;
    L7:
        if (r9 != 2) goto L9;
        r14 = r8.clutEntries4Bit;
        goto L5
    L9:
        r14 = r8.clutEntries2Bit;
        goto L5
    }

    private static ClutDefinition parseClutDefinition(ParsableBitArray r24, int r25) {
        int r3 = 8;
        int r4 = r24.readBits(8);
        r24.skipBits(8);
        int r5 = 2;
        int r6 = r25 - 2;
        int[] r7 = generateDefault2BitClutEntries();
        int[] r8 = generateDefault4BitClutEntries();
        int[] r9 = generateDefault8BitClutEntries();
    L3:
        if (r6 <= 0) goto L20;
        int r10 = r24.readBits(r3);
        int r11 = r24.readBits(r3);
        if ((r11 & 128) == 0) goto L8;
        int[] r12 = r7;
    L12:
        if ((r11 & 1) == 0) goto L14;
        int r13 = r24.readBits(r3);
        int r14 = r24.readBits(r3);
        int r15 = r24.readBits(r3);
        int r16 = r24.readBits(r3);
        int r17 = r6 - 6;
    L16:
        if (r13 != 0) goto L18;
        r16 = 255;
        r14 = 0;
        r15 = 0;
    L18:
        double r18 = r13;
        double r19 = r14 - 128;
        double r110 = r15 - 128;
        r12[r10] = getColor((byte) (255 - (r16 & 255)), Util.constrainValue((int) (r18 + (1.402d * r19)), 0, 255), Util.constrainValue((int) ((r18 - (0.34414d * r110)) - (r19 * 0.71414d)), 0, 255), Util.constrainValue((int) (r18 + (r110 * 1.772d)), 0, 255));
        r6 = r17;
        r4 = r4;
        r3 = 8;
        r5 = 2;
        goto L3
    L14:
        int r111 = r24.readBits(6) << r5;
        int r112 = r24.readBits(4) << 4;
        r15 = r24.readBits(4) << 4;
        r17 = r6 - 4;
        r16 = r24.readBits(r5) << 6;
        r13 = r111;
        r14 = r112;
        goto L16
    L8:
        if ((r11 & 64) == 0) goto L10;
        r12 = r8;
        goto L12
    L10:
        r12 = r9;
        goto L12
    L20:
        return new ClutDefinition(r4, r7, r8, r9);
    }

    private static DisplayDefinition parseDisplayDefinition(ParsableBitArray r9) {
        r9.skipBits(4);
        boolean r3 = r9.readBit();
        r9.skipBits(3);
        int r4 = r9.readBits(16);
        int r5 = r9.readBits(16);
        if (r3 == false) goto L5;
        int r6 = r9.readBits(16);
        int r7 = r9.readBits(16);
        int r8 = r9.readBits(16);
        int r10 = r9.readBits(16);
        int r11 = r7;
        int r12 = r8;
        int r13 = r6;
    L7:
        return new DisplayDefinition(r4, r5, r13, r11, r12, r10);
    L5:
        r13 = 0;
        r12 = 0;
        r11 = r4;
        r10 = r5;
        goto L7
    }

    private static ObjectData parseObjectData(ParsableBitArray r6) {
        int r3 = r6.readBits(16);
        r6.skipBits(4);
        int r4 = r6.readBits(2);
        boolean r5 = r6.readBit();
        r6.skipBits(1);
        byte[] r7 = null;
        if (r4 != 1) goto L5;
        r6.skipBits(r6.readBits(8) * 16);
    L11:
        byte[] r8 = r7;
    L13:
        return new ObjectData(r3, r5, r7, r8);
    L5:
        if (r4 != 0) goto L11;
        int r9 = r6.readBits(16);
        int r10 = r6.readBits(16);
        if (r9 <= 0) goto L9;
        r7 = new byte[r9];
        r6.readBytes(r7, 0, r9);
    L9:
        if (r10 <= 0) goto L11;
        r8 = new byte[r10];
        r6.readBytes(r8, 0, r10);
        goto L13
    }

    private static PageComposition parsePageComposition(ParsableBitArray r9, int r10) {
        int r3 = r9.readBits(8);
        int r4 = r9.readBits(4);
        int r5 = r9.readBits(2);
        r9.skipBits(2);
        int r11 = r10 - 2;
        SparseArray r6 = new SparseArray();
    L3:
        if (r11 <= 0) goto L6;
        int r7 = r9.readBits(8);
        r9.skipBits(8);
        r11 = r11 - 6;
        r6.put(r7, new PageRegion(r9.readBits(16), r9.readBits(16)));
        goto L3
    L6:
        return new PageComposition(r3, r4, r5, r6);
    }

    private static RegionComposition parseRegionComposition(ParsableBitArray r25, int r26) {
        int r3 = r25.readBits(8);
        int r4 = 4;
        r25.skipBits(4);
        boolean r5 = r25.readBit();
        r25.skipBits(3);
        int r6 = 16;
        int r7 = r25.readBits(16);
        int r8 = r25.readBits(16);
        int r9 = r25.readBits(3);
        int r10 = r25.readBits(3);
        int r11 = 2;
        r25.skipBits(2);
        int r12 = r25.readBits(8);
        int r13 = r25.readBits(8);
        int r14 = r25.readBits(4);
        int r15 = r25.readBits(2);
        r25.skipBits(2);
        int r16 = r26 - 10;
        SparseArray r17 = new SparseArray();
    L3:
        if (r16 <= 0) goto L14;
        int r18 = r25.readBits(r6);
        int r19 = r25.readBits(r11);
        int r20 = r25.readBits(r11);
        int r21 = r25.readBits(12);
        r25.skipBits(r4);
        int r22 = r25.readBits(12);
        int r110 = r16 - 6;
        if (r19 == 1) goto L10;
        int r23 = 2;
        if (r19 != 2) goto L9;
    L8:
        char r111 = '\b';
        r16 = r16 - 8;
        int r24 = r25.readBits(8);
        int r27 = r25.readBits(8);
    L12:
        r17.put(r18, new RegionObject(r19, r20, r21, r22, r24, r27));
        r6 = 16;
        r11 = r23;
        r4 = 4;
        goto L3
    L9:
        r24 = 0;
        r27 = 0;
        r16 = r110;
        r111 = '\b';
        goto L12
    L10:
        r23 = 2;
        goto L8
    L14:
        return new RegionComposition(r3, r5, r7, r8, r9, r10, r12, r13, r14, r15, r17);
    }

    private static void parseSubtitlingSegment(ParsableBitArray r6, SubtitleService r7) {
        int r3 = r6.readBits(8);
        int r4 = r6.readBits(16);
        int r5 = r6.readBits(16);
        int r8 = r6.getBytePosition() + r5;
        if ((r5 * 8) <= r6.bitsLeft()) goto L6;
        Log.w(TAG, "Data field length exceeds limit");
        r6.skipBits(r6.bitsLeft());
        return;
    L6:
        switch(r3) {
            case 16: goto L31;
            case 17: goto L23;
            case 18: goto L18;
            case 19: goto L12;
            case 20: goto L9;
            default: goto L39;
        };
    L23:
        PageComposition r9 = r7.pageComposition;
        if (r4 != r7.subtitlePageId) goto L39;
        if (r9 == null) goto L39;
        RegionComposition r10 = parseRegionComposition(r6, r5);
        if (r9.state != 0) goto L29;
        r10.mergeFrom(r7.regions.get(r10.id));
    L29:
        r7.regions.put(r10.id, r10);
    L39:
        r6.skipBytes(r8 - r6.getBytePosition());
        return;
    L9:
        if (r4 != r7.subtitlePageId) goto L39;
        r7.displayDefinition = parseDisplayDefinition(r6);
        goto L39
    L12:
        if (r4 != r7.subtitlePageId) goto L15;
        ObjectData r11 = parseObjectData(r6);
        r7.objects.put(r11.id, r11);
        goto L39
    L15:
        if (r4 != r7.ancillaryPageId) goto L39;
        ObjectData r12 = parseObjectData(r6);
        r7.ancillaryObjects.put(r12.id, r12);
        goto L39
    L18:
        if (r4 != r7.subtitlePageId) goto L21;
        ClutDefinition r13 = parseClutDefinition(r6, r5);
        r7.cluts.put(r13.id, r13);
        goto L39
    L21:
        if (r4 != r7.ancillaryPageId) goto L39;
        ClutDefinition r14 = parseClutDefinition(r6, r5);
        r7.ancillaryCluts.put(r14.id, r14);
        goto L39
    L31:
        if (r4 != r7.subtitlePageId) goto L39;
        PageComposition r15 = r7.pageComposition;
        PageComposition r16 = parsePageComposition(r6, r5);
        if (r16.state == 0) goto L35;
        r7.pageComposition = r16;
        r7.regions.clear();
        r7.cluts.clear();
        r7.objects.clear();
        goto L39
    L35:
        if (r15 == null) goto L39;
        if (r15.version == r16.version) goto L39;
        r7.pageComposition = r16;
        goto L39
    }

    public List<Cue> decode(byte[] r24, int r25) {
        ParsableBitArray r3 = new ParsableBitArray(r24, r25);
    L4:
        if (r3.bitsLeft() < 48) goto L8;
        if (r3.readBits(8) != 15) goto L8;
        parseSubtitlingSegment(r3, this.subtitleService);
    L8:
        SubtitleService r4 = this.subtitleService;
        if (r4.pageComposition == null) goto L11;
        DisplayDefinition r5 = r4.displayDefinition;
        if (r5 != null) goto L16;
        r5 = this.defaultDisplayDefinition;
    L16:
        Bitmap r6 = this.bitmap;
        if (r6 != null) goto L19;
    L22:
        Bitmap r7 = Bitmap.createBitmap(r5.width + 1, r5.height + 1, Bitmap.Config.ARGB_8888);
        this.bitmap = r7;
        this.canvas.setBitmap(r7);
    L23:
        ArrayList r8 = new ArrayList();
        SparseArray<PageRegion> r9 = this.subtitleService.pageComposition.regions;
        int r10 = 0;
    L25:
        if (r10 >= r9.size()) goto L56;
        PageRegion r11 = r9.valueAt(r10);
        RegionComposition r12 = this.subtitleService.regions.get(r9.keyAt(r10));
        int r13 = r11.horizontalAddress + r5.horizontalPositionMinimum;
        int r14 = r11.verticalAddress + r5.verticalPositionMinimum;
        float r15 = r13;
        float r16 = r14;
        this.canvas.clipRect(r15, r16, Math.min(r12.width + r13, r5.horizontalPositionMaximum), Math.min(r12.height + r14, r5.verticalPositionMaximum), Region.Op.REPLACE);
        ClutDefinition r17 = this.subtitleService.cluts.get(r12.clutId);
        if (r17 != null) goto L31;
        r17 = this.subtitleService.ancillaryCluts.get(r12.clutId);
        if (r17 != null) goto L31;
        r17 = this.defaultClutDefinition;
    L31:
        ClutDefinition r18 = r17;
        SparseArray<RegionObject> r19 = r12.regionObjects;
        int r110 = 0;
    L33:
        if (r110 >= r19.size()) goto L45;
        int r111 = r19.keyAt(r110);
        RegionObject r112 = r19.valueAt(r110);
        ObjectData r113 = this.subtitleService.objects.get(r111);
        if (r113 != null) goto L37;
        r113 = this.subtitleService.ancillaryObjects.get(r111);
    L37:
        if (r113 == null) goto L44;
        if (r113.nonModifyingColorFlag == false) goto L42;
        Paint r114 = null;
    L43:
        paintPixelDataSubBlocks(r113, r18, r12.depth, r13 + r112.horizontalPosition, r14 + r112.verticalPosition, r114, this.canvas);
        goto L44
    L42:
        r114 = this.defaultPaint;
    L44:
        r110 = r110 + 1;
        r18 = r18;
        goto L33
    L45:
        ClutDefinition r20 = r18;
        if (r12.fillFlag == false) goto L55;
        int r21 = r12.depth;
        if (r21 != 3) goto L51;
        int r22 = r20.clutEntries8Bit[r12.pixelCode8Bit];
    L54:
        this.fillRegionPaint.setColor(r22);
        this.canvas.drawRect(r15, r16, r12.width + r13, r12.height + r14, this.fillRegionPaint);
        goto L55
    L51:
        if (r21 != 2) goto L53;
        r22 = r20.clutEntries4Bit[r12.pixelCode4Bit];
        goto L54
    L53:
        r22 = r20.clutEntries2Bit[r12.pixelCode2Bit];
    L55:
        Bitmap r115 = Bitmap.createBitmap(this.bitmap, r13, r14, r12.width, r12.height);
        float r23 = r5.width;
        float r26 = r5.height;
        r8.add(new Cue(r115, r15 / r23, 0, r16 / r26, 0, r12.width / r23, r12.height / r26));
        this.canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        r10 = r10 + 1;
        goto L25
    L56:
        return r8;
    L19:
        if ((r5.width + 1) != r6.getWidth()) goto L22;
        if ((r5.height + 1) == this.bitmap.getHeight()) goto L23;
    L11:
        return Collections.EMPTY_LIST;
    }

    public void reset() {
        this.subtitleService.reset();
    }
}
