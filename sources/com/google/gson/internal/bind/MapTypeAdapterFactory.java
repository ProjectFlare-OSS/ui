package com.google.gson.internal.bind;

import defpackage.a44;
import defpackage.iq1;
import defpackage.jq1;
import defpackage.mq1;
import defpackage.oq1;
import defpackage.rl5;
import defpackage.sg0;
import defpackage.tg2;
import defpackage.u11;
import defpackage.uq1;
import defpackage.x34;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class MapTypeAdapterFactory implements x34 {
    public final rl5 a;

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public final class Adapter<K, V> extends com.google.gson.b {
        public final com.google.gson.b a;
        public final com.google.gson.b b;
        public final tg2 c;

        public Adapter(MapTypeAdapterFactory mapTypeAdapterFactory, com.google.gson.b bVar, com.google.gson.b bVar2, tg2 tg2Var) {
            this.a = bVar;
            this.b = bVar2;
            this.c = tg2Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.b
        public final Object b(jq1 jq1Var) throws IOException {
            int iF0 = jq1Var.f0();
            if (iF0 == 9) {
                jq1Var.b0();
                return null;
            }
            Map map = (Map) this.c.h();
            if (iF0 == 1) {
                jq1Var.b();
                while (jq1Var.K()) {
                    jq1Var.b();
                    Object objB = ((TypeAdapterRuntimeTypeWrapper) this.a).b.b(jq1Var);
                    if (map.put(objB, ((TypeAdapterRuntimeTypeWrapper) this.b).b.b(jq1Var)) != null) {
                        throw new mq1("duplicate key: " + objB);
                    }
                    jq1Var.h();
                }
                jq1Var.h();
                return map;
            }
            jq1Var.c();
            while (jq1Var.K()) {
                u11.b.getClass();
                if (jq1Var instanceof oq1) {
                    oq1 oq1Var = (oq1) jq1Var;
                    oq1Var.p0(5);
                    Map.Entry entry = (Map.Entry) ((Iterator) oq1Var.t0()).next();
                    oq1Var.v0(entry.getValue());
                    oq1Var.v0(new iq1((String) entry.getKey()));
                } else {
                    int iE = jq1Var.g;
                    if (iE == 0) {
                        iE = jq1Var.e();
                    }
                    if (iE == 13) {
                        jq1Var.g = 9;
                    } else if (iE == 12) {
                        jq1Var.g = 8;
                    } else {
                        if (iE != 14) {
                            throw jq1Var.o0("a name");
                        }
                        jq1Var.g = 10;
                    }
                }
                Object objB2 = ((TypeAdapterRuntimeTypeWrapper) this.a).b.b(jq1Var);
                if (map.put(objB2, ((TypeAdapterRuntimeTypeWrapper) this.b).b.b(jq1Var)) != null) {
                    throw new mq1("duplicate key: " + objB2);
                }
            }
            jq1Var.n();
            return map;
        }

        @Override // com.google.gson.b
        public final void c(uq1 uq1Var, Object obj) throws IOException {
            Map map = (Map) obj;
            if (map == null) {
                uq1Var.u();
                return;
            }
            uq1Var.d();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                uq1Var.p(String.valueOf(entry.getKey()));
                this.b.c(uq1Var, entry.getValue());
            }
            uq1Var.n();
        }
    }

    public MapTypeAdapterFactory(rl5 rl5Var) {
        this.a = rl5Var;
    }

    @Override // defpackage.x34
    public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
        Type[] actualTypeArguments;
        Type type = a44Var.b;
        Class cls = a44Var.a;
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (Properties.class.isAssignableFrom(cls)) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            Type typeF = sg0.F(type, cls, Map.class);
            actualTypeArguments = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        Type type3 = actualTypeArguments[1];
        return new Adapter(this, new TypeAdapterRuntimeTypeWrapper(aVar, (type2 == Boolean.TYPE || type2 == Boolean.class) ? b.c : aVar.e(new a44(type2)), type2), new TypeAdapterRuntimeTypeWrapper(aVar, aVar.e(new a44(type3)), type3), this.a.b(a44Var, false));
    }
}
