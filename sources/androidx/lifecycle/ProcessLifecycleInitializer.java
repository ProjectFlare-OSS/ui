package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.cw0;
import defpackage.lk1;
import defpackage.mx2;
import defpackage.nx2;
import defpackage.rv1;
import defpackage.s15;
import defpackage.wv1;
import defpackage.xv1;
import defpackage.xw;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements lk1 {
    @Override // defpackage.lk1
    public final List a() {
        return cw0.a;
    }

    @Override // defpackage.lk1
    public final Object b(Context context) {
        context.getClass();
        s15 s15VarQ = s15.q(context);
        s15VarQ.getClass();
        if (!((HashSet) s15VarQ.c).contains(ProcessLifecycleInitializer.class)) {
            xw.p("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!xv1.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new wv1());
        }
        nx2 nx2Var = nx2.i;
        nx2Var.getClass();
        nx2Var.e = new Handler();
        nx2Var.f.e(rv1.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new mx2(nx2Var));
        return nx2Var;
    }
}
