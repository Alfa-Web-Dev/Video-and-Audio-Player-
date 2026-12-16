package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "MediaMetadataCreator")
@SafeParcelable.Reserved({1})
public class MediaMetadata extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MediaMetadata> CREATOR = null;

    @NonNull
    public static final String KEY_ALBUM_ARTIST = "com.google.android.gms.cast.metadata.ALBUM_ARTIST";

    @NonNull
    public static final String KEY_ALBUM_TITLE = "com.google.android.gms.cast.metadata.ALBUM_TITLE";

    @NonNull
    public static final String KEY_ARTIST = "com.google.android.gms.cast.metadata.ARTIST";

    @NonNull
    public static final String KEY_BOOK_TITLE = "com.google.android.gms.cast.metadata.BOOK_TITLE";

    @NonNull
    public static final String KEY_BROADCAST_DATE = "com.google.android.gms.cast.metadata.BROADCAST_DATE";

    @NonNull
    public static final String KEY_CHAPTER_NUMBER = "com.google.android.gms.cast.metadata.CHAPTER_NUMBER";

    @NonNull
    public static final String KEY_CHAPTER_TITLE = "com.google.android.gms.cast.metadata.CHAPTER_TITLE";

    @NonNull
    public static final String KEY_COMPOSER = "com.google.android.gms.cast.metadata.COMPOSER";

    @NonNull
    public static final String KEY_CREATION_DATE = "com.google.android.gms.cast.metadata.CREATION_DATE";

    @NonNull
    public static final String KEY_DISC_NUMBER = "com.google.android.gms.cast.metadata.DISC_NUMBER";

    @NonNull
    public static final String KEY_EPISODE_NUMBER = "com.google.android.gms.cast.metadata.EPISODE_NUMBER";

    @NonNull
    public static final String KEY_HEIGHT = "com.google.android.gms.cast.metadata.HEIGHT";

    @NonNull
    public static final String KEY_LOCATION_LATITUDE = "com.google.android.gms.cast.metadata.LOCATION_LATITUDE";

    @NonNull
    public static final String KEY_LOCATION_LONGITUDE = "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE";

    @NonNull
    public static final String KEY_LOCATION_NAME = "com.google.android.gms.cast.metadata.LOCATION_NAME";

    @NonNull
    public static final String KEY_QUEUE_ITEM_ID = "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID";

    @NonNull
    public static final String KEY_RELEASE_DATE = "com.google.android.gms.cast.metadata.RELEASE_DATE";

    @NonNull
    public static final String KEY_SEASON_NUMBER = "com.google.android.gms.cast.metadata.SEASON_NUMBER";

    @NonNull
    public static final String KEY_SECTION_DURATION = "com.google.android.gms.cast.metadata.SECTION_DURATION";

    @NonNull
    public static final String KEY_SECTION_START_ABSOLUTE_TIME = "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME";

    @NonNull
    public static final String KEY_SECTION_START_TIME_IN_CONTAINER = "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER";

    @NonNull
    public static final String KEY_SECTION_START_TIME_IN_MEDIA = "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA";

    @NonNull
    public static final String KEY_SERIES_TITLE = "com.google.android.gms.cast.metadata.SERIES_TITLE";

    @NonNull
    public static final String KEY_STUDIO = "com.google.android.gms.cast.metadata.STUDIO";

    @NonNull
    public static final String KEY_SUBTITLE = "com.google.android.gms.cast.metadata.SUBTITLE";

    @NonNull
    public static final String KEY_TITLE = "com.google.android.gms.cast.metadata.TITLE";

    @NonNull
    public static final String KEY_TRACK_NUMBER = "com.google.android.gms.cast.metadata.TRACK_NUMBER";

    @NonNull
    public static final String KEY_WIDTH = "com.google.android.gms.cast.metadata.WIDTH";
    public static final int MEDIA_TYPE_AUDIOBOOK_CHAPTER = 5;
    public static final int MEDIA_TYPE_GENERIC = 0;
    public static final int MEDIA_TYPE_MOVIE = 1;
    public static final int MEDIA_TYPE_MUSIC_TRACK = 3;
    public static final int MEDIA_TYPE_PHOTO = 4;
    public static final int MEDIA_TYPE_TV_SHOW = 2;
    public static final int MEDIA_TYPE_USER = 100;
    private static final String[] zzb = null;
    private static final zzcd zzc = null;

    @SafeParcelable.Field(id = 3)
    final Bundle zza;

    @SafeParcelable.Field(getter = "getImages", id = 2)
    private final List zzd;

    @SafeParcelable.Field(getter = "getMediaType", id = 4)
    private int zze;
    private final Writer zzf;

    @KeepForSdk
    public class Writer {
        final /* synthetic */ MediaMetadata zza;

        public Writer(MediaMetadata r3) {
            this.zza = r3;
        }

        @Nullable
        @KeepForSdk
        public Object getRawValue(@NonNull String r3) {
            return this.zza.zza.get(r3);
        }

        @KeepForSdk
        public void remove(@NonNull String r3) {
            this.zza.zza.remove(r3);
        }

        @KeepForSdk
        public void setMediaType(int r3) {
            MediaMetadata.zzb(this.zza, r3);
        }
    }

    static {
        zzb = new String[]{"none", "String", "int", "double", "ISO-8601 date String", "Time in milliseconds as long"};
        CREATOR = new zzce();
        zzcd r3 = new zzcd();
        r3.zzb(KEY_CREATION_DATE, "creationDateTime", 4);
        r3.zzb(KEY_RELEASE_DATE, "releaseDate", 4);
        r3.zzb(KEY_BROADCAST_DATE, "originalAirdate", 4);
        r3.zzb(KEY_TITLE, "title", 1);
        r3.zzb(KEY_SUBTITLE, MediaTrack.ROLE_SUBTITLE, 1);
        r3.zzb(KEY_ARTIST, "artist", 1);
        r3.zzb(KEY_ALBUM_ARTIST, "albumArtist", 1);
        r3.zzb(KEY_ALBUM_TITLE, "albumName", 1);
        r3.zzb(KEY_COMPOSER, "composer", 1);
        r3.zzb(KEY_DISC_NUMBER, "discNumber", 2);
        r3.zzb(KEY_TRACK_NUMBER, "trackNumber", 2);
        r3.zzb(KEY_SEASON_NUMBER, "season", 2);
        r3.zzb(KEY_EPISODE_NUMBER, "episode", 2);
        r3.zzb(KEY_SERIES_TITLE, "seriesTitle", 1);
        r3.zzb(KEY_STUDIO, "studio", 1);
        r3.zzb(KEY_WIDTH, "width", 2);
        r3.zzb(KEY_HEIGHT, "height", 2);
        r3.zzb(KEY_LOCATION_NAME, "location", 1);
        r3.zzb(KEY_LOCATION_LATITUDE, "latitude", 3);
        r3.zzb(KEY_LOCATION_LONGITUDE, "longitude", 3);
        r3.zzb(KEY_SECTION_DURATION, "sectionDuration", 5);
        r3.zzb(KEY_SECTION_START_TIME_IN_MEDIA, "sectionStartTimeInMedia", 5);
        r3.zzb(KEY_SECTION_START_ABSOLUTE_TIME, "sectionStartAbsoluteTime", 5);
        r3.zzb(KEY_SECTION_START_TIME_IN_CONTAINER, "sectionStartTimeInContainer", 5);
        r3.zzb(KEY_QUEUE_ITEM_ID, "queueItemId", 2);
        r3.zzb(KEY_BOOK_TITLE, "bookTitle", 1);
        r3.zzb(KEY_CHAPTER_NUMBER, "chapterNumber", 2);
        r3.zzb(KEY_CHAPTER_TITLE, "chapterTitle", 1);
        zzc = r3;
    }

    public MediaMetadata() {
        this(0);
    }

    @KeepForSdk
    public static int getTypeForKey(@NonNull String r3) throws IllegalArgumentException {
        if (TextUtils.isEmpty(r3) == true) goto L7;
        return zzc.zza(r3);
    L7:
        throw new IllegalArgumentException("null and empty keys are not allowed");
    }

    @KeepForSdk
    public static void throwIfWrongType(@NonNull String r3, int r4) throws IllegalArgumentException {
        if (TextUtils.isEmpty(r3) == true) goto L12;
        int r5 = zzc.zza(r3);
        if (r5 == r4) goto L10;
        if (r5 != 0) goto L9;
        return;
    L9:
        throw new IllegalArgumentException("Value for " + r3 + " must be a " + zzb[r4]);
    L10:
        return;
    L12:
        throw new IllegalArgumentException("null and empty keys are not allowed");
    }

    static /* bridge */ /* synthetic */ void zzb(MediaMetadata r3, int r4) {
        r3.zze = r4;
    }

    private final boolean zzd(Bundle r8, Bundle r9) {
        if (r8.size() == r9.size()) goto L5;
        return false;
    L5:
        Iterator<String> r3 = r8.keySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L24;
        String r4 = r3.next();
        Object r5 = r8.get(r4);
        Object r6 = r9.get(r4);
        if ((r5 instanceof Bundle) == true) goto L11;
    L16:
        if (r5 == null) goto L17;
        if (r5.equals(r6) == true) goto L7;
        return false;
    L17:
        if (r6 != null) goto L20;
        if (r9.containsKey(r4) == true) goto L7;
    L20:
        return false;
    L11:
        if ((r6 instanceof Bundle) == false) goto L16;
        if (zzd((Bundle) r5, (Bundle) r6) == true) goto L16;
        return false;
    L24:
        return true;
    }

    public void addImage(@NonNull WebImage r3) {
        this.zzd.add(r3);
    }

    public void clear() {
        this.zza.clear();
        this.zzd.clear();
    }

    public void clearImages() {
        this.zzd.clear();
    }

    public boolean containsKey(@NonNull String r3) {
        return this.zza.containsKey(r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof MediaMetadata) == true) goto L8;
        return false;
    L8:
        MediaMetadata r6 = (MediaMetadata) r5;
        if (zzd(this.zza, r6.zza) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.zzd.equals(r6.zzd) == false) goto L13;
        return true;
    }

    @Nullable
    public Calendar getDate(@NonNull String r3) {
        throwIfWrongType(r3, 4);
        String r4 = this.zza.getString(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return com.google.android.gms.cast.internal.media.zza.zzb(r4);
    }

    @Nullable
    public String getDateAsString(@NonNull String r3) {
        throwIfWrongType(r3, 4);
        return this.zza.getString(r3);
    }

    public double getDouble(@NonNull String r3) {
        throwIfWrongType(r3, 3);
        return this.zza.getDouble(r3);
    }

    @NonNull
    public List<WebImage> getImages() {
        return this.zzd;
    }

    public int getInt(@NonNull String r3) {
        throwIfWrongType(r3, 2);
        return this.zza.getInt(r3);
    }

    public int getMediaType() {
        return this.zze;
    }

    @Nullable
    public String getString(@NonNull String r3) {
        throwIfWrongType(r3, 1);
        return this.zza.getString(r3);
    }

    public long getTimeMillis(@NonNull String r3) {
        throwIfWrongType(r3, 5);
        return this.zza.getLong(r3);
    }

    @NonNull
    @KeepForSdk
    public Writer getWriter() {
        return this.zzf;
    }

    public boolean hasImages() {
        List r3 = this.zzd;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        Bundle r3 = this.zza;
        int r4 = 17;
        if (r3 == null) goto L13;
        Iterator<String> r5 = r3.keySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L13;
        String r6 = r5.next();
        Object r7 = this.zza.get(r6);
        int r8 = r4 * 31;
        if (r7 == null) goto L10;
        int r9 = r7.hashCode();
    L11:
        r4 = r8 + r9;
        goto L6
    L10:
        r9 = 0;
    L13:
        return (r4 * 31) + this.zzd.hashCode();
    }

    @NonNull
    public Set<String> keySet() {
        return this.zza.keySet();
    }

    public void putDate(@NonNull String r3, @NonNull Calendar r4) {
        throwIfWrongType(r3, 4);
        this.zza.putString(r3, com.google.android.gms.cast.internal.media.zza.zza(r4));
    }

    public void putDouble(@NonNull String r3, double r4) {
        throwIfWrongType(r3, 3);
        this.zza.putDouble(r3, r4);
    }

    public void putInt(@NonNull String r3, int r4) {
        throwIfWrongType(r3, 2);
        this.zza.putInt(r3, r4);
    }

    public void putString(@NonNull String r3, @NonNull String r4) {
        throwIfWrongType(r3, 1);
        this.zza.putString(r3, r4);
    }

    public void putTimeMillis(@NonNull String r3, long r4) {
        throwIfWrongType(r3, 5);
        this.zza.putLong(r3, r4);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 2, getImages(), false);
        SafeParcelWriter.writeBundle(r4, 3, this.zza, false);
        SafeParcelWriter.writeInt(r4, 4, getMediaType());
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @NonNull
    public final JSONObject zza() {
        JSONObject r3 = new JSONObject();
        r3.put("metadataType", this.zze);     // Catch: JSONException -> L58
    L4:
        JSONArray r4 = com.google.android.gms.cast.internal.media.zza.zzc(this.zzd);
        if (r4.length() != 0) goto L65;
    L7:
        ArrayList r5 = new ArrayList();
        int r6 = this.zze;
        if (r6 == 0) goto L20;
        if (r6 == 1) goto L19;
        if (r6 == 2) goto L18;
        if (r6 == 3) goto L17;
        if (r6 == 4) goto L16;
        if (r6 != 5) goto L21;
        Collections.addAll(r5, new String[]{KEY_CHAPTER_TITLE, KEY_CHAPTER_NUMBER, KEY_TITLE, KEY_BOOK_TITLE, KEY_SUBTITLE});
    L21:
        Collections.addAll(r5, new String[]{KEY_SECTION_DURATION, KEY_SECTION_START_TIME_IN_MEDIA, KEY_SECTION_START_ABSOLUTE_TIME, KEY_SECTION_START_TIME_IN_CONTAINER, KEY_QUEUE_ITEM_ID});
        Iterator r7 = r5.iterator();     // Catch: JSONException -> L60
    L24:
        if (r7.hasNext() == false) goto L42;
        String r8 = (String) r7.next();     // Catch: JSONException -> L60
        if (r8 == null) goto L24;
        if (this.zza.containsKey(r8) == false) goto L24;
        zzcd r9 = zzc;     // Catch: JSONException -> L60
        String r10 = r9.zzc(r8);     // Catch: JSONException -> L60
        if (r10 == null) goto L24;
        int r11 = r9.zza(r8);     // Catch: JSONException -> L60
        if (r11 == 1) goto L41;
        if (r11 != 2) goto L34;
        r3.put(r10, this.zza.getInt(r8));     // Catch: JSONException -> L60
        goto L24
    L34:
        if (r11 != 3) goto L35;
        r3.put(r10, this.zza.getDouble(r8));     // Catch: JSONException -> L60
        goto L24
    L35:
        if (r11 == 4) goto L41;
        if (r11 != 5) goto L24;
        r3.put(r10, CastUtils.millisecToSec(this.zza.getLong(r8)));     // Catch: JSONException -> L60
    L41:
        r3.put(r10, this.zza.getString(r8));     // Catch: JSONException -> L60
        goto L24
    L42:
        Iterator<String> r12 = this.zza.keySet().iterator();     // Catch: JSONException -> L60
    L43:
        if (r12.hasNext() == false) goto L57;
        String r13 = r12.next();     // Catch: JSONException -> L60
        if (r13.startsWith("com.google.") == true) goto L43;
        Object r14 = this.zza.get(r13);     // Catch: JSONException -> L60
        if ((r14 instanceof String) == true) goto L49;
        if ((r14 instanceof Integer) == true) goto L52;
        if ((r14 instanceof Double) == false) goto L43;
        r3.put(r13, r14);     // Catch: JSONException -> L60
        goto L43
    L52:
        r3.put(r13, r14);     // Catch: JSONException -> L60
        goto L43
    L49:
        r3.put(r13, r14);     // Catch: JSONException -> L60
    L57:
        return r3;
    L16:
        Collections.addAll(r5, new String[]{KEY_TITLE, KEY_ARTIST, KEY_LOCATION_NAME, KEY_LOCATION_LATITUDE, KEY_LOCATION_LONGITUDE, KEY_WIDTH, KEY_HEIGHT, KEY_CREATION_DATE});
        goto L21
    L17:
        Collections.addAll(r5, new String[]{KEY_TITLE, KEY_ARTIST, KEY_ALBUM_TITLE, KEY_ALBUM_ARTIST, KEY_COMPOSER, KEY_TRACK_NUMBER, KEY_DISC_NUMBER, KEY_RELEASE_DATE});
        goto L21
    L18:
        Collections.addAll(r5, new String[]{KEY_TITLE, KEY_SERIES_TITLE, KEY_SEASON_NUMBER, KEY_EPISODE_NUMBER, KEY_BROADCAST_DATE});
        goto L21
    L19:
        Collections.addAll(r5, new String[]{KEY_TITLE, KEY_STUDIO, KEY_SUBTITLE, KEY_RELEASE_DATE});
        goto L21
    L20:
        Collections.addAll(r5, new String[]{KEY_TITLE, KEY_ARTIST, KEY_SUBTITLE, KEY_RELEASE_DATE});
        goto L21
    L65:
        r3.put("images", r4);     // Catch: JSONException -> L59
        goto L7
    }

    public final void zzc(@NonNull JSONObject r20) {
        clear();
        this.zze = 0;
        this.zze = r20.getInt("metadataType");     // Catch: JSONException -> L69
    L4:
        JSONArray r3 = r20.optJSONArray("images");
        if (r3 == null) goto L7;
        com.google.android.gms.cast.internal.media.zza.zzd(this.zzd, r3);
    L7:
        ArrayList r4 = new ArrayList();
        int r5 = this.zze;
        if (r5 == 0) goto L20;
        if (r5 == 1) goto L19;
        if (r5 == 2) goto L18;
        if (r5 == 3) goto L17;
        if (r5 == 4) goto L16;
        if (r5 != 5) goto L21;
        Collections.addAll(r4, new String[]{KEY_CHAPTER_TITLE, KEY_CHAPTER_NUMBER, KEY_TITLE, KEY_BOOK_TITLE, KEY_SUBTITLE});
    L21:
        Collections.addAll(r4, new String[]{KEY_SECTION_DURATION, KEY_SECTION_START_TIME_IN_MEDIA, KEY_SECTION_START_ABSOLUTE_TIME, KEY_SECTION_START_TIME_IN_CONTAINER, KEY_QUEUE_ITEM_ID});
        HashSet r6 = new HashSet(r4);
        Iterator<String> r7 = r20.keys();     // Catch: JSONException -> L71
    L23:
        if (r7.hasNext() == false) goto L125;
        String r8 = r7.next();     // Catch: JSONException -> L71
        if (r8 == null) goto L23;
        if ("metadataType".equals(r8) == true) goto L23;
        zzcd r11 = zzc;     // Catch: JSONException -> L71
        String r12 = r11.zzd(r8);     // Catch: JSONException -> L71
        if (r12 != null) goto L32;
        Object r13 = r20.get(r8);     // Catch: JSONException -> L71
        if ((r13 instanceof String) == true) goto L60;
        if ((r13 instanceof Integer) == true) goto L63;
        if ((r13 instanceof Double) == false) goto L23;
        this.zza.putDouble(r8, ((Double) r13).doubleValue());     // Catch: JSONException -> L71
        goto L23
    L63:
        this.zza.putInt(r8, ((Integer) r13).intValue());     // Catch: JSONException -> L71
        goto L23
    L60:
        this.zza.putString(r8, (String) r13);     // Catch: JSONException -> L71
        goto L23
    L32:
        if (r6.contains(r12) == false) goto L23;
        Object r14 = r20.get(r8);     // Catch: JSONException -> L70
        if (r14 == null) goto L23;
        int r15 = r11.zza(r12);     // Catch: JSONException -> L70
        if (r15 != 1) goto L37;
        if ((r14 instanceof String) == false) goto L23;
        this.zza.putString(r12, (String) r14);     // Catch: JSONException -> L70
        goto L23
    L37:
        if (r15 != 2) goto L38;
        if ((r14 instanceof Integer) == false) goto L23;
        this.zza.putInt(r12, ((Integer) r14).intValue());     // Catch: JSONException -> L70
        goto L23
    L38:
        if (r15 != 3) goto L39;
        double r16 = r20.optDouble(r8);     // Catch: JSONException -> L70
        if (Double.isNaN(r16) == true) goto L23;
        this.zza.putDouble(r12, r16);     // Catch: JSONException -> L70
        goto L23
    L39:
        if (r15 != 4) goto L40;
        if ((r14 instanceof String) == false) goto L23;
        String r17 = (String) r14;     // Catch: JSONException -> L70
        if (com.google.android.gms.cast.internal.media.zza.zzb(r17) == null) goto L23;
        this.zza.putString(r12, r17);     // Catch: JSONException -> L70
        goto L23
    L40:
        if (r15 != 5) goto L23;
        this.zza.putLong(r12, CastUtils.secToMillisec(r20.optLong(r8)));     // Catch: JSONException -> L70
        goto L23
    L125:
        return;
    L68:
        return;
    L16:
        Collections.addAll(r4, new String[]{KEY_TITLE, KEY_ARTIST, KEY_LOCATION_NAME, KEY_LOCATION_LATITUDE, KEY_LOCATION_LONGITUDE, KEY_WIDTH, KEY_HEIGHT, KEY_CREATION_DATE});
        goto L21
    L17:
        Collections.addAll(r4, new String[]{KEY_TITLE, KEY_ALBUM_TITLE, KEY_ARTIST, KEY_ALBUM_ARTIST, KEY_COMPOSER, KEY_TRACK_NUMBER, KEY_DISC_NUMBER, KEY_RELEASE_DATE});
        goto L21
    L18:
        Collections.addAll(r4, new String[]{KEY_TITLE, KEY_SERIES_TITLE, KEY_SEASON_NUMBER, KEY_EPISODE_NUMBER, KEY_BROADCAST_DATE});
        goto L21
    L19:
        Collections.addAll(r4, new String[]{KEY_TITLE, KEY_STUDIO, KEY_SUBTITLE, KEY_RELEASE_DATE});
        goto L21
    L20:
        Collections.addAll(r4, new String[]{KEY_TITLE, KEY_ARTIST, KEY_SUBTITLE, KEY_RELEASE_DATE});
        goto L21
    }

    public MediaMetadata(int r3) {
        this(new ArrayList(), new Bundle(), r3);
    }

    @SafeParcelable.Constructor
    MediaMetadata(@SafeParcelable.Param(id = 2) List r3, @SafeParcelable.Param(id = 3) Bundle r4, @SafeParcelable.Param(id = 4) int r5) {
        this.zzf = new Writer(this);
        this.zzd = r3;
        this.zza = r4;
        this.zze = r5;
    }
}
