package ads_mobile_sdk;

import defpackage.ep0;
import defpackage.es4;
import defpackage.f25;
import defpackage.fz4;
import defpackage.j41;
import defpackage.t2;
import defpackage.wx4;
import defpackage.xj4;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ev2 implements es4 {
    public final j5 a;
    public final bv2 b;
    public final f25 c;
    public final ExecutorService d;
    public final n33 e;
    public final AtomicReference f = new AtomicReference();

    public ev2(j5 j5Var, bv2 bv2Var, f25 f25Var, ExecutorService executorService, n33 n33Var) {
        this.a = j5Var;
        this.b = bv2Var;
        this.c = f25Var;
        this.d = executorService;
        this.e = n33Var;
    }

    @Override // defpackage.es4
    public final defpackage.my1 a() {
        t2 t2VarQ = wx4.Q(j41.s(this.b.a(this.a.K(), this.a.o())), new xj4(1, this), ep0.a);
        dv2 dv2Var = new dv2(this);
        t2VarQ.a(new defpackage.t91(0, t2VarQ, dv2Var), this.d);
        return t2VarQ;
    }

    public final /* synthetic */ fz4 a(fz4 fz4Var) {
        this.f.set(fz4Var);
        return fz4Var;
    }
}
