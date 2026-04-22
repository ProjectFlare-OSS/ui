package ads_mobile_sdk;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vu0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ defpackage.sh2 a;
    public final /* synthetic */ defpackage.s53 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu0(defpackage.sh2 sh2Var, defpackage.s53 s53Var) {
        super(0);
        this.a = sh2Var;
        this.b = s53Var;
    }

    @Override // defpackage.o81
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "HttpClient " + ((ConcurrentLinkedQueue) ((defpackage.u13) this.a.b.b).e).size() + " connections before: " + this.b.a.g();
    }
}
