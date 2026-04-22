package com.google.gson.internal.bind;

import defpackage.a44;
import defpackage.jq1;
import defpackage.mq1;
import defpackage.nm4;
import defpackage.s82;
import defpackage.uq1;
import defpackage.x34;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class NumberTypeAdapter extends com.google.gson.b {
    public static final x34 b = d(2);
    public final int a;

    public NumberTypeAdapter(int i) {
        this.a = i;
    }

    public static x34 d(int i) {
        return new x34() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // defpackage.x34
            public final com.google.gson.b a(com.google.gson.a aVar, a44 a44Var) {
                if (a44Var.a == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) throws IOException {
        int iF0 = jq1Var.f0();
        int iQ = nm4.q(iF0);
        if (iQ == 5 || iQ == 6) {
            return s82.b(this.a, jq1Var);
        }
        if (iQ == 8) {
            jq1Var.b0();
            return null;
        }
        throw new mq1("Expecting number, got: " + nm4.t(iF0) + "; at path " + jq1Var.q());
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) throws IOException {
        uq1Var.Y((Number) obj);
    }
}
