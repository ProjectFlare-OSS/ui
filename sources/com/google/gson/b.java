package com.google.gson;

import defpackage.jq1;
import defpackage.uq1;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public final b a() {
        return !(this instanceof TypeAdapter$NullSafeTypeAdapter) ? new b() { // from class: com.google.gson.TypeAdapter$NullSafeTypeAdapter
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                if (jq1Var.f0() != 9) {
                    return this.a.b(jq1Var);
                }
                jq1Var.b0();
                return null;
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) throws IOException {
                if (obj == null) {
                    uq1Var.u();
                } else {
                    this.a.c(uq1Var, obj);
                }
            }

            public final String toString() {
                return "NullSafeTypeAdapter[" + this.a + "]";
            }
        } : this;
    }

    public abstract Object b(jq1 jq1Var);

    public abstract void c(uq1 uq1Var, Object obj);
}
