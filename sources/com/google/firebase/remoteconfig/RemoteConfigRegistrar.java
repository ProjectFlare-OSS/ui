package com.google.firebase.remoteconfig;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a11;
import defpackage.b80;
import defpackage.c80;
import defpackage.d53;
import defpackage.eu;
import defpackage.g11;
import defpackage.kz2;
import defpackage.mb;
import defpackage.o11;
import defpackage.p80;
import defpackage.t83;
import defpackage.u01;
import defpackage.v2;
import defpackage.xl0;
import defpackage.yn0;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* JADX INFO: Access modifiers changed from: private */
    public static d53 lambda$getComponents$0(kz2 kz2Var, p80 p80Var) {
        u01 u01Var;
        Context context = (Context) p80Var.a(Context.class);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) p80Var.h(kz2Var);
        a11 a11Var = (a11) p80Var.a(a11.class);
        g11 g11Var = (g11) p80Var.a(g11.class);
        v2 v2Var = (v2) p80Var.a(v2.class);
        synchronized (v2Var) {
            try {
                if (!v2Var.a.containsKey("frc")) {
                    v2Var.a.put("frc", new u01(v2Var.b));
                }
                u01Var = (u01) v2Var.a.get("frc");
            } catch (Throwable th) {
                throw th;
            }
        }
        return new d53(context, scheduledExecutorService, a11Var, g11Var, u01Var, p80Var.c(mb.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c80> getComponents() {
        kz2 kz2Var = new kz2(eu.class, ScheduledExecutorService.class);
        b80 b80Var = new b80(d53.class, new Class[]{o11.class});
        b80Var.a = LIBRARY_NAME;
        b80Var.a(yn0.b(Context.class));
        b80Var.a(new yn0(kz2Var, 1, 0));
        b80Var.a(yn0.b(a11.class));
        b80Var.a(yn0.b(g11.class));
        b80Var.a(yn0.b(v2.class));
        b80Var.a(new yn0(0, 1, mb.class));
        b80Var.f = new xl0(kz2Var, 1);
        b80Var.c();
        return Arrays.asList(b80Var.b(), t83.i(LIBRARY_NAME, "23.0.1"));
    }
}
