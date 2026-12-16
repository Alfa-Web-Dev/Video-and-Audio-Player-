package okio;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.RequestConfiguration;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b \u0010\rJ\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H&¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020*2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020*H&¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\t2\u0006\u0010/\u001a\u000204H&¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0002072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u000107H&¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u000207H&¢\u0006\u0004\b<\u0010;J\u0017\u0010>\u001a\u0002072\u0006\u0010=\u001a\u00020\tH&¢\u0006\u0004\b>\u00109J\u0017\u0010A\u001a\u0002072\u0006\u0010@\u001a\u00020?H&¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\t2\u0006\u0010C\u001a\u00020!H&¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\t2\u0006\u0010F\u001a\u00020!H&¢\u0006\u0004\bG\u0010EJ\u001f\u0010I\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\t2\u0006\u0010C\u001a\u00020!H&¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0000H&¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH&¢\u0006\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0005\u0082\u0001\u0002\u0003Rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006SÀ\u0006\u0001"}, d2 = {"Lokio/BufferedSource;", "Lokio/Source;", "Ljava/nio/channels/ReadableByteChannel;", "Lokio/Buffer;", "f0", "()Lokio/Buffer;", "", "I0", "()Z", "", "byteCount", "", "A0", "(J)V", "request", "(J)Z", "", "readByte", "()B", "", "readShort", "()S", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "readInt", "()I", "N0", "readLong", "()J", "C", "J0", "c0", "skip", "Lokio/ByteString;", ExifInterface.LATITUDE_SOUTH, "()Lokio/ByteString;", "F", "(J)Lokio/ByteString;", "Lokio/Options;", "options", "W0", "(Lokio/Options;)I", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()[B", "u0", "(J)[B", "sink", "readFully", "([B)V", "k0", "(Lokio/Buffer;J)V", "Lokio/Sink;", "Y", "(Lokio/Sink;)J", "", ExifInterface.LONGITUDE_EAST, "(J)Ljava/lang/String;", "w", "()Ljava/lang/String;", "t0", "limit", "m0", "Ljava/nio/charset/Charset;", "charset", "Q", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "bytes", "f", "(Lokio/ByteString;)J", "targetBytes", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "offset", "x", "(JLokio/ByteString;)Z", "peek", "()Lokio/BufferedSource;", "Ljava/io/InputStream;", "V0", "()Ljava/io/InputStream;", "getBuffer", "buffer", "Lokio/RealBufferedSource;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface BufferedSource extends Source, ReadableByteChannel {
    short A();

    void A0(long r3);

    long C();

    String E(long r3);

    ByteString F(long r3);

    byte[] G();

    boolean I0();

    long J0();

    int N0();

    String Q(Charset r3);

    ByteString S();

    InputStream V0();

    int W0(Options r3);

    long Y(Sink r3);

    long c0();

    long f(ByteString r3);

    Buffer f0();

    Buffer getBuffer();

    long i(ByteString r3);

    void k0(Buffer r3, long r4);

    String m0(long r3);

    BufferedSource peek();

    byte readByte();

    void readFully(byte[] r3);

    int readInt();

    long readLong();

    short readShort();

    boolean request(long r3);

    void skip(long r3);

    String t0();

    byte[] u0(long r3);

    String w();

    boolean x(long r3, ByteString r4);
}
