package com.google.gson.internal.bind;

import defpackage.a44;
import defpackage.lq1;
import defpackage.op1;
import defpackage.rl5;
import defpackage.sg0;
import defpackage.wp1;
import defpackage.x34;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements x34 {
    public static final x34 c;
    public static final x34 d;
    public final rl5 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        int i = 0;
        c = new DummyTypeAdapterFactory(i);
        d = new DummyTypeAdapterFactory(i);
    }

    public JsonAdapterAnnotationTypeAdapterFactory(rl5 rl5Var) {
        this.a = rl5Var;
    }

    @Override // defpackage.x34
    public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
        op1 op1Var = (op1) a44Var.a.getAnnotation(op1.class);
        if (op1Var == null) {
            return null;
        }
        return b(this.a, aVar, a44Var, op1Var, true);
    }

    public final com.google.gson.b b(rl5 rl5Var, com.google.gson.a aVar, a44 a44Var, op1 op1Var, boolean z) {
        com.google.gson.b bVarA;
        Object objH = rl5Var.b(new a44(op1Var.value()), true).h();
        boolean zNullSafe = op1Var.nullSafe();
        if (objH instanceof com.google.gson.b) {
            bVarA = (com.google.gson.b) objH;
        } else if (objH instanceof x34) {
            x34 x34Var = (x34) objH;
            if (z) {
                x34 x34Var2 = (x34) this.b.putIfAbsent(a44Var.a, x34Var);
                if (x34Var2 != null) {
                    x34Var = x34Var2;
                }
            }
            bVarA = x34Var.a(aVar, a44Var);
        } else {
            boolean z2 = objH instanceof lq1;
            if (!z2 && !(objH instanceof wp1)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objH.getClass().getName() + " as a @JsonAdapter for " + sg0.f0(a44Var.b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            TreeTypeAdapter treeTypeAdapter = new TreeTypeAdapter(z2 ? (lq1) objH : null, objH instanceof wp1 ? (wp1) objH : null, aVar, a44Var, z ? c : d, zNullSafe);
            zNullSafe = false;
            bVarA = treeTypeAdapter;
        }
        return (bVarA == null || !zNullSafe) ? bVarA : bVarA.a();
    }

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static class DummyTypeAdapterFactory implements x34 {
        private DummyTypeAdapterFactory() {
        }

        @Override // defpackage.x34
        public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
            throw new AssertionError("Factory should not be used");
        }

        public /* synthetic */ DummyTypeAdapterFactory(int i) {
            this();
        }
    }
}
