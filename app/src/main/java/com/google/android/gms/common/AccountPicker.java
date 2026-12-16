package com.google.android.gms.common;

import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountPicker {

    public static class AccountChooserOptions {

        @Nullable
        private Account zza;

        @Nullable
        private ArrayList zzb;

        @Nullable
        private ArrayList zzc;
        private boolean zzd;

        @Nullable
        private String zze;

        @Nullable
        private Bundle zzf;

        public static class Builder {

            @Nullable
            private Account zza;

            @Nullable
            private ArrayList zzb;

            @Nullable
            private ArrayList zzc;
            private boolean zzd;

            @Nullable
            private String zze;

            @Nullable
            private Bundle zzf;

            public Builder() {
                this.zzd = false;
            }

            @NonNull
            public AccountChooserOptions build() {
                Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
                Preconditions.checkArgument(true, "Consent is only valid for account chip styled account picker");
                AccountChooserOptions r3 = new AccountChooserOptions();
                r3.zzf(this.zzc);
                r3.zzd(this.zzb);
                r3.zzh(this.zzd);
                r3.zzl(this.zzf);
                r3.zzb(this.zza);
                r3.zzj(this.zze);
                return r3;
            }

            @NonNull
            public Builder setAllowableAccounts(@Nullable List<Account> r3) {
                if (r3 != null) goto L4;
                ArrayList r4 = null;
            L5:
                this.zzb = r4;
                return this;
            L4:
                r4 = new ArrayList(r3);
                goto L5
            }

            @NonNull
            public Builder setAllowableAccountsTypes(@Nullable List<String> r3) {
                if (r3 != null) goto L4;
                ArrayList r4 = null;
            L5:
                this.zzc = r4;
                return this;
            L4:
                r4 = new ArrayList(r3);
                goto L5
            }

            @NonNull
            public Builder setAlwaysShowAccountPicker(boolean r3) {
                this.zzd = r3;
                return this;
            }

            @NonNull
            public Builder setOptionsForAddingAccount(@Nullable Bundle r3) {
                this.zzf = r3;
                return this;
            }

            @NonNull
            public Builder setSelectedAccount(@Nullable Account r3) {
                this.zza = r3;
                return this;
            }

            @NonNull
            public Builder setTitleOverrideText(@Nullable String r3) {
                this.zze = r3;
                return this;
            }
        }

        public AccountChooserOptions() {
        }

        final /* synthetic */ Account zza() {
            return this.zza;
        }

        final /* synthetic */ void zzb(Account r3) {
            this.zza = r3;
        }

        final /* synthetic */ ArrayList zzc() {
            return this.zzb;
        }

        final /* synthetic */ void zzd(ArrayList r3) {
            this.zzb = r3;
        }

        final /* synthetic */ ArrayList zze() {
            return this.zzc;
        }

        final /* synthetic */ void zzf(ArrayList r3) {
            this.zzc = r3;
        }

        final /* synthetic */ boolean zzg() {
            return this.zzd;
        }

        final /* synthetic */ void zzh(boolean r3) {
            this.zzd = r3;
        }

        final /* synthetic */ String zzi() {
            return this.zze;
        }

        final /* synthetic */ void zzj(String r3) {
            this.zze = r3;
        }

        final /* synthetic */ Bundle zzk() {
            return this.zzf;
        }

        final /* synthetic */ void zzl(Bundle r3) {
            this.zzf = r3;
        }
    }

    private AccountPicker() {
    }

    @NonNull
    @Deprecated
    public static Intent newChooseAccountIntent(@Nullable Account r3, @Nullable ArrayList<Account> r4, @Nullable String[] r5, boolean r6, @Nullable String r7, @Nullable String r8, @Nullable String[] r9, @Nullable Bundle r10) {
        Intent r11 = new Intent();
        Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
        r11.setAction("com.google.android.gms.common.account.CHOOSE_ACCOUNT");
        r11.setPackage("com.google.android.gms");
        r11.putExtra("allowableAccounts", r4);
        r11.putExtra("allowableAccountTypes", r5);
        r11.putExtra("addAccountOptions", r10);
        r11.putExtra("selectedAccount", r3);
        r11.putExtra("alwaysPromptForAccount", r6);
        r11.putExtra("descriptionTextOverride", r7);
        r11.putExtra("authTokenType", r8);
        r11.putExtra("addAccountRequiredFeatures", r9);
        r11.putExtra("setGmsCoreAccount", false);
        r11.putExtra("overrideTheme", 0);
        r11.putExtra("overrideCustomTheme", 0);
        r11.putExtra("hostedDomainFilter", null);
        return r11;
    }

    @NonNull
    public static Intent newChooseAccountIntent(@NonNull AccountChooserOptions r4) {
        Intent r3 = new Intent();
        Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
        Preconditions.checkArgument(true, "Consent is only valid for account chip styled account picker");
        Preconditions.checkArgument(true, "Making the selected account non-clickable is only supported for the THEME_DAY_NIGHT_GOOGLE_MATERIAL2, THEME_LIGHT_GOOGLE_MATERIAL3, THEME_DARK_GOOGLE_MATERIAL3 or THEME_DAY_NIGHT_GOOGLE_MATERIAL3 themes");
        r3.setAction("com.google.android.gms.common.account.CHOOSE_ACCOUNT");
        r3.setPackage("com.google.android.gms");
        r3.putExtra("allowableAccounts", r4.zzc());
        if (r4.zze() == null) goto L5;
        r3.putExtra("allowableAccountTypes", (String[]) r4.zze().toArray(new String[0]));
    L5:
        r3.putExtra("addAccountOptions", r4.zzk());
        r3.putExtra("selectedAccount", r4.zza());
        r3.putExtra("selectedAccountIsNotClickable", false);
        r3.putExtra("alwaysPromptForAccount", r4.zzg());
        r3.putExtra("descriptionTextOverride", r4.zzi());
        r3.putExtra("setGmsCoreAccount", false);
        r3.putExtra("realClientPackage", null);
        r3.putExtra("overrideTheme", 0);
        r3.putExtra("overrideCustomTheme", 0);
        r3.putExtra("hostedDomainFilter", null);
        Bundle r5 = new Bundle();
        if (r5.isEmpty() == true) goto L8;
        r3.putExtra("first_party_options_bundle", r5);
    L8:
        return r3;
    }
}
