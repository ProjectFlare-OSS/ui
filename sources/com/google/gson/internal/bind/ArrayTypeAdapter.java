package com.google.gson.internal.bind;

import defpackage.a44;
import defpackage.jq1;
import defpackage.sg0;
import defpackage.uq1;
import defpackage.x34;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ArrayTypeAdapter<E> extends com.google.gson.b {
    public static final x34 c = new x34() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // defpackage.x34
        public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
            Type type = a44Var.b;
            boolean z = type instanceof GenericArrayType;
            if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new ArrayTypeAdapter(aVar, aVar.e(new a44(genericComponentType)), sg0.C(genericComponentType));
        }
    };
    public final Class a;
    public final com.google.gson.b b;

    public ArrayTypeAdapter(com.google.gson.a aVar, com.google.gson.b bVar, Class cls) {
        this.b = new TypeAdapterRuntimeTypeWrapper(aVar, bVar, cls);
        this.a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) throws IOException {
        if (jq1Var.f0() == 9) {
            jq1Var.b0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jq1Var.b();
        while (jq1Var.K()) {
            arrayList.add(((TypeAdapterRuntimeTypeWrapper) this.b).b.b(jq1Var));
        }
        jq1Var.h();
        int size = arrayList.size();
        Class cls = this.a;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) throws IOException {
        if (obj == null) {
            uq1Var.u();
            return;
        }
        uq1Var.c();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.b.c(uq1Var, Array.get(obj, i));
        }
        uq1Var.h();
    }
}
