package com.rocks.themelibrary;

import com.airbnb.lottie.LottieComposition;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/rocks/themelibrary/StickerData;", "", "<init>", "()V", "Lottie", "Image", "None", "Lcom/rocks/themelibrary/StickerData$Image;", "Lcom/rocks/themelibrary/StickerData$Lottie;", "Lcom/rocks/themelibrary/StickerData$None;", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class StickerData {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/rocks/themelibrary/StickerData$Image;", "Lcom/rocks/themelibrary/StickerData;", "", "bytes", "<init>", "([B)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "[B", "()[B", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Image extends StickerData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f75084a;

        public Image(byte[] r3) {
            Intrinsics.h(r3, "bytes");
            super(null);
            this.f75084a = r3;
        }

        public final byte[] a() {
            return this.f75084a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Image) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f75084a, ((Image) r4).f75084a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f75084a);
        }

        public String toString() {
            return "Image(bytes=" + Arrays.toString(this.f75084a) + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/rocks/themelibrary/StickerData$Lottie;", "Lcom/rocks/themelibrary/StickerData;", "Lcom/airbnb/lottie/LottieComposition;", "composition", "<init>", "(Lcom/airbnb/lottie/LottieComposition;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/airbnb/lottie/LottieComposition;", "()Lcom/airbnb/lottie/LottieComposition;", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Lottie extends StickerData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LottieComposition f75085a;

        public Lottie(LottieComposition r3) {
            Intrinsics.h(r3, "composition");
            super(null);
            this.f75085a = r3;
        }

        public final LottieComposition a() {
            return this.f75085a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Lottie) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f75085a, ((Lottie) r4).f75085a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.f75085a.hashCode();
        }

        public String toString() {
            return "Lottie(composition=" + this.f75085a + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/themelibrary/StickerData$None;", "Lcom/rocks/themelibrary/StickerData;", "<init>", "()V", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class None extends StickerData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final None f75086a = null;

        static {
            f75086a = new None();
        }

        private None() {
            super(null);
        }
    }

    public /* synthetic */ StickerData(DefaultConstructorMarker r3) {
        this();
    }

    private StickerData() {
    }
}
