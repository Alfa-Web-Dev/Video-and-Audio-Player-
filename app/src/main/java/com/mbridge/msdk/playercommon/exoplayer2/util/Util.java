package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.media3.common.util.s;
import androidx.media3.exoplayer.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayerLibraryInfo;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class Util {
    private static final int[] CRC32_BYTES_MSBF = null;
    public static final String DEVICE = null;
    public static final String DEVICE_DEBUG_INFO = null;
    private static final Pattern ESCAPED_CHARACTER_PATTERN = null;
    public static final String MANUFACTURER = null;
    public static final String MODEL = null;
    public static final int SDK_INT = 0;
    private static final String TAG = "Util";
    private static final Pattern XS_DATE_TIME_PATTERN = null;
    private static final Pattern XS_DURATION_PATTERN = null;

    static {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 == 25) goto L5;
    L7:
        SDK_INT = r3;
        String r4 = Build.DEVICE;
        DEVICE = r4;
        String r5 = Build.MANUFACTURER;
        MANUFACTURER = r5;
        String r6 = Build.MODEL;
        MODEL = r6;
        DEVICE_DEBUG_INFO = r4 + ", " + r6 + ", " + r5 + ", " + r3;
        XS_DATE_TIME_PATTERN = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        XS_DURATION_PATTERN = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        ESCAPED_CHARACTER_PATTERN = Pattern.compile("%([A-Fa-f0-9]{2})");
        CRC32_BYTES_MSBF = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        return;
    L5:
        if (Build.VERSION.CODENAME.charAt(0) != 'O') goto L7;
        r3 = 26;
        goto L7
    }

    private Util() {
    }

    public static long addWithOverflowDefault(long r3, long r4, long r6) {
        long r5 = r3 + r4;
        if (((r3 ^ r5) & (r4 ^ r5)) >= 0) goto L5;
        return r6;
    L5:
        return r5;
    }

    public static boolean areEqual(@Nullable Object r3, @Nullable Object r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r3.equals(r4);
    }

    public static int binarySearchCeil(long[] r4, long r5, boolean r7, boolean r8) {
        int r3 = Arrays.binarySearch(r4, r5);
        if (r3 >= 0) goto L5;
        int r6 = ~r3;
    L13:
        if (r8 == true) goto L15;
        return r6;
    L15:
        return Math.min(r4.length - 1, r6);
    L5:
        int r9 = r3 + 1;
        if (r9 >= r4.length) goto L10;
        if (r4[r9] != r5) goto L10;
        r3 = r9;
    L10:
        if (r7 == false) goto L12;
        r6 = r3;
        goto L13
    L12:
        r6 = r9;
        goto L13
    }

    public static int binarySearchFloor(int[] r3, int r4, boolean r5, boolean r6) {
        int r7 = Arrays.binarySearch(r3, r4);
        if (r7 >= 0) goto L5;
        int r8 = -(r7 + 2);
    L13:
        if (r6 == true) goto L15;
        return r8;
    L15:
        return Math.max(0, r8);
    L5:
        int r9 = r7 - 1;
        if (r9 < 0) goto L10;
        if (r3[r9] != r4) goto L10;
        r7 = r9;
    L10:
        if (r5 == false) goto L12;
        r8 = r7;
        goto L13
    L12:
        r8 = r9;
        goto L13
    }

    public static int ceilDivide(int r3, int r4) {
        return ((r3 + r4) - 1) / r4;
    }

    public static void closeQuietly(DataSource r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static int compareLong(long r3, long r4) {
        if (r3 >= r4) goto L6;
        return -1;
    L6:
        if (r3 != r4) goto L9;
        return 0;
    L9:
        return 1;
    }

    public static int constrainValue(int r3, int r4, int r5) {
        return Math.max(r4, Math.min(r3, r5));
    }

    public static boolean contains(Object[] r4, Object r5) {
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        if (areEqual(r4[r6], r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static int crc(byte[] r3, int r4, int r5, int r6) {
    L2:
        if (r4 >= r5) goto L4;
        int r7 = r6 << 8;
        r6 = CRC32_BYTES_MSBF[((r6 >>> 24) ^ (r3[r4] & 255)) & 255] ^ r7;
        r4 = r4 + 1;
        goto L2
    L4:
        return r6;
    }

    public static File createTempDirectory(Context r3, String r4) throws IOException {
        File r5 = createTempFile(r3, r4);
        r5.delete();
        r5.mkdir();
        return r5;
    }

    public static File createTempFile(Context r3, String r4) throws IOException {
        return File.createTempFile(r4, null, r3.getCacheDir());
    }

    public static String escapeFileName(String r6) {
        int r3 = r6.length();
        int r4 = 0;
        int r5 = 0;
        int r7 = 0;
    L3:
        if (r5 >= r3) goto L8;
        if (shouldEscapeCharacter(r6.charAt(r5)) == false) goto L7;
        r7 = r7 + 1;
    L7:
        r5 = r5 + 1;
        goto L3
    L8:
        if (r7 != 0) goto L10;
        return r6;
    L10:
        StringBuilder r8 = new StringBuilder((r7 * 2) + r3);
    L11:
        if (r7 <= 0) goto L17;
        int r9 = r4 + 1;
        char r10 = r6.charAt(r4);
        if (shouldEscapeCharacter(r10) == false) goto L16;
        r8.append('%');
        r8.append(Integer.toHexString(r10));
        r7 = r7 - 1;
    L15:
        r4 = r9;
        goto L11
    L16:
        r8.append(r10);
        goto L15
    L17:
        if (r4 >= r3) goto L20;
        r8.append(r6, r4, r3);
    L20:
        return r8.toString();
    }

    public static String formatInvariant(String r3, Object... r4) {
        return String.format(Locale.US, r3, r4);
    }

    public static String fromUtf8Bytes(byte[] r3) {
        return new String(r3, Charset.forName("UTF-8"));
    }

    public static int getAudioContentTypeForStreamType(int r3) {
        if (r3 != 0) goto L5;
        return 1;
    L5:
        if (r3 != 1) goto L7;
    L14:
        return 4;
    L7:
        if (r3 == 2) goto L14;
        if (r3 == 4) goto L14;
        if (r3 == 5) goto L14;
        if (r3 == 8) goto L14;
        return 2;
    }

    public static int getAudioUsageForStreamType(int r3) {
        if (r3 != 0) goto L5;
        return 2;
    L5:
        if (r3 == 1) goto L19;
        if (r3 == 2) goto L17;
        int r4 = 4;
        if (r3 == 4) goto L16;
        r4 = 5;
        if (r3 == 5) goto L16;
        if (r3 == 8) goto L14;
        return 1;
    L14:
        return 3;
    L16:
        return r4;
    L17:
        return 6;
    L19:
        return 13;
    }

    public static byte[] getBytesFromHexString(String r6) {
        int r3 = r6.length() / 2;
        byte[] r4 = new byte[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        int r7 = r5 * 2;
        r4[r5] = (byte) ((Character.digit(r6.charAt(r7), 16) << 4) + Character.digit(r6.charAt(r7 + 1), 16));
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    public static String getCodecsOfType(String r6, int r7) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return null;
    L5:
        String[] r8 = split(r6.trim(), "(\\s*,\\s*)");
        StringBuilder r3 = new StringBuilder();
        int r4 = r8.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L15;
        String r9 = r8[r5];
        if (r7 != MimeTypes.getTrackTypeOfCodec(r9)) goto L13;
        if (r3.length() <= 0) goto L12;
        r3.append(",");
    L12:
        r3.append(r9);
    L13:
        r5 = r5 + 1;
        goto L6
    L15:
        if (r3.length() > 0) goto L17;
        return null;
    L17:
        return r3.toString();
    }

    public static String getCommaDelimitedSimpleClassNames(Object[] r3) {
        StringBuilder r4 = new StringBuilder();
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L10;
        r4.append(r3[r5].getClass().getSimpleName());
        if (r5 >= (r3.length - 1)) goto L8;
        r4.append(", ");
    L8:
        r5 = r5 + 1;
        goto L4
    L10:
        return r4.toString();
    }

    public static int getDefaultBufferSize(int r3) {
        if (r3 != 0) goto L4;
        return 16777216;
    L4:
        if (r3 != 1) goto L6;
        return C.DEFAULT_AUDIO_BUFFER_SIZE;
    L6:
        if (r3 != 2) goto L8;
        return 13107200;
    L8:
        if (r3 != 3) goto L10;
        return 131072;
    L10:
        if (r3 != 4) goto L13;
        return 131072;
    L13:
        throw new IllegalStateException();
    }

    @TargetApi(16)
    private static void getDisplaySizeV16(Display r3, Point r4) {
        r3.getSize(r4);
    }

    @TargetApi(17)
    private static void getDisplaySizeV17(Display r3, Point r4) {
        r3.getRealSize(r4);
    }

    @TargetApi(23)
    private static void getDisplaySizeV23(Display r3, Point r4) {
        Display.Mode r5 = r3.getMode();
        r4.x = r5.getPhysicalWidth();
        r4.y = r5.getPhysicalHeight();
    }

    private static void getDisplaySizeV9(Display r3, Point r4) {
        r4.x = r3.getWidth();
        r4.y = r3.getHeight();
    }

    public static UUID getDrmUuid(String r3) {
        String r4 = toLowerInvariant(r3);
        r4.getClass();
        byte r5 = -1;
        switch(r4.hashCode()) {
            case -1860423953: goto L14;
            case -1400551171: goto L10;
            case 790309106: goto L6;
            default: goto L17;
        };
    L17:
        switch(r5) {
            case 0: goto L27;
            case 1: goto L25;
            case 2: goto L23;
            default: goto L28;
        };
    L28:
        return UUID.fromString(r3);
    L20:
        return null;
    L23:
        return C.CLEARKEY_UUID;
    L25:
        return C.WIDEVINE_UUID;
    L27:
        return C.PLAYREADY_UUID;
    L6:
        if (r4.equals("clearkey") == false) goto L17;
        r5 = 2;
        goto L17
    L10:
        if (r4.equals("widevine") == false) goto L17;
        r5 = 1;
        goto L17
    L14:
        if (r4.equals("playready") == false) goto L17;
        r5 = 0;
        goto L17
    }

    public static int getIntegerCodeForString(String r4) {
        int r3 = r4.length();
        int r5 = 0;
        if (r3 > 4) goto L5;
        boolean r6 = true;
    L6:
        Assertions.checkArgument(r6);
        int r7 = 0;
    L7:
        if (r5 >= r3) goto L9;
        r7 = (r7 << 8) | r4.charAt(r5);
        r5 = r5 + 1;
        goto L7
    L9:
        return r7;
    L5:
        r6 = false;
        goto L6
    }

    public static long getMediaDurationForPlayoutDuration(long r3, float r4) {
        if (r4 != 1.0f) goto L6;
        return r3;
    L6:
        return Math.round(r3 * ((double) r4));
    }

    public static int getPcmEncoding(int r3) {
        if (r3 != 8) goto L5;
        return 3;
    L5:
        if (r3 != 16) goto L7;
        return 2;
    L7:
        if (r3 != 24) goto L9;
        return Integer.MIN_VALUE;
    L9:
        if (r3 == 32) goto L12;
        return 0;
    L12:
        return 1073741824;
    }

    public static int getPcmFrameSize(int r3, int r4) {
        if (r3 == Integer.MIN_VALUE) goto L19;
        if (r3 == 1073741824) goto L17;
        if (r3 == 2) goto L15;
        if (r3 == 3) goto L13;
        if (r3 == 4) goto L17;
        throw new IllegalArgumentException();
    L13:
        return r4;
    L15:
        return r4 * 2;
    L17:
        return r4 * 4;
    L19:
        return r4 * 3;
    }

    public static Point getPhysicalDisplaySize(Context r3) {
        return getPhysicalDisplaySize(r3, ((WindowManager) r3.getSystemService("window")).getDefaultDisplay());
    }

    public static long getPlayoutDurationForMediaDuration(long r3, float r4) {
        if (r4 != 1.0f) goto L6;
        return r3;
    L6:
        return Math.round(r3 / ((double) r4));
    }

    public static int getStreamTypeForAudioUsage(int r3) {
        if (r3 == 13) goto L17;
        switch(r3) {
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L9;
            case 8: goto L9;
            case 9: goto L9;
            case 10: goto L9;
            default: goto L5;
        };
    L5:
        return 3;
    L7:
        return 2;
    L9:
        return 5;
    L11:
        return 4;
    L13:
        return 8;
    L15:
        return 0;
    L17:
        return 1;
    }

    public static String getStringForTime(StringBuilder r9, Formatter r10, long r11) {
        if (r11 != (-9223372036854775807L)) goto L5;
        r11 = 0;
    L5:
        long r12 = (r11 + 500) / 1000;
        long r5 = r12 % 60;
        long r7 = (r12 / 60) % 60;
        long r13 = r12 / 3600;
        r9.setLength(0);
        if (r13 <= 0) goto L10;
        return r10.format("%d:%02d:%02d", new Object[]{Long.valueOf(r13), Long.valueOf(r7), Long.valueOf(r5)}).toString();
    L10:
        return r10.format("%02d:%02d", new Object[]{Long.valueOf(r7), Long.valueOf(r5)}).toString();
    }

    public static String getUserAgent(Context r3, String r4) {
        String r5 = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionName;     // Catch: PackageManager.NameNotFoundException -> L4
    L6:
        return r4 + "/" + r5 + " (Linux;Android " + Build.VERSION.RELEASE + ") " + ExoPlayerLibraryInfo.VERSION_SLASHY;
    L4:
        r5 = "?";
        goto L6
    }

    public static byte[] getUtf8Bytes(String r3) {
        return r3.getBytes(Charset.forName("UTF-8"));
    }

    public static int inferContentType(Uri r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return inferContentType(r3);
    L7:
        return inferContentType("." + r4);
    }

    public static boolean isEncodingHighResolutionIntegerPcm(int r3) {
        if (r3 != Integer.MIN_VALUE) goto L5;
        return true;
    L5:
        if (r3 == 1073741824) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean isEncodingPcm(int r3) {
        if (r3 != 3) goto L5;
        return true;
    L5:
        if (r3 != 2) goto L7;
        return true;
    L7:
        if (r3 != Integer.MIN_VALUE) goto L9;
        return true;
    L9:
        if (r3 != 1073741824) goto L11;
        return true;
    L11:
        if (r3 == 4) goto L20;
        return false;
    L20:
        return true;
    }

    public static boolean isLinebreak(int r3) {
        if (r3 != 10) goto L5;
        return true;
    L5:
        if (r3 == 13) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean isLocalFileUri(Uri r3) {
        String r4 = r3.getScheme();
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return true;
    L5:
        if ("file".equals(r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @TargetApi(23)
    public static boolean maybeRequestReadExternalStoragePermission(Activity r3, Uri... r4) {
        return false;
    }

    public static ExecutorService newSingleThreadExecutor(final String r3) {
        return Executors.newSingleThreadExecutor(new AnonymousClass1(r3));
    }

    @Nullable
    public static String normalizeLanguageCode(@Nullable String r3) {
        if (r3 != null) goto L9;
        return null;
    L9:
        return new Locale(r3).getISO3Language();
    L8:
        return toLowerInvariant(r3);
    }

    public static <T> T[] nullSafeArrayCopy(T[] r3, int r4) {
        if (r4 > r3.length) goto L5;
        boolean r5 = true;
    L6:
        Assertions.checkArgument(r5);
        return (T[]) Arrays.copyOf(r3, r4);
    L5:
        r5 = false;
        goto L6
    }

    public static long parseXsDateTime(String r10) throws ParserException {
        Matcher r3 = XS_DATE_TIME_PATTERN.matcher(r10);
        if (r3.matches() == false) goto L21;
        if (r3.group(9) != null) goto L8;
    L9:
        int r11 = 0;
    L13:
        GregorianCalendar r4 = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        r4.clear();
        r4.set(Integer.parseInt(r3.group(1)), Integer.parseInt(r3.group(2)) - 1, Integer.parseInt(r3.group(3)), Integer.parseInt(r3.group(4)), Integer.parseInt(r3.group(5)), Integer.parseInt(r3.group(6)));
        if (TextUtils.isEmpty(r3.group(8)) == true) goto L16;
        r4.set(14, new BigDecimal("0." + r3.group(8)).movePointRight(3).intValue());
    L16:
        long r5 = r4.getTimeInMillis();
        if (r11 != 0) goto L19;
        return r5;
    L19:
        return r5 - ((long) (r11 * ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS));
    L8:
        if (r3.group(9).equalsIgnoreCase("Z") == true) goto L9;
        r11 = (Integer.parseInt(r3.group(12)) * 60) + Integer.parseInt(r3.group(13));
        if ("-".equals(r3.group(11)) == false) goto L13;
        r11 = r11 * (-1);
        goto L13
    L21:
        throw new ParserException("Invalid date/time format: " + r10);
    }

    public static long parseXsDuration(String r14) {
        Matcher r3 = XS_DURATION_PATTERN.matcher(r14);
        if (r3.matches() == false) goto L32;
        boolean r15 = TextUtils.isEmpty(r3.group(1));
        String r4 = r3.group(3);
        double r6 = 0.0d;
        if (r4 == null) goto L7;
        double r8 = Double.parseDouble(r4) * 3.1556908E7d;
    L8:
        String r5 = r3.group(5);
        if (r5 == null) goto L11;
        double r10 = Double.parseDouble(r5) * 2629739.0d;
    L12:
        double r9 = r8 + r10;
        String r7 = r3.group(7);
        if (r7 == null) goto L15;
        double r11 = Double.parseDouble(r7) * 86400.0d;
    L16:
        double r12 = r9 + r11;
        String r13 = r3.group(10);
        if (r13 == null) goto L19;
        double r16 = Double.parseDouble(r13) * 3600.0d;
    L20:
        double r17 = r12 + r16;
        String r18 = r3.group(12);
        if (r18 == null) goto L23;
        double r19 = Double.parseDouble(r18) * 60.0d;
    L24:
        double r20 = r17 + r19;
        String r21 = r3.group(14);
        if (r21 == null) goto L27;
        r6 = Double.parseDouble(r21);
    L27:
        long r22 = (long) ((r20 + r6) * 1000.0d);
        if (r15 == false) goto L30;
        return r22;
    L30:
        return -r22;
    L23:
        r19 = 0.0d;
        goto L24
    L19:
        r16 = 0.0d;
        goto L20
    L15:
        r11 = 0.0d;
        goto L16
    L11:
        r10 = 0.0d;
        goto L12
    L7:
        r8 = 0.0d;
        goto L8
    L32:
        return (long) ((Double.parseDouble(r14) * 3600.0d) * 1000.0d);
    }

    public static boolean readBoolean(Parcel r3) {
        if (r3.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static void recursiveDelete(File r4) {
        if (r4.isDirectory() == false) goto L7;
        File[] r3 = r4.listFiles();
        int r5 = r3.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L7;
        recursiveDelete(r3[r6]);
        r6 = r6 + 1;
    L7:
        r4.delete();
    }

    public static <T> void removeRange(List<T> r3, int r4, int r5) {
        r3.subList(r4, r5).clear();
    }

    public static long resolveSeekPositionUs(long r7, SeekParameters r9, long r10, long r12) {
        if (SeekParameters.EXACT.equals(r9) == false) goto L5;
        return r7;
    L5:
        long r8 = subtractWithOverflowDefault(r7, r9.toleranceBeforeUs, Long.MIN_VALUE);
        long r3 = addWithOverflowDefault(r7, r9.toleranceAfterUs, Long.MAX_VALUE);
        boolean r4 = false;
        if (r8 <= r10) goto L8;
    L10:
        boolean r11 = false;
    L12:
        if (r8 <= r12) goto L14;
    L16:
        if (r11 == false) goto L21;
        if (r4 == false) goto L21;
        if (Math.abs(r10 - r7) <= Math.abs(r12 - r7)) goto L22;
    L24:
        return r12;
    L22:
        return r10;
    L21:
        if (r11 == true) goto L22;
        if (r4 == true) goto L24;
        return r8;
    L14:
        if (r12 > r3) goto L16;
        r4 = true;
        goto L16
    L8:
        if (r10 > r3) goto L10;
        r11 = true;
        goto L12
    }

    public static long scaleLargeTimestamp(long r5, long r7, long r9) {
        if (r9 >= r7) goto L5;
    L8:
        if (r9 >= r7) goto L14;
        if ((r7 % r9) != 0) goto L14;
        return r5 * (r7 / r9);
    L14:
        return (long) (r5 * (r7 / r9));
    L5:
        if ((r9 % r7) != 0) goto L8;
        return r5 / (r9 / r7);
    }

    public static long[] scaleLargeTimestamps(List<Long> r8, long r9, long r11) {
        int r3 = r8.size();
        long[] r4 = new long[r3];
        int r5 = 0;
        if (r11 >= r9) goto L5;
    L9:
        if (r11 < r9) goto L11;
    L15:
        double r10 = r9 / r11;
    L16:
        if (r5 >= r3) goto L18;
        r4[r5] = (long) (r8.get(r5).longValue() * r10);
        r5 = r5 + 1;
    L18:
        return r4;
    L11:
        if ((r9 % r11) != 0) goto L15;
        long r12 = r9 / r11;
    L13:
        if (r5 >= r3) goto L18;
        r4[r5] = r8.get(r5).longValue() * r12;
        r5 = r5 + 1;
        goto L13
    L5:
        if ((r11 % r9) != 0) goto L9;
        long r13 = r11 / r9;
    L7:
        if (r5 >= r3) goto L18;
        r4[r5] = r8.get(r5).longValue() / r13;
        r5 = r5 + 1;
        goto L7
    }

    public static void scaleLargeTimestampsInPlace(long[] r6, long r7, long r9) {
        int r3 = 0;
        if (r9 >= r7) goto L5;
    L10:
        if (r9 < r7) goto L12;
    L17:
        double r8 = r7 / r9;
    L19:
        if (r3 >= r6.length) goto L26;
        r6[r3] = (long) (r6[r3] * r8);
        r3 = r3 + 1;
        goto L19
    L26:
        return;
    L12:
        if ((r7 % r9) != 0) goto L17;
        long r10 = r7 / r9;
    L15:
        if (r3 >= r6.length) goto L25;
        r6[r3] = r6[r3] * r10;
        r3 = r3 + 1;
        goto L15
    L25:
        return;
    L5:
        if ((r9 % r7) != 0) goto L10;
        long r11 = r9 / r7;
    L8:
        if (r3 >= r6.length) goto L21;
        r6[r3] = r6[r3] / r11;
        r3 = r3 + 1;
        goto L8
    }

    private static boolean shouldEscapeCharacter(char r3) {
        if (r3 != '\"') goto L5;
        return true;
    L5:
        if (r3 != '%') goto L7;
        return true;
    L7:
        if (r3 != '*') goto L9;
        return true;
    L9:
        if (r3 != '/') goto L11;
        return true;
    L11:
        if (r3 != ':') goto L13;
        return true;
    L13:
        if (r3 != '<') goto L15;
        return true;
    L15:
        if (r3 != '\\') goto L17;
        return true;
    L17:
        if (r3 != '|') goto L19;
        return true;
    L19:
        if (r3 != '>') goto L21;
        return true;
    L21:
        if (r3 == '?') goto L34;
        return false;
    L34:
        return true;
    }

    public static void sneakyThrow(Throwable r3) {
        sneakyThrowInternal(r3);
    }

    public static String[] split(String r3, String r4) {
        return r3.split(r4, -1);
    }

    public static String[] splitAtFirst(String r3, String r4) {
        return r3.split(r4, 2);
    }

    public static ComponentName startForegroundService(Context r3, Intent r4) {
        if (SDK_INT < 26) goto L7;
        return s.a(r3, r4);
    L7:
        return r3.startService(r4);
    }

    public static long subtractWithOverflowDefault(long r3, long r4, long r6) {
        long r5 = r3 - r4;
        long r7 = r4 ^ r3;
        if (((r3 ^ r5) & r7) >= 0) goto L5;
        return r6;
    L5:
        return r5;
    }

    public static int[] toArray(List<Integer> r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r3 = r4.size();
        int[] r5 = new int[r3];
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L8;
        r5[r6] = r4.get(r6).intValue();
        r6 = r6 + 1;
        goto L6
    L8:
        return r5;
    }

    public static byte[] toByteArray(InputStream r4) throws IOException {
        byte[] r3 = new byte[4096];
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
    L3:
        int r6 = r4.read(r3);
        if (r6 == (-1)) goto L7;
        r5.write(r3, 0, r6);
        goto L3
    L7:
        return r5.toByteArray();
    }

    public static String toLowerInvariant(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.toLowerCase(Locale.US);
    }

    public static String toUpperInvariant(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.toUpperCase(Locale.US);
    }

    public static String unescapeFileName(String r8) {
        int r3 = r8.length();
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r3) goto L8;
        if (r8.charAt(r5) != '%') goto L7;
        r6 = r6 + 1;
    L7:
        r5 = r5 + 1;
        goto L3
    L8:
        if (r6 != 0) goto L10;
        return r8;
    L10:
        int r7 = r3 - (r6 * 2);
        StringBuilder r9 = new StringBuilder(r7);
        Matcher r10 = ESCAPED_CHARACTER_PATTERN.matcher(r8);
    L11:
        if (r6 <= 0) goto L15;
        if (r10.find() == false) goto L15;
        char r11 = (char) Integer.parseInt(r10.group(1), 16);
        r9.append(r8, r4, r10.start());
        r9.append(r11);
        r4 = r10.end();
        r6 = r6 - 1;
    L15:
        if (r4 >= r3) goto L18;
        r9.append(r8, r4, r3);
    L18:
        if (r9.length() == r7) goto L22;
        return null;
    L22:
        return r9.toString();
    }

    public static void writeBoolean(Parcel r3, boolean r4) {
        r3.writeInt(r4 ? 1 : 0);
    }

    public static long ceilDivide(long r3, long r4) {
        return ((r3 + r4) - 1) / r4;
    }

    public static void closeQuietly(Closeable r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static long constrainValue(long r3, long r4, long r5) {
        return Math.max(r4, Math.min(r3, r5));
    }

    public static String fromUtf8Bytes(byte[] r3, int r4, int r5) {
        return new String(r3, r4, r5, Charset.forName("UTF-8"));
    }

    public static float constrainValue(float r3, float r4, float r5) {
        return Math.max(r4, Math.min(r3, r5));
    }

    public static Point getPhysicalDisplaySize(Context r4, Display r5) {
        if (SDK_INT < 25) goto L5;
    L40:
        Point r6 = new Point();
        int r3 = SDK_INT;
        if (r3 < 23) goto L44;
        getDisplaySizeV23(r5, r6);
    L50:
        return r6;
    L44:
        if (r3 < 17) goto L47;
        getDisplaySizeV17(r5, r6);
        goto L50
    L47:
        if (r3 < 16) goto L49;
        getDisplaySizeV16(r5, r6);
        goto L50
    L49:
        getDisplaySizeV9(r5, r6);
        goto L50
    L5:
        if (r5.getDisplayId() != 0) goto L40;
        String r7 = MANUFACTURER;
        if ("Sony".equals(r7) == false) goto L15;
        if (MODEL.startsWith("BRAVIA") == false) goto L15;
        if (r4.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd") == false) goto L15;
        return new Point(3840, 2160);
    L15:
        if ("NVIDIA".equals(r7) == false) goto L19;
        if (MODEL.contains("SHIELD") == false) goto L19;
    L52:
        Class<?> r8 = Class.forName("android.os.SystemProperties");     // Catch: Exception -> L28
        String r9 = (String) r8.getMethod("get", new Class[]{String.class}).invoke(r8, new Object[]{"sys.display-size"});     // Catch: Exception -> L28
    L31:
        if (TextUtils.isEmpty(r9) == true) goto L40;
        String[] r10 = split(r9.trim(), "x");     // Catch: NumberFormatException -> L51
        if (r10.length != 2) goto L39;
        int r11 = Integer.parseInt(r10[0]);     // Catch: NumberFormatException -> L51
        int r12 = Integer.parseInt(r10[1]);     // Catch: NumberFormatException -> L51
        if (r11 <= 0) goto L39;
        if (r12 <= 0) goto L39;
        return new Point(r11, r12);
    L39:
        Log.e(TAG, "Invalid sys.display-size: " + r9);
    L28:
        e = move-exception;
        Log.e(TAG, "Failed to read sys.display-size", e);
        r9 = null;
    L19:
        if ("philips".equals(toLowerInvariant(r7)) == false) goto L40;
        String r13 = MODEL;
        if (r13.startsWith("QM1") == true) goto L52;
        if (r13.equals("QV151E") == true) goto L52;
        if (r13.equals("TPM171E") == false) goto L40;
        goto L40
    }

    public static <T> int binarySearchCeil(List<? extends Comparable<? super T>> r4, T r5, boolean r6, boolean r7) {
        int r3 = Collections.binarySearch(r4, r5);
        if (r3 >= 0) goto L5;
        int r8 = ~r3;
    L14:
        if (r7 == true) goto L16;
        return r8;
    L16:
        return Math.min(r4.size() - 1, r8);
    L5:
        int r9 = r4.size();
    L6:
        int r10 = r3 + 1;
        if (r10 >= r9) goto L11;
        if (r4.get(r10).compareTo(r5) != 0) goto L11;
        r3 = r10;
    L11:
        if (r6 == false) goto L13;
        r8 = r3;
        goto L14
    L13:
        r8 = r10;
        goto L14
    }

    public static int binarySearchFloor(long[] r4, long r5, boolean r7, boolean r8) {
        int r3 = Arrays.binarySearch(r4, r5);
        if (r3 >= 0) goto L5;
        int r6 = -(r3 + 2);
    L13:
        if (r8 == true) goto L15;
        return r6;
    L15:
        return Math.max(0, r6);
    L5:
        int r9 = r3 - 1;
        if (r9 < 0) goto L10;
        if (r4[r9] != r5) goto L10;
        r3 = r9;
    L10:
        if (r7 == false) goto L12;
        r6 = r3;
        goto L13
    L12:
        r6 = r9;
        goto L13
    }

    public static int inferContentType(Uri r3) {
        String r4 = r3.getPath();
        if (r4 != null) goto L7;
        return 3;
    L7:
        return inferContentType(r4);
    }

    public static int inferContentType(String r3) {
        String r4 = toLowerInvariant(r3);
        if (r4.endsWith(".mpd") == false) goto L7;
        return 0;
    L7:
        if (r4.endsWith(".m3u8") == false) goto L11;
        return 2;
    L11:
        if (r4.matches(".*\\.ism(l)?(/manifest(\\(.+\\))?)?") == false) goto L14;
        return 1;
    L14:
        return 3;
    }

    public static <T> int binarySearchFloor(List<? extends Comparable<? super T>> r3, T r4, boolean r5, boolean r6) {
        int r7 = Collections.binarySearch(r3, r4);
        if (r7 >= 0) goto L5;
        int r8 = -(r7 + 2);
    L13:
        if (r6 == true) goto L15;
        return r8;
    L15:
        return Math.max(0, r8);
    L5:
        int r9 = r7 - 1;
        if (r9 < 0) goto L10;
        if (r3.get(r9).compareTo(r4) != 0) goto L10;
        r7 = r9;
    L10:
        if (r5 == false) goto L12;
        r8 = r7;
        goto L13
    L12:
        r8 = r9;
        goto L13
    }

    private static <T extends Throwable> void sneakyThrowInternal(Throwable r3) throws Throwable {
        throw r3;
    }
}
