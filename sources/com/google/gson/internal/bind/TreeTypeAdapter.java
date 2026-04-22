package com.google.gson.internal.bind;

import defpackage.a44;
import defpackage.eq1;
import defpackage.jq1;
import defpackage.lq1;
import defpackage.qg0;
import defpackage.uq1;
import defpackage.wp1;
import defpackage.x34;
import defpackage.xp1;
import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class TreeTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {
    public final lq1 a;
    public final wp1 b;
    public final com.google.gson.a c;
    public final a44 d;
    public final x34 e;
    public final boolean f;
    public volatile com.google.gson.b g;

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class SingleTypeFactory implements x34 {
        @Override // defpackage.x34
        public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
            a44Var.getClass();
            throw null;
        }
    }

    public TreeTypeAdapter(lq1 lq1Var, wp1 wp1Var, com.google.gson.a aVar, a44 a44Var, x34 x34Var, boolean z) {
        this.a = lq1Var;
        this.b = wp1Var;
        this.c = aVar;
        this.d = a44Var;
        this.e = x34Var;
        this.f = z;
    }

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) {
        wp1 wp1Var = this.b;
        if (wp1Var == null) {
            com.google.gson.b bVarF = this.g;
            if (bVarF == null) {
                bVarF = this.c.f(this.e, this.d);
                this.g = bVarF;
            }
            return bVarF.b(jq1Var);
        }
        xp1 xp1VarJ = qg0.J(jq1Var);
        if (this.f) {
            xp1VarJ.getClass();
            if (xp1VarJ instanceof eq1) {
                return null;
            }
        }
        Type type = this.d.b;
        return wp1Var.a(xp1VarJ);
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) throws IOException {
        lq1 lq1Var = this.a;
        if (lq1Var == null) {
            com.google.gson.b bVarF = this.g;
            if (bVarF == null) {
                bVarF = this.c.f(this.e, this.d);
                this.g = bVarF;
            }
            bVarF.c(uq1Var, obj);
            return;
        }
        if (this.f && obj == null) {
            uq1Var.u();
            return;
        }
        Type type = this.d.b;
        b.z.c(uq1Var, lq1Var.b(obj));
    }

    @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    public final com.google.gson.b d() {
        if (this.a != null) {
            return this;
        }
        com.google.gson.b bVar = this.g;
        if (bVar != null) {
            return bVar;
        }
        com.google.gson.b bVarF = this.c.f(this.e, this.d);
        this.g = bVarF;
        return bVarF;
    }
}
