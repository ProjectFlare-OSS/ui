package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jk0 extends dv3 implements e91 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int t = 0;
    public int u;
    public Object v;
    public Object w;
    public Object x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk0(v33 v33Var, d23 d23Var, bw1 bw1Var, hf4 hf4Var, View view, ee0 ee0Var) {
        super(2, ee0Var);
        this.w = v33Var;
        this.x = d23Var;
        this.y = bw1Var;
        this.z = hf4Var;
        this.A = view;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (i) {
            case 0:
                jk0 jk0Var = new jk0((List) obj3, (ArrayList) obj2, ee0Var);
                jk0Var.y = obj;
                return jk0Var;
            default:
                jk0 jk0Var2 = new jk0((v33) this.w, (d23) this.x, (bw1) this.y, (hf4) obj3, (View) obj2, ee0Var);
                jk0Var2.v = obj;
                return jk0Var2;
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                return ((jk0) create(obj, (ee0) obj2)).invokeSuspend(y44Var);
            default:
                return ((jk0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0134  */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk0(List list, ArrayList arrayList, ee0 ee0Var) {
        super(2, ee0Var);
        this.z = list;
        this.A = arrayList;
    }
}
