package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c23 extends dv3 implements f91 {
    public mc2 A;
    public int B;
    public /* synthetic */ pf C;
    public final /* synthetic */ d23 D;
    public List t;
    public List u;
    public List v;
    public mc2 w;
    public mc2 x;
    public mc2 y;
    public Set z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c23(d23 d23Var, ee0 ee0Var) {
        super(3, ee0Var);
        this.D = d23Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(defpackage.d23 r22, java.util.List r23, java.util.List r24, java.util.List r25, defpackage.mc2 r26, defpackage.mc2 r27, defpackage.mc2 r28, defpackage.mc2 r29) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c23.e(d23, java.util.List, java.util.List, java.util.List, mc2, mc2, mc2, mc2):void");
    }

    public static final void f(List list, d23 d23Var) {
        list.clear();
        synchronized (d23Var.c) {
            try {
                ArrayList arrayList = d23Var.k;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    list.add((pa2) arrayList.get(i));
                }
                d23Var.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        c23 c23Var = new c23(this.D, (ee0) obj3);
        c23Var.C = (pf) obj2;
        c23Var.invokeSuspend(y44.a);
        return lf0.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a4 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0142 -> B:44:0x014a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01f7 -> B:12:0x009f). Please report as a decompilation issue!!! */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c23.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
