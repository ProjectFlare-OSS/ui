package com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer;

import com.google.gson.a;
import com.google.gson.b;
import defpackage.a44;
import defpackage.jq1;
import defpackage.mq1;
import defpackage.uq1;
import defpackage.x34;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class LenientTypeAdapterFactory implements x34 {
    @Override // defpackage.x34
    public final b a(a aVar, a44 a44Var) {
        a44Var.getClass();
        final b bVarF = aVar.f(this, a44Var);
        return new b() { // from class: com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer.LenientTypeAdapterFactory$create$1
            @Override // com.google.gson.b
            public final Object b(jq1 jq1Var) throws IOException {
                jq1Var.getClass();
                try {
                    return bVarF.b(jq1Var);
                } catch (mq1 unused) {
                    jq1Var.m0();
                    return null;
                }
            }

            @Override // com.google.gson.b
            public final void c(uq1 uq1Var, Object obj) {
                bVarF.c(uq1Var, obj);
            }
        };
    }
}
