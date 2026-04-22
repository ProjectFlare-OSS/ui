package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.ny4;
import defpackage.wx4;
import defpackage.y44;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class il0 extends dv3 implements defpackage.e91 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il0(String str, String str2, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        il0 il0Var = new il0(this.b, this.c, ee0Var);
        il0Var.a = obj;
        return il0Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((il0) create((zk0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        zk0 zk0Var = (zk0) this.a;
        String str = this.b;
        String str2 = this.c;
        po0 po0VarN = zk0Var.n();
        po0VarN.getClass();
        ny4 ny4Var = (ny4) po0VarN;
        if (str == null || str.length() == 0) {
            Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((zk0) ny4Var.b).storedSdkCoreData_));
            mapUnmodifiableMap.getClass();
            new sf0(mapUnmodifiableMap);
            str2.getClass();
            ny4Var.b();
            ((zk0) ny4Var.b).t().remove(str2);
        } else {
            Map mapUnmodifiableMap2 = Collections.unmodifiableMap(Collections.unmodifiableMap(((zk0) ny4Var.b).storedSdkCoreData_));
            mapUnmodifiableMap2.getClass();
            new sf0(mapUnmodifiableMap2);
            str2.getClass();
            ny4Var.b();
            ((zk0) ny4Var.b).t().put(str2, str);
        }
        ro0 ro0VarA = ny4Var.a();
        ro0VarA.getClass();
        return (zk0) ro0VarA;
    }
}
