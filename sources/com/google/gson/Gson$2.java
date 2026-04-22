package com.google.gson;

import defpackage.jq1;
import defpackage.uq1;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
class Gson$2 extends b {
    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) throws IOException {
        if (jq1Var.f0() != 9) {
            return Float.valueOf((float) jq1Var.W());
        }
        jq1Var.b0();
        return null;
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) throws IOException {
        Number numberValueOf = (Number) obj;
        if (numberValueOf == null) {
            uq1Var.u();
            return;
        }
        float fFloatValue = numberValueOf.floatValue();
        a.a(fFloatValue);
        if (!(numberValueOf instanceof Float)) {
            numberValueOf = Float.valueOf(fFloatValue);
        }
        uq1Var.Y(numberValueOf);
    }
}
