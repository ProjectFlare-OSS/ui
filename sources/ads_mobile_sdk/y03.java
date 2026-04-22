package ads_mobile_sdk;

import defpackage.kr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y03 {
    public final kr4 a;

    public y03(kr4 kr4Var) {
        this.a = kr4Var;
    }

    public final void a(dn dnVar) {
        dnVar.getClass();
        kr4 kr4Var = this.a;
        kr4Var.b();
        nn nnVar = (nn) kr4Var.b;
        nnVar.getClass();
        nnVar.errorType_ = dnVar.a;
        nnVar.bitField0_ |= 1;
    }

    public final void a(String str) {
        str.getClass();
        kr4 kr4Var = this.a;
        kr4Var.b();
        nn nnVar = (nn) kr4Var.b;
        nnVar.getClass();
        nnVar.bitField0_ |= 2;
        nnVar.errorDescription_ = str;
    }

    public final /* synthetic */ nn a() {
        ro0 ro0VarA = this.a.a();
        ro0VarA.getClass();
        return (nn) ro0VarA;
    }
}
