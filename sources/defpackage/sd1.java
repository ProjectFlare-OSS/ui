package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sd1 implements vp0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sd1(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.vp0
    public final void a() {
        switch (this.a) {
            case 0:
                td1 td1Var = (td1) this.b;
                td1Var.c.removeCallbacks((Runnable) this.c);
                return;
            default:
                String str = (String) this.b;
                xd xdVar = (xd) this.c;
                synchronized (lb2.b) {
                    LinkedHashMap linkedHashMap = lb2.c;
                    lb2 lb2Var = (lb2) linkedHashMap.get(str);
                    if (lb2Var != null) {
                        lb2Var.a.remove(xdVar);
                        if (lb2Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            lb2Var.stopWatching();
                        }
                    }
                    break;
                }
                return;
        }
    }
}
