package ads_mobile_sdk;

import defpackage.ei4;
import defpackage.pj4;
import defpackage.sr4;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u03 {
    public final pj4 a;

    public u03(pj4 pj4Var) {
        this.a = pj4Var;
    }

    public final void a(rf0 rf0Var, qn qnVar) {
        rf0Var.getClass();
        qnVar.getClass();
        pj4 pj4Var = this.a;
        pj4Var.b();
        rn rnVar = (rn) pj4Var.b;
        rnVar.getClass();
        sr4 sr4Var = rnVar.thirdPartySdk_;
        if (!((j) sr4Var).a) {
            rnVar.thirdPartySdk_ = ei4.c(sr4Var);
        }
        rnVar.thirdPartySdk_.add(qnVar);
    }

    public final rf0 b() {
        List listUnmodifiableList = Collections.unmodifiableList(((rn) this.a.b).thirdPartySdk_);
        listUnmodifiableList.getClass();
        return new rf0(listUnmodifiableList);
    }

    public final /* synthetic */ rn a() {
        ro0 ro0VarA = this.a.a();
        ro0VarA.getClass();
        return (rn) ro0VarA;
    }
}
