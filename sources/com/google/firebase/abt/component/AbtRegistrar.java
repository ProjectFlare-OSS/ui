package com.google.firebase.abt.component;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.b80;
import defpackage.c80;
import defpackage.mb;
import defpackage.p80;
import defpackage.t83;
import defpackage.v2;
import defpackage.y2;
import defpackage.yn0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ v2 lambda$getComponents$0(p80 p80Var) {
        return new v2((Context) p80Var.a(Context.class), p80Var.c(mb.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c80> getComponents() {
        b80 b80VarB = c80.b(v2.class);
        b80VarB.a = LIBRARY_NAME;
        b80VarB.a(yn0.b(Context.class));
        b80VarB.a(new yn0(0, 1, mb.class));
        b80VarB.f = new y2(0);
        return Arrays.asList(b80VarB.b(), t83.i(LIBRARY_NAME, "21.1.1"));
    }
}
