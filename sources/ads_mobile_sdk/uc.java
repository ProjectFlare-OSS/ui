package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.eu4;
import defpackage.wx4;
import defpackage.y44;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uc extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;
    public final /* synthetic */ xp0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(String str, xp0 xp0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = str;
        this.c = xp0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        uc ucVar = new uc(this.b, this.c, ee0Var);
        ucVar.a = obj;
        return ucVar;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((uc) create((tc) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        tc tcVar = (tc) this.a;
        String str = this.b;
        xp0 xp0Var = this.c;
        po0 po0VarN = tcVar.n();
        po0VarN.getClass();
        eu4 eu4Var = (eu4) po0VarN;
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((tc) eu4Var.b).logs_));
        mapUnmodifiableMap.getClass();
        new sf0(mapUnmodifiableMap);
        str.getClass();
        xp0Var.getClass();
        eu4Var.b();
        ((tc) eu4Var.b).q().put(str, xp0Var);
        ro0 ro0VarA = eu4Var.a();
        ro0VarA.getClass();
        return (tc) ro0VarA;
    }
}
