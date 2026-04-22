package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jn1 extends q91 implements q81 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jn1(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.a = i3;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.a;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                ((Set) obj).getClass();
                kn1 kn1Var = (kn1) this.receiver;
                ReentrantLock reentrantLock = kn1Var.d;
                reentrantLock.lock();
                try {
                    List listE0 = l50.e0(kn1Var.c.values());
                    reentrantLock.unlock();
                    Iterator it = listE0.iterator();
                    if (!it.hasNext()) {
                        return y44Var;
                    }
                    ((fh2) it.next()).getClass();
                    throw null;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            default:
                ((hp1) this.receiver).l((Throwable) obj);
                return y44Var;
        }
    }
}
