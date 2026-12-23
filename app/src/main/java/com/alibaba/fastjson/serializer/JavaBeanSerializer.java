package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {
    protected SerializeBeanInfo beanInfo;
    protected final FieldSerializer[] getters;
    private volatile transient long[] hashArray;
    private volatile transient short[] hashArrayMapping;
    protected final FieldSerializer[] sortedGetters;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JavaBeanSerializer(Class<?> cls) {
        this(cls, (Map<String, String>) null);
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, createAliasMap(strArr));
    }

    static Map<String, String> createAliasMap(String... strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            map.put(str, str);
        }
        return map;
    }

    public Class<?> getType() {
        return this.beanInfo.beanType;
    }

    public JavaBeanSerializer(Class<?> cls, Map<String, String> map) {
        this(TypeUtils.buildBeanInfo(cls, map, null));
    }

    public JavaBeanSerializer(SerializeBeanInfo serializeBeanInfo) {
        boolean z;
        this.beanInfo = serializeBeanInfo;
        this.sortedGetters = new FieldSerializer[serializeBeanInfo.sortedFields.length];
        int i = 0;
        while (true) {
            FieldSerializer[] fieldSerializerArr = this.sortedGetters;
            if (i >= fieldSerializerArr.length) {
                break;
            }
            fieldSerializerArr[i] = new FieldSerializer(serializeBeanInfo.beanType, serializeBeanInfo.sortedFields[i]);
            i++;
        }
        if (serializeBeanInfo.fields == serializeBeanInfo.sortedFields) {
            this.getters = this.sortedGetters;
        } else {
            this.getters = new FieldSerializer[serializeBeanInfo.fields.length];
            int i2 = 0;
            while (true) {
                if (i2 >= this.getters.length) {
                    z = false;
                    break;
                }
                FieldSerializer fieldSerializer = getFieldSerializer(serializeBeanInfo.fields[i2].name);
                if (fieldSerializer == null) {
                    z = true;
                    break;
                } else {
                    this.getters[i2] = fieldSerializer;
                    i2++;
                }
            }
            if (z) {
                FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                System.arraycopy(fieldSerializerArr2, 0, this.getters, 0, fieldSerializerArr2.length);
            }
        }
        if (serializeBeanInfo.jsonType != null) {
            for (Class<? extends SerializeFilter> cls : serializeBeanInfo.jsonType.serialzeFilters()) {
                try {
                    addFilter(cls.getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                }
            }
        }
        if (serializeBeanInfo.jsonType != null) {
            for (Class<? extends SerializeFilter> cls2 : serializeBeanInfo.jsonType.serialzeFilters()) {
                try {
                    addFilter(cls2.getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused2) {
                }
            }
        }
    }

    public void writeDirectNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeAsArray(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeAsArrayNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    public void writeNoneASM(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:105:0x015c  */
    /* JADX WARN: Code duplicated, block: B:109:0x016b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x019c A[Catch: Exception -> 0x040c, all -> 0x0465, TRY_ENTER, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01a4 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:122:0x01b5 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01c0 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:131:0x01ce A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:133:0x01d3 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:134:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01dd A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:138:0x01e8 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:145:0x01f6 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:147:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:148:0x01fe A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0206 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0211 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:159:0x021f A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0224 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0229 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0231 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:166:0x023c A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:173:0x024a A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:175:0x024f A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0254  */
    /* JADX WARN: Code duplicated, block: B:177:0x0256 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0266 A[DONT_INVERT, PHI: r1
      0x0266: PHI (r1v54 java.lang.Object) = 
      (r1v53 java.lang.Object)
      (r1v53 java.lang.Object)
      (r1v53 java.lang.Object)
      (r1v53 java.lang.Object)
      (r1v58 java.lang.Object)
      (r1v53 java.lang.Object)
      (r1v59 java.lang.Object)
      (r1v53 java.lang.Object)
      (r1v60 java.lang.Object)
      (r1v53 java.lang.Object)
      (r1v61 java.lang.Object)
      (r1v53 java.lang.Object)
     binds: [B:116:0x019a, B:176:0x0254, B:178:0x0258, B:180:0x0262, B:175:0x024f, B:174:0x024d, B:161:0x0224, B:160:0x0222, B:147:0x01fb, B:146:0x01f9, B:133:0x01d3, B:132:0x01d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:183:0x0268 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:238:0x030e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:239:0x0310 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0314 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0335 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:249:0x0339  */
    /* JADX WARN: Code duplicated, block: B:251:0x033d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x033f A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:253:0x0344  */
    /* JADX WARN: Code duplicated, block: B:256:0x034c  */
    /* JADX WARN: Code duplicated, block: B:258:0x034f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x0351 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:261:0x0358  */
    /* JADX WARN: Code duplicated, block: B:262:0x035a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x0373  */
    /* JADX WARN: Code duplicated, block: B:270:0x0377 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:272:0x037f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:287:0x03b5 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:289:0x03b9 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:295:0x03cd A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:298:0x03d4 A[Catch: Exception -> 0x040c, all -> 0x0465, TryCatch #3 {Exception -> 0x040c, blocks: (B:102:0x014c, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d), top: B:386:0x014c }] */
    /* JADX WARN: Code duplicated, block: B:314:0x0404  */
    /* JADX WARN: Code duplicated, block: B:316:0x0407  */
    /* JADX WARN: Code duplicated, block: B:358:0x04a5 A[Catch: all -> 0x0532, TRY_ENTER, TryCatch #11 {all -> 0x0532, blocks: (B:355:0x0480, B:358:0x04a5, B:366:0x04fe, B:368:0x0504, B:369:0x051f, B:371:0x0523, B:375:0x052c, B:376:0x0531, B:360:0x04bd, B:362:0x04c1, B:364:0x04c7, B:365:0x04e5), top: B:400:0x0480 }] */
    /* JADX WARN: Code duplicated, block: B:359:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:360:0x04bd A[Catch: all -> 0x0532, TryCatch #11 {all -> 0x0532, blocks: (B:355:0x0480, B:358:0x04a5, B:366:0x04fe, B:368:0x0504, B:369:0x051f, B:371:0x0523, B:375:0x052c, B:376:0x0531, B:360:0x04bd, B:362:0x04c1, B:364:0x04c7, B:365:0x04e5), top: B:400:0x0480 }] */
    /* JADX WARN: Code duplicated, block: B:364:0x04c7 A[Catch: all -> 0x0532, TryCatch #11 {all -> 0x0532, blocks: (B:355:0x0480, B:358:0x04a5, B:366:0x04fe, B:368:0x0504, B:369:0x051f, B:371:0x0523, B:375:0x052c, B:376:0x0531, B:360:0x04bd, B:362:0x04c1, B:364:0x04c7, B:365:0x04e5), top: B:400:0x0480 }] */
    /* JADX WARN: Code duplicated, block: B:365:0x04e5 A[Catch: all -> 0x0532, TryCatch #11 {all -> 0x0532, blocks: (B:355:0x0480, B:358:0x04a5, B:366:0x04fe, B:368:0x0504, B:369:0x051f, B:371:0x0523, B:375:0x052c, B:376:0x0531, B:360:0x04bd, B:362:0x04c1, B:364:0x04c7, B:365:0x04e5), top: B:400:0x0480 }] */
    /* JADX WARN: Code duplicated, block: B:368:0x0504 A[Catch: all -> 0x0532, TryCatch #11 {all -> 0x0532, blocks: (B:355:0x0480, B:358:0x04a5, B:366:0x04fe, B:368:0x0504, B:369:0x051f, B:371:0x0523, B:375:0x052c, B:376:0x0531, B:360:0x04bd, B:362:0x04c1, B:364:0x04c7, B:365:0x04e5), top: B:400:0x0480 }] */
    /* JADX WARN: Code duplicated, block: B:371:0x0523 A[Catch: all -> 0x0532, TryCatch #11 {all -> 0x0532, blocks: (B:355:0x0480, B:358:0x04a5, B:366:0x04fe, B:368:0x0504, B:369:0x051f, B:371:0x0523, B:375:0x052c, B:376:0x0531, B:360:0x04bd, B:362:0x04c1, B:364:0x04c7, B:365:0x04e5), top: B:400:0x0480 }] */
    /* JADX WARN: Code duplicated, block: B:373:0x0529  */
    /* JADX WARN: Code duplicated, block: B:374:0x052a  */
    /* JADX WARN: Code duplicated, block: B:384:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:0x0160 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x0480 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:77:0x0106 A[Catch: Exception -> 0x042d, all -> 0x0465, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x042d, blocks: (B:66:0x00e1, B:77:0x0106, B:85:0x011a), top: B:382:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x010c A[Catch: Exception -> 0x00f4, all -> 0x0465, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0465, blocks: (B:66:0x00e1, B:69:0x00ef, B:77:0x0106, B:79:0x010c, B:85:0x011a, B:87:0x0120, B:89:0x012a, B:102:0x014c, B:107:0x0160, B:110:0x016d, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d, B:95:0x0138, B:99:0x0141, B:321:0x0415, B:333:0x0443, B:335:0x044b, B:337:0x0453, B:339:0x045b), top: B:382:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:87:0x0120 A[Catch: Exception -> 0x00f4, all -> 0x0465, TRY_ENTER, TryCatch #4 {all -> 0x0465, blocks: (B:66:0x00e1, B:69:0x00ef, B:77:0x0106, B:79:0x010c, B:85:0x011a, B:87:0x0120, B:89:0x012a, B:102:0x014c, B:107:0x0160, B:110:0x016d, B:114:0x0178, B:117:0x019c, B:119:0x01a4, B:122:0x01b5, B:124:0x01c0, B:126:0x01c4, B:129:0x01cb, B:131:0x01ce, B:133:0x01d3, B:136:0x01dd, B:138:0x01e8, B:140:0x01ec, B:143:0x01f3, B:145:0x01f6, B:148:0x01fe, B:150:0x0206, B:152:0x0211, B:154:0x0215, B:157:0x021c, B:159:0x021f, B:161:0x0224, B:162:0x0229, B:164:0x0231, B:166:0x023c, B:168:0x0240, B:171:0x0247, B:173:0x024a, B:175:0x024f, B:177:0x0256, B:179:0x025a, B:183:0x0268, B:185:0x026c, B:187:0x0275, B:189:0x0280, B:191:0x0286, B:193:0x028a, B:196:0x0295, B:198:0x0299, B:200:0x029d, B:203:0x02a8, B:205:0x02ac, B:207:0x02b0, B:210:0x02bb, B:212:0x02bf, B:214:0x02c3, B:217:0x02d1, B:219:0x02d5, B:221:0x02d9, B:224:0x02e6, B:226:0x02ea, B:228:0x02ee, B:231:0x02fc, B:233:0x0300, B:235:0x0304, B:239:0x0310, B:241:0x0314, B:243:0x0318, B:246:0x0328, B:248:0x0335, B:252:0x033f, B:254:0x0345, B:296:0x03d0, B:298:0x03d4, B:300:0x03d8, B:303:0x03e2, B:305:0x03ea, B:306:0x03f2, B:308:0x03f8, B:259:0x0351, B:260:0x0354, B:263:0x035c, B:266:0x0362, B:270:0x0377, B:273:0x0381, B:276:0x038b, B:278:0x0394, B:281:0x039e, B:282:0x03a2, B:283:0x03a6, B:285:0x03ad, B:286:0x03b1, B:287:0x03b5, B:289:0x03b9, B:291:0x03bd, B:294:0x03c9, B:295:0x03cd, B:267:0x036d, B:95:0x0138, B:99:0x0141, B:321:0x0415, B:333:0x0443, B:335:0x044b, B:337:0x0453, B:339:0x045b), top: B:382:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0133  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws Throwable {
        FieldSerializer[] fieldSerializerArr;
        Object obj3;
        SerialContext serialContext;
        FieldSerializer fieldSerializer;
        Exception exc;
        String str;
        FieldInfo fieldInfo;
        Throwable cause;
        Throwable th;
        boolean z2;
        Exception exc2;
        SerialContext serialContext2;
        boolean z3;
        FieldSerializer fieldSerializer2;
        Object propertyValueDirect;
        Exception exc3;
        String strProcessKey;
        int i2;
        boolean z4;
        char c;
        Object objProcessValue;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Class<?> cls;
        int iM15of;
        int i3;
        int i4;
        int i5;
        int i6;
        Object obj4 = obj;
        Type type2 = type;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj4 == null) {
            serializeWriter.writeNull();
            return;
        }
        if (writeReference(jSONSerializer, obj4, i)) {
            return;
        }
        if (serializeWriter.sortField) {
            fieldSerializerArr = this.sortedGetters;
        } else {
            fieldSerializerArr = this.getters;
        }
        FieldSerializer[] fieldSerializerArr2 = fieldSerializerArr;
        SerialContext serialContext3 = jSONSerializer.context;
        if (!this.beanInfo.beanType.isEnum()) {
            jSONSerializer.setContext(serialContext3, obj, obj2, this.beanInfo.features, i);
        }
        boolean zIsWriteAsArray = isWriteAsArray(jSONSerializer, i);
        char c2 = zIsWriteAsArray ? '[' : '{';
        char c3 = zIsWriteAsArray ? ']' : '}';
        if (!z) {
            try {
                try {
                    serializeWriter.append(c2);
                } catch (Throwable th2) {
                    th = th2;
                    serialContext = serialContext3;
                    jSONSerializer.context = serialContext;
                    throw th;
                }
            } catch (Exception e) {
                obj3 = obj4;
                serialContext = serialContext3;
                fieldSerializer = null;
                exc = e;
                if (obj3 != null) {
                    try {
                    } catch (Throwable th3) {
                        th = th3;
                        jSONSerializer.context = serialContext;
                        throw th;
                    }
                }
                if (obj2 != null) {
                    str = str + ", fieldName : " + obj2;
                } else if (fieldSerializer != null) {
                    fieldInfo = fieldSerializer.fieldInfo;
                    if (fieldInfo.method != null) {
                        str = str + ", method : " + fieldInfo.method.getName();
                    } else {
                        str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                    }
                }
                if (exc.getMessage() != null) {
                    str = str + ", " + exc.getMessage();
                }
                cause = exc instanceof InvocationTargetException ? exc.getCause() : null;
                if (cause == null) {
                    th = exc;
                } else {
                    th = cause;
                }
                throw new JSONException(str, th);
            }
        }
        if (fieldSerializerArr2.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
            jSONSerializer.incrementIndent();
            jSONSerializer.println();
        }
        boolean z9 = true;
        boolean z10 = false;
        if ((this.beanInfo.features & SerializerFeature.WriteClassName.mask) == 0 && (i & SerializerFeature.WriteClassName.mask) == 0 && !jSONSerializer.isWriteClassName(type2, obj4)) {
            z2 = false;
        } else {
            Class<?> cls2 = obj.getClass();
            if (cls2 != ((cls2 == type2 || !(type2 instanceof WildcardType)) ? type2 : TypeUtils.getClass(type))) {
                writeClassName(jSONSerializer, this.beanInfo.typeKey, obj4);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        char c4 = ',';
        char c5 = z2 ? ',' : (char) 0;
        boolean zIsEnabled = serializeWriter.isEnabled(SerializerFeature.WriteClassName);
        boolean z11 = serializeWriter.quoteFieldNames && !serializeWriter.useSingleQuotes;
        boolean z12 = writeBefore(jSONSerializer, obj4, c5) == ',';
        boolean zIsEnabled2 = serializeWriter.isEnabled(SerializerFeature.SkipTransientField);
        boolean zIsEnabled3 = serializeWriter.isEnabled(SerializerFeature.IgnoreNonFieldGetter);
        boolean z13 = z12;
        int i7 = 0;
        fieldSerializer = null;
        while (i7 < fieldSerializerArr2.length) {
            try {
                try {
                    FieldSerializer fieldSerializer3 = fieldSerializerArr2[i7];
                    Field field = fieldSerializer3.fieldInfo.field;
                    serialContext2 = serialContext3;
                    try {
                        try {
                            FieldInfo fieldInfo2 = fieldSerializer3.fieldInfo;
                            FieldSerializer[] fieldSerializerArr3 = fieldSerializerArr2;
                            String str2 = fieldInfo2.name;
                            char c6 = c3;
                            Class<?> cls3 = fieldInfo2.fieldClass;
                            if (zIsEnabled2 && field != null) {
                                try {
                                    if (fieldInfo2.fieldTransient) {
                                        i2 = i7;
                                        z6 = z10;
                                        z5 = z9;
                                        c = c6;
                                        c4 = ',';
                                    } else if (zIsEnabled3) {
                                        if (!applyName(jSONSerializer, obj4, str2)) {
                                            if (zIsWriteAsArray) {
                                                z3 = z9;
                                                if (this.beanInfo.typeKey == null) {
                                                }
                                                if (z3) {
                                                    fieldSerializer2 = fieldSerializer;
                                                } else {
                                                    propertyValueDirect = fieldSerializer3.getPropertyValueDirect(obj4);
                                                    fieldSerializer2 = fieldSerializer;
                                                    if (apply(jSONSerializer, obj4, str2, propertyValueDirect)) {
                                                        if (cls3 == String.class) {
                                                            if ("trim".equals(fieldInfo2.format)) {
                                                                propertyValueDirect = ((String) propertyValueDirect).trim();
                                                            }
                                                        }
                                                        strProcessKey = processKey(jSONSerializer, obj4, str2, propertyValueDirect);
                                                        i2 = i7;
                                                        z4 = z10;
                                                        c = c6;
                                                        objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect);
                                                        if (objProcessValue == null) {
                                                            iM15of = fieldInfo2.serialzeFeatures;
                                                            if (this.beanInfo.jsonType != null) {
                                                                iM15of |= SerializerFeature.m15of(this.beanInfo.jsonType.serialzeFeatures());
                                                            }
                                                            if (cls3 == Boolean.class) {
                                                                i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                                int i8 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                                if (!zIsWriteAsArray) {
                                                                }
                                                                if ((iM15of & i6) == 0) {
                                                                    objProcessValue = Boolean.valueOf(z4);
                                                                } else {
                                                                    objProcessValue = Boolean.valueOf(z4);
                                                                }
                                                                if (objProcessValue != null) {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                        } else {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                } else {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation2 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            } else if (cls3 == String.class) {
                                                                i5 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                                int i9 = SerializerFeature.WriteMapNullValue.mask | i5;
                                                                if (!zIsWriteAsArray) {
                                                                }
                                                                if ((iM15of & i5) == 0) {
                                                                    objProcessValue = "";
                                                                } else {
                                                                    objProcessValue = "";
                                                                }
                                                                if (objProcessValue != null) {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation3 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                } else {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation4 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            } else if (Number.class.isAssignableFrom(cls3)) {
                                                                i4 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                                int i10 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                                if (!zIsWriteAsArray) {
                                                                }
                                                                if ((iM15of & i4) == 0) {
                                                                    objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                                } else {
                                                                    objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                                }
                                                                if (objProcessValue != null) {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation5 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                } else {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation6 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            } else if (Collection.class.isAssignableFrom(cls3)) {
                                                                i3 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                                int i11 = SerializerFeature.WriteMapNullValue.mask | i3;
                                                                if (!zIsWriteAsArray) {
                                                                }
                                                                if ((iM15of & i3) == 0) {
                                                                    objProcessValue = Collections.emptyList();
                                                                } else {
                                                                    objProcessValue = Collections.emptyList();
                                                                }
                                                                if (objProcessValue != null) {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation7 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                } else {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation8 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            } else if (zIsWriteAsArray) {
                                                                if (objProcessValue != null) {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation9 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                } else {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation10 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            } else if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation11 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation12 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            c4 = ',';
                                                            z5 = true;
                                                        } else if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation13 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation14 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else {
                                                        i2 = i7;
                                                        z6 = z10;
                                                        z5 = z9;
                                                        c = c6;
                                                        c4 = ',';
                                                    }
                                                    fieldSerializer = fieldSerializer2;
                                                }
                                                propertyValueDirect = null;
                                                if (apply(jSONSerializer, obj4, str2, propertyValueDirect)) {
                                                    i2 = i7;
                                                    z6 = z10;
                                                    z5 = z9;
                                                    c = c6;
                                                    c4 = ',';
                                                } else {
                                                    if (cls3 == String.class) {
                                                        if ("trim".equals(fieldInfo2.format)) {
                                                            propertyValueDirect = ((String) propertyValueDirect).trim();
                                                        }
                                                    }
                                                    strProcessKey = processKey(jSONSerializer, obj4, str2, propertyValueDirect);
                                                    i2 = i7;
                                                    z4 = z10;
                                                    c = c6;
                                                    objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect);
                                                    if (objProcessValue == null) {
                                                        iM15of = fieldInfo2.serialzeFeatures;
                                                        if (this.beanInfo.jsonType != null) {
                                                            iM15of |= SerializerFeature.m15of(this.beanInfo.jsonType.serialzeFeatures());
                                                        }
                                                        if (cls3 == Boolean.class) {
                                                            i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                            int i12 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i6) == 0) {
                                                                objProcessValue = Boolean.valueOf(z4);
                                                            } else {
                                                                objProcessValue = Boolean.valueOf(z4);
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation15 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation16 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (cls3 == String.class) {
                                                            i5 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                            int i13 = SerializerFeature.WriteMapNullValue.mask | i5;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i5) == 0) {
                                                                objProcessValue = "";
                                                            } else {
                                                                objProcessValue = "";
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation17 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation18 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (Number.class.isAssignableFrom(cls3)) {
                                                            i4 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                            int i14 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i4) == 0) {
                                                                objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                            } else {
                                                                objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation19 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation110 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (Collection.class.isAssignableFrom(cls3)) {
                                                            i3 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                            int i15 = SerializerFeature.WriteMapNullValue.mask | i3;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i3) == 0) {
                                                                objProcessValue = Collections.emptyList();
                                                            } else {
                                                                objProcessValue = Collections.emptyList();
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation112 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (zIsWriteAsArray) {
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation113 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation114 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation115 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation116 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        c4 = ',';
                                                        z5 = true;
                                                    } else if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation117 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation118 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                }
                                                fieldSerializer = fieldSerializer2;
                                            }
                                        } else if (zIsWriteAsArray) {
                                            z3 = z9;
                                            if (this.beanInfo.typeKey == null) {
                                            }
                                            if (z3) {
                                                fieldSerializer2 = fieldSerializer;
                                            } else {
                                                propertyValueDirect = fieldSerializer3.getPropertyValueDirect(obj4);
                                                fieldSerializer2 = fieldSerializer;
                                                if (apply(jSONSerializer, obj4, str2, propertyValueDirect)) {
                                                    i2 = i7;
                                                    z6 = z10;
                                                    z5 = z9;
                                                    c = c6;
                                                    c4 = ',';
                                                } else {
                                                    if (cls3 == String.class) {
                                                        if ("trim".equals(fieldInfo2.format)) {
                                                            propertyValueDirect = ((String) propertyValueDirect).trim();
                                                        }
                                                    }
                                                    strProcessKey = processKey(jSONSerializer, obj4, str2, propertyValueDirect);
                                                    i2 = i7;
                                                    z4 = z10;
                                                    c = c6;
                                                    objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect);
                                                    if (objProcessValue == null) {
                                                        iM15of = fieldInfo2.serialzeFeatures;
                                                        if (this.beanInfo.jsonType != null) {
                                                            iM15of |= SerializerFeature.m15of(this.beanInfo.jsonType.serialzeFeatures());
                                                        }
                                                        if (cls3 == Boolean.class) {
                                                            i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                            int i16 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i6) == 0) {
                                                                objProcessValue = Boolean.valueOf(z4);
                                                            } else {
                                                                objProcessValue = Boolean.valueOf(z4);
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation119 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1110 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (cls3 == String.class) {
                                                            i5 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                            int i17 = SerializerFeature.WriteMapNullValue.mask | i5;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i5) == 0) {
                                                                objProcessValue = "";
                                                            } else {
                                                                objProcessValue = "";
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1111 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1112 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (Number.class.isAssignableFrom(cls3)) {
                                                            i4 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                            int i18 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i4) == 0) {
                                                                objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                            } else {
                                                                objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1113 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1114 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (Collection.class.isAssignableFrom(cls3)) {
                                                            i3 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                            int i19 = SerializerFeature.WriteMapNullValue.mask | i3;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i3) == 0) {
                                                                objProcessValue = Collections.emptyList();
                                                            } else {
                                                                objProcessValue = Collections.emptyList();
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1115 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1116 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (zIsWriteAsArray) {
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1117 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1118 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation1119 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11110 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        c4 = ',';
                                                        z5 = true;
                                                    } else if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation11111 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation11112 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                }
                                                fieldSerializer = fieldSerializer2;
                                            }
                                            propertyValueDirect = null;
                                            if (apply(jSONSerializer, obj4, str2, propertyValueDirect)) {
                                                i2 = i7;
                                                z6 = z10;
                                                z5 = z9;
                                                c = c6;
                                                c4 = ',';
                                            } else {
                                                if (cls3 == String.class) {
                                                    if ("trim".equals(fieldInfo2.format)) {
                                                        propertyValueDirect = ((String) propertyValueDirect).trim();
                                                    }
                                                }
                                                strProcessKey = processKey(jSONSerializer, obj4, str2, propertyValueDirect);
                                                i2 = i7;
                                                z4 = z10;
                                                c = c6;
                                                objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect);
                                                if (objProcessValue == null) {
                                                    iM15of = fieldInfo2.serialzeFeatures;
                                                    if (this.beanInfo.jsonType != null) {
                                                        iM15of |= SerializerFeature.m15of(this.beanInfo.jsonType.serialzeFeatures());
                                                    }
                                                    if (cls3 == Boolean.class) {
                                                        i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                        int i110 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                        if (!zIsWriteAsArray) {
                                                        }
                                                        if ((iM15of & i6) == 0) {
                                                            objProcessValue = Boolean.valueOf(z4);
                                                        } else {
                                                            objProcessValue = Boolean.valueOf(z4);
                                                        }
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11113 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11114 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else if (cls3 == String.class) {
                                                        i5 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                        int i111 = SerializerFeature.WriteMapNullValue.mask | i5;
                                                        if (!zIsWriteAsArray) {
                                                        }
                                                        if ((iM15of & i5) == 0) {
                                                            objProcessValue = "";
                                                        } else {
                                                            objProcessValue = "";
                                                        }
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11115 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11116 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else if (Number.class.isAssignableFrom(cls3)) {
                                                        i4 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                        int i112 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                        if (!zIsWriteAsArray) {
                                                        }
                                                        if ((iM15of & i4) == 0) {
                                                            objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                        } else {
                                                            objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                        }
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11117 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11118 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else if (Collection.class.isAssignableFrom(cls3)) {
                                                        i3 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                        int i113 = SerializerFeature.WriteMapNullValue.mask | i3;
                                                        if (!zIsWriteAsArray) {
                                                        }
                                                        if ((iM15of & i3) == 0) {
                                                            objProcessValue = Collections.emptyList();
                                                        } else {
                                                            objProcessValue = Collections.emptyList();
                                                        }
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11119 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation111110 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else if (zIsWriteAsArray) {
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation111111 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation111112 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation111113 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation111114 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    c4 = ',';
                                                    z5 = true;
                                                } else if (objProcessValue != null) {
                                                    if (!z13) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c4 = ',';
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c4 = ',';
                                                    }
                                                    if (strProcessKey != str2) {
                                                        if (zIsWriteAsArray) {
                                                            z5 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z5 = true;
                                                        }
                                                        jSONSerializer.write(objProcessValue);
                                                    } else {
                                                        z5 = true;
                                                        if (propertyValueDirect != objProcessValue) {
                                                            if (!zIsWriteAsArray) {
                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            if (zIsWriteAsArray) {
                                                                z6 = z4 ? 1 : 0;
                                                            } else {
                                                                z6 = z4 ? 1 : 0;
                                                            }
                                                            if (!zIsWriteAsArray) {
                                                                JSONField annotation111115 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                            } else {
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            }
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    if (fieldInfo2.unwrapped) {
                                                        z7 = z6 ? 1 : 0;
                                                    } else {
                                                        z7 = z6 ? 1 : 0;
                                                    }
                                                    if (!z7) {
                                                        z13 = z5;
                                                    }
                                                } else {
                                                    if (!z13) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c4 = ',';
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c4 = ',';
                                                    }
                                                    if (strProcessKey != str2) {
                                                        if (zIsWriteAsArray) {
                                                            z5 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z5 = true;
                                                        }
                                                        jSONSerializer.write(objProcessValue);
                                                    } else {
                                                        z5 = true;
                                                        if (propertyValueDirect != objProcessValue) {
                                                            if (!zIsWriteAsArray) {
                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            if (zIsWriteAsArray) {
                                                                z6 = z4 ? 1 : 0;
                                                            } else {
                                                                z6 = z4 ? 1 : 0;
                                                            }
                                                            if (!zIsWriteAsArray) {
                                                                JSONField annotation111116 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                            } else {
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            }
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    if (fieldInfo2.unwrapped) {
                                                        z7 = z6 ? 1 : 0;
                                                    } else {
                                                        z7 = z6 ? 1 : 0;
                                                    }
                                                    if (!z7) {
                                                        z13 = z5;
                                                    }
                                                }
                                            }
                                            fieldSerializer = fieldSerializer2;
                                        }
                                        i2 = i7;
                                        z6 = z10;
                                        z5 = z9;
                                        c = c6;
                                        c4 = ',';
                                    } else {
                                        if (!applyName(jSONSerializer, obj4, str2)) {
                                            if (zIsWriteAsArray) {
                                                z3 = z9;
                                                if (this.beanInfo.typeKey == null) {
                                                }
                                                if (z3) {
                                                    fieldSerializer2 = fieldSerializer;
                                                } else {
                                                    propertyValueDirect = fieldSerializer3.getPropertyValueDirect(obj4);
                                                    fieldSerializer2 = fieldSerializer;
                                                    if (apply(jSONSerializer, obj4, str2, propertyValueDirect)) {
                                                        i2 = i7;
                                                        z6 = z10;
                                                        z5 = z9;
                                                        c = c6;
                                                        c4 = ',';
                                                    } else {
                                                        if (cls3 == String.class) {
                                                            if ("trim".equals(fieldInfo2.format)) {
                                                                propertyValueDirect = ((String) propertyValueDirect).trim();
                                                            }
                                                        }
                                                        strProcessKey = processKey(jSONSerializer, obj4, str2, propertyValueDirect);
                                                        i2 = i7;
                                                        z4 = z10;
                                                        c = c6;
                                                        objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect);
                                                        if (objProcessValue == null) {
                                                            iM15of = fieldInfo2.serialzeFeatures;
                                                            if (this.beanInfo.jsonType != null) {
                                                                iM15of |= SerializerFeature.m15of(this.beanInfo.jsonType.serialzeFeatures());
                                                            }
                                                            if (cls3 == Boolean.class) {
                                                                i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                                int i114 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                                if (!zIsWriteAsArray) {
                                                                }
                                                                if ((iM15of & i6) == 0) {
                                                                    objProcessValue = Boolean.valueOf(z4);
                                                                } else {
                                                                    objProcessValue = Boolean.valueOf(z4);
                                                                }
                                                                if (objProcessValue != null) {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation111117 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                } else {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation111118 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            } else if (cls3 == String.class) {
                                                                i5 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                                int i115 = SerializerFeature.WriteMapNullValue.mask | i5;
                                                                if (!zIsWriteAsArray) {
                                                                }
                                                                if ((iM15of & i5) == 0) {
                                                                    objProcessValue = "";
                                                                } else {
                                                                    objProcessValue = "";
                                                                }
                                                                if (objProcessValue != null) {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation111119 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                } else {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation1111110 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            } else if (Number.class.isAssignableFrom(cls3)) {
                                                                i4 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                                int i116 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                                if (!zIsWriteAsArray) {
                                                                }
                                                                if ((iM15of & i4) == 0) {
                                                                    objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                                } else {
                                                                    objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                                }
                                                                if (objProcessValue != null) {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation1111111 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                } else {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation1111112 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            } else if (Collection.class.isAssignableFrom(cls3)) {
                                                                i3 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                                int i117 = SerializerFeature.WriteMapNullValue.mask | i3;
                                                                if (!zIsWriteAsArray) {
                                                                }
                                                                if ((iM15of & i3) == 0) {
                                                                    objProcessValue = Collections.emptyList();
                                                                } else {
                                                                    objProcessValue = Collections.emptyList();
                                                                }
                                                                if (objProcessValue != null) {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation1111113 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                } else {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation1111114 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            } else if (zIsWriteAsArray) {
                                                                if (objProcessValue != null) {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation1111115 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                } else {
                                                                    if (!z13) {
                                                                        if (fieldInfo2.unwrapped) {
                                                                        }
                                                                        c4 = ',';
                                                                        serializeWriter.write(44);
                                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                            jSONSerializer.println();
                                                                        }
                                                                    } else {
                                                                        c4 = ',';
                                                                    }
                                                                    if (strProcessKey != str2) {
                                                                        if (zIsWriteAsArray) {
                                                                            z5 = true;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        z5 = true;
                                                                        if (propertyValueDirect != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else {
                                                                            if (zIsWriteAsArray) {
                                                                                z6 = z4 ? 1 : 0;
                                                                            } else {
                                                                                z6 = z4 ? 1 : 0;
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation1111116 = fieldInfo2.getAnnotation();
                                                                                if (cls3 == String.class) {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    if (!fieldInfo2.unwrapped) {
                                                                                    }
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z7 = z6 ? 1 : 0;
                                                                            } else {
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            if (!z7) {
                                                                                z13 = z5;
                                                                            }
                                                                        }
                                                                    }
                                                                    z6 = z4 ? 1 : 0;
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            } else if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1111117 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1111118 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            c4 = ',';
                                                            z5 = true;
                                                        } else if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation1111119 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11111110 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    }
                                                    fieldSerializer = fieldSerializer2;
                                                }
                                                propertyValueDirect = null;
                                                if (apply(jSONSerializer, obj4, str2, propertyValueDirect)) {
                                                    i2 = i7;
                                                    z6 = z10;
                                                    z5 = z9;
                                                    c = c6;
                                                    c4 = ',';
                                                } else {
                                                    if (cls3 == String.class) {
                                                        if ("trim".equals(fieldInfo2.format)) {
                                                            propertyValueDirect = ((String) propertyValueDirect).trim();
                                                        }
                                                    }
                                                    strProcessKey = processKey(jSONSerializer, obj4, str2, propertyValueDirect);
                                                    i2 = i7;
                                                    z4 = z10;
                                                    c = c6;
                                                    objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect);
                                                    if (objProcessValue == null) {
                                                        iM15of = fieldInfo2.serialzeFeatures;
                                                        if (this.beanInfo.jsonType != null) {
                                                            iM15of |= SerializerFeature.m15of(this.beanInfo.jsonType.serialzeFeatures());
                                                        }
                                                        if (cls3 == Boolean.class) {
                                                            i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                            int i118 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i6) == 0) {
                                                                objProcessValue = Boolean.valueOf(z4);
                                                            } else {
                                                                objProcessValue = Boolean.valueOf(z4);
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation11111111 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation11111112 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (cls3 == String.class) {
                                                            i5 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                            int i119 = SerializerFeature.WriteMapNullValue.mask | i5;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i5) == 0) {
                                                                objProcessValue = "";
                                                            } else {
                                                                objProcessValue = "";
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation11111113 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation11111114 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (Number.class.isAssignableFrom(cls3)) {
                                                            i4 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                            int i1110 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i4) == 0) {
                                                                objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                            } else {
                                                                objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation11111115 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation11111116 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (Collection.class.isAssignableFrom(cls3)) {
                                                            i3 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                            int i1111 = SerializerFeature.WriteMapNullValue.mask | i3;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i3) == 0) {
                                                                objProcessValue = Collections.emptyList();
                                                            } else {
                                                                objProcessValue = Collections.emptyList();
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation11111117 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation11111118 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (zIsWriteAsArray) {
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation11111119 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111110 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation111111111 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation111111112 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        c4 = ',';
                                                        z5 = true;
                                                    } else if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation111111113 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation111111114 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                }
                                                fieldSerializer = fieldSerializer2;
                                            }
                                        } else if (zIsWriteAsArray) {
                                            z3 = z9;
                                            if (this.beanInfo.typeKey == null) {
                                            }
                                            if (z3) {
                                                fieldSerializer2 = fieldSerializer;
                                            } else {
                                                propertyValueDirect = fieldSerializer3.getPropertyValueDirect(obj4);
                                                fieldSerializer2 = fieldSerializer;
                                                if (apply(jSONSerializer, obj4, str2, propertyValueDirect)) {
                                                    i2 = i7;
                                                    z6 = z10;
                                                    z5 = z9;
                                                    c = c6;
                                                    c4 = ',';
                                                } else {
                                                    if (cls3 == String.class) {
                                                        if ("trim".equals(fieldInfo2.format)) {
                                                            propertyValueDirect = ((String) propertyValueDirect).trim();
                                                        }
                                                    }
                                                    strProcessKey = processKey(jSONSerializer, obj4, str2, propertyValueDirect);
                                                    i2 = i7;
                                                    z4 = z10;
                                                    c = c6;
                                                    objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect);
                                                    if (objProcessValue == null) {
                                                        iM15of = fieldInfo2.serialzeFeatures;
                                                        if (this.beanInfo.jsonType != null) {
                                                            iM15of |= SerializerFeature.m15of(this.beanInfo.jsonType.serialzeFeatures());
                                                        }
                                                        if (cls3 == Boolean.class) {
                                                            i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                            int i1112 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i6) == 0) {
                                                                objProcessValue = Boolean.valueOf(z4);
                                                            } else {
                                                                objProcessValue = Boolean.valueOf(z4);
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111115 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111116 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (cls3 == String.class) {
                                                            i5 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                            int i1113 = SerializerFeature.WriteMapNullValue.mask | i5;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i5) == 0) {
                                                                objProcessValue = "";
                                                            } else {
                                                                objProcessValue = "";
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111117 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111118 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (Number.class.isAssignableFrom(cls3)) {
                                                            i4 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                            int i1114 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i4) == 0) {
                                                                objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                            } else {
                                                                objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111119 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1111111110 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (Collection.class.isAssignableFrom(cls3)) {
                                                            i3 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                            int i1115 = SerializerFeature.WriteMapNullValue.mask | i3;
                                                            if (!zIsWriteAsArray) {
                                                            }
                                                            if ((iM15of & i3) == 0) {
                                                                objProcessValue = Collections.emptyList();
                                                            } else {
                                                                objProcessValue = Collections.emptyList();
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1111111111 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1111111112 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (zIsWriteAsArray) {
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1111111113 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation1111111114 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        } else if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation1111111115 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation1111111116 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        c4 = ',';
                                                        z5 = true;
                                                    } else if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation1111111117 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation1111111118 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                }
                                                fieldSerializer = fieldSerializer2;
                                            }
                                            propertyValueDirect = null;
                                            if (apply(jSONSerializer, obj4, str2, propertyValueDirect)) {
                                                i2 = i7;
                                                z6 = z10;
                                                z5 = z9;
                                                c = c6;
                                                c4 = ',';
                                            } else {
                                                if (cls3 == String.class) {
                                                    if ("trim".equals(fieldInfo2.format)) {
                                                        propertyValueDirect = ((String) propertyValueDirect).trim();
                                                    }
                                                }
                                                strProcessKey = processKey(jSONSerializer, obj4, str2, propertyValueDirect);
                                                i2 = i7;
                                                z4 = z10;
                                                c = c6;
                                                objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect);
                                                if (objProcessValue == null) {
                                                    iM15of = fieldInfo2.serialzeFeatures;
                                                    if (this.beanInfo.jsonType != null) {
                                                        iM15of |= SerializerFeature.m15of(this.beanInfo.jsonType.serialzeFeatures());
                                                    }
                                                    if (cls3 == Boolean.class) {
                                                        i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                        int i1116 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                        if (!zIsWriteAsArray) {
                                                        }
                                                        if ((iM15of & i6) == 0) {
                                                            objProcessValue = Boolean.valueOf(z4);
                                                        } else {
                                                            objProcessValue = Boolean.valueOf(z4);
                                                        }
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation1111111119 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11111111110 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else if (cls3 == String.class) {
                                                        i5 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                        int i1117 = SerializerFeature.WriteMapNullValue.mask | i5;
                                                        if (!zIsWriteAsArray) {
                                                        }
                                                        if ((iM15of & i5) == 0) {
                                                            objProcessValue = "";
                                                        } else {
                                                            objProcessValue = "";
                                                        }
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11111111111 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11111111112 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else if (Number.class.isAssignableFrom(cls3)) {
                                                        i4 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                        int i1118 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                        if (!zIsWriteAsArray) {
                                                        }
                                                        if ((iM15of & i4) == 0) {
                                                            objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                        } else {
                                                            objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                        }
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11111111113 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11111111114 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else if (Collection.class.isAssignableFrom(cls3)) {
                                                        i3 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                        int i1119 = SerializerFeature.WriteMapNullValue.mask | i3;
                                                        if (!zIsWriteAsArray) {
                                                        }
                                                        if ((iM15of & i3) == 0) {
                                                            objProcessValue = Collections.emptyList();
                                                        } else {
                                                            objProcessValue = Collections.emptyList();
                                                        }
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11111111115 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11111111116 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else if (zIsWriteAsArray) {
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11111111117 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation11111111118 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    } else if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation11111111119 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation111111111110 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    c4 = ',';
                                                    z5 = true;
                                                } else if (objProcessValue != null) {
                                                    if (!z13) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c4 = ',';
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c4 = ',';
                                                    }
                                                    if (strProcessKey != str2) {
                                                        if (zIsWriteAsArray) {
                                                            z5 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z5 = true;
                                                        }
                                                        jSONSerializer.write(objProcessValue);
                                                    } else {
                                                        z5 = true;
                                                        if (propertyValueDirect != objProcessValue) {
                                                            if (!zIsWriteAsArray) {
                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            if (zIsWriteAsArray) {
                                                                z6 = z4 ? 1 : 0;
                                                            } else {
                                                                z6 = z4 ? 1 : 0;
                                                            }
                                                            if (!zIsWriteAsArray) {
                                                                JSONField annotation111111111111 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                            } else {
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            }
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    if (fieldInfo2.unwrapped) {
                                                        z7 = z6 ? 1 : 0;
                                                    } else {
                                                        z7 = z6 ? 1 : 0;
                                                    }
                                                    if (!z7) {
                                                        z13 = z5;
                                                    }
                                                } else {
                                                    if (!z13) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c4 = ',';
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c4 = ',';
                                                    }
                                                    if (strProcessKey != str2) {
                                                        if (zIsWriteAsArray) {
                                                            z5 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z5 = true;
                                                        }
                                                        jSONSerializer.write(objProcessValue);
                                                    } else {
                                                        z5 = true;
                                                        if (propertyValueDirect != objProcessValue) {
                                                            if (!zIsWriteAsArray) {
                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            if (zIsWriteAsArray) {
                                                                z6 = z4 ? 1 : 0;
                                                            } else {
                                                                z6 = z4 ? 1 : 0;
                                                            }
                                                            if (!zIsWriteAsArray) {
                                                                JSONField annotation111111111112 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                            } else {
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            }
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    if (fieldInfo2.unwrapped) {
                                                        z7 = z6 ? 1 : 0;
                                                    } else {
                                                        z7 = z6 ? 1 : 0;
                                                    }
                                                    if (!z7) {
                                                        z13 = z5;
                                                    }
                                                }
                                            }
                                            fieldSerializer = fieldSerializer2;
                                        }
                                        i2 = i7;
                                        z6 = z10;
                                        z5 = z9;
                                        c = c6;
                                        c4 = ',';
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    obj3 = obj4;
                                    serialContext = serialContext2;
                                    exc = e;
                                    if (obj3 != null) {
                                    }
                                    if (obj2 != null) {
                                        str = str + ", fieldName : " + obj2;
                                    } else if (fieldSerializer != null) {
                                        fieldInfo = fieldSerializer.fieldInfo;
                                        if (fieldInfo.method != null) {
                                            str = str + ", method : " + fieldInfo.method.getName();
                                        } else {
                                            str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                                        }
                                    }
                                    if (exc.getMessage() != null) {
                                        str = str + ", " + exc.getMessage();
                                    }
                                    if (exc instanceof InvocationTargetException) {
                                    }
                                    if (cause == null) {
                                        th = exc;
                                    } else {
                                        th = cause;
                                    }
                                    throw new JSONException(str, th);
                                }
                            } else if (zIsEnabled3 || field != null) {
                                if (!applyName(jSONSerializer, obj4, str2) && applyLabel(jSONSerializer, fieldInfo2.label)) {
                                    z3 = z10;
                                } else if (zIsWriteAsArray) {
                                    z3 = z9;
                                } else {
                                    i2 = i7;
                                    z6 = z10;
                                    z5 = z9;
                                    c = c6;
                                    c4 = ',';
                                }
                                if (this.beanInfo.typeKey == null && str2.equals(this.beanInfo.typeKey) && jSONSerializer.isWriteClassName(type2, obj4)) {
                                    i2 = i7;
                                    z6 = z10;
                                    z5 = z9;
                                    c = c6;
                                    c4 = ',';
                                } else {
                                    try {
                                        if (z3) {
                                            fieldSerializer2 = fieldSerializer;
                                        } else {
                                            try {
                                                propertyValueDirect = fieldSerializer3.getPropertyValueDirect(obj4);
                                                fieldSerializer2 = fieldSerializer;
                                            } catch (InvocationTargetException e3) {
                                                try {
                                                    if (!serializeWriter.isEnabled(SerializerFeature.IgnoreErrorGetter)) {
                                                        throw e3;
                                                    }
                                                    fieldSerializer2 = fieldSerializer3;
                                                    propertyValueDirect = null;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    obj3 = obj;
                                                    fieldSerializer = fieldSerializer3;
                                                    serialContext = serialContext2;
                                                    exc = e;
                                                    str = obj3 != null ? "write javaBean error, fastjson version 1.2.49, class " + obj.getClass().getName() : "write javaBean error, fastjson version 1.2.49";
                                                    if (obj2 != null) {
                                                        str = str + ", fieldName : " + obj2;
                                                    } else if (fieldSerializer != null) {
                                                        fieldInfo = fieldSerializer.fieldInfo;
                                                        if (fieldInfo.method != null) {
                                                            str = str + ", method : " + fieldInfo.method.getName();
                                                        } else {
                                                            str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                                                        }
                                                    }
                                                    if (exc.getMessage() != null) {
                                                        str = str + ", " + exc.getMessage();
                                                    }
                                                    if (exc instanceof InvocationTargetException) {
                                                    }
                                                    if (cause == null) {
                                                        th = exc;
                                                    } else {
                                                        th = cause;
                                                    }
                                                    throw new JSONException(str, th);
                                                }
                                                if (obj3 != null) {
                                                }
                                                if (obj2 != null) {
                                                    str = str + ", fieldName : " + obj2;
                                                } else if (fieldSerializer != null && fieldSerializer.fieldInfo != null) {
                                                    fieldInfo = fieldSerializer.fieldInfo;
                                                    if (fieldInfo.method != null) {
                                                        str = str + ", method : " + fieldInfo.method.getName();
                                                    } else {
                                                        str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                                                    }
                                                }
                                                if (exc.getMessage() != null) {
                                                    str = str + ", " + exc.getMessage();
                                                }
                                                if (exc instanceof InvocationTargetException) {
                                                }
                                                if (cause == null) {
                                                    th = exc;
                                                } else {
                                                    th = cause;
                                                }
                                                throw new JSONException(str, th);
                                            }
                                            if (apply(jSONSerializer, obj4, str2, propertyValueDirect)) {
                                                i2 = i7;
                                                z6 = z10;
                                                z5 = z9;
                                                c = c6;
                                                c4 = ',';
                                            } else {
                                                if (cls3 == String.class) {
                                                    try {
                                                        if ("trim".equals(fieldInfo2.format) && propertyValueDirect != null) {
                                                            propertyValueDirect = ((String) propertyValueDirect).trim();
                                                        }
                                                    } catch (Exception e5) {
                                                        obj3 = obj4;
                                                        exc3 = e5;
                                                        serialContext = serialContext2;
                                                        fieldSerializer = fieldSerializer2;
                                                        exc = exc3;
                                                        if (obj3 != null) {
                                                        }
                                                        if (obj2 != null) {
                                                            str = str + ", fieldName : " + obj2;
                                                        } else if (fieldSerializer != null) {
                                                            fieldInfo = fieldSerializer.fieldInfo;
                                                            if (fieldInfo.method != null) {
                                                                str = str + ", method : " + fieldInfo.method.getName();
                                                            } else {
                                                                str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                                                            }
                                                        }
                                                        if (exc.getMessage() != null) {
                                                            str = str + ", " + exc.getMessage();
                                                        }
                                                        if (exc instanceof InvocationTargetException) {
                                                        }
                                                        if (cause == null) {
                                                            th = exc;
                                                        } else {
                                                            th = cause;
                                                        }
                                                        throw new JSONException(str, th);
                                                    }
                                                }
                                                strProcessKey = processKey(jSONSerializer, obj4, str2, propertyValueDirect);
                                                i2 = i7;
                                                z4 = z10;
                                                c = c6;
                                                objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect);
                                                if (objProcessValue == null) {
                                                    iM15of = fieldInfo2.serialzeFeatures;
                                                    if (this.beanInfo.jsonType != null) {
                                                        iM15of |= SerializerFeature.m15of(this.beanInfo.jsonType.serialzeFeatures());
                                                    }
                                                    if (cls3 == Boolean.class) {
                                                        i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                        int i11110 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                        if (!zIsWriteAsArray || (iM15of & i11110) != 0 || (i11110 & serializeWriter.features) != 0) {
                                                            if ((iM15of & i6) == 0 || (serializeWriter.features & i6) != 0) {
                                                                objProcessValue = Boolean.valueOf(z4);
                                                            }
                                                            if (objProcessValue != null || ((!serializeWriter.notWriteDefaultValue && (fieldInfo2.serialzeFeatures & SerializerFeature.NotWriteDefaultValue.mask) == 0 && (this.beanInfo.features & SerializerFeature.NotWriteDefaultValue.mask) == 0) || (((cls = fieldInfo2.fieldClass) != Byte.TYPE || !(objProcessValue instanceof Byte) || ((Byte) objProcessValue).byteValue() != 0) && ((cls != Short.TYPE || !(objProcessValue instanceof Short) || ((Short) objProcessValue).shortValue() != 0) && ((cls != Integer.TYPE || !(objProcessValue instanceof Integer) || ((Integer) objProcessValue).intValue() != 0) && ((cls != Long.TYPE || !(objProcessValue instanceof Long) || ((Long) objProcessValue).longValue() != 0) && ((cls != Float.TYPE || !(objProcessValue instanceof Float) || ((Float) objProcessValue).floatValue() != 0.0f) && ((cls != Double.TYPE || !(objProcessValue instanceof Double) || ((Double) objProcessValue).doubleValue() != 0.0d) && (cls != Boolean.TYPE || !(objProcessValue instanceof Boolean) || ((Boolean) objProcessValue).booleanValue()))))))))) {
                                                                if (!z13) {
                                                                    c4 = ',';
                                                                } else if (fieldInfo2.unwrapped || !(objProcessValue instanceof Map) || ((Map) objProcessValue).size() != 0) {
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray || (!zIsEnabled && fieldInfo2.unwrapped)) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else if (z11) {
                                                                            char[] cArr = fieldInfo2.name_chars;
                                                                            int length = fieldInfo2.name_chars.length;
                                                                            z6 = z4 ? 1 : 0;
                                                                            serializeWriter.write(cArr, z6 ? 1 : 0, length);
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111111113 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class || !(annotation111111111113 == null || annotation111111111113.serializeUsing() == Void.class)) {
                                                                                if (!fieldInfo2.unwrapped && (objProcessValue instanceof Map) && ((Map) objProcessValue).size() == 0) {
                                                                                    z13 = z6 ? 1 : 0;
                                                                                } else {
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else if (objProcessValue == null) {
                                                                                if ((serializeWriter.features & SerializerFeature.WriteNullStringAsEmpty.mask) != 0 || (fieldSerializer3.features & SerializerFeature.WriteNullStringAsEmpty.mask) != 0) {
                                                                                    serializeWriter.writeString("");
                                                                                } else {
                                                                                    serializeWriter.writeNull();
                                                                                }
                                                                            } else {
                                                                                String str3 = (String) objProcessValue;
                                                                                if (serializeWriter.useSingleQuotes) {
                                                                                    serializeWriter.writeStringWithSingleQuote(str3);
                                                                                } else {
                                                                                    serializeWriter.writeStringWithDoubleQuote(str3, z6 ? (char) 1 : (char) 0);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped || !(objProcessValue instanceof Map)) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            Map map = (Map) objProcessValue;
                                                                            if (map.size() != 0) {
                                                                                if (!jSONSerializer.isEnabled(SerializerFeature.WriteMapNullValue)) {
                                                                                    Iterator it = map.values().iterator();
                                                                                    while (true) {
                                                                                        if (!it.hasNext()) {
                                                                                            z8 = z6 ? 1 : 0;
                                                                                            break;
                                                                                        } else if (it.next() != null) {
                                                                                            z8 = z5;
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    if (!z8) {
                                                                                    }
                                                                                }
                                                                                z7 = z6 ? 1 : 0;
                                                                            }
                                                                            z7 = z5;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                    } else if (cls3 == String.class) {
                                                        i5 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                        int i11111 = SerializerFeature.WriteMapNullValue.mask | i5;
                                                        if (!zIsWriteAsArray || (iM15of & i11111) != 0 || (i11111 & serializeWriter.features) != 0) {
                                                            if ((iM15of & i5) == 0 || (serializeWriter.features & i5) != 0) {
                                                                objProcessValue = "";
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111111114 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111111115 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                    } else if (Number.class.isAssignableFrom(cls3)) {
                                                        i4 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                        int i11112 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                        if (!zIsWriteAsArray || (iM15of & i11112) != 0 || (i11112 & serializeWriter.features) != 0) {
                                                            if ((iM15of & i4) == 0 || (serializeWriter.features & i4) != 0) {
                                                                objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111111116 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111111117 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                    } else if (Collection.class.isAssignableFrom(cls3)) {
                                                        i3 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                        int i11113 = SerializerFeature.WriteMapNullValue.mask | i3;
                                                        if (!zIsWriteAsArray || (iM15of & i11113) != 0 || (i11113 & serializeWriter.features) != 0) {
                                                            if ((iM15of & i3) == 0 || (serializeWriter.features & i3) != 0) {
                                                                objProcessValue = Collections.emptyList();
                                                            }
                                                            if (objProcessValue != null) {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111111118 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            } else {
                                                                if (!z13) {
                                                                    if (fieldInfo2.unwrapped) {
                                                                    }
                                                                    c4 = ',';
                                                                    serializeWriter.write(44);
                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                        jSONSerializer.println();
                                                                    }
                                                                } else {
                                                                    c4 = ',';
                                                                }
                                                                if (strProcessKey != str2) {
                                                                    if (zIsWriteAsArray) {
                                                                        z5 = true;
                                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    z5 = true;
                                                                    if (propertyValueDirect != objProcessValue) {
                                                                        if (!zIsWriteAsArray) {
                                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        if (zIsWriteAsArray) {
                                                                            z6 = z4 ? 1 : 0;
                                                                        } else {
                                                                            z6 = z4 ? 1 : 0;
                                                                        }
                                                                        if (!zIsWriteAsArray) {
                                                                            JSONField annotation111111111119 = fieldInfo2.getAnnotation();
                                                                            if (cls3 == String.class) {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            } else {
                                                                                if (!fieldInfo2.unwrapped) {
                                                                                }
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                        } else {
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                        if (fieldInfo2.unwrapped) {
                                                                            z7 = z6 ? 1 : 0;
                                                                        } else {
                                                                            z7 = z6 ? 1 : 0;
                                                                        }
                                                                        if (!z7) {
                                                                            z13 = z5;
                                                                        }
                                                                    }
                                                                }
                                                                z6 = z4 ? 1 : 0;
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                    } else if (zIsWriteAsArray || fieldSerializer3.writeNull || serializeWriter.isEnabled(SerializerFeature.WriteMapNullValue.mask)) {
                                                        if (objProcessValue != null) {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation1111111111110 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        } else {
                                                            if (!z13) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c4 = ',';
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c4 = ',';
                                                            }
                                                            if (strProcessKey != str2) {
                                                                if (zIsWriteAsArray) {
                                                                    z5 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                z5 = true;
                                                                if (propertyValueDirect != objProcessValue) {
                                                                    if (!zIsWriteAsArray) {
                                                                        fieldSerializer3.writePrefix(jSONSerializer);
                                                                    }
                                                                    jSONSerializer.write(objProcessValue);
                                                                } else {
                                                                    if (zIsWriteAsArray) {
                                                                        z6 = z4 ? 1 : 0;
                                                                    } else {
                                                                        z6 = z4 ? 1 : 0;
                                                                    }
                                                                    if (!zIsWriteAsArray) {
                                                                        JSONField annotation1111111111111 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                    if (fieldInfo2.unwrapped) {
                                                                        z7 = z6 ? 1 : 0;
                                                                    } else {
                                                                        z7 = z6 ? 1 : 0;
                                                                    }
                                                                    if (!z7) {
                                                                        z13 = z5;
                                                                    }
                                                                }
                                                            }
                                                            z6 = z4 ? 1 : 0;
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    c4 = ',';
                                                    z5 = true;
                                                } else if (objProcessValue != null) {
                                                    if (!z13) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c4 = ',';
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c4 = ',';
                                                    }
                                                    if (strProcessKey != str2) {
                                                        if (zIsWriteAsArray) {
                                                            z5 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z5 = true;
                                                        }
                                                        jSONSerializer.write(objProcessValue);
                                                    } else {
                                                        z5 = true;
                                                        if (propertyValueDirect != objProcessValue) {
                                                            if (!zIsWriteAsArray) {
                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            if (zIsWriteAsArray) {
                                                                z6 = z4 ? 1 : 0;
                                                            } else {
                                                                z6 = z4 ? 1 : 0;
                                                            }
                                                            if (!zIsWriteAsArray) {
                                                                JSONField annotation1111111111112 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                            } else {
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            }
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    if (fieldInfo2.unwrapped) {
                                                        z7 = z6 ? 1 : 0;
                                                    } else {
                                                        z7 = z6 ? 1 : 0;
                                                    }
                                                    if (!z7) {
                                                        z13 = z5;
                                                    }
                                                } else {
                                                    if (!z13) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c4 = ',';
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c4 = ',';
                                                    }
                                                    if (strProcessKey != str2) {
                                                        if (zIsWriteAsArray) {
                                                            z5 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z5 = true;
                                                        }
                                                        jSONSerializer.write(objProcessValue);
                                                    } else {
                                                        z5 = true;
                                                        if (propertyValueDirect != objProcessValue) {
                                                            if (!zIsWriteAsArray) {
                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            if (zIsWriteAsArray) {
                                                                z6 = z4 ? 1 : 0;
                                                            } else {
                                                                z6 = z4 ? 1 : 0;
                                                            }
                                                            if (!zIsWriteAsArray) {
                                                                JSONField annotation1111111111113 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                            } else {
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            }
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    if (fieldInfo2.unwrapped) {
                                                        z7 = z6 ? 1 : 0;
                                                    } else {
                                                        z7 = z6 ? 1 : 0;
                                                    }
                                                    if (!z7) {
                                                        z13 = z5;
                                                    }
                                                }
                                            }
                                            fieldSerializer = fieldSerializer2;
                                        }
                                        if (apply(jSONSerializer, obj4, str2, propertyValueDirect)) {
                                            i2 = i7;
                                            z6 = z10;
                                            z5 = z9;
                                            c = c6;
                                            c4 = ',';
                                        } else {
                                            if (cls3 == String.class) {
                                                if ("trim".equals(fieldInfo2.format)) {
                                                    propertyValueDirect = ((String) propertyValueDirect).trim();
                                                }
                                            }
                                            strProcessKey = processKey(jSONSerializer, obj4, str2, propertyValueDirect);
                                            i2 = i7;
                                            z4 = z10;
                                            c = c6;
                                            objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect);
                                            if (objProcessValue == null) {
                                                iM15of = fieldInfo2.serialzeFeatures;
                                                if (this.beanInfo.jsonType != null) {
                                                    iM15of |= SerializerFeature.m15of(this.beanInfo.jsonType.serialzeFeatures());
                                                }
                                                if (cls3 == Boolean.class) {
                                                    i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                    int i11114 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                    if (!zIsWriteAsArray) {
                                                    }
                                                    if ((iM15of & i6) == 0) {
                                                        objProcessValue = Boolean.valueOf(z4);
                                                    } else {
                                                        objProcessValue = Boolean.valueOf(z4);
                                                    }
                                                    if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation1111111111114 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation1111111111115 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                } else if (cls3 == String.class) {
                                                    i5 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                    int i11115 = SerializerFeature.WriteMapNullValue.mask | i5;
                                                    if (!zIsWriteAsArray) {
                                                    }
                                                    if ((iM15of & i5) == 0) {
                                                        objProcessValue = "";
                                                    } else {
                                                        objProcessValue = "";
                                                    }
                                                    if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation1111111111116 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation1111111111117 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                } else if (Number.class.isAssignableFrom(cls3)) {
                                                    i4 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                    int i11116 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                    if (!zIsWriteAsArray) {
                                                    }
                                                    if ((iM15of & i4) == 0) {
                                                        objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                    } else {
                                                        objProcessValue = Integer.valueOf(z4 ? 1 : 0);
                                                    }
                                                    if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation1111111111118 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation1111111111119 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                } else if (Collection.class.isAssignableFrom(cls3)) {
                                                    i3 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                    int i11117 = SerializerFeature.WriteMapNullValue.mask | i3;
                                                    if (!zIsWriteAsArray) {
                                                    }
                                                    if ((iM15of & i3) == 0) {
                                                        objProcessValue = Collections.emptyList();
                                                    } else {
                                                        objProcessValue = Collections.emptyList();
                                                    }
                                                    if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation11111111111110 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation11111111111111 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                } else if (zIsWriteAsArray) {
                                                    if (objProcessValue != null) {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation11111111111112 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    } else {
                                                        if (!z13) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c4 = ',';
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c4 = ',';
                                                        }
                                                        if (strProcessKey != str2) {
                                                            if (zIsWriteAsArray) {
                                                                z5 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z5 = true;
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            z5 = true;
                                                            if (propertyValueDirect != objProcessValue) {
                                                                if (!zIsWriteAsArray) {
                                                                    fieldSerializer3.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objProcessValue);
                                                            } else {
                                                                if (zIsWriteAsArray) {
                                                                    z6 = z4 ? 1 : 0;
                                                                } else {
                                                                    z6 = z4 ? 1 : 0;
                                                                }
                                                                if (!zIsWriteAsArray) {
                                                                    JSONField annotation11111111111113 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                                if (fieldInfo2.unwrapped) {
                                                                    z7 = z6 ? 1 : 0;
                                                                } else {
                                                                    z7 = z6 ? 1 : 0;
                                                                }
                                                                if (!z7) {
                                                                    z13 = z5;
                                                                }
                                                            }
                                                        }
                                                        z6 = z4 ? 1 : 0;
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                } else if (objProcessValue != null) {
                                                    if (!z13) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c4 = ',';
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c4 = ',';
                                                    }
                                                    if (strProcessKey != str2) {
                                                        if (zIsWriteAsArray) {
                                                            z5 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z5 = true;
                                                        }
                                                        jSONSerializer.write(objProcessValue);
                                                    } else {
                                                        z5 = true;
                                                        if (propertyValueDirect != objProcessValue) {
                                                            if (!zIsWriteAsArray) {
                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            if (zIsWriteAsArray) {
                                                                z6 = z4 ? 1 : 0;
                                                            } else {
                                                                z6 = z4 ? 1 : 0;
                                                            }
                                                            if (!zIsWriteAsArray) {
                                                                JSONField annotation11111111111114 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                            } else {
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            }
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    if (fieldInfo2.unwrapped) {
                                                        z7 = z6 ? 1 : 0;
                                                    } else {
                                                        z7 = z6 ? 1 : 0;
                                                    }
                                                    if (!z7) {
                                                        z13 = z5;
                                                    }
                                                } else {
                                                    if (!z13) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c4 = ',';
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c4 = ',';
                                                    }
                                                    if (strProcessKey != str2) {
                                                        if (zIsWriteAsArray) {
                                                            z5 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z5 = true;
                                                        }
                                                        jSONSerializer.write(objProcessValue);
                                                    } else {
                                                        z5 = true;
                                                        if (propertyValueDirect != objProcessValue) {
                                                            if (!zIsWriteAsArray) {
                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objProcessValue);
                                                        } else {
                                                            if (zIsWriteAsArray) {
                                                                z6 = z4 ? 1 : 0;
                                                            } else {
                                                                z6 = z4 ? 1 : 0;
                                                            }
                                                            if (!zIsWriteAsArray) {
                                                                JSONField annotation11111111111115 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                }
                                                            } else {
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            }
                                                            if (fieldInfo2.unwrapped) {
                                                                z7 = z6 ? 1 : 0;
                                                            } else {
                                                                z7 = z6 ? 1 : 0;
                                                            }
                                                            if (!z7) {
                                                                z13 = z5;
                                                            }
                                                        }
                                                    }
                                                    z6 = z4 ? 1 : 0;
                                                    if (fieldInfo2.unwrapped) {
                                                        z7 = z6 ? 1 : 0;
                                                    } else {
                                                        z7 = z6 ? 1 : 0;
                                                    }
                                                    if (!z7) {
                                                        z13 = z5;
                                                    }
                                                }
                                                z6 = z4 ? 1 : 0;
                                                c4 = ',';
                                                z5 = true;
                                            } else if (objProcessValue != null) {
                                                if (!z13) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c4 = ',';
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c4 = ',';
                                                }
                                                if (strProcessKey != str2) {
                                                    if (zIsWriteAsArray) {
                                                        z5 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z5 = true;
                                                    }
                                                    jSONSerializer.write(objProcessValue);
                                                } else {
                                                    z5 = true;
                                                    if (propertyValueDirect != objProcessValue) {
                                                        if (!zIsWriteAsArray) {
                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objProcessValue);
                                                    } else {
                                                        if (zIsWriteAsArray) {
                                                            z6 = z4 ? 1 : 0;
                                                        } else {
                                                            z6 = z4 ? 1 : 0;
                                                        }
                                                        if (!zIsWriteAsArray) {
                                                            JSONField annotation11111111111116 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            }
                                                        } else {
                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                        }
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                }
                                                z6 = z4 ? 1 : 0;
                                                if (fieldInfo2.unwrapped) {
                                                    z7 = z6 ? 1 : 0;
                                                } else {
                                                    z7 = z6 ? 1 : 0;
                                                }
                                                if (!z7) {
                                                    z13 = z5;
                                                }
                                            } else {
                                                if (!z13) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c4 = ',';
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c4 = ',';
                                                }
                                                if (strProcessKey != str2) {
                                                    if (zIsWriteAsArray) {
                                                        z5 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z5 = true;
                                                    }
                                                    jSONSerializer.write(objProcessValue);
                                                } else {
                                                    z5 = true;
                                                    if (propertyValueDirect != objProcessValue) {
                                                        if (!zIsWriteAsArray) {
                                                            fieldSerializer3.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objProcessValue);
                                                    } else {
                                                        if (zIsWriteAsArray) {
                                                            z6 = z4 ? 1 : 0;
                                                        } else {
                                                            z6 = z4 ? 1 : 0;
                                                        }
                                                        if (!zIsWriteAsArray) {
                                                            JSONField annotation11111111111117 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                            }
                                                        } else {
                                                            fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                        }
                                                        if (fieldInfo2.unwrapped) {
                                                            z7 = z6 ? 1 : 0;
                                                        } else {
                                                            z7 = z6 ? 1 : 0;
                                                        }
                                                        if (!z7) {
                                                            z13 = z5;
                                                        }
                                                    }
                                                }
                                                z6 = z4 ? 1 : 0;
                                                if (fieldInfo2.unwrapped) {
                                                    z7 = z6 ? 1 : 0;
                                                } else {
                                                    z7 = z6 ? 1 : 0;
                                                }
                                                if (!z7) {
                                                    z13 = z5;
                                                }
                                            }
                                        }
                                        fieldSerializer = fieldSerializer2;
                                    } catch (Exception e6) {
                                        obj3 = obj;
                                        exc3 = e6;
                                    }
                                    propertyValueDirect = null;
                                }
                            } else {
                                i2 = i7;
                                z6 = z10;
                                z5 = z9;
                                c = c6;
                                c4 = ',';
                            }
                            i7 = i2 + 1;
                            obj4 = obj;
                            type2 = type;
                            z9 = z5;
                            z10 = z6;
                            serialContext3 = serialContext2;
                            fieldSerializerArr2 = fieldSerializerArr3;
                            c3 = c;
                        } catch (Throwable th4) {
                            th = th4;
                            serialContext = serialContext2;
                            jSONSerializer.context = serialContext;
                            throw th;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        obj3 = obj;
                    }
                } catch (Exception e8) {
                    obj3 = obj;
                    exc2 = e8;
                    serialContext = serialContext3;
                    exc = exc2;
                    if (obj3 != null) {
                    }
                    if (obj2 != null) {
                        str = str + ", fieldName : " + obj2;
                    } else if (fieldSerializer != null) {
                        fieldInfo = fieldSerializer.fieldInfo;
                        if (fieldInfo.method != null) {
                            str = str + ", method : " + fieldInfo.method.getName();
                        } else {
                            str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                        }
                    }
                    if (exc.getMessage() != null) {
                        str = str + ", " + exc.getMessage();
                    }
                    if (exc instanceof InvocationTargetException) {
                    }
                    if (cause == null) {
                        th = exc;
                    } else {
                        th = cause;
                    }
                    throw new JSONException(str, th);
                }
            } catch (Exception e9) {
                obj3 = obj4;
                exc2 = e9;
            }
        }
        char c7 = c3;
        FieldSerializer[] fieldSerializerArr4 = fieldSerializerArr2;
        serialContext2 = serialContext3;
        obj3 = obj;
        try {
            writeAfter(jSONSerializer, obj3, z13 ? c4 : z10 ? 1 : 0);
            if (fieldSerializerArr4.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                jSONSerializer.decrementIdent();
                jSONSerializer.println();
            }
            if (!z) {
                serializeWriter.append(c7);
            }
            jSONSerializer.context = serialContext2;
        } catch (Exception e10) {
            e = e10;
            serialContext = serialContext2;
            exc = e;
            if (obj3 != null) {
            }
            if (obj2 != null) {
                str = str + ", fieldName : " + obj2;
            } else if (fieldSerializer != null) {
                fieldInfo = fieldSerializer.fieldInfo;
                if (fieldInfo.method != null) {
                    str = str + ", method : " + fieldInfo.method.getName();
                } else {
                    str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                }
            }
            if (exc.getMessage() != null) {
                str = str + ", " + exc.getMessage();
            }
            if (exc instanceof InvocationTargetException) {
            }
            if (cause == null) {
                th = exc;
            } else {
                th = cause;
            }
            throw new JSONException(str, th);
        }
    }

    protected void writeClassName(JSONSerializer jSONSerializer, String str, Object obj) {
        if (str == null) {
            str = jSONSerializer.config.typeKey;
        }
        jSONSerializer.out.writeFieldName(str, false);
        String name = this.beanInfo.typeName;
        if (name == null) {
            Class<?> superclass = obj.getClass();
            if (TypeUtils.isProxy(superclass)) {
                superclass = superclass.getSuperclass();
            }
            name = superclass.getName();
        }
        jSONSerializer.write(name);
    }

    public boolean writeReference(JSONSerializer jSONSerializer, Object obj, int i) {
        SerialContext serialContext = jSONSerializer.context;
        int i2 = SerializerFeature.DisableCircularReferenceDetect.mask;
        if (serialContext == null || (serialContext.features & i2) != 0 || (i & i2) != 0 || jSONSerializer.references == null || !jSONSerializer.references.containsKey(obj)) {
            return false;
        }
        jSONSerializer.writeReference(obj);
        return true;
    }

    protected boolean isWriteAsArray(JSONSerializer jSONSerializer) {
        return isWriteAsArray(jSONSerializer, 0);
    }

    protected boolean isWriteAsArray(JSONSerializer jSONSerializer, int i) {
        int i2 = SerializerFeature.BeanToArray.mask;
        return ((this.beanInfo.features & i2) == 0 && !jSONSerializer.out.beanToArray && (i & i2) == 0) ? false : true;
    }

    public Object getFieldValue(Object obj, String str) {
        FieldSerializer fieldSerializer = getFieldSerializer(str);
        if (fieldSerializer == null) {
            throw new JSONException("field not found. " + str);
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            throw new JSONException("getFieldValue error." + str, e);
        } catch (InvocationTargetException e2) {
            throw new JSONException("getFieldValue error." + str, e2);
        }
    }

    public Object getFieldValue(Object obj, String str, long j, boolean z) {
        FieldSerializer fieldSerializer = getFieldSerializer(j);
        if (fieldSerializer == null) {
            if (z) {
                throw new JSONException("field not found. " + str);
            }
            return null;
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            throw new JSONException("getFieldValue error." + str, e);
        } catch (InvocationTargetException e2) {
            throw new JSONException("getFieldValue error." + str, e2);
        }
    }

    public FieldSerializer getFieldSerializer(String str) {
        if (str == null) {
            return null;
        }
        int i = 0;
        int length = this.sortedGetters.length - 1;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.sortedGetters[i2].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return this.sortedGetters[i2];
                }
                length = i2 - 1;
            }
        }
        return null;
    }

    public FieldSerializer getFieldSerializer(long j) {
        PropertyNamingStrategy[] propertyNamingStrategyArrValues;
        int iBinarySearch;
        if (this.hashArray == null) {
            propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            long[] jArr = new long[this.sortedGetters.length * propertyNamingStrategyArrValues.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr = this.sortedGetters;
                if (i >= fieldSerializerArr.length) {
                    break;
                }
                String str = fieldSerializerArr[i].fieldInfo.name;
                jArr[i2] = TypeUtils.fnv1a_64(str);
                i2++;
                for (PropertyNamingStrategy propertyNamingStrategy : propertyNamingStrategyArrValues) {
                    String strTranslate = propertyNamingStrategy.translate(str);
                    if (!str.equals(strTranslate)) {
                        jArr[i2] = TypeUtils.fnv1a_64(strTranslate);
                        i2++;
                    }
                }
                i++;
            }
            Arrays.sort(jArr, 0, i2);
            this.hashArray = new long[i2];
            System.arraycopy(jArr, 0, this.hashArray, 0, i2);
        } else {
            propertyNamingStrategyArrValues = null;
        }
        int iBinarySearch2 = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch2 < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            if (propertyNamingStrategyArrValues == null) {
                propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            }
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            int i3 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                if (i3 >= fieldSerializerArr2.length) {
                    break;
                }
                String str2 = fieldSerializerArr2[i3].fieldInfo.name;
                int iBinarySearch3 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(str2));
                if (iBinarySearch3 >= 0) {
                    sArr[iBinarySearch3] = (short) i3;
                }
                for (PropertyNamingStrategy propertyNamingStrategy2 : propertyNamingStrategyArrValues) {
                    String strTranslate2 = propertyNamingStrategy2.translate(str2);
                    if (!str2.equals(strTranslate2) && (iBinarySearch = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(strTranslate2))) >= 0) {
                        sArr[iBinarySearch] = (short) i3;
                    }
                }
                i3++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[iBinarySearch2];
        if (s != -1) {
            return this.sortedGetters[s];
        }
        return null;
    }

    public List<Object> getFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            arrayList.add(fieldSerializer.getPropertyValue(obj));
        }
        return arrayList;
    }

    public List<Object> getObjectFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            Class<?> cls = fieldSerializer.fieldInfo.fieldClass;
            if (!cls.isPrimitive() && !cls.getName().startsWith("java.lang.")) {
                arrayList.add(fieldSerializer.getPropertyValue(obj));
            }
        }
        return arrayList;
    }

    public int getSize(Object obj) throws Exception {
        int i = 0;
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                i++;
            }
        }
        return i;
    }

    public Set<String> getFieldNames(Object obj) throws Exception {
        HashSet hashSet = new HashSet();
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                hashSet.add(fieldSerializer.fieldInfo.name);
            }
        }
        return hashSet;
    }

    public Map<String, Object> getFieldValuesMap(Object obj) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            linkedHashMap.put(fieldSerializer.fieldInfo.name, fieldSerializer.getPropertyValue(obj));
        }
        return linkedHashMap;
    }

    protected BeanContext getBeanContext(int i) {
        return this.sortedGetters[i].fieldContext;
    }

    protected Type getFieldType(int i) {
        return this.sortedGetters[i].fieldInfo.fieldType;
    }

    protected char writeBefore(JSONSerializer jSONSerializer, Object obj, char c) {
        if (jSONSerializer.beforeFilters != null) {
            Iterator<BeforeFilter> it = jSONSerializer.beforeFilters.iterator();
            while (it.hasNext()) {
                c = it.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        if (this.beforeFilters != null) {
            Iterator<BeforeFilter> it2 = this.beforeFilters.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    protected char writeAfter(JSONSerializer jSONSerializer, Object obj, char c) {
        if (jSONSerializer.afterFilters != null) {
            Iterator<AfterFilter> it = jSONSerializer.afterFilters.iterator();
            while (it.hasNext()) {
                c = it.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        if (this.afterFilters != null) {
            Iterator<AfterFilter> it2 = this.afterFilters.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    protected boolean applyLabel(JSONSerializer jSONSerializer, String str) {
        if (jSONSerializer.labelFilters != null) {
            Iterator<LabelFilter> it = jSONSerializer.labelFilters.iterator();
            while (it.hasNext()) {
                if (!it.next().apply(str)) {
                    return false;
                }
            }
        }
        if (this.labelFilters == null) {
            return true;
        }
        Iterator<LabelFilter> it2 = this.labelFilters.iterator();
        while (it2.hasNext()) {
            if (!it2.next().apply(str)) {
                return false;
            }
        }
        return true;
    }
}
