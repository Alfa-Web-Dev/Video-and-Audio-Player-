package com.rocks.themelibrary.crosspromotion;

import com.rocks.themelibrary.crosspromotion.retrofit.AppDataHolder;
import com.rocks.themelibrary.crosspromotion.retrofit.AppDataResponse;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/themelibrary/crosspromotion/RetrofitUtils;", "", "a", "Companion", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RetrofitUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f75435a = null;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/rocks/themelibrary/crosspromotion/RetrofitUtils$Companion;", "", "<init>", "()V", "Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse$AppInfoData;", "a", "()Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse$AppInfoData;", "", "HOME_AD_VIEW", "Ljava/lang/String;", "HOME_AD_CLICK", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final AppDataResponse.AppInfoData a() {
            ArrayList r3 = AppDataHolder.f75437b.a();
            if (r3 != null) goto L5;
            return null;
        L5:
            if (r3.size() <= 0) goto L24;
            int r4 = 0;
            if (((AppDataResponse.AppInfoData) r3.get(r3.size() - 1)).g() == false) goto L12;
            AppDataResponse.AppInfoData r5 = (AppDataResponse.AppInfoData) r3.get(0);
            int r6 = r3.size();
            int r7 = 0;
        L9:
            if (r7 >= r6) goto L11;
            ArrayList r8 = AppDataHolder.f75437b.a();
            Intrinsics.e(r8);
            ((AppDataResponse.AppInfoData) r8.get(r7)).h(false);
            r7 = r7 + 1;
            goto L9
        L11:
            return r5;
        L12:
            int r9 = r3.size();
        L13:
            if (r4 >= r9) goto L25;
            if (((AppDataResponse.AppInfoData) r3.get(r4)).g() == false) goto L16;
            r4 = r4 + 1;
            goto L13
        L16:
            AppDataResponse.AppInfoData r10 = (AppDataResponse.AppInfoData) r3.get(r4);
            ArrayList r11 = AppDataHolder.f75437b.a();
            Intrinsics.e(r11);
            ((AppDataResponse.AppInfoData) r11.get(r4)).h(true);
            return r10;
        L25:
            return null;
        L24:
            return null;
        }

        private Companion() {
        }
    }

    static {
        f75435a = new Companion(null);
    }
}
