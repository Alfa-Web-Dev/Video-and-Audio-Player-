package com.example.asd_cleaner.cleaner.data;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaSection;", "", "<init>", "()V", "Storage", "PhotoSection", "VideoSection", "AudioSection", "DocumentSection", "GifSection", "StickerSection", "Lcom/example/asd_cleaner/cleaner/data/MediaSection$AudioSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection$DocumentSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection$GifSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection$PhotoSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection$StickerSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection$VideoSection;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MediaSection {

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R5\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaSection$AudioSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection;", "", "", "Ljava/util/ArrayList;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Audio;", "Lkotlin/collections/ArrayList;", "folders", "<init>", "(Ljava/util/Map;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AudioSection extends MediaSection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f26195a;

        public AudioSection(Map r3) {
            super(null);
            this.f26195a = r3;
        }

        public final Map a() {
            return this.f26195a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof AudioSection) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f26195a, ((AudioSection) r4).f26195a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            Map r3 = this.f26195a;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        public String toString() {
            return "AudioSection(folders=" + this.f26195a + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R5\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaSection$DocumentSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection;", "", "", "Ljava/util/ArrayList;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Document;", "Lkotlin/collections/ArrayList;", "folders", "<init>", "(Ljava/util/Map;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DocumentSection extends MediaSection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f26196a;

        public DocumentSection(Map r3) {
            super(null);
            this.f26196a = r3;
        }

        public final Map a() {
            return this.f26196a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof DocumentSection) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f26196a, ((DocumentSection) r4).f26196a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            Map r3 = this.f26196a;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        public String toString() {
            return "DocumentSection(folders=" + this.f26196a + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R5\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaSection$GifSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection;", "", "", "Ljava/util/ArrayList;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Gif;", "Lkotlin/collections/ArrayList;", "folders", "<init>", "(Ljava/util/Map;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GifSection extends MediaSection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f26197a;

        public GifSection(Map r3) {
            super(null);
            this.f26197a = r3;
        }

        public final Map a() {
            return this.f26197a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof GifSection) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f26197a, ((GifSection) r4).f26197a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            Map r3 = this.f26197a;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        public String toString() {
            return "GifSection(folders=" + this.f26197a + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R5\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaSection$PhotoSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection;", "", "", "Ljava/util/ArrayList;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Image;", "Lkotlin/collections/ArrayList;", "folders", "<init>", "(Ljava/util/Map;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PhotoSection extends MediaSection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f26198a;

        public PhotoSection(Map r3) {
            super(null);
            this.f26198a = r3;
        }

        public final Map a() {
            return this.f26198a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof PhotoSection) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f26198a, ((PhotoSection) r4).f26198a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            Map r3 = this.f26198a;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        public String toString() {
            return "PhotoSection(folders=" + this.f26198a + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R5\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaSection$StickerSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection;", "", "", "Ljava/util/ArrayList;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Sticker;", "Lkotlin/collections/ArrayList;", "folders", "<init>", "(Ljava/util/Map;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StickerSection extends MediaSection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f26199a;

        public StickerSection(Map r3) {
            super(null);
            this.f26199a = r3;
        }

        public final Map a() {
            return this.f26199a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof StickerSection) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f26199a, ((StickerSection) r4).f26199a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            Map r3 = this.f26199a;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        public String toString() {
            return "StickerSection(folders=" + this.f26199a + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR'\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaSection$Storage;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "getDataList", "()Ljava/util/ArrayList;", "dataList", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Storage {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList f26200a;

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Storage) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f26200a, ((Storage) r4).f26200a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.f26200a.hashCode();
        }

        public String toString() {
            return "Storage(dataList=" + this.f26200a + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R5\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/example/asd_cleaner/cleaner/data/MediaSection$VideoSection;", "Lcom/example/asd_cleaner/cleaner/data/MediaSection;", "", "", "Ljava/util/ArrayList;", "Lcom/example/asd_cleaner/cleaner/data/MediaItem$Video;", "Lkotlin/collections/ArrayList;", "folders", "<init>", "(Ljava/util/Map;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class VideoSection extends MediaSection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f26201a;

        public VideoSection(Map r3) {
            super(null);
            this.f26201a = r3;
        }

        public final Map a() {
            return this.f26201a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof VideoSection) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f26201a, ((VideoSection) r4).f26201a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            Map r3 = this.f26201a;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        public String toString() {
            return "VideoSection(folders=" + this.f26201a + ")";
        }
    }

    public /* synthetic */ MediaSection(DefaultConstructorMarker r3) {
        this();
    }

    private MediaSection() {
    }
}
