package okio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.muxer.MuxerUtil;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.ads.RequestConfiguration;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002Á\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0018\u0010-\u001a\u00020)2\u0006\u0010,\u001a\u00020\tH\u0087\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010(J\u000f\u00106\u001a\u00020/H\u0016¢\u0006\u0004\b6\u00101J\u000f\u00107\u001a\u000202H\u0016¢\u0006\u0004\b7\u00104J\u000f\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u0010(J\u000f\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010(J\u000f\u0010:\u001a\u00020\tH\u0016¢\u0006\u0004\b:\u0010(J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020;2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u0002022\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\r2\u0006\u0010D\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\t2\u0006\u0010D\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020J2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020J2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u001f\u0010S\u001a\u00020J2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bS\u0010TJ\u0011\u0010U\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bU\u0010LJ\u000f\u0010V\u001a\u00020JH\u0016¢\u0006\u0004\bV\u0010LJ\u0017\u0010X\u001a\u00020J2\u0006\u0010W\u001a\u00020\tH\u0016¢\u0006\u0004\bX\u0010NJ\u000f\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020Y2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\r2\u0006\u0010D\u001a\u00020YH\u0016¢\u0006\u0004\b^\u0010_J'\u0010`\u001a\u0002022\u0006\u0010D\u001a\u00020Y2\u0006\u0010\"\u001a\u0002022\u0006\u0010\n\u001a\u000202H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010`\u001a\u0002022\u0006\u0010D\u001a\u00020bH\u0016¢\u0006\u0004\b`\u0010cJ\r\u0010d\u001a\u00020\r¢\u0006\u0004\bd\u0010\u0006J\u0017\u0010e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\be\u0010\u001aJ\u0017\u0010g\u001a\u00020\u00002\u0006\u0010f\u001a\u00020;H\u0016¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u00020\u00002\u0006\u0010i\u001a\u00020JH\u0016¢\u0006\u0004\bj\u0010kJ'\u0010n\u001a\u00020\u00002\u0006\u0010i\u001a\u00020J2\u0006\u0010l\u001a\u0002022\u0006\u0010m\u001a\u000202H\u0016¢\u0006\u0004\bn\u0010oJ\u0017\u0010q\u001a\u00020\u00002\u0006\u0010p\u001a\u000202H\u0016¢\u0006\u0004\bq\u0010rJ\u001f\u0010s\u001a\u00020\u00002\u0006\u0010i\u001a\u00020J2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bs\u0010tJ/\u0010u\u001a\u00020\u00002\u0006\u0010i\u001a\u00020J2\u0006\u0010l\u001a\u0002022\u0006\u0010m\u001a\u0002022\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bu\u0010vJ\u0017\u0010x\u001a\u00020\u00002\u0006\u0010w\u001a\u00020YH\u0016¢\u0006\u0004\bx\u0010yJ'\u0010z\u001a\u00020\u00002\u0006\u0010w\u001a\u00020Y2\u0006\u0010\"\u001a\u0002022\u0006\u0010\n\u001a\u000202H\u0016¢\u0006\u0004\bz\u0010{J\u0017\u0010|\u001a\u0002022\u0006\u0010w\u001a\u00020bH\u0016¢\u0006\u0004\b|\u0010cJ\u0017\u0010~\u001a\u00020\t2\u0006\u0010w\u001a\u00020}H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0081\u0001\u001a\u00020\u00002\u0007\u0010\u0080\u0001\u001a\u000202H\u0016¢\u0006\u0005\b\u0081\u0001\u0010rJ\u001a\u0010\u0083\u0001\u001a\u00020\u00002\u0007\u0010\u0082\u0001\u001a\u000202H\u0016¢\u0006\u0005\b\u0083\u0001\u0010rJ\u001a\u0010\u0085\u0001\u001a\u00020\u00002\u0007\u0010\u0084\u0001\u001a\u000202H\u0016¢\u0006\u0005\b\u0085\u0001\u0010rJ\u001a\u0010\u0086\u0001\u001a\u00020\u00002\u0007\u0010\u0084\u0001\u001a\u000202H\u0016¢\u0006\u0005\b\u0086\u0001\u0010rJ\u001b\u0010\u0088\u0001\u001a\u00020\u00002\u0007\u0010\u0087\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001b\u0010\u008a\u0001\u001a\u00020\u00002\u0007\u0010\u0087\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u0089\u0001J\u001b\u0010\u008b\u0001\u001a\u00020\u00002\u0007\u0010\u0087\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u0089\u0001J\u001c\u0010\u008e\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u008c\u0001\u001a\u000202H\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J!\u0010\u0090\u0001\u001a\u00020\r2\u0006\u0010w\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0090\u0001\u0010FJ \u0010`\u001a\u00020\t2\u0006\u0010D\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0005\b`\u0010\u0091\u0001J\u001b\u0010\u0092\u0001\u001a\u00020\t2\u0007\u0010\u0080\u0001\u001a\u00020)H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J-\u0010\u0096\u0001\u001a\u00020\t2\u0007\u0010\u0080\u0001\u001a\u00020)2\u0007\u0010\u0094\u0001\u001a\u00020\t2\u0007\u0010\u0095\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001b\u0010\u0099\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u00020;H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J$\u0010\u009b\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u00020;2\u0007\u0010\u0094\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001b\u0010\u0084\u0001\u001a\u00020\t2\u0007\u0010\u009d\u0001\u001a\u00020;H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u009a\u0001J$\u0010\u009e\u0001\u001a\u00020\t2\u0007\u0010\u009d\u0001\u001a\u00020;2\u0007\u0010\u0094\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009c\u0001J#\u0010\u009f\u0001\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u00020;H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J4\u0010¢\u0001\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u00020;2\u0007\u0010¡\u0001\u001a\u0002022\u0006\u0010\n\u001a\u000202H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0011\u0010¤\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b¤\u0001\u0010\u0006J\u0011\u0010¥\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b¥\u0001\u0010\u0018J\u0011\u0010¦\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b¦\u0001\u0010\u0006J\u0013\u0010¨\u0001\u001a\u00030§\u0001H\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001f\u0010¬\u0001\u001a\u00020\u000b2\n\u0010«\u0001\u001a\u0005\u0018\u00010ª\u0001H\u0096\u0002¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0011\u0010®\u0001\u001a\u000202H\u0016¢\u0006\u0005\b®\u0001\u00104J\u0011\u0010¯\u0001\u001a\u00020JH\u0016¢\u0006\u0005\b¯\u0001\u0010LJ\u000f\u0010°\u0001\u001a\u00020\u0000¢\u0006\u0005\b°\u0001\u0010\u0011J\u0011\u0010±\u0001\u001a\u00020\u0000H\u0016¢\u0006\u0005\b±\u0001\u0010\u0011J\u000f\u0010²\u0001\u001a\u00020;¢\u0006\u0005\b²\u0001\u0010=J\u0018\u0010³\u0001\u001a\u00020;2\u0006\u0010\n\u001a\u000202¢\u0006\u0006\b³\u0001\u0010´\u0001J\u001f\u0010·\u0001\u001a\u00030µ\u00012\n\b\u0002\u0010¶\u0001\u001a\u00030µ\u0001H\u0007¢\u0006\u0006\b·\u0001\u0010¸\u0001R\u001c\u0010»\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R0\u0010½\u0001\u001a\u00020\t2\u0007\u0010¼\u0001\u001a\u00020\t8G@@X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0080\u0001\u0010\u0096\u0001\u001a\u0005\b½\u0001\u0010(\"\u0005\b¾\u0001\u0010\u001aR\u0016\u0010À\u0001\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010\u0011¨\u0006Â\u0001"}, d2 = {"Lokio/Buffer;", "Lokio/BufferedSource;", "Lokio/BufferedSink;", "", "Ljava/nio/channels/ByteChannel;", "<init>", "()V", "Ljava/io/InputStream;", "input", "", "byteCount", "", "forever", "", "a0", "(Ljava/io/InputStream;JZ)V", "f0", "()Lokio/Buffer;", "Ljava/io/OutputStream;", "S0", "()Ljava/io/OutputStream;", "y", "t", "I0", "()Z", "A0", "(J)V", "request", "(J)Z", "peek", "()Lokio/BufferedSource;", "V0", "()Ljava/io/InputStream;", "out", "offset", "r", "(Lokio/Buffer;JJ)Lokio/Buffer;", "X", "(Ljava/io/InputStream;)Lokio/Buffer;", "n", "()J", "", "readByte", "()B", "pos", "B", "(J)B", "", "readShort", "()S", "", "readInt", "()I", "readLong", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "N0", "C", "J0", "c0", "Lokio/ByteString;", ExifInterface.LATITUDE_SOUTH, "()Lokio/ByteString;", "F", "(J)Lokio/ByteString;", "Lokio/Options;", "options", "W0", "(Lokio/Options;)I", "sink", "k0", "(Lokio/Buffer;J)V", "Lokio/Sink;", "Y", "(Lokio/Sink;)J", "", "i0", "()Ljava/lang/String;", ExifInterface.LONGITUDE_EAST, "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "Q", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "h0", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "w", "t0", "limit", "m0", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()[B", "u0", "(J)[B", "readFully", "([B)V", "read", "([BII)I", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)I", CmcdData.STREAM_TYPE_LIVE, "skip", "byteString", "E0", "(Lokio/ByteString;)Lokio/Buffer;", TypedValues.Custom.S_STRING, "c1", "(Ljava/lang/String;)Lokio/Buffer;", "beginIndex", "endIndex", "d1", "(Ljava/lang/String;II)Lokio/Buffer;", "codePoint", "e1", "(I)Lokio/Buffer;", "b1", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/Buffer;", "a1", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/Buffer;", "source", "F0", "([B)Lokio/Buffer;", "K0", "([BII)Lokio/Buffer;", "write", "Lokio/Source;", "r0", "(Lokio/Source;)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "M0", CmcdData.STREAMING_FORMAT_SS, "Z0", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "R0", "U0", "v", "Y0", "(J)Lokio/Buffer;", "O0", "P0", "minimumCapacity", "Lokio/Segment;", "D0", "(I)Lokio/Segment;", "p0", "(Lokio/Buffer;J)J", "D", "(B)J", "fromIndex", "toIndex", "J", "(BJJ)J", "bytes", "f", "(Lokio/ByteString;)J", "K", "(Lokio/ByteString;J)J", "targetBytes", "M", "x", "(JLokio/ByteString;)Z", "bytesOffset", "O", "(JLokio/ByteString;II)Z", "flush", "isOpen", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Lokio/Timeout;", "timeout", "()Lokio/Timeout;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, CampaignEx.JSON_KEY_AD_Q, CmcdData.OBJECT_TYPE_MANIFEST, "B0", "C0", "(I)Lokio/ByteString;", "Lokio/Buffer$UnsafeCursor;", "unsafeCursor", "U", "(Lokio/Buffer$UnsafeCursor;)Lokio/Buffer$UnsafeCursor;", "a", "Lokio/Segment;", "head", "<set-?>", "size", "w0", "getBuffer", "buffer", "UnsafeCursor", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Segment f97254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f97255b;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010&¨\u0006*"}, d2 = {"Lokio/Buffer$UnsafeCursor;", "Ljava/io/Closeable;", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_HLS, "()I", "", "offset", CampaignEx.JSON_KEY_AD_K, "(J)I", "newSize", "j", "(J)J", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Lokio/Buffer;", "a", "Lokio/Buffer;", "buffer", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "readWrite", "Lokio/Segment;", "c", "Lokio/Segment;", "d", "()Lokio/Segment;", CmcdData.STREAM_TYPE_LIVE, "(Lokio/Segment;)V", "segment", "J", "", "e", "[B", "data", "f", "I", "start", "g", "end", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension
    public static final class UnsafeCursor implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Buffer f97256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f97257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Segment f97258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f97259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f97260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f97261f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f97262g;

        public UnsafeCursor() {
            this.f97259d = -1;
            this.f97261f = -1;
            this.f97262g = -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f97256a == null) goto L7;
            this.f97256a = null;
            l(null);
            this.f97259d = -1;
            this.f97260e = null;
            this.f97261f = -1;
            this.f97262g = -1;
            return;
        L7:
            throw new IllegalStateException("not attached to a buffer");
        }

        public final Segment d() {
            return this.f97258c;
        }

        public final int h() {
            long r3 = this.f97259d;
            Buffer r4 = this.f97256a;
            Intrinsics.e(r4);
            if (r3 == r4.size()) goto L11;
            long r5 = this.f97259d;
            if (r5 != (-1)) goto L9;
            long r6 = 0;
        L8:
            return k(r6);
        L9:
            r6 = r5 + ((long) (this.f97262g - this.f97261f));
            goto L8
        L11:
            throw new IllegalStateException("no more bytes");
        }

        public final long j(long r14) {
            Buffer r3 = this.f97256a;
            if (r3 == null) goto L32;
            if (this.f97257b == false) goto L30;
            long r4 = r3.size();
            if (r14 <= r4) goto L9;
            if (r14 <= r4) goto L27;
            long r6 = r14 - r4;
            boolean r8 = true;
        L23:
            if (r6 <= 0) goto L27;
            Segment r9 = r3.D0(1);
            int r10 = (int) Math.min(r6, 8192 - r9.f97373c);
            r9.f97373c += r10;
            r6 = r6 - ((long) r10);
            if (r8 == false) goto L23;
            l(r9);
            this.f97259d = r4;
            this.f97260e = r9.f97371a;
            int r11 = r9.f97373c;
            this.f97261f = r11 - r10;
            this.f97262g = r11;
            r8 = false;
        L27:
            r3.w0(r14);
            return r4;
        L9:
            if (r14 < 0) goto L19;
            long r7 = r4 - r14;
        L12:
            if (r7 <= 0) goto L17;
            Segment r5 = r3.f97254a;
            Intrinsics.e(r5);
            Segment r12 = r5.f97377g;
            Intrinsics.e(r12);
            int r13 = r12.f97373c;
            long r15 = r13 - r12.f97372b;
            if (r15 > r7) goto L16;
            r3.f97254a = r12.b();
            SegmentPool.b(r12);
            r7 = r7 - r15;
            goto L12
        L16:
            r12.f97373c = r13 - ((int) r7);
        L17:
            l(null);
            this.f97259d = r14;
            this.f97260e = null;
            this.f97261f = -1;
            this.f97262g = -1;
            goto L27
        L19:
            throw new IllegalArgumentException(("newSize < 0: " + r14).toString());
        L30:
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        L32:
            throw new IllegalStateException("not attached to a buffer");
        }

        public final int k(long r12) {
            Buffer r3 = this.f97256a;
            if (r3 == null) goto L43;
            if (r12 < (-1)) goto L41;
            if (r12 > r3.size()) goto L41;
            if (r12 != (-1)) goto L10;
        L38:
            l(null);
            this.f97259d = r12;
            this.f97260e = null;
            this.f97261f = -1;
            this.f97262g = -1;
            return -1;
        L10:
            if (r12 == r3.size()) goto L38;
            long r4 = r3.size();
            Segment r5 = r3.f97254a;
            long r6 = 0;
            if (d() == null) goto L18;
            long r7 = this.f97259d;
            int r8 = this.f97261f;
            Segment r9 = d();
            Intrinsics.e(r9);
            long r10 = r7 - ((long) (r8 - r9.f97372b));
            if (r10 <= r12) goto L17;
            Segment r11 = r5;
            r5 = d();
            r4 = r10;
        L20:
            if ((r4 - r12) <= (r12 - r6)) goto L25;
        L21:
            Intrinsics.e(r11);
            int r13 = r11.f97373c;
            int r14 = r11.f97372b;
            if (r12 < (((long) (r13 - r14)) + r6)) goto L29;
            r6 = r6 + ((long) (r13 - r14));
            r11 = r11.f97376f;
        L29:
            if (this.f97257b == false) goto L36;
            Intrinsics.e(r11);
            if (r11.f97374d == false) goto L36;
            Segment r15 = r11.f();
            if (r3.f97254a != r11) goto L35;
            r3.f97254a = r15;
        L35:
            r11 = r11.c(r15);
            Segment r16 = r11.f97377g;
            Intrinsics.e(r16);
            r16.b();
        L36:
            l(r11);
            this.f97259d = r12;
            Intrinsics.e(r11);
            this.f97260e = r11.f97371a;
            int r17 = r11.f97372b + ((int) (r12 - r6));
            this.f97261f = r17;
            int r18 = r11.f97373c;
            this.f97262g = r18;
            return r18 - r17;
        L25:
            if (r4 <= r12) goto L27;
            Intrinsics.e(r5);
            r5 = r5.f97377g;
            Intrinsics.e(r5);
            r4 = r4 - ((long) (r5.f97373c - r5.f97372b));
            goto L25
        L27:
            r6 = r4;
            r11 = r5;
            goto L29
        L17:
            r11 = d();
            r6 = r10;
            goto L20
        L18:
            r11 = r5;
        L41:
            throw new ArrayIndexOutOfBoundsException("offset=" + r12 + " > size=" + r3.size());
        L43:
            throw new IllegalStateException("not attached to a buffer");
        }

        public final void l(Segment r3) {
            this.f97258c = r3;
        }
    }

    public Buffer() {
    }

    public static /* synthetic */ UnsafeCursor V(Buffer r3, UnsafeCursor r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = SegmentedByteString.d();
    L6:
        return r3.U(r4);
    }

    private final void a0(InputStream r5, long r6, boolean r8) {
    L3:
        if (r6 > 0) goto L5;
        if (r8 == true) goto L5;
        return;
    L5:
        Segment r3 = D0(1);
        int r4 = r5.read(r3.f97371a, r3.f97373c, (int) Math.min(r6, 8192 - r3.f97373c));
        if (r4 == (-1)) goto L8;
        r3.f97373c += r4;
        long r7 = r4;
        this.f97255b += r7;
        r6 = r6 - r7;
        goto L3
    L8:
        if (r3.f97372b != r3.f97373c) goto L10;
        this.f97254a = r3.b();
        SegmentPool.b(r3);
    L10:
        if (r8 == false) goto L13;
        return;
    L13:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public short A() {
        return SegmentedByteString.j(readShort());
    }

    @Override // okio.BufferedSource
    public void A0(long r3) {
        if (this.f97255b < r3) goto L6;
        return;
    L6:
        throw new EOFException();
    }

    public final byte B(long r7) {
        SegmentedByteString.b(size(), r7, 1);
        Segment r8 = this.f97254a;
        if (r8 != null) goto L5;
        Intrinsics.e(null);
        throw null;
    L5:
        if ((size() - r7) >= r7) goto L12;
        long r3 = size();
    L8:
        if (r3 <= r7) goto L10;
        r8 = r8.f97377g;
        Intrinsics.e(r8);
        r3 = r3 - ((long) (r8.f97373c - r8.f97372b));
        goto L8
    L10:
        Intrinsics.e(r8);
        return r8.f97371a[(int) ((((long) r8.f97372b) + r7) - r3)];
    L12:
        long r4 = 0;
    L13:
        long r5 = ((long) (r8.f97373c - r8.f97372b)) + r4;
        if (r5 > r7) goto L16;
        r8 = r8.f97376f;
        Intrinsics.e(r8);
        r4 = r5;
        goto L13
    L16:
        Intrinsics.e(r8);
        return r8.f97371a[(int) ((((long) r8.f97372b) + r7) - r4)];
    }

    public final ByteString B0() {
        if (size() > 2147483647L) goto L7;
        return C0((int) size());
    L7:
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    @Override // okio.BufferedSource
    public long C() {
        return SegmentedByteString.i(readLong());
    }

    public final ByteString C0(int r9) {
        if (r9 == 0) goto L4;
        SegmentedByteString.b(size(), 0, r9);
        Segment r3 = this.f97254a;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L6:
        if (r5 >= r9) goto L12;
        Intrinsics.e(r3);
        int r7 = r3.f97373c;
        int r8 = r3.f97372b;
        if (r7 == r8) goto L11;
        r5 = r5 + (r7 - r8);
        r6 = r6 + 1;
        r3 = r3.f97376f;
        goto L6
    L11:
        throw new AssertionError("s.limit == s.pos");
    L12:
        byte[][] r10 = new byte[r6][];
        int[] r11 = new int[r6 * 2];
        Segment r12 = this.f97254a;
        int r13 = 0;
    L13:
        if (r4 >= r9) goto L16;
        Intrinsics.e(r12);
        r10[r13] = r12.f97371a;
        r4 = r4 + (r12.f97373c - r12.f97372b);
        r11[r13] = Math.min(r4, r9);
        r11[r13 + r6] = r12.f97372b;
        r12.f97374d = true;
        r13 = r13 + 1;
        r12 = r12.f97376f;
        goto L13
    L16:
        return new C3590SegmentedByteString(r10, r11);
    L4:
        return ByteString.f97266e;
    }

    public long D(byte r7) {
        return J(r7, 0, Long.MAX_VALUE);
    }

    public final Segment D0(int r4) {
        if (r4 < 1) goto L19;
        if (r4 > 8192) goto L19;
        Segment r3 = this.f97254a;
        if (r3 != null) goto L10;
        Segment r5 = SegmentPool.c();
        this.f97254a = r5;
        r5.f97377g = r5;
        r5.f97376f = r5;
        return r5;
    L10:
        Intrinsics.e(r3);
        Segment r6 = r3.f97377g;
        Intrinsics.e(r6);
        if ((r6.f97373c + r4) > 8192) goto L17;
        if (r6.f97375e == false) goto L17;
        return r6;
    L17:
        return r6.c(SegmentPool.c());
    L19:
        throw new IllegalArgumentException("unexpected capacity");
    }

    @Override // okio.BufferedSource
    public String E(long r3) {
        return h0(r3, Charsets.f90872b);
    }

    public Buffer E0(ByteString r3) {
        Intrinsics.h(r3, "byteString");
        r3.Z(this, 0, r3.Q());
        return this;
    }

    @Override // okio.BufferedSource
    public ByteString F(long r3) {
        if (r3 < 0) goto L17;
        if (r3 > 2147483647L) goto L17;
        if (size() < r3) goto L15;
        if (r3 < 4096) goto L13;
        ByteString r4 = C0((int) r3);
        skip(r3);
        return r4;
    L13:
        return new ByteString(u0(r3));
    L15:
        throw new EOFException();
    L17:
        throw new IllegalArgumentException(("byteCount: " + r3).toString());
    }

    public Buffer F0(byte[] r3) {
        Intrinsics.h(r3, "source");
        return K0(r3, 0, r3.length);
    }

    @Override // okio.BufferedSource
    public byte[] G() {
        return u0(size());
    }

    @Override // okio.BufferedSource
    public boolean I0() {
        if (this.f97255b != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public long J(byte r11, long r12, long r14) {
        long r3 = 0;
        if (0 > r12) goto L46;
        if (r12 > r14) goto L46;
        if (r14 <= size()) goto L10;
        r14 = size();
    L10:
        if (r12 != r14) goto L12;
        return -1;
    L12:
        Segment r4 = this.f97254a;
        if (r4 != null) goto L16;
        return -1;
    L16:
        if ((size() - r12) >= r12) goto L32;
        r3 = size();
    L19:
        if (r3 <= r12) goto L22;
        r4 = r4.f97377g;
        Intrinsics.e(r4);
        r3 = r3 - ((long) (r4.f97373c - r4.f97372b));
    L22:
        if (r3 >= r14) goto L31;
        byte[] r5 = r4.f97371a;
        int r6 = (int) Math.min(r4.f97373c, (((long) r4.f97372b) + r14) - r3);
        int r13 = (int) ((((long) r4.f97372b) + r12) - r3);
    L24:
        if (r13 >= r6) goto L30;
        if (r5[r13] == r11) goto L28;
        r13 = r13 + 1;
    L28:
        return ((long) (r13 - r4.f97372b)) + r3;
    L30:
        r3 = r3 + ((long) (r4.f97373c - r4.f97372b));
        r4 = r4.f97376f;
        Intrinsics.e(r4);
        r12 = r3;
        goto L22
    L31:
        return -1;
    L32:
        long r7 = ((long) (r4.f97373c - r4.f97372b)) + r3;
        if (r7 > r12) goto L36;
        r4 = r4.f97376f;
        Intrinsics.e(r4);
        r3 = r7;
    L36:
        if (r3 >= r14) goto L44;
        byte[] r8 = r4.f97371a;
        int r9 = (int) Math.min(r4.f97373c, (((long) r4.f97372b) + r14) - r3);
        r13 = (int) ((((long) r4.f97372b) + r12) - r3);
    L38:
        if (r13 >= r9) goto L43;
        if (r8[r13] == r11) goto L28;
        r13 = r13 + 1;
        goto L38
    L43:
        r3 = r3 + ((long) (r4.f97373c - r4.f97372b));
        r4 = r4.f97376f;
        Intrinsics.e(r4);
        r12 = r3;
        goto L36
    L44:
        return -1;
    L46:
        throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + r12 + " toIndex=" + r14).toString());
    }

    @Override // okio.BufferedSource
    public long J0() {
        long r3 = 0;
        if (size() == 0) goto L58;
        int r4 = 0;
        boolean r5 = false;
        long r8 = 0;
        long r6 = -7;
        boolean r7 = false;
    L5:
        Segment r10 = this.f97254a;
        Intrinsics.e(r10);
        byte[] r11 = r10.f97371a;
        int r12 = r10.f97372b;
        int r13 = r10.f97373c;
    L6:
        if (r12 >= r13) goto L30;
        byte r15 = r11[r12];
        if (r15 >= 48) goto L10;
    L24:
        long r17 = r3;
        if (r15 != 45) goto L29;
        if (r4 != 0) goto L29;
        r6 = r6 - 1;
        r5 = true;
    L28:
        r12 = r12 + 1;
        r4 = r4 + 1;
        r3 = r17;
    L29:
        r7 = true;
    L31:
        if (r12 != r13) goto L33;
        this.f97254a = r10.b();
        SegmentPool.b(r10);
    L34:
        if (r7 == true) goto L39;
        if (this.f97254a == null) goto L39;
        r3 = r17;
    L39:
        w0(size() - ((long) r4));
        if (r5 == false) goto L42;
        int r14 = 2;
    L43:
        if (r4 < r14) goto L45;
        if (r5 == false) goto L56;
        return r8;
    L56:
        return -r8;
    L45:
        if (size() == r17) goto L52;
        if (r5 == false) goto L48;
        String r9 = "Expected a digit";
    L50:
        throw new NumberFormatException(r9 + " but was 0x" + SegmentedByteString.k(B(r17)));
    L48:
        r9 = "Expected a digit or '-'";
        goto L50
    L52:
        throw new EOFException();
    L42:
        r14 = 1;
        goto L43
    L33:
        r10.f97372b = r12;
        goto L34
    L10:
        if (r15 > 57) goto L24;
        int r16 = 48 - r15;
        if (r8 < (-922337203685477580L)) goto L19;
        r17 = r3;
        if (r8 == (-922337203685477580L)) goto L16;
    L18:
        r8 = (r8 * 10) + ((long) r16);
        goto L28
    L16:
        if (r16 >= r6) goto L18;
    L19:
        Buffer r18 = new Buffer().O0(r8).M0(r15);
        if (r5 == true) goto L23;
        r18.readByte();
    L23:
        throw new NumberFormatException("Number too large: " + r18.i0());
    L30:
        r17 = r3;
        goto L31
    L58:
        throw new EOFException();
    }

    public long K(ByteString r21, long r22) {
        long r3 = r22;
        Intrinsics.h(r21, "bytes");
        if (r21.Q() <= 0) goto L50;
        long r4 = 0;
        if (r3 < 0) goto L48;
        Segment r6 = this.f97254a;
        if (r6 != null) goto L10;
        return -1;
    L10:
        if ((size() - r3) >= r3) goto L30;
        r4 = size();
    L13:
        if (r4 <= r3) goto L15;
        r6 = r6.f97377g;
        Intrinsics.e(r6);
        r4 = r4 - ((long) (r6.f97373c - r6.f97372b));
        goto L13
    L15:
        byte[] r9 = r21.B();
        byte r12 = r9[0];
        int r5 = r21.Q();
        long r14 = (size() - ((long) r5)) + 1;
    L17:
        if (r4 >= r14) goto L28;
        byte[] r7 = r6.f97371a;
        long r18 = r14;
        int r8 = (int) Math.min(r6.f97373c, (((long) r6.f97372b) + r14) - r4);
        int r10 = (int) ((((long) r6.f97372b) + r3) - r4);
    L19:
        if (r10 >= r8) goto L27;
        if (r7[r10] != r12) goto L26;
        if (okio.internal.Buffer.c(r6, r10 + 1, r9, 1, r5) == false) goto L26;
    L25:
        return ((long) (r10 - r6.f97372b)) + r4;
    L26:
        r10 = r10 + 1;
        goto L19
    L27:
        r4 = r4 + ((long) (r6.f97373c - r6.f97372b));
        r6 = r6.f97376f;
        Intrinsics.e(r6);
        r3 = r4;
        r14 = r18;
        goto L17
    L28:
        return -1;
    L30:
        long r11 = ((long) (r6.f97373c - r6.f97372b)) + r4;
        if (r11 > r3) goto L33;
        r6 = r6.f97376f;
        Intrinsics.e(r6);
        r4 = r11;
        goto L30
    L33:
        byte[] r13 = r21.B();
        byte r15 = r13[0];
        int r16 = r21.Q();
        long r17 = (size() - ((long) r16)) + 1;
    L35:
        if (r4 >= r17) goto L46;
        byte[] r19 = r6.f97371a;
        int r110 = (int) Math.min(r6.f97373c, (((long) r6.f97372b) + r17) - r4);
        r10 = (int) ((((long) r6.f97372b) + r3) - r4);
    L37:
        if (r10 >= r110) goto L45;
        if (r19[r10] != r15) goto L44;
        if (okio.internal.Buffer.c(r6, r10 + 1, r13, 1, r16) == true) goto L25;
    L44:
        r10 = r10 + 1;
        goto L37
    L45:
        r4 = r4 + ((long) (r6.f97373c - r6.f97372b));
        r6 = r6.f97376f;
        Intrinsics.e(r6);
        r3 = r4;
        goto L35
    L46:
        return -1;
    L48:
        throw new IllegalArgumentException(("fromIndex < 0: " + r3).toString());
    L50:
        throw new IllegalArgumentException("bytes is empty");
    }

    public Buffer K0(byte[] r8, int r9, int r10) {
        Intrinsics.h(r8, "source");
        long r5 = r10;
        SegmentedByteString.b(r8.length, r9, r5);
        int r11 = r10 + r9;
    L3:
        if (r9 >= r11) goto L5;
        Segment r3 = D0(1);
        int r4 = Math.min(r11 - r9, 8192 - r3.f97373c);
        int r6 = r9 + r4;
        ArraysKt.i(r8, r3.f97371a, r3.f97373c, r9, r6);
        r3.f97373c += r4;
        r9 = r6;
        goto L3
    L5:
        w0(size() + r5);
        return this;
    }

    public long M(ByteString r12, long r13) {
        Intrinsics.h(r12, "targetBytes");
        long r3 = 0;
        if (r13 < 0) goto L74;
        Segment r4 = this.f97254a;
        if (r4 != null) goto L8;
        return -1;
    L8:
        if ((size() - r13) >= r13) goto L43;
        r3 = size();
    L11:
        if (r3 <= r13) goto L14;
        r4 = r4.f97377g;
        Intrinsics.e(r4);
        r3 = r3 - ((long) (r4.f97373c - r4.f97372b));
        goto L11
    L14:
        if (r12.Q() != 2) goto L29;
        byte r5 = r12.p(0);
        byte r14 = r12.p(1);
    L17:
        if (r3 >= size()) goto L42;
        byte[] r6 = r4.f97371a;
        int r15 = (int) ((((long) r4.f97372b) + r13) - r3);
        int r16 = r4.f97373c;
    L19:
        if (r15 >= r16) goto L28;
        byte r7 = r6[r15];
        if (r7 == r5) goto L25;
        if (r7 == r14) goto L25;
        r15 = r15 + 1;
    L25:
        int r17 = r4.f97372b;
    L27:
        return ((long) (r15 - r17)) + r3;
    L28:
        r3 = r3 + ((long) (r4.f97373c - r4.f97372b));
        r4 = r4.f97376f;
        Intrinsics.e(r4);
        r13 = r3;
    L42:
        return -1;
    L29:
        byte[] r18 = r12.B();
    L31:
        if (r3 >= size()) goto L42;
        byte[] r8 = r4.f97371a;
        r15 = (int) ((((long) r4.f97372b) + r13) - r3);
        int r19 = r4.f97373c;
    L33:
        if (r15 >= r19) goto L41;
        byte r9 = r8[r15];
        int r10 = r18.length;
        int r11 = 0;
    L35:
        if (r11 >= r10) goto L40;
        if (r9 == r18[r11]) goto L38;
        r11 = r11 + 1;
    L38:
        r17 = r4.f97372b;
        goto L27
    L40:
        r15 = r15 + 1;
        goto L33
    L41:
        r3 = r3 + ((long) (r4.f97373c - r4.f97372b));
        r4 = r4.f97376f;
        Intrinsics.e(r4);
        r13 = r3;
    L43:
        long r20 = ((long) (r4.f97373c - r4.f97372b)) + r3;
        if (r20 > r13) goto L47;
        r4 = r4.f97376f;
        Intrinsics.e(r4);
        r3 = r20;
        goto L43
    L47:
        if (r12.Q() != 2) goto L59;
        byte r21 = r12.p(0);
        byte r110 = r12.p(1);
    L50:
        if (r3 >= size()) goto L72;
        byte[] r22 = r4.f97371a;
        r15 = (int) ((((long) r4.f97372b) + r13) - r3);
        int r111 = r4.f97373c;
    L52:
        if (r15 >= r111) goto L58;
        byte r23 = r22[r15];
        if (r23 == r21) goto L25;
        if (r23 == r110) goto L25;
        r15 = r15 + 1;
        goto L52
    L58:
        r3 = r3 + ((long) (r4.f97373c - r4.f97372b));
        r4 = r4.f97376f;
        Intrinsics.e(r4);
        r13 = r3;
    L72:
        return -1;
    L59:
        byte[] r112 = r12.B();
    L61:
        if (r3 >= size()) goto L72;
        byte[] r24 = r4.f97371a;
        r15 = (int) ((((long) r4.f97372b) + r13) - r3);
        int r113 = r4.f97373c;
    L63:
        if (r15 >= r113) goto L71;
        byte r25 = r24[r15];
        int r26 = r112.length;
        int r27 = 0;
    L65:
        if (r27 >= r26) goto L70;
        if (r25 == r112[r27]) goto L38;
        r27 = r27 + 1;
        goto L65
    L70:
        r15 = r15 + 1;
        goto L63
    L71:
        r3 = r3 + ((long) (r4.f97373c - r4.f97372b));
        r4 = r4.f97376f;
        Intrinsics.e(r4);
        r13 = r3;
        goto L61
    L74:
        throw new IllegalArgumentException(("fromIndex < 0: " + r13).toString());
    }

    public Buffer M0(int r5) {
        Segment r3 = D0(1);
        byte[] r4 = r3.f97371a;
        int r6 = r3.f97373c;
        r3.f97373c = r6 + 1;
        r4[r6] = (byte) r5;
        w0(size() + 1);
        return this;
    }

    @Override // okio.BufferedSource
    public int N0() {
        return SegmentedByteString.h(readInt());
    }

    public boolean O(long r7, ByteString r9, int r10, int r11) {
        Intrinsics.h(r9, "bytes");
        if (r7 < 0) goto L19;
        if (r10 < 0) goto L19;
        if (r11 < 0) goto L19;
        if ((size() - r7) < r11) goto L19;
        if ((r9.Q() - r10) < r11) goto L19;
        int r3 = 0;
    L12:
        if (r3 >= r11) goto L17;
        if (B(((long) r3) + r7) != r9.p(r10 + r3)) goto L15;
        r3 = r3 + 1;
        goto L12
    L15:
        return false;
    L17:
        return true;
    L19:
        return false;
    }

    public Buffer O0(long r13) {
        if (r13 == 0) goto L5;
        int r3 = 1;
        if (r13 >= 0) goto L13;
        r13 = -r13;
        if (r13 < 0) goto L11;
        boolean r4 = true;
    L15:
        if (r13 >= 100000000) goto L39;
        if (r13 >= 10000) goto L29;
        if (r13 >= 100) goto L25;
        if (r13 < 10) goto L69;
        r3 = 2;
    L69:
        if (r4 == false) goto L71;
        r3 = r3 + 1;
    L71:
        Segment r5 = D0(r3);
        byte[] r6 = r5.f97371a;
        int r7 = r5.f97373c + r3;
    L73:
        if (r13 == 0) goto L75;
        long r8 = 10;
        r7 = r7 - 1;
        r6[r7] = okio.internal.Buffer.b()[(int) (r13 % r8)];
        r13 = r13 / r8;
        goto L73
    L75:
        if (r4 == false) goto L77;
        r6[r7 - 1] = 45;
    L77:
        r5.f97373c += r3;
        w0(size() + ((long) r3));
        return this;
    L25:
        if (r13 >= 1000) goto L27;
        r3 = 3;
        goto L69
    L27:
        r3 = 4;
        goto L69
    L29:
        if (r13 >= 1000000) goto L35;
        if (r13 >= SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) goto L33;
        r3 = 5;
        goto L69
    L33:
        r3 = 6;
        goto L69
    L35:
        if (r13 >= 10000000) goto L37;
        r3 = 7;
        goto L69
    L37:
        r3 = 8;
        goto L69
    L39:
        if (r13 >= 1000000000000L) goto L51;
        if (r13 >= 10000000000L) goto L47;
        if (r13 >= 1000000000) goto L45;
        r3 = 9;
        goto L69
    L45:
        r3 = 10;
        goto L69
    L47:
        if (r13 >= 100000000000L) goto L49;
        r3 = 11;
        goto L69
    L49:
        r3 = 12;
        goto L69
    L51:
        if (r13 >= 1000000000000000L) goto L60;
        if (r13 >= 10000000000000L) goto L56;
        r3 = 13;
        goto L69
    L56:
        if (r13 >= 100000000000000L) goto L58;
        r3 = 14;
        goto L69
    L58:
        r3 = 15;
        goto L69
    L60:
        if (r13 >= 100000000000000000L) goto L66;
        if (r13 >= 10000000000000000L) goto L64;
        r3 = 16;
        goto L69
    L64:
        r3 = 17;
        goto L69
    L66:
        if (r13 >= 1000000000000000000L) goto L68;
        r3 = 18;
        goto L69
    L68:
        r3 = 19;
        goto L69
    L11:
        return c1("-9223372036854775808");
    L13:
        r4 = false;
        goto L15
    L5:
        return M0(48);
    }

    public Buffer P0(long r13) {
        if (r13 == 0) goto L5;
        long r3 = (r13 >>> 1) | r13;
        long r4 = r3 | (r3 >>> 2);
        long r5 = r4 | (r4 >>> 4);
        long r6 = r5 | (r5 >>> 8);
        long r7 = r6 | (r6 >>> 16);
        long r8 = r7 | (r7 >>> 32);
        long r9 = r8 - ((r8 >>> 1) & 6148914691236517205L);
        long r10 = ((r9 >>> 2) & 3689348814741910323L) + (r9 & 3689348814741910323L);
        long r11 = ((r10 >>> 4) + r10) & 1085102592571150095L;
        long r12 = r11 + (r11 >>> 8);
        long r14 = r12 + (r12 >>> 16);
        int r15 = (int) ((((r14 & 63) + ((r14 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment r16 = D0(r15);
        byte[] r17 = r16.f97371a;
        int r18 = r16.f97373c;
        int r19 = (r18 + r15) - 1;
    L7:
        if (r19 < r18) goto L9;
        r17[r19] = okio.internal.Buffer.b()[(int) (15 & r13)];
        r13 = r13 >>> 4;
        r19 = r19 - 1;
        goto L7
    L9:
        r16.f97373c += r15;
        w0(size() + ((long) r15));
        return this;
    L5:
        return M0(48);
    }

    @Override // okio.BufferedSource
    public String Q(Charset r3) {
        Intrinsics.h(r3, "charset");
        return h0(this.f97255b, r3);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink R(long r3) {
        return P0(r3);
    }

    public Buffer R0(int r8) {
        Segment r3 = D0(4);
        byte[] r4 = r3.f97371a;
        int r5 = r3.f97373c;
        r4[r5] = (byte) ((r8 >>> 24) & 255);
        r4[r5 + 1] = (byte) ((r8 >>> 16) & 255);
        int r6 = r5 + 3;
        r4[r5 + 2] = (byte) ((r8 >>> 8) & 255);
        r4[r6] = (byte) (r8 & 255);
        r3.f97373c = r5 + 4;
        w0(size() + 4);
        return this;
    }

    @Override // okio.BufferedSource
    public ByteString S() {
        return F(size());
    }

    @Override // okio.BufferedSink
    public OutputStream S0() {
        return new Buffer$outputStream$1(this);
    }

    public final UnsafeCursor U(UnsafeCursor r3) {
        Intrinsics.h(r3, "unsafeCursor");
        return okio.internal.Buffer.a(this, r3);
    }

    public Buffer U0(int r3) {
        return R0(SegmentedByteString.h(r3));
    }

    @Override // okio.BufferedSource
    public InputStream V0() {
        return new Buffer$inputStream$1(this);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink W(ByteString r3) {
        return E0(r3);
    }

    @Override // okio.BufferedSource
    public int W0(Options r4) {
        Intrinsics.h(r4, "options");
        int r3 = okio.internal.Buffer.f(this, r4, false, 2, null);
        if (r3 != (-1)) goto L5;
        return -1;
    L5:
        skip(r4.i()[r3].Q());
        return r3;
    }

    public final Buffer X(InputStream r4) {
        Intrinsics.h(r4, "input");
        a0(r4, Long.MAX_VALUE, true);
        return this;
    }

    @Override // okio.BufferedSource
    public long Y(Sink r5) {
        Intrinsics.h(r5, "sink");
        long r3 = size();
        if (r3 <= 0) goto L5;
        r5.p0(this, r3);
    L5:
        return r3;
    }

    public Buffer Y0(long r12) {
        Segment r3 = D0(8);
        byte[] r4 = r3.f97371a;
        int r5 = r3.f97373c;
        r4[r5] = (byte) ((r12 >>> 56) & 255);
        r4[r5 + 1] = (byte) ((r12 >>> 48) & 255);
        r4[r5 + 2] = (byte) ((r12 >>> 40) & 255);
        r4[r5 + 3] = (byte) ((r12 >>> 32) & 255);
        r4[r5 + 4] = (byte) ((r12 >>> 24) & 255);
        r4[r5 + 5] = (byte) ((r12 >>> 16) & 255);
        r4[r5 + 6] = (byte) ((r12 >>> 8) & 255);
        r4[r5 + 7] = (byte) (r12 & 255);
        r3.f97373c = r5 + 8;
        w0(size() + 8);
        return this;
    }

    public Buffer Z0(int r7) {
        Segment r3 = D0(2);
        byte[] r4 = r3.f97371a;
        int r5 = r3.f97373c;
        int r6 = r5 + 1;
        r4[r5] = (byte) ((r7 >>> 8) & 255);
        r4[r6] = (byte) (r7 & 255);
        r3.f97373c = r5 + 2;
        w0(size() + 2);
        return this;
    }

    public Buffer a1(String r3, int r4, int r5, Charset r6) {
        Intrinsics.h(r3, TypedValues.Custom.S_STRING);
        Intrinsics.h(r6, "charset");
        if (r4 < 0) goto L18;
        if (r5 < r4) goto L16;
        if (r5 > r3.length()) goto L14;
        if (Intrinsics.c(r6, Charsets.f90872b) == true) goto L10;
        String r7 = r3.substring(r4, r5);
        Intrinsics.g(r7, "substring(...)");
        byte[] r8 = r7.getBytes(r6);
        Intrinsics.g(r8, "getBytes(...)");
        return K0(r8, 0, r8.length);
    L10:
        return d1(r3, r4, r5);
    L14:
        throw new IllegalArgumentException(("endIndex > string.length: " + r5 + " > " + r3.length()).toString());
    L16:
        throw new IllegalArgumentException(("endIndex < beginIndex: " + r5 + " < " + r4).toString());
    L18:
        throw new IllegalArgumentException(("beginIndex < 0: " + r4).toString());
    }

    public Buffer b1(String r3, Charset r4) {
        Intrinsics.h(r3, TypedValues.Custom.S_STRING);
        Intrinsics.h(r4, "charset");
        return a1(r3, 0, r3.length(), r4);
    }

    @Override // okio.BufferedSource
    public long c0() {
        if (size() == 0) goto L40;
        int r3 = 0;
        boolean r4 = false;
        long r5 = 0;
    L5:
        Segment r6 = this.f97254a;
        Intrinsics.e(r6);
        byte[] r7 = r6.f97371a;
        int r8 = r6.f97372b;
        int r9 = r6.f97373c;
    L6:
        if (r8 >= r9) goto L31;
        byte r10 = r7[r8];
        if (r10 < 48) goto L13;
        if (r10 > 57) goto L13;
        int r11 = r10 - 48;
    L23:
        if (((-1152921504606846976L) & r5) != 0) goto L26;
        r5 = (r5 << 4) | ((long) r11);
        r8 = r8 + 1;
        r3 = r3 + 1;
        goto L6
    L26:
        throw new NumberFormatException("Number too large: " + new Buffer().P0(r5).M0(r10).i0());
    L13:
        if (r10 < 97) goto L18;
        if (r10 > 102) goto L18;
        r11 = r10 - 87;
    L18:
        if (r10 < 65) goto L27;
        if (r10 > 70) goto L27;
        r11 = r10 - 55;
    L27:
        if (r3 == 0) goto L30;
        r4 = true;
        goto L31
    L30:
        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + SegmentedByteString.k(r10));
    L31:
        if (r8 != r9) goto L33;
        this.f97254a = r6.b();
        SegmentPool.b(r6);
    L34:
        if (r4 == true) goto L37;
        if (this.f97254a != null) goto L5;
    L37:
        w0(size() - ((long) r3));
        return r5;
    L33:
        r6.f97372b = r8;
        goto L34
    L40:
        throw new EOFException();
    }

    public Buffer c1(String r3) {
        Intrinsics.h(r3, TypedValues.Custom.S_STRING);
        return d1(r3, 0, r3.length());
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return m();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public Buffer d1(String r10, int r11, int r12) {
        Intrinsics.h(r10, TypedValues.Custom.S_STRING);
        if (r11 < 0) goto L45;
        if (r12 < r11) goto L43;
        if (r12 > r10.length()) goto L41;
    L7:
        if (r11 >= r12) goto L39;
        char r3 = r10.charAt(r11);
        if (r3 < 128) goto L10;
        if (r3 < 2048) goto L19;
        if (r3 < 55296) goto L38;
        if (r3 > 57343) goto L38;
        int r4 = r11 + 1;
        if (r4 >= r12) goto L29;
        char r5 = r10.charAt(r4);
    L31:
        if (r3 > 56319) goto L37;
        if (56320 > r5) goto L37;
        if (r5 >= 57344) goto L37;
        int r6 = (((r3 & 1023) << 10) | (r5 & 1023)) + 65536;
        Segment r7 = D0(4);
        byte[] r8 = r7.f97371a;
        int r9 = r7.f97373c;
        r8[r9] = (byte) ((r6 >> 18) | 240);
        r8[r9 + 1] = (byte) (((r6 >> 12) & 63) | 128);
        r8[r9 + 2] = (byte) (((r6 >> 6) & 63) | 128);
        r8[r9 + 3] = (byte) ((r6 & 63) | 128);
        r7.f97373c = r9 + 4;
        w0(size() + 4);
        r11 = r11 + 2;
    L37:
        M0(63);
        r11 = r4;
        goto L7
    L29:
        r5 = 0;
    L38:
        Segment r13 = D0(3);
        byte[] r14 = r13.f97371a;
        int r15 = r13.f97373c;
        r14[r15] = (byte) ((r3 >> '\f') | 224);
        r14[r15 + 1] = (byte) ((63 & (r3 >> 6)) | 128);
        r14[r15 + 2] = (byte) ((r3 & '?') | 128);
        r13.f97373c = r15 + 3;
        w0(size() + 3);
    L20:
        r11 = r11 + 1;
        goto L7
    L19:
        Segment r16 = D0(2);
        byte[] r17 = r16.f97371a;
        int r18 = r16.f97373c;
        r17[r18] = (byte) ((r3 >> 6) | 192);
        r17[r18 + 1] = (byte) ((r3 & '?') | 128);
        r16.f97373c = r18 + 2;
        w0(size() + 2);
        goto L20
    L10:
        Segment r19 = D0(1);
        byte[] r20 = r19.f97371a;
        int r21 = r19.f97373c - r11;
        int r22 = Math.min(r12, 8192 - r21);
        int r23 = r11 + 1;
        r20[r11 + r21] = (byte) r3;
    L11:
        r11 = r23;
        if (r11 >= r22) goto L16;
        char r24 = r10.charAt(r11);
        if (r24 >= 128) goto L16;
        r23 = r11 + 1;
        r20[r11 + r21] = (byte) r24;
    L16:
        int r25 = r19.f97373c;
        int r26 = (r21 + r11) - r25;
        r19.f97373c = r25 + r26;
        w0(size() + ((long) r26));
        goto L7
    L39:
        return this;
    L41:
        throw new IllegalArgumentException(("endIndex > string.length: " + r12 + " > " + r10.length()).toString());
    L43:
        throw new IllegalArgumentException(("endIndex < beginIndex: " + r12 + " < " + r11).toString());
    L45:
        throw new IllegalArgumentException(("beginIndex < 0: " + r11).toString());
    }

    public Buffer e1(int r9) {
        if (r9 >= 128) goto L7;
        M0(r9);
        return this;
    L7:
        if (r9 >= 2048) goto L11;
        Segment r3 = D0(2);
        byte[] r4 = r3.f97371a;
        int r5 = r3.f97373c;
        r4[r5] = (byte) ((r9 >> 6) | 192);
        r4[r5 + 1] = (byte) ((r9 & 63) | 128);
        r3.f97373c = r5 + 2;
        w0(size() + 2);
        return this;
    L11:
        if (55296 > r9) goto L17;
        if (r9 >= 57344) goto L17;
        M0(63);
        return this;
    L17:
        if (r9 >= 65536) goto L21;
        Segment r6 = D0(3);
        byte[] r7 = r6.f97371a;
        int r8 = r6.f97373c;
        r7[r8] = (byte) ((r9 >> 12) | 224);
        r7[r8 + 1] = (byte) (((r9 >> 6) & 63) | 128);
        r7[r8 + 2] = (byte) ((r9 & 63) | 128);
        r6.f97373c = r8 + 3;
        w0(size() + 3);
        return this;
    L21:
        if (r9 > 1114111) goto L25;
        Segment r10 = D0(4);
        byte[] r11 = r10.f97371a;
        int r12 = r10.f97373c;
        r11[r12] = (byte) ((r9 >> 18) | 240);
        r11[r12 + 1] = (byte) (((r9 >> 12) & 63) | 128);
        r11[r12 + 2] = (byte) (((r9 >> 6) & 63) | 128);
        r11[r12 + 3] = (byte) ((r9 & 63) | 128);
        r10.f97373c = r12 + 4;
        w0(size() + 4);
        return this;
    L25:
        throw new IllegalArgumentException("Unexpected code point: 0x" + SegmentedByteString.l(r9));
    }

    public boolean equals(Object r19) {
        if (this != r19) goto L6;
        return true;
    L6:
        if ((r19 instanceof Buffer) == true) goto L8;
        return false;
    L8:
        Buffer r3 = (Buffer) r19;
        if (size() == r3.size()) goto L12;
        return false;
    L12:
        if (size() != 0) goto L14;
        return true;
    L14:
        Segment r4 = this.f97254a;
        Intrinsics.e(r4);
        Segment r5 = r3.f97254a;
        Intrinsics.e(r5);
        int r6 = r4.f97372b;
        int r7 = r5.f97372b;
        long r9 = 0;
    L16:
        if (r9 >= size()) goto L31;
        long r11 = Math.min(r4.f97373c - r6, r5.f97373c - r7);
        long r13 = 0;
    L19:
        if (r13 >= r11) goto L25;
        int r16 = r6 + 1;
        int r17 = r7 + 1;
        if (r4.f97371a[r6] != r5.f97371a[r7]) goto L22;
        r13 = r13 + 1;
        r6 = r16;
        r7 = r17;
        goto L19
    L22:
        return false;
    L25:
        if (r6 != r4.f97373c) goto L28;
        r4 = r4.f97376f;
        Intrinsics.e(r4);
        r6 = r4.f97372b;
    L28:
        if (r7 != r5.f97373c) goto L30;
        r5 = r5.f97376f;
        Intrinsics.e(r5);
        r7 = r5.f97372b;
    L30:
        r9 = r9 + r11;
        goto L16
    L31:
        return true;
    }

    @Override // okio.BufferedSource
    public long f(ByteString r3) {
        Intrinsics.h(r3, "bytes");
        return K(r3, 0);
    }

    @Override // okio.BufferedSource
    public Buffer f0() {
        return this;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink g0() {
        return t();
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public Buffer getBuffer() {
        return this;
    }

    public String h0(long r7, Charset r9) {
        Intrinsics.h(r9, "charset");
        if (r7 < 0) goto L22;
        if (r7 > 2147483647L) goto L22;
        if (this.f97255b < r7) goto L20;
        if (r7 != 0) goto L11;
        return "";
    L11:
        Segment r3 = this.f97254a;
        Intrinsics.e(r3);
        int r4 = r3.f97372b;
        if ((((long) r4) + r7) > r3.f97373c) goto L14;
        int r5 = (int) r7;
        String r6 = new String(r3.f97371a, r4, r5, r9);
        int r10 = r3.f97372b + r5;
        r3.f97372b = r10;
        this.f97255b -= r7;
        if (r10 != r3.f97373c) goto L18;
        this.f97254a = r3.b();
        SegmentPool.b(r3);
    L18:
        return r6;
    L14:
        return new String(u0(r7), r9);
    L20:
        throw new EOFException();
    L22:
        throw new IllegalArgumentException(("byteCount: " + r7).toString());
    }

    public int hashCode() {
        Segment r3 = this.f97254a;
        if (r3 != null) goto L6;
        return 0;
    L6:
        int r4 = 1;
    L7:
        int r5 = r3.f97372b;
        int r6 = r3.f97373c;
    L8:
        if (r5 >= r6) goto L10;
        r4 = (r4 * 31) + r3.f97371a[r5];
        r5 = r5 + 1;
        goto L8
    L10:
        r3 = r3.f97376f;
        Intrinsics.e(r3);
        if (r3 != this.f97254a) goto L7;
        return r4;
    }

    @Override // okio.BufferedSource
    public long i(ByteString r3) {
        Intrinsics.h(r3, "targetBytes");
        return M(r3, 0);
    }

    public String i0() {
        return h0(this.f97255b, Charsets.f90872b);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // okio.BufferedSource
    public void k0(Buffer r3, long r4) {
        Intrinsics.h(r3, "sink");
        if (size() < r4) goto L6;
        r3.p0(this, r4);
        return;
    L6:
        r3.p0(this, size());
        throw new EOFException();
    }

    public final void l() {
        skip(size());
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink l0() {
        return y();
    }

    public Buffer m() {
        return q();
    }

    @Override // okio.BufferedSource
    public String m0(long r11) {
        if (r11 < 0) goto L23;
        long r3 = Long.MAX_VALUE;
        if (r11 != Long.MAX_VALUE) goto L7;
    L6:
        long r4 = r3;
        long r5 = J((byte) 10, 0, r4);
        if (r5 == (-1)) goto L13;
        return okio.internal.Buffer.d(this, r5);
    L13:
        if (r4 < size()) goto L15;
    L20:
        Buffer r6 = new Buffer();
        r(r6, 0, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), r11) + " content=" + r6.S().w() + 8230);
    L15:
        if (B(r4 - 1) != 13) goto L20;
        if (B(r4) != 10) goto L20;
        return okio.internal.Buffer.d(this, r4);
    L7:
        r3 = r11 + 1;
        goto L6
    L23:
        throw new IllegalArgumentException(("limit < 0: " + r11).toString());
    }

    public final long n() {
        long r3 = size();
        if (r3 != 0) goto L5;
        return 0;
    L5:
        Segment r4 = this.f97254a;
        Intrinsics.e(r4);
        Segment r5 = r4.f97377g;
        Intrinsics.e(r5);
        int r6 = r5.f97373c;
        if (r6 < 8192) goto L8;
        return r3;
    L8:
        if (r5.f97375e == true) goto L10;
        return r3;
    L10:
        return r3 - ((long) (r6 - r5.f97372b));
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink o(String r3, int r4, int r5) {
        return d1(r3, r4, r5);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink o0(String r3) {
        return c1(r3);
    }

    @Override // okio.Sink
    public void p0(Buffer r8, long r9) {
        Intrinsics.h(r8, "source");
        if (r8 == this) goto L32;
        SegmentedByteString.b(r8.size(), 0, r9);
    L6:
        if (r9 <= 0) goto L30;
        Segment r3 = r8.f97254a;
        Intrinsics.e(r3);
        int r4 = r3.f97373c;
        Segment r5 = r8.f97254a;
        Intrinsics.e(r5);
        if (r9 >= (r4 - r5.f97372b)) goto L25;
        Segment r6 = this.f97254a;
        if (r6 == null) goto L12;
        Intrinsics.e(r6);
        Segment r7 = r6.f97377g;
    L13:
        if (r7 != null) goto L15;
    L24:
        Segment r10 = r8.f97254a;
        Intrinsics.e(r10);
        r8.f97254a = r10.e((int) r9);
        goto L25
    L15:
        if (r7.f97375e == false) goto L24;
        long r11 = ((long) r7.f97373c) + r9;
        if (r7.f97374d == false) goto L19;
        int r12 = 0;
    L21:
        if ((r11 - ((long) r12)) > 8192) goto L24;
        Segment r13 = r8.f97254a;
        Intrinsics.e(r13);
        r13.g(r7, (int) r9);
        r8.w0(r8.size() - r9);
        w0(size() + r9);
        return;
    L19:
        r12 = r7.f97372b;
        goto L21
    L12:
        r7 = null;
    L25:
        Segment r14 = r8.f97254a;
        Intrinsics.e(r14);
        long r15 = r14.f97373c - r14.f97372b;
        r8.f97254a = r14.b();
        Segment r16 = this.f97254a;
        if (r16 != null) goto L28;
        this.f97254a = r14;
        r14.f97377g = r14;
        r14.f97376f = r14;
    L29:
        r8.w0(r8.size() - r15);
        w0(size() + r15);
        r9 = r9 - r15;
        goto L6
    L28:
        Intrinsics.e(r16);
        Segment r17 = r16.f97377g;
        Intrinsics.e(r17);
        r17.c(r14).a();
        goto L29
    L30:
        return;
    L32:
        throw new IllegalArgumentException("source == this");
    }

    @Override // okio.BufferedSource
    public BufferedSource peek() {
        return Okio.d(new PeekSource(this));
    }

    public final Buffer q() {
        Buffer r3 = new Buffer();
        if (size() != 0) goto L5;
        return r3;
    L5:
        Segment r4 = this.f97254a;
        Intrinsics.e(r4);
        Segment r5 = r4.d();
        r3.f97254a = r5;
        r5.f97377g = r5;
        r5.f97376f = r5;
        Segment r6 = r4.f97376f;
    L6:
        if (r6 == r4) goto L8;
        Segment r7 = r5.f97377g;
        Intrinsics.e(r7);
        Intrinsics.e(r6);
        r7.c(r6.d());
        r6 = r6.f97376f;
        goto L6
    L8:
        r3.w0(size());
        return r3;
    }

    public final Buffer r(Buffer r8, long r9, long r11) {
        Intrinsics.h(r8, "out");
        long r3 = r9;
        SegmentedByteString.b(size(), r3, r11);
        if (r11 == 0) goto L17;
        r8.w0(r8.size() + r11);
        Segment r12 = this.f97254a;
    L6:
        Intrinsics.e(r12);
        int r13 = r12.f97373c;
        int r4 = r12.f97372b;
        if (r3 < (r13 - r4)) goto L9;
        r3 = r3 - ((long) (r13 - r4));
        r12 = r12.f97376f;
        goto L6
    L9:
        Segment r5 = r12;
        long r14 = r11;
    L11:
        if (r14 <= 0) goto L17;
        Intrinsics.e(r5);
        Segment r6 = r5.d();
        int r7 = r6.f97372b + ((int) r3);
        r6.f97372b = r7;
        r6.f97373c = Math.min(r7 + ((int) r14), r6.f97373c);
        Segment r10 = r8.f97254a;
        if (r10 != null) goto L15;
        r6.f97377g = r6;
        r6.f97376f = r6;
        r8.f97254a = r6;
    L16:
        r14 = r14 - ((long) (r6.f97373c - r6.f97372b));
        r5 = r5.f97376f;
        r3 = 0;
        goto L11
    L15:
        Intrinsics.e(r10);
        Segment r15 = r10.f97377g;
        Intrinsics.e(r15);
        r15.c(r6);
    L17:
        return this;
    }

    @Override // okio.BufferedSink
    public long r0(Source r7) {
        Intrinsics.h(r7, "source");
        long r3 = 0;
    L3:
        long r4 = r7.read(this, 8192);
        if (r4 == (-1)) goto L6;
        r3 = r3 + r4;
        goto L3
    L6:
        return r3;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer r7) {
        Intrinsics.h(r7, "sink");
        Segment r3 = this.f97254a;
        if (r3 != null) goto L6;
        return -1;
    L6:
        int r4 = Math.min(r7.remaining(), r3.f97373c - r3.f97372b);
        r7.put(r3.f97371a, r3.f97372b, r4);
        int r8 = r3.f97372b + r4;
        r3.f97372b = r8;
        this.f97255b -= (long) r4;
        if (r8 != r3.f97373c) goto L9;
        this.f97254a = r3.b();
        SegmentPool.b(r3);
    L9:
        return r4;
    }

    @Override // okio.BufferedSource
    public byte readByte() {
        if (size() == 0) goto L11;
        Segment r3 = this.f97254a;
        Intrinsics.e(r3);
        int r4 = r3.f97372b;
        int r5 = r3.f97373c;
        int r6 = r4 + 1;
        byte r7 = r3.f97371a[r4];
        w0(size() - 1);
        if (r6 != r5) goto L8;
        this.f97254a = r3.b();
        SegmentPool.b(r3);
        return r7;
    L8:
        r3.f97372b = r6;
        return r7;
    L11:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public void readFully(byte[] r4) {
        Intrinsics.h(r4, "sink");
        int r3 = 0;
    L4:
        if (r3 >= r4.length) goto L10;
        int r5 = read(r4, r3, r4.length - r3);
        if (r5 == (-1)) goto L9;
        r3 = r3 + r5;
        goto L4
    L9:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public int readInt() {
        if (size() < 4) goto L15;
        Segment r3 = this.f97254a;
        Intrinsics.e(r3);
        int r4 = r3.f97372b;
        int r5 = r3.f97373c;
        if ((r5 - r4) < 4) goto L7;
        byte[] r6 = r3.f97371a;
        int r7 = ((r6[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((r6[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
        int r8 = r4 + 3;
        int r9 = r7 | ((r6[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int r10 = r4 + 4;
        int r11 = (r6[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r9;
        w0(size() - 4);
        if (r10 != r5) goto L12;
        this.f97254a = r3.b();
        SegmentPool.b(r3);
        return r11;
    L12:
        r3.f97372b = r10;
        return r11;
    L7:
        return ((((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L15:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public long readLong() {
        if (size() < 8) goto L15;
        Segment r3 = this.f97254a;
        Intrinsics.e(r3);
        int r4 = r3.f97372b;
        int r5 = r3.f97373c;
        if ((r5 - r4) < 8) goto L7;
        byte[] r6 = r3.f97371a;
        int r8 = r4 + 7;
        long r7 = (((((((((long) r6[r4]) & 255) << 56) | ((((long) r6[r4 + 1]) & 255) << 48)) | ((((long) r6[r4 + 2]) & 255) << 40)) | ((((long) r6[r4 + 3]) & 255) << 32)) | ((((long) r6[r4 + 4]) & 255) << 24)) | ((((long) r6[r4 + 5]) & 255) << 16)) | ((((long) r6[r4 + 6]) & 255) << 8);
        int r9 = r4 + 8;
        long r10 = r7 | (((long) r6[r8]) & 255);
        w0(size() - 8);
        if (r9 != r5) goto L12;
        this.f97254a = r3.b();
        SegmentPool.b(r3);
        return r10;
    L12:
        r3.f97372b = r9;
        return r10;
    L7:
        return ((((long) readInt()) & MuxerUtil.UNSIGNED_INT_MAX_VALUE) << 32) | (MuxerUtil.UNSIGNED_INT_MAX_VALUE & ((long) readInt()));
    L15:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public short readShort() {
        if (size() < 2) goto L15;
        Segment r3 = this.f97254a;
        Intrinsics.e(r3);
        int r4 = r3.f97372b;
        int r5 = r3.f97373c;
        if ((r5 - r4) < 2) goto L7;
        byte[] r6 = r3.f97371a;
        int r7 = r4 + 1;
        int r8 = (r6[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r9 = r4 + 2;
        int r10 = (r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r8;
        w0(size() - 2);
        if (r9 != r5) goto L11;
        this.f97254a = r3.b();
        SegmentPool.b(r3);
    L13:
        return (short) r10;
    L11:
        r3.f97372b = r9;
        goto L13
    L7:
        return (short) (((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    L15:
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public boolean request(long r3) {
        if (this.f97255b < r3) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink s(long r3) {
        return O0(r3);
    }

    public final long size() {
        return this.f97255b;
    }

    @Override // okio.BufferedSource
    public void skip(long r7) {
    L3:
        if (r7 <= 0) goto L11;
        Segment r3 = this.f97254a;
        if (r3 == null) goto L10;
        int r4 = (int) Math.min(r7, r3.f97373c - r3.f97372b);
        long r5 = r4;
        w0(size() - r5);
        r7 = r7 - r5;
        int r6 = r3.f97372b + r4;
        r3.f97372b = r6;
        if (r6 != r3.f97373c) goto L3;
        this.f97254a = r3.b();
        SegmentPool.b(r3);
        goto L3
    L10:
        throw new EOFException();
    }

    public Buffer t() {
        return this;
    }

    @Override // okio.BufferedSource
    public String t0() {
        return m0(Long.MAX_VALUE);
    }

    @Override // okio.Source
    public Timeout timeout() {
        return Timeout.f97395f;
    }

    public String toString() {
        return B0().toString();
    }

    @Override // okio.BufferedSource
    public byte[] u0(long r3) {
        if (r3 < 0) goto L13;
        if (r3 > 2147483647L) goto L13;
        if (size() < r3) goto L11;
        byte[] r4 = new byte[(int) r3];
        readFully(r4);
        return r4;
    L11:
        throw new EOFException();
    L13:
        throw new IllegalArgumentException(("byteCount: " + r3).toString());
    }

    @Override // okio.BufferedSource
    public String w() {
        long r3 = D((byte) 10);
        if (r3 == (-1)) goto L7;
        return okio.internal.Buffer.d(this, r3);
    L7:
        if (size() != 0) goto L9;
        return null;
    L9:
        return E(size());
    }

    public final void w0(long r3) {
        this.f97255b = r3;
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink write(byte[] r3) {
        return F0(r3);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeByte(int r3) {
        return M0(r3);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeInt(int r3) {
        return R0(r3);
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeShort(int r3) {
        return Z0(r3);
    }

    @Override // okio.BufferedSource
    public boolean x(long r8, ByteString r10) {
        Intrinsics.h(r10, "bytes");
        return O(r8, r10, 0, r10.Q());
    }

    public Buffer y() {
        return this;
    }

    @Override // okio.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink write(byte[] r3, int r4, int r5) {
        return K0(r3, r4, r5);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer r7) {
        Intrinsics.h(r7, "source");
        int r3 = r7.remaining();
        int r4 = r3;
    L3:
        if (r4 <= 0) goto L5;
        Segment r5 = D0(1);
        int r6 = Math.min(r4, 8192 - r5.f97373c);
        r7.get(r5.f97371a, r5.f97373c, r6);
        r4 = r4 - r6;
        r5.f97373c += r6;
        goto L3
    L5:
        this.f97255b += (long) r3;
        return r3;
    }

    public int read(byte[] r8, int r9, int r10) {
        Intrinsics.h(r8, "sink");
        SegmentedByteString.b(r8.length, r9, r10);
        Segment r3 = this.f97254a;
        if (r3 != null) goto L6;
        return -1;
    L6:
        int r11 = Math.min(r10, r3.f97373c - r3.f97372b);
        byte[] r4 = r3.f97371a;
        int r5 = r3.f97372b;
        ArraysKt.i(r4, r8, r9, r5, r5 + r11);
        r3.f97372b += r11;
        w0(size() - ((long) r11));
        if (r3.f97372b != r3.f97373c) goto L9;
        this.f97254a = r3.b();
        SegmentPool.b(r3);
    L9:
        return r11;
    }

    @Override // okio.Source
    public long read(Buffer r5, long r6) {
        Intrinsics.h(r5, "sink");
        if (r6 < 0) goto L14;
        if (size() != 0) goto L9;
        return -1;
    L9:
        if (r6 <= size()) goto L11;
        r6 = size();
    L11:
        r5.p0(this, r6);
        return r6;
    L14:
        throw new IllegalArgumentException(("byteCount < 0: " + r6).toString());
    }
}
