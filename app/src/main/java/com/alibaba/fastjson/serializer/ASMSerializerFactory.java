package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.asm.ClassWriter;
import com.alibaba.fastjson.asm.FieldWriter;
import com.alibaba.fastjson.asm.Label;
import com.alibaba.fastjson.asm.MethodVisitor;
import com.alibaba.fastjson.asm.MethodWriter;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.fastjson.asm.Type;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.ASMClassLoader;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.net.NetConfig;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes.dex */
public class ASMSerializerFactory implements Opcodes {
    static final String JSONSerializer = ASMUtils.type(JSONSerializer.class);
    static final String JavaBeanSerializer;
    static final String JavaBeanSerializer_desc;
    static final String ObjectSerializer;
    static final String ObjectSerializer_desc;
    static final String SerialContext_desc;
    static final String SerializeFilterable_desc;
    static final String SerializeWriter;
    static final String SerializeWriter_desc;
    protected final ASMClassLoader classLoader = new ASMClassLoader();
    private final AtomicLong seed = new AtomicLong();

    static {
        String strType = ASMUtils.type(ObjectSerializer.class);
        ObjectSerializer = strType;
        ObjectSerializer_desc = "L" + strType + ";";
        String strType2 = ASMUtils.type(SerializeWriter.class);
        SerializeWriter = strType2;
        SerializeWriter_desc = "L" + strType2 + ";";
        JavaBeanSerializer = ASMUtils.type(JavaBeanSerializer.class);
        JavaBeanSerializer_desc = "L" + ASMUtils.type(JavaBeanSerializer.class) + ";";
        SerialContext_desc = ASMUtils.desc((Class<?>) SerialContext.class);
        SerializeFilterable_desc = ASMUtils.desc((Class<?>) SerializeFilterable.class);
    }

    static class Context {
        static final int features = 5;
        static int fieldName = 6;
        static final int obj = 2;
        static int original = 7;
        static final int paramFieldName = 3;
        static final int paramFieldType = 4;
        static int processValue = 8;
        static final int serializer = 1;
        private final SerializeBeanInfo beanInfo;
        private final String className;
        private final FieldInfo[] getters;
        private final boolean nonContext;
        private final boolean writeDirect;
        private Map<String, Integer> variants = new HashMap();
        private int variantIndex = 9;

        public Context(FieldInfo[] fieldInfoArr, SerializeBeanInfo serializeBeanInfo, String str, boolean z, boolean z2) {
            this.getters = fieldInfoArr;
            this.className = str;
            this.beanInfo = serializeBeanInfo;
            this.writeDirect = z;
            this.nonContext = z2 || serializeBeanInfo.beanType.isEnum();
        }

        public int var(String str) {
            if (this.variants.get(str) == null) {
                Map<String, Integer> map = this.variants;
                int i = this.variantIndex;
                this.variantIndex = i + 1;
                map.put(str, Integer.valueOf(i));
            }
            return this.variants.get(str).intValue();
        }

        public int var(String str, int i) {
            if (this.variants.get(str) == null) {
                this.variants.put(str, Integer.valueOf(this.variantIndex));
                this.variantIndex += i;
            }
            return this.variants.get(str).intValue();
        }

        public int getFieldOrinal(String str) {
            int length = this.getters.length;
            for (int i = 0; i < length; i++) {
                if (this.getters[i].name.equals(str)) {
                    return i;
                }
            }
            return -1;
        }
    }

    public JavaBeanSerializer createJavaBeanSerializer(SerializeBeanInfo serializeBeanInfo) throws Exception {
        String str;
        String str2;
        boolean z;
        FieldInfo[] fieldInfoArr;
        String str3;
        String str4;
        boolean z2;
        boolean z3;
        String str5;
        boolean z4;
        boolean z5;
        String str6;
        int i;
        char c;
        Class<?> cls = serializeBeanInfo.beanType;
        if (cls.isPrimitive()) {
            throw new JSONException("unsupportd class " + cls.getName());
        }
        JSONType jSONType = (JSONType) TypeUtils.getAnnotation(cls, JSONType.class);
        FieldInfo[] fieldInfoArr2 = serializeBeanInfo.fields;
        for (FieldInfo fieldInfo : fieldInfoArr2) {
            if (fieldInfo.field == null && fieldInfo.method != null && fieldInfo.method.getDeclaringClass().isInterface()) {
                return new JavaBeanSerializer(serializeBeanInfo);
            }
        }
        FieldInfo[] fieldInfoArr3 = serializeBeanInfo.sortedFields;
        boolean z6 = serializeBeanInfo.sortedFields == serializeBeanInfo.fields;
        if (fieldInfoArr3.length > 256) {
            return new JavaBeanSerializer(serializeBeanInfo);
        }
        for (FieldInfo fieldInfo2 : fieldInfoArr3) {
            if (!ASMUtils.checkName(fieldInfo2.getMember().getName())) {
                return new JavaBeanSerializer(serializeBeanInfo);
            }
        }
        String str7 = "ASMSerializer_" + this.seed.incrementAndGet() + "_" + cls.getSimpleName();
        Package r3 = ASMSerializerFactory.class.getPackage();
        if (r3 != null) {
            String name = r3.getName();
            String str8 = name.replace('.', '/') + "/" + str7;
            str = name + LatexConstant.DECIMAL_POINT + str7;
            str2 = str8;
        } else {
            str = str7;
            str2 = str;
        }
        ASMSerializerFactory.class.getPackage().getName();
        ClassWriter classWriter = new ClassWriter();
        classWriter.visit(49, 33, str2, JavaBeanSerializer, new String[]{ObjectSerializer});
        int i2 = 0;
        for (int length = fieldInfoArr3.length; i2 < length; length = length) {
            FieldInfo fieldInfo3 = fieldInfoArr3[i2];
            if (!fieldInfo3.fieldClass.isPrimitive() && fieldInfo3.fieldClass != String.class) {
                new FieldWriter(classWriter, 1, fieldInfo3.name + "_asm_fieldType", "Ljava/lang/reflect/Type;").visitEnd();
                if (List.class.isAssignableFrom(fieldInfo3.fieldClass)) {
                    new FieldWriter(classWriter, 1, fieldInfo3.name + "_asm_list_item_ser_", ObjectSerializer_desc).visitEnd();
                }
                new FieldWriter(classWriter, 1, fieldInfo3.name + "_asm_ser_", ObjectSerializer_desc).visitEnd();
            }
            i2++;
        }
        MethodWriter methodWriter = new MethodWriter(classWriter, 1, "<init>", LatexConstant.Parenthesis_Left + ASMUtils.desc((Class<?>) SerializeBeanInfo.class) + ")V", null, null);
        methodWriter.visitVarInsn(25, 0);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitMethodInsn(Opcodes.INVOKESPECIAL, JavaBeanSerializer, "<init>", LatexConstant.Parenthesis_Left + ASMUtils.desc((Class<?>) SerializeBeanInfo.class) + ")V");
        int i3 = 0;
        while (i3 < fieldInfoArr3.length) {
            FieldInfo fieldInfo4 = fieldInfoArr3[i3];
            if (fieldInfo4.fieldClass.isPrimitive() || fieldInfo4.fieldClass == String.class) {
                classWriter = classWriter;
            } else {
                methodWriter.visitVarInsn(25, 0);
                if (fieldInfo4.method != null) {
                    methodWriter.visitLdcInsn(Type.getType(ASMUtils.desc(fieldInfo4.declaringClass)));
                    methodWriter.visitLdcInsn(fieldInfo4.method.getName());
                    methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, ASMUtils.type(ASMUtils.class), "getMethodType", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Type;");
                } else {
                    methodWriter.visitVarInsn(25, 0);
                    methodWriter.visitLdcInsn(Integer.valueOf(i3));
                    methodWriter.visitMethodInsn(Opcodes.INVOKESPECIAL, JavaBeanSerializer, "getFieldType", "(I)Ljava/lang/reflect/Type;");
                }
                methodWriter.visitFieldInsn(Opcodes.PUTFIELD, str2, fieldInfo4.name + "_asm_fieldType", "Ljava/lang/reflect/Type;");
            }
            i3++;
            classWriter = classWriter;
        }
        ClassWriter classWriter2 = classWriter;
        methodWriter.visitInsn(Opcodes.RETURN);
        methodWriter.visitMaxs(4, 4);
        methodWriter.visitEnd();
        if (jSONType == null) {
            z = false;
            break;
        }
        SerializerFeature[] serializerFeatureArrSerialzeFeatures = jSONType.serialzeFeatures();
        int length2 = serializerFeatureArrSerialzeFeatures.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length2) {
                z = false;
                break;
            }
            if (serializerFeatureArrSerialzeFeatures[i4] == SerializerFeature.DisableCircularReferenceDetect) {
                z = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            fieldInfoArr = fieldInfoArr2;
            if (i5 >= 3) {
                break;
            }
            if (i5 == 0) {
                str5 = "write";
                z5 = z;
                z4 = true;
            } else if (i5 == 1) {
                str5 = "writeNormal";
                z5 = z;
                z4 = false;
            } else {
                str5 = "writeDirectNonContext";
                z4 = true;
                z5 = true;
            }
            ClassWriter classWriter3 = classWriter2;
            String str9 = str;
            String str10 = str2;
            Context context = new Context(fieldInfoArr3, serializeBeanInfo, str2, z4, z5);
            StringBuilder sbAppend = new StringBuilder().append("(L");
            String str11 = JSONSerializer;
            int i6 = i5;
            MethodWriter methodWriter2 = new MethodWriter(classWriter2, 1, str5, sbAppend.append(str11).append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V").toString(), null, new String[]{"java/io/IOException"});
            Label label = new Label();
            methodWriter2.visitVarInsn(25, 2);
            methodWriter2.visitJumpInsn(Opcodes.IFNONNULL, label);
            methodWriter2.visitVarInsn(25, 1);
            methodWriter2.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str11, "writeNull", "()V");
            methodWriter2.visitInsn(Opcodes.RETURN);
            methodWriter2.visitLabel(label);
            methodWriter2.visitVarInsn(25, 1);
            methodWriter2.visitFieldInsn(180, str11, "out", SerializeWriter_desc);
            methodWriter2.visitVarInsn(58, context.var("out"));
            if (z6 || context.writeDirect || !(jSONType == null || jSONType.alphabetic())) {
                str6 = str10;
            } else {
                Label label2 = new Label();
                methodWriter2.visitVarInsn(25, context.var("out"));
                methodWriter2.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "isSortField", "()Z");
                methodWriter2.visitJumpInsn(Opcodes.IFNE, label2);
                methodWriter2.visitVarInsn(25, 0);
                methodWriter2.visitVarInsn(25, 1);
                methodWriter2.visitVarInsn(25, 2);
                methodWriter2.visitVarInsn(25, 3);
                methodWriter2.visitVarInsn(25, 4);
                methodWriter2.visitVarInsn(21, 5);
                str6 = str10;
                methodWriter2.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str6, "writeUnsorted", "(L" + str11 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                methodWriter2.visitInsn(Opcodes.RETURN);
                methodWriter2.visitLabel(label2);
            }
            if (!context.writeDirect || z5) {
                i = Opcodes.RETURN;
                c = 4;
            } else {
                Label label3 = new Label();
                Label label4 = new Label();
                methodWriter2.visitVarInsn(25, 0);
                methodWriter2.visitVarInsn(25, 1);
                methodWriter2.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JavaBeanSerializer, "writeDirect", "(L" + str11 + ";)Z");
                methodWriter2.visitJumpInsn(Opcodes.IFNE, label4);
                methodWriter2.visitVarInsn(25, 0);
                methodWriter2.visitVarInsn(25, 1);
                methodWriter2.visitVarInsn(25, 2);
                methodWriter2.visitVarInsn(25, 3);
                methodWriter2.visitVarInsn(25, 4);
                methodWriter2.visitVarInsn(21, 5);
                methodWriter2.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str6, "writeNormal", "(L" + str11 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                methodWriter2.visitInsn(Opcodes.RETURN);
                methodWriter2.visitLabel(label4);
                methodWriter2.visitVarInsn(25, context.var("out"));
                methodWriter2.visitLdcInsn(Integer.valueOf(SerializerFeature.DisableCircularReferenceDetect.mask));
                methodWriter2.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "isEnabled", "(I)Z");
                methodWriter2.visitJumpInsn(Opcodes.IFEQ, label3);
                methodWriter2.visitVarInsn(25, 0);
                methodWriter2.visitVarInsn(25, 1);
                methodWriter2.visitVarInsn(25, 2);
                methodWriter2.visitVarInsn(25, 3);
                c = 4;
                methodWriter2.visitVarInsn(25, 4);
                methodWriter2.visitVarInsn(21, 5);
                methodWriter2.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str6, "writeDirectNonContext", "(L" + str11 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                i = Opcodes.RETURN;
                methodWriter2.visitInsn(Opcodes.RETURN);
                methodWriter2.visitLabel(label3);
            }
            methodWriter2.visitVarInsn(25, 2);
            methodWriter2.visitTypeInsn(192, ASMUtils.type(cls));
            methodWriter2.visitVarInsn(58, context.var("entity"));
            generateWriteMethod(cls, methodWriter2, fieldInfoArr3, context);
            methodWriter2.visitInsn(i);
            methodWriter2.visitMaxs(7, context.variantIndex + 2);
            methodWriter2.visitEnd();
            i5 = i6 + 1;
            str2 = str6;
            jSONType = jSONType;
            z6 = z6;
            fieldInfoArr2 = fieldInfoArr;
            classWriter2 = classWriter3;
            str = str9;
        }
        String str12 = str;
        String str13 = str2;
        ClassWriter classWriter4 = classWriter2;
        if (z6) {
            str3 = "entity";
        } else {
            Context context2 = new Context(fieldInfoArr3, serializeBeanInfo, str13, false, z);
            StringBuilder sbAppend2 = new StringBuilder().append("(L");
            String str14 = JSONSerializer;
            str3 = "entity";
            MethodWriter methodWriter3 = new MethodWriter(classWriter4, 1, "writeUnsorted", sbAppend2.append(str14).append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V").toString(), null, new String[]{"java/io/IOException"});
            methodWriter3.visitVarInsn(25, 1);
            methodWriter3.visitFieldInsn(180, str14, "out", SerializeWriter_desc);
            methodWriter3.visitVarInsn(58, context2.var("out"));
            methodWriter3.visitVarInsn(25, 2);
            methodWriter3.visitTypeInsn(192, ASMUtils.type(cls));
            methodWriter3.visitVarInsn(58, context2.var(str3));
            generateWriteMethod(cls, methodWriter3, fieldInfoArr, context2);
            methodWriter3.visitInsn(Opcodes.RETURN);
            methodWriter3.visitMaxs(7, context2.variantIndex + 2);
            methodWriter3.visitEnd();
        }
        int i7 = 0;
        for (int i8 = 3; i7 < i8; i8 = i8) {
            if (i7 == 0) {
                str4 = "writeAsArray";
                z3 = z;
                z2 = true;
            } else if (i7 == 1) {
                str4 = "writeAsArrayNormal";
                z3 = z;
                z2 = false;
            } else {
                str4 = "writeAsArrayNonContext";
                z2 = true;
                z3 = true;
            }
            Context context3 = new Context(fieldInfoArr3, serializeBeanInfo, str13, z2, z3);
            StringBuilder sbAppend3 = new StringBuilder().append("(L");
            String str15 = JSONSerializer;
            MethodWriter methodWriter4 = new MethodWriter(classWriter4, 1, str4, sbAppend3.append(str15).append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V").toString(), null, new String[]{"java/io/IOException"});
            methodWriter4.visitVarInsn(25, 1);
            methodWriter4.visitFieldInsn(180, str15, "out", SerializeWriter_desc);
            methodWriter4.visitVarInsn(58, context3.var("out"));
            methodWriter4.visitVarInsn(25, 2);
            methodWriter4.visitTypeInsn(192, ASMUtils.type(cls));
            str3 = str3;
            methodWriter4.visitVarInsn(58, context3.var(str3));
            generateWriteAsArray(cls, methodWriter4, fieldInfoArr3, context3);
            methodWriter4.visitInsn(Opcodes.RETURN);
            methodWriter4.visitMaxs(7, context3.variantIndex + 2);
            methodWriter4.visitEnd();
            i7++;
        }
        byte[] byteArray = classWriter4.toByteArray();
        return (JavaBeanSerializer) this.classLoader.defineClassPublic(str12, byteArray, 0, byteArray.length).getConstructor(SerializeBeanInfo.class).newInstance(serializeBeanInfo);
    }

    private void generateWriteAsArray(Class<?> cls, MethodVisitor methodVisitor, FieldInfo[] fieldInfoArr, Context context) throws Exception {
        String str;
        boolean z;
        char c;
        int i;
        char c2;
        int i2;
        int i3;
        java.lang.reflect.Type type;
        Class<?> cls2;
        int i4;
        int i5;
        int i6;
        ASMSerializerFactory aSMSerializerFactory = this;
        FieldInfo[] fieldInfoArr2 = fieldInfoArr;
        Label label = new Label();
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 0);
        String str2 = JSONSerializer;
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, "hasPropertyFilters", LatexConstant.Parenthesis_Left + SerializeFilterable_desc + ")Z");
        methodVisitor.visitJumpInsn(Opcodes.IFNE, label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 2);
        methodVisitor.visitVarInsn(25, 3);
        methodVisitor.visitVarInsn(25, 4);
        methodVisitor.visitVarInsn(21, 5);
        String str3 = "(L";
        String str4 = ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
        methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, JavaBeanSerializer, "writeNoneASM", "(L" + str2 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        methodVisitor.visitInsn(Opcodes.RETURN);
        methodVisitor.visitLabel(label);
        String str5 = "out";
        methodVisitor.visitVarInsn(25, context.var("out"));
        methodVisitor.visitVarInsn(16, 91);
        String str6 = SerializeWriter;
        String str7 = "(I)V";
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str6, "write", "(I)V");
        int length = fieldInfoArr2.length;
        if (length == 0) {
            methodVisitor.visitVarInsn(25, context.var("out"));
            methodVisitor.visitVarInsn(16, 93);
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str6, "write", "(I)V");
            return;
        }
        int i7 = 0;
        while (i7 < length) {
            int i8 = i7 == length + (-1) ? 93 : 44;
            FieldInfo fieldInfo = fieldInfoArr2[i7];
            Class<?> cls3 = fieldInfo.fieldClass;
            methodVisitor.visitLdcInsn(fieldInfo.name);
            methodVisitor.visitVarInsn(58, Context.fieldName);
            if (cls3 == Byte.TYPE || cls3 == Short.TYPE || cls3 == Integer.TYPE) {
                str = str5;
                length = length;
                int i9 = i8;
                i7 = i7;
                str4 = str4;
                str3 = str3;
                str7 = str7;
                z = false;
                c = 25;
                i = Opcodes.INVOKEVIRTUAL;
                methodVisitor.visitVarInsn(25, context.var(str));
                methodVisitor.visitInsn(89);
                this = this;
                this._get(methodVisitor, context, fieldInfo);
                String str8 = SerializeWriter;
                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str8, "writeInt", str7);
                c2 = 16;
                methodVisitor.visitVarInsn(16, i9);
                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str8, "write", str7);
            } else {
                if (cls3 == Long.TYPE) {
                    methodVisitor.visitVarInsn(25, context.var(str5));
                    methodVisitor.visitInsn(89);
                    aSMSerializerFactory._get(methodVisitor, context, fieldInfo);
                    String str9 = SerializeWriter;
                    i2 = Opcodes.INVOKEVIRTUAL;
                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str9, "writeLong", "(J)V");
                    methodVisitor.visitVarInsn(16, i8);
                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str9, "write", str7);
                } else if (cls3 == Float.TYPE) {
                    methodVisitor.visitVarInsn(25, context.var(str5));
                    methodVisitor.visitInsn(89);
                    aSMSerializerFactory._get(methodVisitor, context, fieldInfo);
                    methodVisitor.visitInsn(4);
                    String str10 = SerializeWriter;
                    i2 = Opcodes.INVOKEVIRTUAL;
                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str10, "writeFloat", "(FZ)V");
                    methodVisitor.visitVarInsn(16, i8);
                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str10, "write", str7);
                } else if (cls3 == Double.TYPE) {
                    methodVisitor.visitVarInsn(25, context.var(str5));
                    methodVisitor.visitInsn(89);
                    aSMSerializerFactory._get(methodVisitor, context, fieldInfo);
                    methodVisitor.visitInsn(4);
                    String str11 = SerializeWriter;
                    i2 = Opcodes.INVOKEVIRTUAL;
                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str11, "writeDouble", "(DZ)V");
                    methodVisitor.visitVarInsn(16, i8);
                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str11, "write", str7);
                } else if (cls3 == Boolean.TYPE) {
                    methodVisitor.visitVarInsn(25, context.var(str5));
                    methodVisitor.visitInsn(89);
                    aSMSerializerFactory._get(methodVisitor, context, fieldInfo);
                    String str12 = SerializeWriter;
                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str12, "write", "(Z)V");
                    methodVisitor.visitVarInsn(16, i8);
                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str12, "write", str7);
                    i = 182;
                    z = false;
                    c = 25;
                    c2 = 16;
                    this = aSMSerializerFactory;
                    str = str5;
                } else if (cls3 == Character.TYPE) {
                    methodVisitor.visitVarInsn(25, context.var(str5));
                    aSMSerializerFactory._get(methodVisitor, context, fieldInfo);
                    methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Character", "toString", "(C)Ljava/lang/String;");
                    methodVisitor.visitVarInsn(16, i8);
                    String str13 = SerializeWriter;
                    i = Opcodes.INVOKEVIRTUAL;
                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str13, "writeString", "(Ljava/lang/String;C)V");
                    length = length;
                    i7 = i7;
                    str3 = str3;
                    str7 = str7;
                    z = false;
                    c = 25;
                    c2 = 16;
                    str4 = str4;
                    this = aSMSerializerFactory;
                    str = str5;
                } else if (cls3 == String.class) {
                    c = 25;
                    methodVisitor.visitVarInsn(25, context.var(str5));
                    aSMSerializerFactory._get(methodVisitor, context, fieldInfo);
                    methodVisitor.visitVarInsn(16, i8);
                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeString", "(Ljava/lang/String;C)V");
                    length = length;
                    i = 182;
                    z = false;
                    c2 = 16;
                    this = aSMSerializerFactory;
                    str = str5;
                } else {
                    i2 = Opcodes.INVOKEVIRTUAL;
                    if (cls3.isEnum()) {
                        methodVisitor.visitVarInsn(25, context.var(str5));
                        methodVisitor.visitInsn(89);
                        aSMSerializerFactory._get(methodVisitor, context, fieldInfo);
                        String str14 = SerializeWriter;
                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str14, "writeEnum", "(Ljava/lang/Enum;)V");
                        methodVisitor.visitVarInsn(16, i8);
                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str14, "write", str7);
                    } else {
                        if (List.class.isAssignableFrom(cls3)) {
                            java.lang.reflect.Type type2 = fieldInfo.fieldType;
                            if (type2 instanceof Class) {
                                type = Object.class;
                            } else {
                                type = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            }
                            if (!(type instanceof Class) || (cls2 = (Class) type) == Object.class) {
                                cls2 = null;
                            }
                            aSMSerializerFactory._get(methodVisitor, context, fieldInfo);
                            methodVisitor.visitTypeInsn(192, "java/util/List");
                            methodVisitor.visitVarInsn(58, context.var("list"));
                            if (cls2 == String.class && context.writeDirect) {
                                methodVisitor.visitVarInsn(25, context.var(str5));
                                methodVisitor.visitVarInsn(25, context.var("list"));
                                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "write", "(Ljava/util/List;)V");
                                str = str5;
                                i6 = 182;
                                str4 = str4;
                                str3 = str3;
                                str7 = str7;
                                i4 = 25;
                                i5 = 16;
                            } else {
                                Label label2 = new Label();
                                Label label3 = new Label();
                                methodVisitor.visitVarInsn(25, context.var("list"));
                                methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label3);
                                methodVisitor.visitVarInsn(25, context.var(str5));
                                String str15 = SerializeWriter;
                                java.lang.reflect.Type type3 = type;
                                String str16 = str4;
                                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str15, "writeNull", "()V");
                                methodVisitor.visitJumpInsn(Opcodes.GOTO, label2);
                                methodVisitor.visitLabel(label3);
                                methodVisitor.visitVarInsn(25, context.var("list"));
                                methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, "java/util/List", "size", "()I");
                                methodVisitor.visitVarInsn(54, context.var("size"));
                                methodVisitor.visitVarInsn(25, context.var(str5));
                                methodVisitor.visitVarInsn(16, 91);
                                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str15, "write", str7);
                                Label label4 = new Label();
                                Label label5 = new Label();
                                Label label6 = new Label();
                                methodVisitor.visitInsn(3);
                                String str17 = str3;
                                methodVisitor.visitVarInsn(54, context.var(HtmlTags.f226I));
                                methodVisitor.visitLabel(label4);
                                methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                methodVisitor.visitVarInsn(21, context.var("size"));
                                methodVisitor.visitJumpInsn(Opcodes.IF_ICMPGE, label6);
                                methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                methodVisitor.visitJumpInsn(Opcodes.IFEQ, label5);
                                methodVisitor.visitVarInsn(25, context.var(str5));
                                methodVisitor.visitVarInsn(16, 44);
                                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str15, "write", str7);
                                methodVisitor.visitLabel(label5);
                                methodVisitor.visitVarInsn(25, context.var("list"));
                                methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, "java/util/List", NetConfig.MODULE_FILE_MODE_KEY, "(I)Ljava/lang/Object;");
                                methodVisitor.visitVarInsn(58, context.var("list_item"));
                                Label label7 = new Label();
                                Label label8 = new Label();
                                String str18 = str7;
                                methodVisitor.visitVarInsn(25, context.var("list_item"));
                                methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label8);
                                methodVisitor.visitVarInsn(25, context.var(str5));
                                String str19 = str5;
                                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str15, "writeNull", "()V");
                                methodVisitor.visitJumpInsn(Opcodes.GOTO, label7);
                                methodVisitor.visitLabel(label8);
                                Label label9 = new Label();
                                Label label10 = new Label();
                                if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                                    label4 = label4;
                                    label7 = label7;
                                    str4 = str16;
                                    str3 = str17;
                                } else {
                                    methodVisitor.visitVarInsn(25, context.var("list_item"));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                                    methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls2)));
                                    methodVisitor.visitJumpInsn(Opcodes.IF_ACMPNE, label10);
                                    aSMSerializerFactory._getListFieldItemSer(context, methodVisitor, fieldInfo, cls2);
                                    methodVisitor.visitVarInsn(58, context.var("list_item_desc"));
                                    Label label11 = new Label();
                                    Label label12 = new Label();
                                    if (context.writeDirect) {
                                        methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                                        String str20 = JavaBeanSerializer;
                                        methodVisitor.visitTypeInsn(Opcodes.INSTANCEOF, str20);
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label11);
                                        methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                                        methodVisitor.visitTypeInsn(192, str20);
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, context.var("list_item"));
                                        if (context.nonContext) {
                                            methodVisitor.visitInsn(1);
                                        } else {
                                            methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                        }
                                        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls2)));
                                        methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                                        str3 = str17;
                                        str4 = str16;
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str20, "writeAsArrayNonContext", str3 + JSONSerializer + str4);
                                        methodVisitor.visitJumpInsn(Opcodes.GOTO, label12);
                                        methodVisitor.visitLabel(label11);
                                    } else {
                                        label4 = label4;
                                        label7 = label7;
                                        str4 = str16;
                                        str3 = str17;
                                    }
                                    methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                                    methodVisitor.visitVarInsn(25, 1);
                                    methodVisitor.visitVarInsn(25, context.var("list_item"));
                                    if (context.nonContext) {
                                        methodVisitor.visitInsn(1);
                                    } else {
                                        methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                    }
                                    methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls2)));
                                    methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, ObjectSerializer, "write", str3 + JSONSerializer + str4);
                                    methodVisitor.visitLabel(label12);
                                    methodVisitor.visitJumpInsn(Opcodes.GOTO, label9);
                                }
                                methodVisitor.visitLabel(label10);
                                methodVisitor.visitVarInsn(25, 1);
                                methodVisitor.visitVarInsn(25, context.var("list_item"));
                                if (context.nonContext) {
                                    methodVisitor.visitInsn(1);
                                } else {
                                    methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                }
                                if (cls2 != null && Modifier.isPublic(cls2.getModifiers())) {
                                    methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc((Class<?>) type3)));
                                    methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                } else {
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                }
                                methodVisitor.visitLabel(label9);
                                methodVisitor.visitLabel(label7);
                                methodVisitor.visitIincInsn(context.var(HtmlTags.f226I), 1);
                                methodVisitor.visitJumpInsn(Opcodes.GOTO, label4);
                                methodVisitor.visitLabel(label6);
                                str = str19;
                                i4 = 25;
                                methodVisitor.visitVarInsn(25, context.var(str));
                                i5 = 16;
                                methodVisitor.visitVarInsn(16, 93);
                                str7 = str18;
                                i6 = Opcodes.INVOKEVIRTUAL;
                                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str15, "write", str7);
                                methodVisitor.visitLabel(label2);
                            }
                            methodVisitor.visitVarInsn(i4, context.var(str));
                            methodVisitor.visitVarInsn(i5, i8);
                            methodVisitor.visitMethodInsn(i6, SerializeWriter, "write", str7);
                            i = i6;
                            z = false;
                            c = 25;
                        } else {
                            String str21 = str5;
                            int i10 = i8;
                            str4 = str4;
                            str3 = str3;
                            String str22 = str7;
                            Label label13 = new Label();
                            Label label14 = new Label();
                            _get(methodVisitor, context, fieldInfo);
                            methodVisitor.visitInsn(89);
                            methodVisitor.visitVarInsn(58, context.var("field_" + fieldInfo.fieldClass.getName()));
                            methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label14);
                            methodVisitor.visitVarInsn(25, context.var(str21));
                            String str23 = SerializeWriter;
                            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str23, "writeNull", "()V");
                            methodVisitor.visitJumpInsn(Opcodes.GOTO, label13);
                            methodVisitor.visitLabel(label14);
                            Label label15 = new Label();
                            Label label16 = new Label();
                            methodVisitor.visitVarInsn(25, context.var("field_" + fieldInfo.fieldClass.getName()));
                            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                            methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls3)));
                            methodVisitor.visitJumpInsn(Opcodes.IF_ACMPNE, label16);
                            _getFieldSer(context, methodVisitor, fieldInfo);
                            methodVisitor.visitVarInsn(58, context.var("fied_ser"));
                            Label label17 = new Label();
                            Label label18 = new Label();
                            if (context.writeDirect && Modifier.isPublic(cls3.getModifiers())) {
                                methodVisitor.visitVarInsn(25, context.var("fied_ser"));
                                String str24 = JavaBeanSerializer;
                                methodVisitor.visitTypeInsn(Opcodes.INSTANCEOF, str24);
                                methodVisitor.visitJumpInsn(Opcodes.IFEQ, label17);
                                methodVisitor.visitVarInsn(25, context.var("fied_ser"));
                                methodVisitor.visitTypeInsn(192, str24);
                                methodVisitor.visitVarInsn(25, 1);
                                methodVisitor.visitVarInsn(25, context.var("field_" + fieldInfo.fieldClass.getName()));
                                methodVisitor.visitVarInsn(25, Context.fieldName);
                                methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls3)));
                                methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str24, "writeAsArrayNonContext", str3 + JSONSerializer + str4);
                                methodVisitor.visitJumpInsn(Opcodes.GOTO, label18);
                                methodVisitor.visitLabel(label17);
                            }
                            methodVisitor.visitVarInsn(25, context.var("fied_ser"));
                            methodVisitor.visitVarInsn(25, 1);
                            methodVisitor.visitVarInsn(25, context.var("field_" + fieldInfo.fieldClass.getName()));
                            methodVisitor.visitVarInsn(25, Context.fieldName);
                            methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls3)));
                            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                            String str25 = ObjectSerializer;
                            StringBuilder sbAppend = new StringBuilder().append(str3);
                            String str26 = JSONSerializer;
                            methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, str25, "write", sbAppend.append(str26).append(str4).toString());
                            methodVisitor.visitLabel(label18);
                            methodVisitor.visitJumpInsn(Opcodes.GOTO, label15);
                            methodVisitor.visitLabel(label16);
                            String format = fieldInfo.getFormat();
                            methodVisitor.visitVarInsn(25, 1);
                            methodVisitor.visitVarInsn(25, context.var("field_" + fieldInfo.fieldClass.getName()));
                            if (format != null) {
                                methodVisitor.visitLdcInsn(format);
                                i3 = Opcodes.INVOKEVIRTUAL;
                                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str26, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
                            } else {
                                methodVisitor.visitVarInsn(25, Context.fieldName);
                                if ((fieldInfo.fieldType instanceof Class) && ((Class) fieldInfo.fieldType).isPrimitive()) {
                                    i3 = Opcodes.INVOKEVIRTUAL;
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str26, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                } else {
                                    z = false;
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitFieldInsn(180, context.className, fieldInfo.name + "_asm_fieldType", "Ljava/lang/reflect/Type;");
                                    methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                                    i = Opcodes.INVOKEVIRTUAL;
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str26, 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0876: INVOKE 
                                          (r35v0 'methodVisitor' com.alibaba.fastjson.asm.MethodVisitor)
                                          (wrap int:SGET  A[WRAPPED] com.alibaba.fastjson.asm.Opcodes.INVOKEVIRTUAL int)
                                          (r8v11 'str26' java.lang.String)
                                          (r9v16 java.lang.String)
                                          ("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V")
                                         INTERFACE call: com.alibaba.fastjson.asm.MethodVisitor.visitMethodInsn(int, java.lang.String, java.lang.String, java.lang.String):void A[MD:(int, java.lang.String, java.lang.String, java.lang.String):void (m)] (LINE:768) in method: com.alibaba.fastjson.serializer.ASMSerializerFactory.generateWriteAsArray(java.lang.Class<?>, com.alibaba.fastjson.asm.MethodVisitor, com.alibaba.fastjson.util.FieldInfo[], com.alibaba.fastjson.serializer.ASMSerializerFactory$Context):void, file: classes.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                        	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v16 java.lang.String
                                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                        */
                                    /*
                                        Method dump skipped, instruction units count: 2280
                                        To view this dump change 'Code comments level' option to 'DEBUG'
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.ASMSerializerFactory.generateWriteAsArray(java.lang.Class, com.alibaba.fastjson.asm.MethodVisitor, com.alibaba.fastjson.util.FieldInfo[], com.alibaba.fastjson.serializer.ASMSerializerFactory$Context):void");
                                }

                                private void generateWriteMethod(Class<?> cls, MethodVisitor methodVisitor, FieldInfo[] fieldInfoArr, Context context) throws Exception {
                                    String str;
                                    int i;
                                    String str2;
                                    int i2;
                                    Class<?> cls2;
                                    Label label = new Label();
                                    int length = fieldInfoArr.length;
                                    String str3 = "out";
                                    if (!context.writeDirect) {
                                        Label label2 = new Label();
                                        Label label3 = new Label();
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.PrettyFormat.mask));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "isEnabled", "(I)Z");
                                        methodVisitor.visitJumpInsn(Opcodes.IFNE, label3);
                                        int length2 = fieldInfoArr.length;
                                        int i3 = 0;
                                        boolean z = false;
                                        while (i3 < length2) {
                                            int i4 = length2;
                                            if (fieldInfoArr[i3].method != null) {
                                                z = true;
                                            }
                                            i3++;
                                            length2 = i4;
                                        }
                                        if (z) {
                                            methodVisitor.visitVarInsn(25, context.var("out"));
                                            methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.IgnoreErrorGetter.mask));
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "isEnabled", "(I)Z");
                                            methodVisitor.visitJumpInsn(Opcodes.IFEQ, label2);
                                        } else {
                                            methodVisitor.visitJumpInsn(Opcodes.GOTO, label2);
                                        }
                                        methodVisitor.visitLabel(label3);
                                        methodVisitor.visitVarInsn(25, 0);
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, 2);
                                        methodVisitor.visitVarInsn(25, 3);
                                        methodVisitor.visitVarInsn(25, 4);
                                        methodVisitor.visitVarInsn(21, 5);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, JavaBeanSerializer, "write", "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                        methodVisitor.visitInsn(Opcodes.RETURN);
                                        methodVisitor.visitLabel(label2);
                                    }
                                    if (!context.nonContext) {
                                        Label label4 = new Label();
                                        methodVisitor.visitVarInsn(25, 0);
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, 2);
                                        methodVisitor.visitVarInsn(21, 5);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JavaBeanSerializer, "writeReference", "(L" + JSONSerializer + ";Ljava/lang/Object;I)Z");
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label4);
                                        methodVisitor.visitInsn(Opcodes.RETURN);
                                        methodVisitor.visitLabel(label4);
                                    }
                                    if (context.writeDirect) {
                                        str = context.nonContext ? "writeAsArrayNonContext" : "writeAsArray";
                                    } else {
                                        str = "writeAsArrayNormal";
                                    }
                                    if ((context.beanInfo.features & SerializerFeature.BeanToArray.mask) == 0) {
                                        Label label5 = new Label();
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.BeanToArray.mask));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "isEnabled", "(I)Z");
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label5);
                                        methodVisitor.visitVarInsn(25, 0);
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, 2);
                                        methodVisitor.visitVarInsn(25, 3);
                                        methodVisitor.visitVarInsn(25, 4);
                                        methodVisitor.visitVarInsn(21, 5);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, context.className, str, "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                        methodVisitor.visitInsn(Opcodes.RETURN);
                                        methodVisitor.visitLabel(label5);
                                    } else {
                                        methodVisitor.visitVarInsn(25, 0);
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, 2);
                                        methodVisitor.visitVarInsn(25, 3);
                                        methodVisitor.visitVarInsn(25, 4);
                                        methodVisitor.visitVarInsn(21, 5);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, context.className, str, "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                        methodVisitor.visitInsn(Opcodes.RETURN);
                                    }
                                    String str4 = "parent";
                                    if (!context.nonContext) {
                                        methodVisitor.visitVarInsn(25, 1);
                                        String str5 = JSONSerializer;
                                        StringBuilder sbAppend = new StringBuilder().append("()");
                                        String str6 = SerialContext_desc;
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str5, "getContext", sbAppend.append(str6).toString());
                                        methodVisitor.visitVarInsn(58, context.var("parent"));
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, context.var("parent"));
                                        methodVisitor.visitVarInsn(25, 2);
                                        methodVisitor.visitVarInsn(25, 3);
                                        methodVisitor.visitLdcInsn(Integer.valueOf(context.beanInfo.features));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str5, "setContext", LatexConstant.Parenthesis_Left + str6 + "Ljava/lang/Object;Ljava/lang/Object;I)V");
                                    }
                                    boolean z2 = (context.beanInfo.features & SerializerFeature.WriteClassName.mask) != 0;
                                    if (z2 || !context.writeDirect) {
                                        Label label6 = new Label();
                                        Label label7 = new Label();
                                        Label label8 = new Label();
                                        if (z2) {
                                            i = Opcodes.INVOKEVIRTUAL;
                                        } else {
                                            methodVisitor.visitVarInsn(25, 1);
                                            methodVisitor.visitVarInsn(25, 4);
                                            methodVisitor.visitVarInsn(25, 2);
                                            String str7 = JSONSerializer;
                                            i = Opcodes.INVOKEVIRTUAL;
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str7, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
                                            methodVisitor.visitJumpInsn(Opcodes.IFEQ, label7);
                                        }
                                        methodVisitor.visitVarInsn(25, 4);
                                        methodVisitor.visitVarInsn(25, 2);
                                        methodVisitor.visitMethodInsn(i, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                                        methodVisitor.visitJumpInsn(Opcodes.IF_ACMPEQ, label7);
                                        methodVisitor.visitLabel(label8);
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(16, 123);
                                        methodVisitor.visitMethodInsn(i, SerializeWriter, "write", "(I)V");
                                        methodVisitor.visitVarInsn(25, 0);
                                        methodVisitor.visitVarInsn(25, 1);
                                        if (context.beanInfo.typeKey != null) {
                                            methodVisitor.visitLdcInsn(context.beanInfo.typeKey);
                                        } else {
                                            methodVisitor.visitInsn(1);
                                        }
                                        methodVisitor.visitVarInsn(25, 2);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JavaBeanSerializer, "writeClassName", "(L" + JSONSerializer + ";Ljava/lang/String;Ljava/lang/Object;)V");
                                        methodVisitor.visitVarInsn(16, 44);
                                        methodVisitor.visitJumpInsn(Opcodes.GOTO, label6);
                                        methodVisitor.visitLabel(label7);
                                        methodVisitor.visitVarInsn(16, 123);
                                        methodVisitor.visitLabel(label6);
                                    } else {
                                        methodVisitor.visitVarInsn(16, 123);
                                        str4 = "parent";
                                    }
                                    methodVisitor.visitVarInsn(54, context.var("seperator"));
                                    if (!context.writeDirect) {
                                        _before(methodVisitor, context);
                                    }
                                    if (!context.writeDirect) {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "isNotWriteDefaultValue", "()Z");
                                        methodVisitor.visitVarInsn(54, context.var("notWriteDefaultValue"));
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, 0);
                                        String str8 = JSONSerializer;
                                        StringBuilder sbAppend2 = new StringBuilder().append(LatexConstant.Parenthesis_Left);
                                        String str9 = SerializeFilterable_desc;
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str8, "checkValue", sbAppend2.append(str9).append(")Z").toString());
                                        methodVisitor.visitVarInsn(54, context.var("checkValue"));
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, 0);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str8, "hasNameFilters", LatexConstant.Parenthesis_Left + str9 + ")Z");
                                        methodVisitor.visitVarInsn(54, context.var("hasNameFilters"));
                                    }
                                    int i5 = 0;
                                    while (i5 < length) {
                                        FieldInfo fieldInfo = fieldInfoArr[i5];
                                        Class<?> cls3 = fieldInfo.fieldClass;
                                        methodVisitor.visitLdcInsn(fieldInfo.name);
                                        methodVisitor.visitVarInsn(58, Context.fieldName);
                                        if (cls3 == Byte.TYPE || cls3 == Short.TYPE || cls3 == Integer.TYPE) {
                                            str2 = str3;
                                            i2 = i5;
                                            _int(cls, methodVisitor, fieldInfo, context, context.var(cls3.getName()), 'I');
                                        } else {
                                            if (cls3 == Long.TYPE) {
                                                cls2 = cls;
                                                _long(cls2, methodVisitor, fieldInfo, context);
                                            } else {
                                                cls2 = cls;
                                                if (cls3 == Float.TYPE) {
                                                    _float(cls2, methodVisitor, fieldInfo, context);
                                                } else if (cls3 == Double.TYPE) {
                                                    _double(cls2, methodVisitor, fieldInfo, context);
                                                } else if (cls3 == Boolean.TYPE) {
                                                    str2 = str3;
                                                    i2 = i5;
                                                    _int(cls, methodVisitor, fieldInfo, context, context.var("boolean"), Matrix.MATRIX_TYPE_ZERO);
                                                } else {
                                                    str2 = str3;
                                                    i2 = i5;
                                                    if (cls3 == Character.TYPE) {
                                                        _int(cls, methodVisitor, fieldInfo, context, context.var("char"), 'C');
                                                    } else if (cls3 == String.class) {
                                                        _string(cls2, methodVisitor, fieldInfo, context);
                                                    } else if (cls3 == BigDecimal.class) {
                                                        _decimal(cls2, methodVisitor, fieldInfo, context);
                                                    } else if (List.class.isAssignableFrom(cls3)) {
                                                        _list(cls2, methodVisitor, fieldInfo, context);
                                                    } else if (cls3.isEnum()) {
                                                        _enum(cls2, methodVisitor, fieldInfo, context);
                                                    } else {
                                                        _object(cls2, methodVisitor, fieldInfo, context);
                                                    }
                                                }
                                            }
                                            str2 = str3;
                                            i2 = i5;
                                        }
                                        i5 = i2 + 1;
                                        str3 = str2;
                                    }
                                    String str10 = str3;
                                    if (!context.writeDirect) {
                                        _after(methodVisitor, context);
                                    }
                                    Label label9 = new Label();
                                    Label label10 = new Label();
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    methodVisitor.visitIntInsn(16, 123);
                                    methodVisitor.visitJumpInsn(Opcodes.IF_ICMPNE, label9);
                                    methodVisitor.visitVarInsn(25, context.var(str10));
                                    methodVisitor.visitVarInsn(16, 123);
                                    String str11 = SerializeWriter;
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str11, "write", "(I)V");
                                    methodVisitor.visitLabel(label9);
                                    methodVisitor.visitVarInsn(25, context.var(str10));
                                    methodVisitor.visitVarInsn(16, 125);
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str11, "write", "(I)V");
                                    methodVisitor.visitLabel(label10);
                                    methodVisitor.visitLabel(label);
                                    if (context.nonContext) {
                                        return;
                                    }
                                    methodVisitor.visitVarInsn(25, 1);
                                    methodVisitor.visitVarInsn(25, context.var(str4));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "setContext", LatexConstant.Parenthesis_Left + SerialContext_desc + ")V");
                                }

                                private void _object(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    Label label = new Label();
                                    _nameApply(methodVisitor, fieldInfo, context, label);
                                    _get(methodVisitor, context, fieldInfo);
                                    methodVisitor.visitVarInsn(58, context.var("object"));
                                    _filters(methodVisitor, fieldInfo, context, label);
                                    _writeObject(methodVisitor, fieldInfo, context, label);
                                    methodVisitor.visitLabel(label);
                                }

                                private void _enum(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    Label label = new Label();
                                    Label label2 = new Label();
                                    Label label3 = new Label();
                                    _nameApply(methodVisitor, fieldInfo, context, label3);
                                    _get(methodVisitor, context, fieldInfo);
                                    methodVisitor.visitTypeInsn(192, "java/lang/Enum");
                                    methodVisitor.visitVarInsn(58, context.var("enum"));
                                    _filters(methodVisitor, fieldInfo, context, label3);
                                    methodVisitor.visitVarInsn(25, context.var("enum"));
                                    methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label);
                                    _if_write_null(methodVisitor, fieldInfo, context);
                                    methodVisitor.visitJumpInsn(Opcodes.GOTO, label2);
                                    methodVisitor.visitLabel(label);
                                    if (context.writeDirect) {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(21, context.var("seperator"));
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitVarInsn(25, context.var("enum"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/Enum", "name", "()Ljava/lang/String;");
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeFieldValueStringWithDoubleQuote", "(CLjava/lang/String;Ljava/lang/String;)V");
                                    } else {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(21, context.var("seperator"));
                                        String str = SerializeWriter;
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "write", "(I)V");
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitInsn(3);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "writeFieldName", "(Ljava/lang/String;Z)V");
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, context.var("enum"));
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
                                        methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                    }
                                    _seperator(methodVisitor, context);
                                    methodVisitor.visitLabel(label2);
                                    methodVisitor.visitLabel(label3);
                                }

                                private void _int(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, int i, char c) {
                                    Label label = new Label();
                                    _nameApply(methodVisitor, fieldInfo, context, label);
                                    _get(methodVisitor, context, fieldInfo);
                                    methodVisitor.visitVarInsn(54, i);
                                    _filters(methodVisitor, fieldInfo, context, label);
                                    methodVisitor.visitVarInsn(25, context.var("out"));
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    methodVisitor.visitVarInsn(25, Context.fieldName);
                                    methodVisitor.visitVarInsn(21, i);
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;" + c + ")V");
                                    _seperator(methodVisitor, context);
                                    methodVisitor.visitLabel(label);
                                }

                                private void _long(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    Label label = new Label();
                                    _nameApply(methodVisitor, fieldInfo, context, label);
                                    _get(methodVisitor, context, fieldInfo);
                                    methodVisitor.visitVarInsn(55, context.var("long", 2));
                                    _filters(methodVisitor, fieldInfo, context, label);
                                    methodVisitor.visitVarInsn(25, context.var("out"));
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    methodVisitor.visitVarInsn(25, Context.fieldName);
                                    methodVisitor.visitVarInsn(22, context.var("long", 2));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;J)V");
                                    _seperator(methodVisitor, context);
                                    methodVisitor.visitLabel(label);
                                }

                                private void _float(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    Label label = new Label();
                                    _nameApply(methodVisitor, fieldInfo, context, label);
                                    _get(methodVisitor, context, fieldInfo);
                                    methodVisitor.visitVarInsn(56, context.var("float"));
                                    _filters(methodVisitor, fieldInfo, context, label);
                                    methodVisitor.visitVarInsn(25, context.var("out"));
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    methodVisitor.visitVarInsn(25, Context.fieldName);
                                    methodVisitor.visitVarInsn(23, context.var("float"));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;F)V");
                                    _seperator(methodVisitor, context);
                                    methodVisitor.visitLabel(label);
                                }

                                private void _double(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    Label label = new Label();
                                    _nameApply(methodVisitor, fieldInfo, context, label);
                                    _get(methodVisitor, context, fieldInfo);
                                    methodVisitor.visitVarInsn(57, context.var("double", 2));
                                    _filters(methodVisitor, fieldInfo, context, label);
                                    methodVisitor.visitVarInsn(25, context.var("out"));
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    methodVisitor.visitVarInsn(25, Context.fieldName);
                                    methodVisitor.visitVarInsn(24, context.var("double", 2));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;D)V");
                                    _seperator(methodVisitor, context);
                                    methodVisitor.visitLabel(label);
                                }

                                private void _get(MethodVisitor methodVisitor, Context context, FieldInfo fieldInfo) {
                                    Method method = fieldInfo.method;
                                    if (method != null) {
                                        methodVisitor.visitVarInsn(25, context.var("entity"));
                                        Class<?> declaringClass = method.getDeclaringClass();
                                        methodVisitor.visitMethodInsn(declaringClass.isInterface() ? Opcodes.INVOKEINTERFACE : Opcodes.INVOKEVIRTUAL, ASMUtils.type(declaringClass), method.getName(), ASMUtils.desc(method));
                                        if (method.getReturnType().equals(fieldInfo.fieldClass)) {
                                            return;
                                        }
                                        methodVisitor.visitTypeInsn(192, ASMUtils.type(fieldInfo.fieldClass));
                                        return;
                                    }
                                    methodVisitor.visitVarInsn(25, context.var("entity"));
                                    Field field = fieldInfo.field;
                                    methodVisitor.visitFieldInsn(180, ASMUtils.type(fieldInfo.declaringClass), field.getName(), ASMUtils.desc(field.getType()));
                                    if (field.getType().equals(fieldInfo.fieldClass)) {
                                        return;
                                    }
                                    methodVisitor.visitTypeInsn(192, ASMUtils.type(fieldInfo.fieldClass));
                                }

                                private void _decimal(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    Label label = new Label();
                                    _nameApply(methodVisitor, fieldInfo, context, label);
                                    _get(methodVisitor, context, fieldInfo);
                                    methodVisitor.visitVarInsn(58, context.var("decimal"));
                                    _filters(methodVisitor, fieldInfo, context, label);
                                    Label label2 = new Label();
                                    Label label3 = new Label();
                                    Label label4 = new Label();
                                    methodVisitor.visitLabel(label2);
                                    methodVisitor.visitVarInsn(25, context.var("decimal"));
                                    methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label3);
                                    _if_write_null(methodVisitor, fieldInfo, context);
                                    methodVisitor.visitJumpInsn(Opcodes.GOTO, label4);
                                    methodVisitor.visitLabel(label3);
                                    methodVisitor.visitVarInsn(25, context.var("out"));
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    methodVisitor.visitVarInsn(25, Context.fieldName);
                                    methodVisitor.visitVarInsn(25, context.var("decimal"));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;Ljava/math/BigDecimal;)V");
                                    _seperator(methodVisitor, context);
                                    methodVisitor.visitJumpInsn(Opcodes.GOTO, label4);
                                    methodVisitor.visitLabel(label4);
                                    methodVisitor.visitLabel(label);
                                }

                                private void _string(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    Label label = new Label();
                                    if (fieldInfo.name.equals(context.beanInfo.typeKey)) {
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, 4);
                                        methodVisitor.visitVarInsn(25, 2);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
                                        methodVisitor.visitJumpInsn(Opcodes.IFNE, label);
                                    }
                                    _nameApply(methodVisitor, fieldInfo, context, label);
                                    _get(methodVisitor, context, fieldInfo);
                                    methodVisitor.visitVarInsn(58, context.var("string"));
                                    _filters(methodVisitor, fieldInfo, context, label);
                                    Label label2 = new Label();
                                    Label label3 = new Label();
                                    methodVisitor.visitVarInsn(25, context.var("string"));
                                    methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label2);
                                    _if_write_null(methodVisitor, fieldInfo, context);
                                    methodVisitor.visitJumpInsn(Opcodes.GOTO, label3);
                                    methodVisitor.visitLabel(label2);
                                    if ("trim".equals(fieldInfo.format)) {
                                        methodVisitor.visitVarInsn(25, context.var("string"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/String", "trim", "()Ljava/lang/String;");
                                        methodVisitor.visitVarInsn(58, context.var("string"));
                                    }
                                    if (context.writeDirect) {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(21, context.var("seperator"));
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitVarInsn(25, context.var("string"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeFieldValueStringWithDoubleQuoteCheck", "(CLjava/lang/String;Ljava/lang/String;)V");
                                    } else {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(21, context.var("seperator"));
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitVarInsn(25, context.var("string"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;Ljava/lang/String;)V");
                                    }
                                    _seperator(methodVisitor, context);
                                    methodVisitor.visitLabel(label3);
                                    methodVisitor.visitLabel(label);
                                }

                                private void _list(Class<?> cls, MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    Label label;
                                    String str;
                                    FieldInfo fieldInfo2;
                                    int i;
                                    int i2;
                                    int i3;
                                    java.lang.reflect.Type collectionItemType = TypeUtils.getCollectionItemType(fieldInfo.fieldType);
                                    Class<?> cls2 = null;
                                    Class<?> cls3 = collectionItemType instanceof Class ? (Class) collectionItemType : null;
                                    if (cls3 != Object.class && cls3 != Serializable.class) {
                                        cls2 = cls3;
                                    }
                                    Label label2 = new Label();
                                    Label label3 = new Label();
                                    Label label4 = new Label();
                                    _nameApply(methodVisitor, fieldInfo, context, label2);
                                    _get(methodVisitor, context, fieldInfo);
                                    methodVisitor.visitTypeInsn(192, "java/util/List");
                                    methodVisitor.visitVarInsn(58, context.var("list"));
                                    _filters(methodVisitor, fieldInfo, context, label2);
                                    methodVisitor.visitVarInsn(25, context.var("list"));
                                    methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label3);
                                    _if_write_null(methodVisitor, fieldInfo, context);
                                    methodVisitor.visitJumpInsn(Opcodes.GOTO, label4);
                                    methodVisitor.visitLabel(label3);
                                    methodVisitor.visitVarInsn(25, context.var("out"));
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    String str2 = SerializeWriter;
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, "write", "(I)V");
                                    _writeFieldName(methodVisitor, context);
                                    methodVisitor.visitVarInsn(25, context.var("list"));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, "java/util/List", "size", "()I");
                                    methodVisitor.visitVarInsn(54, context.var("size"));
                                    Label label5 = new Label();
                                    Label label6 = new Label();
                                    methodVisitor.visitVarInsn(21, context.var("size"));
                                    methodVisitor.visitInsn(3);
                                    methodVisitor.visitJumpInsn(Opcodes.IF_ICMPNE, label5);
                                    methodVisitor.visitVarInsn(25, context.var("out"));
                                    methodVisitor.visitLdcInsn("[]");
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, "write", "(Ljava/lang/String;)V");
                                    methodVisitor.visitJumpInsn(Opcodes.GOTO, label6);
                                    methodVisitor.visitLabel(label5);
                                    if (!context.nonContext) {
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, context.var("list"));
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                    }
                                    if (collectionItemType == String.class && context.writeDirect) {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(25, context.var("list"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, "write", "(Ljava/util/List;)V");
                                        i2 = 25;
                                        i3 = 182;
                                        i = 1;
                                    } else {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(16, 91);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, "write", "(I)V");
                                        Label label7 = new Label();
                                        Label label8 = new Label();
                                        Label label9 = new Label();
                                        methodVisitor.visitInsn(3);
                                        methodVisitor.visitVarInsn(54, context.var(HtmlTags.f226I));
                                        methodVisitor.visitLabel(label7);
                                        methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                        methodVisitor.visitVarInsn(21, context.var("size"));
                                        methodVisitor.visitJumpInsn(Opcodes.IF_ICMPGE, label9);
                                        methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label8);
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(16, 44);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, "write", "(I)V");
                                        methodVisitor.visitLabel(label8);
                                        methodVisitor.visitVarInsn(25, context.var("list"));
                                        methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, "java/util/List", NetConfig.MODULE_FILE_MODE_KEY, "(I)Ljava/lang/Object;");
                                        methodVisitor.visitVarInsn(58, context.var("list_item"));
                                        Label label10 = new Label();
                                        Label label11 = new Label();
                                        methodVisitor.visitVarInsn(25, context.var("list_item"));
                                        methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label11);
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, "writeNull", "()V");
                                        methodVisitor.visitJumpInsn(Opcodes.GOTO, label10);
                                        methodVisitor.visitLabel(label11);
                                        Label label12 = new Label();
                                        Label label13 = new Label();
                                        if (cls2 == null || !Modifier.isPublic(cls2.getModifiers())) {
                                            label10 = label10;
                                            label = label12;
                                            label13 = label13;
                                            str = "write";
                                            fieldInfo2 = fieldInfo;
                                        } else {
                                            methodVisitor.visitVarInsn(25, context.var("list_item"));
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                                            methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls2)));
                                            methodVisitor.visitJumpInsn(Opcodes.IF_ACMPNE, label13);
                                            fieldInfo2 = fieldInfo;
                                            _getListFieldItemSer(context, methodVisitor, fieldInfo2, cls2);
                                            methodVisitor.visitVarInsn(58, context.var("list_item_desc"));
                                            Label label14 = new Label();
                                            Label label15 = new Label();
                                            if (context.writeDirect) {
                                                String str3 = (context.nonContext && context.writeDirect) ? "writeDirectNonContext" : "write";
                                                methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                                                String str4 = JavaBeanSerializer;
                                                methodVisitor.visitTypeInsn(Opcodes.INSTANCEOF, str4);
                                                methodVisitor.visitJumpInsn(Opcodes.IFEQ, label14);
                                                methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                                                methodVisitor.visitTypeInsn(192, str4);
                                                methodVisitor.visitVarInsn(25, 1);
                                                methodVisitor.visitVarInsn(25, context.var("list_item"));
                                                if (context.nonContext) {
                                                    methodVisitor.visitInsn(1);
                                                } else {
                                                    methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                                    methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                                }
                                                methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls2)));
                                                methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo2.serialzeFeatures));
                                                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str4, str3, "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                                methodVisitor.visitJumpInsn(Opcodes.GOTO, label15);
                                                methodVisitor.visitLabel(label14);
                                            } else {
                                                label10 = label10;
                                                label13 = label13;
                                            }
                                            methodVisitor.visitVarInsn(25, context.var("list_item_desc"));
                                            methodVisitor.visitVarInsn(25, 1);
                                            methodVisitor.visitVarInsn(25, context.var("list_item"));
                                            if (context.nonContext) {
                                                methodVisitor.visitInsn(1);
                                            } else {
                                                methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                                methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                            }
                                            methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls2)));
                                            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo2.serialzeFeatures));
                                            str = "write";
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, ObjectSerializer, str, "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                            methodVisitor.visitLabel(label15);
                                            label = label12;
                                            methodVisitor.visitJumpInsn(Opcodes.GOTO, label);
                                        }
                                        methodVisitor.visitLabel(label13);
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, context.var("list_item"));
                                        if (context.nonContext) {
                                            methodVisitor.visitInsn(1);
                                        } else {
                                            methodVisitor.visitVarInsn(21, context.var(HtmlTags.f226I));
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                        }
                                        if (cls2 != null && Modifier.isPublic(cls2.getModifiers())) {
                                            methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc((Class<?>) collectionItemType)));
                                            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo2.serialzeFeatures));
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                        } else {
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                        }
                                        methodVisitor.visitLabel(label);
                                        methodVisitor.visitLabel(label10);
                                        i = 1;
                                        methodVisitor.visitIincInsn(context.var(HtmlTags.f226I), 1);
                                        methodVisitor.visitJumpInsn(Opcodes.GOTO, label7);
                                        methodVisitor.visitLabel(label9);
                                        i2 = 25;
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(16, 93);
                                        i3 = Opcodes.INVOKEVIRTUAL;
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, str, "(I)V");
                                    }
                                    methodVisitor.visitVarInsn(i2, i);
                                    methodVisitor.visitMethodInsn(i3, JSONSerializer, "popContext", "()V");
                                    methodVisitor.visitLabel(label6);
                                    _seperator(methodVisitor, context);
                                    methodVisitor.visitLabel(label4);
                                    methodVisitor.visitLabel(label2);
                                }

                                private void _filters(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
                                    if (fieldInfo.fieldTransient) {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.SkipTransientField.mask));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "isEnabled", "(I)Z");
                                        methodVisitor.visitJumpInsn(Opcodes.IFNE, label);
                                    }
                                    _notWriteDefault(methodVisitor, fieldInfo, context, label);
                                    if (context.writeDirect) {
                                        return;
                                    }
                                    _apply(methodVisitor, fieldInfo, context);
                                    methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                    _processKey(methodVisitor, fieldInfo, context);
                                    _processValue(methodVisitor, fieldInfo, context, label);
                                }

                                private void _nameApply(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
                                    if (!context.writeDirect) {
                                        methodVisitor.visitVarInsn(25, 0);
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, 2);
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JavaBeanSerializer, "applyName", "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/String;)Z");
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                        _labelApply(methodVisitor, fieldInfo, context, label);
                                    }
                                    if (fieldInfo.field == null) {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.IgnoreNonFieldGetter.mask));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "isEnabled", "(I)Z");
                                        methodVisitor.visitJumpInsn(Opcodes.IFNE, label);
                                    }
                                }

                                private void _labelApply(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitVarInsn(25, 1);
                                    methodVisitor.visitLdcInsn(fieldInfo.label);
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JavaBeanSerializer, "applyLabel", "(L" + JSONSerializer + ";Ljava/lang/String;)Z");
                                    methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                }

                                private void _writeObject(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
                                    Label label2;
                                    Label label3;
                                    String str;
                                    String format = fieldInfo.getFormat();
                                    Class<?> cls = fieldInfo.fieldClass;
                                    Label label4 = new Label();
                                    if (context.writeDirect) {
                                        methodVisitor.visitVarInsn(25, context.var("object"));
                                    } else {
                                        methodVisitor.visitVarInsn(25, Context.processValue);
                                    }
                                    methodVisitor.visitInsn(89);
                                    methodVisitor.visitVarInsn(58, context.var("object"));
                                    methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label4);
                                    _if_write_null(methodVisitor, fieldInfo, context);
                                    methodVisitor.visitJumpInsn(Opcodes.GOTO, label);
                                    methodVisitor.visitLabel(label4);
                                    methodVisitor.visitVarInsn(25, context.var("out"));
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "write", "(I)V");
                                    _writeFieldName(methodVisitor, context);
                                    Label label5 = new Label();
                                    Label label6 = new Label();
                                    if (!Modifier.isPublic(cls.getModifiers()) || ParserConfig.isPrimitive2(cls)) {
                                        label2 = label5;
                                        label3 = label6;
                                    } else {
                                        methodVisitor.visitVarInsn(25, context.var("object"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                                        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls)));
                                        methodVisitor.visitJumpInsn(Opcodes.IF_ACMPNE, label6);
                                        _getFieldSer(context, methodVisitor, fieldInfo);
                                        methodVisitor.visitVarInsn(58, context.var("fied_ser"));
                                        Label label7 = new Label();
                                        Label label8 = new Label();
                                        methodVisitor.visitVarInsn(25, context.var("fied_ser"));
                                        String str2 = JavaBeanSerializer;
                                        methodVisitor.visitTypeInsn(Opcodes.INSTANCEOF, str2);
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label7);
                                        boolean z = (SerializerFeature.DisableCircularReferenceDetect.mask & fieldInfo.serialzeFeatures) != 0;
                                        boolean z2 = (SerializerFeature.BeanToArray.mask & fieldInfo.serialzeFeatures) != 0;
                                        if (z || (context.nonContext && context.writeDirect)) {
                                            str = z2 ? "writeAsArrayNonContext" : "writeDirectNonContext";
                                        } else {
                                            str = z2 ? "writeAsArray" : "write";
                                        }
                                        methodVisitor.visitVarInsn(25, context.var("fied_ser"));
                                        methodVisitor.visitTypeInsn(192, str2);
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, context.var("object"));
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitVarInsn(25, 0);
                                        methodVisitor.visitFieldInsn(180, context.className, fieldInfo.name + "_asm_fieldType", "Ljava/lang/reflect/Type;");
                                        methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                                        StringBuilder sbAppend = new StringBuilder().append("(L");
                                        String str3 = JSONSerializer;
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, str, sbAppend.append(str3).append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V").toString());
                                        methodVisitor.visitJumpInsn(Opcodes.GOTO, label8);
                                        methodVisitor.visitLabel(label7);
                                        methodVisitor.visitVarInsn(25, context.var("fied_ser"));
                                        methodVisitor.visitVarInsn(25, 1);
                                        methodVisitor.visitVarInsn(25, context.var("object"));
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitVarInsn(25, 0);
                                        methodVisitor.visitFieldInsn(180, context.className, fieldInfo.name + "_asm_fieldType", "Ljava/lang/reflect/Type;");
                                        methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, ObjectSerializer, "write", "(L" + str3 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                        methodVisitor.visitLabel(label8);
                                        label2 = label5;
                                        methodVisitor.visitJumpInsn(Opcodes.GOTO, label2);
                                        label3 = label6;
                                    }
                                    methodVisitor.visitLabel(label3);
                                    methodVisitor.visitVarInsn(25, 1);
                                    if (context.writeDirect) {
                                        methodVisitor.visitVarInsn(25, context.var("object"));
                                    } else {
                                        methodVisitor.visitVarInsn(25, Context.processValue);
                                    }
                                    if (format != 0) {
                                        methodVisitor.visitLdcInsn(format);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
                                    } else {
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        if ((fieldInfo.fieldType instanceof Class) && ((Class) fieldInfo.fieldType).isPrimitive()) {
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                        } else {
                                            if (fieldInfo.fieldClass == String.class) {
                                                methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc((Class<?>) String.class)));
                                            } else {
                                                methodVisitor.visitVarInsn(25, 0);
                                                methodVisitor.visitFieldInsn(180, context.className, fieldInfo.name + "_asm_fieldType", "Ljava/lang/reflect/Type;");
                                            }
                                            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.serialzeFeatures));
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                        }
                                    }
                                    methodVisitor.visitLabel(label2);
                                    _seperator(methodVisitor, context);
                                }

                                private void _before(MethodVisitor methodVisitor, Context context) {
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitVarInsn(25, 1);
                                    methodVisitor.visitVarInsn(25, 2);
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JavaBeanSerializer, "writeBefore", "(L" + JSONSerializer + ";Ljava/lang/Object;C)C");
                                    methodVisitor.visitVarInsn(54, context.var("seperator"));
                                }

                                private void _after(MethodVisitor methodVisitor, Context context) {
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitVarInsn(25, 1);
                                    methodVisitor.visitVarInsn(25, 2);
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JavaBeanSerializer, "writeAfter", "(L" + JSONSerializer + ";Ljava/lang/Object;C)C");
                                    methodVisitor.visitVarInsn(54, context.var("seperator"));
                                }

                                private void _notWriteDefault(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
                                    if (context.writeDirect) {
                                        return;
                                    }
                                    Label label2 = new Label();
                                    methodVisitor.visitVarInsn(21, context.var("notWriteDefaultValue"));
                                    methodVisitor.visitJumpInsn(Opcodes.IFEQ, label2);
                                    Class<?> cls = fieldInfo.fieldClass;
                                    if (cls == Boolean.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("boolean"));
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                    } else if (cls == Byte.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("byte"));
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                    } else if (cls == Short.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("short"));
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                    } else if (cls == Integer.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("int"));
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                    } else if (cls == Long.TYPE) {
                                        methodVisitor.visitVarInsn(22, context.var("long"));
                                        methodVisitor.visitInsn(9);
                                        methodVisitor.visitInsn(Opcodes.LCMP);
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                    } else if (cls == Float.TYPE) {
                                        methodVisitor.visitVarInsn(23, context.var("float"));
                                        methodVisitor.visitInsn(11);
                                        methodVisitor.visitInsn(Opcodes.FCMPL);
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                    } else if (cls == Double.TYPE) {
                                        methodVisitor.visitVarInsn(24, context.var("double"));
                                        methodVisitor.visitInsn(14);
                                        methodVisitor.visitInsn(Opcodes.DCMPL);
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                    }
                                    methodVisitor.visitLabel(label2);
                                }

                                private void _apply(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    Class<?> cls = fieldInfo.fieldClass;
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitVarInsn(25, 1);
                                    methodVisitor.visitVarInsn(25, 2);
                                    methodVisitor.visitVarInsn(25, Context.fieldName);
                                    if (cls == Byte.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("byte"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                                    } else if (cls == Short.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("short"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                                    } else if (cls == Integer.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("int"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                    } else if (cls == Character.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("char"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
                                    } else if (cls == Long.TYPE) {
                                        methodVisitor.visitVarInsn(22, context.var("long", 2));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                                    } else if (cls == Float.TYPE) {
                                        methodVisitor.visitVarInsn(23, context.var("float"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                                    } else if (cls == Double.TYPE) {
                                        methodVisitor.visitVarInsn(24, context.var("double", 2));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                                    } else if (cls == Boolean.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("boolean"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
                                    } else if (cls == BigDecimal.class) {
                                        methodVisitor.visitVarInsn(25, context.var("decimal"));
                                    } else if (cls == String.class) {
                                        methodVisitor.visitVarInsn(25, context.var("string"));
                                    } else if (cls.isEnum()) {
                                        methodVisitor.visitVarInsn(25, context.var("enum"));
                                    } else if (List.class.isAssignableFrom(cls)) {
                                        methodVisitor.visitVarInsn(25, context.var("list"));
                                    } else {
                                        methodVisitor.visitVarInsn(25, context.var("object"));
                                    }
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JavaBeanSerializer, "apply", "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z");
                                }

                                private void _processValue(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context, Label label) {
                                    Label label2 = new Label();
                                    Class<?> cls = fieldInfo.fieldClass;
                                    if (cls.isPrimitive()) {
                                        Label label3 = new Label();
                                        methodVisitor.visitVarInsn(21, context.var("checkValue"));
                                        methodVisitor.visitJumpInsn(Opcodes.IFNE, label3);
                                        methodVisitor.visitInsn(1);
                                        methodVisitor.visitInsn(89);
                                        methodVisitor.visitVarInsn(58, Context.original);
                                        methodVisitor.visitVarInsn(58, Context.processValue);
                                        methodVisitor.visitJumpInsn(Opcodes.GOTO, label2);
                                        methodVisitor.visitLabel(label3);
                                    }
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitVarInsn(25, 1);
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitLdcInsn(Integer.valueOf(context.getFieldOrinal(fieldInfo.name)));
                                    String str = JavaBeanSerializer;
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "getBeanContext", "(I)" + ASMUtils.desc((Class<?>) BeanContext.class));
                                    methodVisitor.visitVarInsn(25, 2);
                                    methodVisitor.visitVarInsn(25, Context.fieldName);
                                    if (cls == Byte.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("byte"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                                        methodVisitor.visitInsn(89);
                                        methodVisitor.visitVarInsn(58, Context.original);
                                    } else if (cls == Short.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("short"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                                        methodVisitor.visitInsn(89);
                                        methodVisitor.visitVarInsn(58, Context.original);
                                    } else if (cls == Integer.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("int"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                        methodVisitor.visitInsn(89);
                                        methodVisitor.visitVarInsn(58, Context.original);
                                    } else if (cls == Character.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("char"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
                                        methodVisitor.visitInsn(89);
                                        methodVisitor.visitVarInsn(58, Context.original);
                                    } else if (cls == Long.TYPE) {
                                        methodVisitor.visitVarInsn(22, context.var("long", 2));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                                        methodVisitor.visitInsn(89);
                                        methodVisitor.visitVarInsn(58, Context.original);
                                    } else if (cls == Float.TYPE) {
                                        methodVisitor.visitVarInsn(23, context.var("float"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                                        methodVisitor.visitInsn(89);
                                        methodVisitor.visitVarInsn(58, Context.original);
                                    } else if (cls == Double.TYPE) {
                                        methodVisitor.visitVarInsn(24, context.var("double", 2));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                                        methodVisitor.visitInsn(89);
                                        methodVisitor.visitVarInsn(58, Context.original);
                                    } else if (cls == Boolean.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("boolean"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
                                        methodVisitor.visitInsn(89);
                                        methodVisitor.visitVarInsn(58, Context.original);
                                    } else if (cls == BigDecimal.class) {
                                        methodVisitor.visitVarInsn(25, context.var("decimal"));
                                        methodVisitor.visitVarInsn(58, Context.original);
                                        methodVisitor.visitVarInsn(25, Context.original);
                                    } else if (cls == String.class) {
                                        methodVisitor.visitVarInsn(25, context.var("string"));
                                        methodVisitor.visitVarInsn(58, Context.original);
                                        methodVisitor.visitVarInsn(25, Context.original);
                                    } else if (cls.isEnum()) {
                                        methodVisitor.visitVarInsn(25, context.var("enum"));
                                        methodVisitor.visitVarInsn(58, Context.original);
                                        methodVisitor.visitVarInsn(25, Context.original);
                                    } else if (List.class.isAssignableFrom(cls)) {
                                        methodVisitor.visitVarInsn(25, context.var("list"));
                                        methodVisitor.visitVarInsn(58, Context.original);
                                        methodVisitor.visitVarInsn(25, Context.original);
                                    } else {
                                        methodVisitor.visitVarInsn(25, context.var("object"));
                                        methodVisitor.visitVarInsn(58, Context.original);
                                        methodVisitor.visitVarInsn(25, Context.original);
                                    }
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "processValue", "(L" + JSONSerializer + ";" + ASMUtils.desc((Class<?>) BeanContext.class) + "Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;");
                                    methodVisitor.visitVarInsn(58, Context.processValue);
                                    methodVisitor.visitVarInsn(25, Context.original);
                                    methodVisitor.visitVarInsn(25, Context.processValue);
                                    methodVisitor.visitJumpInsn(Opcodes.IF_ACMPEQ, label2);
                                    _writeObject(methodVisitor, fieldInfo, context, label);
                                    methodVisitor.visitJumpInsn(Opcodes.GOTO, label);
                                    methodVisitor.visitLabel(label2);
                                }

                                private void _processKey(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    Label label = new Label();
                                    methodVisitor.visitVarInsn(21, context.var("hasNameFilters"));
                                    methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
                                    Class<?> cls = fieldInfo.fieldClass;
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitVarInsn(25, 1);
                                    methodVisitor.visitVarInsn(25, 2);
                                    methodVisitor.visitVarInsn(25, Context.fieldName);
                                    if (cls == Byte.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("byte"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                                    } else if (cls == Short.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("short"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                                    } else if (cls == Integer.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("int"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                    } else if (cls == Character.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("char"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
                                    } else if (cls == Long.TYPE) {
                                        methodVisitor.visitVarInsn(22, context.var("long", 2));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                                    } else if (cls == Float.TYPE) {
                                        methodVisitor.visitVarInsn(23, context.var("float"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                                    } else if (cls == Double.TYPE) {
                                        methodVisitor.visitVarInsn(24, context.var("double", 2));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                                    } else if (cls == Boolean.TYPE) {
                                        methodVisitor.visitVarInsn(21, context.var("boolean"));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
                                    } else if (cls == BigDecimal.class) {
                                        methodVisitor.visitVarInsn(25, context.var("decimal"));
                                    } else if (cls == String.class) {
                                        methodVisitor.visitVarInsn(25, context.var("string"));
                                    } else if (cls.isEnum()) {
                                        methodVisitor.visitVarInsn(25, context.var("enum"));
                                    } else if (List.class.isAssignableFrom(cls)) {
                                        methodVisitor.visitVarInsn(25, context.var("list"));
                                    } else {
                                        methodVisitor.visitVarInsn(25, context.var("object"));
                                    }
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JavaBeanSerializer, "processKey", "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;");
                                    methodVisitor.visitVarInsn(58, Context.fieldName);
                                    methodVisitor.visitLabel(label);
                                }

                                /* JADX WARN: Code duplicated, block: B:25:0x0094  */
                                /* JADX WARN: Code duplicated, block: B:44:0x0130  */
                                private void _if_write_null(MethodVisitor methodVisitor, FieldInfo fieldInfo, Context context) {
                                    int i;
                                    int mask;
                                    int mask2;
                                    Class<?> cls = fieldInfo.fieldClass;
                                    Label label = new Label();
                                    Label label2 = new Label();
                                    Label label3 = new Label();
                                    Label label4 = new Label();
                                    methodVisitor.visitLabel(label);
                                    JSONField annotation = fieldInfo.getAnnotation();
                                    int iM15of = annotation != null ? SerializerFeature.m15of(annotation.serialzeFeatures()) : 0;
                                    JSONType jSONType = context.beanInfo.jsonType;
                                    if (jSONType != null) {
                                        iM15of |= SerializerFeature.m15of(jSONType.serialzeFeatures());
                                    }
                                    if (cls == String.class) {
                                        mask = SerializerFeature.WriteMapNullValue.getMask();
                                        mask2 = SerializerFeature.WriteNullStringAsEmpty.getMask();
                                    } else if (Number.class.isAssignableFrom(cls)) {
                                        mask = SerializerFeature.WriteMapNullValue.getMask();
                                        mask2 = SerializerFeature.WriteNullNumberAsZero.getMask();
                                    } else if (Collection.class.isAssignableFrom(cls)) {
                                        mask = SerializerFeature.WriteMapNullValue.getMask();
                                        mask2 = SerializerFeature.WriteNullListAsEmpty.getMask();
                                    } else {
                                        if (Boolean.class == cls) {
                                            mask = SerializerFeature.WriteMapNullValue.getMask();
                                            mask2 = SerializerFeature.WriteNullBooleanAsFalse.getMask();
                                        } else {
                                            i = SerializerFeature.WRITE_MAP_NULL_FEATURES;
                                        }
                                        if ((iM15of & i) == 0) {
                                            methodVisitor.visitVarInsn(25, context.var("out"));
                                            methodVisitor.visitLdcInsn(Integer.valueOf(i));
                                            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "isEnabled", "(I)Z");
                                            methodVisitor.visitJumpInsn(Opcodes.IFEQ, label2);
                                        }
                                        methodVisitor.visitLabel(label3);
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(21, context.var("seperator"));
                                        String str = SerializeWriter;
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "write", "(I)V");
                                        _writeFieldName(methodVisitor, context);
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitLdcInsn(Integer.valueOf(iM15of));
                                        if (cls != String.class || cls == Character.class) {
                                            methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.WriteNullStringAsEmpty.mask));
                                        } else if (Number.class.isAssignableFrom(cls)) {
                                            methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.WriteNullNumberAsZero.mask));
                                        } else if (cls == Boolean.class) {
                                            methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.WriteNullBooleanAsFalse.mask));
                                        } else if (Collection.class.isAssignableFrom(cls) || cls.isArray()) {
                                            methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.WriteNullListAsEmpty.mask));
                                        } else {
                                            methodVisitor.visitLdcInsn(0);
                                        }
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "writeNull", "(II)V");
                                        _seperator(methodVisitor, context);
                                        methodVisitor.visitJumpInsn(Opcodes.GOTO, label4);
                                        methodVisitor.visitLabel(label2);
                                        methodVisitor.visitLabel(label4);
                                    }
                                    i = mask | mask2;
                                    if ((iM15of & i) == 0) {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitLdcInsn(Integer.valueOf(i));
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "isEnabled", "(I)Z");
                                        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label2);
                                    }
                                    methodVisitor.visitLabel(label3);
                                    methodVisitor.visitVarInsn(25, context.var("out"));
                                    methodVisitor.visitVarInsn(21, context.var("seperator"));
                                    String str2 = SerializeWriter;
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, "write", "(I)V");
                                    _writeFieldName(methodVisitor, context);
                                    methodVisitor.visitVarInsn(25, context.var("out"));
                                    methodVisitor.visitLdcInsn(Integer.valueOf(iM15of));
                                    if (cls != String.class) {
                                        methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.WriteNullStringAsEmpty.mask));
                                    } else {
                                        methodVisitor.visitLdcInsn(Integer.valueOf(SerializerFeature.WriteNullStringAsEmpty.mask));
                                    }
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, "writeNull", "(II)V");
                                    _seperator(methodVisitor, context);
                                    methodVisitor.visitJumpInsn(Opcodes.GOTO, label4);
                                    methodVisitor.visitLabel(label2);
                                    methodVisitor.visitLabel(label4);
                                }

                                private void _writeFieldName(MethodVisitor methodVisitor, Context context) {
                                    if (context.writeDirect) {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeFieldNameDirect", "(Ljava/lang/String;)V");
                                    } else {
                                        methodVisitor.visitVarInsn(25, context.var("out"));
                                        methodVisitor.visitVarInsn(25, Context.fieldName);
                                        methodVisitor.visitInsn(3);
                                        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, SerializeWriter, "writeFieldName", "(Ljava/lang/String;Z)V");
                                    }
                                }

                                private void _seperator(MethodVisitor methodVisitor, Context context) {
                                    methodVisitor.visitVarInsn(16, 44);
                                    methodVisitor.visitVarInsn(54, context.var("seperator"));
                                }

                                private void _getListFieldItemSer(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo, Class<?> cls) {
                                    Label label = new Label();
                                    methodVisitor.visitVarInsn(25, 0);
                                    String str = context.className;
                                    String str2 = fieldInfo.name + "_asm_list_item_ser_";
                                    String str3 = ObjectSerializer_desc;
                                    methodVisitor.visitFieldInsn(180, str, str2, str3);
                                    methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label);
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitVarInsn(25, 1);
                                    methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls)));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "getObjectWriter", "(Ljava/lang/Class;)" + str3);
                                    methodVisitor.visitFieldInsn(Opcodes.PUTFIELD, context.className, fieldInfo.name + "_asm_list_item_ser_", str3);
                                    methodVisitor.visitLabel(label);
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitFieldInsn(180, context.className, fieldInfo.name + "_asm_list_item_ser_", str3);
                                }

                                private void _getFieldSer(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
                                    Label label = new Label();
                                    methodVisitor.visitVarInsn(25, 0);
                                    String str = context.className;
                                    String str2 = fieldInfo.name + "_asm_ser_";
                                    String str3 = ObjectSerializer_desc;
                                    methodVisitor.visitFieldInsn(180, str, str2, str3);
                                    methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label);
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitVarInsn(25, 1);
                                    methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
                                    methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONSerializer, "getObjectWriter", "(Ljava/lang/Class;)" + str3);
                                    methodVisitor.visitFieldInsn(Opcodes.PUTFIELD, context.className, fieldInfo.name + "_asm_ser_", str3);
                                    methodVisitor.visitLabel(label);
                                    methodVisitor.visitVarInsn(25, 0);
                                    methodVisitor.visitFieldInsn(180, context.className, fieldInfo.name + "_asm_ser_", str3);
                                }
                            }
