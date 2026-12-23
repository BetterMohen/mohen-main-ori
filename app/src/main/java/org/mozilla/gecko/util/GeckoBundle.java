package org.mozilla.gecko.util;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.SimpleArrayMap;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
public final class GeckoBundle implements Parcelable {
    private static final boolean DEBUG = false;
    private static final String LOGTAG = "GeckoBundle";
    private SimpleArrayMap<String, Object> mMap;

    @WrapForJNI(calledFrom = "gecko")
    private static final boolean[] EMPTY_BOOLEAN_ARRAY = new boolean[0];
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final long[] EMPTY_LONG_ARRAY = new long[0];
    private static final double[] EMPTY_DOUBLE_ARRAY = new double[0];
    private static final String[] EMPTY_STRING_ARRAY = new String[0];
    private static final GeckoBundle[] EMPTY_BUNDLE_ARRAY = new GeckoBundle[0];
    public static final Parcelable.Creator<GeckoBundle> CREATOR = new Parcelable.Creator<GeckoBundle>() { // from class: org.mozilla.gecko.util.GeckoBundle.1
        @Override // android.os.Parcelable.Creator
        public GeckoBundle createFromParcel(Parcel parcel) {
            GeckoBundle geckoBundle = new GeckoBundle(0);
            geckoBundle.readFromParcel(parcel);
            return geckoBundle;
        }

        @Override // android.os.Parcelable.Creator
        public GeckoBundle[] newArray(int i) {
            return new GeckoBundle[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GeckoBundle() {
        this.mMap = new SimpleArrayMap<>();
    }

    public GeckoBundle(int i) {
        this.mMap = new SimpleArrayMap<>(i);
    }

    public GeckoBundle(GeckoBundle geckoBundle) {
        this.mMap = new SimpleArrayMap<>(geckoBundle.mMap);
    }

    @WrapForJNI(calledFrom = "gecko")
    private GeckoBundle(String[] strArr, Object[] objArr) {
        int length = strArr.length;
        this.mMap = new SimpleArrayMap<>(length);
        for (int i = 0; i < length; i++) {
            this.mMap.put(strArr[i], objArr[i]);
        }
    }

    public void clear() {
        this.mMap.clear();
    }

    public boolean containsKey(String str) {
        return this.mMap.get(str) != null;
    }

    public Object get(String str) {
        return this.mMap.get(str);
    }

    public boolean getBoolean(String str, boolean z) {
        Object obj = this.mMap.get(str);
        return obj == null ? z : ((Boolean) obj).booleanValue();
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public Boolean getBooleanObject(String str, Boolean bool) {
        Object obj = this.mMap.get(str);
        return obj == null ? bool : (Boolean) obj;
    }

    public Boolean getBooleanObject(String str) {
        return getBooleanObject(str, null);
    }

    public boolean[] getBooleanArray(String str) {
        Object obj = this.mMap.get(str);
        if (obj == null) {
            return null;
        }
        return Array.getLength(obj) == 0 ? EMPTY_BOOLEAN_ARRAY : (boolean[]) obj;
    }

    public double getDouble(String str, double d) {
        Object obj = this.mMap.get(str);
        return obj == null ? d : ((Number) obj).doubleValue();
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    private static double[] getDoubleArray(int[] iArr) {
        int length = iArr.length;
        double[] dArr = new double[length];
        for (int i = 0; i < length; i++) {
            dArr[i] = iArr[i];
        }
        return dArr;
    }

    public double[] getDoubleArray(String str) {
        Object obj = this.mMap.get(str);
        if (obj == null) {
            return null;
        }
        if (Array.getLength(obj) == 0) {
            return EMPTY_DOUBLE_ARRAY;
        }
        return obj instanceof int[] ? getDoubleArray((int[]) obj) : (double[]) obj;
    }

    public int getInt(String str, int i) {
        Object obj = this.mMap.get(str);
        return obj == null ? i : ((Number) obj).intValue();
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public Integer getInteger(String str, Integer num) {
        Object obj = this.mMap.get(str);
        return obj == null ? num : (Integer) obj;
    }

    public Integer getInteger(String str) {
        return getInteger(str, null);
    }

    private static int[] getIntArray(double[] dArr) {
        int length = dArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = (int) dArr[i];
        }
        return iArr;
    }

    public int[] getIntArray(String str) {
        Object obj = this.mMap.get(str);
        if (obj == null) {
            return null;
        }
        if (Array.getLength(obj) == 0) {
            return EMPTY_INT_ARRAY;
        }
        return obj instanceof double[] ? getIntArray((double[]) obj) : (int[]) obj;
    }

    public long getLong(String str, long j) {
        Object obj = this.mMap.get(str);
        return obj == null ? j : ((Number) obj).longValue();
    }

    public long getLong(String str) {
        return getLong(str, 0L);
    }

    private static long[] getLongArray(Object obj) {
        int length = Array.getLength(obj);
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = ((Number) Array.get(obj, i)).longValue();
        }
        return jArr;
    }

    public long[] getLongArray(String str) {
        Object obj = this.mMap.get(str);
        if (obj == null) {
            return null;
        }
        return Array.getLength(obj) == 0 ? EMPTY_LONG_ARRAY : getLongArray(obj);
    }

    public String getString(String str, String str2) {
        Object obj = this.mMap.get(str);
        return obj == null ? str2 : (String) obj;
    }

    public String getString(String str) {
        return getString(str, null);
    }

    private static int getNullArrayLength(Object obj) {
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            if (Array.get(obj, i) != null) {
                throw new ClassCastException("Cannot cast array type");
            }
        }
        return length;
    }

    public String[] getStringArray(String str) {
        Object obj = this.mMap.get(str);
        if (obj == null) {
            return null;
        }
        if (Array.getLength(obj) == 0) {
            return EMPTY_STRING_ARRAY;
        }
        return !(obj instanceof String[]) ? new String[getNullArrayLength(obj)] : (String[]) obj;
    }

    public GeckoBundle getBundle(String str) {
        return (GeckoBundle) this.mMap.get(str);
    }

    public GeckoBundle[] getBundleArray(String str) {
        Object obj = this.mMap.get(str);
        if (obj == null) {
            return null;
        }
        if (Array.getLength(obj) == 0) {
            return EMPTY_BUNDLE_ARRAY;
        }
        return !(obj instanceof GeckoBundle[]) ? new GeckoBundle[getNullArrayLength(obj)] : (GeckoBundle[]) obj;
    }

    public boolean isEmpty() {
        return this.mMap.isEmpty();
    }

    @WrapForJNI(calledFrom = "gecko")
    public String[] keys() {
        int size = this.mMap.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = this.mMap.keyAt(i);
        }
        return strArr;
    }

    @WrapForJNI(calledFrom = "gecko")
    private Object[] values() {
        int size = this.mMap.size();
        Object[] objArr = new Object[size];
        for (int i = 0; i < size; i++) {
            objArr[i] = this.mMap.valueAt(i);
        }
        return objArr;
    }

    private void put(String str, Object obj) {
        throw new UnsupportedOperationException();
    }

    public void putBoolean(String str, boolean z) {
        this.mMap.put(str, Boolean.valueOf(z));
    }

    public void putBooleanArray(String str, boolean[] zArr) {
        this.mMap.put(str, zArr);
    }

    public void putBooleanArray(String str, Boolean[] boolArr) {
        if (boolArr == null) {
            this.mMap.put(str, null);
            return;
        }
        boolean[] zArr = new boolean[boolArr.length];
        for (int i = 0; i < boolArr.length; i++) {
            zArr[i] = boolArr[i].booleanValue();
        }
        this.mMap.put(str, zArr);
    }

    public void putBooleanArray(String str, Collection<Boolean> collection) {
        if (collection == null) {
            this.mMap.put(str, null);
            return;
        }
        boolean[] zArr = new boolean[collection.size()];
        int i = 0;
        Iterator<Boolean> it = collection.iterator();
        while (it.hasNext()) {
            zArr[i] = it.next().booleanValue();
            i++;
        }
        this.mMap.put(str, zArr);
    }

    public void putDouble(String str, double d) {
        this.mMap.put(str, Double.valueOf(d));
    }

    public void putDoubleArray(String str, double[] dArr) {
        this.mMap.put(str, dArr);
    }

    public void putDoubleArray(String str, Double[] dArr) {
        putDoubleArray(str, Arrays.asList(dArr));
    }

    public void putDoubleArray(String str, Collection<Double> collection) {
        if (collection == null) {
            this.mMap.put(str, null);
            return;
        }
        double[] dArr = new double[collection.size()];
        int i = 0;
        Iterator<Double> it = collection.iterator();
        while (it.hasNext()) {
            dArr[i] = it.next().doubleValue();
            i++;
        }
        this.mMap.put(str, dArr);
    }

    public void putInt(String str, int i) {
        this.mMap.put(str, Integer.valueOf(i));
    }

    public void putIntArray(String str, int[] iArr) {
        this.mMap.put(str, iArr);
    }

    public void putIntArray(String str, Integer[] numArr) {
        putIntArray(str, Arrays.asList(numArr));
    }

    public void putIntArray(String str, Collection<Integer> collection) {
        if (collection == null) {
            this.mMap.put(str, null);
            return;
        }
        int[] iArr = new int[collection.size()];
        int i = 0;
        Iterator<Integer> it = collection.iterator();
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        this.mMap.put(str, iArr);
    }

    public void putLong(String str, long j) {
        this.mMap.put(str, Double.valueOf(j));
    }

    public void putLongArray(String str, long[] jArr) {
        if (jArr == null) {
            this.mMap.put(str, null);
            return;
        }
        double[] dArr = new double[jArr.length];
        for (int i = 0; i < jArr.length; i++) {
            dArr[i] = jArr[i];
        }
        this.mMap.put(str, dArr);
    }

    public void putLongArray(String str, Long[] lArr) {
        putLongArray(str, Arrays.asList(lArr));
    }

    public void putLongArray(String str, Collection<Long> collection) {
        if (collection == null) {
            this.mMap.put(str, null);
            return;
        }
        double[] dArr = new double[collection.size()];
        int i = 0;
        Iterator<Long> it = collection.iterator();
        while (it.hasNext()) {
            dArr[i] = it.next().longValue();
            i++;
        }
        this.mMap.put(str, dArr);
    }

    public void putString(String str, String str2) {
        this.mMap.put(str, str2);
    }

    public void putStringArray(String str, String[] strArr) {
        this.mMap.put(str, strArr);
    }

    public void putStringArray(String str, Collection<String> collection) {
        if (collection == null) {
            this.mMap.put(str, null);
            return;
        }
        String[] strArr = new String[collection.size()];
        int i = 0;
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            strArr[i] = it.next();
            i++;
        }
        this.mMap.put(str, strArr);
    }

    public void putBundle(String str, GeckoBundle geckoBundle) {
        this.mMap.put(str, geckoBundle);
    }

    public void putBundleArray(String str, GeckoBundle[] geckoBundleArr) {
        this.mMap.put(str, geckoBundleArr);
    }

    public void putBundleArray(String str, Collection<GeckoBundle> collection) {
        if (collection == null) {
            this.mMap.put(str, null);
            return;
        }
        GeckoBundle[] geckoBundleArr = new GeckoBundle[collection.size()];
        int i = 0;
        Iterator<GeckoBundle> it = collection.iterator();
        while (it.hasNext()) {
            geckoBundleArr[i] = it.next();
            i++;
        }
        this.mMap.put(str, geckoBundleArr);
    }

    public void remove(String str) {
        this.mMap.remove(str);
    }

    public int size() {
        return this.mMap.size();
    }

    private static Object normalizeValue(Object obj) {
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            return iArr.length == 0 ? EMPTY_STRING_ARRAY : getDoubleArray(iArr);
        }
        if (obj == null || !obj.getClass().isArray()) {
            return obj;
        }
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            if (Array.get(obj, i) != null) {
                return obj;
            }
        }
        return length == 0 ? EMPTY_STRING_ARRAY : new String[length];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeckoBundle)) {
            return false;
        }
        SimpleArrayMap<String, Object> simpleArrayMap = ((GeckoBundle) obj).mMap;
        SimpleArrayMap<String, Object> simpleArrayMap2 = this.mMap;
        if (simpleArrayMap2 == simpleArrayMap) {
            return true;
        }
        if (simpleArrayMap2.size() != simpleArrayMap.size()) {
            return false;
        }
        for (int i = 0; i < this.mMap.size(); i++) {
            int iIndexOfKey = simpleArrayMap.indexOfKey(this.mMap.keyAt(i));
            if (iIndexOfKey < 0) {
                return false;
            }
            Object objNormalizeValue = normalizeValue(this.mMap.valueAt(i));
            Object objNormalizeValue2 = normalizeValue(simpleArrayMap.valueAt(iIndexOfKey));
            if (objNormalizeValue != objNormalizeValue2) {
                if (objNormalizeValue == null || objNormalizeValue2 == null) {
                    return false;
                }
                Class<?> cls = objNormalizeValue.getClass();
                Class<?> cls2 = objNormalizeValue2.getClass();
                if (cls != cls2 && !cls.equals(cls2)) {
                    return false;
                }
                if (!cls.isArray()) {
                    if (!objNormalizeValue.equals(objNormalizeValue2)) {
                        return false;
                    }
                } else {
                    int length = Array.getLength(objNormalizeValue);
                    if (length != Array.getLength(objNormalizeValue2)) {
                        return false;
                    }
                    for (int i2 = 0; i2 < length; i2++) {
                        Object obj2 = Array.get(objNormalizeValue, i2);
                        Object obj3 = Array.get(objNormalizeValue2, i2);
                        if (obj2 != obj3 && (obj2 == null || obj3 == null || !obj2.equals(obj3))) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public int hashCode() {
        return this.mMap.hashCode();
    }

    public String toString() {
        return this.mMap.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v11, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [org.json.JSONArray] */
    public JSONObject toJSONObject() throws JSONException {
        ?? jSONArray;
        ?? jSONObject = new JSONObject();
        for (int i = 0; i < this.mMap.size(); i++) {
            ?? ValueAt = this.mMap.valueAt(i);
            if (ValueAt instanceof GeckoBundle) {
                ValueAt = ((GeckoBundle) ValueAt).toJSONObject();
            } else {
                if (ValueAt instanceof GeckoBundle[]) {
                    GeckoBundle[] geckoBundleArr = (GeckoBundle[]) ValueAt;
                    jSONArray = new JSONArray();
                    int length = geckoBundleArr.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        GeckoBundle geckoBundle = geckoBundleArr[i2];
                        jSONArray.put(geckoBundle == null ? JSONObject.NULL : geckoBundle.toJSONObject());
                    }
                } else if (Build.VERSION.SDK_INT >= 19) {
                    jSONArray = JSONObject.wrap(ValueAt);
                    if (jSONArray == 0) {
                        ValueAt = ValueAt.toString();
                    }
                } else if (ValueAt == 0) {
                    ValueAt = JSONObject.NULL;
                } else if (ValueAt.getClass().isArray()) {
                    jSONArray = new JSONArray();
                    for (int i3 = 0; i3 < Array.getLength(ValueAt); i3++) {
                        jSONArray.put(Array.get(ValueAt, i3));
                    }
                }
                ValueAt = jSONArray;
            }
            jSONObject.put(this.mMap.keyAt(i), ValueAt);
        }
        return jSONObject;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle(this.mMap.size());
        for (int i = 0; i < this.mMap.size(); i++) {
            String strKeyAt = this.mMap.keyAt(i);
            Object objValueAt = this.mMap.valueAt(i);
            if (objValueAt == null) {
                bundle.putString(strKeyAt, null);
            } else if (objValueAt instanceof GeckoBundle) {
                bundle.putBundle(strKeyAt, ((GeckoBundle) objValueAt).toBundle());
            } else if (objValueAt instanceof GeckoBundle[]) {
                GeckoBundle[] geckoBundleArr = (GeckoBundle[]) objValueAt;
                Parcelable[] parcelableArr = new Parcelable[geckoBundleArr.length];
                for (int i2 = 0; i2 < geckoBundleArr.length; i2++) {
                    if (geckoBundleArr[i2] != null) {
                        parcelableArr[i2] = geckoBundleArr[i2].toBundle();
                    }
                }
                bundle.putParcelableArray(strKeyAt, parcelableArr);
            } else if (objValueAt instanceof Boolean) {
                bundle.putBoolean(strKeyAt, ((Boolean) objValueAt).booleanValue());
            } else if (objValueAt instanceof boolean[]) {
                bundle.putBooleanArray(strKeyAt, (boolean[]) objValueAt);
            } else if ((objValueAt instanceof Byte) || (objValueAt instanceof Short) || (objValueAt instanceof Integer)) {
                bundle.putInt(strKeyAt, ((Number) objValueAt).intValue());
            } else if (objValueAt instanceof int[]) {
                bundle.putIntArray(strKeyAt, (int[]) objValueAt);
            } else if ((objValueAt instanceof Float) || (objValueAt instanceof Double) || (objValueAt instanceof Long)) {
                bundle.putDouble(strKeyAt, ((Number) objValueAt).doubleValue());
            } else if (objValueAt instanceof double[]) {
                bundle.putDoubleArray(strKeyAt, (double[]) objValueAt);
            } else if ((objValueAt instanceof CharSequence) || (objValueAt instanceof Character)) {
                bundle.putString(strKeyAt, objValueAt.toString());
            } else if (objValueAt instanceof String[]) {
                bundle.putStringArray(strKeyAt, (String[]) objValueAt);
            } else {
                throw new UnsupportedOperationException();
            }
        }
        return bundle;
    }

    public static GeckoBundle fromBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String[] strArr = new String[bundle.size()];
        Object[] objArr = new Object[bundle.size()];
        int i = 0;
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            strArr[i] = str;
            if ((obj instanceof Bundle) || obj == null) {
                objArr[i] = fromBundle((Bundle) obj);
            } else if (obj instanceof Parcelable[]) {
                Parcelable[] parcelableArr = (Parcelable[]) obj;
                GeckoBundle[] geckoBundleArr = new GeckoBundle[parcelableArr.length];
                for (int i2 = 0; i2 < parcelableArr.length; i2++) {
                    geckoBundleArr[i2] = fromBundle((Bundle) parcelableArr[i2]);
                }
                objArr[i] = geckoBundleArr;
            } else if ((obj instanceof Boolean) || (obj instanceof Integer) || (obj instanceof Double) || (obj instanceof String) || (obj instanceof boolean[]) || (obj instanceof int[]) || (obj instanceof double[]) || (obj instanceof String[])) {
                objArr[i] = obj;
            } else if ((obj instanceof Byte) || (obj instanceof Short)) {
                objArr[i] = Integer.valueOf(((Number) obj).intValue());
            } else if ((obj instanceof Float) || (obj instanceof Long)) {
                objArr[i] = Double.valueOf(((Number) obj).doubleValue());
            } else if ((obj instanceof CharSequence) || (obj instanceof Character)) {
                objArr[i] = obj.toString();
            } else {
                throw new UnsupportedOperationException();
            }
            i++;
        }
        return new GeckoBundle(strArr, objArr);
    }

    private static Object fromJSONValue(Object obj) throws JSONException {
        Object objNewInstance = null;
        if (obj == null || obj == JSONObject.NULL) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return fromJSONObject((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            if (length == 0) {
                return EMPTY_BOOLEAN_ARRAY;
            }
            for (int i = 0; i < length; i++) {
                Object objFromJSONValue = fromJSONValue(jSONArray.opt(i));
                if (objFromJSONValue != null) {
                    if (objNewInstance == null) {
                        Class<?> cls = objFromJSONValue.getClass();
                        if (cls == Boolean.class) {
                            cls = Boolean.TYPE;
                        } else if (cls == Integer.class) {
                            cls = Integer.TYPE;
                        } else if (cls == Double.class) {
                            cls = Double.TYPE;
                        }
                        objNewInstance = Array.newInstance(cls, length);
                    }
                    Array.set(objNewInstance, i, objFromJSONValue);
                }
            }
            return objNewInstance == null ? new String[length] : objNewInstance;
        }
        if ((obj instanceof Boolean) || (obj instanceof Integer) || (obj instanceof Double) || (obj instanceof String)) {
            return obj;
        }
        if ((obj instanceof Byte) || (obj instanceof Short)) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if ((obj instanceof Float) || (obj instanceof Long)) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        return obj.toString();
    }

    public static GeckoBundle fromJSONObject(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null || jSONObject == JSONObject.NULL) {
            return null;
        }
        String[] strArr = new String[jSONObject.length()];
        Object[] objArr = new Object[jSONObject.length()];
        Iterator<String> itKeys = jSONObject.keys();
        int i = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            strArr[i] = next;
            objArr[i] = fromJSONValue(jSONObject.opt(next));
            i++;
        }
        return new GeckoBundle(strArr, objArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.mMap.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeString(this.mMap.keyAt(i2));
            parcel.writeValue(this.mMap.valueAt(i2));
        }
    }

    public void readFromParcel(Parcel parcel) {
        ClassLoader classLoader = getClass().getClassLoader();
        int i = parcel.readInt();
        this.mMap.clear();
        this.mMap.ensureCapacity(i);
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            Object value = parcel.readValue(classLoader);
            if (value instanceof Parcelable[]) {
                Parcelable[] parcelableArr = (Parcelable[]) value;
                value = Arrays.copyOf(parcelableArr, parcelableArr.length, GeckoBundle[].class);
            }
            this.mMap.put(string, value);
        }
    }
}
