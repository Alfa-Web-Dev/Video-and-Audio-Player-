package com.google.firebase.heartbeatinfo;

import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes4.dex */
public interface HeartBeatInfo {

    public static final enum HeartBeat extends Enum<HeartBeat> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HeartBeat f43970b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HeartBeat f43971c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HeartBeat f43972d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final HeartBeat f43973e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ HeartBeat[] f43974f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f43975a;

        static {
            f43970b = new HeartBeat(ListAdTypeShortCode.NONE, 0, 0);
            f43971c = new HeartBeat("SDK", 1, 1);
            f43972d = new HeartBeat("GLOBAL", 2, 2);
            f43973e = new HeartBeat("COMBINED", 3, 3);
            f43974f = d();
        }

        private HeartBeat(String r3, int r4, int r5) {
            super(r3, r4);
            this.f43975a = r5;
        }

        private static /* synthetic */ HeartBeat[] d() {
            return new HeartBeat[]{f43970b, f43971c, f43972d, f43973e};
        }

        public static HeartBeat valueOf(String r3) {
            return (HeartBeat) Enum.valueOf(HeartBeat.class, r3);
        }

        public static HeartBeat[] values() {
            return (HeartBeat[]) f43974f.clone();
        }

        public int h() {
            return this.f43975a;
        }
    }

    HeartBeat a(String r3);
}
