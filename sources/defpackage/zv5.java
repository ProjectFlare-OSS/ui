package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zv5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zv5(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((g7) obj2).j(((td5) obj).a());
                break;
            default:
                ey5 ey5Var = (ey5) obj2;
                try {
                    ey5Var.m(((Callable) obj).call());
                } catch (Exception e) {
                    ey5Var.o(e);
                } catch (Throwable th) {
                    ey5Var.o(new RuntimeException(th));
                    return;
                }
                break;
        }
    }
}
