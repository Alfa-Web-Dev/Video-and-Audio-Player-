package ads_mobile_sdk;

import android.content.Context;
import androidx.datastore.DataStoreFile;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class m8 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f10086a;

    public m8(Context r3) {
        this.f10086a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return DataStoreFile.dataStoreFile(this.f10086a, "ad_quality_data.pb");
    }
}
