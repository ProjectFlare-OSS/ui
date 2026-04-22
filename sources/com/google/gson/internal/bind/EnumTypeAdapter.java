package com.google.gson.internal.bind;

import defpackage.a44;
import defpackage.jq1;
import defpackage.uq1;
import defpackage.wg3;
import defpackage.x34;
import defpackage.xw;
import java.io.IOException;
import java.lang.Enum;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
class EnumTypeAdapter<T extends Enum<T>> extends com.google.gson.b {
    public static final x34 d = new x34() { // from class: com.google.gson.internal.bind.EnumTypeAdapter.1
        @Override // defpackage.x34
        public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
            Class superclass = a44Var.a;
            if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                return null;
            }
            if (!superclass.isEnum()) {
                superclass = superclass.getSuperclass();
            }
            return new EnumTypeAdapter(superclass);
        }
    };
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();

    public EnumTypeAdapter(Class cls) {
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i] = field;
                    i++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum r5 = (Enum) field2.get(null);
                String strName = r5.name();
                String string = r5.toString();
                wg3 wg3Var = (wg3) field2.getAnnotation(wg3.class);
                if (wg3Var != null) {
                    strName = wg3Var.value();
                    for (String str : wg3Var.alternate()) {
                        this.a.put(str, r5);
                    }
                }
                this.a.put(strName, r5);
                this.b.put(string, r5);
                this.c.put(r5, strName);
            }
        } catch (IllegalAccessException e) {
            xw.i(e);
            throw null;
        }
    }

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) throws IOException {
        if (jq1Var.f0() == 9) {
            jq1Var.b0();
            return null;
        }
        String strD0 = jq1Var.d0();
        Enum r0 = (Enum) this.a.get(strD0);
        return r0 == null ? (Enum) this.b.get(strD0) : r0;
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) throws IOException {
        Enum r2 = (Enum) obj;
        uq1Var.Z(r2 == null ? null : (String) this.c.get(r2));
    }
}
