package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.annotations.ExtraProperty;

/* JADX INFO: loaded from: classes4.dex */
@ExtraProperty
public @interface Protobuf {

    public static final enum IntEncoding extends Enum<IntEncoding> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final IntEncoding f43827a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final IntEncoding f43828b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final IntEncoding f43829c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ IntEncoding[] f43830d = null;

        static {
            IntEncoding r3 = new IntEncoding("DEFAULT", 0);
            f43827a = r3;
            IntEncoding r4 = new IntEncoding("SIGNED", 1);
            f43828b = r4;
            IntEncoding r5 = new IntEncoding("FIXED", 2);
            f43829c = r5;
            f43830d = new IntEncoding[]{r3, r4, r5};
        }

        private IntEncoding(String r3, int r4) {
            super(r3, r4);
        }

        public static IntEncoding valueOf(String r3) {
            return (IntEncoding) Enum.valueOf(IntEncoding.class, r3);
        }

        public static IntEncoding[] values() {
            return (IntEncoding[]) f43830d.clone();
        }
    }

    IntEncoding intEncoding() default IntEncoding.f43827a;

    int tag();
}
