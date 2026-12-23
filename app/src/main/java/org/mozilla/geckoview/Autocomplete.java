package org.mozilla.geckoview;

import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.util.BundleEventListener;
import org.mozilla.gecko.util.EventCallback;
import org.mozilla.gecko.util.GeckoBundle;

/* JADX INFO: loaded from: classes3.dex */
public class Autocomplete {
    private static final boolean DEBUG = false;
    private static final String LOGTAG = "Autocomplete";

    @DeprecationSchedule(m318id = "login-storage", version = 93)
    @Deprecated
    public interface LoginStorageDelegate extends StorageDelegate {
    }

    public interface StorageDelegate {
        default GeckoResult<Address[]> onAddressFetch() {
            return null;
        }

        default void onAddressSave(Address address) {
        }

        default GeckoResult<CreditCard[]> onCreditCardFetch() {
            return null;
        }

        default GeckoResult<LoginEntry[]> onLoginFetch(String str) {
            return null;
        }

        default void onLoginSave(LoginEntry loginEntry) {
        }

        default void onLoginUsed(LoginEntry loginEntry, int i) {
        }
    }

    protected Autocomplete() {
    }

    public static class CreditCard {
        private static final String EXP_MONTH_KEY = "expMonth";
        private static final String EXP_YEAR_KEY = "expYear";
        private static final String GUID_KEY = "guid";
        private static final String NAME_KEY = "name";
        private static final String NUMBER_KEY = "number";
        public final String expirationMonth;
        public final String expirationYear;
        public final String guid;
        public final String name;
        public final String number;

        protected CreditCard() {
            this.guid = null;
            this.name = "";
            this.number = "";
            this.expirationMonth = "";
            this.expirationYear = "";
        }

        CreditCard(GeckoBundle geckoBundle) {
            this.guid = geckoBundle.getString(GUID_KEY);
            this.name = geckoBundle.getString("name", "");
            this.number = geckoBundle.getString("number", "");
            this.expirationMonth = geckoBundle.getString(EXP_MONTH_KEY, "");
            this.expirationYear = geckoBundle.getString(EXP_YEAR_KEY, "");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CreditCard {");
            sb.append("guid=").append(this.guid).append(", name=").append(this.name).append(", number=").append(this.number).append(", expirationMonth=").append(this.expirationMonth).append(", expirationYear=").append(this.expirationYear).append("}");
            return sb.toString();
        }

        GeckoBundle toBundle() {
            GeckoBundle geckoBundle = new GeckoBundle(7);
            geckoBundle.putString(GUID_KEY, this.guid);
            geckoBundle.putString("name", this.name);
            geckoBundle.putString("number", this.number);
            geckoBundle.putString(EXP_MONTH_KEY, this.expirationMonth);
            geckoBundle.putString(EXP_YEAR_KEY, this.expirationYear);
            return geckoBundle;
        }

        public static class Builder {
            private final GeckoBundle mBundle;

            Builder(GeckoBundle geckoBundle) {
                this.mBundle = new GeckoBundle(geckoBundle);
            }

            public Builder() {
                this.mBundle = new GeckoBundle(7);
            }

            public CreditCard build() {
                return new CreditCard(this.mBundle);
            }

            public Builder guid(String str) {
                this.mBundle.putString(CreditCard.GUID_KEY, str);
                return this;
            }

            public Builder name(String str) {
                this.mBundle.putString("name", str);
                return this;
            }

            public Builder number(String str) {
                this.mBundle.putString("number", str);
                return this;
            }

            public Builder expirationMonth(String str) {
                this.mBundle.putString(CreditCard.EXP_MONTH_KEY, str);
                return this;
            }

            public Builder expirationYear(String str) {
                this.mBundle.putString(CreditCard.EXP_YEAR_KEY, str);
                return this;
            }
        }
    }

    public static class Address {
        private static final String ADDITIONAL_NAME_KEY = "additionalName";
        private static final String ADDRESS_LEVEL1_KEY = "addressLevel1";
        private static final String ADDRESS_LEVEL2_KEY = "addressLevel2";
        private static final String ADDRESS_LEVEL3_KEY = "addressLevel3";
        private static final String COUNTRY_KEY = "country";
        private static final String EMAIL_KEY = "email";
        private static final String FAMILY_NAME_KEY = "familyName";
        private static final String GIVEN_NAME_KEY = "givenName";
        private static final String GUID_KEY = "guid";
        private static final String NAME_KEY = "name";
        private static final String ORGANIZATION_KEY = "organization";
        private static final String POSTAL_CODE_KEY = "postalCode";
        private static final String STREET_ADDRESS_KEY = "streetAddress";
        private static final String TEL_KEY = "tel";
        private static final byte bundleCapacity = 14;
        public final String additionalName;
        public final String addressLevel1;
        public final String addressLevel2;
        public final String addressLevel3;
        public final String country;
        public final String email;
        public final String familyName;
        public final String givenName;
        public final String guid;
        public final String name;
        public final String organization;
        public final String postalCode;
        public final String streetAddress;
        public final String tel;

        protected Address() {
            this.guid = null;
            this.name = "";
            this.givenName = "";
            this.additionalName = "";
            this.familyName = "";
            this.organization = "";
            this.streetAddress = "";
            this.addressLevel1 = "";
            this.addressLevel2 = "";
            this.addressLevel3 = "";
            this.postalCode = "";
            this.country = "";
            this.tel = "";
            this.email = "";
        }

        Address(GeckoBundle geckoBundle) {
            this.guid = geckoBundle.getString(GUID_KEY);
            this.name = geckoBundle.getString("name");
            this.givenName = geckoBundle.getString(GIVEN_NAME_KEY);
            this.additionalName = geckoBundle.getString(ADDITIONAL_NAME_KEY);
            this.familyName = geckoBundle.getString(FAMILY_NAME_KEY);
            this.organization = geckoBundle.getString(ORGANIZATION_KEY);
            this.streetAddress = geckoBundle.getString(STREET_ADDRESS_KEY);
            this.addressLevel1 = geckoBundle.getString(ADDRESS_LEVEL1_KEY);
            this.addressLevel2 = geckoBundle.getString(ADDRESS_LEVEL2_KEY);
            this.addressLevel3 = geckoBundle.getString(ADDRESS_LEVEL3_KEY);
            this.postalCode = geckoBundle.getString(POSTAL_CODE_KEY);
            this.country = geckoBundle.getString(COUNTRY_KEY);
            this.tel = geckoBundle.getString(TEL_KEY);
            this.email = geckoBundle.getString("email");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Address {");
            sb.append("guid=").append(this.guid).append(", givenName=").append(this.givenName).append(", additionalName=").append(this.additionalName).append(", familyName=").append(this.familyName).append(", organization=").append(this.organization).append(", streetAddress=").append(this.streetAddress).append(", addressLevel1=").append(this.addressLevel1).append(", addressLevel2=").append(this.addressLevel2).append(", addressLevel3=").append(this.addressLevel3).append(", postalCode=").append(this.postalCode).append(", country=").append(this.country).append(", tel=").append(this.tel).append(", email=").append(this.email).append("}");
            return sb.toString();
        }

        GeckoBundle toBundle() {
            GeckoBundle geckoBundle = new GeckoBundle(14);
            geckoBundle.putString(GUID_KEY, this.guid);
            geckoBundle.putString("name", this.name);
            geckoBundle.putString(GIVEN_NAME_KEY, this.givenName);
            geckoBundle.putString(ADDITIONAL_NAME_KEY, this.additionalName);
            geckoBundle.putString(FAMILY_NAME_KEY, this.familyName);
            geckoBundle.putString(ORGANIZATION_KEY, this.organization);
            geckoBundle.putString(STREET_ADDRESS_KEY, this.streetAddress);
            geckoBundle.putString(ADDRESS_LEVEL1_KEY, this.addressLevel1);
            geckoBundle.putString(ADDRESS_LEVEL2_KEY, this.addressLevel2);
            geckoBundle.putString(ADDRESS_LEVEL3_KEY, this.addressLevel3);
            geckoBundle.putString(POSTAL_CODE_KEY, this.postalCode);
            geckoBundle.putString(COUNTRY_KEY, this.country);
            geckoBundle.putString(TEL_KEY, this.tel);
            geckoBundle.putString("email", this.email);
            return geckoBundle;
        }

        public static class Builder {
            private final GeckoBundle mBundle;

            Builder(GeckoBundle geckoBundle) {
                this.mBundle = new GeckoBundle(geckoBundle);
            }

            public Builder() {
                this.mBundle = new GeckoBundle(14);
            }

            public Address build() {
                return new Address(this.mBundle);
            }

            public Builder guid(String str) {
                this.mBundle.putString(Address.GUID_KEY, str);
                return this;
            }

            public Builder name(String str) {
                this.mBundle.putString("name", str);
                return this;
            }

            public Builder givenName(String str) {
                this.mBundle.putString(Address.GIVEN_NAME_KEY, str);
                return this;
            }

            public Builder additionalName(String str) {
                this.mBundle.putString(Address.ADDITIONAL_NAME_KEY, str);
                return this;
            }

            public Builder familyName(String str) {
                this.mBundle.putString(Address.FAMILY_NAME_KEY, str);
                return this;
            }

            public Builder organization(String str) {
                this.mBundle.putString(Address.ORGANIZATION_KEY, str);
                return this;
            }

            public Builder streetAddress(String str) {
                this.mBundle.putString(Address.STREET_ADDRESS_KEY, str);
                return this;
            }

            public Builder addressLevel1(String str) {
                this.mBundle.putString(Address.ADDRESS_LEVEL1_KEY, str);
                return this;
            }

            public Builder addressLevel2(String str) {
                this.mBundle.putString(Address.ADDRESS_LEVEL2_KEY, str);
                return this;
            }

            public Builder addressLevel3(String str) {
                this.mBundle.putString(Address.ADDRESS_LEVEL3_KEY, str);
                return this;
            }

            public Builder postalCode(String str) {
                this.mBundle.putString(Address.POSTAL_CODE_KEY, str);
                return this;
            }

            public Builder country(String str) {
                this.mBundle.putString(Address.COUNTRY_KEY, str);
                return this;
            }

            public Builder tel(String str) {
                this.mBundle.putString(Address.TEL_KEY, str);
                return this;
            }

            public Builder email(String str) {
                this.mBundle.putString("email", str);
                return this;
            }
        }
    }

    public static class LoginEntry {
        private static final String FORM_ACTION_ORIGIN_KEY = "formActionOrigin";
        private static final String GUID_KEY = "guid";
        private static final String HTTP_REALM_KEY = "httpRealm";
        private static final String ORIGIN_KEY = "origin";
        private static final String PASSWORD_KEY = "password";
        private static final String USERNAME_KEY = "username";
        public final String formActionOrigin;
        public final String guid;
        public final String httpRealm;
        public final String origin;
        public final String password;
        public final String username;

        protected LoginEntry() {
            this.guid = null;
            this.origin = "";
            this.formActionOrigin = null;
            this.httpRealm = null;
            this.username = "";
            this.password = "";
        }

        LoginEntry(GeckoBundle geckoBundle) {
            this.guid = geckoBundle.getString(GUID_KEY);
            this.origin = geckoBundle.getString("origin");
            this.formActionOrigin = geckoBundle.getString(FORM_ACTION_ORIGIN_KEY);
            this.httpRealm = geckoBundle.getString(HTTP_REALM_KEY);
            this.username = geckoBundle.getString(USERNAME_KEY, "");
            this.password = geckoBundle.getString("password", "");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("LoginEntry {");
            sb.append("guid=").append(this.guid).append(", origin=").append(this.origin).append(", formActionOrigin=").append(this.formActionOrigin).append(", httpRealm=").append(this.httpRealm).append(", username=").append(this.username).append(", password=").append(this.password).append("}");
            return sb.toString();
        }

        GeckoBundle toBundle() {
            GeckoBundle geckoBundle = new GeckoBundle(6);
            geckoBundle.putString(GUID_KEY, this.guid);
            geckoBundle.putString("origin", this.origin);
            geckoBundle.putString(FORM_ACTION_ORIGIN_KEY, this.formActionOrigin);
            geckoBundle.putString(HTTP_REALM_KEY, this.httpRealm);
            geckoBundle.putString(USERNAME_KEY, this.username);
            geckoBundle.putString("password", this.password);
            return geckoBundle;
        }

        public static class Builder {
            private final GeckoBundle mBundle;

            Builder(GeckoBundle geckoBundle) {
                this.mBundle = new GeckoBundle(geckoBundle);
            }

            public Builder() {
                this.mBundle = new GeckoBundle(6);
            }

            public LoginEntry build() {
                return new LoginEntry(this.mBundle);
            }

            public Builder guid(String str) {
                this.mBundle.putString(LoginEntry.GUID_KEY, str);
                return this;
            }

            public Builder origin(String str) {
                this.mBundle.putString("origin", str);
                return this;
            }

            public Builder formActionOrigin(String str) {
                this.mBundle.putString(LoginEntry.FORM_ACTION_ORIGIN_KEY, str);
                return this;
            }

            public Builder httpRealm(String str) {
                this.mBundle.putString(LoginEntry.HTTP_REALM_KEY, str);
                return this;
            }

            public Builder username(String str) {
                this.mBundle.putString(LoginEntry.USERNAME_KEY, str);
                return this;
            }

            public Builder password(String str) {
                this.mBundle.putString("password", str);
                return this;
            }
        }
    }

    public static class UsedField {
        public static final int PASSWORD = 1;

        protected UsedField() {
        }
    }

    public static abstract class Option<T> {
        static final String HINT_KEY = "hint";
        static final String VALUE_KEY = "value";
        public final int hint;
        public final T value;

        abstract GeckoBundle toBundle();

        public Option(T t, int i) {
            this.value = t;
            this.hint = i;
        }
    }

    public static abstract class SaveOption<T> extends Option<T> {

        public static class Hint {
            public static final int GENERATED = 1;
            public static final int LOW_CONFIDENCE = 2;
            public static final int NONE = 0;

            protected Hint() {
            }
        }

        public SaveOption(T t, int i) {
            super(t, i);
        }
    }

    public static abstract class SelectOption<T> extends Option<T> {

        public static class Hint {
            public static final int DUPLICATE_USERNAME = 4;
            public static final int GENERATED = 1;
            public static final int INSECURE_FORM = 2;
            public static final int MATCHING_ORIGIN = 8;
            public static final int NONE = 0;
        }

        public SelectOption(T t, int i) {
            super(t, i);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SelectOption {");
            sb.append("value=").append(this.value).append(", ").append("hint=").append(this.hint).append("}");
            return sb.toString();
        }
    }

    public static class LoginSaveOption extends SaveOption<LoginEntry> {
        LoginSaveOption(LoginEntry loginEntry, int i) {
            super(loginEntry, i);
        }

        public LoginSaveOption(LoginEntry loginEntry) {
            this(loginEntry, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.mozilla.geckoview.Autocomplete.Option
        GeckoBundle toBundle() {
            GeckoBundle geckoBundle = new GeckoBundle(2);
            geckoBundle.putBundle("value", ((LoginEntry) this.value).toBundle());
            geckoBundle.putInt("hint", this.hint);
            return geckoBundle;
        }
    }

    public static class AddressSaveOption extends SaveOption<Address> {
        AddressSaveOption(Address address, int i) {
            super(address, i);
        }

        public AddressSaveOption(Address address) {
            this(address, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.mozilla.geckoview.Autocomplete.Option
        GeckoBundle toBundle() {
            GeckoBundle geckoBundle = new GeckoBundle(2);
            geckoBundle.putBundle("value", ((Address) this.value).toBundle());
            geckoBundle.putInt("hint", this.hint);
            return geckoBundle;
        }
    }

    public static class LoginSelectOption extends SelectOption<LoginEntry> {
        LoginSelectOption(LoginEntry loginEntry, int i) {
            super(loginEntry, i);
        }

        public LoginSelectOption(LoginEntry loginEntry) {
            this(loginEntry, 0);
        }

        static LoginSelectOption fromBundle(GeckoBundle geckoBundle) {
            return new LoginSelectOption(new LoginEntry(geckoBundle.getBundle("value")), geckoBundle.getInt("hint"));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.mozilla.geckoview.Autocomplete.Option
        GeckoBundle toBundle() {
            GeckoBundle geckoBundle = new GeckoBundle(2);
            geckoBundle.putBundle("value", ((LoginEntry) this.value).toBundle());
            geckoBundle.putInt("hint", this.hint);
            return geckoBundle;
        }
    }

    public static class CreditCardSelectOption extends SelectOption<CreditCard> {

        public static class Hint {
            public static final int INSECURE_FORM = 2;
            public static final int NONE = 0;
        }

        CreditCardSelectOption(CreditCard creditCard, int i) {
            super(creditCard, i);
        }

        public CreditCardSelectOption(CreditCard creditCard) {
            this(creditCard, 0);
        }

        static CreditCardSelectOption fromBundle(GeckoBundle geckoBundle) {
            return new CreditCardSelectOption(new CreditCard(geckoBundle.getBundle("value")), geckoBundle.getInt("hint"));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.mozilla.geckoview.Autocomplete.Option
        GeckoBundle toBundle() {
            GeckoBundle geckoBundle = new GeckoBundle(2);
            geckoBundle.putBundle("value", ((CreditCard) this.value).toBundle());
            geckoBundle.putInt("hint", this.hint);
            return geckoBundle;
        }
    }

    public static class AddressSelectOption extends SelectOption<Address> {

        public static class Hint {
            public static final int INSECURE_FORM = 2;
            public static final int NONE = 0;
        }

        AddressSelectOption(Address address, int i) {
            super(address, i);
        }

        public AddressSelectOption(Address address) {
            this(address, 0);
        }

        static AddressSelectOption fromBundle(GeckoBundle geckoBundle) {
            return new AddressSelectOption(new Address(geckoBundle.getBundle("value")), geckoBundle.getInt("hint"));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.mozilla.geckoview.Autocomplete.Option
        GeckoBundle toBundle() {
            GeckoBundle geckoBundle = new GeckoBundle(2);
            geckoBundle.putBundle("value", ((Address) this.value).toBundle());
            geckoBundle.putInt("hint", this.hint);
            return geckoBundle;
        }
    }

    static final class StorageProxy implements BundleEventListener {
        private static final String FETCH_ADDRESS_EVENT = "GeckoView:Autocomplete:Fetch:Address";
        private static final String FETCH_CREDIT_CARD_EVENT = "GeckoView:Autocomplete:Fetch:CreditCard";
        private static final String FETCH_LOGIN_EVENT = "GeckoView:Autocomplete:Fetch:Login";
        private static final String SAVE_ADDRESS_EVENT = "GeckoView:Autocomplete:Save:Address";
        private static final String SAVE_LOGIN_EVENT = "GeckoView:Autocomplete:Save:Login";
        private static final String USED_LOGIN_EVENT = "GeckoView:Autocomplete:Used:Login";
        private StorageDelegate mDelegate;

        private void registerListener() {
            EventDispatcher.getInstance().registerUiThreadListener(this, FETCH_LOGIN_EVENT, FETCH_CREDIT_CARD_EVENT, FETCH_ADDRESS_EVENT, SAVE_LOGIN_EVENT, SAVE_ADDRESS_EVENT, USED_LOGIN_EVENT);
        }

        private void unregisterListener() {
            EventDispatcher.getInstance().unregisterUiThreadListener(this, FETCH_LOGIN_EVENT, FETCH_CREDIT_CARD_EVENT, FETCH_ADDRESS_EVENT, SAVE_LOGIN_EVENT, SAVE_ADDRESS_EVENT, USED_LOGIN_EVENT);
        }

        public synchronized void setDelegate(StorageDelegate storageDelegate) {
            StorageDelegate storageDelegate2 = this.mDelegate;
            if (storageDelegate2 == storageDelegate) {
                return;
            }
            if (storageDelegate2 != null) {
                unregisterListener();
            }
            this.mDelegate = storageDelegate;
            if (storageDelegate != null) {
                registerListener();
            }
        }

        public synchronized StorageDelegate getDelegate() {
            return this.mDelegate;
        }

        @Override // org.mozilla.gecko.util.BundleEventListener
        public synchronized void handleMessage(String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
            if (this.mDelegate == null) {
                if (eventCallback != null) {
                    eventCallback.sendError("No StorageDelegate attached");
                }
                return;
            }
            if (FETCH_LOGIN_EVENT.equals(str)) {
                GeckoResult<LoginEntry[]> geckoResultOnLoginFetch = this.mDelegate.onLoginFetch(geckoBundle.getString("domain"));
                if (geckoResultOnLoginFetch == null) {
                    eventCallback.sendSuccess(new GeckoBundle[0]);
                    return;
                }
                eventCallback.resolveTo(geckoResultOnLoginFetch.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.Autocomplete$StorageProxy$$ExternalSyntheticLambda2
                    @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                    public final Object onValue(Object obj) {
                        return Autocomplete.StorageProxy.lambda$handleMessage$0((Autocomplete.LoginEntry[]) obj);
                    }
                }));
            } else if (FETCH_CREDIT_CARD_EVENT.equals(str)) {
                GeckoResult<CreditCard[]> geckoResultOnCreditCardFetch = this.mDelegate.onCreditCardFetch();
                if (geckoResultOnCreditCardFetch == null) {
                    eventCallback.sendSuccess(new GeckoBundle[0]);
                    return;
                }
                eventCallback.resolveTo(geckoResultOnCreditCardFetch.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.Autocomplete$StorageProxy$$ExternalSyntheticLambda1
                    @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                    public final Object onValue(Object obj) {
                        return Autocomplete.StorageProxy.lambda$handleMessage$1((Autocomplete.CreditCard[]) obj);
                    }
                }));
            } else if (FETCH_ADDRESS_EVENT.equals(str)) {
                GeckoResult<Address[]> geckoResultOnAddressFetch = this.mDelegate.onAddressFetch();
                if (geckoResultOnAddressFetch == null) {
                    eventCallback.sendSuccess(new GeckoBundle[0]);
                    return;
                }
                eventCallback.resolveTo(geckoResultOnAddressFetch.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.Autocomplete$StorageProxy$$ExternalSyntheticLambda0
                    @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                    public final Object onValue(Object obj) {
                        return Autocomplete.StorageProxy.lambda$handleMessage$2((Autocomplete.Address[]) obj);
                    }
                }));
            } else if (SAVE_LOGIN_EVENT.equals(str)) {
                this.mDelegate.onLoginSave(new LoginEntry(geckoBundle.getBundle("login")));
            } else if (SAVE_ADDRESS_EVENT.equals(str)) {
                this.mDelegate.onAddressSave(new Address(geckoBundle.getBundle("address")));
            } else if (USED_LOGIN_EVENT.equals(str)) {
                this.mDelegate.onLoginUsed(new LoginEntry(geckoBundle.getBundle("login")), geckoBundle.getInt("usedFields"));
            }
        }

        static /* synthetic */ GeckoBundle[] lambda$handleMessage$0(LoginEntry[] loginEntryArr) throws Throwable {
            if (loginEntryArr == null) {
                return new GeckoBundle[0];
            }
            GeckoBundle[] geckoBundleArr = new GeckoBundle[loginEntryArr.length];
            for (int i = 0; i < loginEntryArr.length; i++) {
                geckoBundleArr[i] = loginEntryArr[i].toBundle();
            }
            return geckoBundleArr;
        }

        static /* synthetic */ GeckoBundle[] lambda$handleMessage$1(CreditCard[] creditCardArr) throws Throwable {
            if (creditCardArr == null) {
                return new GeckoBundle[0];
            }
            GeckoBundle[] geckoBundleArr = new GeckoBundle[creditCardArr.length];
            for (int i = 0; i < creditCardArr.length; i++) {
                geckoBundleArr[i] = creditCardArr[i].toBundle();
            }
            return geckoBundleArr;
        }

        static /* synthetic */ GeckoBundle[] lambda$handleMessage$2(Address[] addressArr) throws Throwable {
            if (addressArr == null) {
                return new GeckoBundle[0];
            }
            GeckoBundle[] geckoBundleArr = new GeckoBundle[addressArr.length];
            for (int i = 0; i < addressArr.length; i++) {
                geckoBundleArr[i] = addressArr[i].toBundle();
            }
            return geckoBundleArr;
        }
    }
}
