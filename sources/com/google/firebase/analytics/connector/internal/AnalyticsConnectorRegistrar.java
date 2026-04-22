package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a11;
import defpackage.b80;
import defpackage.bu3;
import defpackage.c80;
import defpackage.ck0;
import defpackage.gc5;
import defpackage.ix0;
import defpackage.mb;
import defpackage.n95;
import defpackage.nb;
import defpackage.p14;
import defpackage.p80;
import defpackage.t83;
import defpackage.yn0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static mb lambda$getComponents$0(p80 p80Var) {
        boolean z;
        a11 a11Var = (a11) p80Var.a(a11.class);
        Context context = (Context) p80Var.a(Context.class);
        bu3 bu3Var = (bu3) p80Var.a(bu3.class);
        n95.j(a11Var);
        n95.j(context);
        n95.j(bu3Var);
        n95.j(context.getApplicationContext());
        if (nb.c == null) {
            synchronized (nb.class) {
                if (nb.c == null) {
                    Bundle bundle = new Bundle(1);
                    a11Var.a();
                    if ("[DEFAULT]".equals(a11Var.b)) {
                        ((ix0) bu3Var).a();
                        a11Var.a();
                        ck0 ck0Var = (ck0) a11Var.g.get();
                        synchronized (ck0Var) {
                            z = ck0Var.a;
                        }
                        bundle.putBoolean("dataCollectionDefaultEnabled", z);
                    }
                    nb.c = new nb(gc5.e(context, bundle).b);
                }
            }
        }
        return nb.c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c80> getComponents() {
        b80 b80VarB = c80.b(mb.class);
        b80VarB.a(yn0.b(a11.class));
        b80VarB.a(yn0.b(Context.class));
        b80VarB.a(yn0.b(bu3.class));
        b80VarB.f = p14.c;
        b80VarB.c();
        return Arrays.asList(b80VarB.b(), t83.i("fire-analytics", "23.0.0"));
    }
}
