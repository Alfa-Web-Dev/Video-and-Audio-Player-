package org.jaudiotagger.audio.asf.data;

import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.jaudiotagger.audio.asf.util.Utils;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;

/* JADX INFO: loaded from: classes7.dex */
public final class GUID {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final GUID GUID_AUDIOSTREAM = null;
    public static final GUID GUID_AUDIO_ERROR_CONCEALEMENT_ABSENT = null;
    public static final GUID GUID_AUDIO_ERROR_CONCEALEMENT_INTERLEAVED = null;
    public static final GUID GUID_CONTENTDESCRIPTION = null;
    public static final GUID GUID_CONTENT_BRANDING = null;
    public static final GUID GUID_CONTENT_ENCRYPTION = null;
    public static final GUID GUID_ENCODING = null;
    public static final GUID GUID_EXTENDED_CONTENT_DESCRIPTION = null;
    public static final GUID GUID_FILE = null;
    public static final GUID GUID_HEADER = null;
    public static final GUID GUID_HEADER_EXTENSION = null;
    public static final GUID GUID_LANGUAGE_LIST = null;
    public static final int GUID_LENGTH = 16;
    public static final GUID GUID_METADATA = null;
    public static final GUID GUID_METADATA_LIBRARY = null;
    private static final Pattern GUID_PATTERN = null;
    public static final GUID GUID_STREAM = null;
    public static final GUID GUID_STREAM_BITRATE_PROPERTIES = null;
    private static final Map<GUID, GUID> GUID_TO_CONFIGURED = null;
    public static final GUID GUID_UNSPECIFIED = null;
    public static final GUID GUID_VIDEOSTREAM = null;
    public static final GUID[] KNOWN_GUIDS = null;
    public static final GUID SCRIPT_COMMAND_OBJECT = null;
    private String description;
    private int[] guidData;
    private int hash;

    static {
        GUID r3 = new GUID(new int[]{64, 164, WebmConstants.MkvEbmlElement.CUE_CLUSTER_POSITION, 73, 206, 78, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 17, WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, TsExtractor.TS_STREAM_TYPE_AC4, 0, 160, 201, 3, 72, 246}, "Audio error concealment absent.");
        GUID_AUDIO_ERROR_CONCEALEMENT_ABSENT = r3;
        GUID_AUDIO_ERROR_CONCEALEMENT_INTERLEAVED = new GUID(new int[]{64, 164, WebmConstants.MkvEbmlElement.CUE_CLUSTER_POSITION, 73, 206, 78, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 17, WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, TsExtractor.TS_STREAM_TYPE_AC4, 0, 160, 201, 3, 72, 246}, "Interleaved audio error concealment.");
        GUID r4 = new GUID(new int[]{64, 158, 105, 248, 77, 91, 207, 17, 168, 253, 0, 128, 95, 92, 68, 43}, " Audio stream");
        GUID_AUDIOSTREAM = r4;
        GUID r14 = new GUID(new int[]{250, WebmConstants.MkvEbmlElement.CUE_TIME, 17, 34, 35, 189, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 17, 180, WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, 0, 160, 201, 85, MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 110}, "Content Branding");
        GUID_CONTENT_BRANDING = r14;
        GUID r13 = new GUID(new int[]{WebmConstants.MkvEbmlElement.REFERENCE_BLOCK, WebmConstants.MkvEbmlElement.CUE_TIME, 17, 34, 35, 189, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 17, 180, WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, 0, 160, 201, 85, MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 110}, "Content Encryption Object");
        GUID_CONTENT_ENCRYPTION = r13;
        GUID r5 = new GUID(new int[]{51, 38, 178, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 142, 102, 207, 17, WebmConstants.MkvEbmlElement.BLOCK_MORE, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 0, 170, 0, 98, 206, 108}, "Content Description");
        GUID_CONTENTDESCRIPTION = r5;
        GUID r6 = new GUID(new int[]{64, 82, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 134, 29, 49, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 17, WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, 164, 0, 160, 201, 3, 72, 246}, "Encoding description");
        GUID_ENCODING = r6;
        GUID r8 = new GUID(new int[]{64, 164, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 7, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 17, 151, 240, 0, 160, 201, 94, 168, 80}, "Extended Content Description");
        GUID_EXTENDED_CONTENT_DESCRIPTION = r8;
        GUID r7 = new GUID(new int[]{WebmConstants.MkvEbmlElement.BLOCK, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, WebmConstants.MkvEbmlElement.PREV_SIZE, 140, 71, 169, 207, 17, 142, 228, 0, 192, 12, 32, 83, 101}, "File header");
        GUID_FILE = r7;
        GUID r9 = new GUID(new int[]{48, 38, 178, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 142, 102, 207, 17, WebmConstants.MkvEbmlElement.BLOCK_MORE, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 0, 170, 0, 98, 206, 108}, "Asf header");
        GUID_HEADER = r9;
        GUID r10 = new GUID(new int[]{WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, 3, 191, 95, 46, 169, 207, 17, 142, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 0, 192, 12, 32, 83, 101}, "Header Extension");
        GUID_HEADER_EXTENSION = r10;
        GUID r11 = new GUID(new int[]{169, 70, 67, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 224, 239, MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 75, 178, 41, 57, 62, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, 65, 92, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE}, "Language List");
        GUID_LANGUAGE_LIST = r11;
        GUID r12 = new GUID(new int[]{234, 203, 248, 197, 175, 91, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 72, 132, 103, 170, 140, 68, 250, 76, 202}, "Metadata");
        GUID_METADATA = r12;
        GUID r15 = new GUID(new int[]{148, 28, 35, 68, 152, 148, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 73, WebmConstants.MkvEbmlElement.BLOCK, 65, 29, 19, 78, 69, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 84}, "Metadata Library");
        GUID_METADATA_LIBRARY = r15;
        GUID_PATTERN = Pattern.compile("[a-f0-9]{8}\\-[a-f0-9]{4}\\-[a-f0-9]{4}\\-[a-f0-9]{4}\\-[a-f0-9]{12}", 2);
        GUID r16 = new GUID(new int[]{145, 7, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, 169, 207, 17, 142, 230, 0, 192, 12, 32, 83, 101}, "Stream");
        GUID_STREAM = r16;
        GUID r17 = new GUID(new int[]{206, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 248, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 141, 70, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 17, 141, 130, 0, 96, 151, 201, 162, 178}, "Stream bitrate properties");
        GUID_STREAM_BITRATE_PROPERTIES = r17;
        GUID r18 = new GUID(new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, "Unspecified");
        GUID_UNSPECIFIED = r18;
        GUID r19 = new GUID(new int[]{192, 239, 25, TsExtractor.TS_PACKET_SIZE, 77, 91, 207, 17, 168, 253, 0, 128, 95, 92, 68, 43}, "Video stream");
        GUID_VIDEOSTREAM = r19;
        GUID r110 = new GUID(new int[]{48, 26, WebmConstants.MkvEbmlElement.REFERENCE_BLOCK, 30, 98, 11, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 17, WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, 155, 0, 160, 201, 3, 72, 246}, "Script Command Object");
        SCRIPT_COMMAND_OBJECT = r110;
        GUID[] r20 = {r3, r5, r4, r6, r7, r9, r16, r8, r19, r10, r17, r110, r13, r14, r18, r15, r12, r11};
        KNOWN_GUIDS = r20;
        GUID_TO_CONFIGURED = new HashMap(r20.length);
        int r21 = r20.length;
        int r22 = 0;
    L3:
        if (r22 >= r21) goto L5;
        GUID r23 = r20[r22];
        GUID_TO_CONFIGURED.put(r23, r23);
        r22 = r22 + 1;
        goto L3
    }

    public GUID(byte[] r4) {
        this.description = "";
        this.guidData = null;
        int[] r3 = new int[r4.length];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L6;
        r3[r5] = r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r5 = r5 + 1;
        goto L4
    L6:
        setGUID(r3);
    }

    public static boolean assertGUID(int[] r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.length != 16) goto L9;
        return true;
    L9:
        return false;
    }

    public static GUID getConfigured(GUID r3) {
        return GUID_TO_CONFIGURED.get(r3);
    }

    public static String getGuidDescription(GUID r3) {
        if (r3 == null) goto L10;
        if (getConfigured(r3) != null) goto L6;
        return null;
    L6:
        return getConfigured(r3).getDescription();
    L10:
        throw new IllegalArgumentException("Argument must not be null.");
    }

    private String[] getHex(byte[] r7) {
        String[] r3 = new String[r7.length];
        StringBuilder r4 = new StringBuilder();
        int r5 = 0;
    L4:
        if (r5 >= r7.length) goto L9;
        r4.delete(0, r4.length());
        r4.append(Integer.toHexString(r7[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        if (r4.length() != 1) goto L8;
        r4.insert(0, "0");
    L8:
        r3[r5] = r4.toString();
        r5 = r5 + 1;
        goto L4
    L9:
        return r3;
    }

    public static GUID parseGUID(String r7) throws GUIDFormatException {
        if (r7 == null) goto L18;
        if (GUID_PATTERN.matcher(r7).matches() == false) goto L16;
        int[] r3 = new int[16];
        int[] r4 = {3, 2, 1, 0, 5, 4, 7, 6, 8, 9, 10, 11, 12, 13, 14, 15};
        int r5 = 0;
        int r6 = 0;
    L7:
        if (r5 >= r7.length()) goto L14;
        if (r7.charAt(r5) == '-') goto L12;
        r3[r4[r6]] = Integer.parseInt(r7.substring(r5, r5 + 2), 16);
        r5 = r5 + 1;
        r6 = r6 + 1;
    L12:
        r5 = r5 + 1;
        goto L7
    L14:
        return new GUID(r3);
    L16:
        throw new GUIDFormatException("Invalid guidData format.");
    L18:
        throw new GUIDFormatException("null");
    }

    private void setGUID(int[] r4) {
        if (assertGUID(r4) == false) goto L7;
        int[] r3 = new int[16];
        this.guidData = r3;
        System.arraycopy(r4, 0, r3, 0, 16);
        return;
    L7:
        throw new IllegalArgumentException("The given guidData doesn't match the GUID specification.");
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof GUID) == true) goto L5;
        return false;
    L5:
        return Arrays.equals(getGUID(), ((GUID) r3).getGUID());
    }

    public byte[] getBytes() {
        int r3 = this.guidData.length;
        byte[] r4 = new byte[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4[r5] = (byte) (this.guidData[r5] & 255);
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    public String getDescription() {
        return this.description;
    }

    public int[] getGUID() {
        int[] r3 = this.guidData;
        int[] r4 = new int[r3.length];
        System.arraycopy(r3, 0, r4, 0, r3.length);
        return r4;
    }

    public int hashCode() {
        if (this.hash != (-1)) goto L9;
        int[] r3 = getGUID();
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L5:
        if (r5 >= r4) goto L7;
        r6 = (r6 * 31) + r3[r5];
        r5 = r5 + 1;
        goto L5
    L7:
        this.hash = r6;
    L9:
        return this.hash;
    }

    public boolean isValid() {
        return assertGUID(getGUID());
    }

    public String prettyPrint() {
        StringBuilder r3 = new StringBuilder();
        String r4 = getDescription();
        if (Utils.isBlank(r4) == false) goto L6;
        r4 = getGuidDescription(this);
    L6:
        if (Utils.isBlank(r4) == true) goto L8;
        r3.append("Description: ");
        r3.append(r4);
        r3.append(Utils.LINE_SEPARATOR);
        r3.append("   ");
    L8:
        r3.append(toString());
        return r3.toString();
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        String[] r4 = getHex(getBytes());
        r3.append(r4[3]);
        r3.append(r4[2]);
        r3.append(r4[1]);
        r3.append(r4[0]);
        r3.append('-');
        r3.append(r4[5]);
        r3.append(r4[4]);
        r3.append('-');
        r3.append(r4[7]);
        r3.append(r4[6]);
        r3.append('-');
        r3.append(r4[8]);
        r3.append(r4[9]);
        r3.append('-');
        r3.append(r4[10]);
        r3.append(r4[11]);
        r3.append(r4[12]);
        r3.append(r4[13]);
        r3.append(r4[14]);
        r3.append(r4[15]);
        return r3.toString();
    }

    public GUID(int[] r3) {
        this.description = "";
        this.guidData = null;
        setGUID(r3);
    }

    public GUID(int[] r3, String r4) {
        this(r3);
        if (r4 == null) goto L7;
        this.description = r4;
        return;
    L7:
        throw new IllegalArgumentException("Argument must not be null.");
    }

    public GUID(String r3, String r4) {
        this(parseGUID(r3).getGUID());
        if (r4 == null) goto L7;
        this.description = r4;
        return;
    L7:
        throw new IllegalArgumentException("Argument must not be null.");
    }
}
