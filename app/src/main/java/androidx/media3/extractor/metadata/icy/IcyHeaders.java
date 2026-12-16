package androidx.media3.extractor.metadata.icy;

import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class IcyHeaders implements Metadata.Entry {
    public static final String REQUEST_HEADER_ENABLE_METADATA_NAME = "Icy-MetaData";
    public static final String REQUEST_HEADER_ENABLE_METADATA_VALUE = "1";
    private static final String RESPONSE_HEADER_BITRATE = "icy-br";
    private static final String RESPONSE_HEADER_GENRE = "icy-genre";
    private static final String RESPONSE_HEADER_METADATA_INTERVAL = "icy-metaint";
    private static final String RESPONSE_HEADER_NAME = "icy-name";
    private static final String RESPONSE_HEADER_PUB = "icy-pub";
    private static final String RESPONSE_HEADER_URL = "icy-url";
    private static final String TAG = "IcyHeaders";
    public final int bitrate;

    @Nullable
    public final String genre;
    public final boolean isPublic;
    public final int metadataInterval;

    @Nullable
    public final String name;

    @Nullable
    public final String url;

    public IcyHeaders(int r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, boolean r7, int r8) {
        if (r8 == (-1)) goto L7;
        if (r8 > 0) goto L7;
        boolean r9 = false;
    L8:
        Preconditions.d(r9);
        this.bitrate = r3;
        this.genre = r4;
        this.name = r5;
        this.url = r6;
        this.isPublic = r7;
        this.metadataInterval = r8;
        return;
    L7:
        r9 = true;
        goto L8
    }

    @Nullable
    public static IcyHeaders parse(Map<String, List<String>> r13) {
        List<String> r3 = r13.get(RESPONSE_HEADER_BITRATE);
        boolean r4 = true;
        int r5 = -1;
        if (r3 == null) goto L14;
        String r6 = r3.get(0);
        int r7 = Integer.parseInt(r6) * 1000;
        if (r7 <= 0) goto L55;
        boolean r8 = true;
    L11:
        int r9 = r7;
    L15:
        List<String> r10 = r13.get(RESPONSE_HEADER_GENRE);
        String r11 = null;
        IcyHeaders r12 = null;
        if (r10 == null) goto L19;
        r11 = r10.get(0);
        r8 = true;
    L19:
        List<String> r14 = r13.get(RESPONSE_HEADER_NAME);
        if (r14 == null) goto L22;
        String r15 = r14.get(0);
        r8 = true;
    L23:
        List<String> r16 = r13.get(RESPONSE_HEADER_URL);
        if (r16 == null) goto L26;
        String r17 = r16.get(0);
        r8 = true;
    L27:
        List<String> r18 = r13.get(RESPONSE_HEADER_PUB);
        if (r18 == null) goto L30;
        boolean r19 = r18.get(0).equals("1");
        r8 = true;
    L31:
        List<String> r110 = r13.get(RESPONSE_HEADER_METADATA_INTERVAL);
        if (r110 == null) goto L40;
        String r111 = r110.get(0);
        int r20 = Integer.parseInt(r111);     // Catch: NumberFormatException -> L47
        if (r20 <= 0) goto L49;
        r5 = r20;
    L39:
        r8 = r4;
        goto L40
    L49:
        Log.w(TAG, "Invalid metadata interval: " + r111);     // Catch: NumberFormatException -> L41
        r4 = r8;
    L41:
        r5 = r20;
    L42:
        Log.w(TAG, "Invalid metadata interval: " + r111);
    L40:
        int r112 = r5;
        if (r8 == false) goto L46;
        r12 = new IcyHeaders(r9, r11, r15, r17, r19, r112);
    L46:
        return r12;
    L30:
        r19 = false;
        goto L31
    L26:
        r17 = r11;
        goto L27
    L22:
        r15 = r11;
        goto L23
    L55:
        Log.w(TAG, "Invalid bitrate: " + r6);     // Catch: NumberFormatException -> L48
        r8 = false;
        r7 = -1;
    L13:
        Log.w(TAG, "Invalid bitrate header: " + r6);
        r8 = false;
    L12:
        r7 = -1;
        goto L13
    L14:
        r8 = false;
        r9 = -1;
        goto L15
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L23:
        return false;
    L8:
        if (IcyHeaders.class != r5.getClass()) goto L23;
        IcyHeaders r6 = (IcyHeaders) r5;
        if (this.bitrate != r6.bitrate) goto L23;
        if (Objects.equals(this.genre, r6.genre) == false) goto L23;
        if (Objects.equals(this.name, r6.name) == false) goto L23;
        if (Objects.equals(this.url, r6.url) == false) goto L23;
        if (this.isPublic != r6.isPublic) goto L23;
        if (this.metadataInterval != r6.metadataInterval) goto L23;
        return true;
    }

    public int hashCode() {
        int r3 = (527 + this.bitrate) * 31;
        String r4 = this.genre;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.hashCode();
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.name;
        if (r8 == null) goto L9;
        int r9 = r8.hashCode();
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.url;
        if (r11 == null) goto L14;
        r5 = r11.hashCode();
    L14:
        return ((((r10 + r5) * 31) + (this.isPublic ? 1 : 0)) * 31) + this.metadataInterval;
    L9:
        r9 = 0;
        goto L10
    L5:
        r6 = 0;
        goto L6
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void populateMediaMetadata(MediaMetadata.Builder r3) {
        String r4 = this.name;
        if (r4 == null) goto L5;
        r3.setStation(r4);
    L5:
        String r5 = this.genre;
        if (r5 == null) goto L9;
        r3.setGenre(r5);
        return;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.name + "\", genre=\"" + this.genre + "\", bitrate=" + this.bitrate + ", metadataInterval=" + this.metadataInterval;
    }
}
