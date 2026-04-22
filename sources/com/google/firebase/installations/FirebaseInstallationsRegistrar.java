package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.a11;
import defpackage.a80;
import defpackage.b80;
import defpackage.c80;
import defpackage.eu;
import defpackage.f11;
import defpackage.g11;
import defpackage.ke1;
import defpackage.kz2;
import defpackage.le1;
import defpackage.mg3;
import defpackage.p80;
import defpackage.t83;
import defpackage.up;
import defpackage.yn0;
import defpackage.zz0;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static g11 lambda$getComponents$0(p80 p80Var) {
        return new f11((a11) p80Var.a(a11.class), p80Var.c(le1.class), (ExecutorService) p80Var.h(new kz2(up.class, ExecutorService.class)), new mg3((Executor) p80Var.h(new kz2(eu.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c80> getComponents() {
        b80 b80VarB = c80.b(g11.class);
        b80VarB.a = LIBRARY_NAME;
        b80VarB.a(yn0.b(a11.class));
        int i = 0;
        b80VarB.a(new yn0(0, 1, le1.class));
        b80VarB.a(new yn0(new kz2(up.class, ExecutorService.class), 1, 0));
        b80VarB.a(new yn0(new kz2(eu.class, Executor.class), 1, 0));
        b80VarB.f = new zz0(6);
        c80 c80VarB = b80VarB.b();
        ke1 ke1Var = new ke1(i);
        b80 b80VarB2 = c80.b(ke1.class);
        b80VarB2.e = 1;
        b80VarB2.f = new a80(i, ke1Var);
        return Arrays.asList(c80VarB, b80VarB2.b(), t83.i(LIBRARY_NAME, "19.1.0"));
    }
}
