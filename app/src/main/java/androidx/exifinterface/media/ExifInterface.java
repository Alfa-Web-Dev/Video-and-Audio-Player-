package androidx.exifinterface.media;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.muxer.MuxerUtil;
import androidx.mediarouter.media.MediaRouter;
import com.vungle.ads.internal.protos.Sdk;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.jaudiotagger.audio.ogg.util.OggPageHeader;

/* JADX INFO: loaded from: classes.dex */
public class ExifInterface {
    public static final short ALTITUDE_ABOVE_SEA_LEVEL = 0;
    public static final short ALTITUDE_BELOW_SEA_LEVEL = 1;
    static final Charset ASCII = null;
    public static final int[] BITS_PER_SAMPLE_GREYSCALE_1 = null;
    public static final int[] BITS_PER_SAMPLE_GREYSCALE_2 = null;
    public static final int[] BITS_PER_SAMPLE_RGB = null;
    static final short BYTE_ALIGN_II = 18761;
    static final short BYTE_ALIGN_MM = 19789;
    public static final int COLOR_SPACE_S_RGB = 1;
    public static final int COLOR_SPACE_UNCALIBRATED = 65535;
    public static final short CONTRAST_HARD = 2;
    public static final short CONTRAST_NORMAL = 0;
    public static final short CONTRAST_SOFT = 1;
    public static final int DATA_DEFLATE_ZIP = 8;
    public static final int DATA_HUFFMAN_COMPRESSED = 2;
    public static final int DATA_JPEG = 6;
    public static final int DATA_JPEG_COMPRESSED = 7;
    public static final int DATA_LOSSY_JPEG = 34892;
    public static final int DATA_PACK_BITS_COMPRESSED = 32773;
    public static final int DATA_UNCOMPRESSED = 1;
    private static final Pattern DATETIME_PRIMARY_FORMAT_PATTERN = null;
    private static final Pattern DATETIME_SECONDARY_FORMAT_PATTERN = null;
    private static final int DATETIME_VALUE_STRING_LENGTH = 19;
    private static final boolean DEBUG = false;
    static final byte[] EXIF_ASCII_PREFIX = null;
    private static final ExifTag[] EXIF_POINTER_TAGS = null;
    static final ExifTag[][] EXIF_TAGS = null;
    public static final short EXPOSURE_MODE_AUTO = 0;
    public static final short EXPOSURE_MODE_AUTO_BRACKET = 2;
    public static final short EXPOSURE_MODE_MANUAL = 1;
    public static final short EXPOSURE_PROGRAM_ACTION = 6;
    public static final short EXPOSURE_PROGRAM_APERTURE_PRIORITY = 3;
    public static final short EXPOSURE_PROGRAM_CREATIVE = 5;
    public static final short EXPOSURE_PROGRAM_LANDSCAPE_MODE = 8;
    public static final short EXPOSURE_PROGRAM_MANUAL = 1;
    public static final short EXPOSURE_PROGRAM_NORMAL = 2;
    public static final short EXPOSURE_PROGRAM_NOT_DEFINED = 0;
    public static final short EXPOSURE_PROGRAM_PORTRAIT_MODE = 7;
    public static final short EXPOSURE_PROGRAM_SHUTTER_PRIORITY = 4;
    public static final short FILE_SOURCE_DSC = 3;
    public static final short FILE_SOURCE_OTHER = 0;
    public static final short FILE_SOURCE_REFLEX_SCANNER = 2;
    public static final short FILE_SOURCE_TRANSPARENT_SCANNER = 1;
    public static final short FLAG_FLASH_FIRED = 1;
    public static final short FLAG_FLASH_MODE_AUTO = 24;
    public static final short FLAG_FLASH_MODE_COMPULSORY_FIRING = 8;
    public static final short FLAG_FLASH_MODE_COMPULSORY_SUPPRESSION = 16;
    public static final short FLAG_FLASH_NO_FLASH_FUNCTION = 32;
    public static final short FLAG_FLASH_RED_EYE_SUPPORTED = 64;
    public static final short FLAG_FLASH_RETURN_LIGHT_DETECTED = 6;
    public static final short FLAG_FLASH_RETURN_LIGHT_NOT_DETECTED = 4;
    private static final List<Integer> FLIPPED_ROTATION_ORDER = null;
    public static final short FORMAT_CHUNKY = 1;
    public static final short FORMAT_PLANAR = 2;
    public static final short GAIN_CONTROL_HIGH_GAIN_DOWN = 4;
    public static final short GAIN_CONTROL_HIGH_GAIN_UP = 2;
    public static final short GAIN_CONTROL_LOW_GAIN_DOWN = 3;
    public static final short GAIN_CONTROL_LOW_GAIN_UP = 1;
    public static final short GAIN_CONTROL_NONE = 0;
    public static final String GPS_DIRECTION_MAGNETIC = "M";
    public static final String GPS_DIRECTION_TRUE = "T";
    public static final String GPS_DISTANCE_KILOMETERS = "K";
    public static final String GPS_DISTANCE_MILES = "M";
    public static final String GPS_DISTANCE_NAUTICAL_MILES = "N";
    public static final String GPS_MEASUREMENT_2D = "2";
    public static final String GPS_MEASUREMENT_3D = "3";
    public static final short GPS_MEASUREMENT_DIFFERENTIAL_CORRECTED = 1;
    public static final String GPS_MEASUREMENT_INTERRUPTED = "V";
    public static final String GPS_MEASUREMENT_IN_PROGRESS = "A";
    public static final short GPS_MEASUREMENT_NO_DIFFERENTIAL = 0;
    public static final String GPS_SPEED_KILOMETERS_PER_HOUR = "K";
    public static final String GPS_SPEED_KNOTS = "N";
    public static final String GPS_SPEED_MILES_PER_HOUR = "M";
    private static final Pattern GPS_TIMESTAMP_PATTERN = null;
    private static final byte[] HEIF_BRAND_HEIC = null;
    private static final byte[] HEIF_BRAND_MIF1 = null;
    private static final byte[] HEIF_TYPE_FTYP = null;
    static final byte[] IDENTIFIER_EXIF_APP1 = null;
    private static final byte[] IDENTIFIER_XMP_APP1 = null;
    private static final ExifTag[] IFD_EXIF_TAGS = null;
    private static final int IFD_FORMAT_BYTE = 1;
    static final int[] IFD_FORMAT_BYTES_PER_FORMAT = null;
    private static final int IFD_FORMAT_DOUBLE = 12;
    private static final int IFD_FORMAT_IFD = 13;
    static final String[] IFD_FORMAT_NAMES = null;
    private static final int IFD_FORMAT_SBYTE = 6;
    private static final int IFD_FORMAT_SINGLE = 11;
    private static final int IFD_FORMAT_SLONG = 9;
    private static final int IFD_FORMAT_SRATIONAL = 10;
    private static final int IFD_FORMAT_SSHORT = 8;
    private static final int IFD_FORMAT_STRING = 2;
    private static final int IFD_FORMAT_ULONG = 4;
    private static final int IFD_FORMAT_UNDEFINED = 7;
    private static final int IFD_FORMAT_URATIONAL = 5;
    private static final int IFD_FORMAT_USHORT = 3;
    private static final ExifTag[] IFD_GPS_TAGS = null;
    private static final ExifTag[] IFD_INTEROPERABILITY_TAGS = null;
    private static final int IFD_OFFSET = 8;
    private static final ExifTag[] IFD_THUMBNAIL_TAGS = null;
    private static final ExifTag[] IFD_TIFF_TAGS = null;
    private static final int IFD_TYPE_EXIF = 1;
    private static final int IFD_TYPE_GPS = 2;
    private static final int IFD_TYPE_INTEROPERABILITY = 3;
    private static final int IFD_TYPE_ORF_CAMERA_SETTINGS = 7;
    private static final int IFD_TYPE_ORF_IMAGE_PROCESSING = 8;
    private static final int IFD_TYPE_ORF_MAKER_NOTE = 6;
    private static final int IFD_TYPE_PEF = 9;
    static final int IFD_TYPE_PREVIEW = 5;
    static final int IFD_TYPE_PRIMARY = 0;
    static final int IFD_TYPE_THUMBNAIL = 4;
    static final int IMAGE_TYPE_ARW = 1;
    static final int IMAGE_TYPE_CR2 = 2;
    static final int IMAGE_TYPE_DNG = 3;
    static final int IMAGE_TYPE_HEIF = 12;
    static final int IMAGE_TYPE_JPEG = 4;
    static final int IMAGE_TYPE_NEF = 5;
    static final int IMAGE_TYPE_NRW = 6;
    static final int IMAGE_TYPE_ORF = 7;
    static final int IMAGE_TYPE_PEF = 8;
    static final int IMAGE_TYPE_PNG = 13;
    static final int IMAGE_TYPE_RAF = 9;
    static final int IMAGE_TYPE_RW2 = 10;
    static final int IMAGE_TYPE_SRW = 11;
    static final int IMAGE_TYPE_UNKNOWN = 0;
    static final int IMAGE_TYPE_WEBP = 14;
    static final byte[] JPEG_SIGNATURE = null;
    public static final String LATITUDE_NORTH = "N";
    public static final String LATITUDE_SOUTH = "S";
    public static final short LIGHT_SOURCE_CLOUDY_WEATHER = 10;
    public static final short LIGHT_SOURCE_COOL_WHITE_FLUORESCENT = 14;
    public static final short LIGHT_SOURCE_D50 = 23;
    public static final short LIGHT_SOURCE_D55 = 20;
    public static final short LIGHT_SOURCE_D65 = 21;
    public static final short LIGHT_SOURCE_D75 = 22;
    public static final short LIGHT_SOURCE_DAYLIGHT = 1;
    public static final short LIGHT_SOURCE_DAYLIGHT_FLUORESCENT = 12;
    public static final short LIGHT_SOURCE_DAY_WHITE_FLUORESCENT = 13;
    public static final short LIGHT_SOURCE_FINE_WEATHER = 9;
    public static final short LIGHT_SOURCE_FLASH = 4;
    public static final short LIGHT_SOURCE_FLUORESCENT = 2;
    public static final short LIGHT_SOURCE_ISO_STUDIO_TUNGSTEN = 24;
    public static final short LIGHT_SOURCE_OTHER = 255;
    public static final short LIGHT_SOURCE_SHADE = 11;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_A = 17;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_B = 18;
    public static final short LIGHT_SOURCE_STANDARD_LIGHT_C = 19;
    public static final short LIGHT_SOURCE_TUNGSTEN = 3;
    public static final short LIGHT_SOURCE_UNKNOWN = 0;
    public static final short LIGHT_SOURCE_WARM_WHITE_FLUORESCENT = 16;
    public static final short LIGHT_SOURCE_WHITE_FLUORESCENT = 15;
    public static final String LONGITUDE_EAST = "E";
    public static final String LONGITUDE_WEST = "W";
    static final byte MARKER = -1;
    static final byte MARKER_APP1 = -31;
    private static final byte MARKER_COM = -2;
    static final byte MARKER_EOI = -39;
    private static final byte MARKER_SOF0 = -64;
    private static final byte MARKER_SOF1 = -63;
    private static final byte MARKER_SOF10 = -54;
    private static final byte MARKER_SOF11 = -53;
    private static final byte MARKER_SOF13 = -51;
    private static final byte MARKER_SOF14 = -50;
    private static final byte MARKER_SOF15 = -49;
    private static final byte MARKER_SOF2 = -62;
    private static final byte MARKER_SOF3 = -61;
    private static final byte MARKER_SOF5 = -59;
    private static final byte MARKER_SOF6 = -58;
    private static final byte MARKER_SOF7 = -57;
    private static final byte MARKER_SOF9 = -55;
    private static final byte MARKER_SOI = -40;
    private static final byte MARKER_SOS = -38;
    private static final int MAX_THUMBNAIL_SIZE = 512;
    public static final short METERING_MODE_AVERAGE = 1;
    public static final short METERING_MODE_CENTER_WEIGHT_AVERAGE = 2;
    public static final short METERING_MODE_MULTI_SPOT = 4;
    public static final short METERING_MODE_OTHER = 255;
    public static final short METERING_MODE_PARTIAL = 6;
    public static final short METERING_MODE_PATTERN = 5;
    public static final short METERING_MODE_SPOT = 3;
    public static final short METERING_MODE_UNKNOWN = 0;
    private static final Pattern NON_ZERO_TIME_PATTERN = null;
    private static final ExifTag[] ORF_CAMERA_SETTINGS_TAGS = null;
    private static final ExifTag[] ORF_IMAGE_PROCESSING_TAGS = null;
    private static final byte[] ORF_MAKER_NOTE_HEADER_1 = null;
    private static final int ORF_MAKER_NOTE_HEADER_1_SIZE = 8;
    private static final byte[] ORF_MAKER_NOTE_HEADER_2 = null;
    private static final int ORF_MAKER_NOTE_HEADER_2_SIZE = 12;
    private static final ExifTag[] ORF_MAKER_NOTE_TAGS = null;
    private static final short ORF_SIGNATURE_1 = 20306;
    private static final short ORF_SIGNATURE_2 = 21330;
    public static final int ORIENTATION_FLIP_HORIZONTAL = 2;
    public static final int ORIENTATION_FLIP_VERTICAL = 4;
    public static final int ORIENTATION_NORMAL = 1;
    public static final int ORIENTATION_ROTATE_180 = 3;
    public static final int ORIENTATION_ROTATE_270 = 8;
    public static final int ORIENTATION_ROTATE_90 = 6;
    public static final int ORIENTATION_TRANSPOSE = 5;
    public static final int ORIENTATION_TRANSVERSE = 7;
    public static final int ORIENTATION_UNDEFINED = 0;
    public static final int ORIGINAL_RESOLUTION_IMAGE = 0;
    private static final int PEF_MAKER_NOTE_SKIP_SIZE = 6;
    private static final String PEF_SIGNATURE = "PENTAX";
    private static final ExifTag[] PEF_TAGS = null;
    public static final int PHOTOMETRIC_INTERPRETATION_BLACK_IS_ZERO = 1;
    public static final int PHOTOMETRIC_INTERPRETATION_RGB = 2;
    public static final int PHOTOMETRIC_INTERPRETATION_WHITE_IS_ZERO = 0;
    public static final int PHOTOMETRIC_INTERPRETATION_YCBCR = 6;
    private static final int PNG_CHUNK_CRC_BYTE_LENGTH = 4;
    private static final int PNG_CHUNK_TYPE_BYTE_LENGTH = 4;
    private static final byte[] PNG_CHUNK_TYPE_EXIF = null;
    private static final byte[] PNG_CHUNK_TYPE_IEND = null;
    private static final byte[] PNG_CHUNK_TYPE_IHDR = null;
    private static final byte[] PNG_SIGNATURE = null;
    private static final int RAF_OFFSET_TO_JPEG_IMAGE_OFFSET = 84;
    private static final String RAF_SIGNATURE = "FUJIFILMCCD-RAW";
    public static final int REDUCED_RESOLUTION_IMAGE = 1;
    public static final short RENDERED_PROCESS_CUSTOM = 1;
    public static final short RENDERED_PROCESS_NORMAL = 0;
    public static final short RESOLUTION_UNIT_CENTIMETERS = 3;
    public static final short RESOLUTION_UNIT_INCHES = 2;
    private static final List<Integer> ROTATION_ORDER = null;
    private static final short RW2_SIGNATURE = 85;
    public static final short SATURATION_HIGH = 0;
    public static final short SATURATION_LOW = 0;
    public static final short SATURATION_NORMAL = 0;
    public static final short SCENE_CAPTURE_TYPE_LANDSCAPE = 1;
    public static final short SCENE_CAPTURE_TYPE_NIGHT = 3;
    public static final short SCENE_CAPTURE_TYPE_PORTRAIT = 2;
    public static final short SCENE_CAPTURE_TYPE_STANDARD = 0;
    public static final short SCENE_TYPE_DIRECTLY_PHOTOGRAPHED = 1;
    public static final short SENSITIVITY_TYPE_ISO_SPEED = 3;
    public static final short SENSITIVITY_TYPE_REI = 2;
    public static final short SENSITIVITY_TYPE_REI_AND_ISO = 6;
    public static final short SENSITIVITY_TYPE_SOS = 1;
    public static final short SENSITIVITY_TYPE_SOS_AND_ISO = 5;
    public static final short SENSITIVITY_TYPE_SOS_AND_REI = 4;
    public static final short SENSITIVITY_TYPE_SOS_AND_REI_AND_ISO = 7;
    public static final short SENSITIVITY_TYPE_UNKNOWN = 0;
    public static final short SENSOR_TYPE_COLOR_SEQUENTIAL = 5;
    public static final short SENSOR_TYPE_COLOR_SEQUENTIAL_LINEAR = 8;
    public static final short SENSOR_TYPE_NOT_DEFINED = 1;
    public static final short SENSOR_TYPE_ONE_CHIP = 2;
    public static final short SENSOR_TYPE_THREE_CHIP = 4;
    public static final short SENSOR_TYPE_TRILINEAR = 7;
    public static final short SENSOR_TYPE_TWO_CHIP = 3;
    public static final short SHARPNESS_HARD = 2;
    public static final short SHARPNESS_NORMAL = 0;
    public static final short SHARPNESS_SOFT = 1;
    private static final int SIGNATURE_CHECK_SIZE = 5000;
    private static final int SKIP_BUFFER_SIZE = 8192;
    static final byte START_CODE = 42;
    public static final int STREAM_TYPE_EXIF_DATA_ONLY = 1;
    public static final int STREAM_TYPE_FULL_IMAGE_DATA = 0;
    public static final short SUBJECT_DISTANCE_RANGE_CLOSE_VIEW = 2;
    public static final short SUBJECT_DISTANCE_RANGE_DISTANT_VIEW = 3;
    public static final short SUBJECT_DISTANCE_RANGE_MACRO = 1;
    public static final short SUBJECT_DISTANCE_RANGE_UNKNOWN = 0;
    private static final String TAG = "ExifInterface";
    public static final String TAG_APERTURE_VALUE = "ApertureValue";
    public static final String TAG_ARTIST = "Artist";
    public static final String TAG_BITS_PER_SAMPLE = "BitsPerSample";
    public static final String TAG_BODY_SERIAL_NUMBER = "BodySerialNumber";
    public static final String TAG_BRIGHTNESS_VALUE = "BrightnessValue";

    @Deprecated
    public static final String TAG_CAMARA_OWNER_NAME = "CameraOwnerName";
    public static final String TAG_CAMERA_OWNER_NAME = "CameraOwnerName";
    public static final String TAG_CFA_PATTERN = "CFAPattern";
    public static final String TAG_COLOR_SPACE = "ColorSpace";
    public static final String TAG_COMPONENTS_CONFIGURATION = "ComponentsConfiguration";
    public static final String TAG_COMPRESSED_BITS_PER_PIXEL = "CompressedBitsPerPixel";
    public static final String TAG_COMPRESSION = "Compression";
    public static final String TAG_CONTRAST = "Contrast";
    public static final String TAG_COPYRIGHT = "Copyright";
    public static final String TAG_CUSTOM_RENDERED = "CustomRendered";
    public static final String TAG_DATETIME = "DateTime";
    public static final String TAG_DATETIME_DIGITIZED = "DateTimeDigitized";
    public static final String TAG_DATETIME_ORIGINAL = "DateTimeOriginal";
    public static final String TAG_DEFAULT_CROP_SIZE = "DefaultCropSize";
    public static final String TAG_DEVICE_SETTING_DESCRIPTION = "DeviceSettingDescription";
    public static final String TAG_DIGITAL_ZOOM_RATIO = "DigitalZoomRatio";
    public static final String TAG_DNG_VERSION = "DNGVersion";
    private static final String TAG_EXIF_IFD_POINTER = "ExifIFDPointer";
    public static final String TAG_EXIF_VERSION = "ExifVersion";
    public static final String TAG_EXPOSURE_BIAS_VALUE = "ExposureBiasValue";
    public static final String TAG_EXPOSURE_INDEX = "ExposureIndex";
    public static final String TAG_EXPOSURE_MODE = "ExposureMode";
    public static final String TAG_EXPOSURE_PROGRAM = "ExposureProgram";
    public static final String TAG_EXPOSURE_TIME = "ExposureTime";
    public static final String TAG_FILE_SOURCE = "FileSource";
    public static final String TAG_FLASH = "Flash";
    public static final String TAG_FLASHPIX_VERSION = "FlashpixVersion";
    public static final String TAG_FLASH_ENERGY = "FlashEnergy";
    public static final String TAG_FOCAL_LENGTH = "FocalLength";
    public static final String TAG_FOCAL_LENGTH_IN_35MM_FILM = "FocalLengthIn35mmFilm";
    public static final String TAG_FOCAL_PLANE_RESOLUTION_UNIT = "FocalPlaneResolutionUnit";
    public static final String TAG_FOCAL_PLANE_X_RESOLUTION = "FocalPlaneXResolution";
    public static final String TAG_FOCAL_PLANE_Y_RESOLUTION = "FocalPlaneYResolution";
    public static final String TAG_F_NUMBER = "FNumber";
    public static final String TAG_GAIN_CONTROL = "GainControl";
    public static final String TAG_GAMMA = "Gamma";
    public static final String TAG_GPS_ALTITUDE = "GPSAltitude";
    public static final String TAG_GPS_ALTITUDE_REF = "GPSAltitudeRef";
    public static final String TAG_GPS_AREA_INFORMATION = "GPSAreaInformation";
    public static final String TAG_GPS_DATESTAMP = "GPSDateStamp";
    public static final String TAG_GPS_DEST_BEARING = "GPSDestBearing";
    public static final String TAG_GPS_DEST_BEARING_REF = "GPSDestBearingRef";
    public static final String TAG_GPS_DEST_DISTANCE = "GPSDestDistance";
    public static final String TAG_GPS_DEST_DISTANCE_REF = "GPSDestDistanceRef";
    public static final String TAG_GPS_DEST_LATITUDE = "GPSDestLatitude";
    public static final String TAG_GPS_DEST_LATITUDE_REF = "GPSDestLatitudeRef";
    public static final String TAG_GPS_DEST_LONGITUDE = "GPSDestLongitude";
    public static final String TAG_GPS_DEST_LONGITUDE_REF = "GPSDestLongitudeRef";
    public static final String TAG_GPS_DIFFERENTIAL = "GPSDifferential";
    public static final String TAG_GPS_DOP = "GPSDOP";
    public static final String TAG_GPS_H_POSITIONING_ERROR = "GPSHPositioningError";
    public static final String TAG_GPS_IMG_DIRECTION = "GPSImgDirection";
    public static final String TAG_GPS_IMG_DIRECTION_REF = "GPSImgDirectionRef";
    private static final String TAG_GPS_INFO_IFD_POINTER = "GPSInfoIFDPointer";
    public static final String TAG_GPS_LATITUDE = "GPSLatitude";
    public static final String TAG_GPS_LATITUDE_REF = "GPSLatitudeRef";
    public static final String TAG_GPS_LONGITUDE = "GPSLongitude";
    public static final String TAG_GPS_LONGITUDE_REF = "GPSLongitudeRef";
    public static final String TAG_GPS_MAP_DATUM = "GPSMapDatum";
    public static final String TAG_GPS_MEASURE_MODE = "GPSMeasureMode";
    public static final String TAG_GPS_PROCESSING_METHOD = "GPSProcessingMethod";
    public static final String TAG_GPS_SATELLITES = "GPSSatellites";
    public static final String TAG_GPS_SPEED = "GPSSpeed";
    public static final String TAG_GPS_SPEED_REF = "GPSSpeedRef";
    public static final String TAG_GPS_STATUS = "GPSStatus";
    public static final String TAG_GPS_TIMESTAMP = "GPSTimeStamp";
    public static final String TAG_GPS_TRACK = "GPSTrack";
    public static final String TAG_GPS_TRACK_REF = "GPSTrackRef";
    public static final String TAG_GPS_VERSION_ID = "GPSVersionID";
    public static final String TAG_IMAGE_DESCRIPTION = "ImageDescription";
    public static final String TAG_IMAGE_LENGTH = "ImageLength";
    public static final String TAG_IMAGE_UNIQUE_ID = "ImageUniqueID";
    public static final String TAG_IMAGE_WIDTH = "ImageWidth";
    private static final String TAG_INTEROPERABILITY_IFD_POINTER = "InteroperabilityIFDPointer";
    public static final String TAG_INTEROPERABILITY_INDEX = "InteroperabilityIndex";
    public static final String TAG_ISO_SPEED = "ISOSpeed";
    public static final String TAG_ISO_SPEED_LATITUDE_YYY = "ISOSpeedLatitudeyyy";
    public static final String TAG_ISO_SPEED_LATITUDE_ZZZ = "ISOSpeedLatitudezzz";

    @Deprecated
    public static final String TAG_ISO_SPEED_RATINGS = "ISOSpeedRatings";
    public static final String TAG_JPEG_INTERCHANGE_FORMAT = "JPEGInterchangeFormat";
    public static final String TAG_JPEG_INTERCHANGE_FORMAT_LENGTH = "JPEGInterchangeFormatLength";
    public static final String TAG_LENS_MAKE = "LensMake";
    public static final String TAG_LENS_MODEL = "LensModel";
    public static final String TAG_LENS_SERIAL_NUMBER = "LensSerialNumber";
    public static final String TAG_LENS_SPECIFICATION = "LensSpecification";
    public static final String TAG_LIGHT_SOURCE = "LightSource";
    public static final String TAG_MAKE = "Make";
    public static final String TAG_MAKER_NOTE = "MakerNote";
    public static final String TAG_MAX_APERTURE_VALUE = "MaxApertureValue";
    public static final String TAG_METERING_MODE = "MeteringMode";
    public static final String TAG_MODEL = "Model";
    public static final String TAG_NEW_SUBFILE_TYPE = "NewSubfileType";
    public static final String TAG_OECF = "OECF";
    public static final String TAG_OFFSET_TIME = "OffsetTime";
    public static final String TAG_OFFSET_TIME_DIGITIZED = "OffsetTimeDigitized";
    public static final String TAG_OFFSET_TIME_ORIGINAL = "OffsetTimeOriginal";
    public static final String TAG_ORF_ASPECT_FRAME = "AspectFrame";
    private static final String TAG_ORF_CAMERA_SETTINGS_IFD_POINTER = "CameraSettingsIFDPointer";
    private static final String TAG_ORF_IMAGE_PROCESSING_IFD_POINTER = "ImageProcessingIFDPointer";
    public static final String TAG_ORF_PREVIEW_IMAGE_LENGTH = "PreviewImageLength";
    public static final String TAG_ORF_PREVIEW_IMAGE_START = "PreviewImageStart";
    public static final String TAG_ORF_THUMBNAIL_IMAGE = "ThumbnailImage";
    public static final String TAG_ORIENTATION = "Orientation";
    public static final String TAG_PHOTOGRAPHIC_SENSITIVITY = "PhotographicSensitivity";
    public static final String TAG_PHOTOMETRIC_INTERPRETATION = "PhotometricInterpretation";
    public static final String TAG_PIXEL_X_DIMENSION = "PixelXDimension";
    public static final String TAG_PIXEL_Y_DIMENSION = "PixelYDimension";
    public static final String TAG_PLANAR_CONFIGURATION = "PlanarConfiguration";
    public static final String TAG_PRIMARY_CHROMATICITIES = "PrimaryChromaticities";
    private static final ExifTag TAG_RAF_IMAGE_SIZE = null;
    public static final String TAG_RECOMMENDED_EXPOSURE_INDEX = "RecommendedExposureIndex";
    public static final String TAG_REFERENCE_BLACK_WHITE = "ReferenceBlackWhite";
    public static final String TAG_RELATED_SOUND_FILE = "RelatedSoundFile";
    public static final String TAG_RESOLUTION_UNIT = "ResolutionUnit";
    public static final String TAG_ROWS_PER_STRIP = "RowsPerStrip";
    public static final String TAG_RW2_ISO = "ISO";
    public static final String TAG_RW2_JPG_FROM_RAW = "JpgFromRaw";
    public static final String TAG_RW2_SENSOR_BOTTOM_BORDER = "SensorBottomBorder";
    public static final String TAG_RW2_SENSOR_LEFT_BORDER = "SensorLeftBorder";
    public static final String TAG_RW2_SENSOR_RIGHT_BORDER = "SensorRightBorder";
    public static final String TAG_RW2_SENSOR_TOP_BORDER = "SensorTopBorder";
    public static final String TAG_SAMPLES_PER_PIXEL = "SamplesPerPixel";
    public static final String TAG_SATURATION = "Saturation";
    public static final String TAG_SCENE_CAPTURE_TYPE = "SceneCaptureType";
    public static final String TAG_SCENE_TYPE = "SceneType";
    public static final String TAG_SENSING_METHOD = "SensingMethod";
    public static final String TAG_SENSITIVITY_TYPE = "SensitivityType";
    public static final String TAG_SHARPNESS = "Sharpness";
    public static final String TAG_SHUTTER_SPEED_VALUE = "ShutterSpeedValue";
    public static final String TAG_SOFTWARE = "Software";
    public static final String TAG_SPATIAL_FREQUENCY_RESPONSE = "SpatialFrequencyResponse";
    public static final String TAG_SPECTRAL_SENSITIVITY = "SpectralSensitivity";
    public static final String TAG_STANDARD_OUTPUT_SENSITIVITY = "StandardOutputSensitivity";
    public static final String TAG_STRIP_BYTE_COUNTS = "StripByteCounts";
    public static final String TAG_STRIP_OFFSETS = "StripOffsets";
    public static final String TAG_SUBFILE_TYPE = "SubfileType";
    public static final String TAG_SUBJECT_AREA = "SubjectArea";
    public static final String TAG_SUBJECT_DISTANCE = "SubjectDistance";
    public static final String TAG_SUBJECT_DISTANCE_RANGE = "SubjectDistanceRange";
    public static final String TAG_SUBJECT_LOCATION = "SubjectLocation";
    public static final String TAG_SUBSEC_TIME = "SubSecTime";
    public static final String TAG_SUBSEC_TIME_DIGITIZED = "SubSecTimeDigitized";
    public static final String TAG_SUBSEC_TIME_ORIGINAL = "SubSecTimeOriginal";
    private static final String TAG_SUB_IFD_POINTER = "SubIFDPointer";
    public static final String TAG_THUMBNAIL_IMAGE_LENGTH = "ThumbnailImageLength";
    public static final String TAG_THUMBNAIL_IMAGE_WIDTH = "ThumbnailImageWidth";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String TAG_THUMBNAIL_ORIENTATION = "ThumbnailOrientation";
    public static final String TAG_TRANSFER_FUNCTION = "TransferFunction";
    public static final String TAG_USER_COMMENT = "UserComment";
    public static final String TAG_WHITE_BALANCE = "WhiteBalance";
    public static final String TAG_WHITE_POINT = "WhitePoint";
    public static final String TAG_XMP = "Xmp";
    public static final String TAG_X_RESOLUTION = "XResolution";
    public static final String TAG_Y_CB_CR_COEFFICIENTS = "YCbCrCoefficients";
    public static final String TAG_Y_CB_CR_POSITIONING = "YCbCrPositioning";
    public static final String TAG_Y_CB_CR_SUB_SAMPLING = "YCbCrSubSampling";
    public static final String TAG_Y_RESOLUTION = "YResolution";
    private static final int WEBP_CHUNK_SIZE_BYTE_LENGTH = 4;
    private static final byte[] WEBP_CHUNK_TYPE_ANIM = null;
    private static final byte[] WEBP_CHUNK_TYPE_ANMF = null;
    private static final int WEBP_CHUNK_TYPE_BYTE_LENGTH = 4;
    private static final byte[] WEBP_CHUNK_TYPE_EXIF = null;
    private static final byte[] WEBP_CHUNK_TYPE_VP8 = null;
    private static final byte[] WEBP_CHUNK_TYPE_VP8L = null;
    private static final byte[] WEBP_CHUNK_TYPE_VP8X = null;
    private static final int WEBP_CHUNK_TYPE_VP8X_DEFAULT_LENGTH = 10;
    private static final int WEBP_FILE_SIZE_BYTE_LENGTH = 4;
    private static final byte[] WEBP_SIGNATURE_1 = null;
    private static final byte[] WEBP_SIGNATURE_2 = null;
    private static final byte WEBP_VP8L_SIGNATURE = 47;
    private static final byte[] WEBP_VP8_SIGNATURE = null;

    @Deprecated
    public static final int WHITEBALANCE_AUTO = 0;

    @Deprecated
    public static final int WHITEBALANCE_MANUAL = 1;
    public static final short WHITE_BALANCE_AUTO = 0;
    public static final short WHITE_BALANCE_MANUAL = 1;
    public static final short Y_CB_CR_POSITIONING_CENTERED = 1;
    public static final short Y_CB_CR_POSITIONING_CO_SITED = 2;
    private static final HashMap<Integer, Integer> sExifPointerTagMap = null;
    private static final HashMap<Integer, ExifTag>[] sExifTagMapsForReading = null;
    private static final HashMap<String, ExifTag>[] sExifTagMapsForWriting = null;
    private static SimpleDateFormat sFormatterPrimary;
    private static SimpleDateFormat sFormatterSecondary;
    private static final HashSet<String> sTagSetForCompatibility = null;
    private boolean mAreThumbnailStripsConsecutive;
    private AssetManager.AssetInputStream mAssetInputStream;
    private final HashMap<String, ExifAttribute>[] mAttributes;
    private Set<Integer> mAttributesOffsets;
    private ByteOrder mExifByteOrder;
    private String mFilename;
    private boolean mHasThumbnail;
    private boolean mHasThumbnailStrips;
    private boolean mIsExifDataOnly;
    private int mMimeType;
    private boolean mModified;
    private int mOffsetToExifData;
    private int mOrfMakerNoteOffset;
    private int mOrfThumbnailLength;
    private int mOrfThumbnailOffset;
    private FileDescriptor mSeekableFileDescriptor;
    private byte[] mThumbnailBytes;
    private int mThumbnailCompression;
    private int mThumbnailLength;
    private int mThumbnailOffset;
    private boolean mXmpIsFromSeparateMarker;

    private static class ByteOrderedDataInputStream extends InputStream implements DataInput {
        private static final ByteOrder BIG_ENDIAN = null;
        private static final ByteOrder LITTLE_ENDIAN = null;
        private ByteOrder mByteOrder;
        final DataInputStream mDataInputStream;
        int mPosition;
        private byte[] mSkipBuffer;

        static {
            LITTLE_ENDIAN = ByteOrder.LITTLE_ENDIAN;
            BIG_ENDIAN = ByteOrder.BIG_ENDIAN;
        }

        ByteOrderedDataInputStream(byte[] r3) throws IOException {
            this(new ByteArrayInputStream(r3), ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.mDataInputStream.available();
        }

        @Override // java.io.InputStream
        public void mark(int r3) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        public int position() {
            return this.mPosition;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.mPosition++;
            return this.mDataInputStream.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.mPosition++;
            return this.mDataInputStream.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.mPosition++;
            int r3 = this.mDataInputStream.read();
            if (r3 < 0) goto L7;
            return (byte) r3;
        L7:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.mPosition += 2;
            return this.mDataInputStream.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] r3, int r4, int r5) throws IOException {
            this.mPosition += r5;
            this.mDataInputStream.readFully(r3, r4, r5);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.mPosition += 4;
            int r3 = this.mDataInputStream.read();
            int r4 = this.mDataInputStream.read();
            int r5 = this.mDataInputStream.read();
            int r6 = this.mDataInputStream.read();
            if ((((r3 | r4) | r5) | r6) < 0) goto L15;
            ByteOrder r7 = this.mByteOrder;
            if (r7 != LITTLE_ENDIAN) goto L9;
            return (((r6 << 24) + (r5 << 16)) + (r4 << 8)) + r3;
        L9:
            if (r7 != BIG_ENDIAN) goto L13;
            return (((r3 << 24) + (r4 << 16)) + (r5 << 8)) + r6;
        L13:
            throw new IOException("Invalid byte order: " + this.mByteOrder);
        L15:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d(ExifInterface.TAG, "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.mPosition += 8;
            int r3 = this.mDataInputStream.read();
            int r4 = this.mDataInputStream.read();
            int r5 = this.mDataInputStream.read();
            int r6 = this.mDataInputStream.read();
            int r7 = this.mDataInputStream.read();
            int r8 = this.mDataInputStream.read();
            int r9 = this.mDataInputStream.read();
            int r10 = this.mDataInputStream.read();
            if ((((((((r3 | r4) | r5) | r6) | r7) | r8) | r9) | r10) < 0) goto L15;
            ByteOrder r11 = this.mByteOrder;
            if (r11 != LITTLE_ENDIAN) goto L9;
            return (((((((((long) r10) << 56) + (((long) r9) << 48)) + (((long) r8) << 40)) + (((long) r7) << 32)) + (((long) r6) << 24)) + (((long) r5) << 16)) + (((long) r4) << 8)) + ((long) r3);
        L9:
            if (r11 != BIG_ENDIAN) goto L13;
            return (((((((((long) r3) << 56) + (((long) r4) << 48)) + (((long) r5) << 40)) + (((long) r6) << 32)) + (((long) r7) << 24)) + (((long) r8) << 16)) + (((long) r9) << 8)) + ((long) r10);
        L13:
            throw new IOException("Invalid byte order: " + this.mByteOrder);
        L15:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.mPosition += 2;
            int r3 = this.mDataInputStream.read();
            int r4 = this.mDataInputStream.read();
            if ((r3 | r4) < 0) goto L15;
            ByteOrder r5 = this.mByteOrder;
            if (r5 != LITTLE_ENDIAN) goto L9;
            return (short) ((r4 << 8) + r3);
        L9:
            if (r5 != BIG_ENDIAN) goto L13;
            return (short) ((r3 << 8) + r4);
        L13:
            throw new IOException("Invalid byte order: " + this.mByteOrder);
        L15:
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.mPosition += 2;
            return this.mDataInputStream.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.mPosition++;
            return this.mDataInputStream.readUnsignedByte();
        }

        public long readUnsignedInt() throws IOException {
            return ((long) readInt()) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.mPosition += 2;
            int r3 = this.mDataInputStream.read();
            int r4 = this.mDataInputStream.read();
            if ((r3 | r4) < 0) goto L15;
            ByteOrder r5 = this.mByteOrder;
            if (r5 != LITTLE_ENDIAN) goto L9;
            return (r4 << 8) + r3;
        L9:
            if (r5 != BIG_ENDIAN) goto L13;
            return (r3 << 8) + r4;
        L13:
            throw new IOException("Invalid byte order: " + this.mByteOrder);
        L15:
            throw new EOFException();
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        public void setByteOrder(ByteOrder r3) {
            this.mByteOrder = r3;
        }

        @Override // java.io.DataInput
        public int skipBytes(int r3) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public void skipFully(int r7) throws IOException {
            int r3 = 0;
        L3:
            if (r3 >= r7) goto L15;
            int r4 = r7 - r3;
            int r5 = (int) this.mDataInputStream.skip(r4);
            if (r5 > 0) goto L14;
            if (this.mSkipBuffer != null) goto L9;
            this.mSkipBuffer = new byte[8192];
        L9:
            r5 = this.mDataInputStream.read(this.mSkipBuffer, 0, Math.min(8192, r4));
            if (r5 != (-1)) goto L14;
            throw new EOFException("Reached EOF while skipping " + r7 + " bytes.");
        L14:
            r3 = r3 + r5;
            goto L3
        L15:
            this.mPosition += r3;
        }

        ByteOrderedDataInputStream(InputStream r3) throws IOException {
            this(r3, ByteOrder.BIG_ENDIAN);
        }

        ByteOrderedDataInputStream(InputStream r3, ByteOrder r4) throws IOException {
            this.mByteOrder = ByteOrder.BIG_ENDIAN;
            DataInputStream r5 = new DataInputStream(r3);
            this.mDataInputStream = r5;
            r5.mark(0);
            this.mPosition = 0;
            this.mByteOrder = r4;
        }

        @Override // java.io.InputStream
        public int read(byte[] r3, int r4, int r5) throws IOException {
            int r6 = this.mDataInputStream.read(r3, r4, r5);
            this.mPosition += r6;
            return r6;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] r3) throws IOException {
            this.mPosition += r3.length;
            this.mDataInputStream.readFully(r3);
        }
    }

    private static class ByteOrderedDataOutputStream extends FilterOutputStream {
        private ByteOrder mByteOrder;
        final OutputStream mOutputStream;

        public ByteOrderedDataOutputStream(OutputStream r3, ByteOrder r4) {
            super(r3);
            this.mOutputStream = r3;
            this.mByteOrder = r4;
        }

        public void setByteOrder(ByteOrder r3) {
            this.mByteOrder = r3;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] r3) throws IOException {
            this.mOutputStream.write(r3);
        }

        public void writeByte(int r3) throws IOException {
            this.mOutputStream.write(r3);
        }

        public void writeInt(int r3) throws IOException {
            ByteOrder r4 = this.mByteOrder;
            if (r4 != ByteOrder.LITTLE_ENDIAN) goto L7;
            this.mOutputStream.write(r3 & 255);
            this.mOutputStream.write((r3 >>> 8) & 255);
            this.mOutputStream.write((r3 >>> 16) & 255);
            this.mOutputStream.write((r3 >>> 24) & 255);
            return;
        L7:
            if (r4 != ByteOrder.BIG_ENDIAN) goto L10;
            this.mOutputStream.write((r3 >>> 24) & 255);
            this.mOutputStream.write((r3 >>> 16) & 255);
            this.mOutputStream.write((r3 >>> 8) & 255);
            this.mOutputStream.write(r3 & 255);
            return;
        }

        public void writeShort(short r3) throws IOException {
            ByteOrder r4 = this.mByteOrder;
            if (r4 != ByteOrder.LITTLE_ENDIAN) goto L7;
            this.mOutputStream.write(r3 & 255);
            this.mOutputStream.write((r3 >>> 8) & 255);
            return;
        L7:
            if (r4 != ByteOrder.BIG_ENDIAN) goto L10;
            this.mOutputStream.write((r3 >>> 8) & 255);
            this.mOutputStream.write(r3 & 255);
            return;
        }

        public void writeUnsignedInt(long r3) throws IOException {
            writeInt((int) r3);
        }

        public void writeUnsignedShort(int r3) throws IOException {
            writeShort((short) r3);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] r3, int r4, int r5) throws IOException {
            this.mOutputStream.write(r3, r4, r5);
        }
    }

    private static class ExifAttribute {
        public static final long BYTES_OFFSET_UNKNOWN = -1;
        public final byte[] bytes;
        public final long bytesOffset;
        public final int format;
        public final int numberOfComponents;

        ExifAttribute(int r7, int r8, byte[] r9) {
            this(r7, r8, -1, r9);
        }

        public static ExifAttribute createByte(String r5) {
            if (r5.length() == 1) goto L5;
        L10:
            byte[] r6 = r5.getBytes(ExifInterface.ASCII);
            return new ExifAttribute(1, r6.length, r6);
        L5:
            if (r5.charAt(0) < '0') goto L10;
            if (r5.charAt(0) > '1') goto L10;
            return new ExifAttribute(1, 1, new byte[]{(byte) (r5.charAt(0) - '0')});
        }

        public static ExifAttribute createDouble(double[] r5, ByteOrder r6) {
            ByteBuffer r3 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[12] * r5.length]);
            r3.order(r6);
            int r7 = r5.length;
            int r4 = 0;
        L3:
            if (r4 >= r7) goto L6;
            r3.putDouble(r5[r4]);
            r4 = r4 + 1;
            goto L3
        L6:
            return new ExifAttribute(12, r5.length, r3.array());
        }

        public static ExifAttribute createSLong(int[] r4, ByteOrder r5) {
            ByteBuffer r3 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[9] * r4.length]);
            r3.order(r5);
            int r6 = r4.length;
            int r7 = 0;
        L3:
            if (r7 >= r6) goto L6;
            r3.putInt(r4[r7]);
            r7 = r7 + 1;
            goto L3
        L6:
            return new ExifAttribute(9, r4.length, r3.array());
        }

        public static ExifAttribute createSRational(Rational[] r6, ByteOrder r7) {
            ByteBuffer r3 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[10] * r6.length]);
            r3.order(r7);
            int r8 = r6.length;
            int r4 = 0;
        L3:
            if (r4 >= r8) goto L6;
            Rational r5 = r6[r4];
            r3.putInt((int) r5.numerator);
            r3.putInt((int) r5.denominator);
            r4 = r4 + 1;
            goto L3
        L6:
            return new ExifAttribute(10, r6.length, r3.array());
        }

        public static ExifAttribute createString(String r3) {
            byte[] r4 = (r3 + 0).getBytes(ExifInterface.ASCII);
            return new ExifAttribute(2, r4.length, r4);
        }

        public static ExifAttribute createULong(long[] r5, ByteOrder r6) {
            ByteBuffer r3 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[4] * r5.length]);
            r3.order(r6);
            int r7 = r5.length;
            int r4 = 0;
        L3:
            if (r4 >= r7) goto L6;
            r3.putInt((int) r5[r4]);
            r4 = r4 + 1;
            goto L3
        L6:
            return new ExifAttribute(4, r5.length, r3.array());
        }

        public static ExifAttribute createURational(Rational[] r6, ByteOrder r7) {
            ByteBuffer r3 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[5] * r6.length]);
            r3.order(r7);
            int r8 = r6.length;
            int r4 = 0;
        L3:
            if (r4 >= r8) goto L6;
            Rational r5 = r6[r4];
            r3.putInt((int) r5.numerator);
            r3.putInt((int) r5.denominator);
            r4 = r4 + 1;
            goto L3
        L6:
            return new ExifAttribute(5, r6.length, r3.array());
        }

        public static ExifAttribute createUShort(int[] r4, ByteOrder r5) {
            ByteBuffer r3 = ByteBuffer.wrap(new byte[ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[3] * r4.length]);
            r3.order(r5);
            int r6 = r4.length;
            int r7 = 0;
        L3:
            if (r7 >= r6) goto L6;
            r3.putShort((short) r4[r7]);
            r7 = r7 + 1;
            goto L3
        L6:
            return new ExifAttribute(3, r4.length, r3.array());
        }

        public double getDoubleValue(ByteOrder r5) {
            Object r6 = getValue(r5);
            if (r6 == null) goto L43;
            if ((r6 instanceof String) == false) goto L9;
            return Double.parseDouble((String) r6);
        L9:
            if ((r6 instanceof long[]) == false) goto L17;
            long[] r7 = (long[]) r6;
            if (r7.length != 1) goto L15;
            return r7[0];
        L15:
            throw new NumberFormatException("There are more than one component");
        L17:
            if ((r6 instanceof int[]) == false) goto L25;
            int[] r8 = (int[]) r6;
            if (r8.length != 1) goto L23;
            return r8[0];
        L23:
            throw new NumberFormatException("There are more than one component");
        L25:
            if ((r6 instanceof double[]) == false) goto L33;
            double[] r9 = (double[]) r6;
            if (r9.length != 1) goto L31;
            return r9[0];
        L31:
            throw new NumberFormatException("There are more than one component");
        L33:
            if ((r6 instanceof Rational[]) == false) goto L41;
            Rational[] r10 = (Rational[]) r6;
            if (r10.length != 1) goto L39;
            return r10[0].calculate();
        L39:
            throw new NumberFormatException("There are more than one component");
        L41:
            throw new NumberFormatException("Couldn't find a double value");
        L43:
            throw new NumberFormatException("NULL can't be converted to a double value");
        }

        public int getIntValue(ByteOrder r5) {
            Object r6 = getValue(r5);
            if (r6 == null) goto L27;
            if ((r6 instanceof String) == false) goto L9;
            return Integer.parseInt((String) r6);
        L9:
            if ((r6 instanceof long[]) == false) goto L17;
            long[] r7 = (long[]) r6;
            if (r7.length != 1) goto L15;
            return (int) r7[0];
        L15:
            throw new NumberFormatException("There are more than one component");
        L17:
            if ((r6 instanceof int[]) == false) goto L25;
            int[] r8 = (int[]) r6;
            if (r8.length != 1) goto L23;
            return r8[0];
        L23:
            throw new NumberFormatException("There are more than one component");
        L25:
            throw new NumberFormatException("Couldn't find a integer value");
        L27:
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }

        public String getStringValue(ByteOrder r8) {
            Object r9 = getValue(r8);
            if (r9 != null) goto L6;
            return null;
        L6:
            if ((r9 instanceof String) == true) goto L8;
            StringBuilder r3 = new StringBuilder();
            int r4 = 0;
            if ((r9 instanceof long[]) == false) goto L20;
            long[] r10 = (long[]) r9;
        L13:
            if (r4 >= r10.length) goto L18;
            r3.append(r10[r4]);
            r4 = r4 + 1;
            if (r4 == r10.length) goto L13;
            r3.append(",");
            goto L13
        L18:
            return r3.toString();
        L20:
            if ((r9 instanceof int[]) == false) goto L30;
            int[] r11 = (int[]) r9;
        L23:
            if (r4 >= r11.length) goto L28;
            r3.append(r11[r4]);
            r4 = r4 + 1;
            if (r4 == r11.length) goto L23;
            r3.append(",");
            goto L23
        L28:
            return r3.toString();
        L30:
            if ((r9 instanceof double[]) == false) goto L40;
            double[] r12 = (double[]) r9;
        L33:
            if (r4 >= r12.length) goto L38;
            r3.append(r12[r4]);
            r4 = r4 + 1;
            if (r4 == r12.length) goto L33;
            r3.append(",");
            goto L33
        L38:
            return r3.toString();
        L40:
            if ((r9 instanceof Rational[]) == false) goto L49;
            Rational[] r13 = (Rational[]) r9;
        L43:
            if (r4 >= r13.length) goto L48;
            r3.append(r13[r4].numerator);
            r3.append('/');
            r3.append(r13[r4].denominator);
            r4 = r4 + 1;
            if (r4 == r13.length) goto L43;
            r3.append(",");
            goto L43
        L48:
            return r3.toString();
        L49:
            return null;
        L8:
            return (String) r9;
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0030: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:49), block:B:18:0x0030 */
        Object getValue(ByteOrder r11) {
            InputStream r3 = null;
            ByteOrderedDataInputStream r4 = new ByteOrderedDataInputStream(this.bytes);     // Catch: Throwable -> L88 IOException -> L90
            r4.setByteOrder(r11);     // Catch: Throwable -> L17 IOException -> L19
            int r5 = 0;
            switch(this.format) {
                case 1: goto L76;
                case 2: goto L55;
                case 3: goto L50;
                case 4: goto L46;
                case 5: goto L42;
                case 6: goto L76;
                case 7: goto L55;
                case 8: goto L38;
                case 9: goto L34;
                case 10: goto L30;
                case 11: goto L26;
                case 12: goto L12;
                default: goto L105;
            };
        L12:
            double[] r12 = new double[this.numberOfComponents];     // Catch: Throwable -> L17 IOException -> L19
        L13:
            Object r13 = r12;
            if (r5 >= this.numberOfComponents) goto L107;
            r12[r5] = r4.readDouble();     // Catch: Throwable -> L17 IOException -> L19
            r5 = r5 + 1;
        L107:
            r4.close();     // Catch: IOException -> L23
            return r13;
        L23:
            e = move-exception;
            Log.e(ExifInterface.TAG, "IOException occurred while closing InputStream", e);
            return r13;
        L26:
            double[] r14 = new double[this.numberOfComponents];     // Catch: Throwable -> L17 IOException -> L19
        L27:
            r13 = r14;
            if (r5 >= this.numberOfComponents) goto L107;
            r14[r5] = r4.readFloat();     // Catch: Throwable -> L17 IOException -> L19
            r5 = r5 + 1;     // Catch: Throwable -> L17 IOException -> L19
            goto L27
        L30:
            Rational[] r15 = new Rational[this.numberOfComponents];     // Catch: Throwable -> L17 IOException -> L19
        L31:
            r13 = r15;
            if (r5 >= this.numberOfComponents) goto L107;
            r15[r5] = new Rational(r4.readInt(), r4.readInt());     // Catch: Throwable -> L17 IOException -> L19
            r5 = r5 + 1;     // Catch: Throwable -> L17 IOException -> L19
            goto L31
        L34:
            int[] r16 = new int[this.numberOfComponents];     // Catch: Throwable -> L17 IOException -> L19
        L35:
            r13 = r16;
            if (r5 >= this.numberOfComponents) goto L107;
            r16[r5] = r4.readInt();     // Catch: Throwable -> L17 IOException -> L19
            r5 = r5 + 1;     // Catch: Throwable -> L17 IOException -> L19
            goto L35
        L38:
            int[] r17 = new int[this.numberOfComponents];     // Catch: Throwable -> L17 IOException -> L19
        L39:
            r13 = r17;
            if (r5 >= this.numberOfComponents) goto L107;
            r17[r5] = r4.readShort();     // Catch: Throwable -> L17 IOException -> L19
            r5 = r5 + 1;     // Catch: Throwable -> L17 IOException -> L19
            goto L39
        L42:
            Rational[] r18 = new Rational[this.numberOfComponents];     // Catch: Throwable -> L17 IOException -> L19
        L43:
            r13 = r18;
            if (r5 >= this.numberOfComponents) goto L107;
            r18[r5] = new Rational(r4.readUnsignedInt(), r4.readUnsignedInt());     // Catch: Throwable -> L17 IOException -> L19
            r5 = r5 + 1;     // Catch: Throwable -> L17 IOException -> L19
            goto L43
        L46:
            long[] r19 = new long[this.numberOfComponents];     // Catch: Throwable -> L17 IOException -> L19
        L47:
            r13 = r19;
            if (r5 >= this.numberOfComponents) goto L107;
            r19[r5] = r4.readUnsignedInt();     // Catch: Throwable -> L17 IOException -> L19
            r5 = r5 + 1;     // Catch: Throwable -> L17 IOException -> L19
            goto L47
        L50:
            int[] r110 = new int[this.numberOfComponents];     // Catch: Throwable -> L17 IOException -> L19
        L51:
            r13 = r110;
            if (r5 >= this.numberOfComponents) goto L107;
            r110[r5] = r4.readUnsignedShort();     // Catch: Throwable -> L17 IOException -> L19
            r5 = r5 + 1;     // Catch: Throwable -> L17 IOException -> L19
            goto L51
        L76:
            byte[] r111 = this.bytes;     // Catch: Throwable -> L17 IOException -> L19
            if (r111.length != 1) goto L82;
            byte r6 = r111[0];     // Catch: Throwable -> L17 IOException -> L19
            if (r6 < 0) goto L82;
            if (r6 > 1) goto L82;
            r13 = new String(new char[]{(char) (r6 + 48)});     // Catch: Throwable -> L17 IOException -> L19
        L82:
            String r7 = new String(r111, ExifInterface.ASCII);     // Catch: Throwable -> L17 IOException -> L19
            r4.close();     // Catch: IOException -> L85
            return r7;
        L85:
            e = move-exception;
            Log.e(ExifInterface.TAG, "IOException occurred while closing InputStream", e);
            return r7;
        L105:
            r4.close();     // Catch: IOException -> L9
            return null;
        L9:
            e = move-exception;
            Log.e(ExifInterface.TAG, "IOException occurred while closing InputStream", e);
            return null;
        L55:
            if (this.numberOfComponents < ExifInterface.EXIF_ASCII_PREFIX.length) goto L64;
            int r112 = 0;
        L57:
            byte[] r8 = ExifInterface.EXIF_ASCII_PREFIX;     // Catch: Throwable -> L17 IOException -> L19
            if (r112 >= r8.length) goto L63;
            if (this.bytes[r112] != r8[r112]) goto L64;
            r112 = r112 + 1;     // Catch: Throwable -> L17 IOException -> L19
            goto L57
        L63:
            r5 = r8.length;     // Catch: Throwable -> L17 IOException -> L19
        L64:
            StringBuilder r113 = new StringBuilder();     // Catch: Throwable -> L17 IOException -> L19
        L66:
            if (r5 >= this.numberOfComponents) goto L75;
            byte r9 = this.bytes[r5];     // Catch: Throwable -> L17 IOException -> L19
            if (r9 == 0) goto L75;
            if (r9 < 32) goto L73;
            r113.append((char) r9);     // Catch: Throwable -> L17 IOException -> L19
        L74:
            r5 = r5 + 1;     // Catch: Throwable -> L17 IOException -> L19
            goto L66
        L73:
            r113.append('?');     // Catch: Throwable -> L17 IOException -> L19
        L75:
            r13 = r113.toString();     // Catch: Throwable -> L17 IOException -> L19
        L19:
            e = e;
        L92:
            Log.w(ExifInterface.TAG, "IOException occurred during reading a value", e);     // Catch: Throwable -> L17
            if (r4 != null) goto L109;
        L98:
            return null;
        L109:
            r4.close();     // Catch: IOException -> L96
        L96:
            e = move-exception;
            Log.e(ExifInterface.TAG, "IOException occurred while closing InputStream", e);
            goto L98
        L17:
            th = th;
            r3 = r3;
        L99:
            if (r3 != null) goto L114;
        L104:
            throw th;
        L114:
            r3.close();     // Catch: IOException -> L102
        L102:
            e = move-exception;
            Log.e(ExifInterface.TAG, "IOException occurred while closing InputStream", e);
        L90:
            e = e;
            r4 = null;
        L88:
            th = th;
            goto L99
        }

        public int size() {
            return ExifInterface.IFD_FORMAT_BYTES_PER_FORMAT[this.format] * this.numberOfComponents;
        }

        public String toString() {
            return "(" + ExifInterface.IFD_FORMAT_NAMES[this.format] + ", data length:" + this.bytes.length + ")";
        }

        ExifAttribute(int r3, int r4, long r5, byte[] r6) {
            this.format = r3;
            this.numberOfComponents = r4;
            this.bytesOffset = r5;
            this.bytes = r6;
        }

        public static ExifAttribute createDouble(double r3, ByteOrder r4) {
            return createDouble(new double[]{r3}, r4);
        }

        public static ExifAttribute createSLong(int r3, ByteOrder r4) {
            return createSLong(new int[]{r3}, r4);
        }

        public static ExifAttribute createULong(long r3, ByteOrder r4) {
            return createULong(new long[]{r3}, r4);
        }

        public static ExifAttribute createUShort(int r3, ByteOrder r4) {
            return createUShort(new int[]{r3}, r4);
        }

        public static ExifAttribute createSRational(Rational r3, ByteOrder r4) {
            return createSRational(new Rational[]{r3}, r4);
        }

        public static ExifAttribute createURational(Rational r3, ByteOrder r4) {
            return createURational(new Rational[]{r3}, r4);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ExifStreamType {
    }

    static class ExifTag {
        public final String name;
        public final int number;
        public final int primaryFormat;
        public final int secondaryFormat;

        ExifTag(String r3, int r4, int r5) {
            this.name = r3;
            this.number = r4;
            this.primaryFormat = r5;
            this.secondaryFormat = -1;
        }

        boolean isFormatCompatible(int r5) {
            int r3 = this.primaryFormat;
            if (r3 == 7) goto L30;
            if (r5 == 7) goto L30;
            if (r3 == r5) goto L30;
            int r4 = this.secondaryFormat;
            if (r4 == r5) goto L30;
            if (r3 == 4) goto L14;
            if (r4 == 4) goto L14;
        L17:
            if (r3 == 9) goto L20;
            if (r4 == 9) goto L20;
        L23:
            if (r3 == 12) goto L26;
            if (r4 == 12) goto L26;
            return false;
        L26:
            if (r5 != 11) goto L31;
            return true;
        L31:
            return false;
        L20:
            if (r5 != 8) goto L23;
            return true;
        L14:
            if (r5 != 3) goto L17;
            return true;
        L30:
            return true;
        }

        ExifTag(String r3, int r4, int r5, int r6) {
            this.name = r3;
            this.number = r4;
            this.primaryFormat = r5;
            this.secondaryFormat = r6;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface IfdType {
    }

    private static class Rational {
        public final long denominator;
        public final long numerator;

        Rational(double r3) {
            this((long) (r3 * 10000.0d), 10000);
        }

        public double calculate() {
            return this.numerator / this.denominator;
        }

        public String toString() {
            return this.numerator + "/" + this.denominator;
        }

        Rational(long r4, long r6) {
            if (r6 != 0) goto L6;
            this.numerator = 0;
            this.denominator = 1;
            return;
        L6:
            this.numerator = r4;
            this.denominator = r6;
        }
    }

    private static class SeekableByteOrderedDataInputStream extends ByteOrderedDataInputStream {
        SeekableByteOrderedDataInputStream(byte[] r3) throws IOException {
            super(r3);
            this.mDataInputStream.mark(Integer.MAX_VALUE);
        }

        public void seek(long r4) throws IOException {
            int r3 = this.mPosition;
            if (r3 <= r4) goto L5;
            this.mPosition = 0;
            this.mDataInputStream.reset();
        L6:
            skipFully((int) r4);
            return;
        L5:
            r4 = r4 - ((long) r3);
            goto L6
        }

        SeekableByteOrderedDataInputStream(InputStream r3) throws IOException {
            super(r3);
            if (r3.markSupported() == false) goto L7;
            this.mDataInputStream.mark(Integer.MAX_VALUE);
            return;
        L7:
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    static {
        DEBUG = Log.isLoggable(TAG, 3);
        ROTATION_ORDER = Arrays.asList(new Integer[]{1, 6, 3, 8});
        FLIPPED_ROTATION_ORDER = Arrays.asList(new Integer[]{2, 7, 4, 5});
        BITS_PER_SAMPLE_RGB = new int[]{8, 8, 8};
        BITS_PER_SAMPLE_GREYSCALE_1 = new int[]{4};
        BITS_PER_SAMPLE_GREYSCALE_2 = new int[]{8};
        JPEG_SIGNATURE = new byte[]{-1, MARKER_SOI, -1};
        HEIF_TYPE_FTYP = new byte[]{102, 116, 121, 112};
        HEIF_BRAND_MIF1 = new byte[]{109, 105, 102, 49};
        HEIF_BRAND_HEIC = new byte[]{104, 101, 105, 99};
        ORF_MAKER_NOTE_HEADER_1 = new byte[]{79, 76, 89, 77, 80, 0};
        ORF_MAKER_NOTE_HEADER_2 = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        PNG_SIGNATURE = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        PNG_CHUNK_TYPE_EXIF = new byte[]{101, 88, 73, 102};
        PNG_CHUNK_TYPE_IHDR = new byte[]{73, 72, 68, 82};
        PNG_CHUNK_TYPE_IEND = new byte[]{73, 69, 78, 68};
        WEBP_SIGNATURE_1 = new byte[]{82, 73, 70, 70};
        WEBP_SIGNATURE_2 = new byte[]{87, 69, 66, 80};
        WEBP_CHUNK_TYPE_EXIF = new byte[]{69, 88, 73, 70};
        WEBP_VP8_SIGNATURE = new byte[]{-99, 1, START_CODE};
        WEBP_CHUNK_TYPE_VP8X = "VP8X".getBytes(Charset.defaultCharset());
        WEBP_CHUNK_TYPE_VP8L = "VP8L".getBytes(Charset.defaultCharset());
        WEBP_CHUNK_TYPE_VP8 = "VP8 ".getBytes(Charset.defaultCharset());
        WEBP_CHUNK_TYPE_ANIM = "ANIM".getBytes(Charset.defaultCharset());
        WEBP_CHUNK_TYPE_ANMF = "ANMF".getBytes(Charset.defaultCharset());
        IFD_FORMAT_NAMES = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        IFD_FORMAT_BYTES_PER_FORMAT = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        EXIF_ASCII_PREFIX = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        ExifTag[] r64 = {new ExifTag(TAG_NEW_SUBFILE_TYPE, 254, 4), new ExifTag(TAG_SUBFILE_TYPE, 255, 4), new ExifTag(TAG_IMAGE_WIDTH, 256, 3, 4), new ExifTag(TAG_IMAGE_LENGTH, 257, 3, 4), new ExifTag(TAG_BITS_PER_SAMPLE, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED, 3), new ExifTag(TAG_COMPRESSION, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED, 3), new ExifTag(TAG_PHOTOMETRIC_INTERPRETATION, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED, 3), new ExifTag(TAG_IMAGE_DESCRIPTION, 270, 2), new ExifTag(TAG_MAKE, 271, 2), new ExifTag(TAG_MODEL, 272, 2), new ExifTag(TAG_STRIP_OFFSETS, 273, 3, 4), new ExifTag(TAG_ORIENTATION, 274, 3), new ExifTag(TAG_SAMPLES_PER_PIXEL, 277, 3), new ExifTag(TAG_ROWS_PER_STRIP, 278, 3, 4), new ExifTag(TAG_STRIP_BYTE_COUNTS, 279, 3, 4), new ExifTag(TAG_X_RESOLUTION, OggPageHeader.MAXIMUM_PAGE_HEADER_SIZE, 5), new ExifTag(TAG_Y_RESOLUTION, 283, 5), new ExifTag(TAG_PLANAR_CONFIGURATION, 284, 3), new ExifTag(TAG_RESOLUTION_UNIT, 296, 3), new ExifTag(TAG_TRANSFER_FUNCTION, 301, 3), new ExifTag(TAG_SOFTWARE, 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag(TAG_ARTIST, 315, 2), new ExifTag(TAG_WHITE_POINT, 318, 5), new ExifTag(TAG_PRIMARY_CHROMATICITIES, Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5), new ExifTag(TAG_SUB_IFD_POINTER, 330, 4), new ExifTag(TAG_JPEG_INTERCHANGE_FORMAT, 513, 4), new ExifTag(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_PROVIDER_REMOVED, 4), new ExifTag(TAG_Y_CB_CR_COEFFICIENTS, 529, 5), new ExifTag(TAG_Y_CB_CR_SUB_SAMPLING, 530, 3), new ExifTag(TAG_Y_CB_CR_POSITIONING, 531, 3), new ExifTag(TAG_REFERENCE_BLACK_WHITE, 532, 5), new ExifTag(TAG_COPYRIGHT, 33432, 2), new ExifTag(TAG_EXIF_IFD_POINTER, 34665, 4), new ExifTag(TAG_GPS_INFO_IFD_POINTER, 34853, 4), new ExifTag(TAG_RW2_SENSOR_TOP_BORDER, 4, 4), new ExifTag(TAG_RW2_SENSOR_LEFT_BORDER, 5, 4), new ExifTag(TAG_RW2_SENSOR_BOTTOM_BORDER, 6, 4), new ExifTag(TAG_RW2_SENSOR_RIGHT_BORDER, 7, 4), new ExifTag(TAG_RW2_ISO, 23, 3), new ExifTag(TAG_RW2_JPG_FROM_RAW, 46, 7), new ExifTag(TAG_XMP, 700, 1)};
        IFD_TIFF_TAGS = r64;
        ExifTag[] r65 = {new ExifTag(TAG_EXPOSURE_TIME, 33434, 5), new ExifTag(TAG_F_NUMBER, 33437, 5), new ExifTag(TAG_EXPOSURE_PROGRAM, 34850, 3), new ExifTag(TAG_SPECTRAL_SENSITIVITY, 34852, 2), new ExifTag(TAG_PHOTOGRAPHIC_SENSITIVITY, 34855, 3), new ExifTag(TAG_OECF, 34856, 7), new ExifTag(TAG_SENSITIVITY_TYPE, 34864, 3), new ExifTag(TAG_STANDARD_OUTPUT_SENSITIVITY, 34865, 4), new ExifTag(TAG_RECOMMENDED_EXPOSURE_INDEX, 34866, 4), new ExifTag(TAG_ISO_SPEED, 34867, 4), new ExifTag(TAG_ISO_SPEED_LATITUDE_YYY, 34868, 4), new ExifTag(TAG_ISO_SPEED_LATITUDE_ZZZ, 34869, 4), new ExifTag(TAG_EXIF_VERSION, 36864, 2), new ExifTag(TAG_DATETIME_ORIGINAL, 36867, 2), new ExifTag(TAG_DATETIME_DIGITIZED, 36868, 2), new ExifTag(TAG_OFFSET_TIME, 36880, 2), new ExifTag(TAG_OFFSET_TIME_ORIGINAL, 36881, 2), new ExifTag(TAG_OFFSET_TIME_DIGITIZED, 36882, 2), new ExifTag(TAG_COMPONENTS_CONFIGURATION, 37121, 7), new ExifTag(TAG_COMPRESSED_BITS_PER_PIXEL, 37122, 5), new ExifTag(TAG_SHUTTER_SPEED_VALUE, 37377, 10), new ExifTag(TAG_APERTURE_VALUE, 37378, 5), new ExifTag(TAG_BRIGHTNESS_VALUE, 37379, 10), new ExifTag(TAG_EXPOSURE_BIAS_VALUE, 37380, 10), new ExifTag(TAG_MAX_APERTURE_VALUE, 37381, 5), new ExifTag(TAG_SUBJECT_DISTANCE, 37382, 5), new ExifTag(TAG_METERING_MODE, 37383, 3), new ExifTag(TAG_LIGHT_SOURCE, 37384, 3), new ExifTag(TAG_FLASH, 37385, 3), new ExifTag(TAG_FOCAL_LENGTH, 37386, 5), new ExifTag(TAG_SUBJECT_AREA, 37396, 3), new ExifTag(TAG_MAKER_NOTE, 37500, 7), new ExifTag(TAG_USER_COMMENT, 37510, 7), new ExifTag(TAG_SUBSEC_TIME, 37520, 2), new ExifTag(TAG_SUBSEC_TIME_ORIGINAL, 37521, 2), new ExifTag(TAG_SUBSEC_TIME_DIGITIZED, 37522, 2), new ExifTag(TAG_FLASHPIX_VERSION, 40960, 7), new ExifTag(TAG_COLOR_SPACE, 40961, 3), new ExifTag(TAG_PIXEL_X_DIMENSION, 40962, 3, 4), new ExifTag(TAG_PIXEL_Y_DIMENSION, 40963, 3, 4), new ExifTag(TAG_RELATED_SOUND_FILE, 40964, 2), new ExifTag(TAG_INTEROPERABILITY_IFD_POINTER, 40965, 4), new ExifTag(TAG_FLASH_ENERGY, 41483, 5), new ExifTag(TAG_SPATIAL_FREQUENCY_RESPONSE, 41484, 7), new ExifTag(TAG_FOCAL_PLANE_X_RESOLUTION, 41486, 5), new ExifTag(TAG_FOCAL_PLANE_Y_RESOLUTION, 41487, 5), new ExifTag(TAG_FOCAL_PLANE_RESOLUTION_UNIT, 41488, 3), new ExifTag(TAG_SUBJECT_LOCATION, 41492, 3), new ExifTag(TAG_EXPOSURE_INDEX, 41493, 5), new ExifTag(TAG_SENSING_METHOD, 41495, 3), new ExifTag(TAG_FILE_SOURCE, 41728, 7), new ExifTag(TAG_SCENE_TYPE, 41729, 7), new ExifTag(TAG_CFA_PATTERN, 41730, 7), new ExifTag(TAG_CUSTOM_RENDERED, 41985, 3), new ExifTag(TAG_EXPOSURE_MODE, 41986, 3), new ExifTag(TAG_WHITE_BALANCE, 41987, 3), new ExifTag(TAG_DIGITAL_ZOOM_RATIO, 41988, 5), new ExifTag(TAG_FOCAL_LENGTH_IN_35MM_FILM, 41989, 3), new ExifTag(TAG_SCENE_CAPTURE_TYPE, 41990, 3), new ExifTag(TAG_GAIN_CONTROL, 41991, 3), new ExifTag(TAG_CONTRAST, 41992, 3), new ExifTag(TAG_SATURATION, 41993, 3), new ExifTag(TAG_SHARPNESS, 41994, 3), new ExifTag(TAG_DEVICE_SETTING_DESCRIPTION, 41995, 7), new ExifTag(TAG_SUBJECT_DISTANCE_RANGE, 41996, 3), new ExifTag(TAG_IMAGE_UNIQUE_ID, 42016, 2), new ExifTag("CameraOwnerName", 42032, 2), new ExifTag(TAG_BODY_SERIAL_NUMBER, 42033, 2), new ExifTag(TAG_LENS_SPECIFICATION, 42034, 5), new ExifTag(TAG_LENS_MAKE, 42035, 2), new ExifTag(TAG_LENS_MODEL, 42036, 2), new ExifTag(TAG_GAMMA, 42240, 5), new ExifTag(TAG_DNG_VERSION, 50706, 1), new ExifTag(TAG_DEFAULT_CROP_SIZE, 50720, 3, 4)};
        IFD_EXIF_TAGS = r65;
        ExifTag[] r66 = {new ExifTag(TAG_GPS_VERSION_ID, 0, 1), new ExifTag(TAG_GPS_LATITUDE_REF, 1, 2), new ExifTag(TAG_GPS_LATITUDE, 2, 5, 10), new ExifTag(TAG_GPS_LONGITUDE_REF, 3, 2), new ExifTag(TAG_GPS_LONGITUDE, 4, 5, 10), new ExifTag(TAG_GPS_ALTITUDE_REF, 5, 1), new ExifTag(TAG_GPS_ALTITUDE, 6, 5), new ExifTag(TAG_GPS_TIMESTAMP, 7, 5), new ExifTag(TAG_GPS_SATELLITES, 8, 2), new ExifTag(TAG_GPS_STATUS, 9, 2), new ExifTag(TAG_GPS_MEASURE_MODE, 10, 2), new ExifTag(TAG_GPS_DOP, 11, 5), new ExifTag(TAG_GPS_SPEED_REF, 12, 2), new ExifTag(TAG_GPS_SPEED, 13, 5), new ExifTag(TAG_GPS_TRACK_REF, 14, 2), new ExifTag(TAG_GPS_TRACK, 15, 5), new ExifTag(TAG_GPS_IMG_DIRECTION_REF, 16, 2), new ExifTag(TAG_GPS_IMG_DIRECTION, 17, 5), new ExifTag(TAG_GPS_MAP_DATUM, 18, 2), new ExifTag(TAG_GPS_DEST_LATITUDE_REF, 19, 2), new ExifTag(TAG_GPS_DEST_LATITUDE, 20, 5), new ExifTag(TAG_GPS_DEST_LONGITUDE_REF, 21, 2), new ExifTag(TAG_GPS_DEST_LONGITUDE, 22, 5), new ExifTag(TAG_GPS_DEST_BEARING_REF, 23, 2), new ExifTag(TAG_GPS_DEST_BEARING, 24, 5), new ExifTag(TAG_GPS_DEST_DISTANCE_REF, 25, 2), new ExifTag(TAG_GPS_DEST_DISTANCE, 26, 5), new ExifTag(TAG_GPS_PROCESSING_METHOD, 27, 7), new ExifTag(TAG_GPS_AREA_INFORMATION, 28, 7), new ExifTag(TAG_GPS_DATESTAMP, 29, 2), new ExifTag(TAG_GPS_DIFFERENTIAL, 30, 3), new ExifTag(TAG_GPS_H_POSITIONING_ERROR, 31, 5)};
        IFD_GPS_TAGS = r66;
        ExifTag[] r67 = {new ExifTag(TAG_INTEROPERABILITY_INDEX, 1, 2)};
        IFD_INTEROPERABILITY_TAGS = r67;
        ExifTag[] r68 = {new ExifTag(TAG_NEW_SUBFILE_TYPE, 254, 4), new ExifTag(TAG_SUBFILE_TYPE, 255, 4), new ExifTag(TAG_THUMBNAIL_IMAGE_WIDTH, 256, 3, 4), new ExifTag(TAG_THUMBNAIL_IMAGE_LENGTH, 257, 3, 4), new ExifTag(TAG_BITS_PER_SAMPLE, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED, 3), new ExifTag(TAG_COMPRESSION, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED, 3), new ExifTag(TAG_PHOTOMETRIC_INTERPRETATION, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED, 3), new ExifTag(TAG_IMAGE_DESCRIPTION, 270, 2), new ExifTag(TAG_MAKE, 271, 2), new ExifTag(TAG_MODEL, 272, 2), new ExifTag(TAG_STRIP_OFFSETS, 273, 3, 4), new ExifTag(TAG_THUMBNAIL_ORIENTATION, 274, 3), new ExifTag(TAG_SAMPLES_PER_PIXEL, 277, 3), new ExifTag(TAG_ROWS_PER_STRIP, 278, 3, 4), new ExifTag(TAG_STRIP_BYTE_COUNTS, 279, 3, 4), new ExifTag(TAG_X_RESOLUTION, OggPageHeader.MAXIMUM_PAGE_HEADER_SIZE, 5), new ExifTag(TAG_Y_RESOLUTION, 283, 5), new ExifTag(TAG_PLANAR_CONFIGURATION, 284, 3), new ExifTag(TAG_RESOLUTION_UNIT, 296, 3), new ExifTag(TAG_TRANSFER_FUNCTION, 301, 3), new ExifTag(TAG_SOFTWARE, 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag(TAG_ARTIST, 315, 2), new ExifTag(TAG_WHITE_POINT, 318, 5), new ExifTag(TAG_PRIMARY_CHROMATICITIES, Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5), new ExifTag(TAG_SUB_IFD_POINTER, 330, 4), new ExifTag(TAG_JPEG_INTERCHANGE_FORMAT, 513, 4), new ExifTag(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_PROVIDER_REMOVED, 4), new ExifTag(TAG_Y_CB_CR_COEFFICIENTS, 529, 5), new ExifTag(TAG_Y_CB_CR_SUB_SAMPLING, 530, 3), new ExifTag(TAG_Y_CB_CR_POSITIONING, 531, 3), new ExifTag(TAG_REFERENCE_BLACK_WHITE, 532, 5), new ExifTag(TAG_COPYRIGHT, 33432, 2), new ExifTag(TAG_EXIF_IFD_POINTER, 34665, 4), new ExifTag(TAG_GPS_INFO_IFD_POINTER, 34853, 4), new ExifTag(TAG_DNG_VERSION, 50706, 1), new ExifTag(TAG_DEFAULT_CROP_SIZE, 50720, 3, 4)};
        IFD_THUMBNAIL_TAGS = r68;
        TAG_RAF_IMAGE_SIZE = new ExifTag(TAG_STRIP_OFFSETS, 273, 3);
        ExifTag[] r70 = {new ExifTag(TAG_ORF_THUMBNAIL_IMAGE, 256, 7), new ExifTag(TAG_ORF_CAMERA_SETTINGS_IFD_POINTER, 8224, 4), new ExifTag(TAG_ORF_IMAGE_PROCESSING_IFD_POINTER, 8256, 4)};
        ORF_MAKER_NOTE_TAGS = r70;
        ExifTag[] r71 = {new ExifTag(TAG_ORF_PREVIEW_IMAGE_START, 257, 4), new ExifTag(TAG_ORF_PREVIEW_IMAGE_LENGTH, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED, 4)};
        ORF_CAMERA_SETTINGS_TAGS = r71;
        ExifTag[] r72 = {new ExifTag(TAG_ORF_ASPECT_FRAME, 4371, 3)};
        ORF_IMAGE_PROCESSING_TAGS = r72;
        ExifTag[] r73 = {new ExifTag(TAG_COLOR_SPACE, 55, 3)};
        PEF_TAGS = r73;
        ExifTag[][] r3 = {r64, r65, r66, r67, r68, r64, r70, r71, r72, r73};
        EXIF_TAGS = r3;
        EXIF_POINTER_TAGS = new ExifTag[]{new ExifTag(TAG_SUB_IFD_POINTER, 330, 4), new ExifTag(TAG_EXIF_IFD_POINTER, 34665, 4), new ExifTag(TAG_GPS_INFO_IFD_POINTER, 34853, 4), new ExifTag(TAG_INTEROPERABILITY_IFD_POINTER, 40965, 4), new ExifTag(TAG_ORF_CAMERA_SETTINGS_IFD_POINTER, 8224, 1), new ExifTag(TAG_ORF_IMAGE_PROCESSING_IFD_POINTER, 8256, 1)};
        sExifTagMapsForReading = new HashMap[r3.length];
        sExifTagMapsForWriting = new HashMap[r3.length];
        sTagSetForCompatibility = new HashSet(Arrays.asList(new String[]{TAG_F_NUMBER, TAG_DIGITAL_ZOOM_RATIO, TAG_EXPOSURE_TIME, TAG_SUBJECT_DISTANCE, TAG_GPS_TIMESTAMP}));
        sExifPointerTagMap = new HashMap();
        Charset r4 = Charset.forName("US-ASCII");
        ASCII = r4;
        IDENTIFIER_EXIF_APP1 = "Exif\u0000\u0000".getBytes(r4);
        IDENTIFIER_XMP_APP1 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(r4);
        Locale r5 = Locale.US;
        SimpleDateFormat r6 = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", r5);
        sFormatterPrimary = r6;
        r6.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat r7 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", r5);
        sFormatterSecondary = r7;
        r7.setTimeZone(TimeZone.getTimeZone("UTC"));
        int r8 = 0;
    L3:
        ExifTag[][] r9 = EXIF_TAGS;
        if (r8 >= r9.length) goto L9;
        sExifTagMapsForReading[r8] = new HashMap();
        sExifTagMapsForWriting[r8] = new HashMap();
        ExifTag[] r10 = r9[r8];
        int r11 = r10.length;
        int r12 = 0;
    L6:
        if (r12 >= r11) goto L8;
        ExifTag r13 = r10[r12];
        sExifTagMapsForReading[r8].put(Integer.valueOf(r13.number), r13);
        sExifTagMapsForWriting[r8].put(r13.name, r13);
        r12 = r12 + 1;
        goto L6
    L8:
        r8 = r8 + 1;
        goto L3
    L9:
        HashMap<Integer, Integer> r14 = sExifPointerTagMap;
        ExifTag[] r15 = EXIF_POINTER_TAGS;
        r14.put(Integer.valueOf(r15[0].number), 5);
        r14.put(Integer.valueOf(r15[1].number), 1);
        r14.put(Integer.valueOf(r15[2].number), 2);
        r14.put(Integer.valueOf(r15[3].number), 3);
        r14.put(Integer.valueOf(r15[4].number), 7);
        r14.put(Integer.valueOf(r15[5].number), 8);
        NON_ZERO_TIME_PATTERN = Pattern.compile(".*[1-9].*");
        GPS_TIMESTAMP_PATTERN = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
        DATETIME_PRIMARY_FORMAT_PATTERN = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        DATETIME_SECONDARY_FORMAT_PATTERN = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    }

    public ExifInterface(@NonNull File r3) throws IOException {
        ExifTag[][] r4 = EXIF_TAGS;
        this.mAttributes = new HashMap[r4.length];
        this.mAttributesOffsets = new HashSet(r4.length);
        this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
        if (r3 == null) goto L7;
        initForFilename(r3.getAbsolutePath());
        return;
    L7:
        throw new NullPointerException("file cannot be null");
    }

    private void addDefaultValuesForCompatibility() {
        String r3 = getAttribute(TAG_DATETIME_ORIGINAL);
        if (r3 == null) goto L8;
        if (getAttribute("DateTime") != null) goto L8;
        this.mAttributes[0].put("DateTime", ExifAttribute.createString(r3));
    L8:
        if (getAttribute(TAG_IMAGE_WIDTH) != null) goto L11;
        this.mAttributes[0].put(TAG_IMAGE_WIDTH, ExifAttribute.createULong(0, this.mExifByteOrder));
    L11:
        if (getAttribute(TAG_IMAGE_LENGTH) != null) goto L14;
        this.mAttributes[0].put(TAG_IMAGE_LENGTH, ExifAttribute.createULong(0, this.mExifByteOrder));
    L14:
        if (getAttribute(TAG_ORIENTATION) != null) goto L17;
        this.mAttributes[0].put(TAG_ORIENTATION, ExifAttribute.createULong(0, this.mExifByteOrder));
    L17:
        if (getAttribute(TAG_LIGHT_SOURCE) != null) goto L20;
        this.mAttributes[1].put(TAG_LIGHT_SOURCE, ExifAttribute.createULong(0, this.mExifByteOrder));
        return;
    }

    private String convertDecimalDegree(double r9) {
        long r3 = (long) r9;
        double r10 = r9 - r3;
        long r4 = (long) (r10 * 60.0d);
        return r3 + "/1," + r4 + "/1," + Math.round(((r10 - (r4 / 60.0d)) * 3600.0d) * 1.0E7d) + "/10000000";
    }

    private static double convertRationalLatLonToDouble(String r11, String r12) {
        String[] r13 = r11.split(",", -1);     // Catch: Throwable -> L18
        String[] r3 = r13[0].split("/", -1);     // Catch: Throwable -> L18
        double r4 = Double.parseDouble(r3[0].trim()) / Double.parseDouble(r3[1].trim());     // Catch: Throwable -> L18
        String[] r5 = r13[1].split("/", -1);     // Catch: Throwable -> L18
        double r7 = Double.parseDouble(r5[0].trim()) / Double.parseDouble(r5[1].trim());     // Catch: Throwable -> L18
        String[] r14 = r13[2].split("/", -1);     // Catch: Throwable -> L18
        double r6 = (r4 + (r7 / 60.0d)) + ((Double.parseDouble(r14[0].trim()) / Double.parseDouble(r14[1].trim())) / 3600.0d);     // Catch: Throwable -> L18
        if (r12.equals(LATITUDE_SOUTH) == true) goto L17;
        if (r12.equals(LONGITUDE_WEST) == true) goto L17;
        if (r12.equals("N") == false) goto L11;
    L15:
        return r6;
    L11:
        if (r12.equals(LONGITUDE_EAST) == true) goto L15;
        throw new IllegalArgumentException();     // Catch: Throwable -> L18
    L17:
        return -r6;
    L19:
        throw new IllegalArgumentException();
    }

    private void copyChunksUpToGivenChunkType(ByteOrderedDataInputStream r4, ByteOrderedDataOutputStream r5, byte[] r6, byte[] r7) throws IOException {
    L2:
        byte[] r3 = new byte[4];
        if (r4.read(r3) != 4) goto L4;
        copyWebPChunk(r4, r5, r3);
        if (Arrays.equals(r3, r6) == true) goto L15;
        if (r7 == null) goto L2;
        if (Arrays.equals(r3, r7) == false) goto L2;
        return;
    L15:
        return;
    L4:
        StringBuilder r8 = new StringBuilder();
        r8.append("Encountered invalid length while copying WebP chunks up tochunk type ");
        Charset r9 = ASCII;
        r8.append(new String(r6, r9));
        if (r7 != null) goto L7;
        String r10 = "";
    L8:
        r8.append(r10);
        throw new IOException(r8.toString());
    L7:
        r10 = " or " + new String(r7, r9);
        goto L8
    }

    private void copyWebPChunk(ByteOrderedDataInputStream r3, ByteOrderedDataOutputStream r4, byte[] r5) throws IOException {
        int r6 = r3.readInt();
        r4.write(r5);
        r4.writeInt(r6);
        if ((r6 % 2) != 1) goto L5;
        r6 = r6 + 1;
    L5:
        ExifInterfaceUtils.copy(r3, r4, r6);
    }

    @Nullable
    private ExifAttribute getExifAttribute(@NonNull String r3) {
        if (r3 == null) goto L19;
        if (TAG_ISO_SPEED_RATINGS.equals(r3) == true) goto L6;
    L9:
        int r4 = 0;
    L11:
        if (r4 >= EXIF_TAGS.length) goto L16;
        ExifAttribute r5 = this.mAttributes[r4].get(r3);
        if (r5 != null) goto L14;
        r4 = r4 + 1;
        goto L11
    L14:
        return r5;
    L16:
        return null;
    L6:
        if (DEBUG == false) goto L8;
        Log.d(TAG, "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
    L8:
        r3 = TAG_PHOTOGRAPHIC_SENSITIVITY;
        goto L9
    L19:
        throw new NullPointerException("tag shouldn't be null");
    }

    private void getHeifAttributes(final SeekableByteOrderedDataInputStream r13) throws IOException {
        if (Build.VERSION.SDK_INT < 28) goto L61;
        MediaMetadataRetriever r3 = new MediaMetadataRetriever();
        ExifInterfaceUtils.Api23Impl.setDataSource(r3, new AnonymousClass1(this, r13));     // Catch: Throwable -> L8 RuntimeException -> L56
        String r4 = r3.extractMetadata(33);     // Catch: Throwable -> L8 RuntimeException -> L56
        String r5 = r3.extractMetadata(34);     // Catch: Throwable -> L8 RuntimeException -> L56
        String r6 = r3.extractMetadata(26);     // Catch: Throwable -> L8 RuntimeException -> L56
        String r7 = r3.extractMetadata(17);     // Catch: Throwable -> L8 RuntimeException -> L56
        if ("yes".equals(r6) == false) goto L11;
        String r8 = r3.extractMetadata(29);     // Catch: Throwable -> L8 RuntimeException -> L56
        String r9 = r3.extractMetadata(30);     // Catch: Throwable -> L8 RuntimeException -> L56
        String r10 = r3.extractMetadata(31);     // Catch: Throwable -> L8 RuntimeException -> L56
    L15:
        if (r8 == null) goto L17;
        this.mAttributes[0].put(TAG_IMAGE_WIDTH, ExifAttribute.createUShort(Integer.parseInt(r8), this.mExifByteOrder));     // Catch: Throwable -> L8 RuntimeException -> L56
    L17:
        if (r9 == null) goto L20;
        this.mAttributes[0].put(TAG_IMAGE_LENGTH, ExifAttribute.createUShort(Integer.parseInt(r9), this.mExifByteOrder));     // Catch: Throwable -> L8 RuntimeException -> L56
    L20:
        if (r10 == null) goto L32;
        int r11 = Integer.parseInt(r10);     // Catch: Throwable -> L8 RuntimeException -> L56
        if (r11 != 90) goto L24;
        int r12 = 6;
    L31:
        this.mAttributes[0].put(TAG_ORIENTATION, ExifAttribute.createUShort(r12, this.mExifByteOrder));     // Catch: Throwable -> L8 RuntimeException -> L56
        goto L32
    L24:
        if (r11 != 180) goto L26;
        r12 = 3;
        goto L31
    L26:
        if (r11 == 270) goto L28;
        r12 = 1;
        goto L31
    L28:
        r12 = 8;
    L32:
        if (r4 == null) goto L52;
        if (r5 == null) goto L52;
        int r14 = Integer.parseInt(r4);     // Catch: Throwable -> L8 RuntimeException -> L56
        int r15 = Integer.parseInt(r5);     // Catch: Throwable -> L8 RuntimeException -> L56
        if (r15 <= 6) goto L50;
        r13.seek(r14);     // Catch: Throwable -> L8 RuntimeException -> L56
        byte[] r16 = new byte[6];     // Catch: Throwable -> L8 RuntimeException -> L56
        if (r13.read(r16) != 6) goto L48;
        int r17 = r14 + 6;     // Catch: Throwable -> L8 RuntimeException -> L56
        int r18 = r15 - 6;     // Catch: Throwable -> L8 RuntimeException -> L56
        if (Arrays.equals(r16, IDENTIFIER_EXIF_APP1) == false) goto L46;
        byte[] r19 = new byte[r18];     // Catch: Throwable -> L8 RuntimeException -> L56
        if (r13.read(r19) != r18) goto L44;
        this.mOffsetToExifData = r17;     // Catch: Throwable -> L8 RuntimeException -> L56
        readExifSegment(r19, 0);     // Catch: Throwable -> L8 RuntimeException -> L56
        goto L52
    L44:
        throw new IOException("Can't read exif");     // Catch: Throwable -> L8 RuntimeException -> L56
    L46:
        throw new IOException("Invalid identifier");     // Catch: Throwable -> L8 RuntimeException -> L56
    L48:
        throw new IOException("Can't read identifier");     // Catch: Throwable -> L8 RuntimeException -> L56
    L50:
        throw new IOException("Invalid exif length");     // Catch: Throwable -> L8 RuntimeException -> L56
    L52:
        if (DEBUG == false) goto L54;
        Log.d(TAG, "Heif meta: " + r8 + "x" + r9 + ", rotation " + r10);     // Catch: Throwable -> L8 RuntimeException -> L56
    L54:
        r3.release();
        return;
    L11:
        if ("yes".equals(r7) == false) goto L13;
        r8 = r3.extractMetadata(18);     // Catch: Throwable -> L8 RuntimeException -> L56
        r9 = r3.extractMetadata(19);     // Catch: Throwable -> L8 RuntimeException -> L56
        r10 = r3.extractMetadata(24);     // Catch: Throwable -> L8 RuntimeException -> L56
        goto L15
    L13:
        r8 = null;
        r9 = null;
        r10 = null;
    L8:
        th = move-exception;
        r3.release();
        throw th;
    L57:
        throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");     // Catch: Throwable -> L8
    L61:
        throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
    }

    private void getJpegAttributes(ByteOrderedDataInputStream r21, int r22, int r23) throws IOException {
        if (DEBUG == false) goto L5;
        Log.d(TAG, "getJpegAttributes starting with: " + r21);
    L5:
        r21.setByteOrder(ByteOrder.BIG_ENDIAN);
        byte r3 = r21.readByte();
        if (r3 != (-1)) goto L73;
        if (r21.readByte() != (-40)) goto L71;
        int r4 = 2;
    L10:
        byte r5 = r21.readByte();
        if (r5 != (-1)) goto L69;
        byte r6 = r21.readByte();
        boolean r7 = DEBUG;
        if (r7 == false) goto L16;
        Log.d(TAG, "Found JPEG segment indicator: " + Integer.toHexString(r6 & 255));
    L16:
        if (r6 == (-39)) goto L66;
        if (r6 == (-38)) goto L66;
        int r8 = r21.readUnsignedShort();
        int r9 = r8 - 2;
        int r10 = r4 + 4;
        if (r7 == false) goto L24;
        Log.d(TAG, "JPEG segment: " + Integer.toHexString(r6 & 255) + " (length: " + r8 + ")");
    L24:
        if (r9 < 0) goto L65;
        if (r6 != (-31)) goto L28;
        byte[] r11 = new byte[r9];
        r21.readFully(r11);
        int r12 = r10 + r9;
        byte[] r13 = IDENTIFIER_EXIF_APP1;
        if (ExifInterfaceUtils.startsWith(r11, r13) == false) goto L54;
        byte[] r14 = Arrays.copyOfRange(r11, r13.length, r9);
        this.mOffsetToExifData = (r22 + r10) + r13.length;
        readExifSegment(r14, r23);
        setThumbnailData(new ByteOrderedDataInputStream(r14));
    L59:
        r10 = r12;
        r9 = 0;
    L60:
        if (r9 < 0) goto L63;
        r21.skipFully(r9);
        r4 = r10 + r9;
        goto L10
    L63:
        throw new IOException("Invalid length");
    L54:
        byte[] r15 = IDENTIFIER_XMP_APP1;
        if (ExifInterfaceUtils.startsWith(r11, r15) == false) goto L59;
        int r16 = r10 + r15.length;
        byte[] r17 = Arrays.copyOfRange(r11, r15.length, r9);
        if (getAttribute(TAG_XMP) != null) goto L59;
        this.mAttributes[0].put(TAG_XMP, new ExifAttribute(1, r17.length, r16, r17));
        this.mXmpIsFromSeparateMarker = true;
        goto L59
    L28:
        if (r6 == (-2)) goto L43;
        switch(r6) {
            case -64: goto L34;
            case -63: goto L34;
            case -62: goto L34;
            case -61: goto L34;
            default: goto L30;
        };
    L30:
        switch(r6) {
            case -59: goto L34;
            case -58: goto L34;
            case -57: goto L34;
            default: goto L31;
        };
    L31:
        switch(r6) {
            case -55: goto L34;
            case -54: goto L34;
            case -53: goto L34;
            default: goto L32;
        };
    L32:
        switch(r6) {
            case -51: goto L34;
            case -50: goto L34;
            case -49: goto L34;
            default: goto L60;
        };
    L34:
        r21.skipFully(1);
        HashMap<String, ExifAttribute> r18 = this.mAttributes[r23];
        if (r23 == 4) goto L37;
        String r19 = TAG_IMAGE_LENGTH;
    L38:
        r18.put(r19, ExifAttribute.createULong(r21.readUnsignedShort(), this.mExifByteOrder));
        HashMap<String, ExifAttribute> r20 = this.mAttributes[r23];
        if (r23 == 4) goto L41;
        String r24 = TAG_IMAGE_WIDTH;
    L42:
        r20.put(r24, ExifAttribute.createULong(r21.readUnsignedShort(), this.mExifByteOrder));
        r9 = r8 - 7;
        goto L60
    L41:
        r24 = TAG_THUMBNAIL_IMAGE_WIDTH;
        goto L42
    L37:
        r19 = TAG_THUMBNAIL_IMAGE_LENGTH;
        goto L38
    L43:
        byte[] r25 = new byte[r9];
        if (r21.read(r25) != r9) goto L50;
        if (getAttribute(TAG_USER_COMMENT) != null) goto L48;
        this.mAttributes[1].put(TAG_USER_COMMENT, ExifAttribute.createString(new String(r25, ASCII)));
    L48:
        r9 = 0;
        goto L60
    L50:
        throw new IOException("Invalid exif");
    L65:
        throw new IOException("Invalid length");
    L66:
        r21.setByteOrder(this.mExifByteOrder);
        return;
    L69:
        throw new IOException("Invalid marker:" + Integer.toHexString(r5 & 255));
    L71:
        throw new IOException("Invalid marker: " + Integer.toHexString(r3 & 255));
    L73:
        throw new IOException("Invalid marker: " + Integer.toHexString(r3 & 255));
    }

    private int getMimeType(BufferedInputStream r3) throws IOException {
        r3.mark(5000);
        byte[] r4 = new byte[5000];
        r3.read(r4);
        r3.reset();
        if (isJpegFormat(r4) == false) goto L7;
        return 4;
    L7:
        if (isRafFormat(r4) == false) goto L11;
        return 9;
    L11:
        if (isHeifFormat(r4) == false) goto L15;
        return 12;
    L15:
        if (isOrfFormat(r4) == false) goto L19;
        return 7;
    L19:
        if (isRw2Format(r4) == false) goto L23;
        return 10;
    L23:
        if (isPngFormat(r4) == false) goto L27;
        return 13;
    L27:
        if (isWebpFormat(r4) == false) goto L30;
        return 14;
    L30:
        return 0;
    }

    private void getOrfAttributes(SeekableByteOrderedDataInputStream r6) throws IOException {
        getRawAttributes(r6);
        ExifAttribute r7 = this.mAttributes[1].get(TAG_MAKER_NOTE);
        if (r7 == null) goto L32;
        SeekableByteOrderedDataInputStream r3 = new SeekableByteOrderedDataInputStream(r7.bytes);
        r3.setByteOrder(this.mExifByteOrder);
        byte[] r8 = ORF_MAKER_NOTE_HEADER_1;
        byte[] r4 = new byte[r8.length];
        r3.readFully(r4);
        r3.seek(0);
        byte[] r5 = ORF_MAKER_NOTE_HEADER_2;
        byte[] r9 = new byte[r5.length];
        r3.readFully(r9);
        if (Arrays.equals(r4, r8) == false) goto L8;
        r3.seek(8);
    L10:
        readImageFileDirectory(r3, 6);
        ExifAttribute r10 = this.mAttributes[7].get(TAG_ORF_PREVIEW_IMAGE_START);
        ExifAttribute r11 = this.mAttributes[7].get(TAG_ORF_PREVIEW_IMAGE_LENGTH);
        if (r10 == null) goto L14;
        if (r11 == null) goto L14;
        this.mAttributes[5].put(TAG_JPEG_INTERCHANGE_FORMAT, r10);
        this.mAttributes[5].put(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, r11);
    L14:
        ExifAttribute r12 = this.mAttributes[8].get(TAG_ORF_ASPECT_FRAME);
        if (r12 == null) goto L33;
        int[] r13 = (int[]) r12.getValue(this.mExifByteOrder);
        if (r13 != null) goto L19;
    L30:
        Log.w(TAG, "Invalid aspect frame values. frame=" + Arrays.toString(r13));
        return;
    L19:
        if (r13.length != 4) goto L30;
        int r14 = r13[2];
        int r15 = r13[0];
        if (r14 <= r15) goto L34;
        int r16 = r13[3];
        int r17 = r13[1];
        if (r16 <= r17) goto L35;
        int r18 = (r14 - r15) + 1;
        int r19 = (r16 - r17) + 1;
        if (r18 >= r19) goto L28;
        int r20 = r18 + r19;
        r19 = r20 - r19;
        r18 = r20 - r19;
    L28:
        ExifAttribute r21 = ExifAttribute.createUShort(r18, this.mExifByteOrder);
        ExifAttribute r22 = ExifAttribute.createUShort(r19, this.mExifByteOrder);
        this.mAttributes[0].put(TAG_IMAGE_WIDTH, r21);
        this.mAttributes[0].put(TAG_IMAGE_LENGTH, r22);
        return;
    L35:
        return;
    L34:
        return;
    L33:
        return;
    L8:
        if (Arrays.equals(r9, r5) == false) goto L10;
        r3.seek(12);
        goto L10
    }

    private void getPngAttributes(ByteOrderedDataInputStream r6) throws IOException {
        if (DEBUG == false) goto L5;
        Log.d(TAG, "getPngAttributes starting with: " + r6);
    L5:
        r6.setByteOrder(ByteOrder.BIG_ENDIAN);
        byte[] r3 = PNG_SIGNATURE;
        r6.skipFully(r3.length);
        int r4 = r3.length;
    L35:
        int r5 = r6.readInt();     // Catch: EOFException -> L33
        byte[] r7 = new byte[4];     // Catch: EOFException -> L33
        if (r6.read(r7) != 4) goto L32;
        int r8 = r4 + 8;     // Catch: EOFException -> L33
        if (r8 != 16) goto L16;
        if (Arrays.equals(r7, PNG_CHUNK_TYPE_IHDR) == true) goto L16;
        throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");     // Catch: EOFException -> L33
    L16:
        if (Arrays.equals(r7, PNG_CHUNK_TYPE_IEND) == true) goto L17;
        if (Arrays.equals(r7, PNG_CHUNK_TYPE_EXIF) == true) goto L20;
        int r9 = r5 + 4;     // Catch: EOFException -> L33
        r6.skipFully(r9);     // Catch: EOFException -> L33
        r4 = r8 + r9;     // Catch: EOFException -> L33
        goto L35
    L20:
        byte[] r10 = new byte[r5];     // Catch: EOFException -> L33
        if (r6.read(r10) != r5) goto L29;
        int r11 = r6.readInt();     // Catch: EOFException -> L33
        CRC32 r12 = new CRC32();     // Catch: EOFException -> L33
        r12.update(r7);     // Catch: EOFException -> L33
        r12.update(r10);     // Catch: EOFException -> L33
        if (((int) r12.getValue()) != r11) goto L27;
        this.mOffsetToExifData = r8;     // Catch: EOFException -> L33
        readExifSegment(r10, 0);     // Catch: EOFException -> L33
        validateImages();     // Catch: EOFException -> L33
        setThumbnailData(new ByteOrderedDataInputStream(r10));     // Catch: EOFException -> L33
        return;
    L27:
        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + r11 + ", calculated CRC value: " + r12.getValue());     // Catch: EOFException -> L33
    L29:
        throw new IOException("Failed to read given length for given PNG chunk type: " + ExifInterfaceUtils.byteArrayToHexString(r7));     // Catch: EOFException -> L33
    L17:
        return;
    L32:
        throw new IOException("Encountered invalid length while parsing PNG chunktype");     // Catch: EOFException -> L33
    L34:
        throw new IOException("Encountered corrupt PNG file.");
    }

    private void getRafAttributes(ByteOrderedDataInputStream r8) throws IOException {
        boolean r3 = DEBUG;
        if (r3 == false) goto L5;
        Log.d(TAG, "getRafAttributes starting with: " + r8);
    L5:
        r8.skipFully(84);
        byte[] r4 = new byte[4];
        byte[] r5 = new byte[4];
        byte[] r6 = new byte[4];
        r8.read(r4);
        r8.read(r5);
        r8.read(r6);
        int r7 = ByteBuffer.wrap(r4).getInt();
        int r9 = ByteBuffer.wrap(r5).getInt();
        int r10 = ByteBuffer.wrap(r6).getInt();
        byte[] r11 = new byte[r9];
        r8.skipFully(r7 - r8.position());
        r8.read(r11);
        getJpegAttributes(new ByteOrderedDataInputStream(r11), r7, 5);
        r8.skipFully(r10 - r8.position());
        r8.setByteOrder(ByteOrder.BIG_ENDIAN);
        int r12 = r8.readInt();
        if (r3 == false) goto L8;
        Log.d(TAG, "numberOfDirectoryEntry: " + r12);
    L8:
        int r13 = 0;
    L9:
        if (r13 >= r12) goto L20;
        int r14 = r8.readUnsignedShort();
        int r15 = r8.readUnsignedShort();
        if (r14 == TAG_RAF_IMAGE_SIZE.number) goto L12;
        r8.skipFully(r15);
        r13 = r13 + 1;
        goto L9
    L12:
        short r16 = r8.readShort();
        short r17 = r8.readShort();
        ExifAttribute r18 = ExifAttribute.createUShort(r16, this.mExifByteOrder);
        ExifAttribute r19 = ExifAttribute.createUShort(r17, this.mExifByteOrder);
        this.mAttributes[0].put(TAG_IMAGE_LENGTH, r18);
        this.mAttributes[0].put(TAG_IMAGE_WIDTH, r19);
        if (DEBUG == false) goto L17;
        Log.d(TAG, "Updated to length: " + r16 + ", width: " + r17);
        return;
    L17:
        return;
    }

    private void getRawAttributes(SeekableByteOrderedDataInputStream r4) throws IOException {
        parseTiffHeaders(r4);
        readImageFileDirectory(r4, 0);
        updateImageSizeValues(r4, 0);
        updateImageSizeValues(r4, 5);
        updateImageSizeValues(r4, 4);
        validateImages();
        if (this.mMimeType != 8) goto L10;
        ExifAttribute r5 = this.mAttributes[1].get(TAG_MAKER_NOTE);
        if (r5 == null) goto L11;
        SeekableByteOrderedDataInputStream r3 = new SeekableByteOrderedDataInputStream(r5.bytes);
        r3.setByteOrder(this.mExifByteOrder);
        r3.skipFully(6);
        readImageFileDirectory(r3, 9);
        ExifAttribute r6 = this.mAttributes[9].get(TAG_COLOR_SPACE);
        if (r6 == null) goto L12;
        this.mAttributes[1].put(TAG_COLOR_SPACE, r6);
        return;
    L12:
        return;
    L11:
        return;
    }

    private void getRw2Attributes(SeekableByteOrderedDataInputStream r5) throws IOException {
        if (DEBUG == false) goto L5;
        Log.d(TAG, "getRw2Attributes starting with: " + r5);
    L5:
        getRawAttributes(r5);
        ExifAttribute r6 = this.mAttributes[0].get(TAG_RW2_JPG_FROM_RAW);
        if (r6 == null) goto L8;
        getJpegAttributes(new ByteOrderedDataInputStream(r6.bytes), (int) r6.bytesOffset, 5);
    L8:
        ExifAttribute r7 = this.mAttributes[0].get(TAG_RW2_ISO);
        ExifAttribute r3 = this.mAttributes[1].get(TAG_PHOTOGRAPHIC_SENSITIVITY);
        if (r7 == null) goto L13;
        if (r3 != null) goto L14;
        this.mAttributes[1].put(TAG_PHOTOGRAPHIC_SENSITIVITY, r7);
        return;
    L14:
        return;
    }

    private void getStandaloneAttributes(SeekableByteOrderedDataInputStream r3) throws IOException {
        byte[] r4 = IDENTIFIER_EXIF_APP1;
        r3.skipFully(r4.length);
        byte[] r5 = new byte[r3.available()];
        r3.readFully(r5);
        this.mOffsetToExifData = r4.length;
        readExifSegment(r5, 0);
    }

    private void getWebpAttributes(ByteOrderedDataInputStream r6) throws IOException {
        if (DEBUG == false) goto L5;
        Log.d(TAG, "getWebpAttributes starting with: " + r6);
    L5:
        r6.setByteOrder(ByteOrder.LITTLE_ENDIAN);
        r6.skipFully(WEBP_SIGNATURE_1.length);
        int r3 = r6.readInt() + 8;
        byte[] r4 = WEBP_SIGNATURE_2;
        r6.skipFully(r4.length);
        int r5 = r4.length + 8;
    L31:
        byte[] r7 = new byte[4];     // Catch: EOFException -> L29
        if (r6.read(r7) != 4) goto L28;
        int r8 = r6.readInt();     // Catch: EOFException -> L29
        int r9 = r5 + 8;     // Catch: EOFException -> L29
        if (Arrays.equals(WEBP_CHUNK_TYPE_EXIF, r7) == true) goto L11;
        if ((r8 % 2) != 1) goto L20;
        r8 = r8 + 1;     // Catch: EOFException -> L29
    L20:
        r5 = r9 + r8;     // Catch: EOFException -> L29
        if (r5 == r3) goto L22;
        if (r5 > r3) goto L26;
        r6.skipFully(r8);     // Catch: EOFException -> L29
        goto L31
    L26:
        throw new IOException("Encountered WebP file with invalid chunk size");     // Catch: EOFException -> L29
    L22:
        return;
    L11:
        byte[] r10 = new byte[r8];     // Catch: EOFException -> L29
        if (r6.read(r10) != r8) goto L16;
        this.mOffsetToExifData = r9;     // Catch: EOFException -> L29
        readExifSegment(r10, 0);     // Catch: EOFException -> L29
        setThumbnailData(new ByteOrderedDataInputStream(r10));     // Catch: EOFException -> L29
        return;
    L16:
        throw new IOException("Failed to read given length for given PNG chunk type: " + ExifInterfaceUtils.byteArrayToHexString(r7));     // Catch: EOFException -> L29
    L28:
        throw new IOException("Encountered invalid length while parsing WebP chunktype");     // Catch: EOFException -> L29
    L30:
        throw new IOException("Encountered corrupt WebP file.");
    }

    private static Pair<Integer, Integer> guessDataFormat(String r13) {
        int r10 = 1;
        if (r13.contains(",") == false) goto L35;
        String[] r14 = r13.split(",", -1);
        Pair<Integer, Integer> r3 = guessDataFormat(r14[0]);
        if (((Integer) r3.first).intValue() != 2) goto L8;
        return r3;
    L8:
        if (r10 >= r14.length) goto L33;
        Pair<Integer, Integer> r4 = guessDataFormat(r14[r10]);
        if (((Integer) r4.first).equals(r3.first) == false) goto L12;
    L15:
        int r5 = ((Integer) r3.first).intValue();
    L17:
        if (((Integer) r3.second).intValue() != (-1)) goto L19;
    L23:
        int r6 = -1;
    L24:
        if (r5 != (-1)) goto L28;
        if (r6 != (-1)) goto L28;
        return new Pair(2, -1);
    L28:
        if (r5 != (-1)) goto L30;
        r3 = new Pair(Integer.valueOf(r6), -1);
    L32:
        r10 = r10 + 1;
        goto L8
    L30:
        if (r6 != (-1)) goto L32;
        r3 = new Pair(Integer.valueOf(r5), -1);
        goto L32
    L19:
        if (((Integer) r4.first).equals(r3.second) == false) goto L21;
    L22:
        r6 = ((Integer) r3.second).intValue();
        goto L24
    L21:
        if (((Integer) r4.second).equals(r3.second) == false) goto L23;
    L12:
        if (((Integer) r4.second).equals(r3.first) == true) goto L15;
        r5 = -1;
        goto L17
    L33:
        return r3;
    L35:
        if (r13.contains("/") == false) goto L72;
        String[] r15 = r13.split("/", -1);
        if (r15.length != 2) goto L55;
        long r7 = (long) Double.parseDouble(r15[0]);     // Catch: NumberFormatException -> L71
        long r9 = (long) Double.parseDouble(r15[1]);     // Catch: NumberFormatException -> L71
        if (r7 < 0) goto L53;
        if (r9 < 0) goto L53;
        if (r7 > 2147483647L) goto L51;
        if (r9 > 2147483647L) goto L51;
        return new Pair(10, 5);
    L51:
        return new Pair(5, -1);
    L53:
        return new Pair(10, -1);
    L55:
        return new Pair(2, -1);
    L72:
        long r8 = Long.parseLong(r13);     // Catch: NumberFormatException -> L67
        if (r8 >= 0) goto L59;
    L62:
        if (r8 >= 0) goto L66;
        return new Pair(9, -1);
    L66:
        return new Pair(4, -1);
    L59:
        if (r8 > 65535) goto L62;
        return new Pair(3, 4);
    L67:
        Double.parseDouble(r13);     // Catch: NumberFormatException -> L69
        return new Pair(12, -1);
    L70:
        return new Pair(2, -1);
    }

    private void handleThumbnailFromJfif(ByteOrderedDataInputStream r5, HashMap r6) throws IOException {
        ExifAttribute r3 = (ExifAttribute) r6.get(TAG_JPEG_INTERCHANGE_FORMAT);
        ExifAttribute r7 = (ExifAttribute) r6.get(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
        if (r3 == null) goto L22;
        if (r7 == null) goto L23;
        int r4 = r3.getIntValue(this.mExifByteOrder);
        int r8 = r7.getIntValue(this.mExifByteOrder);
        if (this.mMimeType != 7) goto L8;
        r4 = r4 + this.mOrfMakerNoteOffset;
    L8:
        if (r4 <= 0) goto L19;
        if (r8 <= 0) goto L19;
        this.mHasThumbnail = true;
        if (this.mFilename == null) goto L13;
    L17:
        this.mThumbnailOffset = r4;
        this.mThumbnailLength = r8;
        goto L19
    L13:
        if (this.mAssetInputStream != null) goto L17;
        if (this.mSeekableFileDescriptor != null) goto L17;
        byte[] r9 = new byte[r8];
        r5.skip(r4);
        r5.read(r9);
        this.mThumbnailBytes = r9;
    L19:
        if (DEBUG == false) goto L24;
        Log.d(TAG, "Setting thumbnail attributes with offset: " + r4 + ", length: " + r8);
        return;
    L24:
        return;
    L23:
        return;
    }

    private void handleThumbnailFromStrips(ByteOrderedDataInputStream r19, HashMap r20) throws IOException {
        ExifAttribute r3 = (ExifAttribute) r20.get(TAG_STRIP_OFFSETS);
        ExifAttribute r4 = (ExifAttribute) r20.get(TAG_STRIP_BYTE_COUNTS);
        if (r3 == null) goto L55;
        if (r4 == null) goto L56;
        long[] r5 = ExifInterfaceUtils.convertToLongArray(r3.getValue(this.mExifByteOrder));
        long[] r6 = ExifInterfaceUtils.convertToLongArray(r4.getValue(this.mExifByteOrder));
        if (r5 != null) goto L8;
    L48:
        Log.w(TAG, "stripOffsets should not be null or have zero length.");
        return;
    L8:
        if (r5.length == 0) goto L48;
        if (r6 != null) goto L12;
    L46:
        Log.w(TAG, "stripByteCounts should not be null or have zero length.");
        return;
    L12:
        if (r6.length == 0) goto L46;
        if (r5.length == r6.length) goto L18;
        Log.w(TAG, "stripOffsets and stripByteCounts should have same length.");
        return;
    L18:
        int r7 = r6.length;
        long r8 = 0;
        int r9 = 0;
    L19:
        if (r9 >= r7) goto L21;
        r8 = r8 + r6[r9];
        r9 = r9 + 1;
        goto L19
    L21:
        int r10 = (int) r8;
        byte[] r11 = new byte[r10];
        this.mAreThumbnailStripsConsecutive = true;
        this.mHasThumbnailStrips = true;
        this.mHasThumbnail = true;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
    L23:
        if (r12 >= r5.length) goto L42;
        int r15 = (int) r5[r12];
        int r16 = (int) r6[r12];
        if (r12 < (r5.length - 1)) goto L27;
    L29:
        int r17 = r15 - r13;
        if (r17 < 0) goto L31;
        long r18 = r17;
        if (r19.skip(r18) != r18) goto L35;
        int r110 = r13 + r17;
        byte[] r111 = new byte[r16];
        if (r19.read(r111) != r16) goto L39;
        r13 = r110 + r16;
        System.arraycopy(r111, 0, r11, r14, r16);
        r14 = r14 + r16;
        r12 = r12 + 1;
        goto L23
    L39:
        Log.d(TAG, "Failed to read " + r16 + " bytes.");
        return;
    L35:
        Log.d(TAG, "Failed to skip " + r17 + " bytes.");
        return;
    L31:
        Log.d(TAG, "Invalid strip offset value");
        return;
    L27:
        if ((r15 + r16) == r5[r12 + 1]) goto L29;
        this.mAreThumbnailStripsConsecutive = false;
        goto L29
    L42:
        this.mThumbnailBytes = r11;
        if (this.mAreThumbnailStripsConsecutive == false) goto L57;
        this.mThumbnailOffset = (int) r5[0];
        this.mThumbnailLength = r10;
        return;
    L57:
        return;
    L56:
        return;
    }

    private void initForFilename(String r3) throws IOException {
        if (r3 == null) goto L18;
        FileInputStream r4 = null;
        this.mAssetInputStream = null;
        this.mFilename = r3;
        FileInputStream r5 = new FileInputStream(r3);     // Catch: Throwable -> L14
    L8:
        th = th;
        r4 = r5;
    L15:
        ExifInterfaceUtils.closeQuietly(r4);
        throw th;
    L6:
        if (isSeekableFD(r5.getFD()) == false) goto L10;
        this.mSeekableFileDescriptor = r5.getFD();     // Catch: Throwable -> L8
    L11:
        loadAttributes(r5);     // Catch: Throwable -> L8
        ExifInterfaceUtils.closeQuietly(r5);
        return;
    L10:
        this.mSeekableFileDescriptor = null;     // Catch: Throwable -> L8
    L14:
        th = th;
        goto L15
    L18:
        throw new NullPointerException("filename cannot be null");
    }

    private static boolean isExifDataOnly(BufferedInputStream r4) throws IOException {
        byte[] r3 = IDENTIFIER_EXIF_APP1;
        r4.mark(r3.length);
        byte[] r5 = new byte[r3.length];
        r4.read(r5);
        r4.reset();
        int r6 = 0;
    L3:
        byte[] r7 = IDENTIFIER_EXIF_APP1;
        if (r6 >= r7.length) goto L9;
        if (r5[r6] != r7[r6]) goto L7;
        r6 = r6 + 1;
        goto L3
    L7:
        return false;
    L9:
        return true;
    }

    private boolean isHeifFormat(byte[] r15) throws IOException {
        ByteOrderedDataInputStream r3 = null;
        ByteOrderedDataInputStream r4 = new ByteOrderedDataInputStream(r15);     // Catch: Throwable -> L50 Exception -> L52
        long r5 = r4.readInt();     // Catch: Throwable -> L15 Exception -> L17
        byte[] r6 = new byte[4];     // Catch: Throwable -> L15 Exception -> L17
        r4.read(r6);     // Catch: Throwable -> L15 Exception -> L17
        if (Arrays.equals(r6, HEIF_TYPE_FTYP) == true) goto L9;
        r4.close();
        return false;
    L9:
        if (r5 != 1) goto L19;
        r5 = r4.readLong();     // Catch: Throwable -> L15 Exception -> L17
        long r10 = 16;
        if (r5 >= 16) goto L21;
        r4.close();
        return false;
    L21:
        if (r5 > r15.length) goto L23;
    L24:
        long r7 = r5 - r10;
        if (r7 >= 8) goto L28;
        r4.close();
        return false;
    L28:
        byte[] r16 = new byte[4];     // Catch: Throwable -> L15 Exception -> L17
        long r8 = 0;
        boolean r9 = false;
        boolean r11 = false;
    L29:
        if (r8 >= (r7 / 4)) goto L49;
        if (r4.read(r16) != 4) goto L33;
        if (r8 == 1) goto L48;
        if (Arrays.equals(r16, HEIF_BRAND_MIF1) == false) goto L42;
        r9 = true;
    L44:
        if (r9 == false) goto L48;
        if (r11 == false) goto L48;
        r4.close();
        return true;
    L42:
        if (Arrays.equals(r16, HEIF_BRAND_HEIC) == false) goto L44;
        r11 = true;
    L48:
        r8 = r8 + 1;
        goto L29
    L33:
        r4.close();
        return false;
    L49:
        r4.close();
    L58:
        return false;
    L23:
        r5 = r15.length;     // Catch: Throwable -> L15 Exception -> L17
        goto L24
    L19:
        r10 = 8;
    L17:
        e = e;
        r3 = r4;
    L54:
        if (DEBUG == false) goto L56;
        Log.d(TAG, "Exception parsing HEIF file type box.", e);     // Catch: Throwable -> L50
    L56:
        if (r3 == null) goto L58;
        r3.close();
    L15:
        th = th;
        r3 = r4;
    L59:
        if (r3 == null) goto L61;
        r3.close();
    L61:
        throw th;
    L52:
        e = e;
    L50:
        th = th;
        goto L59
    }

    private static boolean isJpegFormat(byte[] r4) throws IOException {
        int r3 = 0;
    L3:
        byte[] r5 = JPEG_SIGNATURE;
        if (r3 >= r5.length) goto L9;
        if (r4[r3] != r5[r3]) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return false;
    L9:
        return true;
    }

    private boolean isOrfFormat(byte[] r4) throws IOException {
        boolean r3 = false;
        ByteOrderedDataInputStream r5 = null;
        ByteOrderedDataInputStream r6 = new ByteOrderedDataInputStream(r4);     // Catch: Throwable -> L15 Exception -> L22
        ByteOrder r7 = readByteOrder(r6);     // Catch: Throwable -> L12 Exception -> L14
        this.mExifByteOrder = r7;     // Catch: Throwable -> L12 Exception -> L14
        r6.setByteOrder(r7);     // Catch: Throwable -> L12 Exception -> L14
        short r8 = r6.readShort();     // Catch: Throwable -> L12 Exception -> L14
    L6:
        if (r8 != 20306) goto L8;
    L9:
        r3 = true;
    L10:
        r6.close();
        return r3;
    L8:
        if (r8 != 21330) goto L10;
    L14:
        r5 = r6;
    L12:
        th = th;
        r5 = r6;
    L16:
        if (r5 == null) goto L18;
        r5.close();
    L18:
        throw th;
    L15:
        th = th;
    L19:
        if (r5 == null) goto L21;
        r5.close();
    L21:
        return false;
    }

    private boolean isPngFormat(byte[] r5) throws IOException {
        int r3 = 0;
    L3:
        byte[] r4 = PNG_SIGNATURE;
        if (r3 >= r4.length) goto L9;
        if (r5[r3] != r4[r3]) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return false;
    L9:
        return true;
    }

    private boolean isRafFormat(byte[] r6) throws IOException {
        byte[] r3 = RAF_SIGNATURE.getBytes(Charset.defaultCharset());
        int r4 = 0;
    L4:
        if (r4 >= r3.length) goto L9;
        if (r6[r4] != r3[r4]) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    private boolean isRw2Format(byte[] r4) throws IOException {
        boolean r3 = false;
        ByteOrderedDataInputStream r5 = null;
        ByteOrderedDataInputStream r6 = new ByteOrderedDataInputStream(r4);     // Catch: Throwable -> L13 Exception -> L20
        ByteOrder r7 = readByteOrder(r6);     // Catch: Throwable -> L10 Exception -> L12
        this.mExifByteOrder = r7;     // Catch: Throwable -> L10 Exception -> L12
        r6.setByteOrder(r7);     // Catch: Throwable -> L10 Exception -> L12
    L6:
        if (r6.readShort() != 85) goto L8;
        r3 = true;
    L8:
        r6.close();
        return r3;
    L12:
        r5 = r6;
    L10:
        th = th;
        r5 = r6;
    L14:
        if (r5 == null) goto L16;
        r5.close();
    L16:
        throw th;
    L13:
        th = th;
    L17:
        if (r5 == null) goto L19;
        r5.close();
    L19:
        return false;
    }

    private static boolean isSeekableFD(FileDescriptor r3) {
        ExifInterfaceUtils.Api21Impl.lseek(r3, 0, OsConstants.SEEK_CUR);     // Catch: Exception -> L5
        return true;
    L6:
        if (DEBUG == false) goto L12;
        Log.d(TAG, "The file descriptor for the given input is not seekable");
        return false;
    L12:
        return false;
    }

    private boolean isSupportedDataType(HashMap r6) throws IOException {
        ExifAttribute r3 = (ExifAttribute) r6.get(TAG_BITS_PER_SAMPLE);
        if (r3 == null) goto L21;
        int[] r4 = (int[]) r3.getValue(this.mExifByteOrder);
        int[] r5 = BITS_PER_SAMPLE_RGB;
        if (Arrays.equals(r5, r4) == false) goto L8;
        return true;
    L8:
        if (this.mMimeType != 3) goto L21;
        ExifAttribute r7 = (ExifAttribute) r6.get(TAG_PHOTOMETRIC_INTERPRETATION);
        if (r7 == null) goto L21;
        int r8 = r7.getIntValue(this.mExifByteOrder);
        if (r8 != 1) goto L16;
        if (Arrays.equals(r4, BITS_PER_SAMPLE_GREYSCALE_2) == false) goto L16;
    L19:
        return true;
    L16:
        if (r8 != 6) goto L21;
        if (Arrays.equals(r4, r5) == true) goto L19;
    L21:
        if (DEBUG == false) goto L25;
        Log.d(TAG, "Unsupported data type value");
        return false;
    L25:
        return false;
    }

    private static boolean isSupportedFormatForSavingAttributes(int r3) {
        if (r3 != 4) goto L5;
        return true;
    L5:
        if (r3 != 13) goto L7;
        return true;
    L7:
        if (r3 == 14) goto L14;
        return false;
    L14:
        return true;
    }

    public static boolean isSupportedMimeType(@NonNull String r4) {
        if (r4 == null) goto L70;
        String r5 = r4.toLowerCase(Locale.ROOT);
        r5.getClass();
        byte r3 = -1;
        switch(r5.hashCode()) {
            case -1875291391: goto L63;
            case -1635437028: goto L59;
            case -1594371159: goto L55;
            case -1487464693: goto L51;
            case -1487464690: goto L47;
            case -1487394660: goto L43;
            case -1487018032: goto L39;
            case -1423313290: goto L35;
            case -985160897: goto L31;
            case -879258763: goto L27;
            case -332763809: goto L23;
            case 1378106698: goto L19;
            case 2099152104: goto L15;
            case 2099152524: goto L11;
            case 2111234748: goto L7;
            default: goto L66;
        };
    L66:
        switch(r3) {
            case 0: goto L68;
            case 1: goto L68;
            case 2: goto L68;
            case 3: goto L68;
            case 4: goto L68;
            case 5: goto L68;
            case 6: goto L68;
            case 7: goto L68;
            case 8: goto L68;
            case 9: goto L68;
            case 10: goto L68;
            case 11: goto L68;
            case 12: goto L68;
            case 13: goto L68;
            case 14: goto L68;
            default: goto L67;
        };
    L67:
        return false;
    L68:
        return true;
    L7:
        if (r5.equals("image/x-canon-cr2") == false) goto L66;
        r3 = 14;
        goto L66
    L11:
        if (r5.equals("image/x-nikon-nrw") == false) goto L66;
        r3 = 13;
        goto L66
    L15:
        if (r5.equals("image/x-nikon-nef") == false) goto L66;
        r3 = 12;
        goto L66
    L19:
        if (r5.equals("image/x-olympus-orf") == false) goto L66;
        r3 = 11;
        goto L66
    L23:
        if (r5.equals("image/x-pentax-pef") == false) goto L66;
        r3 = 10;
        goto L66
    L27:
        if (r5.equals("image/png") == false) goto L66;
        r3 = 9;
        goto L66
    L31:
        if (r5.equals("image/x-panasonic-rw2") == false) goto L66;
        r3 = 8;
        goto L66
    L35:
        if (r5.equals("image/x-adobe-dng") == false) goto L66;
        r3 = 7;
        goto L66
    L39:
        if (r5.equals(MimeTypes.IMAGE_WEBP) == false) goto L66;
        r3 = 6;
        goto L66
    L43:
        if (r5.equals("image/jpeg") == false) goto L66;
        r3 = 5;
        goto L66
    L47:
        if (r5.equals(MimeTypes.IMAGE_HEIF) == false) goto L66;
        r3 = 4;
        goto L66
    L51:
        if (r5.equals(MimeTypes.IMAGE_HEIC) == false) goto L66;
        r3 = 3;
        goto L66
    L55:
        if (r5.equals("image/x-sony-arw") == false) goto L66;
        r3 = 2;
        goto L66
    L59:
        if (r5.equals("image/x-samsung-srw") == false) goto L66;
        r3 = 1;
        goto L66
    L63:
        if (r5.equals("image/x-fuji-raf") == false) goto L66;
        r3 = 0;
        goto L66
    L70:
        throw new NullPointerException("mimeType shouldn't be null");
    }

    private boolean isThumbnail(HashMap r3) throws IOException {
        ExifAttribute r4 = (ExifAttribute) r3.get(TAG_IMAGE_LENGTH);
        ExifAttribute r5 = (ExifAttribute) r3.get(TAG_IMAGE_WIDTH);
        if (r4 == null) goto L10;
        if (r5 == null) goto L12;
        int r6 = r4.getIntValue(this.mExifByteOrder);
        int r7 = r5.getIntValue(this.mExifByteOrder);
        if (r6 > 512) goto L13;
        if (r7 > 512) goto L14;
        return true;
    L14:
        return false;
    L13:
        return false;
    L12:
        return false;
    L10:
        return false;
    }

    private boolean isWebpFormat(byte[] r5) throws IOException {
        int r3 = 0;
    L3:
        byte[] r4 = WEBP_SIGNATURE_1;
        if (r3 >= r4.length) goto L9;
        if (r5[r3] != r4[r3]) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return false;
    L9:
        int r6 = 0;
    L10:
        byte[] r7 = WEBP_SIGNATURE_2;
        if (r6 >= r7.length) goto L16;
        if (r5[(WEBP_SIGNATURE_1.length + r6) + 4] != r7[r6]) goto L14;
        r6 = r6 + 1;
        goto L10
    L14:
        return false;
    L16:
        return true;
    }

    private void loadAttributes(@NonNull InputStream r5) {
        if (r5 == null) goto L60;
        int r3 = 0;
    L61:
    L7:
        th = move-exception;
        addDefaultValuesForCompatibility();
        if (DEBUG == false) goto L58;
        printAttributes();
    L58:
        throw th;
    L11:
        e = e;
    L48:
        boolean r4 = DEBUG;     // Catch: Throwable -> L7
        if (r4 == false) goto L51;
        Log.w(TAG, "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);     // Catch: Throwable -> L7
    L51:
        addDefaultValuesForCompatibility();
        if (r4 == false) goto L64;
        printAttributes();
        return;
    L64:
        return;
    L9:
        e = e;
        goto L48
    L5:
        if (r3 >= EXIF_TAGS.length) goto L14;
        this.mAttributes[r3] = new HashMap();     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        r3 = r3 + 1;     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        goto L61
    L14:
        if (this.mIsExifDataOnly == true) goto L17;
        BufferedInputStream r6 = new BufferedInputStream(r5, 5000);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        this.mMimeType = getMimeType(r6);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        r5 = r6;
    L17:
        if (shouldSupportSeek(this.mMimeType) == false) goto L32;
        SeekableByteOrderedDataInputStream r7 = new SeekableByteOrderedDataInputStream(r5);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        if (this.mIsExifDataOnly == false) goto L21;
        getStandaloneAttributes(r7);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
    L31:
        r7.seek(this.mOffsetToExifData);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        setThumbnailData(r7);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
    L44:
        addDefaultValuesForCompatibility();
        if (DEBUG == false) goto L63;
        printAttributes();
        return;
    L63:
        return;
    L21:
        int r8 = this.mMimeType;     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        if (r8 != 12) goto L25;
        getHeifAttributes(r7);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        goto L31
    L25:
        if (r8 != 7) goto L28;
        getOrfAttributes(r7);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        goto L31
    L28:
        if (r8 != 10) goto L30;
        getRw2Attributes(r7);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        goto L31
    L30:
        getRawAttributes(r7);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        goto L31
    L32:
        ByteOrderedDataInputStream r9 = new ByteOrderedDataInputStream(r5);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        int r10 = this.mMimeType;     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        if (r10 != 4) goto L36;
        getJpegAttributes(r9, 0, 0);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        goto L44
    L36:
        if (r10 != 13) goto L39;
        getPngAttributes(r9);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        goto L44
    L39:
        if (r10 != 9) goto L42;
        getRafAttributes(r9);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        goto L44
    L42:
        if (r10 != 14) goto L44;
        getWebpAttributes(r9);     // Catch: Throwable -> L7 UnsupportedOperationException -> L9 IOException -> L11
        goto L44
    L60:
        throw new NullPointerException("inputstream shouldn't be null");
    }

    private static Long parseDateTime(@Nullable String r10, @Nullable String r11, @Nullable String r12) {
        if (r10 != null) goto L5;
    L33:
        return null;
    L5:
        if (NON_ZERO_TIME_PATTERN.matcher(r10).matches() == false) goto L33;
        ParsePosition r3 = new ParsePosition(0);
        Date r4 = sFormatterPrimary.parse(r10, r3);     // Catch: IllegalArgumentException -> L34
        if (r4 != null) goto L13;
        r4 = sFormatterSecondary.parse(r10, r3);     // Catch: IllegalArgumentException -> L34
        if (r4 != null) goto L13;
        return null;
    L13:
        long r5 = r4.getTime();     // Catch: IllegalArgumentException -> L34
        if (r12 == null) goto L29;
        int r13 = 1;
        String r6 = r12.substring(0, 1);     // Catch: IllegalArgumentException -> L34
        int r7 = Integer.parseInt(r12.substring(1, 3));     // Catch: IllegalArgumentException -> L34
        int r8 = Integer.parseInt(r12.substring(4, 6));     // Catch: IllegalArgumentException -> L34
        if ("+".equals(r6) == true) goto L21;
        if ("-".equals(r6) == false) goto L29;
    L21:
        if (":".equals(r12.substring(3, 4)) == false) goto L29;
        if (r7 > 14) goto L29;
        int r9 = ((r7 * 60) + r8) * ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS;     // Catch: IllegalArgumentException -> L34
        if ("-".equals(r6) == true) goto L28;
        r13 = -1;
    L28:
        r5 = r5 + ((long) (r9 * r13));     // Catch: IllegalArgumentException -> L34
    L29:
        if (r11 == null) goto L31;
        r5 = r5 + ExifInterfaceUtils.parseSubSeconds(r11);     // Catch: IllegalArgumentException -> L34
    L31:
        return Long.valueOf(r5);
    }

    private void parseTiffHeaders(ByteOrderedDataInputStream r4) throws IOException {
        ByteOrder r3 = readByteOrder(r4);
        this.mExifByteOrder = r3;
        r4.setByteOrder(r3);
        int r5 = r4.readUnsignedShort();
        int r6 = this.mMimeType;
        if (r6 != 7) goto L5;
    L11:
        int r7 = r4.readInt();
        if (r7 < 8) goto L18;
        int r8 = r7 - 8;
        if (r8 <= 0) goto L19;
        r4.skipFully(r8);
        return;
    L19:
        return;
    L18:
        throw new IOException("Invalid first Ifd offset: " + r7);
    L5:
        if (r6 == 10) goto L11;
        if (r5 == 42) goto L11;
        throw new IOException("Invalid start code: " + Integer.toHexString(r5));
    }

    private void printAttributes() {
        int r3 = 0;
    L4:
        if (r3 >= this.mAttributes.length) goto L10;
        Log.d(TAG, "The size of tag group[" + r3 + "]: " + this.mAttributes[r3].size());
        Iterator<Map.Entry<String, ExifAttribute>> r4 = this.mAttributes[r3].entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        Map.Entry<String, ExifAttribute> r5 = r4.next();
        ExifAttribute r6 = r5.getValue();
        Log.d(TAG, "tagName: " + r5.getKey() + ", tagType: " + r6.toString() + ", tagValue: '" + r6.getStringValue(this.mExifByteOrder) + "'");
        goto L7
    L9:
        r3 = r3 + 1;
        goto L4
    }

    private ByteOrder readByteOrder(ByteOrderedDataInputStream r4) throws IOException {
        short r5 = r4.readShort();
        if (r5 == 18761) goto L14;
        if (r5 != 19789) goto L12;
        if (DEBUG == false) goto L10;
        Log.d(TAG, "readExifSegment: Byte Align MM");
    L10:
        return ByteOrder.BIG_ENDIAN;
    L12:
        throw new IOException("Invalid byte order: " + Integer.toHexString(r5));
    L14:
        if (DEBUG == false) goto L17;
        Log.d(TAG, "readExifSegment: Byte Align II");
    L17:
        return ByteOrder.LITTLE_ENDIAN;
    }

    private void readExifSegment(byte[] r3, int r4) throws IOException {
        SeekableByteOrderedDataInputStream r5 = new SeekableByteOrderedDataInputStream(r3);
        parseTiffHeaders(r5);
        readImageFileDirectory(r5, r4);
    }

    private void readImageFileDirectory(SeekableByteOrderedDataInputStream r26, int r27) throws IOException {
        this.mAttributesOffsets.add(Integer.valueOf(r26.mPosition));
        short r3 = r26.readShort();
        if (DEBUG == false) goto L5;
        Log.d(TAG, "numberOfDirectoryEntry: " + r3);
    L5:
        if (r3 <= 0) goto L145;
        short r6 = 0;
    L8:
        if (r6 >= r3) goto L116;
        int r10 = r26.readUnsignedShort();
        int r11 = r26.readUnsignedShort();
        int r14 = r26.readInt();
        long r12 = ((long) r26.position()) + 4;
        ExifTag r4 = sExifTagMapsForReading[r27].get(Integer.valueOf(r10));
        boolean r7 = DEBUG;
        if (r7 == false) goto L17;
        Integer r8 = Integer.valueOf(r27);
        Integer r15 = Integer.valueOf(r10);
        int r16 = 4;
        if (r4 == null) goto L15;
        String r9 = r4.name;
    L16:
        Log.d(TAG, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", new Object[]{r8, r15, r9, Integer.valueOf(r11), Integer.valueOf(r14)}));
    L19:
        if (r4 != null) goto L23;
        if (r7 == false) goto L22;
        Log.d(TAG, "Skip the tag entry since tag number is not defined: " + r10);
    L22:
        ExifTag r24 = r4;
    L44:
        long r13 = 0;
    L41:
        boolean r5 = false;
    L45:
        if (r5 == true) goto L48;
        r26.seek(r12);
    L115:
        r6 = (short) (r6 + 1);
        r3 = r3;
        goto L8
    L48:
        if (r13 <= 4) goto L65;
        int r17 = r26.readInt();
        if (r7 == false) goto L53;
        Log.d(TAG, "seek to data offset: " + r17);
    L53:
        if (this.mMimeType != 7) goto L63;
        boolean r18 = r7;
        ExifTag r19 = r24;
        if (TAG_MAKER_NOTE.equals(r19.name) == false) goto L59;
        this.mOrfMakerNoteOffset = r17;
    L64:
        r26.seek(r17);
    L66:
        Integer r20 = sExifPointerTagMap.get(Integer.valueOf(r10));
        if (r18 == false) goto L70;
        Log.d(TAG, "nextIfdType: " + r20 + " byteCount: " + r13);
    L70:
        if (r20 == null) goto L98;
        if (r11 != 3) goto L73;
        int r21 = r26.readUnsignedShort();
    L81:
        long r22 = r21;
    L85:
        if (r18 == false) goto L88;
        Log.d(TAG, String.format("Offset: %d, tagName: %s", new Object[]{Long.valueOf(r22), r19.name}));
    L88:
        if (r22 > 0) goto L90;
        if (r18 == false) goto L97;
        Log.d(TAG, "Skip jump into the IFD since its offset is invalid: " + r22);
    L97:
        r26.seek(r12);
        goto L115
    L90:
        if (this.mAttributesOffsets.contains(Integer.valueOf((int) r22)) == true) goto L93;
        r26.seek(r22);
        readImageFileDirectory(r26, r20.intValue());
        goto L97
    L93:
        if (r18 == false) goto L97;
        Log.d(TAG, "Skip jump into the IFD since it has already been read: IfdType " + r20 + " (at " + r22 + ")");
        goto L97
    L73:
        if (r11 == r16) goto L83;
        if (r11 != 8) goto L76;
        r21 = r26.readShort();
        goto L81
    L76:
        if (r11 != 9) goto L78;
    L80:
        r21 = r26.readInt();
        goto L81
    L78:
        if (r11 == 13) goto L80;
        r22 = -1;
        goto L85
    L83:
        r22 = r26.readUnsignedInt();
        goto L85
    L98:
        int r23 = r26.position() + this.mOffsetToExifData;
        byte[] r25 = new byte[(int) r13];
        r26.readFully(r25);
        long r28 = r23;
        ExifTag r29 = r19;
        long r30 = r12;
        ExifAttribute r110 = new ExifAttribute(r11, r14, r28, r25);
        this.mAttributes[r27].put(r29.name, r110);
        if (TAG_DNG_VERSION.equals(r29.name) == false) goto L102;
        this.mMimeType = 3;
    L102:
        if (TAG_MAKE.equals(r29.name) == true) goto L106;
        if (TAG_MODEL.equals(r29.name) == true) goto L106;
    L108:
        if (TAG_COMPRESSION.equals(r29.name) == false) goto L113;
        if (r110.getIntValue(this.mExifByteOrder) != 65535) goto L113;
    L111:
        this.mMimeType = 8;
    L113:
        if (r26.position() == r30) goto L115;
        r26.seek(r30);
    L106:
        if (r110.getStringValue(this.mExifByteOrder).contains(PEF_SIGNATURE) == true) goto L111;
    L59:
        if (r27 != 6) goto L64;
        if (TAG_ORF_THUMBNAIL_IMAGE.equals(r19.name) == false) goto L64;
        this.mOrfThumbnailOffset = r17;
        this.mOrfThumbnailLength = r14;
        ExifAttribute r31 = ExifAttribute.createUShort(6, this.mExifByteOrder);
        ExifAttribute r32 = ExifAttribute.createULong(this.mOrfThumbnailOffset, this.mExifByteOrder);
        ExifAttribute r33 = ExifAttribute.createULong(this.mOrfThumbnailLength, this.mExifByteOrder);
        this.mAttributes[r16].put(TAG_COMPRESSION, r31);
        this.mAttributes[r16].put(TAG_JPEG_INTERCHANGE_FORMAT, r32);
        this.mAttributes[r16].put(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, r33);
        goto L64
    L63:
        r18 = r7;
        r19 = r24;
        goto L64
    L65:
        r18 = r7;
        r12 = r12;
        r19 = r24;
        goto L66
    L23:
        if (r11 <= 0) goto L26;
        int[] r34 = IFD_FORMAT_BYTES_PER_FORMAT;
        if (r11 >= r34.length) goto L26;
        if (r4.isFormatCompatible(r11) == true) goto L31;
        if (r7 == false) goto L22;
        Log.d(TAG, "Skip the tag entry since data format (" + IFD_FORMAT_NAMES[r11] + ") is unexpected for tag: " + r4.name);
        goto L22
    L31:
        if (r11 != 7) goto L33;
        r11 = r4.primaryFormat;
    L33:
        r24 = r4;
        r13 = ((long) r14) * ((long) r34[r11]);
        if (r13 >= 0) goto L36;
    L39:
        if (r7 == false) goto L41;
        Log.d(TAG, "Skip the tag entry since the number of components is invalid: " + r14);
        goto L41
    L36:
        if (r13 > 2147483647L) goto L39;
        r5 = true;
    L26:
        r24 = r4;
        if (r7 == false) goto L44;
        Log.d(TAG, "Skip the tag entry since data format is invalid: " + r11);
        goto L44
    L15:
        r9 = null;
        goto L16
    L17:
        r16 = 4;
        goto L19
    L116:
        int r35 = r26.readInt();
        boolean r36 = DEBUG;
        if (r36 == false) goto L119;
        Log.d(TAG, String.format("nextIfdOffset: %d", new Object[]{Integer.valueOf(r35)}));
    L119:
        long r37 = r35;
        if (r37 > 0) goto L122;
        if (r36 == false) goto L144;
        Log.d(TAG, "Stop reading file since a wrong offset may cause an infinite loop: " + r35);
        return;
    L144:
        return;
    L122:
        if (this.mAttributesOffsets.contains(Integer.valueOf(r35)) == true) goto L131;
        r26.seek(r37);
        if (this.mAttributes[4].isEmpty() == false) goto L128;
        readImageFileDirectory(r26, 4);
        return;
    L128:
        if (this.mAttributes[5].isEmpty() == false) goto L142;
        readImageFileDirectory(r26, 5);
        return;
    L142:
        return;
    L131:
        if (r36 == false) goto L143;
        Log.d(TAG, "Stop reading file since re-reading an IFD may cause an infinite loop: " + r35);
        return;
    L143:
        return;
    }

    private void removeAttribute(String r3) {
        int r4 = 0;
    L4:
        if (r4 >= EXIF_TAGS.length) goto L6;
        this.mAttributes[r4].remove(r3);
        r4 = r4 + 1;
        goto L4
    }

    private void replaceInvalidTags(int r3, String r4, String r5) {
        if (this.mAttributes[r3].isEmpty() == false) goto L5;
        return;
    L5:
        if (this.mAttributes[r3].get(r4) == null) goto L9;
        HashMap<String, ExifAttribute> r6 = this.mAttributes[r3];
        r6.put(r5, r6.get(r4));
        this.mAttributes[r3].remove(r4);
        return;
    }

    private void retrieveJpegImageSize(SeekableByteOrderedDataInputStream r5, int r6) throws IOException {
        ExifAttribute r3 = this.mAttributes[r6].get(TAG_IMAGE_LENGTH);
        ExifAttribute r4 = this.mAttributes[r6].get(TAG_IMAGE_WIDTH);
        if (r3 == null) goto L5;
        if (r4 == null) goto L5;
        return;
    L5:
        ExifAttribute r7 = this.mAttributes[r6].get(TAG_JPEG_INTERCHANGE_FORMAT);
        ExifAttribute r8 = this.mAttributes[r6].get(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
        if (r7 == null) goto L11;
        if (r8 == null) goto L12;
        int r9 = r7.getIntValue(this.mExifByteOrder);
        int r10 = r7.getIntValue(this.mExifByteOrder);
        r5.seek(r9);
        byte[] r11 = new byte[r10];
        r5.read(r11);
        getJpegAttributes(new ByteOrderedDataInputStream(r11), r9, r6);
        return;
    L12:
        return;
    }

    private void saveJpegAttributes(InputStream r13, OutputStream r14) throws IOException {
        if (DEBUG == false) goto L5;
        Log.d(TAG, "saveJpegAttributes starting with (inputStream: " + r13 + ", outputStream: " + r14 + ")");
    L5:
        ByteOrderedDataInputStream r3 = new ByteOrderedDataInputStream(r13);
        ByteOrderedDataOutputStream r15 = new ByteOrderedDataOutputStream(r14, ByteOrder.BIG_ENDIAN);
        if (r3.readByte() != (-1)) goto L62;
        r15.writeByte(-1);
        if (r3.readByte() != (-40)) goto L60;
        r15.writeByte(-40);
        if (getAttribute(TAG_XMP) != null) goto L12;
    L14:
        ExifAttribute r4 = null;
    L15:
        r15.writeByte(-1);
        r15.writeByte(-31);
        writeExifSegment(r15);
        if (r4 == null) goto L18;
        this.mAttributes[0].put(TAG_XMP, r4);
    L18:
        byte[] r5 = new byte[4096];
    L20:
        if (r3.readByte() != (-1)) goto L58;
        byte r6 = r3.readByte();
        if (r6 == (-39)) goto L55;
        if (r6 == (-38)) goto L55;
        if (r6 != (-31)) goto L27;
        int r8 = r3.readUnsignedShort();
        int r9 = r8 - 2;
        if (r9 < 0) goto L54;
        byte[] r10 = new byte[6];
        if (r9 < 6) goto L46;
        if (r3.read(r10) != 6) goto L45;
        if (Arrays.equals(r10, IDENTIFIER_EXIF_APP1) == false) goto L46;
        r3.skipFully(r8 - 8);
        goto L20
    L45:
        throw new IOException("Invalid exif");
    L46:
        r15.writeByte(-1);
        r15.writeByte(r6);
        r15.writeUnsignedShort(r8);
        if (r9 < 6) goto L49;
        r9 = r8 - 8;
        r15.write(r10);
    L49:
        if (r9 <= 0) goto L20;
        int r7 = r3.read(r5, 0, Math.min(r9, 4096));
        if (r7 < 0) goto L20;
        r15.write(r5, 0, r7);
        r9 = r9 - r7;
        goto L49
    L54:
        throw new IOException("Invalid length");
    L27:
        r15.writeByte(-1);
        r15.writeByte(r6);
        int r11 = r3.readUnsignedShort();
        r15.writeUnsignedShort(r11);
        int r12 = r11 - 2;
        if (r12 < 0) goto L34;
    L29:
        if (r12 <= 0) goto L20;
        int r16 = r3.read(r5, 0, Math.min(r12, 4096));
        if (r16 < 0) goto L20;
        r15.write(r5, 0, r16);
        r12 = r12 - r16;
        goto L29
    L34:
        throw new IOException("Invalid length");
    L55:
        r15.writeByte(-1);
        r15.writeByte(r6);
        ExifInterfaceUtils.copy(r3, r15);
        return;
    L58:
        throw new IOException("Invalid marker");
    L12:
        if (this.mXmpIsFromSeparateMarker == false) goto L14;
        r4 = this.mAttributes[0].remove(TAG_XMP);
        goto L15
    L60:
        throw new IOException("Invalid marker");
    L62:
        throw new IOException("Invalid marker");
    }

    private void savePngAttributes(InputStream r6, OutputStream r7) throws IOException {
        if (DEBUG == false) goto L5;
        Log.d(TAG, "savePngAttributes starting with (inputStream: " + r6 + ", outputStream: " + r7 + ")");
    L5:
        ByteOrderedDataInputStream r3 = new ByteOrderedDataInputStream(r6);
        ByteOrder r4 = ByteOrder.BIG_ENDIAN;
        ByteOrderedDataOutputStream r8 = new ByteOrderedDataOutputStream(r7, r4);
        byte[] r9 = PNG_SIGNATURE;
        ExifInterfaceUtils.copy(r3, r8, r9.length);
        int r5 = this.mOffsetToExifData;
        if (r5 != 0) goto L8;
        int r10 = r3.readInt();
        r8.writeInt(r10);
        ExifInterfaceUtils.copy(r3, r8, r10 + 8);
    L9:
        ByteArrayOutputStream r11 = null;
        ByteArrayOutputStream r12 = new ByteArrayOutputStream();     // Catch: Throwable -> L16
        ByteOrderedDataOutputStream r13 = new ByteOrderedDataOutputStream(r12, r4);     // Catch: Throwable -> L14
        writeExifSegment(r13);     // Catch: Throwable -> L14
        byte[] r14 = ((ByteArrayOutputStream) r13.mOutputStream).toByteArray();     // Catch: Throwable -> L14
        r8.write(r14);     // Catch: Throwable -> L14
        CRC32 r15 = new CRC32();     // Catch: Throwable -> L14
        r15.update(r14, 4, r14.length - 4);     // Catch: Throwable -> L14
        r8.writeInt((int) r15.getValue());     // Catch: Throwable -> L14
        ExifInterfaceUtils.closeQuietly(r12);
        ExifInterfaceUtils.copy(r3, r8);
        return;
    L14:
        th = th;
        r11 = r12;
    L17:
        ExifInterfaceUtils.closeQuietly(r11);
        throw th;
    L16:
        th = th;
        goto L17
    L8:
        ExifInterfaceUtils.copy(r3, r8, (r5 - r9.length) - 8);
        r3.skipFully(r3.readInt() + 8);
        goto L9
    }

    private void saveWebpAttributes(InputStream r20, OutputStream r21) throws IOException {
        if (DEBUG == false) goto L5;
        Log.d(TAG, "saveWebpAttributes starting with (inputStream: " + r20 + ", outputStream: " + r21 + ")");
    L5:
        ByteOrder r4 = ByteOrder.LITTLE_ENDIAN;
        ByteOrderedDataInputStream r3 = new ByteOrderedDataInputStream(r20, r4);
        ByteOrderedDataOutputStream r5 = new ByteOrderedDataOutputStream(r21, r4);
        byte[] r6 = WEBP_SIGNATURE_1;
        ExifInterfaceUtils.copy(r3, r5, r6.length);
        byte[] r7 = WEBP_SIGNATURE_2;
        r3.skipFully(r7.length + 4);
        ByteArrayOutputStream r8 = null;
        ByteArrayOutputStream r9 = new ByteArrayOutputStream();     // Catch: Throwable -> L80 Exception -> L82
        ByteOrderedDataOutputStream r10 = new ByteOrderedDataOutputStream(r9, r4);     // Catch: Throwable -> L13 Exception -> L15
        int r11 = this.mOffsetToExifData;     // Catch: Throwable -> L13 Exception -> L15
        if (r11 == 0) goto L17;
        ExifInterfaceUtils.copy(r3, r10, (r11 - ((r6.length + 4) + r7.length)) - 8);     // Catch: Throwable -> L13 Exception -> L15
        r3.skipFully(4);     // Catch: Throwable -> L13 Exception -> L15
        int r12 = r3.readInt();     // Catch: Throwable -> L13 Exception -> L15
        if ((r12 % 2) == 0) goto L12;
        r12 = r12 + 1;     // Catch: Throwable -> L13 Exception -> L15
    L12:
        r3.skipFully(r12);     // Catch: Throwable -> L13 Exception -> L15
        writeExifSegment(r10);     // Catch: Throwable -> L13 Exception -> L15
    L75:
        ExifInterfaceUtils.copy(r3, r10);     // Catch: Throwable -> L13 Exception -> L15
        int r13 = r9.size();     // Catch: Throwable -> L13 Exception -> L15
        byte[] r14 = WEBP_SIGNATURE_2;     // Catch: Throwable -> L13 Exception -> L15
        r5.writeInt(r13 + r14.length);     // Catch: Throwable -> L13 Exception -> L15
        r5.write(r14);     // Catch: Throwable -> L13 Exception -> L15
        r9.writeTo(r5);     // Catch: Throwable -> L13 Exception -> L15
        ExifInterfaceUtils.closeQuietly(r9);
        return;
    L17:
        byte[] r15 = new byte[4];     // Catch: Throwable -> L13 Exception -> L15
        if (r3.read(r15) != 4) goto L79;
        byte[] r16 = WEBP_CHUNK_TYPE_VP8X;     // Catch: Throwable -> L13 Exception -> L15
        boolean r17 = false;
        boolean r18 = true;
        if (Arrays.equals(r15, r16) == false) goto L36;
        int r19 = r3.readInt();     // Catch: Throwable -> L13 Exception -> L15
        if ((r19 % 2) != 1) goto L24;
        int r22 = r19 + 1;     // Catch: Throwable -> L13 Exception -> L15
    L25:
        byte[] r23 = new byte[r22];     // Catch: Throwable -> L13 Exception -> L15
        r3.read(r23);     // Catch: Throwable -> L13 Exception -> L15
        byte r110 = (byte) (8 | r23[0]);     // Catch: Throwable -> L13 Exception -> L15
        r23[0] = r110;     // Catch: Throwable -> L13 Exception -> L15
        if (((r110 >> 1) & 1) != 1) goto L28;
        r17 = true;
    L28:
        r10.write(r16);     // Catch: Throwable -> L13 Exception -> L15
        r10.writeInt(r19);     // Catch: Throwable -> L13 Exception -> L15
        r10.write(r23);     // Catch: Throwable -> L13 Exception -> L15
        if (r17 == false) goto L35;
        copyChunksUpToGivenChunkType(r3, r10, WEBP_CHUNK_TYPE_ANIM, null);     // Catch: Throwable -> L13 Exception -> L15
    L31:
        byte[] r24 = new byte[4];     // Catch: Throwable -> L13 Exception -> L15
        r20.read(r24);     // Catch: Throwable -> L13 Exception -> L15
        if (Arrays.equals(r24, WEBP_CHUNK_TYPE_ANMF) == false) goto L33;
        copyWebPChunk(r3, r10, r24);     // Catch: Throwable -> L13 Exception -> L15
        goto L31
    L33:
        writeExifSegment(r10);     // Catch: Throwable -> L13 Exception -> L15
        goto L75
    L35:
        copyChunksUpToGivenChunkType(r3, r10, WEBP_CHUNK_TYPE_VP8, WEBP_CHUNK_TYPE_VP8L);     // Catch: Throwable -> L13 Exception -> L15
        writeExifSegment(r10);     // Catch: Throwable -> L13 Exception -> L15
        goto L75
    L24:
        r22 = r19;
        goto L25
    L36:
        byte[] r25 = WEBP_CHUNK_TYPE_VP8;     // Catch: Throwable -> L13 Exception -> L15
        if (Arrays.equals(r15, r25) == false) goto L39;
    L40:
        int r26 = r3.readInt();     // Catch: Throwable -> L13 Exception -> L15
        if ((r26 % 2) != 1) goto L43;
        int r27 = r26 + 1;     // Catch: Throwable -> L13 Exception -> L15
    L44:
        byte[] r111 = new byte[3];     // Catch: Throwable -> L13 Exception -> L15
        if (Arrays.equals(r15, r25) == false) goto L53;
        r3.read(r111);     // Catch: Throwable -> L13 Exception -> L15
        byte[] r112 = new byte[3];     // Catch: Throwable -> L13 Exception -> L15
        char r113 = '\b';
        if (r3.read(r112) != 3) goto L52;
        if (Arrays.equals(WEBP_VP8_SIGNATURE, r112) == false) goto L52;
        int r114 = r3.readInt();     // Catch: Throwable -> L13 Exception -> L15
        r27 = r27 - 10;     // Catch: Throwable -> L13 Exception -> L15
        int r115 = (r114 << 2) >> 18;     // Catch: Throwable -> L13 Exception -> L15
        int r116 = (r114 << 18) >> 18;     // Catch: Throwable -> L13 Exception -> L15
        r18 = false;
    L65:
        r10.write(r16);     // Catch: Throwable -> L13 Exception -> L15
        r10.writeInt(10);     // Catch: Throwable -> L13 Exception -> L15
        byte[] r28 = new byte[10];     // Catch: Throwable -> L13 Exception -> L15
        if (r18 == false) goto L68;
        r28[0] = (byte) (r28[0] | 16);     // Catch: Throwable -> L13 Exception -> L15
    L68:
        r28[0] = (byte) (r28[0] | 8);     // Catch: Throwable -> L13 Exception -> L15
        int r117 = r116 - 1;     // Catch: Throwable -> L13 Exception -> L15
        int r118 = r115 - 1;     // Catch: Throwable -> L13 Exception -> L15
        r28[4] = (byte) r117;     // Catch: Throwable -> L13 Exception -> L15
        r28[5] = (byte) (r117 >> 8);     // Catch: Throwable -> L13 Exception -> L15
        r28[6] = (byte) (r117 >> 16);     // Catch: Throwable -> L13 Exception -> L15
        r28[7] = (byte) r118;     // Catch: Throwable -> L13 Exception -> L15
        r28[r113] = (byte) (r118 >> 8);     // Catch: Throwable -> L13 Exception -> L15
        r28[9] = (byte) (r118 >> 16);     // Catch: Throwable -> L13 Exception -> L15
        r10.write(r28);     // Catch: Throwable -> L13 Exception -> L15
        r10.write(r15);     // Catch: Throwable -> L13 Exception -> L15
        r10.writeInt(r26);     // Catch: Throwable -> L13 Exception -> L15
        if (Arrays.equals(r15, r25) == false) goto L72;
        r10.write(r111);     // Catch: Throwable -> L13 Exception -> L15
        r10.write(WEBP_VP8_SIGNATURE);     // Catch: Throwable -> L13 Exception -> L15
        r10.writeInt(r114);     // Catch: Throwable -> L13 Exception -> L15
    L74:
        ExifInterfaceUtils.copy(r3, r10, r27);     // Catch: Throwable -> L13 Exception -> L15
        writeExifSegment(r10);     // Catch: Throwable -> L13 Exception -> L15
        goto L75
    L72:
        if (Arrays.equals(r15, WEBP_CHUNK_TYPE_VP8L) == false) goto L74;
        r10.write(47);     // Catch: Throwable -> L13 Exception -> L15
        r10.writeInt(r114);     // Catch: Throwable -> L13 Exception -> L15
    L52:
        throw new IOException("Encountered error while checking VP8 signature");     // Catch: Throwable -> L13 Exception -> L15
    L53:
        r113 = '\b';
        if (Arrays.equals(r15, WEBP_CHUNK_TYPE_VP8L) == true) goto L56;
        r114 = 0;
        r18 = false;
        r116 = 0;
        r115 = 0;
        goto L65
    L56:
        if (r3.readByte() != 47) goto L63;
        r114 = r3.readInt();     // Catch: Throwable -> L13 Exception -> L15
        r116 = (r114 & 16383) + 1;     // Catch: Throwable -> L13 Exception -> L15
        r115 = ((r114 & 268419072) >>> 14) + 1;     // Catch: Throwable -> L13 Exception -> L15
        if ((r114 & 268435456) != 0) goto L61;
        r18 = false;
    L61:
        r27 = r27 - 5;     // Catch: Throwable -> L13 Exception -> L15
        goto L65
    L63:
        throw new IOException("Encountered error while checking VP8L signature");     // Catch: Throwable -> L13 Exception -> L15
    L43:
        r27 = r26;
        goto L44
    L39:
        if (Arrays.equals(r15, WEBP_CHUNK_TYPE_VP8L) == false) goto L75;
    L79:
        throw new IOException("Encountered invalid length while parsing WebP chunk type");     // Catch: Throwable -> L13 Exception -> L15
    L15:
        e = e;
        r8 = r9;
    L84:
        throw new IOException("Failed to save WebP file", e);     // Catch: Throwable -> L80
    L13:
        th = th;
        r8 = r9;
    L85:
        ExifInterfaceUtils.closeQuietly(r8);
        throw th;
    L82:
        e = e;
    L80:
        th = th;
        goto L85
    }

    private void setThumbnailData(ByteOrderedDataInputStream r5) throws IOException {
        HashMap<String, ExifAttribute> r3 = this.mAttributes[4];
        ExifAttribute r4 = r3.get(TAG_COMPRESSION);
        if (r4 == null) goto L16;
        int r6 = r4.getIntValue(this.mExifByteOrder);
        this.mThumbnailCompression = r6;
        if (r6 == 1) goto L13;
        if (r6 != 6) goto L8;
        handleThumbnailFromJfif(r5, r3);
        return;
    L8:
        if (r6 == 7) goto L13;
        return;
    L13:
        if (isSupportedDataType(r3) == false) goto L18;
        handleThumbnailFromStrips(r5, r3);
        return;
    L18:
        return;
    L16:
        this.mThumbnailCompression = 6;
        handleThumbnailFromJfif(r5, r3);
    }

    private static boolean shouldSupportSeek(int r3) {
        if (r3 != 4) goto L5;
        return false;
    L5:
        if (r3 != 9) goto L7;
        return false;
    L7:
        if (r3 != 13) goto L9;
        return false;
    L9:
        if (r3 == 14) goto L17;
        return true;
    L17:
        return false;
    }

    private void swapBasedOnImageSize(int r7, int r8) throws IOException {
        if (this.mAttributes[r7].isEmpty() == true) goto L28;
        if (this.mAttributes[r8].isEmpty() == true) goto L28;
        ExifAttribute r3 = this.mAttributes[r7].get(TAG_IMAGE_LENGTH);
        ExifAttribute r4 = this.mAttributes[r7].get(TAG_IMAGE_WIDTH);
        ExifAttribute r5 = this.mAttributes[r8].get(TAG_IMAGE_LENGTH);
        ExifAttribute r6 = this.mAttributes[r8].get(TAG_IMAGE_WIDTH);
        if (r3 == null) goto L24;
        if (r4 == null) goto L24;
        if (r5 == null) goto L20;
        if (r6 == null) goto L20;
        int r9 = r3.getIntValue(this.mExifByteOrder);
        int r10 = r4.getIntValue(this.mExifByteOrder);
        int r11 = r5.getIntValue(this.mExifByteOrder);
        int r12 = r6.getIntValue(this.mExifByteOrder);
        if (r9 >= r11) goto L31;
        if (r10 >= r12) goto L32;
        HashMap<String, ExifAttribute>[] r13 = this.mAttributes;
        HashMap<String, ExifAttribute> r14 = r13[r7];
        r13[r7] = r13[r8];
        r13[r8] = r14;
        return;
    L32:
        return;
    L31:
        return;
    L20:
        if (DEBUG == false) goto L33;
        Log.d(TAG, "Second image does not contain valid size information");
        return;
    L33:
        return;
    L24:
        if (DEBUG == false) goto L34;
        Log.d(TAG, "First image does not contain valid size information");
        return;
    L34:
        return;
    L28:
        if (DEBUG == false) goto L35;
        Log.d(TAG, "Cannot perform swap since only one image data exists");
        return;
    }

    private void updateImageSizeValues(SeekableByteOrderedDataInputStream r10, int r11) throws IOException {
        ExifAttribute r3 = this.mAttributes[r11].get(TAG_DEFAULT_CROP_SIZE);
        ExifAttribute r4 = this.mAttributes[r11].get(TAG_RW2_SENSOR_TOP_BORDER);
        ExifAttribute r5 = this.mAttributes[r11].get(TAG_RW2_SENSOR_LEFT_BORDER);
        ExifAttribute r6 = this.mAttributes[r11].get(TAG_RW2_SENSOR_BOTTOM_BORDER);
        ExifAttribute r7 = this.mAttributes[r11].get(TAG_RW2_SENSOR_RIGHT_BORDER);
        if (r3 != null) goto L5;
        if (r4 == null) goto L33;
        if (r5 == null) goto L33;
        if (r6 == null) goto L33;
        if (r7 == null) goto L33;
        int r12 = r4.getIntValue(this.mExifByteOrder);
        int r8 = r6.getIntValue(this.mExifByteOrder);
        int r9 = r7.getIntValue(this.mExifByteOrder);
        int r13 = r5.getIntValue(this.mExifByteOrder);
        if (r8 <= r12) goto L35;
        if (r9 <= r13) goto L36;
        ExifAttribute r14 = ExifAttribute.createUShort(r8 - r12, this.mExifByteOrder);
        ExifAttribute r15 = ExifAttribute.createUShort(r9 - r13, this.mExifByteOrder);
        this.mAttributes[r11].put(TAG_IMAGE_LENGTH, r14);
        this.mAttributes[r11].put(TAG_IMAGE_WIDTH, r15);
        return;
    L36:
        return;
    L35:
        return;
    L33:
        retrieveJpegImageSize(r10, r11);
        return;
    L5:
        if (r3.format != 5) goto L14;
        Rational[] r16 = (Rational[]) r3.getValue(this.mExifByteOrder);
        if (r16 != null) goto L9;
    L12:
        Log.w(TAG, "Invalid crop size values. cropSize=" + Arrays.toString(r16));
        return;
    L9:
        if (r16.length != 2) goto L12;
        ExifAttribute r17 = ExifAttribute.createURational(r16[0], this.mExifByteOrder);
        ExifAttribute r18 = ExifAttribute.createURational(r16[1], this.mExifByteOrder);
    L20:
        this.mAttributes[r11].put(TAG_IMAGE_WIDTH, r17);
        this.mAttributes[r11].put(TAG_IMAGE_LENGTH, r18);
        return;
    L14:
        int[] r19 = (int[]) r3.getValue(this.mExifByteOrder);
        if (r19 != null) goto L17;
    L22:
        Log.w(TAG, "Invalid crop size values. cropSize=" + Arrays.toString(r19));
        return;
    L17:
        if (r19.length != 2) goto L22;
        r17 = ExifAttribute.createUShort(r19[0], this.mExifByteOrder);
        r18 = ExifAttribute.createUShort(r19[1], this.mExifByteOrder);
        goto L20
    }

    private void validateImages() throws IOException {
        swapBasedOnImageSize(0, 5);
        swapBasedOnImageSize(0, 4);
        swapBasedOnImageSize(5, 4);
        ExifAttribute r3 = this.mAttributes[1].get(TAG_PIXEL_X_DIMENSION);
        ExifAttribute r4 = this.mAttributes[1].get(TAG_PIXEL_Y_DIMENSION);
        if (r3 == null) goto L7;
        if (r4 == null) goto L7;
        this.mAttributes[0].put(TAG_IMAGE_WIDTH, r3);
        this.mAttributes[0].put(TAG_IMAGE_LENGTH, r4);
    L7:
        if (this.mAttributes[4].isEmpty() == false) goto L12;
        if (isThumbnail(this.mAttributes[5]) == false) goto L12;
        HashMap<String, ExifAttribute>[] r5 = this.mAttributes;
        r5[4] = r5[5];
        r5[5] = new HashMap();
    L12:
        if (isThumbnail(this.mAttributes[4]) == true) goto L14;
        Log.d(TAG, "No image meets the size requirements of a thumbnail image.");
    L14:
        replaceInvalidTags(0, TAG_THUMBNAIL_ORIENTATION, TAG_ORIENTATION);
        replaceInvalidTags(0, TAG_THUMBNAIL_IMAGE_LENGTH, TAG_IMAGE_LENGTH);
        replaceInvalidTags(0, TAG_THUMBNAIL_IMAGE_WIDTH, TAG_IMAGE_WIDTH);
        replaceInvalidTags(5, TAG_THUMBNAIL_ORIENTATION, TAG_ORIENTATION);
        replaceInvalidTags(5, TAG_THUMBNAIL_IMAGE_LENGTH, TAG_IMAGE_LENGTH);
        replaceInvalidTags(5, TAG_THUMBNAIL_IMAGE_WIDTH, TAG_IMAGE_WIDTH);
        replaceInvalidTags(4, TAG_ORIENTATION, TAG_THUMBNAIL_ORIENTATION);
        replaceInvalidTags(4, TAG_IMAGE_LENGTH, TAG_THUMBNAIL_IMAGE_LENGTH);
        replaceInvalidTags(4, TAG_IMAGE_WIDTH, TAG_THUMBNAIL_IMAGE_WIDTH);
    }

    private int writeExifSegment(ByteOrderedDataOutputStream r19) throws IOException {
        ExifTag[][] r3 = EXIF_TAGS;
        int[] r4 = new int[r3.length];
        int[] r5 = new int[r3.length];
        ExifTag[] r6 = EXIF_POINTER_TAGS;
        int r7 = r6.length;
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L6;
        removeAttribute(r6[r8].name);
        r8 = r8 + 1;
        goto L3
    L6:
        if (this.mHasThumbnail == true) goto L8;
    L11:
        int r9 = 0;
    L13:
        if (r9 >= EXIF_TAGS.length) goto L21;
        Object[] r10 = this.mAttributes[r9].entrySet().toArray();
        int r11 = r10.length;
        int r12 = 0;
    L15:
        if (r12 >= r11) goto L20;
        Map.Entry r13 = (Map.Entry) r10[r12];
        if (r13.getValue() != null) goto L19;
        this.mAttributes[r9].remove(r13.getKey());
    L19:
        r12 = r12 + 1;
        goto L15
    L20:
        r9 = r9 + 1;
        goto L13
    L21:
        long r14 = 0;
        if (this.mAttributes[1].isEmpty() == true) goto L25;
        this.mAttributes[0].put(EXIF_POINTER_TAGS[1].name, ExifAttribute.createULong(0, this.mExifByteOrder));
    L25:
        if (this.mAttributes[2].isEmpty() == true) goto L28;
        this.mAttributes[0].put(EXIF_POINTER_TAGS[2].name, ExifAttribute.createULong(0, this.mExifByteOrder));
    L28:
        if (this.mAttributes[3].isEmpty() == true) goto L32;
        this.mAttributes[1].put(EXIF_POINTER_TAGS[3].name, ExifAttribute.createULong(0, this.mExifByteOrder));
    L32:
        if (this.mHasThumbnail == false) goto L38;
        if (this.mHasThumbnailStrips == false) goto L37;
        this.mAttributes[4].put(TAG_STRIP_OFFSETS, ExifAttribute.createUShort(0, this.mExifByteOrder));
        this.mAttributes[4].put(TAG_STRIP_BYTE_COUNTS, ExifAttribute.createUShort(this.mThumbnailLength, this.mExifByteOrder));
        goto L38
    L37:
        this.mAttributes[4].put(TAG_JPEG_INTERCHANGE_FORMAT, ExifAttribute.createULong(0, this.mExifByteOrder));
        this.mAttributes[4].put(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, ExifAttribute.createULong(this.mThumbnailLength, this.mExifByteOrder));
    L38:
        int r15 = 0;
    L40:
        if (r15 >= EXIF_TAGS.length) goto L48;
        Iterator<Map.Entry<String, ExifAttribute>> r16 = this.mAttributes[r15].entrySet().iterator();
        int r17 = 0;
    L43:
        if (r16.hasNext() == false) goto L47;
        int r18 = r16.next().getValue().size();
        if (r18 <= 4) goto L43;
        r17 = r17 + r18;
        goto L43
    L47:
        r5[r15] = r5[r15] + r17;
        r15 = r15 + 1;
        goto L40
    L48:
        int r20 = 8;
        int r21 = 0;
    L50:
        if (r21 >= EXIF_TAGS.length) goto L56;
        if (this.mAttributes[r21].isEmpty() == true) goto L54;
        r4[r21] = r20;
        r20 = r20 + (((this.mAttributes[r21].size() * 12) + 6) + r5[r21]);
    L54:
        r21 = r21 + 1;
        goto L50
    L56:
        if (this.mHasThumbnail == false) goto L63;
        if (this.mHasThumbnailStrips == false) goto L60;
        this.mAttributes[4].put(TAG_STRIP_OFFSETS, ExifAttribute.createUShort(r20, this.mExifByteOrder));
    L61:
        this.mThumbnailOffset = r20;
        r20 = r20 + this.mThumbnailLength;
        goto L63
    L60:
        this.mAttributes[4].put(TAG_JPEG_INTERCHANGE_FORMAT, ExifAttribute.createULong(r20, this.mExifByteOrder));
    L63:
        if (this.mMimeType != 4) goto L66;
        r20 = r20 + 8;
    L66:
        if (DEBUG == false) goto L72;
        int r22 = 0;
    L69:
        if (r22 >= EXIF_TAGS.length) goto L72;
        Log.d(TAG, String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", new Object[]{Integer.valueOf(r22), Integer.valueOf(r4[r22]), Integer.valueOf(this.mAttributes[r22].size()), Integer.valueOf(r5[r22]), Integer.valueOf(r20)}));
        r22 = r22 + 1;
    L72:
        if (this.mAttributes[1].isEmpty() == true) goto L75;
        this.mAttributes[0].put(EXIF_POINTER_TAGS[1].name, ExifAttribute.createULong(r4[1], this.mExifByteOrder));
    L75:
        if (this.mAttributes[r13].isEmpty() == true) goto L78;
        this.mAttributes[0].put(EXIF_POINTER_TAGS[r13].name, ExifAttribute.createULong(r4[2], this.mExifByteOrder));
    L78:
        if (this.mAttributes[r14].isEmpty() == true) goto L80;
        this.mAttributes[1].put(EXIF_POINTER_TAGS[r14].name, ExifAttribute.createULong(r4[3], this.mExifByteOrder));
    L80:
        int r23 = this.mMimeType;
        if (r23 != 4) goto L83;
        r19.writeUnsignedShort(r20);
        r19.write(IDENTIFIER_EXIF_APP1);
    L90:
        if (this.mExifByteOrder != ByteOrder.BIG_ENDIAN) goto L92;
        short r24 = BYTE_ALIGN_MM;
    L93:
        r19.writeShort(r24);
        r19.setByteOrder(this.mExifByteOrder);
        r19.writeUnsignedShort(42);
        r19.writeUnsignedInt(8);
        int r25 = 0;
    L95:
        if (r25 >= EXIF_TAGS.length) goto L123;
        if (this.mAttributes[r25].isEmpty() == true) goto L120;
        r19.writeUnsignedShort(this.mAttributes[r25].size());
        int r26 = ((r4[r25] + 2) + (this.mAttributes[r25].size() * 12)) + 4;
        Iterator<Map.Entry<String, ExifAttribute>> r27 = this.mAttributes[r25].entrySet().iterator();
    L100:
        if (r27.hasNext() == false) goto L109;
        Map.Entry<String, ExifAttribute> r28 = r27.next();
        int r110 = sExifTagMapsForWriting[r25].get(r28.getKey()).number;
        ExifAttribute r29 = r28.getValue();
        int r111 = r29.size();
        r19.writeUnsignedShort(r110);
        r19.writeUnsignedShort(r29.format);
        r19.writeInt(r29.numberOfComponents);
        if (r111 <= 4) goto L104;
        r19.writeUnsignedInt(r26);
        r26 = r26 + r111;
        goto L100
    L104:
        r19.write(r29.bytes);
        if (r111 >= 4) goto L100;
    L106:
        if (r111 >= 4) goto L100;
        r19.writeByte(0);
        r111 = r111 + 1;
        goto L106
    L109:
        if (r25 == 0) goto L111;
    L113:
        long r30 = 0;
        r19.writeUnsignedInt(0);
    L114:
        Iterator<Map.Entry<String, ExifAttribute>> r31 = this.mAttributes[r25].entrySet().iterator();
    L116:
        if (r31.hasNext() == false) goto L121;
        byte[] r112 = r31.next().getValue().bytes;
        if (r112.length <= 4) goto L116;
        r19.write(r112, 0, r112.length);
    L121:
        r25 = r25 + 1;
        r14 = r30;
        goto L95
    L111:
        if (this.mAttributes[4].isEmpty() == true) goto L113;
        r19.writeUnsignedInt(r4[4]);
        r30 = 0;
        goto L114
    L120:
        r30 = r14;
        goto L121
    L123:
        if (this.mHasThumbnail == false) goto L126;
        r19.write(getThumbnailBytes());
    L126:
        if (this.mMimeType == 14) goto L128;
    L130:
        r19.setByteOrder(ByteOrder.BIG_ENDIAN);
        return r20;
    L128:
        if ((r20 % 2) != 1) goto L130;
        r19.writeByte(0);
        goto L130
    L92:
        r24 = BYTE_ALIGN_II;
        goto L93
    L83:
        if (r23 == 13) goto L87;
        if (r23 != 14) goto L90;
        r19.write(WEBP_CHUNK_TYPE_EXIF);
        r19.writeInt(r20);
        goto L90
    L87:
        r19.writeInt(r20);
        r19.write(PNG_CHUNK_TYPE_EXIF);
        goto L90
    L8:
        if (this.mHasThumbnailStrips == false) goto L10;
        removeAttribute(TAG_STRIP_OFFSETS);
        removeAttribute(TAG_STRIP_BYTE_COUNTS);
        goto L11
    L10:
        removeAttribute(TAG_JPEG_INTERCHANGE_FORMAT);
        removeAttribute(TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
        goto L11
    }

    public void flipHorizontally() {
        int r3 = 1;
        switch(getAttributeInt(TAG_ORIENTATION, 1)) {
            case 1: goto L11;
            case 2: goto L12;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            case 8: goto L5;
            default: goto L4;
        };
    L4:
        r3 = 0;
        goto L12
    L5:
        r3 = 7;
        goto L12
    L6:
        r3 = 8;
        goto L12
    L7:
        r3 = 5;
        goto L12
    L8:
        r3 = 6;
        goto L12
    L9:
        r3 = 3;
        goto L12
    L10:
        r3 = 4;
        goto L12
    L11:
        r3 = 2;
    L12:
        setAttribute(TAG_ORIENTATION, Integer.toString(r3));
    }

    public void flipVertically() {
        int r3 = 1;
        switch(getAttributeInt(TAG_ORIENTATION, 1)) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L12;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            case 8: goto L5;
            default: goto L4;
        };
    L4:
        r3 = 0;
        goto L12
    L5:
        r3 = 5;
        goto L12
    L6:
        r3 = 6;
        goto L12
    L7:
        r3 = 7;
        goto L12
    L8:
        r3 = 8;
        goto L12
    L9:
        r3 = 2;
        goto L12
    L10:
        r3 = 3;
        goto L12
    L11:
        r3 = 4;
    L12:
        setAttribute(TAG_ORIENTATION, Integer.toString(r3));
    }

    public double getAltitude(double r7) {
        double r3 = getAttributeDouble(TAG_GPS_ALTITUDE, -1.0d);
        int r4 = -1;
        int r5 = getAttributeInt(TAG_GPS_ALTITUDE_REF, -1);
        if (r3 < 0.0d) goto L11;
        if (r5 < 0) goto L11;
        if (r5 == 1) goto L10;
        r4 = 1;
    L10:
        return r3 * ((double) r4);
    L11:
        return r7;
    }

    @Nullable
    public String getAttribute(@NonNull String r6) {
        if (r6 == null) goto L30;
        ExifAttribute r3 = getExifAttribute(r6);
        if (r3 != null) goto L6;
    L28:
        return null;
    L6:
        if (sTagSetForCompatibility.contains(r6) == true) goto L10;
        return r3.getStringValue(this.mExifByteOrder);
    L10:
        if (r6.equals(TAG_GPS_TIMESTAMP) == false) goto L32;
        int r7 = r3.format;
        if (r7 != 5) goto L14;
    L17:
        Rational[] r8 = (Rational[]) r3.getValue(this.mExifByteOrder);
        if (r8 != null) goto L20;
    L24:
        Log.w(TAG, "Invalid GPS Timestamp array. array=" + Arrays.toString(r8));
        return null;
    L20:
        if (r8.length != 3) goto L24;
        Rational r4 = r8[0];
        Integer r5 = Integer.valueOf((int) (r4.numerator / r4.denominator));
        Rational r9 = r8[1];
        Integer r10 = Integer.valueOf((int) (r9.numerator / r9.denominator));
        Rational r11 = r8[2];
        return String.format("%02d:%02d:%02d", new Object[]{r5, r10, Integer.valueOf((int) (r11.numerator / r11.denominator))});
    L14:
        if (r7 == 10) goto L17;
        Log.w(TAG, "GPS Timestamp format is not rational. format=" + r3.format);
        return null;
    L32:
        return Double.toString(r3.getDoubleValue(this.mExifByteOrder));
    L30:
        throw new NullPointerException("tag shouldn't be null");
    }

    @Nullable
    public byte[] getAttributeBytes(@NonNull String r3) {
        if (r3 == null) goto L10;
        ExifAttribute r4 = getExifAttribute(r3);
        if (r4 != null) goto L6;
        return null;
    L6:
        return r4.bytes;
    L10:
        throw new NullPointerException("tag shouldn't be null");
    }

    public double getAttributeDouble(@NonNull String r3, double r4) {
        if (r3 == null) goto L10;
        ExifAttribute r5 = getExifAttribute(r3);
        if (r5 != null) goto L12;
    L8:
        return r4;
    L12:
        return r5.getDoubleValue(this.mExifByteOrder);
    L10:
        throw new NullPointerException("tag shouldn't be null");
    }

    public int getAttributeInt(@NonNull String r3, int r4) {
        if (r3 == null) goto L10;
        ExifAttribute r5 = getExifAttribute(r3);
        if (r5 != null) goto L12;
    L8:
        return r4;
    L12:
        return r5.getIntValue(this.mExifByteOrder);
    L10:
        throw new NullPointerException("tag shouldn't be null");
    }

    @Nullable
    public long[] getAttributeRange(@NonNull String r6) {
        if (r6 == null) goto L14;
        if (this.mModified == true) goto L12;
        ExifAttribute r7 = getExifAttribute(r6);
        if (r7 != null) goto L8;
        return null;
    L8:
        return new long[]{r7.bytesOffset, r7.bytes.length};
    L12:
        throw new IllegalStateException("The underlying file has been modified since being parsed");
    L14:
        throw new NullPointerException("tag shouldn't be null");
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Long getDateTime() {
        return parseDateTime(getAttribute("DateTime"), getAttribute(TAG_SUBSEC_TIME), getAttribute(TAG_OFFSET_TIME));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Long getDateTimeDigitized() {
        return parseDateTime(getAttribute(TAG_DATETIME_DIGITIZED), getAttribute(TAG_SUBSEC_TIME_DIGITIZED), getAttribute(TAG_OFFSET_TIME_DIGITIZED));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Long getDateTimeOriginal() {
        return parseDateTime(getAttribute(TAG_DATETIME_ORIGINAL), getAttribute(TAG_SUBSEC_TIME_ORIGINAL), getAttribute(TAG_OFFSET_TIME_ORIGINAL));
    }

    @Nullable
    @SuppressLint({"AutoBoxing"})
    public Long getGpsDateTime() {
        String r3 = getAttribute(TAG_GPS_DATESTAMP);
        String r4 = getAttribute(TAG_GPS_TIMESTAMP);
        if (r3 == null) goto L18;
        if (r4 == null) goto L18;
        Pattern r5 = NON_ZERO_TIME_PATTERN;
        if (r5.matcher(r3).matches() == false) goto L8;
    L10:
        String r6 = r3 + TokenParser.SP + r4;
        ParsePosition r7 = new ParsePosition(0);
        Date r8 = sFormatterPrimary.parse(r6, r7);     // Catch: IllegalArgumentException -> L19
        if (r8 != null) goto L16;
        r8 = sFormatterSecondary.parse(r6, r7);     // Catch: IllegalArgumentException -> L19
        if (r8 != null) goto L16;
        return null;
    L16:
        return Long.valueOf(r8.getTime());
    L8:
        if (r5.matcher(r4).matches() == true) goto L10;
    L18:
        return null;
    }

    @Deprecated
    public boolean getLatLong(float[] r5) {
        double[] r3 = getLatLong();
        if (r3 != null) goto L5;
        return false;
    L5:
        r5[0] = (float) r3[0];
        r5[1] = (float) r3[1];
        return true;
    }

    public int getRotationDegrees() {
        switch(getAttributeInt(TAG_ORIENTATION, 1)) {
            case 3: goto L10;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            case 7: goto L6;
            case 8: goto L8;
            default: goto L4;
        };
    L4:
        return 0;
    L6:
        return 90;
    L8:
        return 270;
    L10:
        return 180;
    }

    @Nullable
    public byte[] getThumbnail() {
        int r3 = this.mThumbnailCompression;
        if (r3 == 6) goto L10;
        if (r3 == 7) goto L10;
        return null;
    L10:
        return getThumbnailBytes();
    }

    @Nullable
    public Bitmap getThumbnailBitmap() {
        if (this.mHasThumbnail == true) goto L6;
        return null;
    L6:
        if (this.mThumbnailBytes != null) goto L8;
        this.mThumbnailBytes = getThumbnailBytes();
    L8:
        int r3 = this.mThumbnailCompression;
        int r4 = 0;
        if (r3 == 6) goto L25;
        if (r3 == 7) goto L25;
        if (r3 != 1) goto L23;
        int r5 = this.mThumbnailBytes.length / 3;
        int[] r6 = new int[r5];
    L16:
        if (r4 >= r5) goto L18;
        byte[] r7 = this.mThumbnailBytes;
        int r8 = r4 * 3;
        r6[r4] = ((r7[r8] << 16) + (r7[r8 + 1] << 8)) + r7[r8 + 2];
        r4 = r4 + 1;
        goto L16
    L18:
        ExifAttribute r9 = this.mAttributes[4].get(TAG_THUMBNAIL_IMAGE_LENGTH);
        ExifAttribute r10 = this.mAttributes[4].get(TAG_THUMBNAIL_IMAGE_WIDTH);
        if (r9 == null) goto L23;
        if (r10 == null) goto L23;
        int r11 = r9.getIntValue(this.mExifByteOrder);
        return Bitmap.createBitmap(r6, r10.getIntValue(this.mExifByteOrder), r11, Bitmap.Config.ARGB_8888);
    L23:
        return null;
    L25:
        return BitmapFactory.decodeByteArray(this.mThumbnailBytes, 0, this.mThumbnailLength);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    @Nullable
    public byte[] getThumbnailBytes() {
        ?? r3 = 0;
        r3 = 0;
        if (this.mHasThumbnail == true) goto L5;
        return null;
    L5:
        ?? r4 = this.mThumbnailBytes;
        if (r4 == 0) goto L65;
        return r4;
    L65:
        r4 = this.mAssetInputStream;     // Catch: Throwable -> L25 Exception -> L27
        if (r4 == 0) goto L23;
    L17:
        e = move-exception;
        Exception e3 = e;
        FileDescriptor r5 = null;
    L54:
        Log.d(TAG, "Encountered exception while getting thumbnail", e3);     // Catch: Throwable -> L42
        ExifInterfaceUtils.closeQuietly(r4);
        if (r5 == null) goto L58;
        ExifInterfaceUtils.closeFileDescriptor(r5);
    L58:
        return null;
    L14:
        th = th;
        FileDescriptor r6 = null;
    L16:
        r3 = r4;
    L59:
        ExifInterfaceUtils.closeQuietly(r3);
        if (r6 == null) goto L62;
        ExifInterfaceUtils.closeFileDescriptor(r6);
    L62:
        throw th;
    L11:
        if (r4.markSupported() == false) goto L19;
        r4.reset();     // Catch: Throwable -> L14 Exception -> L17
        ?? r7 = r4;
    L13:
        r5 = null;
        r4 = r7;
    L64:
    L44:
        e3 = e;
        goto L54
    L34:
        if (r4.skip(this.mThumbnailOffset + this.mOffsetToExifData) != (this.mThumbnailOffset + this.mOffsetToExifData)) goto L49;
        byte[] r8 = new byte[this.mThumbnailLength];     // Catch: Throwable -> L42 Exception -> L44
        if (r4.read(r8) != this.mThumbnailLength) goto L47;
        this.mThumbnailBytes = r8;     // Catch: Throwable -> L42 Exception -> L44
        ExifInterfaceUtils.closeQuietly(r4);
        if (r5 == null) goto L41;
        ExifInterfaceUtils.closeFileDescriptor(r5);
    L41:
        return r8;
    L47:
        throw new IOException("Corrupted image");     // Catch: Throwable -> L42 Exception -> L44
    L49:
        throw new IOException("Corrupted image");     // Catch: Throwable -> L42 Exception -> L44
    L19:
        Log.d(TAG, "Cannot read thumbnail from inputstream without mark/reset support");     // Catch: Throwable -> L14 Exception -> L17
        ExifInterfaceUtils.closeQuietly(r4);
        return null;
    L23:
        if (this.mFilename == null) goto L29;
        r7 = new FileInputStream(this.mFilename);     // Catch: Throwable -> L25 Exception -> L27
        goto L13
    L29:
        FileDescriptor r9 = ExifInterfaceUtils.Api21Impl.dup(this.mSeekableFileDescriptor);     // Catch: Throwable -> L25 Exception -> L27
        ExifInterfaceUtils.Api21Impl.lseek(r9, 0, OsConstants.SEEK_SET);     // Catch: Throwable -> L50 Exception -> L52
        r5 = r9;
        r4 = new FileInputStream(r9);     // Catch: Throwable -> L50 Exception -> L52
        goto L64
    L52:
        e = move-exception;
        e3 = e;
        r5 = r9;
        r4 = 0;
    L50:
        th = th;
        r6 = r9;
    L27:
        e = move-exception;
        r4 = 0;
        e3 = e;
        r5 = null;
    L25:
        th = th;
        r6 = null;
    L42:
        th = th;
        goto L16
    }

    @Nullable
    public long[] getThumbnailRange() {
        if (this.mModified == true) goto L15;
        if (this.mHasThumbnail == true) goto L7;
        return null;
    L7:
        if (this.mHasThumbnailStrips == false) goto L12;
        if (this.mAreThumbnailStripsConsecutive == true) goto L12;
        return null;
    L12:
        return new long[]{this.mThumbnailOffset + this.mOffsetToExifData, this.mThumbnailLength};
    L15:
        throw new IllegalStateException("The underlying file has been modified since being parsed");
    }

    public boolean hasAttribute(@NonNull String r3) {
        if (getExifAttribute(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean hasThumbnail() {
        return this.mHasThumbnail;
    }

    public boolean isFlipped() {
        int r3 = getAttributeInt(TAG_ORIENTATION, 1);
        if (r3 != 2) goto L5;
    L12:
        return true;
    L5:
        if (r3 == 7) goto L12;
        if (r3 == 4) goto L12;
        if (r3 == 5) goto L12;
        return false;
    }

    public boolean isThumbnailCompressed() {
        if (this.mHasThumbnail == true) goto L5;
        return false;
    L5:
        int r3 = this.mThumbnailCompression;
        if (r3 != 6) goto L8;
        return true;
    L8:
        if (r3 == 7) goto L13;
        return false;
    L13:
        return true;
    }

    public void resetOrientation() {
        setAttribute(TAG_ORIENTATION, Integer.toString(1));
    }

    public void rotate(int r7) {
        if ((r7 % 90) != 0) goto L19;
        int r3 = getAttributeInt(TAG_ORIENTATION, 1);
        List<Integer> r4 = ROTATION_ORDER;
        int r5 = 0;
        if (r4.contains(Integer.valueOf(r3)) == false) goto L10;
        int r6 = (r4.indexOf(Integer.valueOf(r3)) + (r7 / 90)) % 4;
        if (r6 >= 0) goto L9;
        r5 = 4;
    L9:
        r5 = r4.get(r6 + r5).intValue();
    L16:
        setAttribute(TAG_ORIENTATION, Integer.toString(r5));
        return;
    L10:
        List<Integer> r8 = FLIPPED_ROTATION_ORDER;
        if (r8.contains(Integer.valueOf(r3)) == false) goto L16;
        int r9 = (r8.indexOf(Integer.valueOf(r3)) + (r7 / 90)) % 4;
        if (r9 >= 0) goto L15;
        r5 = 4;
    L15:
        r5 = r8.get(r9 + r5).intValue();
        goto L16
    L19:
        throw new IllegalArgumentException("degree should be a multiple of 90");
    }

    public void saveAttributes() throws IOException {
        if (isSupportedFormatForSavingAttributes(this.mMimeType) == false) goto L108;
        if (this.mSeekableFileDescriptor != null) goto L12;
        if (this.mFilename != null) goto L12;
        throw new IOException("ExifInterface does not support saving attributes for the current input.");
    L12:
        if (this.mHasThumbnail == true) goto L14;
    L20:
        this.mModified = true;
        this.mThumbnailBytes = getThumbnail();
        InputStream r3 = null;
        File r4 = File.createTempFile("temp", "tmp");     // Catch: Throwable -> L24 Exception -> L26
        if (this.mFilename == null) goto L28;
        FileInputStream r5 = new FileInputStream(this.mFilename);     // Catch: Throwable -> L24 Exception -> L26
    L125:
        FileOutputStream r6 = new FileOutputStream(r4);     // Catch: Throwable -> L98 Exception -> L100
    L127:
        ExifInterfaceUtils.copy(r5, r6);     // Catch: Throwable -> L94 Exception -> L96
        ExifInterfaceUtils.closeQuietly(r5);
        ExifInterfaceUtils.closeQuietly(r6);
        FileInputStream r7 = new FileInputStream(r4);     // Catch: Throwable -> L36 Exception -> L65
    L38:
        e = e;
        FileOutputStream r9 = null;
        r3 = r7;
    L40:
        Exception r8 = e;
        FileOutputStream r10 = r9;
    L129:
        InputStream r11 = new FileInputStream(r4);     // Catch: Throwable -> L80 Exception -> L82
    L74:
        Exception e3 = e;
    L118:
    L86:
        th = move-exception;
        th = th;
    L73:
        r3 = r11;
    L88:
        ExifInterfaceUtils.closeQuietly(r3);     // Catch: Throwable -> L47
        ExifInterfaceUtils.closeQuietly(r10);     // Catch: Throwable -> L47
        throw th;     // Catch: Throwable -> L47
    L85:
        throw new IOException("Failed to save new file. Original file is stored in " + r4.getAbsolutePath(), e3);     // Catch: Throwable -> L86
    L72:
        th = th;
        goto L73
    L69:
        if (this.mFilename != null) goto L76;
        ExifInterfaceUtils.Api21Impl.lseek(this.mSeekableFileDescriptor, 0, OsConstants.SEEK_SET);     // Catch: Throwable -> L72 Exception -> L74
        FileOutputStream r12 = new FileOutputStream(this.mSeekableFileDescriptor);     // Catch: Throwable -> L72 Exception -> L74
    L71:
        r10 = r12;
        ExifInterfaceUtils.copy(r11, r10);     // Catch: Throwable -> L72 Exception -> L74
        ExifInterfaceUtils.closeQuietly(r11);     // Catch: Throwable -> L47
        ExifInterfaceUtils.closeQuietly(r10);     // Catch: Throwable -> L47
        throw new IOException("Failed to save new file", r8);     // Catch: Throwable -> L47
    L76:
        r12 = new FileOutputStream(this.mFilename);     // Catch: Throwable -> L72 Exception -> L74
        goto L71
    L82:
        e = move-exception;
        r11 = r3;
        e3 = e;
    L80:
        th = th;
        goto L88
    L34:
        if (this.mFilename == null) goto L41;
        r10 = new FileOutputStream(this.mFilename);     // Catch: Throwable -> L36 Exception -> L38
    L115:
        BufferedInputStream r13 = new BufferedInputStream(r7);     // Catch: Throwable -> L36 Exception -> L63
    L122:
        BufferedOutputStream r14 = new BufferedOutputStream(r10);     // Catch: Throwable -> L59 Exception -> L61
        int r15 = this.mMimeType;     // Catch: Throwable -> L47 Exception -> L49
        if (r15 != 4) goto L52;
        saveJpegAttributes(r13, r14);     // Catch: Throwable -> L47 Exception -> L49
    L57:
        ExifInterfaceUtils.closeQuietly(r13);
        ExifInterfaceUtils.closeQuietly(r14);
        r4.delete();
        this.mThumbnailBytes = null;
        return;
    L52:
        if (r15 != 13) goto L55;
        savePngAttributes(r13, r14);     // Catch: Throwable -> L47 Exception -> L49
        goto L57
    L55:
        if (r15 != 14) goto L57;
        saveWebpAttributes(r13, r14);     // Catch: Throwable -> L47 Exception -> L49
    L49:
        e = move-exception;
        r8 = e;
        r3 = r7;
        goto L129
    L61:
        e = move-exception;
        r3 = r7;
        r8 = e;
    L59:
        th = th;
    L48:
        r3 = r13;
    L90:
        ExifInterfaceUtils.closeQuietly(r3);
        ExifInterfaceUtils.closeQuietly(0);
        if (0 != 0) goto L93;
        r4.delete();
    L93:
        throw th;
    L63:
        e = move-exception;
        r3 = r7;
        r8 = e;
        goto L129
    L41:
        ExifInterfaceUtils.Api21Impl.lseek(this.mSeekableFileDescriptor, 0, OsConstants.SEEK_SET);     // Catch: Throwable -> L36 Exception -> L38
        r10 = new FileOutputStream(this.mSeekableFileDescriptor);     // Catch: Throwable -> L36 Exception -> L38
    L36:
        th = th;
    L65:
        e = e;
        r9 = null;
    L47:
        th = th;
        goto L48
    L96:
        e = e;
    L97:
        r3 = r5;
    L111:
    L104:
        th = th;
    L105:
        ExifInterfaceUtils.closeQuietly(r3);
        ExifInterfaceUtils.closeQuietly(r6);
        throw th;
    L103:
        throw new IOException("Failed to copy original file to temp file", e);     // Catch: Throwable -> L104
    L94:
        th = th;
    L95:
        r3 = r5;
    L100:
        e = e;
        r6 = null;
    L98:
        th = th;
        r6 = null;
        goto L95
    L28:
        ExifInterfaceUtils.Api21Impl.lseek(this.mSeekableFileDescriptor, 0, OsConstants.SEEK_SET);     // Catch: Throwable -> L24 Exception -> L26
        r5 = new FileInputStream(this.mSeekableFileDescriptor);     // Catch: Throwable -> L24 Exception -> L26
    L26:
        e = e;
        r6 = null;
    L24:
        th = th;
        r6 = null;
        goto L105
    L14:
        if (this.mHasThumbnailStrips == false) goto L20;
        if (this.mAreThumbnailStripsConsecutive == true) goto L20;
        throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
    L108:
        throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
    }

    public void setAltitude(double r3) {
        if (r3 < 0.0d) goto L5;
        String r4 = "0";
    L6:
        setAttribute(TAG_GPS_ALTITUDE, new Rational(Math.abs(r3)).toString());
        setAttribute(TAG_GPS_ALTITUDE_REF, r4);
        return;
    L5:
        r4 = "1";
        goto L6
    }

    public void setAttribute(@NonNull String r18, @Nullable String r19) {
        String r3 = r18;
        String r4 = r19;
        if (r3 == null) goto L125;
        boolean r5 = "DateTime".equals(r3);
        String r6 = TAG;
        if (r5 == false) goto L7;
    L10:
        if (r4 == null) goto L21;
        boolean r7 = DATETIME_PRIMARY_FORMAT_PATTERN.matcher(r4).find();
        boolean r8 = DATETIME_SECONDARY_FORMAT_PATTERN.matcher(r4).find();
        if (r4.length() != 19) goto L18;
        if (r7 == true) goto L16;
        if (r8 == false) goto L18;
    L16:
        if (r8 == false) goto L21;
        r4 = r4.replaceAll("-", ":");
    L18:
        Log.w(TAG, "Invalid value for " + r3 + " : " + r4);
        return;
    L21:
        if (TAG_ISO_SPEED_RATINGS.equals(r3) == true) goto L23;
    L26:
        int r9 = 2;
        int r10 = 1;
        if (r4 != null) goto L29;
    L41:
        int r11 = 0;
        int r12 = 0;
    L43:
        if (r12 >= EXIF_TAGS.length) goto L123;
        if (r12 == 4) goto L47;
    L49:
        ExifTag r13 = sExifTagMapsForWriting[r12].get(r3);
        if (r13 != null) goto L51;
    L48:
        int r110 = r11;
        int r16 = r12;
        String r14 = r6;
        int r15 = r10;
    L122:
        r12 = r16 + 1;
        r11 = r110;
        r6 = r14;
        r10 = r15;
        r9 = 2;
        goto L43
    L51:
        if (r4 != null) goto L53;
        this.mAttributes[r12].remove(r3);
        goto L48
    L53:
        Pair<Integer, Integer> r17 = guessDataFormat(r4);
        if (r13.primaryFormat != ((Integer) r17.first).intValue()) goto L56;
    L83:
        int r20 = r13.primaryFormat;
    L85:
        switch(r20) {
            case 1: goto L121;
            case 2: goto L120;
            case 3: goto L115;
            case 4: goto L110;
            case 5: goto L105;
            case 6: goto L87;
            case 7: goto L120;
            case 8: goto L87;
            case 9: goto L100;
            case 10: goto L94;
            case 11: goto L87;
            case 12: goto L89;
            default: goto L87;
        };
    L89:
        String[] r21 = r4.split(",", -1);
        double[] r22 = new double[r21.length];
        int r111 = r11;
    L91:
        if (r111 >= r21.length) goto L93;
        r22[r111] = Double.parseDouble(r21[r111]);
        r111 = r111 + 1;
        goto L91
    L93:
        this.mAttributes[r12].put(r3, ExifAttribute.createDouble(r22, this.mExifByteOrder));
        goto L48
    L94:
        String[] r23 = r4.split(",", -1);
        Rational[] r112 = new Rational[r23.length];
        int r113 = r11;
    L96:
        if (r113 >= r23.length) goto L98;
        String[] r114 = r23[r113].split("/", -1);
        r112[r113] = new Rational((long) Double.parseDouble(r114[r11]), (long) Double.parseDouble(r114[r10]));
        r113 = r113 + 1;
        r11 = r11;
        r10 = r10;
        r23 = r23;
        goto L96
    L98:
        r110 = r11;
        r15 = r10;
        this.mAttributes[r12].put(r3, ExifAttribute.createSRational(r112, this.mExifByteOrder));
    L99:
        r16 = r12;
        r14 = r6;
        goto L122
    L100:
        r110 = r11;
        r15 = r10;
        String[] r24 = r4.split(",", -1);
        int[] r25 = new int[r24.length];
        int r26 = r110;
    L102:
        if (r26 >= r24.length) goto L104;
        r25[r26] = Integer.parseInt(r24[r26]);
        r26 = r26 + 1;
        goto L102
    L104:
        this.mAttributes[r12].put(r3, ExifAttribute.createSLong(r25, this.mExifByteOrder));
        goto L99
    L105:
        r110 = r11;
        r15 = r10;
        String[] r27 = r4.split(",", -1);
        Rational[] r28 = new Rational[r27.length];
        int r29 = r110;
    L107:
        if (r29 >= r27.length) goto L109;
        String[] r30 = r27[r29].split("/", -1);
        r28[r29] = new Rational((long) Double.parseDouble(r30[r110]), (long) Double.parseDouble(r30[r15]));
        r29 = r29 + 1;
        r6 = r6;
        r12 = r12;
        goto L107
    L109:
        r16 = r12;
        r14 = r6;
        this.mAttributes[r16].put(r3, ExifAttribute.createURational(r28, this.mExifByteOrder));
        goto L122
    L110:
        r110 = r11;
        r16 = r12;
        r14 = r6;
        r15 = r10;
        String[] r31 = r4.split(",", -1);
        long[] r32 = new long[r31.length];
        int r33 = r110;
    L112:
        if (r33 >= r31.length) goto L114;
        r32[r33] = Long.parseLong(r31[r33]);
        r33 = r33 + 1;
        goto L112
    L114:
        this.mAttributes[r16].put(r3, ExifAttribute.createULong(r32, this.mExifByteOrder));
        goto L122
    L115:
        r110 = r11;
        r16 = r12;
        r14 = r6;
        r15 = r10;
        String[] r34 = r4.split(",", -1);
        int[] r35 = new int[r34.length];
        int r36 = r110;
    L117:
        if (r36 >= r34.length) goto L119;
        r35[r36] = Integer.parseInt(r34[r36]);
        r36 = r36 + 1;
        goto L117
    L119:
        this.mAttributes[r16].put(r3, ExifAttribute.createUShort(r35, this.mExifByteOrder));
        goto L122
    L120:
        r110 = r11;
        r16 = r12;
        r14 = r6;
        r15 = r10;
        this.mAttributes[r16].put(r3, ExifAttribute.createString(r4));
        goto L122
    L121:
        r110 = r11;
        r16 = r12;
        r14 = r6;
        r15 = r10;
        this.mAttributes[r16].put(r3, ExifAttribute.createByte(r4));
        goto L122
    L87:
        if (DEBUG == false) goto L48;
        Log.d(r6, "Data format isn't one of expected formats: " + r20);
        goto L48
    L56:
        if (r13.primaryFormat == ((Integer) r17.second).intValue()) goto L83;
        int r115 = r13.secondaryFormat;
        if (r115 != (-1)) goto L61;
    L65:
        int r116 = r13.primaryFormat;
        if (r116 != r10) goto L68;
    L82:
        r20 = r116;
        goto L85
    L68:
        if (r116 == 7) goto L82;
        if (r116 == r9) goto L82;
        if (DEBUG == false) goto L48;
        StringBuilder r117 = new StringBuilder();
        r117.append("Given tag (");
        r117.append(r3);
        r117.append(") value didn't match with one of expected formats: ");
        String[] r118 = IFD_FORMAT_NAMES;
        r117.append(r118[r13.primaryFormat]);
        String r119 = "";
        if (r13.secondaryFormat != (-1)) goto L76;
        String r37 = "";
    L77:
        r117.append(r37);
        r117.append(" (guess: ");
        r117.append(r118[((Integer) r17.first).intValue()]);
        if (((Integer) r17.second).intValue() == (-1)) goto L81;
        r119 = ", " + r118[((Integer) r17.second).intValue()];
    L81:
        r117.append(r119);
        r117.append(")");
        Log.d(r6, r117.toString());
        goto L48
    L76:
        r37 = ", " + r118[r13.secondaryFormat];
        goto L77
    L61:
        if (r115 != ((Integer) r17.first).intValue()) goto L63;
    L64:
        r20 = r13.secondaryFormat;
        goto L85
    L63:
        if (r13.secondaryFormat != ((Integer) r17.second).intValue()) goto L65;
    L47:
        if (this.mHasThumbnail == true) goto L49;
    L123:
        return;
    L29:
        if (sTagSetForCompatibility.contains(r3) == false) goto L41;
        if (r3.equals(TAG_GPS_TIMESTAMP) == false) goto L126;
        Matcher r38 = GPS_TIMESTAMP_PATTERN.matcher(r4);
        if (r38.find() == true) goto L36;
        Log.w(TAG, "Invalid value for " + r3 + " : " + r4);
        return;
    L36:
        r4 = Integer.parseInt(r38.group(1)) + "/1," + Integer.parseInt(r38.group(2)) + "/1," + Integer.parseInt(r38.group(3)) + "/1";
        goto L41
    L126:
        r4 = new Rational(Double.parseDouble(r4)).toString();     // Catch: NumberFormatException -> L39
    L39:
        Log.w(TAG, "Invalid value for " + r3 + " : " + r4);
        return;
    L23:
        if (DEBUG == false) goto L25;
        Log.d(TAG, "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
    L25:
        r3 = TAG_PHOTOGRAPHIC_SENSITIVITY;
        goto L26
    L7:
        if (TAG_DATETIME_ORIGINAL.equals(r3) == true) goto L10;
        if (TAG_DATETIME_DIGITIZED.equals(r3) == false) goto L21;
    L125:
        throw new NullPointerException("tag shouldn't be null");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setDateTime(@NonNull Long r6) {
        if (r6 == null) goto L14;
        if (r6.longValue() < 0) goto L12;
        String r3 = Long.toString(r6.longValue() % 1000);
        int r4 = r3.length();
    L7:
        if (r4 >= 3) goto L9;
        r3 = "0" + r3;
        r4 = r4 + 1;
        goto L7
    L9:
        setAttribute("DateTime", sFormatterPrimary.format(new Date(r6.longValue())));
        setAttribute(TAG_SUBSEC_TIME, r3);
        return;
    L12:
        throw new IllegalArgumentException("Timestamp should a positive value.");
    L14:
        throw new NullPointerException("Timestamp should not be null.");
    }

    public void setGpsInfo(Location r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        setAttribute(TAG_GPS_PROCESSING_METHOD, r6.getProvider());
        setLatLong(r6.getLatitude(), r6.getLongitude());
        setAltitude(r6.getAltitude());
        setAttribute(TAG_GPS_SPEED_REF, "K");
        setAttribute(TAG_GPS_SPEED, new Rational((r6.getSpeed() * TimeUnit.HOURS.toSeconds(1)) / 1000.0f).toString());
        String[] r7 = sFormatterPrimary.format(new Date(r6.getTime())).split("\\s+", -1);
        setAttribute(TAG_GPS_DATESTAMP, r7[0]);
        setAttribute(TAG_GPS_TIMESTAMP, r7[1]);
    }

    public void setLatLong(double r5, double r7) {
        if (r5 < (-90.0d)) goto L27;
        if (r5 > 90.0d) goto L27;
        if (Double.isNaN(r5) == true) goto L27;
        if (r7 < (-180.0d)) goto L25;
        if (r7 > 180.0d) goto L25;
        if (Double.isNaN(r7) == true) goto L25;
        if (r5 < 0.0d) goto L17;
        String r3 = "N";
    L18:
        setAttribute(TAG_GPS_LATITUDE_REF, r3);
        setAttribute(TAG_GPS_LATITUDE, convertDecimalDegree(Math.abs(r5)));
        if (r7 < 0.0d) goto L21;
        String r6 = LONGITUDE_EAST;
    L22:
        setAttribute(TAG_GPS_LONGITUDE_REF, r6);
        setAttribute(TAG_GPS_LONGITUDE, convertDecimalDegree(Math.abs(r7)));
        return;
    L21:
        r6 = LONGITUDE_WEST;
        goto L22
    L17:
        r3 = LATITUDE_SOUTH;
    L25:
        throw new IllegalArgumentException("Longitude value " + r7 + " is not valid.");
    L27:
        throw new IllegalArgumentException("Latitude value " + r5 + " is not valid.");
    }

    @Nullable
    public double[] getLatLong() {
        String r3 = getAttribute(TAG_GPS_LATITUDE);
        String r4 = getAttribute(TAG_GPS_LATITUDE_REF);
        String r5 = getAttribute(TAG_GPS_LONGITUDE);
        String r6 = getAttribute(TAG_GPS_LONGITUDE_REF);
        if (r3 == null) goto L14;
        if (r4 == null) goto L15;
        if (r5 == null) goto L16;
        if (r6 == null) goto L17;
        return new double[]{convertRationalLatLonToDouble(r3, r4), convertRationalLatLonToDouble(r5, r6)};
    L9:
        Log.w(TAG, "Latitude/longitude values are not parsable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", new Object[]{r3, r4, r5, r6}));
        return null;
    L17:
        return null;
    L16:
        return null;
    L15:
        return null;
    L14:
        return null;
    }

    public ExifInterface(@NonNull String r3) throws IOException {
        ExifTag[][] r4 = EXIF_TAGS;
        this.mAttributes = new HashMap[r4.length];
        this.mAttributesOffsets = new HashSet(r4.length);
        this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
        if (r3 == null) goto L7;
        initForFilename(r3);
        return;
    L7:
        throw new NullPointerException("filename cannot be null");
    }

    public ExifInterface(@NonNull FileDescriptor r5) throws IOException {
        ExifTag[][] r3 = EXIF_TAGS;
        this.mAttributes = new HashMap[r3.length];
        this.mAttributesOffsets = new HashSet(r3.length);
        this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
        if (r5 == null) goto L28;
        this.mAssetInputStream = null;
        this.mFilename = null;
        if (isSeekableFD(r5) == false) goto L12;
        this.mSeekableFileDescriptor = r5;
        r5 = ExifInterfaceUtils.Api21Impl.dup(r5);     // Catch: Exception -> L9
        boolean r4 = true;
    L33:
        FileInputStream r6 = new FileInputStream(r5);     // Catch: Throwable -> L21
        loadAttributes(r6);     // Catch: Throwable -> L19
        ExifInterfaceUtils.closeQuietly(r6);
        if (r4 == false) goto L35;
        ExifInterfaceUtils.closeFileDescriptor(r5);
        return;
    L35:
        return;
    L19:
        Throwable th = th;
    L23:
        ExifInterfaceUtils.closeQuietly(r6);
        if (r4 == false) goto L26;
        ExifInterfaceUtils.closeFileDescriptor(r5);
    L26:
        throw th;
    L21:
        th = move-exception;
        r6 = null;
        th = th;
    L9:
        e = move-exception;
        throw new IOException("Failed to duplicate file descriptor", e);
    L12:
        this.mSeekableFileDescriptor = null;
        r4 = false;
        goto L33
    L28:
        throw new NullPointerException("fileDescriptor cannot be null");
    }

    public ExifInterface(@NonNull InputStream r3) throws IOException {
        this(r3, 0);
    }

    public ExifInterface(@NonNull InputStream r4, int r5) throws IOException {
        ExifTag[][] r3 = EXIF_TAGS;
        this.mAttributes = new HashMap[r3.length];
        this.mAttributesOffsets = new HashSet(r3.length);
        this.mExifByteOrder = ByteOrder.BIG_ENDIAN;
        if (r4 == null) goto L23;
        this.mFilename = null;
        if (r5 != 1) goto L12;
        BufferedInputStream r6 = new BufferedInputStream(r4, IDENTIFIER_EXIF_APP1.length);
        if (isExifDataOnly(r6) == true) goto L10;
        Log.w(TAG, "Given data does not follow the structure of an Exif-only data.");
        return;
    L10:
        this.mIsExifDataOnly = true;
        this.mAssetInputStream = null;
        this.mSeekableFileDescriptor = null;
        r4 = r6;
    L20:
        loadAttributes(r4);
        return;
    L12:
        if ((r4 instanceof AssetManager.AssetInputStream) == false) goto L15;
        this.mAssetInputStream = (AssetManager.AssetInputStream) r4;
        this.mSeekableFileDescriptor = null;
        goto L20
    L15:
        if ((r4 instanceof FileInputStream) == false) goto L19;
        FileInputStream r7 = (FileInputStream) r4;
        if (isSeekableFD(r7.getFD()) == false) goto L19;
        this.mAssetInputStream = null;
        this.mSeekableFileDescriptor = r7.getFD();
    L19:
        this.mAssetInputStream = null;
        this.mSeekableFileDescriptor = null;
        goto L20
    L23:
        throw new NullPointerException("inputStream cannot be null");
    }
}
