package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ny4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kl0 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ defpackage.fq1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ jw d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl0(jw jwVar, defpackage.fq1 fq1Var, defpackage.ee0 ee0Var, boolean z) {
        super(2, ee0Var);
        this.b = fq1Var;
        this.c = z;
        this.d = jwVar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        kl0 kl0Var = new kl0(this.d, this.b, ee0Var, this.c);
        kl0Var.a = obj;
        return kl0Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((kl0) create((zk0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        zk0 zk0Var = (zk0) this.a;
        defpackage.fq1 fq1Var = this.b;
        boolean z = this.c;
        jw jwVar = this.d;
        po0 po0VarN = zk0Var.n();
        po0VarN.getClass();
        ny4 ny4Var = (ny4) po0VarN;
        if (fq1Var != null) {
            String strH = new com.google.gson.a().h(fq1Var);
            ny4Var.b();
            zk0 zk0Var2 = (zk0) ny4Var.b;
            zk0Var2.getClass();
            zk0Var2.bitField0_ |= 1;
            zk0Var2.flagJson_ = strH;
            if (z) {
                ny4Var.b();
                zk0 zk0Var3 = (zk0) ny4Var.b;
                zk0Var3.bitField0_ |= 2;
                zk0Var3.sessionsSinceUpdate_ = 0;
            }
        }
        ny4Var.b();
        zk0 zk0Var4 = (zk0) ny4Var.b;
        zk0Var4.bitField0_ |= 4;
        zk0Var4.hasSdkInitializedPreviously_ = true;
        jwVar.getClass();
        ny4Var.b();
        zk0 zk0Var5 = (zk0) ny4Var.b;
        zk0Var5.getClass();
        zk0Var5.consentState_ = jwVar;
        zk0Var5.bitField0_ |= 8;
        ro0 ro0VarA = ny4Var.a();
        ro0VarA.getClass();
        return (zk0) ro0VarA;
    }
}
