package com.google.gson;

import com.google.gson.internal.bind.SerializationDelegatingTypeAdapter;
import defpackage.jq1;
import defpackage.uq1;
import defpackage.xw;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
class Gson$FutureTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {
    public b a = null;

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) {
        b bVar = this.a;
        if (bVar != null) {
            return bVar.b(jq1Var);
        }
        xw.p("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.c(uq1Var, obj);
        } else {
            xw.p("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
    }

    @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    public final b d() {
        b bVar = this.a;
        if (bVar != null) {
            return bVar;
        }
        xw.p("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }
}
