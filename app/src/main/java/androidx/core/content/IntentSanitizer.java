package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import androidx.core.util.Predicate;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class IntentSanitizer {
    private static final String TAG = "IntentSanitizer";
    private boolean mAllowAnyComponent;
    private boolean mAllowClipDataText;
    private boolean mAllowIdentifier;
    private boolean mAllowSelector;
    private boolean mAllowSourceBounds;
    private Predicate<String> mAllowedActions;
    private Predicate<String> mAllowedCategories;
    private Predicate<ClipData> mAllowedClipData;
    private Predicate<Uri> mAllowedClipDataUri;
    private Predicate<ComponentName> mAllowedComponents;
    private Predicate<Uri> mAllowedData;
    private Map<String, Predicate<Object>> mAllowedExtras;
    private int mAllowedFlags;
    private Predicate<String> mAllowedPackages;
    private Predicate<String> mAllowedTypes;

    /* JADX INFO: renamed from: androidx.core.content.IntentSanitizer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @RequiresApi(29)
    private static class Api29Impl {
        private Api29Impl() {
        }

        static String getIdentifier(Intent r3) {
            return r3.getIdentifier();
        }

        static Intent setIdentifier(Intent r3, String r4) {
            return r3.setIdentifier(r4);
        }
    }

    @RequiresApi(31)
    private static class Api31Impl {
        private Api31Impl() {
        }

        static void checkOtherMembers(int r3, ClipData.Item r4, Consumer<String> r5) {
            if (r4.getHtmlText() == null) goto L5;
        L10:
            r5.accept("ClipData item at position " + r3 + " contains htmlText, textLinks or intent: " + r4);
            return;
        L5:
            if (r4.getIntent() != null) goto L10;
            if (r4.getTextLinks() != null) goto L10;
        }
    }

    public static final class Builder {
        private static final int HISTORY_STACK_FLAGS = 2112614400;
        private static final int RECEIVER_FLAGS = 2015363072;
        private boolean mAllowAnyComponent;
        private boolean mAllowClipDataText;
        private boolean mAllowIdentifier;
        private boolean mAllowSelector;
        private boolean mAllowSomeComponents;
        private boolean mAllowSourceBounds;
        private Predicate<String> mAllowedActions;
        private Predicate<String> mAllowedCategories;
        private Predicate<ClipData> mAllowedClipData;
        private Predicate<Uri> mAllowedClipDataUri;
        private Predicate<ComponentName> mAllowedComponents;
        private Predicate<Uri> mAllowedData;
        private Map<String, Predicate<Object>> mAllowedExtras;
        private int mAllowedFlags;
        private Predicate<String> mAllowedPackages;
        private Predicate<String> mAllowedTypes;

        public Builder() {
            this.mAllowedActions = new m();
            this.mAllowedData = new n();
            this.mAllowedTypes = new o();
            this.mAllowedCategories = new p();
            this.mAllowedPackages = new q();
            this.mAllowedComponents = new r();
            this.mAllowedExtras = new HashMap();
            this.mAllowClipDataText = false;
            this.mAllowedClipDataUri = new s();
            this.mAllowedClipData = new t();
        }

        public static /* synthetic */ boolean a(ComponentName r3) {
            return false;
        }

        public static /* synthetic */ boolean b(String r3) {
            return false;
        }

        public static /* synthetic */ boolean c(String r3, ComponentName r4) {
            return r3.equals(r4.getPackageName());
        }

        public static /* synthetic */ boolean d(String r3, Uri r4) {
            return r3.equals(r4.getAuthority());
        }

        public static /* synthetic */ boolean e(Class r3, Predicate r4, Object r5) {
            if (r3.isInstance(r5) == true) goto L5;
            return false;
        L5:
            if (r4.test(r3.cast(r5)) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public static /* synthetic */ boolean f(String r3) {
            return false;
        }

        public static /* synthetic */ boolean g(String r3, Uri r4) {
            return r3.equals(r4.getAuthority());
        }

        public static /* synthetic */ boolean h(String r3, Uri r4) {
            return r3.equals(r4.getAuthority());
        }

        public static /* synthetic */ boolean i(Object r3) {
            return false;
        }

        public static /* synthetic */ boolean j(ComponentName r3) {
            return true;
        }

        public static /* synthetic */ boolean k(String r3) {
            return false;
        }

        public static /* synthetic */ boolean l(Uri r3) {
            return false;
        }

        public static /* synthetic */ boolean m(Uri r3) {
            return false;
        }

        public static /* synthetic */ boolean n(String r3, Uri r4) {
            return r3.equals(r4.getAuthority());
        }

        public static /* synthetic */ boolean o(Object r3) {
            return true;
        }

        public static /* synthetic */ boolean p(String r3) {
            return false;
        }

        public static /* synthetic */ boolean q(ClipData r3) {
            return false;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowAction(@NonNull String r3) {
            Preconditions.checkNotNull(r3);
            Objects.requireNonNull(r3);
            allowAction(new d(r3));
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowAnyComponent() {
            this.mAllowAnyComponent = true;
            this.mAllowedComponents = new i();
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowCategory(@NonNull String r3) {
            Preconditions.checkNotNull(r3);
            Objects.requireNonNull(r3);
            return allowCategory(new d(r3));
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowClipData(@NonNull Predicate<ClipData> r3) {
            Preconditions.checkNotNull(r3);
            this.mAllowedClipData = this.mAllowedClipData.or(r3);
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowClipDataText() {
            this.mAllowClipDataText = true;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowClipDataUri(@NonNull Predicate<Uri> r3) {
            Preconditions.checkNotNull(r3);
            this.mAllowedClipDataUri = this.mAllowedClipDataUri.or(r3);
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowClipDataUriWithAuthority(@NonNull final String r3) {
            Preconditions.checkNotNull(r3);
            return allowClipDataUri(new j(r3));
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowComponent(@NonNull final ComponentName r3) {
            Preconditions.checkNotNull(r3);
            Objects.requireNonNull(r3);
            return allowComponent(new h(r3));
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowComponentWithPackage(@NonNull final String r3) {
            Preconditions.checkNotNull(r3);
            return allowComponent(new e(r3));
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowData(@NonNull Predicate<Uri> r3) {
            Preconditions.checkNotNull(r3);
            this.mAllowedData = this.mAllowedData.or(r3);
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowDataWithAuthority(@NonNull final String r3) {
            Preconditions.checkNotNull(r3);
            allowData(new f(r3));
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowExtra(@NonNull String r3, @NonNull Class<?> r4) {
            return allowExtra(r3, r4, new u());
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowExtraOutput(@NonNull final String r3) {
            allowExtra("output", Uri.class, new c(r3));
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowExtraStream(@NonNull Predicate<Uri> r3) {
            allowExtra("android.intent.extra.STREAM", Uri.class, r3);
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowExtraStreamUriWithAuthority(@NonNull final String r3) {
            Preconditions.checkNotNull(r3);
            allowExtra("android.intent.extra.STREAM", Uri.class, new l(r3));
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowFlags(int r3) {
            this.mAllowedFlags = r3 | this.mAllowedFlags;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowHistoryStackFlags() {
            this.mAllowedFlags |= HISTORY_STACK_FLAGS;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowIdentifier() {
            this.mAllowIdentifier = true;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowPackage(@NonNull String r3) {
            Preconditions.checkNotNull(r3);
            Objects.requireNonNull(r3);
            return allowPackage(new d(r3));
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowReceiverFlags() {
            this.mAllowedFlags |= RECEIVER_FLAGS;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowSelector() {
            this.mAllowSelector = true;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowSourceBounds() {
            this.mAllowSourceBounds = true;
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowType(@NonNull String r3) {
            Preconditions.checkNotNull(r3);
            Objects.requireNonNull(r3);
            return allowType(new d(r3));
        }

        @NonNull
        public IntentSanitizer build() {
            boolean r3 = this.mAllowAnyComponent;
            if (r3 == true) goto L5;
        L6:
            if (r3 == false) goto L8;
        L12:
            IntentSanitizer r4 = new IntentSanitizer(null);
            IntentSanitizer.access$102(r4, this.mAllowedFlags);
            IntentSanitizer.access$202(r4, this.mAllowedActions);
            IntentSanitizer.access$302(r4, this.mAllowedData);
            IntentSanitizer.access$402(r4, this.mAllowedTypes);
            IntentSanitizer.access$502(r4, this.mAllowedCategories);
            IntentSanitizer.access$602(r4, this.mAllowedPackages);
            IntentSanitizer.access$702(r4, this.mAllowAnyComponent);
            IntentSanitizer.access$802(r4, this.mAllowedComponents);
            IntentSanitizer.access$902(r4, this.mAllowedExtras);
            IntentSanitizer.access$1002(r4, this.mAllowClipDataText);
            IntentSanitizer.access$1102(r4, this.mAllowedClipDataUri);
            IntentSanitizer.access$1202(r4, this.mAllowedClipData);
            IntentSanitizer.access$1302(r4, this.mAllowIdentifier);
            IntentSanitizer.access$1402(r4, this.mAllowSelector);
            IntentSanitizer.access$1502(r4, this.mAllowSourceBounds);
            return r4;
        L8:
            if (this.mAllowSomeComponents == true) goto L12;
        L11:
            throw new SecurityException("You must call either allowAnyComponent or one or more of the allowComponent methods; but not both.");
        L5:
            if (this.mAllowSomeComponents == true) goto L11;
            goto L6
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public <T> Builder allowExtra(@NonNull String r3, @NonNull final Class<T> r4, @NonNull final Predicate<T> r5) {
            Preconditions.checkNotNull(r3);
            Preconditions.checkNotNull(r4);
            Preconditions.checkNotNull(r5);
            return allowExtra(r3, new g(r4, r5));
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowExtraOutput(@NonNull Predicate<Uri> r3) {
            allowExtra("output", Uri.class, r3);
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowAction(@NonNull Predicate<String> r3) {
            Preconditions.checkNotNull(r3);
            this.mAllowedActions = this.mAllowedActions.or(r3);
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowCategory(@NonNull Predicate<String> r3) {
            Preconditions.checkNotNull(r3);
            this.mAllowedCategories = this.mAllowedCategories.or(r3);
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowComponent(@NonNull Predicate<ComponentName> r3) {
            Preconditions.checkNotNull(r3);
            this.mAllowSomeComponents = true;
            this.mAllowedComponents = this.mAllowedComponents.or(r3);
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowPackage(@NonNull Predicate<String> r3) {
            Preconditions.checkNotNull(r3);
            this.mAllowedPackages = this.mAllowedPackages.or(r3);
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowType(@NonNull Predicate<String> r3) {
            Preconditions.checkNotNull(r3);
            this.mAllowedTypes = this.mAllowedTypes.or(r3);
            return this;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public Builder allowExtra(@NonNull String r3, @NonNull Predicate<Object> r4) {
            Preconditions.checkNotNull(r3);
            Preconditions.checkNotNull(r4);
            Predicate<Object> r5 = this.mAllowedExtras.get(r3);
            if (r5 != null) goto L5;
            r5 = new k();
        L5:
            Predicate<Object> r6 = r5.or(r4);
            this.mAllowedExtras.put(r3, r6);
            return this;
        }
    }

    /* synthetic */ IntentSanitizer(AnonymousClass1 r3) {
        this();
    }

    public static /* synthetic */ void a(String r3) {
        throw new SecurityException(r3);
    }

    static /* synthetic */ boolean access$1002(IntentSanitizer r3, boolean r4) {
        r3.mAllowClipDataText = r4;
        return r4;
    }

    static /* synthetic */ int access$102(IntentSanitizer r3, int r4) {
        r3.mAllowedFlags = r4;
        return r4;
    }

    static /* synthetic */ Predicate access$1102(IntentSanitizer r3, Predicate r4) {
        r3.mAllowedClipDataUri = r4;
        return r4;
    }

    static /* synthetic */ Predicate access$1202(IntentSanitizer r3, Predicate r4) {
        r3.mAllowedClipData = r4;
        return r4;
    }

    static /* synthetic */ boolean access$1302(IntentSanitizer r3, boolean r4) {
        r3.mAllowIdentifier = r4;
        return r4;
    }

    static /* synthetic */ boolean access$1402(IntentSanitizer r3, boolean r4) {
        r3.mAllowSelector = r4;
        return r4;
    }

    static /* synthetic */ boolean access$1502(IntentSanitizer r3, boolean r4) {
        r3.mAllowSourceBounds = r4;
        return r4;
    }

    static /* synthetic */ Predicate access$202(IntentSanitizer r3, Predicate r4) {
        r3.mAllowedActions = r4;
        return r4;
    }

    static /* synthetic */ Predicate access$302(IntentSanitizer r3, Predicate r4) {
        r3.mAllowedData = r4;
        return r4;
    }

    static /* synthetic */ Predicate access$402(IntentSanitizer r3, Predicate r4) {
        r3.mAllowedTypes = r4;
        return r4;
    }

    static /* synthetic */ Predicate access$502(IntentSanitizer r3, Predicate r4) {
        r3.mAllowedCategories = r4;
        return r4;
    }

    static /* synthetic */ Predicate access$602(IntentSanitizer r3, Predicate r4) {
        r3.mAllowedPackages = r4;
        return r4;
    }

    static /* synthetic */ boolean access$702(IntentSanitizer r3, boolean r4) {
        r3.mAllowAnyComponent = r4;
        return r4;
    }

    static /* synthetic */ Predicate access$802(IntentSanitizer r3, Predicate r4) {
        r3.mAllowedComponents = r4;
        return r4;
    }

    static /* synthetic */ Map access$902(IntentSanitizer r3, Map r4) {
        r3.mAllowedExtras = r4;
        return r4;
    }

    public static /* synthetic */ void b(String r3) {
    }

    private static void checkOtherMembers(int r3, ClipData.Item r4, Consumer<String> r5) {
        if (r4.getHtmlText() == null) goto L5;
    L8:
        r5.accept("ClipData item at position " + r3 + " contains htmlText, textLinks or intent: " + r4);
        return;
    L5:
        if (r4.getIntent() != null) goto L8;
    }

    private void putExtra(Intent r3, String r4, Object r5) {
        if (r5 != null) goto L6;
        r3.getExtras().putString(r4, null);
        return;
    L6:
        if ((r5 instanceof Parcelable) == false) goto L10;
        r3.putExtra(r4, (Parcelable) r5);
        return;
    L10:
        if ((r5 instanceof Parcelable[]) == false) goto L14;
        r3.putExtra(r4, (Parcelable[]) r5);
        return;
    L14:
        if ((r5 instanceof Serializable) == false) goto L18;
        r3.putExtra(r4, (Serializable) r5);
        return;
    L18:
        throw new IllegalArgumentException("Unsupported type " + r5.getClass());
    }

    static void sanitizeClipData(@NonNull Intent r7, Intent r8, Predicate<ClipData> r9, boolean r10, Predicate<Uri> r11, Consumer<String> r12) {
        ClipData r13 = r7.getClipData();
        if (r13 == null) goto L50;
        if (r9 != null) goto L7;
    L10:
        int r3 = 0;
        ClipData r4 = null;
    L12:
        if (r3 >= r13.getItemCount()) goto L42;
        ClipData.Item r5 = r13.getItemAt(r3);
        if (Build.VERSION.SDK_INT < 31) goto L16;
        Api31Impl.checkOtherMembers(r3, r5, r12);
    L17:
        if (r10 == false) goto L20;
        CharSequence r6 = r5.getText();
    L24:
        if (r11 != null) goto L29;
        if (r5.getUri() == null) goto L34;
        r12.accept("Item URI is not allowed. Item position: " + r3 + ". URI: " + r5.getUri());
    L34:
        Uri r14 = null;
    L36:
        if (r6 != null) goto L38;
        if (r14 != null) goto L38;
    L41:
        r3 = r3 + 1;
    L38:
        if (r4 != null) goto L40;
        r4 = new ClipData(r13.getDescription(), new ClipData.Item(r6, null, r14));
        goto L41
    L40:
        r4.addItem(new ClipData.Item(r6, null, r14));
        goto L41
    L29:
        if (r5.getUri() != null) goto L31;
    L35:
        r14 = r5.getUri();
        goto L36
    L31:
        if (r11.test(r5.getUri()) == true) goto L35;
        r12.accept("Item URI is not allowed. Item position: " + r3 + ". URI: " + r5.getUri());
        goto L34
    L20:
        if (r5.getText() == null) goto L22;
        r12.accept("Item text cannot contain value. Item position: " + r3 + ". Text: " + r5.getText());
    L22:
        r6 = null;
        goto L24
    L16:
        checkOtherMembers(r3, r5, r12);
        goto L17
    L42:
        if (r4 == null) goto L49;
        r8.setClipData(r4);
        return;
    L49:
        return;
    L7:
        if (r9.test(r13) == false) goto L10;
        r8.setClipData(r13);
        return;
    }

    @NonNull
    public Intent sanitize(@NonNull Intent r8, @NonNull Consumer<String> r9) {
        Intent r3 = new Intent();
        ComponentName r4 = r8.getComponent();
        if (this.mAllowAnyComponent == false) goto L6;
        if (r4 != null) goto L6;
    L7:
        r3.setComponent(r4);
    L9:
        String r5 = r8.getPackage();
        if (r5 != null) goto L12;
    L15:
        r3.setPackage(r5);
    L16:
        int r6 = this.mAllowedFlags | r8.getFlags();
        int r7 = this.mAllowedFlags;
        if (r6 != r7) goto L19;
        r3.setFlags(r8.getFlags());
    L20:
        String r10 = r8.getAction();
        if (r10 != null) goto L23;
    L26:
        r3.setAction(r10);
    L27:
        Uri r11 = r8.getData();
        if (r11 != null) goto L30;
    L33:
        r3.setData(r11);
    L34:
        String r12 = r8.getType();
        if (r12 != null) goto L37;
    L40:
        r3.setDataAndType(r3.getData(), r12);
    L41:
        Set<String> r13 = r8.getCategories();
        if (r13 == null) goto L50;
        Iterator<String> r14 = r13.iterator();
    L45:
        if (r14.hasNext() == false) goto L50;
        String r15 = r14.next();
        if (this.mAllowedCategories.test(r15) == true) goto L48;
        r9.accept("Category is not allowed: " + r15);
        goto L45
    L48:
        r3.addCategory(r15);
    L50:
        Bundle r16 = r8.getExtras();
        if (r16 == null) goto L71;
        Iterator<String> r17 = r16.keySet().iterator();
    L54:
        if (r17.hasNext() == false) goto L71;
        String r18 = r17.next();
        if (r18.equals("android.intent.extra.STREAM") == false) goto L61;
        if ((this.mAllowedFlags & 1) != 0) goto L61;
        r9.accept("Allowing Extra Stream requires also allowing at least  FLAG_GRANT_READ_URI_PERMISSION Flag.");
    L61:
        if (r18.equals("output") == false) goto L65;
        if (((~this.mAllowedFlags) & 3) == 0) goto L65;
        r9.accept("Allowing Extra Output requires also allowing FLAG_GRANT_READ_URI_PERMISSION and FLAG_GRANT_WRITE_URI_PERMISSION Flags.");
    L65:
        Object r19 = r16.get(r18);
        Predicate<Object> r20 = this.mAllowedExtras.get(r18);
        if (r20 == null) goto L70;
        if (r20.test(r19) == false) goto L70;
        putExtra(r3, r18, r19);
    L70:
        r9.accept("Extra is not allowed. Key: " + r18 + ". Value: " + r19);
    L71:
        sanitizeClipData(r8, r3, this.mAllowedClipData, this.mAllowClipDataText, this.mAllowedClipDataUri, r9);
        if (Build.VERSION.SDK_INT < 29) goto L80;
        if (this.mAllowIdentifier == false) goto L77;
        Api29Impl.setIdentifier(r3, Api29Impl.getIdentifier(r8));
        goto L80
    L77:
        if (Api29Impl.getIdentifier(r8) == null) goto L80;
        r9.accept("Identifier is not allowed: " + Api29Impl.getIdentifier(r8));
    L80:
        if (this.mAllowSelector == false) goto L83;
        r3.setSelector(r8.getSelector());
    L86:
        if (this.mAllowSourceBounds == false) goto L90;
        r3.setSourceBounds(r8.getSourceBounds());
        return r3;
    L90:
        if (r8.getSourceBounds() == null) goto L92;
        r9.accept("SourceBounds is not allowed: " + r8.getSourceBounds());
    L92:
        return r3;
    L83:
        if (r8.getSelector() == null) goto L86;
        r9.accept("Selector is not allowed: " + r8.getSelector());
        goto L86
    L37:
        if (this.mAllowedTypes.test(r12) == true) goto L40;
        r9.accept("Type is not allowed: " + r12);
        goto L41
    L30:
        if (this.mAllowedData.test(r11) == true) goto L33;
        r9.accept("Data is not allowed: " + r11);
        goto L34
    L23:
        if (this.mAllowedActions.test(r10) == true) goto L26;
        r9.accept("Action is not allowed: " + r10);
        goto L27
    L19:
        r3.setFlags(r8.getFlags() & r7);
        r9.accept("The intent contains flags that are not allowed: 0x" + Integer.toHexString(r8.getFlags() & (~this.mAllowedFlags)));
        goto L20
    L12:
        if (this.mAllowedPackages.test(r5) == true) goto L15;
        r9.accept("Package is not allowed: " + r5);
    L6:
        if (this.mAllowedComponents.test(r4) == true) goto L7;
        r9.accept("Component is not allowed: " + r4);
        r3.setComponent(new ComponentName("android", "java.lang.Void"));
        goto L9
    }

    @NonNull
    public Intent sanitizeByFiltering(@NonNull Intent r3) {
        return sanitize(r3, new b());
    }

    @NonNull
    public Intent sanitizeByThrowing(@NonNull Intent r3) {
        return sanitize(r3, new a());
    }

    private IntentSanitizer() {
    }
}
