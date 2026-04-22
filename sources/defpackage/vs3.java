package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vs3 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vs3(Object obj, Object obj2, Object obj3, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        Object obj2 = this.w;
        Object obj3 = this.v;
        Object obj4 = this.u;
        switch (i) {
            case 0:
                return new vs3((List) obj4, (Context) obj3, (ws3) obj2, ee0Var, 0);
            case 1:
                return new vs3((yl3) obj4, (pd2) obj3, (pd2) obj2, ee0Var, 1);
            default:
                return new vs3((yl3) obj4, (pd2) obj3, (pd2) obj2, ee0Var, 2);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        kf0 kf0Var = (kf0) obj;
        ee0 ee0Var = (ee0) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                ((vs3) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
                break;
            default:
                ((vs3) create(kf0Var, ee0Var)).invokeSuspend(y44Var);
                break;
        }
        return y44Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
