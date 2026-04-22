package com.google.gson.internal;

import com.google.gson.a;
import com.google.gson.b;
import defpackage.a44;
import defpackage.b43;
import defpackage.jq1;
import defpackage.pk4;
import defpackage.t83;
import defpackage.uq1;
import defpackage.x34;
import defpackage.xw;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class Excluder implements x34, Cloneable {
    public static final Excluder c = new Excluder();
    public final List a;
    public final List b;

    public Excluder() {
        List list = Collections.EMPTY_LIST;
        this.a = list;
        this.b = list;
    }

    @Override // defpackage.x34
    public final b a(final a aVar, final a44 a44Var) {
        Class cls = a44Var.a;
        final boolean zC = c(cls, true);
        final boolean zC2 = c(cls, false);
        if (zC || zC2) {
            return new b() { // from class: com.google.gson.internal.Excluder.1
                public volatile b a;

                @Override // com.google.gson.b
                public final Object b(jq1 jq1Var) throws IOException {
                    if (zC2) {
                        jq1Var.m0();
                        return null;
                    }
                    b bVarF = this.a;
                    if (bVarF == null) {
                        bVarF = aVar.f(Excluder.this, a44Var);
                        this.a = bVarF;
                    }
                    return bVarF.b(jq1Var);
                }

                @Override // com.google.gson.b
                public final void c(uq1 uq1Var, Object obj) throws IOException {
                    if (zC) {
                        uq1Var.u();
                        return;
                    }
                    b bVarF = this.a;
                    if (bVarF == null) {
                        bVarF = aVar.f(Excluder.this, a44Var);
                        this.a = bVarF;
                    }
                    bVarF.c(uq1Var, obj);
                }
            };
        }
        return null;
    }

    public final boolean c(Class cls, boolean z) {
        if (!z && !Enum.class.isAssignableFrom(cls)) {
            t83 t83Var = b43.a;
            if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
                return true;
            }
        }
        Iterator it = (z ? this.a : this.b).iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
        return false;
    }

    public final Object clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            xw.i(e);
            return null;
        }
    }
}
