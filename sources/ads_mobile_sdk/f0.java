package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.fs4;
import defpackage.s82;
import defpackage.sp3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(String str, String str2, Object obj, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = str;
        this.b = str2;
        this.c = obj;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new f0(this.a, this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((f0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        sp3 sp3Var = fp0.a;
        s82.x("Invoking function [", this.a, "] on listener [", this.b, "]");
        ((fs4) this.c).onDestroy();
        return y44.a;
    }
}
