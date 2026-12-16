package com.example.asd_cleaner.cleaner.data;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.photosgallery.mediadatastore.MediaStoreData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaItem;", "", "<init>", "()V", "Image", "Video", "Audio", "Document", "Gif", "Sticker", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Audio;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Document;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Gif;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Image;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Sticker;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Video;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MediaItem {

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b%\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u001b\u0010\u001f¨\u0006*"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaItem$Audio;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem;", "", "name", "storage", "", "sizeLong", "", "isSelected", "date", "Landroid/net/Uri;", "uri", "dateLong", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;Landroid/net/Uri;J)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "J", "d", "()J", "Z", "g", "()Z", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "setDate", "(Ljava/lang/String;)V", "f", "Landroid/net/Uri;", "()Landroid/net/Uri;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Audio extends MediaItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f26153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f26154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f26155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f26157e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Uri f26158f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f26159g;

        public Audio(String r3, String r4, long r5, boolean r6, String r7, Uri r8, long r9) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, "storage");
            Intrinsics.h(r7, "date");
            Intrinsics.h(r8, "uri");
            super(null);
            this.f26153a = r3;
            this.f26154b = r4;
            this.f26155c = r5;
            this.f26156d = r6;
            this.f26157e = r7;
            this.f26158f = r8;
            this.f26159g = r9;
        }

        public final String a() {
            return this.f26157e;
        }

        public final long b() {
            return this.f26159g;
        }

        public final String c() {
            return this.f26153a;
        }

        public final long d() {
            return this.f26155c;
        }

        public final String e() {
            return this.f26154b;
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof Audio) == true) goto L8;
            return false;
        L8:
            Audio r9 = (Audio) r8;
            if (Intrinsics.c(this.f26153a, r9.f26153a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f26154b, r9.f26154b) == true) goto L15;
            return false;
        L15:
            if (this.f26155c == r9.f26155c) goto L18;
            return false;
        L18:
            if (this.f26156d == r9.f26156d) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.f26157e, r9.f26157e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f26158f, r9.f26158f) == true) goto L27;
            return false;
        L27:
            if (this.f26159g == r9.f26159g) goto L29;
            return false;
        L29:
            return true;
        }

        public final Uri f() {
            return this.f26158f;
        }

        public final boolean g() {
            return this.f26156d;
        }

        public final void h(boolean r3) {
            this.f26156d = r3;
        }

        public int hashCode() {
            return (((((((((((this.f26153a.hashCode() * 31) + this.f26154b.hashCode()) * 31) + Long.hashCode(this.f26155c)) * 31) + Boolean.hashCode(this.f26156d)) * 31) + this.f26157e.hashCode()) * 31) + this.f26158f.hashCode()) * 31) + Long.hashCode(this.f26159g);
        }

        public String toString() {
            return "Audio(name=" + this.f26153a + ", storage=" + this.f26154b + ", sizeLong=" + this.f26155c + ", isSelected=" + this.f26156d + ", date=" + this.f26157e + ", uri=" + this.f26158f + ", dateLong=" + this.f26159g + ")";
        }

        public /* synthetic */ Audio(String r12, String r13, long r14, boolean r16, String r17, Uri r18, long r19, int r21, DefaultConstructorMarker r22) {
            if ((r21 & 8) == 0) goto L5;
            boolean r6 = false;
        L7:
            if ((r21 & 64) == 0) goto L9;
            long r9 = 0;
        L10:
            this(r12, r13, r14, r6, r17, r18, r9);
            return;
        L9:
            r9 = r19;
            goto L10
        L5:
            r6 = r16;
            goto L7
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b%\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u001b\u0010\u001f¨\u0006*"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaItem$Document;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem;", "", "name", "storage", "", "sizeLong", "", "isSelected", "date", "Landroid/net/Uri;", "uri", "dateLong", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;Landroid/net/Uri;J)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "J", "d", "()J", "Z", "g", "()Z", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "setDate", "(Ljava/lang/String;)V", "f", "Landroid/net/Uri;", "()Landroid/net/Uri;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Document extends MediaItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f26160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f26161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f26162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f26164e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Uri f26165f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f26166g;

        public Document(String r3, String r4, long r5, boolean r6, String r7, Uri r8, long r9) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, "storage");
            Intrinsics.h(r7, "date");
            Intrinsics.h(r8, "uri");
            super(null);
            this.f26160a = r3;
            this.f26161b = r4;
            this.f26162c = r5;
            this.f26163d = r6;
            this.f26164e = r7;
            this.f26165f = r8;
            this.f26166g = r9;
        }

        public final String a() {
            return this.f26164e;
        }

        public final long b() {
            return this.f26166g;
        }

        public final String c() {
            return this.f26160a;
        }

        public final long d() {
            return this.f26162c;
        }

        public final String e() {
            return this.f26161b;
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof Document) == true) goto L8;
            return false;
        L8:
            Document r9 = (Document) r8;
            if (Intrinsics.c(this.f26160a, r9.f26160a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f26161b, r9.f26161b) == true) goto L15;
            return false;
        L15:
            if (this.f26162c == r9.f26162c) goto L18;
            return false;
        L18:
            if (this.f26163d == r9.f26163d) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.f26164e, r9.f26164e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f26165f, r9.f26165f) == true) goto L27;
            return false;
        L27:
            if (this.f26166g == r9.f26166g) goto L29;
            return false;
        L29:
            return true;
        }

        public final Uri f() {
            return this.f26165f;
        }

        public final boolean g() {
            return this.f26163d;
        }

        public final void h(boolean r3) {
            this.f26163d = r3;
        }

        public int hashCode() {
            return (((((((((((this.f26160a.hashCode() * 31) + this.f26161b.hashCode()) * 31) + Long.hashCode(this.f26162c)) * 31) + Boolean.hashCode(this.f26163d)) * 31) + this.f26164e.hashCode()) * 31) + this.f26165f.hashCode()) * 31) + Long.hashCode(this.f26166g);
        }

        public String toString() {
            return "Document(name=" + this.f26160a + ", storage=" + this.f26161b + ", sizeLong=" + this.f26162c + ", isSelected=" + this.f26163d + ", date=" + this.f26164e + ", uri=" + this.f26165f + ", dateLong=" + this.f26166g + ")";
        }

        public /* synthetic */ Document(String r12, String r13, long r14, boolean r16, String r17, Uri r18, long r19, int r21, DefaultConstructorMarker r22) {
            if ((r21 & 8) == 0) goto L5;
            boolean r6 = false;
        L7:
            if ((r21 & 64) == 0) goto L9;
            long r9 = 0;
        L10:
            this(r12, r13, r14, r6, r17, r18, r9);
            return;
        L9:
            r9 = r19;
            goto L10
        L5:
            r6 = r16;
            goto L7
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010 \u001a\u0004\b\u001b\u0010\u0013\"\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\"\u0010\u0013R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b\u001f\u0010%¨\u0006-"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaItem$Gif;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem;", "Landroid/net/Uri;", "uri", "", "storage", "", "sizeLong", "", "isSelected", "date", "name", "dateLong", "<init>", "(Landroid/net/Uri;Ljava/lang/String;JZLjava/lang/String;Ljava/lang/String;J)V", "Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "f", "()Landroid/net/Uri;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "c", "J", "d", "()J", "Z", "g", "()Z", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "setDate", "(Ljava/lang/String;)V", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Gif extends MediaItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f26167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f26168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f26169c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26170d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f26171e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f26172f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f26173g;

        public Gif(Uri r3, String r4, long r5, boolean r6, String r7, String r8, long r9) {
            Intrinsics.h(r3, "uri");
            Intrinsics.h(r4, "storage");
            Intrinsics.h(r7, "date");
            Intrinsics.h(r8, "name");
            super(null);
            this.f26167a = r3;
            this.f26168b = r4;
            this.f26169c = r5;
            this.f26170d = r6;
            this.f26171e = r7;
            this.f26172f = r8;
            this.f26173g = r9;
        }

        public final String a() {
            return this.f26171e;
        }

        public final long b() {
            return this.f26173g;
        }

        public final String c() {
            return this.f26172f;
        }

        public final long d() {
            return this.f26169c;
        }

        public final String e() {
            return this.f26168b;
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof Gif) == true) goto L8;
            return false;
        L8:
            Gif r9 = (Gif) r8;
            if (Intrinsics.c(this.f26167a, r9.f26167a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f26168b, r9.f26168b) == true) goto L15;
            return false;
        L15:
            if (this.f26169c == r9.f26169c) goto L18;
            return false;
        L18:
            if (this.f26170d == r9.f26170d) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.f26171e, r9.f26171e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f26172f, r9.f26172f) == true) goto L27;
            return false;
        L27:
            if (this.f26173g == r9.f26173g) goto L29;
            return false;
        L29:
            return true;
        }

        public final Uri f() {
            return this.f26167a;
        }

        public final boolean g() {
            return this.f26170d;
        }

        public final void h(boolean r3) {
            this.f26170d = r3;
        }

        public int hashCode() {
            return (((((((((((this.f26167a.hashCode() * 31) + this.f26168b.hashCode()) * 31) + Long.hashCode(this.f26169c)) * 31) + Boolean.hashCode(this.f26170d)) * 31) + this.f26171e.hashCode()) * 31) + this.f26172f.hashCode()) * 31) + Long.hashCode(this.f26173g);
        }

        public final MediaStoreData i() {
            return new MediaStoreData(0, this.f26167a.toString(), this.f26169c, null, 0, 0, 0, this.f26171e, "", this.f26172f, this.f26167a.toString());
        }

        public String toString() {
            return "Gif(uri=" + this.f26167a + ", storage=" + this.f26168b + ", sizeLong=" + this.f26169c + ", isSelected=" + this.f26170d + ", date=" + this.f26171e + ", name=" + this.f26172f + ", dateLong=" + this.f26173g + ")";
        }

        public /* synthetic */ Gif(Uri r12, String r13, long r14, boolean r16, String r17, String r18, long r19, int r21, DefaultConstructorMarker r22) {
            if ((r21 & 8) == 0) goto L5;
            boolean r6 = false;
        L7:
            if ((r21 & 64) == 0) goto L9;
            long r9 = 0;
        L10:
            this(r12, r13, r14, r6, r17, r18, r9);
            return;
        L9:
            r9 = r19;
            goto L10
        L5:
            r6 = r16;
            goto L7
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010 \u001a\u0004\b\u001b\u0010\u0013\"\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\"\u0010\u0013R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b\u001f\u0010%¨\u0006-"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaItem$Image;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem;", "Landroid/net/Uri;", "uri", "", "storage", "", "sizeLong", "", "isSelected", "date", "name", "dateLong", "<init>", "(Landroid/net/Uri;Ljava/lang/String;JZLjava/lang/String;Ljava/lang/String;J)V", "Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "f", "()Landroid/net/Uri;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "c", "J", "d", "()J", "Z", "g", "()Z", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "setDate", "(Ljava/lang/String;)V", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Image extends MediaItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f26174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f26175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f26176c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26177d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f26178e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f26179f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f26180g;

        public /* synthetic */ Image(Uri r12, String r13, long r14, boolean r16, String r17, String r18, long r19, int r21, DefaultConstructorMarker r22) {
            if ((r21 & 8) == 0) goto L5;
            boolean r6 = false;
        L7:
            if ((r21 & 64) == 0) goto L9;
            long r9 = 0;
        L10:
            this(r12, r13, r14, r6, r17, r18, r9);
            return;
        L9:
            r9 = r19;
            goto L10
        L5:
            r6 = r16;
            goto L7
        }

        public final String a() {
            return this.f26178e;
        }

        public final long b() {
            return this.f26180g;
        }

        public final String c() {
            return this.f26179f;
        }

        public final long d() {
            return this.f26176c;
        }

        public final String e() {
            return this.f26175b;
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof Image) == true) goto L8;
            return false;
        L8:
            Image r9 = (Image) r8;
            if (Intrinsics.c(this.f26174a, r9.f26174a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f26175b, r9.f26175b) == true) goto L15;
            return false;
        L15:
            if (this.f26176c == r9.f26176c) goto L18;
            return false;
        L18:
            if (this.f26177d == r9.f26177d) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.f26178e, r9.f26178e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f26179f, r9.f26179f) == true) goto L27;
            return false;
        L27:
            if (this.f26180g == r9.f26180g) goto L29;
            return false;
        L29:
            return true;
        }

        public final Uri f() {
            return this.f26174a;
        }

        public final boolean g() {
            return this.f26177d;
        }

        public final void h(boolean r3) {
            this.f26177d = r3;
        }

        public int hashCode() {
            return (((((((((((this.f26174a.hashCode() * 31) + this.f26175b.hashCode()) * 31) + Long.hashCode(this.f26176c)) * 31) + Boolean.hashCode(this.f26177d)) * 31) + this.f26178e.hashCode()) * 31) + this.f26179f.hashCode()) * 31) + Long.hashCode(this.f26180g);
        }

        public final MediaStoreData i() {
            return new MediaStoreData(0, this.f26174a.toString(), this.f26176c, null, 0, 0, 0, this.f26178e, "", this.f26179f, this.f26174a.toString());
        }

        public String toString() {
            return "Image(uri=" + this.f26174a + ", storage=" + this.f26175b + ", sizeLong=" + this.f26176c + ", isSelected=" + this.f26177d + ", date=" + this.f26178e + ", name=" + this.f26179f + ", dateLong=" + this.f26180g + ")";
        }

        public Image(Uri r3, String r4, long r5, boolean r6, String r7, String r8, long r9) {
            Intrinsics.h(r3, "uri");
            Intrinsics.h(r4, "storage");
            Intrinsics.h(r7, "date");
            Intrinsics.h(r8, "name");
            super(null);
            this.f26174a = r3;
            this.f26175b = r4;
            this.f26176c = r5;
            this.f26177d = r6;
            this.f26178e = r7;
            this.f26179f = r8;
            this.f26180g = r9;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010 \u001a\u0004\b\u001b\u0010\u0013\"\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\"\u0010\u0013R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b\u001f\u0010%¨\u0006-"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaItem$Sticker;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem;", "Landroid/net/Uri;", "uri", "", "storage", "", "sizeLong", "", "isSelected", "date", "name", "dateLong", "<init>", "(Landroid/net/Uri;Ljava/lang/String;JZLjava/lang/String;Ljava/lang/String;J)V", "Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "f", "()Landroid/net/Uri;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "c", "J", "d", "()J", "Z", "g", "()Z", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "setDate", "(Ljava/lang/String;)V", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Sticker extends MediaItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f26181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f26182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f26183c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26184d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f26185e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f26186f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f26187g;

        public Sticker(Uri r3, String r4, long r5, boolean r6, String r7, String r8, long r9) {
            Intrinsics.h(r3, "uri");
            Intrinsics.h(r4, "storage");
            Intrinsics.h(r7, "date");
            Intrinsics.h(r8, "name");
            super(null);
            this.f26181a = r3;
            this.f26182b = r4;
            this.f26183c = r5;
            this.f26184d = r6;
            this.f26185e = r7;
            this.f26186f = r8;
            this.f26187g = r9;
        }

        public final String a() {
            return this.f26185e;
        }

        public final long b() {
            return this.f26187g;
        }

        public final String c() {
            return this.f26186f;
        }

        public final long d() {
            return this.f26183c;
        }

        public final String e() {
            return this.f26182b;
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof Sticker) == true) goto L8;
            return false;
        L8:
            Sticker r9 = (Sticker) r8;
            if (Intrinsics.c(this.f26181a, r9.f26181a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f26182b, r9.f26182b) == true) goto L15;
            return false;
        L15:
            if (this.f26183c == r9.f26183c) goto L18;
            return false;
        L18:
            if (this.f26184d == r9.f26184d) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.f26185e, r9.f26185e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f26186f, r9.f26186f) == true) goto L27;
            return false;
        L27:
            if (this.f26187g == r9.f26187g) goto L29;
            return false;
        L29:
            return true;
        }

        public final Uri f() {
            return this.f26181a;
        }

        public final boolean g() {
            return this.f26184d;
        }

        public final void h(boolean r3) {
            this.f26184d = r3;
        }

        public int hashCode() {
            return (((((((((((this.f26181a.hashCode() * 31) + this.f26182b.hashCode()) * 31) + Long.hashCode(this.f26183c)) * 31) + Boolean.hashCode(this.f26184d)) * 31) + this.f26185e.hashCode()) * 31) + this.f26186f.hashCode()) * 31) + Long.hashCode(this.f26187g);
        }

        public final MediaStoreData i() {
            return new MediaStoreData(0, this.f26181a.toString(), this.f26183c, null, 0, 0, 0, this.f26185e, "", this.f26186f, this.f26181a.toString());
        }

        public String toString() {
            return "Sticker(uri=" + this.f26181a + ", storage=" + this.f26182b + ", sizeLong=" + this.f26183c + ", isSelected=" + this.f26184d + ", date=" + this.f26185e + ", name=" + this.f26186f + ", dateLong=" + this.f26187g + ")";
        }

        public /* synthetic */ Sticker(Uri r12, String r13, long r14, boolean r16, String r17, String r18, long r19, int r21, DefaultConstructorMarker r22) {
            if ((r21 & 8) == 0) goto L5;
            boolean r6 = false;
        L7:
            if ((r21 & 64) == 0) goto L9;
            long r9 = 0;
        L10:
            this(r12, r13, r14, r6, r17, r18, r9);
            return;
        L9:
            r9 = r19;
            goto L10
        L5:
            r6 = r16;
            goto L7
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b(\u0010)R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b\u001c\u0010\"¨\u0006*"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaItem$Video;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem;", "Landroid/net/Uri;", "uri", "", "storage", "", "sizeLong", "", "isSelected", "date", "name", "dateLong", "<init>", "(Landroid/net/Uri;Ljava/lang/String;JZLjava/lang/String;Ljava/lang/String;J)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "f", "()Landroid/net/Uri;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "c", "J", "d", "()J", "Z", "g", "()Z", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "setDate", "(Ljava/lang/String;)V", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Video extends MediaItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f26188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f26189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f26190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26191d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f26192e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f26193f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f26194g;

        public Video(Uri r3, String r4, long r5, boolean r6, String r7, String r8, long r9) {
            Intrinsics.h(r3, "uri");
            Intrinsics.h(r4, "storage");
            Intrinsics.h(r7, "date");
            Intrinsics.h(r8, "name");
            super(null);
            this.f26188a = r3;
            this.f26189b = r4;
            this.f26190c = r5;
            this.f26191d = r6;
            this.f26192e = r7;
            this.f26193f = r8;
            this.f26194g = r9;
        }

        public final String a() {
            return this.f26192e;
        }

        public final long b() {
            return this.f26194g;
        }

        public final String c() {
            return this.f26193f;
        }

        public final long d() {
            return this.f26190c;
        }

        public final String e() {
            return this.f26189b;
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof Video) == true) goto L8;
            return false;
        L8:
            Video r9 = (Video) r8;
            if (Intrinsics.c(this.f26188a, r9.f26188a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f26189b, r9.f26189b) == true) goto L15;
            return false;
        L15:
            if (this.f26190c == r9.f26190c) goto L18;
            return false;
        L18:
            if (this.f26191d == r9.f26191d) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.f26192e, r9.f26192e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f26193f, r9.f26193f) == true) goto L27;
            return false;
        L27:
            if (this.f26194g == r9.f26194g) goto L29;
            return false;
        L29:
            return true;
        }

        public final Uri f() {
            return this.f26188a;
        }

        public final boolean g() {
            return this.f26191d;
        }

        public final void h(boolean r3) {
            this.f26191d = r3;
        }

        public int hashCode() {
            return (((((((((((this.f26188a.hashCode() * 31) + this.f26189b.hashCode()) * 31) + Long.hashCode(this.f26190c)) * 31) + Boolean.hashCode(this.f26191d)) * 31) + this.f26192e.hashCode()) * 31) + this.f26193f.hashCode()) * 31) + Long.hashCode(this.f26194g);
        }

        public String toString() {
            return "Video(uri=" + this.f26188a + ", storage=" + this.f26189b + ", sizeLong=" + this.f26190c + ", isSelected=" + this.f26191d + ", date=" + this.f26192e + ", name=" + this.f26193f + ", dateLong=" + this.f26194g + ")";
        }

        public /* synthetic */ Video(Uri r12, String r13, long r14, boolean r16, String r17, String r18, long r19, int r21, DefaultConstructorMarker r22) {
            if ((r21 & 8) == 0) goto L5;
            boolean r6 = false;
        L7:
            if ((r21 & 64) == 0) goto L9;
            long r9 = 0;
        L10:
            this(r12, r13, r14, r6, r17, r18, r9);
            return;
        L9:
            r9 = r19;
            goto L10
        L5:
            r6 = r16;
            goto L7
        }
    }

    public /* synthetic */ MediaItem(DefaultConstructorMarker r3) {
        this();
    }

    private MediaItem() {
    }
}
