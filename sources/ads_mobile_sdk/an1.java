package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ju4;
import defpackage.wx4;
import defpackage.y44;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class an1 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an1(String str, defpackage.ee0 ee0Var, boolean z) {
        super(2, ee0Var);
        this.b = str;
        this.c = z;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        an1 an1Var = new an1(this.b, ee0Var, this.c);
        an1Var.a = obj;
        return an1Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((an1) create((sm1) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        sm1 sm1Var = (sm1) this.a;
        String str = this.b;
        boolean z = this.c;
        po0 po0VarN = sm1Var.n();
        po0VarN.getClass();
        ju4 ju4Var = (ju4) po0VarN;
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((sm1) ju4Var.b).adUnitToUseMediaView_));
        mapUnmodifiableMap.getClass();
        new sf0(mapUnmodifiableMap);
        str.getClass();
        ju4Var.b();
        sm1 sm1Var2 = (sm1) ju4Var.b;
        xe1 xe1Var = sm1Var2.adUnitToUseMediaView_;
        if (!xe1Var.a) {
            sm1Var2.adUnitToUseMediaView_ = xe1Var.b();
        }
        sm1Var2.adUnitToUseMediaView_.put(str, Boolean.valueOf(z));
        ro0 ro0VarA = ju4Var.a();
        ro0VarA.getClass();
        return (sm1) ro0VarA;
    }
}
