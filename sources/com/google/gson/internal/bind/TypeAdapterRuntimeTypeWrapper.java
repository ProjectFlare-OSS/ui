package com.google.gson.internal.bind;

import defpackage.jq1;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
final class TypeAdapterRuntimeTypeWrapper<T> extends com.google.gson.b {
    public final com.google.gson.a a;
    public final com.google.gson.b b;
    public final Type c;

    public TypeAdapterRuntimeTypeWrapper(com.google.gson.a aVar, com.google.gson.b bVar, Type type) {
        this.a = aVar;
        this.b = bVar;
        this.c = type;
    }

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) {
        return this.b.b(jq1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
    @Override // com.google.gson.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(defpackage.uq1 r4, java.lang.Object r5) {
        /*
            r3 = this;
            java.lang.reflect.Type r0 = r3.c
            if (r5 == 0) goto L11
            boolean r1 = r0 instanceof java.lang.Class
            if (r1 != 0) goto Lc
            boolean r1 = r0 instanceof java.lang.reflect.TypeVariable
            if (r1 == 0) goto L11
        Lc:
            java.lang.Class r1 = r5.getClass()
            goto L12
        L11:
            r1 = r0
        L12:
            com.google.gson.b r2 = r3.b
            if (r1 == r0) goto L3d
            a44 r0 = new a44
            r0.<init>(r1)
            com.google.gson.a r3 = r3.a
            com.google.gson.b r3 = r3.e(r0)
            boolean r0 = r3 instanceof com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
            if (r0 != 0) goto L26
            goto L3c
        L26:
            r0 = r2
        L27:
            boolean r1 = r0 instanceof com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
            if (r1 == 0) goto L37
            r1 = r0
            com.google.gson.internal.bind.SerializationDelegatingTypeAdapter r1 = (com.google.gson.internal.bind.SerializationDelegatingTypeAdapter) r1
            com.google.gson.b r1 = r1.d()
            if (r1 != r0) goto L35
            goto L37
        L35:
            r0 = r1
            goto L27
        L37:
            boolean r0 = r0 instanceof com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
            if (r0 != 0) goto L3c
            goto L3d
        L3c:
            r2 = r3
        L3d:
            r2.c(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.c(uq1, java.lang.Object):void");
    }
}
