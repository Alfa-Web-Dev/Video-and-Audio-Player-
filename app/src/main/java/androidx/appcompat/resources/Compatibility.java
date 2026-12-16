package androidx.appcompat.resources;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class Compatibility {

    @RequiresApi(21)
    public static class Api21Impl {
        private Api21Impl() {
        }

        @NonNull
        @DoNotInline
        public static Drawable createFromXmlInner(@NonNull Resources r3, @NonNull XmlPullParser r4, @NonNull AttributeSet r5, @Nullable Resources.Theme r6) throws IOException, XmlPullParserException {
            return Drawable.createFromXmlInner(r3, r4, r5, r6);
        }

        @DoNotInline
        public static int getChangingConfigurations(@NonNull TypedArray r3) {
            return r3.getChangingConfigurations();
        }

        @DoNotInline
        public static void inflate(@NonNull Drawable r3, @NonNull Resources r4, @NonNull XmlPullParser r5, @NonNull AttributeSet r6, @Nullable Resources.Theme r7) throws IOException, XmlPullParserException {
            r3.inflate(r4, r5, r6, r7);
        }
    }

    private Compatibility() {
    }
}
