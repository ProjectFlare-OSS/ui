package com.google.firebase.crashlytics.internal.concurrency;

import defpackage.ey5;
import defpackage.gx3;
import defpackage.hx3;
import defpackage.j;
import defpackage.ml;
import defpackage.vz;
import defpackage.wx4;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class CrashlyticsTasks {
    private static final Executor DIRECT = new ml(1);

    private CrashlyticsTasks() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static gx3 lambda$race$0(hx3 hx3Var, AtomicBoolean atomicBoolean, vz vzVar, gx3 gx3Var) {
        if (gx3Var.i()) {
            hx3Var.c(gx3Var.g());
        } else if (gx3Var.f() != null) {
            hx3Var.b(gx3Var.f());
        } else if (atomicBoolean.getAndSet(true)) {
            ((ey5) vzVar.a.a).n(null);
        }
        return wx4.A(null);
    }

    public static <T> gx3 race(gx3 gx3Var, gx3 gx3Var2) {
        vz vzVar = new vz();
        hx3 hx3Var = new hx3(vzVar.a);
        j jVar = new j(hx3Var, new AtomicBoolean(false), vzVar, 5);
        Executor executor = DIRECT;
        gx3Var.e(executor, jVar);
        gx3Var2.e(executor, jVar);
        return hx3Var.a;
    }
}
