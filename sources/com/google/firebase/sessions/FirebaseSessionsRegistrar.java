package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a11;
import defpackage.a74;
import defpackage.az2;
import defpackage.b80;
import defpackage.b93;
import defpackage.bf0;
import defpackage.c80;
import defpackage.ei4;
import defpackage.eu;
import defpackage.g11;
import defpackage.io2;
import defpackage.jg;
import defpackage.jo2;
import defpackage.kq0;
import defpackage.kz2;
import defpackage.o14;
import defpackage.p80;
import defpackage.q11;
import defpackage.rh3;
import defpackage.s11;
import defpackage.s15;
import defpackage.t11;
import defpackage.t24;
import defpackage.t83;
import defpackage.u3;
import defpackage.up;
import defpackage.vl5;
import defpackage.vm2;
import defpackage.w80;
import defpackage.wa1;
import defpackage.xj0;
import defpackage.y11;
import defpackage.ye0;
import defpackage.ye2;
import defpackage.yn0;
import defpackage.yy2;
import defpackage.zz0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final y11 Companion = new y11();
    private static final kz2 appContext = kz2.a(Context.class);
    private static final kz2 firebaseApp = kz2.a(a11.class);
    private static final kz2 firebaseInstallationsApi = kz2.a(g11.class);
    private static final kz2 backgroundDispatcher = new kz2(up.class, bf0.class);
    private static final kz2 blockingDispatcher = new kz2(eu.class, bf0.class);
    private static final kz2 transportFactory = kz2.a(t24.class);
    private static final kz2 firebaseSessionsComponent = kz2.a(s11.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final q11 getComponents$lambda$0(p80 p80Var) {
        return (q11) ((xj0) ((s11) p80Var.h(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s11 getComponents$lambda$1(p80 p80Var) {
        Object objH = p80Var.h(appContext);
        objH.getClass();
        Object objH2 = p80Var.h(backgroundDispatcher);
        objH2.getClass();
        Object objH3 = p80Var.h(blockingDispatcher);
        objH3.getClass();
        Object objH4 = p80Var.h(firebaseApp);
        objH4.getClass();
        Object objH5 = p80Var.h(firebaseInstallationsApi);
        objH5.getClass();
        az2 az2VarF = p80Var.f(transportFactory);
        az2VarF.getClass();
        xj0 xj0Var = new xj0();
        xj0Var.a = u3.a((a11) objH4);
        u3 u3VarA = u3.a((Context) objH);
        xj0Var.b = u3VarA;
        xj0Var.c = kq0.a(new ye2(27, u3VarA));
        xj0Var.d = kq0.a(vl5.b);
        xj0Var.e = u3.a((g11) objH5);
        xj0Var.f = kq0.a(new b93(21, xj0Var.a));
        u3 u3VarA2 = u3.a((ye0) objH3);
        xj0Var.g = u3VarA2;
        xj0Var.h = kq0.a(new t11(xj0Var.f, u3VarA2));
        xj0Var.i = u3.a((ye0) objH2);
        int i = 0;
        int i2 = 1;
        xj0Var.j = kq0.a(new rh3(xj0Var.c, kq0.a(new jg(xj0Var.d, xj0Var.e, xj0Var.f, xj0Var.h, kq0.a(new jo2(xj0Var.i, xj0Var.d, kq0.a(new t11(xj0Var.b, xj0Var.g, i)), 17)), 7)), i2));
        yy2 yy2VarA = kq0.a(a74.b);
        xj0Var.k = yy2VarA;
        xj0Var.l = kq0.a(new rh3(xj0Var.d, yy2VarA, i));
        xj0Var.m = kq0.a(new jg(xj0Var.a, xj0Var.e, xj0Var.j, kq0.a(new wa1(19, u3.a(az2VarF))), xj0Var.i, 10));
        xj0Var.n = kq0.a(new s15(xj0Var.b, xj0Var.g, kq0.a(new io2(11, xj0Var.l)), 26));
        yy2 yy2VarA2 = kq0.a(new w80(xj0Var.j, xj0Var.l, xj0Var.m, xj0Var.d, xj0Var.n, kq0.a(new t11(xj0Var.b, xj0Var.k, i2)), xj0Var.i, 2));
        xj0Var.o = yy2VarA2;
        xj0Var.p = kq0.a(new o14(xj0Var.a, xj0Var.j, xj0Var.i, kq0.a(new vm2(12, yy2VarA2)), 16));
        return xj0Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c80> getComponents() {
        b80 b80VarB = c80.b(q11.class);
        b80VarB.a = LIBRARY_NAME;
        b80VarB.a(yn0.a(firebaseSessionsComponent));
        b80VarB.f = new zz0(10);
        b80VarB.c();
        c80 c80VarB = b80VarB.b();
        b80 b80VarB2 = c80.b(s11.class);
        b80VarB2.a = "fire-sessions-component";
        b80VarB2.a(yn0.a(appContext));
        b80VarB2.a(yn0.a(backgroundDispatcher));
        b80VarB2.a(yn0.a(blockingDispatcher));
        b80VarB2.a(yn0.a(firebaseApp));
        b80VarB2.a(yn0.a(firebaseInstallationsApi));
        b80VarB2.a(new yn0(transportFactory, 1, 1));
        b80VarB2.f = new zz0(11);
        return ei4.s(c80VarB, b80VarB2.b(), t83.i(LIBRARY_NAME, "3.0.4"));
    }
}
