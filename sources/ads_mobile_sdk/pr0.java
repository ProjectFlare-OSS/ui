package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pr0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ bs0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr0(bs0 bs0Var, defpackage.ee0 ee0Var, String str, String str2, String str3, String str4) {
        super(2, ee0Var);
        this.a = bs0Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new pr0(this.a, ee0Var, this.b, this.c, this.d, this.e);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((pr0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.a.loadDataWithBaseURL(this.b, this.c, this.d, this.e, null);
        return y44.a;
    }
}
