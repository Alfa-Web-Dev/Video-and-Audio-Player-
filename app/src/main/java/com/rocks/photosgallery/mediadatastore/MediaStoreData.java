package com.rocks.photosgallery.mediadatastore;

import android.R;
import com.rocks.photosgallery.model.PhotoBaseFile;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class MediaStoreData extends PhotoBaseFile implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f72741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f72744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f72745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f72746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f72747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f72748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f72749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f72750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f72751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f72752m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f72753n;

    public static final enum Type extends Enum<Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Type f72754a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Type f72755b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Type[] f72756c = null;

        static {
            f72754a = new Type(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 0);
            f72755b = new Type("IMAGE", 1);
            f72756c = d();
        }

        private Type(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Type[] d() {
            return new Type[]{f72754a, f72755b};
        }

        public static Type valueOf(String r3) {
            return (Type) Enum.valueOf(Type.class, r3);
        }

        public static Type[] values() {
            return (Type[]) f72756c.clone();
        }
    }

    public MediaStoreData(long r3, String r4, long r5, String r6, long r7, long r9, int r11, String r12, String r13, String r14, String r15) {
        this.f72741b = r3;
        this.f72742c = r4;
        this.f72744e = Long.valueOf(r9);
        this.f72743d = r6;
        this.f72745f = r11;
        this.f72746g = r7;
        this.f72747h = r12;
        this.f72748i = r5;
        this.f72751l = r13;
        this.f72750k = r14;
        this.f72752m = r15;
    }

    public boolean equals(Object r3) {
        if (this.f72783a == false) goto L7;
        return ((MediaStoreData) r3).d().equals(d());
    L7:
        return this.f72742c.equalsIgnoreCase(((MediaStoreData) r3).f72742c);
    }

    public Long g() {
        return this.f72744e;
    }

    public int hashCode() {
        if (this.f72783a == false) goto L7;
        return d().hashCode();
    L7:
        return this.f72742c.hashCode();
    }

    public String toString() {
        return "MediaStoreData{rowId=" + this.f72741b + ", uri=" + this.f72742c + ", mimeType='" + this.f72743d + "', dateModified=" + this.f72744e + ", orientation=" + this.f72745f + ", type=" + R.attr.type + ", dateTaken=" + this.f72746g + ", newTag=" + this.f72751l + '}';
    }

    public MediaStoreData(long r3, String r4, long r5, String r6, long r7, long r9, int r11, String r12, String r13) {
        this.f72741b = r3;
        this.f72742c = r4;
        this.f72744e = Long.valueOf(r9);
        this.f72743d = r6;
        this.f72745f = r11;
        this.f72746g = r7;
        this.f72747h = r12;
        this.f72748i = r5;
        this.f72751l = r13;
    }

    public MediaStoreData(long r3, String r4, long r5, String r6, long r7, long r9, int r11, String r12, String r13, String r14) {
        this.f72741b = r3;
        this.f72742c = r4;
        this.f72744e = Long.valueOf(r9);
        this.f72743d = r6;
        this.f72745f = r11;
        this.f72746g = r7;
        this.f72747h = r12;
        this.f72748i = r5;
        this.f72751l = r13;
        this.f72753n = r14;
    }
}
