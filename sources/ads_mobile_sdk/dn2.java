package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.oy4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dn2 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;
    public final /* synthetic */ en2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn2(en2 en2Var, String str, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = str;
        this.c = en2Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        dn2 dn2Var = new dn2(this.c, this.b, ee0Var);
        dn2Var.a = obj;
        return dn2Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((dn2) create((ym2) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ym2 ym2Var = (ym2) this.a;
        String str = this.b;
        en2 en2Var = this.c;
        po0 po0VarN = ym2Var.n();
        po0VarN.getClass();
        oy4 oy4Var = (oy4) po0VarN;
        str.getClass();
        oy4Var.b();
        ym2 ym2Var2 = (ym2) oy4Var.b;
        ym2Var2.getClass();
        ym2Var2.bitField0_ |= 1;
        ym2Var2.cachedSdkCore_ = str;
        en2Var.c.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        oy4Var.b();
        ym2 ym2Var3 = (ym2) oy4Var.b;
        ym2Var3.bitField0_ |= 2;
        ym2Var3.lastUpdateTimeMs_ = jCurrentTimeMillis;
        ro0 ro0VarA = oy4Var.a();
        ro0VarA.getClass();
        return (ym2) ro0VarA;
    }
}
