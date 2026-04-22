package com.google.gson.internal.bind;

import defpackage.a44;
import defpackage.jq1;
import defpackage.jx1;
import defpackage.nm4;
import defpackage.s82;
import defpackage.uq1;
import defpackage.x34;
import defpackage.xw;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ObjectTypeAdapter extends com.google.gson.b {
    public static final x34 c = new AnonymousClass1(1);
    public final com.google.gson.a a;
    public final int b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    class AnonymousClass1 implements x34 {
        public final /* synthetic */ int a;

        public AnonymousClass1(int i) {
            this.a = i;
        }

        @Override // defpackage.x34
        public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
            if (a44Var.a == Object.class) {
                return new ObjectTypeAdapter(aVar, this.a);
            }
            return null;
        }
    }

    public ObjectTypeAdapter(com.google.gson.a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    public static x34 d(int i) {
        return i == 1 ? c : new AnonymousClass1(i);
    }

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) throws IOException {
        Object arrayList;
        Serializable arrayList2;
        int iF0 = jq1Var.f0();
        int iQ = nm4.q(iF0);
        if (iQ == 0) {
            jq1Var.b();
            arrayList = new ArrayList();
        } else if (iQ != 2) {
            arrayList = null;
        } else {
            jq1Var.c();
            arrayList = new jx1(true);
        }
        if (arrayList == null) {
            return e(iF0, jq1Var);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jq1Var.K()) {
                String strZ = arrayList instanceof Map ? jq1Var.Z() : null;
                int iF02 = jq1Var.f0();
                int iQ2 = nm4.q(iF02);
                if (iQ2 == 0) {
                    jq1Var.b();
                    arrayList2 = new ArrayList();
                } else if (iQ2 != 2) {
                    arrayList2 = null;
                } else {
                    jq1Var.c();
                    arrayList2 = new jx1(true);
                }
                boolean z = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = e(iF02, jq1Var);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(strZ, arrayList2);
                }
                if (z) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    jq1Var.h();
                } else {
                    jq1Var.n();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) throws IOException {
        if (obj == null) {
            uq1Var.u();
            return;
        }
        com.google.gson.b bVarE = this.a.e(new a44(obj.getClass()));
        if (!(bVarE instanceof ObjectTypeAdapter)) {
            bVarE.c(uq1Var, obj);
        } else {
            uq1Var.d();
            uq1Var.n();
        }
    }

    public final Serializable e(int i, jq1 jq1Var) throws IOException {
        int iQ = nm4.q(i);
        if (iQ == 5) {
            return jq1Var.d0();
        }
        if (iQ == 6) {
            return s82.b(this.b, jq1Var);
        }
        if (iQ == 7) {
            return Boolean.valueOf(jq1Var.V());
        }
        if (iQ == 8) {
            jq1Var.b0();
            return null;
        }
        xw.p("Unexpected token: ".concat(nm4.t(i)));
        return null;
    }
}
