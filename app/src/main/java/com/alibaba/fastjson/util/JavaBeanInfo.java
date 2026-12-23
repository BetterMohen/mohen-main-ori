package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.net.NetConfig;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class JavaBeanInfo {
    public final Method buildMethod;
    public final Class<?> builderClass;
    public final Class<?> clazz;
    public final Constructor<?> creatorConstructor;
    public Type[] creatorConstructorParameterTypes;
    public String[] creatorConstructorParameters;
    public final Constructor<?> defaultConstructor;
    public final int defaultConstructorParameterSize;
    public final Method factoryMethod;
    public final FieldInfo[] fields;
    public final JSONType jsonType;

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    public boolean f1891kotlin;
    public Constructor<?> kotlinDefaultConstructor;
    public String[] orders;
    public final int parserFeatures;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public JavaBeanInfo(Class<?> cls, Class<?> cls2, Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, JSONType jSONType, List<FieldInfo> list) {
        JSONField jSONField;
        this.clazz = cls;
        this.builderClass = cls2;
        this.defaultConstructor = constructor;
        this.creatorConstructor = constructor2;
        this.factoryMethod = method;
        this.parserFeatures = TypeUtils.getParserFeatures(cls);
        this.buildMethod = method2;
        this.jsonType = jSONType;
        if (jSONType != null) {
            String strTypeName = jSONType.typeName();
            String strTypeKey = jSONType.typeKey();
            this.typeKey = strTypeKey.length() <= 0 ? null : strTypeKey;
            if (strTypeName.length() != 0) {
                this.typeName = strTypeName;
            } else {
                this.typeName = cls.getName();
            }
            String[] strArrOrders = jSONType.orders();
            this.orders = strArrOrders.length == 0 ? null : strArrOrders;
        } else {
            this.typeName = cls.getName();
            this.typeKey = null;
            this.orders = null;
        }
        FieldInfo[] fieldInfoArr = new FieldInfo[list.size()];
        this.fields = fieldInfoArr;
        list.toArray(fieldInfoArr);
        FieldInfo[] fieldInfoArr2 = new FieldInfo[fieldInfoArr.length];
        boolean z = false;
        if (this.orders != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (FieldInfo fieldInfo : fieldInfoArr) {
                linkedHashMap.put(fieldInfo.name, fieldInfo);
            }
            int i = 0;
            for (String str : this.orders) {
                FieldInfo fieldInfo2 = (FieldInfo) linkedHashMap.get(str);
                if (fieldInfo2 != null) {
                    fieldInfoArr2[i] = fieldInfo2;
                    linkedHashMap.remove(str);
                    i++;
                }
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                fieldInfoArr2[i] = (FieldInfo) it.next();
                i++;
            }
        } else {
            System.arraycopy(fieldInfoArr, 0, fieldInfoArr2, 0, fieldInfoArr.length);
            Arrays.sort(fieldInfoArr2);
        }
        this.sortedFields = Arrays.equals(this.fields, fieldInfoArr2) ? this.fields : fieldInfoArr2;
        if (constructor != null) {
            this.defaultConstructorParameterSize = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.defaultConstructorParameterSize = method.getParameterTypes().length;
        } else {
            this.defaultConstructorParameterSize = 0;
        }
        if (constructor2 != null) {
            this.creatorConstructorParameterTypes = constructor2.getParameterTypes();
            boolean zIsKotlin = TypeUtils.isKotlin(cls);
            this.f1891kotlin = zIsKotlin;
            if (zIsKotlin) {
                this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
                try {
                    this.kotlinDefaultConstructor = cls.getConstructor(new Class[0]);
                } catch (Throwable unused) {
                }
                Annotation[][] parameterAnnotations = constructor2.getParameterAnnotations();
                for (int i2 = 0; i2 < this.creatorConstructorParameters.length && i2 < parameterAnnotations.length; i2++) {
                    Annotation[] annotationArr = parameterAnnotations[i2];
                    int length = annotationArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            jSONField = null;
                            break;
                        }
                        Annotation annotation = annotationArr[i3];
                        if (annotation instanceof JSONField) {
                            jSONField = (JSONField) annotation;
                            break;
                        }
                        i3++;
                    }
                    if (jSONField != null) {
                        String strName = jSONField.name();
                        if (strName.length() > 0) {
                            this.creatorConstructorParameters[i2] = strName;
                        }
                    }
                }
                return;
            }
            if (this.creatorConstructorParameterTypes.length == this.fields.length) {
                int i4 = 0;
                while (true) {
                    Type[] typeArr = this.creatorConstructorParameterTypes;
                    if (i4 >= typeArr.length) {
                        z = true;
                        break;
                    } else if (typeArr[i4] != this.fields[i4].fieldClass) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            if (z) {
                return;
            }
            this.creatorConstructorParameters = ASMUtils.lookupParameterNames(constructor2);
        }
    }

    private static FieldInfo getField(List<FieldInfo> list, String str) {
        for (FieldInfo fieldInfo : list) {
            if (fieldInfo.name.equals(str)) {
                return fieldInfo;
            }
            Field field = fieldInfo.field;
            if (field != null && fieldInfo.getAnnotation() != null && field.getName().equals(str)) {
                return fieldInfo;
            }
        }
        return null;
    }

    static boolean add(List<FieldInfo> list, FieldInfo fieldInfo) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldInfo fieldInfo2 = list.get(size);
            if (fieldInfo2.name.equals(fieldInfo.name) && (!fieldInfo2.getOnly || fieldInfo.getOnly)) {
                if (fieldInfo2.fieldClass.isAssignableFrom(fieldInfo.fieldClass)) {
                    list.set(size, fieldInfo);
                    return true;
                }
                if (fieldInfo2.compareTo(fieldInfo) >= 0) {
                    return false;
                }
                list.set(size, fieldInfo);
                return true;
            }
        }
        list.add(fieldInfo);
        return true;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy) {
        return build(cls, type, propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean);
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0299  */
    /* JADX WARN: Code duplicated, block: B:146:0x029f  */
    /* JADX WARN: Code duplicated, block: B:200:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:225:0x04b8 A[PHI: r10
      0x04b8: PHI (r10v20 java.lang.String) = (r10v19 java.lang.String), (r10v19 java.lang.String), (r10v21 java.lang.String) binds: [B:224:0x04b6, B:227:0x04c6, B:231:0x04df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:258:0x057a  */
    /* JADX WARN: Code duplicated, block: B:260:0x058f  */
    /* JADX WARN: Code duplicated, block: B:261:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:271:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:273:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:275:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:277:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:286:0x063d  */
    /* JADX WARN: Code duplicated, block: B:289:0x0647 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:290:0x0649  */
    /* JADX WARN: Code duplicated, block: B:291:0x064f  */
    /* JADX WARN: Code duplicated, block: B:293:0x0653  */
    /* JADX WARN: Code duplicated, block: B:296:0x065a  */
    /* JADX WARN: Code duplicated, block: B:297:0x065c  */
    /* JADX WARN: Code duplicated, block: B:300:0x0663  */
    /* JADX WARN: Code duplicated, block: B:302:0x0681  */
    /* JADX WARN: Code duplicated, block: B:303:0x069f  */
    /* JADX WARN: Code duplicated, block: B:304:0x06a3 A[DONT_INVERT, PHI: r6 r16 r23
      0x06a3: PHI (r6v7 int) = (r6v6 int), (r6v11 int) binds: [B:296:0x065a, B:303:0x069f] A[DONT_GENERATE, DONT_INLINE]
      0x06a3: PHI (r16v8 int) = (r16v7 int), (r16v11 int) binds: [B:296:0x065a, B:303:0x069f] A[DONT_GENERATE, DONT_INLINE]
      0x06a3: PHI (r23v6 int) = (r23v5 int), (r23v8 int) binds: [B:296:0x065a, B:303:0x069f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:305:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:307:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:308:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:310:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:324:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:326:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:327:0x0704  */
    /* JADX WARN: Code duplicated, block: B:331:0x0729  */
    /* JADX WARN: Code duplicated, block: B:333:0x0730  */
    /* JADX WARN: Code duplicated, block: B:334:0x075a  */
    /* JADX WARN: Code duplicated, block: B:335:0x075c  */
    /* JADX WARN: Code duplicated, block: B:337:0x0760  */
    /* JADX WARN: Code duplicated, block: B:339:0x076c  */
    /* JADX WARN: Code duplicated, block: B:341:0x0772  */
    /* JADX WARN: Code duplicated, block: B:342:0x077a  */
    /* JADX WARN: Code duplicated, block: B:344:0x0798  */
    /* JADX WARN: Code duplicated, block: B:345:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:346:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:348:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:351:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:356:0x0828  */
    /* JADX WARN: Code duplicated, block: B:358:0x0834  */
    /* JADX WARN: Code duplicated, block: B:389:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:391:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:396:0x08f5 A[DONT_INVERT, PHI: r0 r6
      0x08f5: PHI (r0v9 java.lang.String) = (r0v8 java.lang.String), (r0v8 java.lang.String), (r0v8 java.lang.String), (r0v15 java.lang.String) binds: [B:390:0x08e2, B:392:0x08ec, B:394:0x08f2, B:388:0x08b8] A[DONT_GENERATE, DONT_INLINE]
      0x08f5: PHI (r6v3 java.lang.reflect.Field[]) = 
      (r6v1 java.lang.reflect.Field[])
      (r6v1 java.lang.reflect.Field[])
      (r6v1 java.lang.reflect.Field[])
      (r6v5 java.lang.reflect.Field[])
     binds: [B:390:0x08e2, B:392:0x08ec, B:394:0x08f2, B:388:0x08b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:397:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:400:0x0902 A[PHI: r6
      0x0902: PHI (r6v2 java.lang.reflect.Field[]) = (r6v1 java.lang.reflect.Field[]), (r6v3 java.lang.reflect.Field[]) binds: [B:394:0x08f2, B:399:0x0900] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:401:0x090f  */
    /* JADX WARN: Code duplicated, block: B:420:0x080f A[EDGE_INSN: B:420:0x080f->B:354:0x080f BREAK  A[LOOP:4: B:256:0x0577->B:353:0x07ff], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v28 */
    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2) {
        Constructor<?> defaultConstructor;
        Constructor<?> constructor;
        ArrayList arrayList;
        Constructor<?> creatorConstructor;
        Method[] methodArr;
        Field[] fieldArr;
        JSONType jSONType;
        PropertyNamingStrategy propertyNamingStrategy2;
        String str;
        Class<?> cls2;
        int i;
        Method[] methodArr2;
        int length;
        int i2;
        int i3;
        PropertyNamingStrategy propertyNamingStrategy3;
        int i4;
        Method[] methods;
        int length2;
        int i5;
        Method method;
        String name;
        JSONField jSONField;
        String strTranslate;
        Field[] fieldArr2;
        Field field;
        JSONField jSONField2;
        Field[] fieldArr3;
        String str2;
        Method method2;
        int iOrdinal;
        int i6;
        int i7;
        String name2;
        Class<?> returnType;
        Class<?>[] parameterTypes;
        JSONField jSONField3;
        int i8;
        JSONField superMethodAnnotation;
        char cCharAt;
        String strDecapitalize;
        Field field2;
        boolean z3;
        int i9;
        int iM15of;
        JSONField jSONField4;
        int i10;
        PropertyNamingStrategy propertyNamingStrategy4;
        JSONField jSONField5;
        int iM14of;
        int iM15of2;
        int iM14of2;
        int i11;
        int i12;
        int i13;
        String str3;
        StringBuilder sb;
        String str4;
        String str5;
        int i14;
        String[] strArr;
        ?? r7;
        String[] strArrLookupParameterNames;
        String[] strArrLookupParameterNames2;
        Class<?>[] parameterTypes2;
        JSONField jSONField6;
        int iM15of3;
        int iM14of3;
        int i15;
        JSONField jSONField7;
        JSONField jSONField8;
        String str6;
        Field field3;
        int iOrdinal2;
        int iM15of4;
        int iM14of4;
        PropertyNamingStrategy propertyNamingStrategyNaming;
        JSONType jSONType2 = (JSONType) TypeUtils.getAnnotation(cls, JSONType.class);
        PropertyNamingStrategy propertyNamingStrategy5 = (jSONType2 == null || (propertyNamingStrategyNaming = jSONType2.naming()) == null || propertyNamingStrategyNaming == PropertyNamingStrategy.CamelCase) ? propertyNamingStrategy : propertyNamingStrategyNaming;
        Class<?> builderClass = getBuilderClass(cls, jSONType2);
        Field[] declaredFields = cls.getDeclaredFields();
        Method[] methods2 = cls.getMethods();
        boolean zIsKotlin = TypeUtils.isKotlin(cls);
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (!zIsKotlin || declaredConstructors.length == 1) {
            if (builderClass == null) {
                defaultConstructor = getDefaultConstructor(cls, declaredConstructors);
            } else {
                defaultConstructor = getDefaultConstructor(builderClass, builderClass.getDeclaredConstructors());
            }
            constructor = defaultConstructor;
        } else {
            constructor = null;
        }
        Method method3 = null;
        Method factoryMethod = null;
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                computeFields(cls, type, propertyNamingStrategy5, arrayList2, superclass.getDeclaredFields());
            }
            return new JavaBeanInfo(cls, builderClass, constructor, null, null, null, jSONType2, arrayList2);
        }
        boolean z4 = cls.isInterface() || Modifier.isAbstract(cls.getModifiers());
        if ((constructor == null && builderClass == null) || z4) {
            creatorConstructor = getCreatorConstructor(declaredConstructors);
            if (creatorConstructor != null && !z4) {
                TypeUtils.setAccessible(creatorConstructor);
                Class<?>[] parameterTypes3 = creatorConstructor.getParameterTypes();
                if (parameterTypes3.length > 0) {
                    Annotation[][] parameterAnnotations = creatorConstructor.getParameterAnnotations();
                    String[] strArrLookupParameterNames3 = null;
                    int i16 = 0;
                    while (i16 < parameterTypes3.length) {
                        Annotation[] annotationArr = parameterAnnotations[i16];
                        int length3 = annotationArr.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length3) {
                                jSONField8 = null;
                                break;
                            }
                            Annotation annotation = annotationArr[i17];
                            if (annotation instanceof JSONField) {
                                jSONField8 = (JSONField) annotation;
                                break;
                            }
                            i17++;
                        }
                        Class<?> cls3 = parameterTypes3[i16];
                        Type type2 = creatorConstructor.getGenericParameterTypes()[i16];
                        if (jSONField8 != null) {
                            Field field4 = TypeUtils.getField(cls, jSONField8.name(), declaredFields);
                            iOrdinal2 = jSONField8.ordinal();
                            iM15of4 = SerializerFeature.m15of(jSONField8.serialzeFeatures());
                            iM14of4 = Feature.m14of(jSONField8.parseFeatures());
                            String strName = jSONField8.name();
                            field3 = field4;
                            str6 = strName;
                        } else {
                            str6 = null;
                            field3 = null;
                            iOrdinal2 = 0;
                            iM15of4 = 0;
                            iM14of4 = 0;
                        }
                        if (str6 == null || str6.length() == 0) {
                            if (strArrLookupParameterNames3 == null) {
                                strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(creatorConstructor);
                            }
                            str6 = strArrLookupParameterNames3[i16];
                        }
                        String[] strArr2 = strArrLookupParameterNames3;
                        Field field5 = field3;
                        int i18 = iOrdinal2;
                        ArrayList arrayList3 = arrayList2;
                        add(arrayList3, new FieldInfo(str6, cls, cls3, type2, field5, i18, iM15of4, iM14of4));
                        i16++;
                        arrayList2 = arrayList3;
                        strArrLookupParameterNames3 = strArr2;
                        parameterTypes3 = parameterTypes3;
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = arrayList2;
                factoryMethod = getFactoryMethod(cls, methods2);
                if (factoryMethod != null) {
                    TypeUtils.setAccessible(factoryMethod);
                    Class<?>[] parameterTypes4 = factoryMethod.getParameterTypes();
                    if (parameterTypes4.length > 0) {
                        Annotation[][] parameterAnnotations2 = factoryMethod.getParameterAnnotations();
                        int i19 = 0;
                        while (i19 < parameterTypes4.length) {
                            Annotation[] annotationArr2 = parameterAnnotations2[i19];
                            int length4 = annotationArr2.length;
                            int i20 = 0;
                            while (true) {
                                if (i20 >= length4) {
                                    jSONField7 = null;
                                    break;
                                }
                                Annotation annotation2 = annotationArr2[i20];
                                if (annotation2 instanceof JSONField) {
                                    jSONField7 = (JSONField) annotation2;
                                    break;
                                }
                                i20++;
                            }
                            if (jSONField7 == null) {
                                throw new JSONException("illegal json creator");
                            }
                            add(arrayList, new FieldInfo(jSONField7.name(), cls, parameterTypes4[i19], factoryMethod.getGenericParameterTypes()[i19], TypeUtils.getField(cls, jSONField7.name(), declaredFields), jSONField7.ordinal(), SerializerFeature.m15of(jSONField7.serialzeFeatures()), Feature.m14of(jSONField7.parseFeatures())));
                            i19++;
                            parameterAnnotations2 = parameterAnnotations2;
                            parameterTypes4 = parameterTypes4;
                        }
                        return new JavaBeanInfo(cls, builderClass, null, null, factoryMethod, null, jSONType2, arrayList);
                    }
                } else if (!z4) {
                    String name3 = cls.getName();
                    if (zIsKotlin && declaredConstructors.length > 0) {
                        String[] koltinConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
                        Constructor<?> koltinConstructor = TypeUtils.getKoltinConstructor(declaredConstructors, koltinConstructorParameters);
                        TypeUtils.setAccessible(koltinConstructor);
                        creatorConstructor = koltinConstructor;
                        strArr = koltinConstructorParameters;
                    } else {
                        int length5 = declaredConstructors.length;
                        String[] strArr3 = null;
                        int i21 = 0;
                        while (true) {
                            if (i21 < length5) {
                                Constructor<?> constructor2 = declaredConstructors[i21];
                                Class<?>[] parameterTypes5 = constructor2.getParameterTypes();
                                if (name3.equals("org.springframework.security.web.authentication.WebAuthenticationDetails") && parameterTypes5.length == 2 && parameterTypes5[0] == String.class) {
                                    r7 = 1;
                                    if (parameterTypes5[1] == String.class) {
                                        constructor2.setAccessible(true);
                                        strArrLookupParameterNames = ASMUtils.lookupParameterNames(constructor2);
                                    }
                                    strArr = strArrLookupParameterNames;
                                    creatorConstructor = constructor2;
                                } else {
                                    r7 = 1;
                                }
                                if (name3.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken") && parameterTypes5.length == 3 && parameterTypes5[0] == Object.class && parameterTypes5[r7] == Object.class && parameterTypes5[2] == Collection.class) {
                                    constructor2.setAccessible(r7);
                                    strArrLookupParameterNames = new String[]{"principal", "credentials", "authorities"};
                                    strArr = strArrLookupParameterNames;
                                    creatorConstructor = constructor2;
                                } else {
                                    if (name3.equals("org.springframework.security.core.authority.SimpleGrantedAuthority") && parameterTypes5.length == r7) {
                                        i14 = 0;
                                        if (parameterTypes5[0] == String.class) {
                                            strArr = new String[]{"authority"};
                                            creatorConstructor = constructor2;
                                        }
                                    } else {
                                        i14 = 0;
                                    }
                                    if (((constructor2.getModifiers() & r7) != 0 ? r7 : i14) != 0 && (strArrLookupParameterNames2 = ASMUtils.lookupParameterNames(constructor2)) != null && strArrLookupParameterNames2.length != 0 && (creatorConstructor == null || strArr3 == null || strArrLookupParameterNames2.length > strArr3.length)) {
                                        strArr3 = strArrLookupParameterNames2;
                                        creatorConstructor = constructor2;
                                    }
                                    i21++;
                                    declaredConstructors = declaredConstructors;
                                }
                            } else {
                                i14 = 0;
                                strArr = strArr3;
                            }
                            if (strArr != null) {
                                parameterTypes2 = creatorConstructor.getParameterTypes();
                            } else {
                                parameterTypes2 = null;
                            }
                            if (strArr == null && parameterTypes2.length == strArr.length) {
                                Annotation[][] parameterAnnotations3 = creatorConstructor.getParameterAnnotations();
                                int i22 = i14;
                                while (i22 < parameterTypes2.length) {
                                    Annotation[] annotationArr3 = parameterAnnotations3[i22];
                                    String str7 = strArr[i22];
                                    int length6 = annotationArr3.length;
                                    int i23 = i14;
                                    while (true) {
                                        if (i23 >= length6) {
                                            jSONField6 = null;
                                            break;
                                        }
                                        Annotation annotation3 = annotationArr3[i23];
                                        Annotation[] annotationArr4 = annotationArr3;
                                        if (annotation3 instanceof JSONField) {
                                            jSONField6 = (JSONField) annotation3;
                                            break;
                                        }
                                        i23++;
                                        annotationArr3 = annotationArr4;
                                    }
                                    Class<?> cls4 = parameterTypes2[i22];
                                    Type type3 = creatorConstructor.getGenericParameterTypes()[i22];
                                    Field field6 = TypeUtils.getField(cls, str7, declaredFields);
                                    if (field6 != null && jSONField6 == null) {
                                        jSONField6 = (JSONField) field6.getAnnotation(JSONField.class);
                                    }
                                    if (jSONField6 == null) {
                                        if ("org.springframework.security.core.userdetails.User".equals(name3) && Configure.SharedPreferencesKeys.PASSWORD.equals(str7)) {
                                            iM14of3 = Feature.InitStringFieldAsEmpty.mask;
                                            i15 = i14;
                                            iM15of3 = i15;
                                        } else {
                                            i15 = i14;
                                            iM15of3 = i15;
                                            iM14of3 = iM15of3;
                                        }
                                    } else {
                                        String strName2 = jSONField6.name();
                                        if (strName2.length() != 0) {
                                            str7 = strName2;
                                        }
                                        int iOrdinal3 = jSONField6.ordinal();
                                        iM15of3 = SerializerFeature.m15of(jSONField6.serialzeFeatures());
                                        iM14of3 = Feature.m14of(jSONField6.parseFeatures());
                                        i15 = iOrdinal3;
                                    }
                                    add(arrayList, new FieldInfo(str7, cls, cls4, type3, field6, i15, iM15of3, iM14of3));
                                    i22++;
                                    name3 = name3;
                                    parameterTypes2 = parameterTypes2;
                                    strArr = strArr;
                                    i14 = 0;
                                }
                                if (!zIsKotlin && !cls.getName().equals("javax.servlet.http.Cookie")) {
                                    return new JavaBeanInfo(cls, builderClass, null, creatorConstructor, null, null, jSONType2, arrayList);
                                }
                            } else {
                                throw new JSONException("default constructor not found. " + cls);
                            }
                        }
                    }
                    i14 = 0;
                    if (strArr != null) {
                        parameterTypes2 = creatorConstructor.getParameterTypes();
                    } else {
                        parameterTypes2 = null;
                    }
                    if (strArr == null) {
                    }
                    throw new JSONException("default constructor not found. " + cls);
                }
            }
        } else {
            arrayList = arrayList2;
            creatorConstructor = null;
        }
        if (constructor != null) {
            TypeUtils.setAccessible(constructor);
        }
        String str8 = "set";
        if (builderClass != null) {
            JSONPOJOBuilder jSONPOJOBuilder = (JSONPOJOBuilder) builderClass.getAnnotation(JSONPOJOBuilder.class);
            String strWithPrefix = jSONPOJOBuilder != null ? jSONPOJOBuilder.withPrefix() : null;
            if (strWithPrefix == null || strWithPrefix.length() == 0) {
                strWithPrefix = "with";
            }
            String str9 = strWithPrefix;
            Method[] methods3 = builderClass.getMethods();
            int length7 = methods3.length;
            int i24 = 0;
            while (i24 < length7) {
                Method method4 = methods3[i24];
                if (!Modifier.isStatic(method4.getModifiers()) && method4.getReturnType().equals(builderClass)) {
                    JSONField superMethodAnnotation2 = (JSONField) method4.getAnnotation(JSONField.class);
                    if (superMethodAnnotation2 == null) {
                        superMethodAnnotation2 = TypeUtils.getSuperMethodAnnotation(cls, method4);
                    }
                    JSONField jSONField9 = superMethodAnnotation2;
                    if (jSONField9 == null) {
                        i11 = 0;
                        i12 = 0;
                        i13 = 0;
                    } else if (jSONField9.deserialize()) {
                        int iOrdinal4 = jSONField9.ordinal();
                        int iM15of5 = SerializerFeature.m15of(jSONField9.serialzeFeatures());
                        int iM14of5 = Feature.m14of(jSONField9.parseFeatures());
                        if (jSONField9.name().length() != 0) {
                            i24 = i24;
                            length7 = length7;
                            methods3 = methods3;
                            methods2 = methods2;
                            declaredFields = declaredFields;
                            jSONType2 = jSONType2;
                            builderClass = builderClass;
                            add(arrayList, new FieldInfo(jSONField9.name(), method4, null, cls, type, iOrdinal4, iM15of5, iM14of5, jSONField9, null, null));
                            str4 = str9;
                            str5 = str8;
                        } else {
                            i11 = iOrdinal4;
                            i12 = iM15of5;
                            i13 = iM14of5;
                        }
                    } else {
                        i24 = i24;
                        length7 = length7;
                        methods3 = methods3;
                        str4 = str9;
                        methods2 = methods2;
                        declaredFields = declaredFields;
                        jSONType2 = jSONType2;
                        str5 = str8;
                        builderClass = builderClass;
                    }
                    String name4 = method4.getName();
                    String str10 = str8;
                    if (name4.startsWith(str10) && name4.length() > 3) {
                        sb = new StringBuilder(name4.substring(3));
                        str3 = str9;
                    } else {
                        str3 = str9;
                        if (name4.startsWith(str3) && name4.length() > str3.length()) {
                            sb = new StringBuilder(name4.substring(str3.length()));
                        } else {
                            str4 = str3;
                            str5 = str10;
                        }
                    }
                    char cCharAt2 = sb.charAt(0);
                    if (Character.isUpperCase(cCharAt2)) {
                        sb.setCharAt(0, Character.toLowerCase(cCharAt2));
                        str4 = str3;
                        str5 = str10;
                        add(arrayList, new FieldInfo(sb.toString(), method4, null, cls, type, i11, i12, i13, jSONField9, null, null));
                    } else {
                        str4 = str3;
                        str5 = str10;
                    }
                } else {
                    i24 = i24;
                    length7 = length7;
                    methods3 = methods3;
                    str4 = str9;
                    methods2 = methods2;
                    declaredFields = declaredFields;
                    jSONType2 = jSONType2;
                    str5 = str8;
                    builderClass = builderClass;
                }
                i24++;
                builderClass = builderClass;
                str8 = str5;
                str9 = str4;
                propertyNamingStrategy5 = propertyNamingStrategy5;
                length7 = length7;
                methods3 = methods3;
                methods2 = methods2;
                declaredFields = declaredFields;
                jSONType2 = jSONType2;
            }
            methodArr = methods2;
            fieldArr = declaredFields;
            jSONType = jSONType2;
            propertyNamingStrategy2 = propertyNamingStrategy5;
            str = str8;
            cls2 = builderClass;
            if (cls2 != null) {
                JSONPOJOBuilder jSONPOJOBuilder2 = (JSONPOJOBuilder) cls2.getAnnotation(JSONPOJOBuilder.class);
                String strBuildMethod = jSONPOJOBuilder2 != null ? jSONPOJOBuilder2.buildMethod() : null;
                if (strBuildMethod == null || strBuildMethod.length() == 0) {
                    strBuildMethod = "build";
                }
                i = 0;
                try {
                    method3 = cls2.getMethod(strBuildMethod, new Class[0]);
                } catch (NoSuchMethodException | SecurityException unused) {
                }
                if (method3 == null) {
                    try {
                        method3 = cls2.getMethod("create", new Class[0]);
                    } catch (NoSuchMethodException | SecurityException unused2) {
                    }
                }
                if (method3 == null) {
                    throw new JSONException("buildMethod not found.");
                }
                TypeUtils.setAccessible(method3);
            }
            methodArr2 = methodArr;
            length = methodArr2.length;
            i2 = i;
            while (true) {
                i3 = 4;
                if (i2 < length) {
                    break;
                }
                method2 = methodArr2[i2];
                iOrdinal = 0;
                i6 = 0;
                i7 = 0;
                name2 = method2.getName();
                if (Modifier.isStatic(method2.getModifiers())) {
                    i2 = i2;
                    length = length;
                    methodArr2 = methodArr2;
                    i9 = i;
                    cls2 = cls2;
                    str = str;
                    propertyNamingStrategy4 = propertyNamingStrategy2;
                } else {
                    returnType = method2.getReturnType();
                    if ((!returnType.equals(Void.TYPE) || returnType.equals(method2.getDeclaringClass())) && method2.getDeclaringClass() != Object.class) {
                        parameterTypes = method2.getParameterTypes();
                        if (parameterTypes.length != 0) {
                            if (parameterTypes.length > 2) {
                                i9 = i;
                            } else {
                                jSONField3 = (JSONField) method2.getAnnotation(JSONField.class);
                                if (jSONField3 == null && parameterTypes.length == 2 && parameterTypes[i] == String.class && parameterTypes[1] == Object.class) {
                                    add(arrayList, new FieldInfo("", method2, null, cls, type, 0, 0, 0, jSONField3, null, null));
                                    i9 = i;
                                } else {
                                    i2 = i2;
                                    length = length;
                                    methodArr2 = methodArr2;
                                    cls2 = cls2;
                                    i8 = i;
                                    if (parameterTypes.length == 1) {
                                        if (jSONField3 == null) {
                                            superMethodAnnotation = TypeUtils.getSuperMethodAnnotation(cls, method2);
                                        } else {
                                            superMethodAnnotation = jSONField3;
                                        }
                                        if (superMethodAnnotation != null && name2.length() < 4) {
                                            i9 = i8;
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                        } else if (superMethodAnnotation != null) {
                                            if (superMethodAnnotation.deserialize()) {
                                                iOrdinal = superMethodAnnotation.ordinal();
                                                iM15of2 = SerializerFeature.m15of(superMethodAnnotation.serialzeFeatures());
                                                iM14of2 = Feature.m14of(superMethodAnnotation.parseFeatures());
                                                if (superMethodAnnotation.name().length() != 0) {
                                                    add(arrayList, new FieldInfo(superMethodAnnotation.name(), method2, null, cls, type, iOrdinal, iM15of2, iM14of2, superMethodAnnotation, null, null));
                                                } else {
                                                    i6 = iM15of2;
                                                    i7 = iM14of2;
                                                    if (superMethodAnnotation == null) {
                                                        cCharAt = name2.charAt(3);
                                                        if (!Character.isUpperCase(cCharAt)) {
                                                            if (TypeUtils.compatibleWithJavaBean) {
                                                                strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                            } else {
                                                                strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                            }
                                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                        } else {
                                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                        }
                                                        field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                        if (field2 == null) {
                                                            i9 = 0;
                                                            if (parameterTypes[0] == Boolean.TYPE) {
                                                                z3 = true;
                                                                field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                            } else {
                                                                z3 = true;
                                                            }
                                                        } else {
                                                            z3 = true;
                                                            i9 = 0;
                                                        }
                                                        if (field2 != null) {
                                                            jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                            if (jSONField5 != null) {
                                                                if (jSONField5.deserialize()) {
                                                                    iOrdinal = jSONField5.ordinal();
                                                                    iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                                    iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                                    if (jSONField5.name().length() != 0) {
                                                                        i9 = i9;
                                                                        add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                        fieldArr = fieldArr;
                                                                    } else {
                                                                        i10 = iM14of;
                                                                    }
                                                                } else {
                                                                    i9 = i9;
                                                                    fieldArr = fieldArr;
                                                                }
                                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            } else {
                                                                iM15of = i6;
                                                                i10 = i7;
                                                            }
                                                            jSONField4 = jSONField5;
                                                        } else {
                                                            i9 = i9;
                                                            str = str;
                                                            fieldArr = fieldArr;
                                                            iM15of = i6;
                                                            jSONField4 = null;
                                                            i10 = i7;
                                                        }
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        if (propertyNamingStrategy2 != null) {
                                                            strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                        }
                                                        fieldArr = fieldArr;
                                                        add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                                    } else {
                                                        cCharAt = name2.charAt(3);
                                                        if (!Character.isUpperCase(cCharAt)) {
                                                            if (TypeUtils.compatibleWithJavaBean) {
                                                                strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                            } else {
                                                                strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                            }
                                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                        } else {
                                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                        }
                                                        field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                        if (field2 == null) {
                                                            i9 = 0;
                                                            if (parameterTypes[0] == Boolean.TYPE) {
                                                                z3 = true;
                                                                field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                            } else {
                                                                z3 = true;
                                                            }
                                                        } else {
                                                            z3 = true;
                                                            i9 = 0;
                                                        }
                                                        if (field2 != null) {
                                                            jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                            if (jSONField5 != null) {
                                                                if (jSONField5.deserialize()) {
                                                                    i9 = i9;
                                                                    fieldArr = fieldArr;
                                                                } else {
                                                                    iOrdinal = jSONField5.ordinal();
                                                                    iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                                    iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                                    if (jSONField5.name().length() != 0) {
                                                                        i9 = i9;
                                                                        add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                        fieldArr = fieldArr;
                                                                    } else {
                                                                        i10 = iM14of;
                                                                    }
                                                                }
                                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            } else {
                                                                iM15of = i6;
                                                                i10 = i7;
                                                            }
                                                            jSONField4 = jSONField5;
                                                        } else {
                                                            i9 = i9;
                                                            str = str;
                                                            fieldArr = fieldArr;
                                                            iM15of = i6;
                                                            jSONField4 = null;
                                                            i10 = i7;
                                                        }
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        if (propertyNamingStrategy2 != null) {
                                                            strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                        }
                                                        fieldArr = fieldArr;
                                                        add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                                    }
                                                }
                                                str = str;
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                i9 = 0;
                                            } else {
                                                i9 = i8;
                                            }
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                        } else if (superMethodAnnotation == null || name2.startsWith(str)) {
                                            cCharAt = name2.charAt(3);
                                            if (!Character.isUpperCase(cCharAt) || cCharAt > 512) {
                                                if (TypeUtils.compatibleWithJavaBean) {
                                                    strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                } else {
                                                    strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                }
                                            } else {
                                                if (cCharAt == '_') {
                                                    strDecapitalize = name2.substring(4);
                                                } else if (cCharAt == 'f') {
                                                    strDecapitalize = name2.substring(3);
                                                } else if (name2.length() < 5 || !Character.isUpperCase(name2.charAt(4))) {
                                                    str = str;
                                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                                    i9 = 0;
                                                } else {
                                                    strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                }
                                                field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                if (field2 == null) {
                                                    i9 = 0;
                                                    if (parameterTypes[0] == Boolean.TYPE) {
                                                        z3 = true;
                                                        field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                    } else {
                                                        z3 = true;
                                                    }
                                                } else {
                                                    z3 = true;
                                                    i9 = 0;
                                                }
                                                if (field2 != null) {
                                                    jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                    if (jSONField5 != null) {
                                                        if (jSONField5.deserialize()) {
                                                            i9 = i9;
                                                            fieldArr = fieldArr;
                                                        } else {
                                                            iOrdinal = jSONField5.ordinal();
                                                            iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                            iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                            if (jSONField5.name().length() != 0) {
                                                                i9 = i9;
                                                                add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                fieldArr = fieldArr;
                                                            } else {
                                                                i10 = iM14of;
                                                            }
                                                        }
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                    } else {
                                                        iM15of = i6;
                                                        i10 = i7;
                                                    }
                                                    jSONField4 = jSONField5;
                                                } else {
                                                    i9 = i9;
                                                    str = str;
                                                    fieldArr = fieldArr;
                                                    iM15of = i6;
                                                    jSONField4 = null;
                                                    i10 = i7;
                                                }
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                if (propertyNamingStrategy2 != null) {
                                                    strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                }
                                                fieldArr = fieldArr;
                                                add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                            }
                                            field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                            if (field2 == null) {
                                                i9 = 0;
                                                if (parameterTypes[0] == Boolean.TYPE) {
                                                    z3 = true;
                                                    field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                } else {
                                                    z3 = true;
                                                }
                                            } else {
                                                z3 = true;
                                                i9 = 0;
                                            }
                                            if (field2 != null) {
                                                jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                if (jSONField5 != null) {
                                                    if (jSONField5.deserialize()) {
                                                        i9 = i9;
                                                        fieldArr = fieldArr;
                                                    } else {
                                                        iOrdinal = jSONField5.ordinal();
                                                        iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                        iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                        if (jSONField5.name().length() != 0) {
                                                            i9 = i9;
                                                            add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                            fieldArr = fieldArr;
                                                        } else {
                                                            i10 = iM14of;
                                                        }
                                                    }
                                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                                } else {
                                                    iM15of = i6;
                                                    i10 = i7;
                                                }
                                                jSONField4 = jSONField5;
                                            } else {
                                                i9 = i9;
                                                str = str;
                                                fieldArr = fieldArr;
                                                iM15of = i6;
                                                jSONField4 = null;
                                                i10 = i7;
                                            }
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                            if (propertyNamingStrategy2 != null) {
                                                strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                            }
                                            fieldArr = fieldArr;
                                            add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                        } else {
                                            str = str;
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                            i9 = 0;
                                        }
                                    } else {
                                        i9 = i8;
                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                    }
                                }
                            }
                            str = str;
                            propertyNamingStrategy4 = propertyNamingStrategy2;
                        } else {
                            i2 = i2;
                            length = length;
                            methodArr2 = methodArr2;
                            i9 = i;
                            cls2 = cls2;
                            str = str;
                            propertyNamingStrategy4 = propertyNamingStrategy2;
                        }
                    } else {
                        i2 = i2;
                        length = length;
                        methodArr2 = methodArr2;
                        i9 = i;
                        cls2 = cls2;
                        str = str;
                        propertyNamingStrategy4 = propertyNamingStrategy2;
                    }
                }
                i2++;
                propertyNamingStrategy2 = propertyNamingStrategy4;
                i = i9;
                length = length;
                methodArr2 = methodArr2;
                str = str;
                cls2 = cls2;
            }
            int i25 = i;
            Class<?> cls5 = cls2;
            propertyNamingStrategy3 = propertyNamingStrategy2;
            i4 = 3;
            computeFields(cls, type, propertyNamingStrategy3, arrayList, cls.getFields());
            methods = cls.getMethods();
            length2 = methods.length;
            i5 = i25;
            while (i5 < length2) {
                method = methods[i5];
                name = method.getName();
                if (name.length() < i3 && !Modifier.isStatic(method.getModifiers()) && cls5 == null && name.startsWith(NetConfig.MODULE_FILE_MODE_KEY) && Character.isUpperCase(name.charAt(i4)) && method.getParameterTypes().length == 0 && ((Collection.class.isAssignableFrom(method.getReturnType()) || Map.class.isAssignableFrom(method.getReturnType()) || AtomicBoolean.class == method.getReturnType() || AtomicInteger.class == method.getReturnType() || AtomicLong.class == method.getReturnType()) && ((jSONField = (JSONField) method.getAnnotation(JSONField.class)) == null || !jSONField.deserialize()))) {
                    if (jSONField == null && jSONField.name().length() > 0) {
                        strTranslate = jSONField.name();
                        fieldArr2 = fieldArr;
                    } else {
                        strTranslate = Character.toLowerCase(name.charAt(i4)) + name.substring(i3);
                        fieldArr2 = fieldArr;
                        field = TypeUtils.getField(cls, strTranslate, fieldArr2);
                        if (field == null && (jSONField2 = (JSONField) field.getAnnotation(JSONField.class)) != null && !jSONField2.deserialize()) {
                            fieldArr3 = fieldArr2;
                        }
                    }
                    if (propertyNamingStrategy3 != null) {
                        strTranslate = propertyNamingStrategy3.translate(strTranslate);
                    }
                    str2 = strTranslate;
                    if (getField(arrayList, str2) != null) {
                        fieldArr3 = fieldArr2;
                    } else {
                        fieldArr3 = fieldArr2;
                        add(arrayList, new FieldInfo(str2, method, null, cls, type, 0, 0, 0, jSONField, null, null));
                    }
                } else {
                    fieldArr3 = fieldArr;
                }
                i5++;
                methods = methods;
                i3 = i3;
                length2 = length2;
                i4 = i4;
                fieldArr = fieldArr3;
            }
            return new JavaBeanInfo(cls, cls5, constructor, creatorConstructor, factoryMethod, method3, jSONType, arrayList);
        }
        methodArr = methods2;
        fieldArr = declaredFields;
        jSONType = jSONType2;
        propertyNamingStrategy2 = propertyNamingStrategy5;
        str = "set";
        cls2 = builderClass;
        i = 0;
        methodArr2 = methodArr;
        length = methodArr2.length;
        i2 = i;
        while (true) {
            i3 = 4;
            if (i2 < length) {
                break;
                break;
            }
            method2 = methodArr2[i2];
            iOrdinal = 0;
            i6 = 0;
            i7 = 0;
            name2 = method2.getName();
            if (Modifier.isStatic(method2.getModifiers())) {
                i2 = i2;
                length = length;
                methodArr2 = methodArr2;
                i9 = i;
                cls2 = cls2;
                str = str;
                propertyNamingStrategy4 = propertyNamingStrategy2;
            } else {
                returnType = method2.getReturnType();
                if (returnType.equals(Void.TYPE)) {
                    parameterTypes = method2.getParameterTypes();
                    if (parameterTypes.length != 0) {
                        if (parameterTypes.length > 2) {
                            i9 = i;
                        } else {
                            jSONField3 = (JSONField) method2.getAnnotation(JSONField.class);
                            if (jSONField3 == null) {
                            }
                            i2 = i2;
                            length = length;
                            methodArr2 = methodArr2;
                            cls2 = cls2;
                            i8 = i;
                            if (parameterTypes.length == 1) {
                                if (jSONField3 == null) {
                                    superMethodAnnotation = TypeUtils.getSuperMethodAnnotation(cls, method2);
                                } else {
                                    superMethodAnnotation = jSONField3;
                                }
                                if (superMethodAnnotation != null) {
                                    if (superMethodAnnotation != null) {
                                        if (superMethodAnnotation.deserialize()) {
                                            i9 = i8;
                                        } else {
                                            iOrdinal = superMethodAnnotation.ordinal();
                                            iM15of2 = SerializerFeature.m15of(superMethodAnnotation.serialzeFeatures());
                                            iM14of2 = Feature.m14of(superMethodAnnotation.parseFeatures());
                                            if (superMethodAnnotation.name().length() != 0) {
                                                add(arrayList, new FieldInfo(superMethodAnnotation.name(), method2, null, cls, type, iOrdinal, iM15of2, iM14of2, superMethodAnnotation, null, null));
                                            } else {
                                                i6 = iM15of2;
                                                i7 = iM14of2;
                                                if (superMethodAnnotation == null) {
                                                    cCharAt = name2.charAt(3);
                                                    if (!Character.isUpperCase(cCharAt)) {
                                                        if (TypeUtils.compatibleWithJavaBean) {
                                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                        } else {
                                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                        }
                                                    } else if (TypeUtils.compatibleWithJavaBean) {
                                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                    } else {
                                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                    }
                                                    field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                    if (field2 == null) {
                                                        i9 = 0;
                                                        if (parameterTypes[0] == Boolean.TYPE) {
                                                            z3 = true;
                                                            field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                        } else {
                                                            z3 = true;
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        i9 = 0;
                                                    }
                                                    if (field2 != null) {
                                                        jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                        if (jSONField5 != null) {
                                                            if (jSONField5.deserialize()) {
                                                                i9 = i9;
                                                                fieldArr = fieldArr;
                                                            } else {
                                                                iOrdinal = jSONField5.ordinal();
                                                                iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                                iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                                if (jSONField5.name().length() != 0) {
                                                                    i9 = i9;
                                                                    add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                    fieldArr = fieldArr;
                                                                } else {
                                                                    i10 = iM14of;
                                                                }
                                                            }
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        } else {
                                                            iM15of = i6;
                                                            i10 = i7;
                                                        }
                                                        jSONField4 = jSONField5;
                                                    } else {
                                                        i9 = i9;
                                                        str = str;
                                                        fieldArr = fieldArr;
                                                        iM15of = i6;
                                                        jSONField4 = null;
                                                        i10 = i7;
                                                    }
                                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                                    if (propertyNamingStrategy2 != null) {
                                                        strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                    }
                                                    fieldArr = fieldArr;
                                                    add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                                } else {
                                                    cCharAt = name2.charAt(3);
                                                    if (!Character.isUpperCase(cCharAt)) {
                                                        if (TypeUtils.compatibleWithJavaBean) {
                                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                        } else {
                                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                        }
                                                    } else if (TypeUtils.compatibleWithJavaBean) {
                                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                    } else {
                                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                    }
                                                    field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                    if (field2 == null) {
                                                        i9 = 0;
                                                        if (parameterTypes[0] == Boolean.TYPE) {
                                                            z3 = true;
                                                            field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                        } else {
                                                            z3 = true;
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        i9 = 0;
                                                    }
                                                    if (field2 != null) {
                                                        jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                        if (jSONField5 != null) {
                                                            if (jSONField5.deserialize()) {
                                                                i9 = i9;
                                                                fieldArr = fieldArr;
                                                            } else {
                                                                iOrdinal = jSONField5.ordinal();
                                                                iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                                iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                                if (jSONField5.name().length() != 0) {
                                                                    i9 = i9;
                                                                    add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                    fieldArr = fieldArr;
                                                                } else {
                                                                    i10 = iM14of;
                                                                }
                                                            }
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        } else {
                                                            iM15of = i6;
                                                            i10 = i7;
                                                        }
                                                        jSONField4 = jSONField5;
                                                    } else {
                                                        i9 = i9;
                                                        str = str;
                                                        fieldArr = fieldArr;
                                                        iM15of = i6;
                                                        jSONField4 = null;
                                                        i10 = i7;
                                                    }
                                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                                    if (propertyNamingStrategy2 != null) {
                                                        strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                    }
                                                    fieldArr = fieldArr;
                                                    add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                                }
                                            }
                                            str = str;
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                            i9 = 0;
                                        }
                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                    } else if (superMethodAnnotation == null) {
                                        cCharAt = name2.charAt(3);
                                        if (!Character.isUpperCase(cCharAt)) {
                                            if (TypeUtils.compatibleWithJavaBean) {
                                                strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                            } else {
                                                strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                            }
                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                        } else {
                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                        }
                                        field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                        if (field2 == null) {
                                            i9 = 0;
                                            if (parameterTypes[0] == Boolean.TYPE) {
                                                z3 = true;
                                                field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                            } else {
                                                z3 = true;
                                            }
                                        } else {
                                            z3 = true;
                                            i9 = 0;
                                        }
                                        if (field2 != null) {
                                            jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                            if (jSONField5 != null) {
                                                if (jSONField5.deserialize()) {
                                                    i9 = i9;
                                                    fieldArr = fieldArr;
                                                } else {
                                                    iOrdinal = jSONField5.ordinal();
                                                    iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                    iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                    if (jSONField5.name().length() != 0) {
                                                        i9 = i9;
                                                        add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                        fieldArr = fieldArr;
                                                    } else {
                                                        i10 = iM14of;
                                                    }
                                                }
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                            } else {
                                                iM15of = i6;
                                                i10 = i7;
                                            }
                                            jSONField4 = jSONField5;
                                        } else {
                                            i9 = i9;
                                            str = str;
                                            fieldArr = fieldArr;
                                            iM15of = i6;
                                            jSONField4 = null;
                                            i10 = i7;
                                        }
                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                        if (propertyNamingStrategy2 != null) {
                                            strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                        }
                                        fieldArr = fieldArr;
                                        add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                    } else {
                                        cCharAt = name2.charAt(3);
                                        if (!Character.isUpperCase(cCharAt)) {
                                            if (TypeUtils.compatibleWithJavaBean) {
                                                strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                            } else {
                                                strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                            }
                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                        } else {
                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                        }
                                        field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                        if (field2 == null) {
                                            i9 = 0;
                                            if (parameterTypes[0] == Boolean.TYPE) {
                                                z3 = true;
                                                field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                            } else {
                                                z3 = true;
                                            }
                                        } else {
                                            z3 = true;
                                            i9 = 0;
                                        }
                                        if (field2 != null) {
                                            jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                            if (jSONField5 != null) {
                                                if (jSONField5.deserialize()) {
                                                    i9 = i9;
                                                    fieldArr = fieldArr;
                                                } else {
                                                    iOrdinal = jSONField5.ordinal();
                                                    iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                    iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                    if (jSONField5.name().length() != 0) {
                                                        i9 = i9;
                                                        add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                        fieldArr = fieldArr;
                                                    } else {
                                                        i10 = iM14of;
                                                    }
                                                }
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                            } else {
                                                iM15of = i6;
                                                i10 = i7;
                                            }
                                            jSONField4 = jSONField5;
                                        } else {
                                            i9 = i9;
                                            str = str;
                                            fieldArr = fieldArr;
                                            iM15of = i6;
                                            jSONField4 = null;
                                            i10 = i7;
                                        }
                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                        if (propertyNamingStrategy2 != null) {
                                            strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                        }
                                        fieldArr = fieldArr;
                                        add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                    }
                                } else if (superMethodAnnotation != null) {
                                    if (superMethodAnnotation.deserialize()) {
                                        i9 = i8;
                                    } else {
                                        iOrdinal = superMethodAnnotation.ordinal();
                                        iM15of2 = SerializerFeature.m15of(superMethodAnnotation.serialzeFeatures());
                                        iM14of2 = Feature.m14of(superMethodAnnotation.parseFeatures());
                                        if (superMethodAnnotation.name().length() != 0) {
                                            add(arrayList, new FieldInfo(superMethodAnnotation.name(), method2, null, cls, type, iOrdinal, iM15of2, iM14of2, superMethodAnnotation, null, null));
                                        } else {
                                            i6 = iM15of2;
                                            i7 = iM14of2;
                                            if (superMethodAnnotation == null) {
                                                cCharAt = name2.charAt(3);
                                                if (!Character.isUpperCase(cCharAt)) {
                                                    if (TypeUtils.compatibleWithJavaBean) {
                                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                    } else {
                                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                    }
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                } else {
                                                    strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                }
                                                field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                if (field2 == null) {
                                                    i9 = 0;
                                                    if (parameterTypes[0] == Boolean.TYPE) {
                                                        z3 = true;
                                                        field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                    } else {
                                                        z3 = true;
                                                    }
                                                } else {
                                                    z3 = true;
                                                    i9 = 0;
                                                }
                                                if (field2 != null) {
                                                    jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                    if (jSONField5 != null) {
                                                        if (jSONField5.deserialize()) {
                                                            i9 = i9;
                                                            fieldArr = fieldArr;
                                                        } else {
                                                            iOrdinal = jSONField5.ordinal();
                                                            iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                            iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                            if (jSONField5.name().length() != 0) {
                                                                i9 = i9;
                                                                add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                fieldArr = fieldArr;
                                                            } else {
                                                                i10 = iM14of;
                                                            }
                                                        }
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                    } else {
                                                        iM15of = i6;
                                                        i10 = i7;
                                                    }
                                                    jSONField4 = jSONField5;
                                                } else {
                                                    i9 = i9;
                                                    str = str;
                                                    fieldArr = fieldArr;
                                                    iM15of = i6;
                                                    jSONField4 = null;
                                                    i10 = i7;
                                                }
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                if (propertyNamingStrategy2 != null) {
                                                    strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                }
                                                fieldArr = fieldArr;
                                                add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                            } else {
                                                cCharAt = name2.charAt(3);
                                                if (!Character.isUpperCase(cCharAt)) {
                                                    if (TypeUtils.compatibleWithJavaBean) {
                                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                    } else {
                                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                    }
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                } else {
                                                    strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                }
                                                field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                if (field2 == null) {
                                                    i9 = 0;
                                                    if (parameterTypes[0] == Boolean.TYPE) {
                                                        z3 = true;
                                                        field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                    } else {
                                                        z3 = true;
                                                    }
                                                } else {
                                                    z3 = true;
                                                    i9 = 0;
                                                }
                                                if (field2 != null) {
                                                    jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                    if (jSONField5 != null) {
                                                        if (jSONField5.deserialize()) {
                                                            i9 = i9;
                                                            fieldArr = fieldArr;
                                                        } else {
                                                            iOrdinal = jSONField5.ordinal();
                                                            iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                            iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                            if (jSONField5.name().length() != 0) {
                                                                i9 = i9;
                                                                add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                fieldArr = fieldArr;
                                                            } else {
                                                                i10 = iM14of;
                                                            }
                                                        }
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                    } else {
                                                        iM15of = i6;
                                                        i10 = i7;
                                                    }
                                                    jSONField4 = jSONField5;
                                                } else {
                                                    i9 = i9;
                                                    str = str;
                                                    fieldArr = fieldArr;
                                                    iM15of = i6;
                                                    jSONField4 = null;
                                                    i10 = i7;
                                                }
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                if (propertyNamingStrategy2 != null) {
                                                    strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                }
                                                fieldArr = fieldArr;
                                                add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                            }
                                        }
                                        str = str;
                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                        i9 = 0;
                                    }
                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                } else if (superMethodAnnotation == null) {
                                    cCharAt = name2.charAt(3);
                                    if (!Character.isUpperCase(cCharAt)) {
                                        if (TypeUtils.compatibleWithJavaBean) {
                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                        } else {
                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                        }
                                    } else if (TypeUtils.compatibleWithJavaBean) {
                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                    } else {
                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                    }
                                    field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                    if (field2 == null) {
                                        i9 = 0;
                                        if (parameterTypes[0] == Boolean.TYPE) {
                                            z3 = true;
                                            field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                        } else {
                                            z3 = true;
                                        }
                                    } else {
                                        z3 = true;
                                        i9 = 0;
                                    }
                                    if (field2 != null) {
                                        jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                        if (jSONField5 != null) {
                                            if (jSONField5.deserialize()) {
                                                i9 = i9;
                                                fieldArr = fieldArr;
                                            } else {
                                                iOrdinal = jSONField5.ordinal();
                                                iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                if (jSONField5.name().length() != 0) {
                                                    i9 = i9;
                                                    add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                    fieldArr = fieldArr;
                                                } else {
                                                    i10 = iM14of;
                                                }
                                            }
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                        } else {
                                            iM15of = i6;
                                            i10 = i7;
                                        }
                                        jSONField4 = jSONField5;
                                    } else {
                                        i9 = i9;
                                        str = str;
                                        fieldArr = fieldArr;
                                        iM15of = i6;
                                        jSONField4 = null;
                                        i10 = i7;
                                    }
                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                    if (propertyNamingStrategy2 != null) {
                                        strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                    }
                                    fieldArr = fieldArr;
                                    add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                } else {
                                    cCharAt = name2.charAt(3);
                                    if (!Character.isUpperCase(cCharAt)) {
                                        if (TypeUtils.compatibleWithJavaBean) {
                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                        } else {
                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                        }
                                    } else if (TypeUtils.compatibleWithJavaBean) {
                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                    } else {
                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                    }
                                    field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                    if (field2 == null) {
                                        i9 = 0;
                                        if (parameterTypes[0] == Boolean.TYPE) {
                                            z3 = true;
                                            field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                        } else {
                                            z3 = true;
                                        }
                                    } else {
                                        z3 = true;
                                        i9 = 0;
                                    }
                                    if (field2 != null) {
                                        jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                        if (jSONField5 != null) {
                                            if (jSONField5.deserialize()) {
                                                i9 = i9;
                                                fieldArr = fieldArr;
                                            } else {
                                                iOrdinal = jSONField5.ordinal();
                                                iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                if (jSONField5.name().length() != 0) {
                                                    i9 = i9;
                                                    add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                    fieldArr = fieldArr;
                                                } else {
                                                    i10 = iM14of;
                                                }
                                            }
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                        } else {
                                            iM15of = i6;
                                            i10 = i7;
                                        }
                                        jSONField4 = jSONField5;
                                    } else {
                                        i9 = i9;
                                        str = str;
                                        fieldArr = fieldArr;
                                        iM15of = i6;
                                        jSONField4 = null;
                                        i10 = i7;
                                    }
                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                    if (propertyNamingStrategy2 != null) {
                                        strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                    }
                                    fieldArr = fieldArr;
                                    add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                }
                            } else {
                                i9 = i8;
                                propertyNamingStrategy4 = propertyNamingStrategy2;
                            }
                        }
                        str = str;
                        propertyNamingStrategy4 = propertyNamingStrategy2;
                    } else {
                        i2 = i2;
                        length = length;
                        methodArr2 = methodArr2;
                        i9 = i;
                        cls2 = cls2;
                        str = str;
                        propertyNamingStrategy4 = propertyNamingStrategy2;
                    }
                } else {
                    parameterTypes = method2.getParameterTypes();
                    if (parameterTypes.length != 0) {
                        if (parameterTypes.length > 2) {
                            i9 = i;
                        } else {
                            jSONField3 = (JSONField) method2.getAnnotation(JSONField.class);
                            if (jSONField3 == null) {
                            }
                            i2 = i2;
                            length = length;
                            methodArr2 = methodArr2;
                            cls2 = cls2;
                            i8 = i;
                            if (parameterTypes.length == 1) {
                                if (jSONField3 == null) {
                                    superMethodAnnotation = TypeUtils.getSuperMethodAnnotation(cls, method2);
                                } else {
                                    superMethodAnnotation = jSONField3;
                                }
                                if (superMethodAnnotation != null) {
                                    if (superMethodAnnotation != null) {
                                        if (superMethodAnnotation.deserialize()) {
                                            i9 = i8;
                                        } else {
                                            iOrdinal = superMethodAnnotation.ordinal();
                                            iM15of2 = SerializerFeature.m15of(superMethodAnnotation.serialzeFeatures());
                                            iM14of2 = Feature.m14of(superMethodAnnotation.parseFeatures());
                                            if (superMethodAnnotation.name().length() != 0) {
                                                add(arrayList, new FieldInfo(superMethodAnnotation.name(), method2, null, cls, type, iOrdinal, iM15of2, iM14of2, superMethodAnnotation, null, null));
                                            } else {
                                                i6 = iM15of2;
                                                i7 = iM14of2;
                                                if (superMethodAnnotation == null) {
                                                    cCharAt = name2.charAt(3);
                                                    if (!Character.isUpperCase(cCharAt)) {
                                                        if (TypeUtils.compatibleWithJavaBean) {
                                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                        } else {
                                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                        }
                                                    } else if (TypeUtils.compatibleWithJavaBean) {
                                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                    } else {
                                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                    }
                                                    field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                    if (field2 == null) {
                                                        i9 = 0;
                                                        if (parameterTypes[0] == Boolean.TYPE) {
                                                            z3 = true;
                                                            field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                        } else {
                                                            z3 = true;
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        i9 = 0;
                                                    }
                                                    if (field2 != null) {
                                                        jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                        if (jSONField5 != null) {
                                                            if (jSONField5.deserialize()) {
                                                                i9 = i9;
                                                                fieldArr = fieldArr;
                                                            } else {
                                                                iOrdinal = jSONField5.ordinal();
                                                                iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                                iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                                if (jSONField5.name().length() != 0) {
                                                                    i9 = i9;
                                                                    add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                    fieldArr = fieldArr;
                                                                } else {
                                                                    i10 = iM14of;
                                                                }
                                                            }
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        } else {
                                                            iM15of = i6;
                                                            i10 = i7;
                                                        }
                                                        jSONField4 = jSONField5;
                                                    } else {
                                                        i9 = i9;
                                                        str = str;
                                                        fieldArr = fieldArr;
                                                        iM15of = i6;
                                                        jSONField4 = null;
                                                        i10 = i7;
                                                    }
                                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                                    if (propertyNamingStrategy2 != null) {
                                                        strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                    }
                                                    fieldArr = fieldArr;
                                                    add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                                } else {
                                                    cCharAt = name2.charAt(3);
                                                    if (!Character.isUpperCase(cCharAt)) {
                                                        if (TypeUtils.compatibleWithJavaBean) {
                                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                        } else {
                                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                        }
                                                    } else if (TypeUtils.compatibleWithJavaBean) {
                                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                    } else {
                                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                    }
                                                    field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                    if (field2 == null) {
                                                        i9 = 0;
                                                        if (parameterTypes[0] == Boolean.TYPE) {
                                                            z3 = true;
                                                            field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                        } else {
                                                            z3 = true;
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        i9 = 0;
                                                    }
                                                    if (field2 != null) {
                                                        jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                        if (jSONField5 != null) {
                                                            if (jSONField5.deserialize()) {
                                                                i9 = i9;
                                                                fieldArr = fieldArr;
                                                            } else {
                                                                iOrdinal = jSONField5.ordinal();
                                                                iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                                iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                                if (jSONField5.name().length() != 0) {
                                                                    i9 = i9;
                                                                    add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                    fieldArr = fieldArr;
                                                                } else {
                                                                    i10 = iM14of;
                                                                }
                                                            }
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        } else {
                                                            iM15of = i6;
                                                            i10 = i7;
                                                        }
                                                        jSONField4 = jSONField5;
                                                    } else {
                                                        i9 = i9;
                                                        str = str;
                                                        fieldArr = fieldArr;
                                                        iM15of = i6;
                                                        jSONField4 = null;
                                                        i10 = i7;
                                                    }
                                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                                    if (propertyNamingStrategy2 != null) {
                                                        strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                    }
                                                    fieldArr = fieldArr;
                                                    add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                                }
                                            }
                                            str = str;
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                            i9 = 0;
                                        }
                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                    } else if (superMethodAnnotation == null) {
                                        cCharAt = name2.charAt(3);
                                        if (!Character.isUpperCase(cCharAt)) {
                                            if (TypeUtils.compatibleWithJavaBean) {
                                                strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                            } else {
                                                strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                            }
                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                        } else {
                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                        }
                                        field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                        if (field2 == null) {
                                            i9 = 0;
                                            if (parameterTypes[0] == Boolean.TYPE) {
                                                z3 = true;
                                                field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                            } else {
                                                z3 = true;
                                            }
                                        } else {
                                            z3 = true;
                                            i9 = 0;
                                        }
                                        if (field2 != null) {
                                            jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                            if (jSONField5 != null) {
                                                if (jSONField5.deserialize()) {
                                                    i9 = i9;
                                                    fieldArr = fieldArr;
                                                } else {
                                                    iOrdinal = jSONField5.ordinal();
                                                    iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                    iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                    if (jSONField5.name().length() != 0) {
                                                        i9 = i9;
                                                        add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                        fieldArr = fieldArr;
                                                    } else {
                                                        i10 = iM14of;
                                                    }
                                                }
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                            } else {
                                                iM15of = i6;
                                                i10 = i7;
                                            }
                                            jSONField4 = jSONField5;
                                        } else {
                                            i9 = i9;
                                            str = str;
                                            fieldArr = fieldArr;
                                            iM15of = i6;
                                            jSONField4 = null;
                                            i10 = i7;
                                        }
                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                        if (propertyNamingStrategy2 != null) {
                                            strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                        }
                                        fieldArr = fieldArr;
                                        add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                    } else {
                                        cCharAt = name2.charAt(3);
                                        if (!Character.isUpperCase(cCharAt)) {
                                            if (TypeUtils.compatibleWithJavaBean) {
                                                strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                            } else {
                                                strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                            }
                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                        } else {
                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                        }
                                        field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                        if (field2 == null) {
                                            i9 = 0;
                                            if (parameterTypes[0] == Boolean.TYPE) {
                                                z3 = true;
                                                field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                            } else {
                                                z3 = true;
                                            }
                                        } else {
                                            z3 = true;
                                            i9 = 0;
                                        }
                                        if (field2 != null) {
                                            jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                            if (jSONField5 != null) {
                                                if (jSONField5.deserialize()) {
                                                    i9 = i9;
                                                    fieldArr = fieldArr;
                                                } else {
                                                    iOrdinal = jSONField5.ordinal();
                                                    iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                    iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                    if (jSONField5.name().length() != 0) {
                                                        i9 = i9;
                                                        add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                        fieldArr = fieldArr;
                                                    } else {
                                                        i10 = iM14of;
                                                    }
                                                }
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                            } else {
                                                iM15of = i6;
                                                i10 = i7;
                                            }
                                            jSONField4 = jSONField5;
                                        } else {
                                            i9 = i9;
                                            str = str;
                                            fieldArr = fieldArr;
                                            iM15of = i6;
                                            jSONField4 = null;
                                            i10 = i7;
                                        }
                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                        if (propertyNamingStrategy2 != null) {
                                            strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                        }
                                        fieldArr = fieldArr;
                                        add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                    }
                                } else if (superMethodAnnotation != null) {
                                    if (superMethodAnnotation.deserialize()) {
                                        i9 = i8;
                                    } else {
                                        iOrdinal = superMethodAnnotation.ordinal();
                                        iM15of2 = SerializerFeature.m15of(superMethodAnnotation.serialzeFeatures());
                                        iM14of2 = Feature.m14of(superMethodAnnotation.parseFeatures());
                                        if (superMethodAnnotation.name().length() != 0) {
                                            add(arrayList, new FieldInfo(superMethodAnnotation.name(), method2, null, cls, type, iOrdinal, iM15of2, iM14of2, superMethodAnnotation, null, null));
                                        } else {
                                            i6 = iM15of2;
                                            i7 = iM14of2;
                                            if (superMethodAnnotation == null) {
                                                cCharAt = name2.charAt(3);
                                                if (!Character.isUpperCase(cCharAt)) {
                                                    if (TypeUtils.compatibleWithJavaBean) {
                                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                    } else {
                                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                    }
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                } else {
                                                    strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                }
                                                field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                if (field2 == null) {
                                                    i9 = 0;
                                                    if (parameterTypes[0] == Boolean.TYPE) {
                                                        z3 = true;
                                                        field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                    } else {
                                                        z3 = true;
                                                    }
                                                } else {
                                                    z3 = true;
                                                    i9 = 0;
                                                }
                                                if (field2 != null) {
                                                    jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                    if (jSONField5 != null) {
                                                        if (jSONField5.deserialize()) {
                                                            i9 = i9;
                                                            fieldArr = fieldArr;
                                                        } else {
                                                            iOrdinal = jSONField5.ordinal();
                                                            iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                            iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                            if (jSONField5.name().length() != 0) {
                                                                i9 = i9;
                                                                add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                fieldArr = fieldArr;
                                                            } else {
                                                                i10 = iM14of;
                                                            }
                                                        }
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                    } else {
                                                        iM15of = i6;
                                                        i10 = i7;
                                                    }
                                                    jSONField4 = jSONField5;
                                                } else {
                                                    i9 = i9;
                                                    str = str;
                                                    fieldArr = fieldArr;
                                                    iM15of = i6;
                                                    jSONField4 = null;
                                                    i10 = i7;
                                                }
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                if (propertyNamingStrategy2 != null) {
                                                    strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                }
                                                fieldArr = fieldArr;
                                                add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                            } else {
                                                cCharAt = name2.charAt(3);
                                                if (!Character.isUpperCase(cCharAt)) {
                                                    if (TypeUtils.compatibleWithJavaBean) {
                                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                    } else {
                                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                    }
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                                } else {
                                                    strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                                }
                                                field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                                if (field2 == null) {
                                                    i9 = 0;
                                                    if (parameterTypes[0] == Boolean.TYPE) {
                                                        z3 = true;
                                                        field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                                    } else {
                                                        z3 = true;
                                                    }
                                                } else {
                                                    z3 = true;
                                                    i9 = 0;
                                                }
                                                if (field2 != null) {
                                                    jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                                    if (jSONField5 != null) {
                                                        if (jSONField5.deserialize()) {
                                                            i9 = i9;
                                                            fieldArr = fieldArr;
                                                        } else {
                                                            iOrdinal = jSONField5.ordinal();
                                                            iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                            iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                            if (jSONField5.name().length() != 0) {
                                                                i9 = i9;
                                                                add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                                fieldArr = fieldArr;
                                                            } else {
                                                                i10 = iM14of;
                                                            }
                                                        }
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                    } else {
                                                        iM15of = i6;
                                                        i10 = i7;
                                                    }
                                                    jSONField4 = jSONField5;
                                                } else {
                                                    i9 = i9;
                                                    str = str;
                                                    fieldArr = fieldArr;
                                                    iM15of = i6;
                                                    jSONField4 = null;
                                                    i10 = i7;
                                                }
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                if (propertyNamingStrategy2 != null) {
                                                    strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                                }
                                                fieldArr = fieldArr;
                                                add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                            }
                                        }
                                        str = str;
                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                        i9 = 0;
                                    }
                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                } else if (superMethodAnnotation == null) {
                                    cCharAt = name2.charAt(3);
                                    if (!Character.isUpperCase(cCharAt)) {
                                        if (TypeUtils.compatibleWithJavaBean) {
                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                        } else {
                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                        }
                                    } else if (TypeUtils.compatibleWithJavaBean) {
                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                    } else {
                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                    }
                                    field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                    if (field2 == null) {
                                        i9 = 0;
                                        if (parameterTypes[0] == Boolean.TYPE) {
                                            z3 = true;
                                            field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                        } else {
                                            z3 = true;
                                        }
                                    } else {
                                        z3 = true;
                                        i9 = 0;
                                    }
                                    if (field2 != null) {
                                        jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                        if (jSONField5 != null) {
                                            if (jSONField5.deserialize()) {
                                                i9 = i9;
                                                fieldArr = fieldArr;
                                            } else {
                                                iOrdinal = jSONField5.ordinal();
                                                iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                if (jSONField5.name().length() != 0) {
                                                    i9 = i9;
                                                    add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                    fieldArr = fieldArr;
                                                } else {
                                                    i10 = iM14of;
                                                }
                                            }
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                        } else {
                                            iM15of = i6;
                                            i10 = i7;
                                        }
                                        jSONField4 = jSONField5;
                                    } else {
                                        i9 = i9;
                                        str = str;
                                        fieldArr = fieldArr;
                                        iM15of = i6;
                                        jSONField4 = null;
                                        i10 = i7;
                                    }
                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                    if (propertyNamingStrategy2 != null) {
                                        strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                    }
                                    fieldArr = fieldArr;
                                    add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                } else {
                                    cCharAt = name2.charAt(3);
                                    if (!Character.isUpperCase(cCharAt)) {
                                        if (TypeUtils.compatibleWithJavaBean) {
                                            strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                        } else {
                                            strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                        }
                                    } else if (TypeUtils.compatibleWithJavaBean) {
                                        strDecapitalize = TypeUtils.decapitalize(name2.substring(3));
                                    } else {
                                        strDecapitalize = Character.toLowerCase(name2.charAt(3)) + name2.substring(4);
                                    }
                                    field2 = TypeUtils.getField(cls, strDecapitalize, fieldArr);
                                    if (field2 == null) {
                                        i9 = 0;
                                        if (parameterTypes[0] == Boolean.TYPE) {
                                            z3 = true;
                                            field2 = TypeUtils.getField(cls, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr);
                                        } else {
                                            z3 = true;
                                        }
                                    } else {
                                        z3 = true;
                                        i9 = 0;
                                    }
                                    if (field2 != null) {
                                        jSONField5 = (JSONField) field2.getAnnotation(JSONField.class);
                                        if (jSONField5 != null) {
                                            if (jSONField5.deserialize()) {
                                                i9 = i9;
                                                fieldArr = fieldArr;
                                            } else {
                                                iOrdinal = jSONField5.ordinal();
                                                iM15of = SerializerFeature.m15of(jSONField5.serialzeFeatures());
                                                iM14of = Feature.m14of(jSONField5.parseFeatures());
                                                if (jSONField5.name().length() != 0) {
                                                    i9 = i9;
                                                    add(arrayList, new FieldInfo(jSONField5.name(), method2, field2, cls, type, iOrdinal, iM15of, iM14of, superMethodAnnotation, jSONField5, null));
                                                    fieldArr = fieldArr;
                                                } else {
                                                    i10 = iM14of;
                                                }
                                            }
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                        } else {
                                            iM15of = i6;
                                            i10 = i7;
                                        }
                                        jSONField4 = jSONField5;
                                    } else {
                                        i9 = i9;
                                        str = str;
                                        fieldArr = fieldArr;
                                        iM15of = i6;
                                        jSONField4 = null;
                                        i10 = i7;
                                    }
                                    propertyNamingStrategy4 = propertyNamingStrategy2;
                                    if (propertyNamingStrategy2 != null) {
                                        strDecapitalize = propertyNamingStrategy4.translate(strDecapitalize);
                                    }
                                    fieldArr = fieldArr;
                                    add(arrayList, new FieldInfo(strDecapitalize, method2, field2, cls, type, iOrdinal, iM15of, i10, superMethodAnnotation, jSONField4, null));
                                }
                            } else {
                                i9 = i8;
                                propertyNamingStrategy4 = propertyNamingStrategy2;
                            }
                        }
                        str = str;
                        propertyNamingStrategy4 = propertyNamingStrategy2;
                    } else {
                        i2 = i2;
                        length = length;
                        methodArr2 = methodArr2;
                        i9 = i;
                        cls2 = cls2;
                        str = str;
                        propertyNamingStrategy4 = propertyNamingStrategy2;
                    }
                }
            }
            i2++;
            propertyNamingStrategy2 = propertyNamingStrategy4;
            i = i9;
            length = length;
            methodArr2 = methodArr2;
            str = str;
            cls2 = cls2;
        }
        int i26 = i;
        Class<?> cls6 = cls2;
        propertyNamingStrategy3 = propertyNamingStrategy2;
        i4 = 3;
        computeFields(cls, type, propertyNamingStrategy3, arrayList, cls.getFields());
        methods = cls.getMethods();
        length2 = methods.length;
        i5 = i26;
        while (i5 < length2) {
            method = methods[i5];
            name = method.getName();
            if (name.length() < i3) {
                fieldArr3 = fieldArr;
            } else {
                if (jSONField == null) {
                    strTranslate = Character.toLowerCase(name.charAt(i4)) + name.substring(i3);
                    fieldArr2 = fieldArr;
                    field = TypeUtils.getField(cls, strTranslate, fieldArr2);
                    if (field == null) {
                        if (propertyNamingStrategy3 != null) {
                            strTranslate = propertyNamingStrategy3.translate(strTranslate);
                        }
                        str2 = strTranslate;
                        if (getField(arrayList, str2) != null) {
                            fieldArr3 = fieldArr2;
                            add(arrayList, new FieldInfo(str2, method, null, cls, type, 0, 0, 0, jSONField, null, null));
                        }
                    } else {
                        if (propertyNamingStrategy3 != null) {
                            strTranslate = propertyNamingStrategy3.translate(strTranslate);
                        }
                        str2 = strTranslate;
                        if (getField(arrayList, str2) != null) {
                            fieldArr3 = fieldArr2;
                            add(arrayList, new FieldInfo(str2, method, null, cls, type, 0, 0, 0, jSONField, null, null));
                        }
                    }
                } else {
                    strTranslate = Character.toLowerCase(name.charAt(i4)) + name.substring(i3);
                    fieldArr2 = fieldArr;
                    field = TypeUtils.getField(cls, strTranslate, fieldArr2);
                    if (field == null) {
                        if (propertyNamingStrategy3 != null) {
                            strTranslate = propertyNamingStrategy3.translate(strTranslate);
                        }
                        str2 = strTranslate;
                        if (getField(arrayList, str2) != null) {
                            fieldArr3 = fieldArr2;
                            add(arrayList, new FieldInfo(str2, method, null, cls, type, 0, 0, 0, jSONField, null, null));
                        }
                    } else {
                        if (propertyNamingStrategy3 != null) {
                            strTranslate = propertyNamingStrategy3.translate(strTranslate);
                        }
                        str2 = strTranslate;
                        if (getField(arrayList, str2) != null) {
                            fieldArr3 = fieldArr2;
                            add(arrayList, new FieldInfo(str2, method, null, cls, type, 0, 0, 0, jSONField, null, null));
                        }
                    }
                }
                fieldArr3 = fieldArr2;
            }
            i5++;
            methods = methods;
            i3 = i3;
            length2 = length2;
            i4 = i4;
            fieldArr = fieldArr3;
        }
        return new JavaBeanInfo(cls, cls6, constructor, creatorConstructor, factoryMethod, method3, jSONType, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    private static void computeFields(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, List<FieldInfo> list, Field[] fieldArr) {
        Iterator<FieldInfo> it;
        String name;
        JSONField jSONField;
        int i;
        int i2;
        int i3;
        for (Field field : fieldArr) {
            int modifiers = field.getModifiers();
            if ((modifiers & 8) == 0) {
                boolean z = true;
                if ((modifiers & 16) != 0) {
                    Class<?> type2 = field.getType();
                    if (Map.class.isAssignableFrom(type2) || Collection.class.isAssignableFrom(type2) || AtomicLong.class.equals(type2) || AtomicInteger.class.equals(type2) || AtomicBoolean.class.equals(type2)) {
                        it = list.iterator();
                        do {
                            if (it.hasNext()) {
                                z = false;
                                break;
                            }
                        } while (!it.next().name.equals(field.getName()));
                        if (z) {
                            name = field.getName();
                            jSONField = (JSONField) field.getAnnotation(JSONField.class);
                            if (jSONField != null) {
                                i = 0;
                                i2 = 0;
                                i3 = 0;
                            } else if (!jSONField.deserialize()) {
                                int iOrdinal = jSONField.ordinal();
                                int iM15of = SerializerFeature.m15of(jSONField.serialzeFeatures());
                                int iM14of = Feature.m14of(jSONField.parseFeatures());
                                if (jSONField.name().length() != 0) {
                                    name = jSONField.name();
                                }
                                i = iOrdinal;
                                i2 = iM15of;
                                i3 = iM14of;
                            }
                            if (propertyNamingStrategy != null) {
                                name = propertyNamingStrategy.translate(name);
                            }
                            add(list, new FieldInfo(name, null, field, cls, type, i, i2, i3, null, jSONField, null));
                        }
                    }
                } else {
                    it = list.iterator();
                    do {
                        if (it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (!it.next().name.equals(field.getName()));
                    if (z) {
                        name = field.getName();
                        jSONField = (JSONField) field.getAnnotation(JSONField.class);
                        if (jSONField != null) {
                            i = 0;
                            i2 = 0;
                            i3 = 0;
                        } else if (!jSONField.deserialize()) {
                            int iOrdinal2 = jSONField.ordinal();
                            int iM15of2 = SerializerFeature.m15of(jSONField.serialzeFeatures());
                            int iM14of2 = Feature.m14of(jSONField.parseFeatures());
                            if (jSONField.name().length() != 0) {
                                name = jSONField.name();
                            }
                            i = iOrdinal2;
                            i2 = iM15of2;
                            i3 = iM14of2;
                        }
                        if (propertyNamingStrategy != null) {
                            name = propertyNamingStrategy.translate(name);
                        }
                        add(list, new FieldInfo(name, null, field, cls, type, i, i2, i3, null, jSONField, null));
                    }
                }
            }
        }
    }

    static Constructor<?> getDefaultConstructor(Class<?> cls, Constructor<?>[] constructorArr) {
        Constructor<?> constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        for (Constructor<?> constructor2 : constructorArr) {
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
        }
        if (constructor != null || !cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return constructor;
        }
        for (Constructor<?> constructor3 : constructorArr) {
            Class<?>[] parameterTypes = constructor3.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                return constructor3;
            }
        }
        return constructor;
    }

    public static Constructor<?> getCreatorConstructor(Constructor[] constructorArr) {
        boolean z;
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (((JSONCreator) constructor2.getAnnotation(JSONCreator.class)) != null) {
                if (constructor != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                constructor = constructor2;
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] parameterAnnotations = constructor3.getParameterAnnotations();
            if (parameterAnnotations.length != 0) {
                int length = parameterAnnotations.length;
                int i = 0;
                while (true) {
                    z = true;
                    if (i >= length) {
                        break;
                    }
                    Annotation[] annotationArr = parameterAnnotations[i];
                    int length2 = annotationArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            z = false;
                            break;
                        }
                        if (annotationArr[i2] instanceof JSONField) {
                            break;
                        }
                        i2++;
                    }
                    if (!z) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (!z) {
                    continue;
                } else {
                    if (constructor != null) {
                        throw new JSONException("multi-JSONCreator");
                    }
                    constructor = constructor3;
                }
            }
        }
        return constructor;
    }

    private static Method getFactoryMethod(Class<?> cls, Method[] methodArr) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && ((JSONCreator) method2.getAnnotation(JSONCreator.class)) != null) {
                if (method != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                method = method2;
            }
        }
        return method;
    }

    public static Class<?> getBuilderClass(JSONType jSONType) {
        return getBuilderClass(null, jSONType);
    }

    public static Class<?> getBuilderClass(Class<?> cls, JSONType jSONType) {
        Class<?> clsBuilder;
        if (cls != null && cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (jSONType == null || (clsBuilder = jSONType.builder()) == Void.class) {
            return null;
        }
        return clsBuilder;
    }
}
