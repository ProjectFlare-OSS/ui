package defpackage;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u80 implements az2 {
    public final /* synthetic */ int a;

    @Override // defpackage.az2
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                lu1 lu1Var = ExecutorsRegistrar.a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                builderDetectNetwork.detectResourceMismatches();
                if (Build.VERSION.SDK_INT >= 26) {
                    builderDetectNetwork.detectUnbufferedIo();
                }
                return new nn0(Executors.newFixedThreadPool(4, new zi0("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 2:
                lu1 lu1Var2 = ExecutorsRegistrar.a;
                return new nn0(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new zi0("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                lu1 lu1Var3 = ExecutorsRegistrar.a;
                return new nn0(Executors.newCachedThreadPool(new zi0("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                lu1 lu1Var4 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new zi0("Firebase Scheduler", 0, null));
            default:
                Random random = d53.j;
            case 5:
                return null;
        }
    }
}
