package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.b80;
import defpackage.c80;
import defpackage.iv1;
import defpackage.kz2;
import defpackage.ny;
import defpackage.p80;
import defpackage.r24;
import defpackage.t24;
import defpackage.t83;
import defpackage.tk3;
import defpackage.w24;
import defpackage.yn0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t24 lambda$getComponents$0(p80 p80Var) {
        w24.b((Context) p80Var.a(Context.class));
        return w24.a().c(ny.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t24 lambda$getComponents$1(p80 p80Var) {
        w24.b((Context) p80Var.a(Context.class));
        return w24.a().c(ny.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t24 lambda$getComponents$2(p80 p80Var) {
        w24.b((Context) p80Var.a(Context.class));
        return w24.a().c(ny.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c80> getComponents() {
        b80 b80VarB = c80.b(t24.class);
        b80VarB.a = LIBRARY_NAME;
        b80VarB.a(yn0.b(Context.class));
        b80VarB.f = new tk3(11);
        c80 c80VarB = b80VarB.b();
        b80 b80VarA = c80.a(new kz2(iv1.class, t24.class));
        b80VarA.a(yn0.b(Context.class));
        b80VarA.f = new tk3(12);
        c80 c80VarB2 = b80VarA.b();
        b80 b80VarA2 = c80.a(new kz2(r24.class, t24.class));
        b80VarA2.a(yn0.b(Context.class));
        b80VarA2.f = new tk3(13);
        return Arrays.asList(c80VarB, c80VarB2, b80VarA2.b(), t83.i(LIBRARY_NAME, "19.0.0"));
    }
}
