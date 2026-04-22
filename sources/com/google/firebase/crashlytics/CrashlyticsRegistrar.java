package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import defpackage.a11;
import defpackage.ad2;
import defpackage.b80;
import defpackage.c80;
import defpackage.eu;
import defpackage.g11;
import defpackage.g7;
import defpackage.jw1;
import defpackage.kz2;
import defpackage.mb;
import defpackage.o11;
import defpackage.p80;
import defpackage.t83;
import defpackage.th3;
import defpackage.up;
import defpackage.v11;
import defpackage.x11;
import defpackage.yn0;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-cls";
    private final kz2 backgroundExecutorService = new kz2(up.class, ExecutorService.class);
    private final kz2 blockingExecutorService = new kz2(eu.class, ExecutorService.class);
    private final kz2 lightweightExecutorService = new kz2(jw1.class, ExecutorService.class);

    static {
        Map map = x11.b;
        th3 th3Var = th3.a;
        if (map.containsKey(th3Var)) {
            Log.d("FirebaseSessions", "Dependency " + th3Var + " already added.");
            return;
        }
        map.put(th3Var, new v11(new ad2(true)));
        Log.d("FirebaseSessions", "Dependency to " + th3Var + " added.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FirebaseCrashlytics buildCrashlytics(p80 p80Var) {
        CrashlyticsWorkers.setEnforcement(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        FirebaseCrashlytics firebaseCrashlyticsInit = FirebaseCrashlytics.init((a11) p80Var.a(a11.class), (g11) p80Var.a(g11.class), p80Var.i(CrashlyticsNativeComponent.class), p80Var.i(mb.class), p80Var.i(o11.class), (ExecutorService) p80Var.h(this.backgroundExecutorService), (ExecutorService) p80Var.h(this.blockingExecutorService), (ExecutorService) p80Var.h(this.lightweightExecutorService));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            Logger.getLogger().d("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return firebaseCrashlyticsInit;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c80> getComponents() {
        b80 b80VarB = c80.b(FirebaseCrashlytics.class);
        b80VarB.a = LIBRARY_NAME;
        b80VarB.a(yn0.b(a11.class));
        b80VarB.a(yn0.b(g11.class));
        b80VarB.a(yn0.a(this.backgroundExecutorService));
        b80VarB.a(yn0.a(this.blockingExecutorService));
        b80VarB.a(yn0.a(this.lightweightExecutorService));
        b80VarB.a(new yn0(0, 2, CrashlyticsNativeComponent.class));
        b80VarB.a(new yn0(0, 2, mb.class));
        b80VarB.a(new yn0(0, 2, o11.class));
        b80VarB.f = new g7(9, this);
        b80VarB.c();
        return Arrays.asList(b80VarB.b(), t83.i(LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
