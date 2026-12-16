package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import com.google.auto.value.AutoValue;
import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class NetworkConnectionInfo {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract NetworkConnectionInfo a();

        public abstract Builder b(MobileSubtype r3);

        public abstract Builder c(NetworkType r3);
    }

    public static final enum MobileSubtype extends Enum<MobileSubtype> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MobileSubtype f32976b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final MobileSubtype f32977c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final MobileSubtype f32978d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final MobileSubtype f32979e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final MobileSubtype f32980f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final MobileSubtype f32981g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final MobileSubtype f32982h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final MobileSubtype f32983i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final MobileSubtype f32984j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final MobileSubtype f32985k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final MobileSubtype f32986l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final MobileSubtype f32987m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final MobileSubtype f32988n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final MobileSubtype f32989o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final MobileSubtype f32990p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final MobileSubtype f32991q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final MobileSubtype f32992r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final MobileSubtype f32993s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final MobileSubtype f32994t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final MobileSubtype f32995u = null;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final MobileSubtype f32996v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final SparseArray f32997w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ MobileSubtype[] f32998x = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f32999a;

        static {
            MobileSubtype r3 = new MobileSubtype("UNKNOWN_MOBILE_SUBTYPE", 0, 0);
            f32976b = r3;
            MobileSubtype r4 = new MobileSubtype("GPRS", 1, 1);
            f32977c = r4;
            MobileSubtype r5 = new MobileSubtype("EDGE", 2, 2);
            f32978d = r5;
            MobileSubtype r6 = new MobileSubtype("UMTS", 3, 3);
            f32979e = r6;
            MobileSubtype r7 = new MobileSubtype("CDMA", 4, 4);
            f32980f = r7;
            MobileSubtype r8 = new MobileSubtype("EVDO_0", 5, 5);
            f32981g = r8;
            MobileSubtype r9 = new MobileSubtype("EVDO_A", 6, 6);
            f32982h = r9;
            MobileSubtype r10 = new MobileSubtype("RTT", 7, 7);
            f32983i = r10;
            MobileSubtype r11 = new MobileSubtype("HSDPA", 8, 8);
            f32984j = r11;
            MobileSubtype r12 = new MobileSubtype("HSUPA", 9, 9);
            f32985k = r12;
            MobileSubtype r13 = new MobileSubtype("HSPA", 10, 10);
            f32986l = r13;
            MobileSubtype r14 = new MobileSubtype("IDEN", 11, 11);
            f32987m = r14;
            MobileSubtype r15 = new MobileSubtype("EVDO_B", 12, 12);
            f32988n = r15;
            MobileSubtype r16 = new MobileSubtype("LTE", 13, 13);
            f32989o = r16;
            MobileSubtype r17 = new MobileSubtype("EHRPD", 14, 14);
            f32990p = r17;
            MobileSubtype r18 = new MobileSubtype("HSPAP", 15, 15);
            f32991q = r18;
            MobileSubtype r19 = new MobileSubtype("GSM", 16, 16);
            f32992r = r19;
            MobileSubtype r20 = new MobileSubtype("TD_SCDMA", 17, 17);
            f32993s = r20;
            MobileSubtype r21 = new MobileSubtype("IWLAN", 18, 18);
            f32994t = r21;
            MobileSubtype r22 = new MobileSubtype("LTE_CA", 19, 19);
            f32995u = r22;
            MobileSubtype r23 = new MobileSubtype("COMBINED", 20, 100);
            f32996v = r23;
            f32998x = new MobileSubtype[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23};
            SparseArray r24 = new SparseArray();
            f32997w = r24;
            r24.put(0, r3);
            r24.put(1, r4);
            r24.put(2, r5);
            r24.put(3, r6);
            r24.put(4, r7);
            r24.put(5, r8);
            r24.put(6, r9);
            r24.put(7, r10);
            r24.put(8, r11);
            r24.put(9, r12);
            r24.put(10, r13);
            r24.put(11, r14);
            r24.put(12, r15);
            r24.put(13, r16);
            r24.put(14, r17);
            r24.put(15, r18);
            r24.put(16, r19);
            r24.put(17, r20);
            r24.put(18, r21);
            r24.put(19, r22);
        }

        private MobileSubtype(String r3, int r4, int r5) {
            super(r3, r4);
            this.f32999a = r5;
        }

        public static MobileSubtype a(int r3) {
            return (MobileSubtype) f32997w.get(r3);
        }

        public static MobileSubtype valueOf(String r3) {
            return (MobileSubtype) Enum.valueOf(MobileSubtype.class, r3);
        }

        public static MobileSubtype[] values() {
            return (MobileSubtype[]) f32998x.clone();
        }

        public int d() {
            return this.f32999a;
        }
    }

    public static final enum NetworkType extends Enum<NetworkType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final NetworkType f33000b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final NetworkType f33001c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final NetworkType f33002d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final NetworkType f33003e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final NetworkType f33004f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final NetworkType f33005g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final NetworkType f33006h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final NetworkType f33007i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final NetworkType f33008j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final NetworkType f33009k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final NetworkType f33010l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final NetworkType f33011m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final NetworkType f33012n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final NetworkType f33013o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final NetworkType f33014p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final NetworkType f33015q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final NetworkType f33016r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final NetworkType f33017s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final NetworkType f33018t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final SparseArray f33019u = null;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ NetworkType[] f33020v = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33021a;

        static {
            NetworkType r3 = new NetworkType("MOBILE", 0, 0);
            f33000b = r3;
            NetworkType r4 = new NetworkType("WIFI", 1, 1);
            f33001c = r4;
            NetworkType r5 = new NetworkType("MOBILE_MMS", 2, 2);
            f33002d = r5;
            NetworkType r6 = new NetworkType("MOBILE_SUPL", 3, 3);
            f33003e = r6;
            NetworkType r7 = new NetworkType("MOBILE_DUN", 4, 4);
            f33004f = r7;
            NetworkType r8 = new NetworkType("MOBILE_HIPRI", 5, 5);
            f33005g = r8;
            NetworkType r9 = new NetworkType("WIMAX", 6, 6);
            f33006h = r9;
            NetworkType r10 = new NetworkType("BLUETOOTH", 7, 7);
            f33007i = r10;
            NetworkType r11 = new NetworkType("DUMMY", 8, 8);
            f33008j = r11;
            NetworkType r12 = new NetworkType("ETHERNET", 9, 9);
            f33009k = r12;
            NetworkType r13 = new NetworkType("MOBILE_FOTA", 10, 10);
            f33010l = r13;
            NetworkType r14 = new NetworkType("MOBILE_IMS", 11, 11);
            f33011m = r14;
            NetworkType r15 = new NetworkType("MOBILE_CBS", 12, 12);
            f33012n = r15;
            NetworkType r16 = new NetworkType("WIFI_P2P", 13, 13);
            f33013o = r16;
            NetworkType r17 = new NetworkType("MOBILE_IA", 14, 14);
            f33014p = r17;
            NetworkType r18 = new NetworkType("MOBILE_EMERGENCY", 15, 15);
            f33015q = r18;
            NetworkType r19 = new NetworkType("PROXY", 16, 16);
            f33016r = r19;
            NetworkType r20 = new NetworkType("VPN", 17, 17);
            f33017s = r20;
            NetworkType r21 = new NetworkType(ListAdTypeShortCode.NONE, 18, -1);
            f33018t = r21;
            f33020v = new NetworkType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21};
            SparseArray r22 = new SparseArray();
            f33019u = r22;
            r22.put(0, r3);
            r22.put(1, r4);
            r22.put(2, r5);
            r22.put(3, r6);
            r22.put(4, r7);
            r22.put(5, r8);
            r22.put(6, r9);
            r22.put(7, r10);
            r22.put(8, r11);
            r22.put(9, r12);
            r22.put(10, r13);
            r22.put(11, r14);
            r22.put(12, r15);
            r22.put(13, r16);
            r22.put(14, r17);
            r22.put(15, r18);
            r22.put(16, r19);
            r22.put(17, r20);
            r22.put(-1, r21);
        }

        private NetworkType(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33021a = r5;
        }

        public static NetworkType a(int r3) {
            return (NetworkType) f33019u.get(r3);
        }

        public static NetworkType valueOf(String r3) {
            return (NetworkType) Enum.valueOf(NetworkType.class, r3);
        }

        public static NetworkType[] values() {
            return (NetworkType[]) f33020v.clone();
        }

        public int d() {
            return this.f33021a;
        }
    }

    public NetworkConnectionInfo() {
    }

    public static Builder a() {
        return new AutoValue_NetworkConnectionInfo.Builder();
    }

    public abstract MobileSubtype b();

    public abstract NetworkType c();
}
