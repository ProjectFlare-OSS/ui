package com.google.gson.internal.bind;

import defpackage.a44;
import defpackage.jq1;
import defpackage.rl5;
import defpackage.sg0;
import defpackage.tg2;
import defpackage.uq1;
import defpackage.x34;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class CollectionTypeAdapterFactory implements x34 {
    public final rl5 a;

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class Adapter<E> extends com.google.gson.b {
        public final com.google.gson.b a;
        public final tg2 b;

        public Adapter(com.google.gson.b bVar, tg2 tg2Var) {
            this.a = bVar;
            this.b = tg2Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.b
        public final Object b(jq1 jq1Var) throws IOException {
            if (jq1Var.f0() == 9) {
                jq1Var.b0();
                return null;
            }
            Collection collection = (Collection) this.b.h();
            jq1Var.b();
            while (jq1Var.K()) {
                collection.add(((TypeAdapterRuntimeTypeWrapper) this.a).b.b(jq1Var));
            }
            jq1Var.h();
            return collection;
        }

        @Override // com.google.gson.b
        public final void c(uq1 uq1Var, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                uq1Var.u();
                return;
            }
            uq1Var.c();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.a.c(uq1Var, it.next());
            }
            uq1Var.h();
        }
    }

    public CollectionTypeAdapterFactory(rl5 rl5Var) {
        this.a = rl5Var;
    }

    @Override // defpackage.x34
    public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
        Type type = a44Var.b;
        Class cls = a44Var.a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        Type typeF = sg0.F(type, cls, Collection.class);
        Class cls2 = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments()[0] : Object.class;
        return new Adapter(new TypeAdapterRuntimeTypeWrapper(aVar, aVar.e(new a44(cls2)), cls2), this.a.b(a44Var, false));
    }
}
