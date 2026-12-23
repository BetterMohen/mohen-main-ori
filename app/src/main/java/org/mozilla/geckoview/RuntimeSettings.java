package org.mozilla.geckoview;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.util.GeckoBundle;

/* JADX INFO: loaded from: classes3.dex */
public abstract class RuntimeSettings implements Parcelable {
    private final ArrayList<RuntimeSettings> mChildren;
    private RuntimeSettings mParent;
    private final ArrayList<Pref<?>> mPrefs;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static abstract class Builder<Settings extends RuntimeSettings> {
        private final Settings mSettings = (Settings) newSettings(null);

        protected abstract Settings newSettings(Settings settings);

        public Settings build() {
            return (Settings) newSettings(this.mSettings);
        }

        protected Settings getSettings() {
            return this.mSettings;
        }
    }

    class Pref<T> {
        public final T defaultValue;
        private boolean mIsSet;
        private T mValue;
        public final String name;

        public Pref(String str, T t) {
            this.name = str;
            this.defaultValue = t;
            this.mValue = t;
            RuntimeSettings.this.addPref(this);
        }

        public void set(T t) {
            this.mValue = t;
            this.mIsSet = true;
        }

        public void commit(T t) {
            if (t.equals(this.mValue)) {
                return;
            }
            set(t);
            commit();
        }

        public void commit() {
            GeckoRuntime runtime = RuntimeSettings.this.getRuntime();
            if (runtime == null) {
                return;
            }
            GeckoBundle geckoBundle = new GeckoBundle(1);
            addToBundle(geckoBundle);
            runtime.setDefaultPrefs(geckoBundle);
        }

        public T get() {
            return this.mValue;
        }

        public boolean isSet() {
            return this.mIsSet;
        }

        public void reset() {
            this.mValue = this.defaultValue;
            this.mIsSet = false;
        }

        private void addToBundle(GeckoBundle geckoBundle) {
            T t = this.mIsSet ? this.mValue : this.defaultValue;
            if (t instanceof String) {
                geckoBundle.putString(this.name, (String) t);
            } else if (t instanceof Integer) {
                geckoBundle.putInt(this.name, ((Integer) t).intValue());
            } else {
                if (t instanceof Boolean) {
                    geckoBundle.putBoolean(this.name, ((Boolean) t).booleanValue());
                    return;
                }
                throw new UnsupportedOperationException("Unhandled pref type for " + this.name);
            }
        }
    }

    protected RuntimeSettings() {
        this(null);
    }

    protected RuntimeSettings(RuntimeSettings runtimeSettings) {
        this.mPrefs = new ArrayList<>();
        this.mChildren = new ArrayList<>();
        setParent(runtimeSettings);
    }

    protected void updatePrefs(RuntimeSettings runtimeSettings) {
        if (this.mPrefs.size() != runtimeSettings.mPrefs.size()) {
            throw new IllegalArgumentException("Settings must be compatible");
        }
        for (int i = 0; i < this.mPrefs.size(); i++) {
            if (!this.mPrefs.get(i).name.equals(runtimeSettings.mPrefs.get(i).name)) {
                throw new IllegalArgumentException("Settings must be compatible");
            }
            if (runtimeSettings.mPrefs.get(i).isSet()) {
                this.mPrefs.get(i).commit(runtimeSettings.mPrefs.get(i).get());
            }
        }
    }

    GeckoRuntime getRuntime() {
        RuntimeSettings runtimeSettings = this.mParent;
        if (runtimeSettings != null) {
            return runtimeSettings.getRuntime();
        }
        return null;
    }

    private void setParent(RuntimeSettings runtimeSettings) {
        this.mParent = runtimeSettings;
        if (runtimeSettings != null) {
            runtimeSettings.addChild(this);
        }
    }

    private void addChild(RuntimeSettings runtimeSettings) {
        this.mChildren.add(runtimeSettings);
    }

    void addPref(Pref<?> pref) {
        this.mPrefs.add(pref);
    }

    Map<String, Object> getPrefsMap() {
        final ArrayMap arrayMap = new ArrayMap();
        forAllPrefs(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.RuntimeSettings$$ExternalSyntheticLambda0
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) {
                RuntimeSettings.Pref pref = (RuntimeSettings.Pref) obj;
                arrayMap.put(pref.name, pref.get());
            }
        });
        return Collections.unmodifiableMap(arrayMap);
    }

    private void forAllPrefs(GeckoResult.Consumer<Pref<?>> consumer) {
        Iterator<RuntimeSettings> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().forAllPrefs(consumer);
        }
        Iterator<Pref<?>> it2 = this.mPrefs.iterator();
        while (it2.hasNext()) {
            consumer.accept(it2.next());
        }
    }

    void commitResetPrefs() {
        final ArrayList arrayList = new ArrayList();
        forAllPrefs(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.RuntimeSettings$$ExternalSyntheticLambda1
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) {
                arrayList.add(((RuntimeSettings.Pref) obj).name);
            }
        });
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putStringArray("names", arrayList);
        EventDispatcher.getInstance().dispatch("GeckoView:ResetUserPrefs", geckoBundle);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Iterator<Pref<?>> it = this.mPrefs.iterator();
        while (it.hasNext()) {
            parcel.writeValue(it.next().get());
        }
    }

    public void readFromParcel(Parcel parcel) {
        Iterator<Pref<?>> it = this.mPrefs.iterator();
        while (it.hasNext()) {
            it.next().commit(parcel.readValue(getClass().getClassLoader()));
        }
    }
}
