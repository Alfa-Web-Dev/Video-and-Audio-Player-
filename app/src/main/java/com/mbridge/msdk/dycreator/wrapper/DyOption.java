package com.mbridge.msdk.dycreator.wrapper;

import com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DyOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f53349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f53350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CampaignEx f53351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DyAdType f53352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f53353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f53354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f53355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f53356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f53357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f53358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f53359k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f53360l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f53361m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f53362n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f53363o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f53364p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f53365q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DyCountDownListenerWrapper f53366r;

    public static class Builder implements IViewOptionBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<String> f53367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f53368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CampaignEx f53369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private DyAdType f53370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f53371e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f53372f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f53373g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f53374h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f53375i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f53376j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f53377k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f53378l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f53379m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f53380n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f53381o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f53382p;

        public Builder() {
        }

        static /* synthetic */ List a(Builder r3) {
            return r3.f53367a;
        }

        static /* synthetic */ File b(Builder r3) {
            return r3.f53368b;
        }

        static /* synthetic */ boolean c(Builder r3) {
            return r3.f53377k;
        }

        static /* synthetic */ int d(Builder r3) {
            return r3.f53378l;
        }

        static /* synthetic */ int e(Builder r3) {
            return r3.f53379m;
        }

        static /* synthetic */ int f(Builder r3) {
            return r3.f53380n;
        }

        static /* synthetic */ int g(Builder r3) {
            return r3.f53381o;
        }

        static /* synthetic */ int h(Builder r3) {
            return r3.f53382p;
        }

        static /* synthetic */ CampaignEx i(Builder r3) {
            return r3.f53369c;
        }

        static /* synthetic */ DyAdType j(Builder r3) {
            return r3.f53370d;
        }

        static /* synthetic */ boolean k(Builder r3) {
            return r3.f53371e;
        }

        static /* synthetic */ String l(Builder r3) {
            return r3.f53372f;
        }

        static /* synthetic */ boolean m(Builder r3) {
            return r3.f53373g;
        }

        static /* synthetic */ boolean n(Builder r3) {
            return r3.f53374h;
        }

        static /* synthetic */ boolean o(Builder r3) {
            return r3.f53376j;
        }

        static /* synthetic */ boolean p(Builder r3) {
            return r3.f53375i;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder adChoiceLink(String r3) {
            this.f53372f = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public DyOption build() {
            return new DyOption(this);
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder campaignEx(CampaignEx r3) {
            this.f53369c = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder canSkip(boolean r3) {
            this.f53371e = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder countDownTime(int r3) {
            this.f53381o = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder dyAdType(DyAdType r3) {
            this.f53370d = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder file(File r3) {
            this.f53368b = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder fileDirs(List<String> r3) {
            this.f53367a = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isApkInfoVisible(boolean r3) {
            this.f53376j = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isClickButtonVisible(boolean r3) {
            this.f53374h = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isLogoVisible(boolean r3) {
            this.f53377k = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isScreenClick(boolean r3) {
            this.f53373g = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isShakeVisible(boolean r3) {
            this.f53375i = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder orientation(int r3) {
            this.f53380n = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder shakeStrenght(int r3) {
            this.f53378l = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder shakeTime(int r3) {
            this.f53379m = r3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder templateType(int r3) {
            this.f53382p = r3;
            return this;
        }
    }

    public interface IViewOptionBuilder {
        IViewOptionBuilder adChoiceLink(String r3);

        DyOption build();

        IViewOptionBuilder campaignEx(CampaignEx r3);

        IViewOptionBuilder canSkip(boolean r3);

        IViewOptionBuilder countDownTime(int r3);

        IViewOptionBuilder dyAdType(DyAdType r3);

        IViewOptionBuilder file(File r3);

        IViewOptionBuilder fileDirs(List<String> r3);

        IViewOptionBuilder isApkInfoVisible(boolean r3);

        IViewOptionBuilder isClickButtonVisible(boolean r3);

        IViewOptionBuilder isLogoVisible(boolean r3);

        IViewOptionBuilder isScreenClick(boolean r3);

        IViewOptionBuilder isShakeVisible(boolean r3);

        IViewOptionBuilder orientation(int r3);

        IViewOptionBuilder shakeStrenght(int r3);

        IViewOptionBuilder shakeTime(int r3);

        IViewOptionBuilder templateType(int r3);
    }

    public DyOption(Builder r3) {
        this.f53349a = Builder.a(r3);
        this.f53350b = Builder.b(r3);
        this.f53351c = Builder.i(r3);
        this.f53352d = Builder.j(r3);
        this.f53355g = Builder.k(r3);
        this.f53353e = Builder.l(r3);
        this.f53354f = Builder.m(r3);
        this.f53356h = Builder.n(r3);
        this.f53358j = Builder.o(r3);
        this.f53357i = Builder.p(r3);
        this.f53359k = Builder.c(r3);
        this.f53360l = Builder.d(r3);
        this.f53361m = Builder.e(r3);
        this.f53362n = Builder.f(r3);
        this.f53363o = Builder.g(r3);
        this.f53365q = Builder.h(r3);
    }

    public String getAdChoiceLink() {
        return this.f53353e;
    }

    public CampaignEx getCampaignEx() {
        return this.f53351c;
    }

    public int getCountDownTime() {
        return this.f53363o;
    }

    public int getCurrentCountDown() {
        return this.f53364p;
    }

    public DyAdType getDyAdType() {
        return this.f53352d;
    }

    public File getFile() {
        return this.f53350b;
    }

    public List<String> getFileDirs() {
        return this.f53349a;
    }

    public int getOrientation() {
        return this.f53362n;
    }

    public int getShakeStrenght() {
        return this.f53360l;
    }

    public int getShakeTime() {
        return this.f53361m;
    }

    public int getTemplateType() {
        return this.f53365q;
    }

    public boolean isApkInfoVisible() {
        return this.f53358j;
    }

    public boolean isCanSkip() {
        return this.f53355g;
    }

    public boolean isClickButtonVisible() {
        return this.f53356h;
    }

    public boolean isClickScreen() {
        return this.f53354f;
    }

    public boolean isLogoVisible() {
        return this.f53359k;
    }

    public boolean isShakeVisible() {
        return this.f53357i;
    }

    public void setDyCountDownListener(int r3) {
        DyCountDownListenerWrapper r4 = this.f53366r;
        if (r4 == null) goto L5;
        r4.getCountDownValue(r3);
    L5:
        this.f53364p = r3;
    }

    public void setDyCountDownListenerWrapper(DyCountDownListenerWrapper r3) {
        this.f53366r = r3;
    }
}
