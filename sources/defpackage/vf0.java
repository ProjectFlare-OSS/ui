package defpackage;

import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponentDeferredProxy;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vf0 implements xm0, on0, zv3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vf0(l35 l35Var, Iterable iterable, cp cpVar, long j) {
        this.a = 3;
        this.c = l35Var;
        this.d = iterable;
        this.e = cpVar;
        this.b = j;
    }

    @Override // defpackage.on0
    public ScheduledFuture a(b93 b93Var) {
        int i = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        nn0 nn0Var = (nn0) this.c;
        switch (i) {
            case 1:
                return nn0Var.b.schedule(new ln0(nn0Var, (Runnable) obj2, b93Var, 1), j, (TimeUnit) obj);
            default:
                return nn0Var.b.schedule(new mn0(nn0Var, (Callable) obj2, b93Var, 0), j, (TimeUnit) obj);
        }
    }

    @Override // defpackage.zv3
    public Object c() {
        l35 l35Var = (l35) this.c;
        Iterable iterable = (Iterable) this.d;
        cp cpVar = (cp) this.e;
        qb3 qb3Var = (qb3) l35Var.c;
        qb3Var.getClass();
        if (iterable.iterator().hasNext()) {
            qb3Var.d(new h7(17, qb3Var, "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(qb3.p(iterable))));
        }
        qb3Var.d(new nb3(((j40) l35Var.g).b() + this.b, cpVar));
        return null;
    }

    @Override // defpackage.xm0
    public void e(az2 az2Var) {
        CrashlyticsNativeComponentDeferredProxy.lambda$prepareNativeSession$1((String) this.c, (String) this.d, this.b, (StaticSessionData) this.e, az2Var);
    }

    public /* synthetic */ vf0(Object obj, Object obj2, long j, Object obj3, int i) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }
}
