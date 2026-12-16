package gatewayprotocol.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class InitializationResponseOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.InitializationResponseOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81859a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81859a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81859a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81859a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81859a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81859a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81859a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81859a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class InitializationResponse extends GeneratedMessageLite<InitializationResponse, Builder> implements InitializationResponseOrBuilder {
        public static final int COUNT_OF_LAST_SHOWN_CAMPAIGNS_FIELD_NUMBER = 5;
        private static final InitializationResponse DEFAULT_INSTANCE = null;
        public static final int ERROR_FIELD_NUMBER = 3;
        public static final int MODULES_FIELD_NUMBER = 9;
        public static final int NATIVE_CONFIGURATION_FIELD_NUMBER = 1;
        private static volatile Parser<InitializationResponse> PARSER = null;
        public static final int REQUEST_URL_OVERRIDES_FIELD_NUMBER = 8;
        public static final int SCAR_ELIGIBLE_FORMATS_FIELD_NUMBER = 7;
        public static final int SCAR_PLACEMENTS_FIELD_NUMBER = 6;
        public static final int TRIGGER_INITIALIZATION_COMPLETED_REQUEST_FIELD_NUMBER = 4;
        public static final int UNIVERSAL_REQUEST_URL_FIELD_NUMBER = 2;
        private static final Internal.ListAdapter.Converter<Integer, AdFormatOuterClass.AdFormat> scarEligibleFormats_converter_ = null;
        private int bitField0_;
        private int countOfLastShownCampaigns_;
        private ErrorOuterClass.Error error_;
        private Internal.ProtobufList<ModuleOuterClass.Module> modules_;
        private NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration_;
        private Internal.ProtobufList<RequestUrlOverride> requestUrlOverrides_;
        private int scarEligibleFormatsMemoizedSerializedSize;
        private Internal.IntList scarEligibleFormats_;
        private MapFieldLite<String, Placement> scarPlacements_;
        private boolean triggerInitializationCompletedRequest_;
        private String universalRequestUrl_;

        public static final class Builder extends GeneratedMessageLite.Builder<InitializationResponse, Builder> implements InitializationResponseOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAllModules(Iterable<? extends ModuleOuterClass.Module> r3) {
                copyOnWrite();
                InitializationResponse.access$4400((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder addAllRequestUrlOverrides(Iterable<? extends RequestUrlOverride> r3) {
                copyOnWrite();
                InitializationResponse.access$3800((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder addAllScarEligibleFormats(Iterable<? extends AdFormatOuterClass.AdFormat> r3) {
                copyOnWrite();
                InitializationResponse.access$3000((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder addAllScarEligibleFormatsValue(Iterable<Integer> r3) {
                copyOnWrite();
                InitializationResponse.access$3400((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder addModules(ModuleOuterClass.Module r3) {
                copyOnWrite();
                InitializationResponse.access$4200((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder addRequestUrlOverrides(RequestUrlOverride r3) {
                copyOnWrite();
                InitializationResponse.access$3600((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder addScarEligibleFormats(AdFormatOuterClass.AdFormat r3) {
                copyOnWrite();
                InitializationResponse.access$2900((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder addScarEligibleFormatsValue(int r3) {
                copyOnWrite();
                InitializationResponse.access$3300((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder clearCountOfLastShownCampaigns() {
                copyOnWrite();
                InitializationResponse.access$2600((InitializationResponse) this.instance);
                return this;
            }

            public Builder clearError() {
                copyOnWrite();
                InitializationResponse.access$2200((InitializationResponse) this.instance);
                return this;
            }

            public Builder clearModules() {
                copyOnWrite();
                InitializationResponse.access$4500((InitializationResponse) this.instance);
                return this;
            }

            public Builder clearNativeConfiguration() {
                copyOnWrite();
                InitializationResponse.access$1600((InitializationResponse) this.instance);
                return this;
            }

            public Builder clearRequestUrlOverrides() {
                copyOnWrite();
                InitializationResponse.access$3900((InitializationResponse) this.instance);
                return this;
            }

            public Builder clearScarEligibleFormats() {
                copyOnWrite();
                InitializationResponse.access$3100((InitializationResponse) this.instance);
                return this;
            }

            public Builder clearScarPlacements() {
                copyOnWrite();
                InitializationResponse.access$2700((InitializationResponse) this.instance).clear();
                return this;
            }

            public Builder clearTriggerInitializationCompletedRequest() {
                copyOnWrite();
                InitializationResponse.access$2400((InitializationResponse) this.instance);
                return this;
            }

            public Builder clearUniversalRequestUrl() {
                copyOnWrite();
                InitializationResponse.access$1800((InitializationResponse) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public boolean containsScarPlacements(String r3) {
                r3.getClass();
                return ((InitializationResponse) this.instance).getScarPlacementsMap().containsKey(r3);
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public int getCountOfLastShownCampaigns() {
                return ((InitializationResponse) this.instance).getCountOfLastShownCampaigns();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public ErrorOuterClass.Error getError() {
                return ((InitializationResponse) this.instance).getError();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public ModuleOuterClass.Module getModules(int r3) {
                return ((InitializationResponse) this.instance).getModules(r3);
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public int getModulesCount() {
                return ((InitializationResponse) this.instance).getModulesCount();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public List<ModuleOuterClass.Module> getModulesList() {
                return Collections.unmodifiableList(((InitializationResponse) this.instance).getModulesList());
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public NativeConfigurationOuterClass.NativeConfiguration getNativeConfiguration() {
                return ((InitializationResponse) this.instance).getNativeConfiguration();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public RequestUrlOverride getRequestUrlOverrides(int r3) {
                return ((InitializationResponse) this.instance).getRequestUrlOverrides(r3);
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public int getRequestUrlOverridesCount() {
                return ((InitializationResponse) this.instance).getRequestUrlOverridesCount();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public List<RequestUrlOverride> getRequestUrlOverridesList() {
                return Collections.unmodifiableList(((InitializationResponse) this.instance).getRequestUrlOverridesList());
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public AdFormatOuterClass.AdFormat getScarEligibleFormats(int r3) {
                return ((InitializationResponse) this.instance).getScarEligibleFormats(r3);
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public int getScarEligibleFormatsCount() {
                return ((InitializationResponse) this.instance).getScarEligibleFormatsCount();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public List<AdFormatOuterClass.AdFormat> getScarEligibleFormatsList() {
                return ((InitializationResponse) this.instance).getScarEligibleFormatsList();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public int getScarEligibleFormatsValue(int r3) {
                return ((InitializationResponse) this.instance).getScarEligibleFormatsValue(r3);
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public List<Integer> getScarEligibleFormatsValueList() {
                return Collections.unmodifiableList(((InitializationResponse) this.instance).getScarEligibleFormatsValueList());
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            @Deprecated
            public Map<String, Placement> getScarPlacements() {
                return getScarPlacementsMap();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public int getScarPlacementsCount() {
                return ((InitializationResponse) this.instance).getScarPlacementsMap().size();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public Map<String, Placement> getScarPlacementsMap() {
                return Collections.unmodifiableMap(((InitializationResponse) this.instance).getScarPlacementsMap());
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public Placement getScarPlacementsOrDefault(String r3, Placement r4) {
                r3.getClass();
                Map<String, Placement> r5 = ((InitializationResponse) this.instance).getScarPlacementsMap();
                if (r5.containsKey(r3) == true) goto L5;
                return r4;
            L5:
                return r5.get(r3);
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public Placement getScarPlacementsOrThrow(String r3) {
                r3.getClass();
                Map<String, Placement> r4 = ((InitializationResponse) this.instance).getScarPlacementsMap();
                if (r4.containsKey(r3) == false) goto L7;
                return r4.get(r3);
            L7:
                throw new IllegalArgumentException();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public boolean getTriggerInitializationCompletedRequest() {
                return ((InitializationResponse) this.instance).getTriggerInitializationCompletedRequest();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public String getUniversalRequestUrl() {
                return ((InitializationResponse) this.instance).getUniversalRequestUrl();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public ByteString getUniversalRequestUrlBytes() {
                return ((InitializationResponse) this.instance).getUniversalRequestUrlBytes();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public boolean hasError() {
                return ((InitializationResponse) this.instance).hasError();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public boolean hasNativeConfiguration() {
                return ((InitializationResponse) this.instance).hasNativeConfiguration();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
            public boolean hasUniversalRequestUrl() {
                return ((InitializationResponse) this.instance).hasUniversalRequestUrl();
            }

            public Builder mergeError(ErrorOuterClass.Error r3) {
                copyOnWrite();
                InitializationResponse.access$2100((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder mergeNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration r3) {
                copyOnWrite();
                InitializationResponse.access$1500((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder putAllScarPlacements(Map<String, Placement> r3) {
                copyOnWrite();
                InitializationResponse.access$2700((InitializationResponse) this.instance).putAll(r3);
                return this;
            }

            public Builder putScarPlacements(String r3, Placement r4) {
                r3.getClass();
                r4.getClass();
                copyOnWrite();
                InitializationResponse.access$2700((InitializationResponse) this.instance).put(r3, r4);
                return this;
            }

            public Builder removeModules(int r3) {
                copyOnWrite();
                InitializationResponse.access$4600((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder removeRequestUrlOverrides(int r3) {
                copyOnWrite();
                InitializationResponse.access$4000((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder removeScarPlacements(String r3) {
                r3.getClass();
                copyOnWrite();
                InitializationResponse.access$2700((InitializationResponse) this.instance).remove(r3);
                return this;
            }

            public Builder setCountOfLastShownCampaigns(int r3) {
                copyOnWrite();
                InitializationResponse.access$2500((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder setError(ErrorOuterClass.Error r3) {
                copyOnWrite();
                InitializationResponse.access$2000((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder setModules(int r3, ModuleOuterClass.Module r4) {
                copyOnWrite();
                InitializationResponse.access$4100((InitializationResponse) this.instance, r3, r4);
                return this;
            }

            public Builder setNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration r3) {
                copyOnWrite();
                InitializationResponse.access$1400((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder setRequestUrlOverrides(int r3, RequestUrlOverride r4) {
                copyOnWrite();
                InitializationResponse.access$3500((InitializationResponse) this.instance, r3, r4);
                return this;
            }

            public Builder setScarEligibleFormats(int r3, AdFormatOuterClass.AdFormat r4) {
                copyOnWrite();
                InitializationResponse.access$2800((InitializationResponse) this.instance, r3, r4);
                return this;
            }

            public Builder setScarEligibleFormatsValue(int r3, int r4) {
                copyOnWrite();
                InitializationResponse.access$3200((InitializationResponse) this.instance, r3, r4);
                return this;
            }

            public Builder setTriggerInitializationCompletedRequest(boolean r3) {
                copyOnWrite();
                InitializationResponse.access$2300((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder setUniversalRequestUrl(String r3) {
                copyOnWrite();
                InitializationResponse.access$1700((InitializationResponse) this.instance, r3);
                return this;
            }

            public Builder setUniversalRequestUrlBytes(ByteString r3) {
                copyOnWrite();
                InitializationResponse.access$1900((InitializationResponse) this.instance, r3);
                return this;
            }

            private Builder() {
                super(InitializationResponse.access$1300());
            }

            public Builder addModules(int r3, ModuleOuterClass.Module r4) {
                copyOnWrite();
                InitializationResponse.access$4300((InitializationResponse) this.instance, r3, r4);
                return this;
            }

            public Builder addRequestUrlOverrides(int r3, RequestUrlOverride r4) {
                copyOnWrite();
                InitializationResponse.access$3700((InitializationResponse) this.instance, r3, r4);
                return this;
            }

            public Builder setError(ErrorOuterClass.Error.Builder r3) {
                copyOnWrite();
                InitializationResponse.access$2000((InitializationResponse) this.instance, r3.build());
                return this;
            }

            public Builder setModules(int r3, ModuleOuterClass.Module.Builder r4) {
                copyOnWrite();
                InitializationResponse.access$4100((InitializationResponse) this.instance, r3, r4.build());
                return this;
            }

            public Builder setNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration.Builder r3) {
                copyOnWrite();
                InitializationResponse.access$1400((InitializationResponse) this.instance, r3.build());
                return this;
            }

            public Builder setRequestUrlOverrides(int r3, RequestUrlOverride.Builder r4) {
                copyOnWrite();
                InitializationResponse.access$3500((InitializationResponse) this.instance, r3, r4.build());
                return this;
            }

            public Builder addModules(ModuleOuterClass.Module.Builder r3) {
                copyOnWrite();
                InitializationResponse.access$4200((InitializationResponse) this.instance, r3.build());
                return this;
            }

            public Builder addRequestUrlOverrides(RequestUrlOverride.Builder r3) {
                copyOnWrite();
                InitializationResponse.access$3600((InitializationResponse) this.instance, r3.build());
                return this;
            }

            public Builder addModules(int r3, ModuleOuterClass.Module.Builder r4) {
                copyOnWrite();
                InitializationResponse.access$4300((InitializationResponse) this.instance, r3, r4.build());
                return this;
            }

            public Builder addRequestUrlOverrides(int r3, RequestUrlOverride.Builder r4) {
                copyOnWrite();
                InitializationResponse.access$3700((InitializationResponse) this.instance, r3, r4.build());
                return this;
            }
        }

        private static final class ScarPlacementsDefaultEntryHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final MapEntryLite f81860a = null;

            static {
                f81860a = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Placement.getDefaultInstance());
            }
        }

        static {
            scarEligibleFormats_converter_ = new AnonymousClass1();
            InitializationResponse r3 = new InitializationResponse();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(InitializationResponse.class, r3);
        }

        private InitializationResponse() {
            this.scarPlacements_ = MapFieldLite.emptyMapField();
            this.universalRequestUrl_ = "";
            this.scarEligibleFormats_ = GeneratedMessageLite.emptyIntList();
            this.requestUrlOverrides_ = GeneratedMessageLite.emptyProtobufList();
            this.modules_ = GeneratedMessageLite.emptyProtobufList();
        }

        static /* synthetic */ InitializationResponse access$1300() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$1400(InitializationResponse r3, NativeConfigurationOuterClass.NativeConfiguration r4) {
            r3.setNativeConfiguration(r4);
        }

        static /* synthetic */ void access$1500(InitializationResponse r3, NativeConfigurationOuterClass.NativeConfiguration r4) {
            r3.mergeNativeConfiguration(r4);
        }

        static /* synthetic */ void access$1600(InitializationResponse r3) {
            r3.clearNativeConfiguration();
        }

        static /* synthetic */ void access$1700(InitializationResponse r3, String r4) {
            r3.setUniversalRequestUrl(r4);
        }

        static /* synthetic */ void access$1800(InitializationResponse r3) {
            r3.clearUniversalRequestUrl();
        }

        static /* synthetic */ void access$1900(InitializationResponse r3, ByteString r4) {
            r3.setUniversalRequestUrlBytes(r4);
        }

        static /* synthetic */ void access$2000(InitializationResponse r3, ErrorOuterClass.Error r4) {
            r3.setError(r4);
        }

        static /* synthetic */ void access$2100(InitializationResponse r3, ErrorOuterClass.Error r4) {
            r3.mergeError(r4);
        }

        static /* synthetic */ void access$2200(InitializationResponse r3) {
            r3.clearError();
        }

        static /* synthetic */ void access$2300(InitializationResponse r3, boolean r4) {
            r3.setTriggerInitializationCompletedRequest(r4);
        }

        static /* synthetic */ void access$2400(InitializationResponse r3) {
            r3.clearTriggerInitializationCompletedRequest();
        }

        static /* synthetic */ void access$2500(InitializationResponse r3, int r4) {
            r3.setCountOfLastShownCampaigns(r4);
        }

        static /* synthetic */ void access$2600(InitializationResponse r3) {
            r3.clearCountOfLastShownCampaigns();
        }

        static /* synthetic */ Map access$2700(InitializationResponse r3) {
            return r3.getMutableScarPlacementsMap();
        }

        static /* synthetic */ void access$2800(InitializationResponse r3, int r4, AdFormatOuterClass.AdFormat r5) {
            r3.setScarEligibleFormats(r4, r5);
        }

        static /* synthetic */ void access$2900(InitializationResponse r3, AdFormatOuterClass.AdFormat r4) {
            r3.addScarEligibleFormats(r4);
        }

        static /* synthetic */ void access$3000(InitializationResponse r3, Iterable r4) {
            r3.addAllScarEligibleFormats(r4);
        }

        static /* synthetic */ void access$3100(InitializationResponse r3) {
            r3.clearScarEligibleFormats();
        }

        static /* synthetic */ void access$3200(InitializationResponse r3, int r4, int r5) {
            r3.setScarEligibleFormatsValue(r4, r5);
        }

        static /* synthetic */ void access$3300(InitializationResponse r3, int r4) {
            r3.addScarEligibleFormatsValue(r4);
        }

        static /* synthetic */ void access$3400(InitializationResponse r3, Iterable r4) {
            r3.addAllScarEligibleFormatsValue(r4);
        }

        static /* synthetic */ void access$3500(InitializationResponse r3, int r4, RequestUrlOverride r5) {
            r3.setRequestUrlOverrides(r4, r5);
        }

        static /* synthetic */ void access$3600(InitializationResponse r3, RequestUrlOverride r4) {
            r3.addRequestUrlOverrides(r4);
        }

        static /* synthetic */ void access$3700(InitializationResponse r3, int r4, RequestUrlOverride r5) {
            r3.addRequestUrlOverrides(r4, r5);
        }

        static /* synthetic */ void access$3800(InitializationResponse r3, Iterable r4) {
            r3.addAllRequestUrlOverrides(r4);
        }

        static /* synthetic */ void access$3900(InitializationResponse r3) {
            r3.clearRequestUrlOverrides();
        }

        static /* synthetic */ void access$4000(InitializationResponse r3, int r4) {
            r3.removeRequestUrlOverrides(r4);
        }

        static /* synthetic */ void access$4100(InitializationResponse r3, int r4, ModuleOuterClass.Module r5) {
            r3.setModules(r4, r5);
        }

        static /* synthetic */ void access$4200(InitializationResponse r3, ModuleOuterClass.Module r4) {
            r3.addModules(r4);
        }

        static /* synthetic */ void access$4300(InitializationResponse r3, int r4, ModuleOuterClass.Module r5) {
            r3.addModules(r4, r5);
        }

        static /* synthetic */ void access$4400(InitializationResponse r3, Iterable r4) {
            r3.addAllModules(r4);
        }

        static /* synthetic */ void access$4500(InitializationResponse r3) {
            r3.clearModules();
        }

        static /* synthetic */ void access$4600(InitializationResponse r3, int r4) {
            r3.removeModules(r4);
        }

        private void addAllModules(Iterable<? extends ModuleOuterClass.Module> r3) {
            ensureModulesIsMutable();
            AbstractMessageLite.addAll(r3, this.modules_);
        }

        private void addAllRequestUrlOverrides(Iterable<? extends RequestUrlOverride> r3) {
            ensureRequestUrlOverridesIsMutable();
            AbstractMessageLite.addAll(r3, this.requestUrlOverrides_);
        }

        private void addAllScarEligibleFormats(Iterable<? extends AdFormatOuterClass.AdFormat> r3) {
            ensureScarEligibleFormatsIsMutable();
            Iterator<? extends AdFormatOuterClass.AdFormat> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            AdFormatOuterClass.AdFormat r5 = r4.next();
            this.scarEligibleFormats_.addInt(r5.getNumber());
            goto L4
        }

        private void addAllScarEligibleFormatsValue(Iterable<Integer> r3) {
            ensureScarEligibleFormatsIsMutable();
            Iterator<Integer> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            int r5 = r4.next().intValue();
            this.scarEligibleFormats_.addInt(r5);
            goto L4
        }

        private void addModules(ModuleOuterClass.Module r3) {
            r3.getClass();
            ensureModulesIsMutable();
            this.modules_.add(r3);
        }

        private void addRequestUrlOverrides(RequestUrlOverride r3) {
            r3.getClass();
            ensureRequestUrlOverridesIsMutable();
            this.requestUrlOverrides_.add(r3);
        }

        private void addScarEligibleFormats(AdFormatOuterClass.AdFormat r3) {
            r3.getClass();
            ensureScarEligibleFormatsIsMutable();
            this.scarEligibleFormats_.addInt(r3.getNumber());
        }

        private void addScarEligibleFormatsValue(int r3) {
            ensureScarEligibleFormatsIsMutable();
            this.scarEligibleFormats_.addInt(r3);
        }

        private void clearCountOfLastShownCampaigns() {
            this.countOfLastShownCampaigns_ = 0;
        }

        private void clearError() {
            this.error_ = null;
            this.bitField0_ &= -5;
        }

        private void clearModules() {
            this.modules_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearNativeConfiguration() {
            this.nativeConfiguration_ = null;
            this.bitField0_ &= -2;
        }

        private void clearRequestUrlOverrides() {
            this.requestUrlOverrides_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearScarEligibleFormats() {
            this.scarEligibleFormats_ = GeneratedMessageLite.emptyIntList();
        }

        private void clearTriggerInitializationCompletedRequest() {
            this.triggerInitializationCompletedRequest_ = false;
        }

        private void clearUniversalRequestUrl() {
            this.bitField0_ &= -3;
            this.universalRequestUrl_ = getDefaultInstance().getUniversalRequestUrl();
        }

        private void ensureModulesIsMutable() {
            Internal.ProtobufList<ModuleOuterClass.Module> r3 = this.modules_;
            if (r3.isModifiable() == true) goto L6;
            this.modules_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        private void ensureRequestUrlOverridesIsMutable() {
            Internal.ProtobufList<RequestUrlOverride> r3 = this.requestUrlOverrides_;
            if (r3.isModifiable() == true) goto L6;
            this.requestUrlOverrides_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        private void ensureScarEligibleFormatsIsMutable() {
            Internal.IntList r3 = this.scarEligibleFormats_;
            if (r3.isModifiable() == true) goto L6;
            this.scarEligibleFormats_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static InitializationResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private Map<String, Placement> getMutableScarPlacementsMap() {
            return internalGetMutableScarPlacements();
        }

        private MapFieldLite<String, Placement> internalGetMutableScarPlacements() {
            if (this.scarPlacements_.isMutable() == true) goto L6;
            this.scarPlacements_ = this.scarPlacements_.mutableCopy();
        L6:
            return this.scarPlacements_;
        }

        private MapFieldLite<String, Placement> internalGetScarPlacements() {
            return this.scarPlacements_;
        }

        private void mergeError(ErrorOuterClass.Error r3) {
            r3.getClass();
            ErrorOuterClass.Error r4 = this.error_;
            if (r4 != null) goto L5;
        L7:
            this.error_ = r3;
        L8:
            this.bitField0_ |= 4;
            return;
        L5:
            if (r4 == ErrorOuterClass.Error.getDefaultInstance()) goto L7;
            this.error_ = ErrorOuterClass.Error.newBuilder(this.error_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration r3) {
            r3.getClass();
            NativeConfigurationOuterClass.NativeConfiguration r4 = this.nativeConfiguration_;
            if (r4 != null) goto L5;
        L7:
            this.nativeConfiguration_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == NativeConfigurationOuterClass.NativeConfiguration.getDefaultInstance()) goto L7;
            this.nativeConfiguration_ = NativeConfigurationOuterClass.NativeConfiguration.newBuilder(this.nativeConfiguration_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static InitializationResponse parseDelimitedFrom(InputStream r3) throws IOException {
            return (InitializationResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationResponse parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (InitializationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<InitializationResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeModules(int r3) {
            ensureModulesIsMutable();
            this.modules_.remove(r3);
        }

        private void removeRequestUrlOverrides(int r3) {
            ensureRequestUrlOverridesIsMutable();
            this.requestUrlOverrides_.remove(r3);
        }

        private void setCountOfLastShownCampaigns(int r3) {
            this.countOfLastShownCampaigns_ = r3;
        }

        private void setError(ErrorOuterClass.Error r3) {
            r3.getClass();
            this.error_ = r3;
            this.bitField0_ |= 4;
        }

        private void setModules(int r3, ModuleOuterClass.Module r4) {
            r4.getClass();
            ensureModulesIsMutable();
            this.modules_.set(r3, r4);
        }

        private void setNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration r3) {
            r3.getClass();
            this.nativeConfiguration_ = r3;
            this.bitField0_ |= 1;
        }

        private void setRequestUrlOverrides(int r3, RequestUrlOverride r4) {
            r4.getClass();
            ensureRequestUrlOverridesIsMutable();
            this.requestUrlOverrides_.set(r3, r4);
        }

        private void setScarEligibleFormats(int r3, AdFormatOuterClass.AdFormat r4) {
            r4.getClass();
            ensureScarEligibleFormatsIsMutable();
            this.scarEligibleFormats_.setInt(r3, r4.getNumber());
        }

        private void setScarEligibleFormatsValue(int r3, int r4) {
            ensureScarEligibleFormatsIsMutable();
            this.scarEligibleFormats_.setInt(r3, r4);
        }

        private void setTriggerInitializationCompletedRequest(boolean r3) {
            this.triggerInitializationCompletedRequest_ = r3;
        }

        private void setUniversalRequestUrl(String r3) {
            r3.getClass();
            this.bitField0_ |= 2;
            this.universalRequestUrl_ = r3;
        }

        private void setUniversalRequestUrlBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.universalRequestUrl_ = r3.toStringUtf8();
            this.bitField0_ |= 2;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public boolean containsScarPlacements(String r3) {
            r3.getClass();
            return internalGetScarPlacements().containsKey(r3);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r14, Object r15, Object r16) {
            AnonymousClass1 r3 = null;
            switch(AnonymousClass1.f81859a[r14.ordinal()]) {
                case 1: goto L30;
                case 2: goto L28;
                case 3: goto L25;
                case 4: goto L24;
                case 5: goto L9;
                case 6: goto L8;
                case 7: goto L6;
                default: goto L5;
            };
        L6:
            return null;
        L9:
            Parser<InitializationResponse> r17 = PARSER;
            if (r17 == null) goto L12;
            return r17;
        L12:
            monitor-enter(InitializationResponse.class);
            Parser r18 = PARSER;     // Catch: Throwable -> L16
            if (r18 != null) goto L18;
            r18 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r18;     // Catch: Throwable -> L16
        L18:
            monitor-exit(InitializationResponse.class);     // Catch: Throwable -> L16
            return r18;
        L16:
            th = move-exception;
            throw th;
        L25:
            Object[] r19 = {"bitField0_", "nativeConfiguration_", "universalRequestUrl_", "error_", "triggerInitializationCompletedRequest_", "countOfLastShownCampaigns_", "scarPlacements_", ScarPlacementsDefaultEntryHolder.f81860a, "scarEligibleFormats_", "requestUrlOverrides_", RequestUrlOverride.class, "modules_", ModuleOuterClass.Module.class};
            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0001\u0003\u0000\u0001ဉ\u0000\u0002ለ\u0001\u0003ဉ\u0002\u0004\u0007\u0005\u0004\u00062\u0007,\b\u001b\t\u001b", r19);
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r3);
        L30:
            return new InitializationResponse();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public int getCountOfLastShownCampaigns() {
            return this.countOfLastShownCampaigns_;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public ErrorOuterClass.Error getError() {
            ErrorOuterClass.Error r3 = this.error_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return ErrorOuterClass.Error.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public ModuleOuterClass.Module getModules(int r3) {
            return this.modules_.get(r3);
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public int getModulesCount() {
            return this.modules_.size();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public List<ModuleOuterClass.Module> getModulesList() {
            return this.modules_;
        }

        public ModuleOuterClass.ModuleOrBuilder getModulesOrBuilder(int r3) {
            return this.modules_.get(r3);
        }

        public List<? extends ModuleOuterClass.ModuleOrBuilder> getModulesOrBuilderList() {
            return this.modules_;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public NativeConfigurationOuterClass.NativeConfiguration getNativeConfiguration() {
            NativeConfigurationOuterClass.NativeConfiguration r3 = this.nativeConfiguration_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return NativeConfigurationOuterClass.NativeConfiguration.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public RequestUrlOverride getRequestUrlOverrides(int r3) {
            return this.requestUrlOverrides_.get(r3);
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public int getRequestUrlOverridesCount() {
            return this.requestUrlOverrides_.size();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public List<RequestUrlOverride> getRequestUrlOverridesList() {
            return this.requestUrlOverrides_;
        }

        public RequestUrlOverrideOrBuilder getRequestUrlOverridesOrBuilder(int r3) {
            return this.requestUrlOverrides_.get(r3);
        }

        public List<? extends RequestUrlOverrideOrBuilder> getRequestUrlOverridesOrBuilderList() {
            return this.requestUrlOverrides_;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public AdFormatOuterClass.AdFormat getScarEligibleFormats(int r3) {
            AdFormatOuterClass.AdFormat r4 = AdFormatOuterClass.AdFormat.forNumber(this.scarEligibleFormats_.getInt(r3));
            if (r4 == null) goto L5;
            return r4;
        L5:
            return AdFormatOuterClass.AdFormat.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public int getScarEligibleFormatsCount() {
            return this.scarEligibleFormats_.size();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public List<AdFormatOuterClass.AdFormat> getScarEligibleFormatsList() {
            return new Internal.ListAdapter(this.scarEligibleFormats_, scarEligibleFormats_converter_);
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public int getScarEligibleFormatsValue(int r3) {
            return this.scarEligibleFormats_.getInt(r3);
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public List<Integer> getScarEligibleFormatsValueList() {
            return this.scarEligibleFormats_;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        @Deprecated
        public Map<String, Placement> getScarPlacements() {
            return getScarPlacementsMap();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public int getScarPlacementsCount() {
            return internalGetScarPlacements().size();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public Map<String, Placement> getScarPlacementsMap() {
            return Collections.unmodifiableMap(internalGetScarPlacements());
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public Placement getScarPlacementsOrDefault(String r3, Placement r4) {
            r3.getClass();
            MapFieldLite<String, Placement> r5 = internalGetScarPlacements();
            if (r5.containsKey(r3) == true) goto L5;
            return r4;
        L5:
            return r5.get(r3);
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public Placement getScarPlacementsOrThrow(String r3) {
            r3.getClass();
            MapFieldLite<String, Placement> r4 = internalGetScarPlacements();
            if (r4.containsKey(r3) == false) goto L7;
            return r4.get(r3);
        L7:
            throw new IllegalArgumentException();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public boolean getTriggerInitializationCompletedRequest() {
            return this.triggerInitializationCompletedRequest_;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public String getUniversalRequestUrl() {
            return this.universalRequestUrl_;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public ByteString getUniversalRequestUrlBytes() {
            return ByteString.copyFromUtf8(this.universalRequestUrl_);
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public boolean hasError() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public boolean hasNativeConfiguration() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.InitializationResponseOrBuilder
        public boolean hasUniversalRequestUrl() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(InitializationResponse r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static InitializationResponse parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationResponse parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationResponse parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (InitializationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        private void addModules(int r3, ModuleOuterClass.Module r4) {
            r4.getClass();
            ensureModulesIsMutable();
            this.modules_.add(r3, r4);
        }

        private void addRequestUrlOverrides(int r3, RequestUrlOverride r4) {
            r4.getClass();
            ensureRequestUrlOverridesIsMutable();
            this.requestUrlOverrides_.add(r3, r4);
        }

        public static InitializationResponse parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationResponse parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (InitializationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationResponse parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationResponse parseFrom(InputStream r3) throws IOException {
            return (InitializationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationResponse parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationResponse parseFrom(CodedInputStream r3) throws IOException {
            return (InitializationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationResponse parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface InitializationResponseOrBuilder extends MessageLiteOrBuilder {
        boolean containsScarPlacements(String r3);

        int getCountOfLastShownCampaigns();

        ErrorOuterClass.Error getError();

        ModuleOuterClass.Module getModules(int r3);

        int getModulesCount();

        List<ModuleOuterClass.Module> getModulesList();

        NativeConfigurationOuterClass.NativeConfiguration getNativeConfiguration();

        RequestUrlOverride getRequestUrlOverrides(int r3);

        int getRequestUrlOverridesCount();

        List<RequestUrlOverride> getRequestUrlOverridesList();

        AdFormatOuterClass.AdFormat getScarEligibleFormats(int r3);

        int getScarEligibleFormatsCount();

        List<AdFormatOuterClass.AdFormat> getScarEligibleFormatsList();

        int getScarEligibleFormatsValue(int r3);

        List<Integer> getScarEligibleFormatsValueList();

        @Deprecated
        Map<String, Placement> getScarPlacements();

        int getScarPlacementsCount();

        Map<String, Placement> getScarPlacementsMap();

        Placement getScarPlacementsOrDefault(String r3, Placement r4);

        Placement getScarPlacementsOrThrow(String r3);

        boolean getTriggerInitializationCompletedRequest();

        String getUniversalRequestUrl();

        ByteString getUniversalRequestUrlBytes();

        boolean hasError();

        boolean hasNativeConfiguration();

        boolean hasUniversalRequestUrl();
    }

    public static final class Placement extends GeneratedMessageLite<Placement, Builder> implements PlacementOrBuilder {
        public static final int AD_FORMAT_FIELD_NUMBER = 1;
        private static final Placement DEFAULT_INSTANCE = null;
        private static volatile Parser<Placement> PARSER;
        private int adFormat_;

        public static final class Builder extends GeneratedMessageLite.Builder<Placement, Builder> implements PlacementOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAdFormat() {
                copyOnWrite();
                Placement.access$300((Placement) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.PlacementOrBuilder
            public AdFormatOuterClass.AdFormat getAdFormat() {
                return ((Placement) this.instance).getAdFormat();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.PlacementOrBuilder
            public int getAdFormatValue() {
                return ((Placement) this.instance).getAdFormatValue();
            }

            public Builder setAdFormat(AdFormatOuterClass.AdFormat r3) {
                copyOnWrite();
                Placement.access$200((Placement) this.instance, r3);
                return this;
            }

            public Builder setAdFormatValue(int r3) {
                copyOnWrite();
                Placement.access$100((Placement) this.instance, r3);
                return this;
            }

            private Builder() {
                super(Placement.access$000());
            }
        }

        static {
            Placement r3 = new Placement();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(Placement.class, r3);
        }

        private Placement() {
        }

        static /* synthetic */ Placement access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(Placement r3, int r4) {
            r3.setAdFormatValue(r4);
        }

        static /* synthetic */ void access$200(Placement r3, AdFormatOuterClass.AdFormat r4) {
            r3.setAdFormat(r4);
        }

        static /* synthetic */ void access$300(Placement r3) {
            r3.clearAdFormat();
        }

        private void clearAdFormat() {
            this.adFormat_ = 0;
        }

        public static Placement getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Placement parseDelimitedFrom(InputStream r3) throws IOException {
            return (Placement) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static Placement parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (Placement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<Placement> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdFormat(AdFormatOuterClass.AdFormat r3) {
            this.adFormat_ = r3.getNumber();
        }

        private void setAdFormatValue(int r3) {
            this.adFormat_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81859a[r3.ordinal()]) {
                case 1: goto L30;
                case 2: goto L28;
                case 3: goto L25;
                case 4: goto L24;
                case 5: goto L9;
                case 6: goto L8;
                case 7: goto L6;
                default: goto L5;
            };
        L6:
            return null;
        L9:
            Parser<Placement> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(Placement.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(Placement.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            Placement r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"adFormat_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new Placement();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.PlacementOrBuilder
        public AdFormatOuterClass.AdFormat getAdFormat() {
            AdFormatOuterClass.AdFormat r3 = AdFormatOuterClass.AdFormat.forNumber(this.adFormat_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return AdFormatOuterClass.AdFormat.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.PlacementOrBuilder
        public int getAdFormatValue() {
            return this.adFormat_;
        }

        public static Builder newBuilder(Placement r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static Placement parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Placement) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Placement parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Placement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Placement parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (Placement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Placement parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Placement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Placement parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (Placement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Placement parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Placement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Placement parseFrom(InputStream r3) throws IOException {
            return (Placement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Placement parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Placement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Placement parseFrom(CodedInputStream r3) throws IOException {
            return (Placement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Placement parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Placement) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface PlacementOrBuilder extends MessageLiteOrBuilder {
        AdFormatOuterClass.AdFormat getAdFormat();

        int getAdFormatValue();
    }

    public static final enum RequestType extends Enum<RequestType> implements Internal.EnumLite {
        private static final /* synthetic */ RequestType[] $VALUES = null;
        public static final RequestType REQUEST_TYPE_AD = null;
        public static final RequestType REQUEST_TYPE_AD_DATA_REFRESH = null;
        public static final int REQUEST_TYPE_AD_DATA_REFRESH_VALUE = 8;
        public static final RequestType REQUEST_TYPE_AD_PLAYER_CONFIG = null;
        public static final int REQUEST_TYPE_AD_PLAYER_CONFIG_VALUE = 5;
        public static final RequestType REQUEST_TYPE_AD_REVENUE_EVENT = null;
        public static final int REQUEST_TYPE_AD_REVENUE_EVENT_VALUE = 10;
        public static final int REQUEST_TYPE_AD_VALUE = 2;
        public static final RequestType REQUEST_TYPE_AD_VIEWER = null;
        public static final int REQUEST_TYPE_AD_VIEWER_VALUE = 14;
        public static final RequestType REQUEST_TYPE_DIAGNOSTIC_EVENT = null;
        public static final int REQUEST_TYPE_DIAGNOSTIC_EVENT_VALUE = 4;
        public static final RequestType REQUEST_TYPE_GET_TOKEN_EVENT = null;
        public static final int REQUEST_TYPE_GET_TOKEN_EVENT_VALUE = 6;
        public static final RequestType REQUEST_TYPE_INITIALIZATION_COMPLETED = null;
        public static final int REQUEST_TYPE_INITIALIZATION_COMPLETED_VALUE = 1;
        public static final RequestType REQUEST_TYPE_LIFECYCLE_EVENT = null;
        public static final int REQUEST_TYPE_LIFECYCLE_EVENT_VALUE = 12;
        public static final RequestType REQUEST_TYPE_MONITORING_EVENT = null;
        public static final int REQUEST_TYPE_MONITORING_EVENT_VALUE = 11;
        public static final RequestType REQUEST_TYPE_OPERATIVE_EVENT = null;
        public static final int REQUEST_TYPE_OPERATIVE_EVENT_VALUE = 3;
        public static final RequestType REQUEST_TYPE_PRIVACY_UPDATE = null;
        public static final int REQUEST_TYPE_PRIVACY_UPDATE_VALUE = 7;

        @Deprecated
        public static final RequestType REQUEST_TYPE_REWARDED_OFFERS = null;

        @Deprecated
        public static final int REQUEST_TYPE_REWARDED_OFFERS_VALUE = 13;
        public static final RequestType REQUEST_TYPE_TRANSACTION_EVENT = null;
        public static final int REQUEST_TYPE_TRANSACTION_EVENT_VALUE = 9;
        public static final RequestType REQUEST_TYPE_UNSPECIFIED = null;
        public static final int REQUEST_TYPE_UNSPECIFIED_VALUE = 0;
        public static final RequestType UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<RequestType> internalValueMap = null;
        private final int value;

        private static final class RequestTypeVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81861a = null;

            static {
                f81861a = new RequestTypeVerifier();
            }

            private RequestTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (RequestType.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ RequestType[] $values() {
            return new RequestType[]{REQUEST_TYPE_UNSPECIFIED, REQUEST_TYPE_INITIALIZATION_COMPLETED, REQUEST_TYPE_AD, REQUEST_TYPE_OPERATIVE_EVENT, REQUEST_TYPE_DIAGNOSTIC_EVENT, REQUEST_TYPE_AD_PLAYER_CONFIG, REQUEST_TYPE_GET_TOKEN_EVENT, REQUEST_TYPE_PRIVACY_UPDATE, REQUEST_TYPE_AD_DATA_REFRESH, REQUEST_TYPE_TRANSACTION_EVENT, REQUEST_TYPE_AD_REVENUE_EVENT, REQUEST_TYPE_MONITORING_EVENT, REQUEST_TYPE_LIFECYCLE_EVENT, REQUEST_TYPE_REWARDED_OFFERS, REQUEST_TYPE_AD_VIEWER, UNRECOGNIZED};
        }

        static {
            REQUEST_TYPE_UNSPECIFIED = new RequestType("REQUEST_TYPE_UNSPECIFIED", 0, 0);
            REQUEST_TYPE_INITIALIZATION_COMPLETED = new RequestType("REQUEST_TYPE_INITIALIZATION_COMPLETED", 1, 1);
            REQUEST_TYPE_AD = new RequestType("REQUEST_TYPE_AD", 2, 2);
            REQUEST_TYPE_OPERATIVE_EVENT = new RequestType("REQUEST_TYPE_OPERATIVE_EVENT", 3, 3);
            REQUEST_TYPE_DIAGNOSTIC_EVENT = new RequestType("REQUEST_TYPE_DIAGNOSTIC_EVENT", 4, 4);
            REQUEST_TYPE_AD_PLAYER_CONFIG = new RequestType("REQUEST_TYPE_AD_PLAYER_CONFIG", 5, 5);
            REQUEST_TYPE_GET_TOKEN_EVENT = new RequestType("REQUEST_TYPE_GET_TOKEN_EVENT", 6, 6);
            REQUEST_TYPE_PRIVACY_UPDATE = new RequestType("REQUEST_TYPE_PRIVACY_UPDATE", 7, 7);
            REQUEST_TYPE_AD_DATA_REFRESH = new RequestType("REQUEST_TYPE_AD_DATA_REFRESH", 8, 8);
            REQUEST_TYPE_TRANSACTION_EVENT = new RequestType("REQUEST_TYPE_TRANSACTION_EVENT", 9, 9);
            REQUEST_TYPE_AD_REVENUE_EVENT = new RequestType("REQUEST_TYPE_AD_REVENUE_EVENT", 10, 10);
            REQUEST_TYPE_MONITORING_EVENT = new RequestType("REQUEST_TYPE_MONITORING_EVENT", 11, 11);
            REQUEST_TYPE_LIFECYCLE_EVENT = new RequestType("REQUEST_TYPE_LIFECYCLE_EVENT", 12, 12);
            REQUEST_TYPE_REWARDED_OFFERS = new RequestType("REQUEST_TYPE_REWARDED_OFFERS", 13, 13);
            REQUEST_TYPE_AD_VIEWER = new RequestType("REQUEST_TYPE_AD_VIEWER", 14, 14);
            UNRECOGNIZED = new RequestType("UNRECOGNIZED", 15, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private RequestType(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static RequestType forNumber(int r3) {
            switch(r3) {
                case 0: goto L34;
                case 1: goto L32;
                case 2: goto L30;
                case 3: goto L28;
                case 4: goto L26;
                case 5: goto L24;
                case 6: goto L22;
                case 7: goto L20;
                case 8: goto L18;
                case 9: goto L16;
                case 10: goto L14;
                case 11: goto L12;
                case 12: goto L10;
                case 13: goto L8;
                case 14: goto L6;
                default: goto L3;
            };
        L3:
            return null;
        L6:
            return REQUEST_TYPE_AD_VIEWER;
        L8:
            return REQUEST_TYPE_REWARDED_OFFERS;
        L10:
            return REQUEST_TYPE_LIFECYCLE_EVENT;
        L12:
            return REQUEST_TYPE_MONITORING_EVENT;
        L14:
            return REQUEST_TYPE_AD_REVENUE_EVENT;
        L16:
            return REQUEST_TYPE_TRANSACTION_EVENT;
        L18:
            return REQUEST_TYPE_AD_DATA_REFRESH;
        L20:
            return REQUEST_TYPE_PRIVACY_UPDATE;
        L22:
            return REQUEST_TYPE_GET_TOKEN_EVENT;
        L24:
            return REQUEST_TYPE_AD_PLAYER_CONFIG;
        L26:
            return REQUEST_TYPE_DIAGNOSTIC_EVENT;
        L28:
            return REQUEST_TYPE_OPERATIVE_EVENT;
        L30:
            return REQUEST_TYPE_AD;
        L32:
            return REQUEST_TYPE_INITIALIZATION_COMPLETED;
        L34:
            return REQUEST_TYPE_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<RequestType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return RequestTypeVerifier.f81861a;
        }

        public static RequestType valueOf(String r3) {
            return (RequestType) Enum.valueOf(RequestType.class, r3);
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static RequestType valueOf(int r3) {
            return forNumber(r3);
        }
    }

    public static final class RequestUrlOverride extends GeneratedMessageLite<RequestUrlOverride, Builder> implements RequestUrlOverrideOrBuilder {
        private static final RequestUrlOverride DEFAULT_INSTANCE = null;
        private static volatile Parser<RequestUrlOverride> PARSER = null;
        public static final int REQUEST_TYPE_FIELD_NUMBER = 1;
        public static final int URL_FIELD_NUMBER = 2;
        private int requestType_;
        private String url_;

        public static final class Builder extends GeneratedMessageLite.Builder<RequestUrlOverride, Builder> implements RequestUrlOverrideOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearRequestType() {
                copyOnWrite();
                RequestUrlOverride.access$800((RequestUrlOverride) this.instance);
                return this;
            }

            public Builder clearUrl() {
                copyOnWrite();
                RequestUrlOverride.access$1000((RequestUrlOverride) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.RequestUrlOverrideOrBuilder
            public RequestType getRequestType() {
                return ((RequestUrlOverride) this.instance).getRequestType();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.RequestUrlOverrideOrBuilder
            public int getRequestTypeValue() {
                return ((RequestUrlOverride) this.instance).getRequestTypeValue();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.RequestUrlOverrideOrBuilder
            public String getUrl() {
                return ((RequestUrlOverride) this.instance).getUrl();
            }

            @Override // gatewayprotocol.v1.InitializationResponseOuterClass.RequestUrlOverrideOrBuilder
            public ByteString getUrlBytes() {
                return ((RequestUrlOverride) this.instance).getUrlBytes();
            }

            public Builder setRequestType(RequestType r3) {
                copyOnWrite();
                RequestUrlOverride.access$700((RequestUrlOverride) this.instance, r3);
                return this;
            }

            public Builder setRequestTypeValue(int r3) {
                copyOnWrite();
                RequestUrlOverride.access$600((RequestUrlOverride) this.instance, r3);
                return this;
            }

            public Builder setUrl(String r3) {
                copyOnWrite();
                RequestUrlOverride.access$900((RequestUrlOverride) this.instance, r3);
                return this;
            }

            public Builder setUrlBytes(ByteString r3) {
                copyOnWrite();
                RequestUrlOverride.access$1100((RequestUrlOverride) this.instance, r3);
                return this;
            }

            private Builder() {
                super(RequestUrlOverride.access$500());
            }
        }

        static {
            RequestUrlOverride r3 = new RequestUrlOverride();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(RequestUrlOverride.class, r3);
        }

        private RequestUrlOverride() {
            this.url_ = "";
        }

        static /* synthetic */ void access$1000(RequestUrlOverride r3) {
            r3.clearUrl();
        }

        static /* synthetic */ void access$1100(RequestUrlOverride r3, ByteString r4) {
            r3.setUrlBytes(r4);
        }

        static /* synthetic */ RequestUrlOverride access$500() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$600(RequestUrlOverride r3, int r4) {
            r3.setRequestTypeValue(r4);
        }

        static /* synthetic */ void access$700(RequestUrlOverride r3, RequestType r4) {
            r3.setRequestType(r4);
        }

        static /* synthetic */ void access$800(RequestUrlOverride r3) {
            r3.clearRequestType();
        }

        static /* synthetic */ void access$900(RequestUrlOverride r3, String r4) {
            r3.setUrl(r4);
        }

        private void clearRequestType() {
            this.requestType_ = 0;
        }

        private void clearUrl() {
            this.url_ = getDefaultInstance().getUrl();
        }

        public static RequestUrlOverride getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static RequestUrlOverride parseDelimitedFrom(InputStream r3) throws IOException {
            return (RequestUrlOverride) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestUrlOverride parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (RequestUrlOverride) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<RequestUrlOverride> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setRequestType(RequestType r3) {
            this.requestType_ = r3.getNumber();
        }

        private void setRequestTypeValue(int r3) {
            this.requestType_ = r3;
        }

        private void setUrl(String r3) {
            r3.getClass();
            this.url_ = r3;
        }

        private void setUrlBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.url_ = r3.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81859a[r3.ordinal()]) {
                case 1: goto L30;
                case 2: goto L28;
                case 3: goto L25;
                case 4: goto L24;
                case 5: goto L9;
                case 6: goto L8;
                case 7: goto L6;
                default: goto L5;
            };
        L6:
            return null;
        L9:
            Parser<RequestUrlOverride> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(RequestUrlOverride.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(RequestUrlOverride.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            RequestUrlOverride r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"requestType_", "url_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new RequestUrlOverride();
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.RequestUrlOverrideOrBuilder
        public RequestType getRequestType() {
            RequestType r3 = RequestType.forNumber(this.requestType_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return RequestType.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.RequestUrlOverrideOrBuilder
        public int getRequestTypeValue() {
            return this.requestType_;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.RequestUrlOverrideOrBuilder
        public String getUrl() {
            return this.url_;
        }

        @Override // gatewayprotocol.v1.InitializationResponseOuterClass.RequestUrlOverrideOrBuilder
        public ByteString getUrlBytes() {
            return ByteString.copyFromUtf8(this.url_);
        }

        public static Builder newBuilder(RequestUrlOverride r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static RequestUrlOverride parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestUrlOverride) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestUrlOverride parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestUrlOverride) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestUrlOverride parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (RequestUrlOverride) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestUrlOverride parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestUrlOverride) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestUrlOverride parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (RequestUrlOverride) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestUrlOverride parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestUrlOverride) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestUrlOverride parseFrom(InputStream r3) throws IOException {
            return (RequestUrlOverride) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestUrlOverride parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestUrlOverride) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestUrlOverride parseFrom(CodedInputStream r3) throws IOException {
            return (RequestUrlOverride) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestUrlOverride parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestUrlOverride) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface RequestUrlOverrideOrBuilder extends MessageLiteOrBuilder {
        RequestType getRequestType();

        int getRequestTypeValue();

        String getUrl();

        ByteString getUrlBytes();
    }

    static {
    }

    private InitializationResponseOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
