package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.b80;
import defpackage.bf0;
import defpackage.c80;
import defpackage.ei4;
import defpackage.eu;
import defpackage.ju0;
import defpackage.jw1;
import defpackage.ke1;
import defpackage.kz2;
import defpackage.q44;
import defpackage.tx;
import defpackage.up;
import defpackage.yn0;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c80> getComponents() {
        b80 b80VarA = c80.a(new kz2(up.class, bf0.class));
        b80VarA.a(new yn0(new kz2(up.class, Executor.class), 1, 0));
        b80VarA.f = ju0.h;
        c80 c80VarB = b80VarA.b();
        b80 b80VarA2 = c80.a(new kz2(jw1.class, bf0.class));
        b80VarA2.a(new yn0(new kz2(jw1.class, Executor.class), 1, 0));
        b80VarA2.f = ke1.i;
        c80 c80VarB2 = b80VarA2.b();
        b80 b80VarA3 = c80.a(new kz2(eu.class, bf0.class));
        b80VarA3.a(new yn0(new kz2(eu.class, Executor.class), 1, 0));
        b80VarA3.f = tx.t;
        c80 c80VarB3 = b80VarA3.b();
        b80 b80VarA4 = c80.a(new kz2(q44.class, bf0.class));
        b80VarA4.a(new yn0(new kz2(q44.class, Executor.class), 1, 0));
        b80VarA4.f = ju0.i;
        return ei4.s(c80VarB, c80VarB2, c80VarB3, b80VarA4.b());
    }
}
