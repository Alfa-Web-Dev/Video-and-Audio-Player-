package com.rocks.edit;

import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Entity(tableName = "Image_Table")
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006*"}, d2 = {"Lcom/rocks/edit/ImageModal;", "Ljava/io/Serializable;", "Id", "", "image", "", "trackname", "artistname", "generes", "trackno", "edit", "edit1", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getImage", "()Ljava/lang/String;", "getTrackname", "getArtistname", "getGeneres", "getTrackno", "getEdit", "getEdit1", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/rocks/edit/ImageModal;", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageModal implements Serializable {

    @PrimaryKey
    @ColumnInfo(name = "Id")
    @Nullable
    private final Long Id;

    @ColumnInfo(name = "Artistname")
    @Nullable
    private final String artistname;

    @ColumnInfo(name = "com/rocks/edit")
    @Nullable
    private final String edit;

    @ColumnInfo(name = "edit1")
    @Nullable
    private final String edit1;

    @ColumnInfo(name = "Generes")
    @Nullable
    private final String generes;

    @ColumnInfo(name = "Image")
    @Nullable
    private final String image;

    @ColumnInfo(name = "Trackname")
    @Nullable
    private final String trackname;

    @ColumnInfo(name = "trackno")
    @Nullable
    private final String trackno;

    public ImageModal(@Nullable Long r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10) {
        this.Id = r3;
        this.image = r4;
        this.trackname = r5;
        this.artistname = r6;
        this.generes = r7;
        this.trackno = r8;
        this.edit = r9;
        this.edit1 = r10;
    }

    public static /* synthetic */ ImageModal copy$default(ImageModal r3, Long r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, int r12, Object r13) {
        if ((r12 & 1) == 0) goto L6;
        r4 = r3.Id;
    L6:
        if ((r12 & 2) == 0) goto L9;
        r5 = r3.image;
    L9:
        if ((r12 & 4) == 0) goto L12;
        r6 = r3.trackname;
    L12:
        if ((r12 & 8) == 0) goto L15;
        r7 = r3.artistname;
    L15:
        if ((r12 & 16) == 0) goto L18;
        r8 = r3.generes;
    L18:
        if ((r12 & 32) == 0) goto L21;
        r9 = r3.trackno;
    L21:
        if ((r12 & 64) == 0) goto L24;
        r10 = r3.edit;
    L24:
        if ((r12 & 128) == 0) goto L26;
        r11 = r3.edit1;
    L26:
        String r14 = r10;
        String r15 = r11;
        String r16 = r8;
        String r17 = r9;
        String r18 = r6;
        String r19 = r7;
        return r3.copy(r4, r5, r18, r19, r16, r17, r14, r15);
    }

    @Nullable
    public final Long component1() {
        return this.Id;
    }

    @Nullable
    public final String component2() {
        return this.image;
    }

    @Nullable
    public final String component3() {
        return this.trackname;
    }

    @Nullable
    public final String component4() {
        return this.artistname;
    }

    @Nullable
    public final String component5() {
        return this.generes;
    }

    @Nullable
    public final String component6() {
        return this.trackno;
    }

    @Nullable
    public final String component7() {
        return this.edit;
    }

    @Nullable
    public final String component8() {
        return this.edit1;
    }

    @NotNull
    public final ImageModal copy(@Nullable Long r10, @Nullable String r11, @Nullable String r12, @Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable String r16, @Nullable String r17) {
        return new ImageModal(r10, r11, r12, r13, r14, r15, r16, r17);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ImageModal) == true) goto L8;
        return false;
    L8:
        ImageModal r6 = (ImageModal) r5;
        if (Intrinsics.c(this.Id, r6.Id) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.image, r6.image) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.trackname, r6.trackname) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.artistname, r6.artistname) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.generes, r6.generes) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.trackno, r6.trackno) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.edit, r6.edit) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.edit1, r6.edit1) == true) goto L32;
        return false;
    L32:
        return true;
    }

    @Nullable
    public final String getArtistname() {
        return this.artistname;
    }

    @Nullable
    public final String getEdit() {
        return this.edit;
    }

    @Nullable
    public final String getEdit1() {
        return this.edit1;
    }

    @Nullable
    public final String getGeneres() {
        return this.generes;
    }

    @Nullable
    public final Long getId() {
        return this.Id;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final String getTrackname() {
        return this.trackname;
    }

    @Nullable
    public final String getTrackno() {
        return this.trackno;
    }

    public int hashCode() {
        Long r3 = this.Id;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.image;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.trackname;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.artistname;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.generes;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        String r19 = this.trackno;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        String r22 = this.edit;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 + r23) * 31;
        String r25 = this.edit1;
        if (r25 == null) goto L35;
        r4 = r25.hashCode();
    L35:
        return r24 + r4;
    L29:
        r23 = r22.hashCode();
        goto L30
    L25:
        r20 = r19.hashCode();
        goto L26
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "ImageModal(Id=" + this.Id + ", image=" + this.image + ", trackname=" + this.trackname + ", artistname=" + this.artistname + ", generes=" + this.generes + ", trackno=" + this.trackno + ", edit=" + this.edit + ", edit1=" + this.edit1 + ")";
    }
}
