package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y65 {
    public final k24 a;
    public k24 b;
    public final x24 c;
    public final ol5 d;

    public y65() {
        k24 k24Var = new k24(9);
        this.a = k24Var;
        this.b = ((k24) k24Var.c).m();
        this.c = new x24(7);
        this.d = new ol5();
        final int i = 1;
        Callable callable = new Callable(this) { // from class: l25
            public final /* synthetic */ y65 b;

            {
                this.b = this;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                int i2 = i;
                y65 y65Var = this.b;
                switch (i2) {
                    case 0:
                        return new zl5(y65Var.c);
                    default:
                        return new zl5(y65Var.d);
                }
            }
        };
        p63 p63Var = (p63) k24Var.e;
        p63Var.a.put("internal.registerCallback", callable);
        final int i2 = 0;
        p63Var.a.put("internal.eventLogger", new Callable(this) { // from class: l25
            public final /* synthetic */ y65 b;

            {
                this.b = this;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                int i22 = i2;
                y65 y65Var = this.b;
                switch (i22) {
                    case 0:
                        return new zl5(y65Var.c);
                    default:
                        return new zl5(y65Var.d);
                }
            }
        });
    }

    public final boolean a(p25 p25Var) throws k95 {
        x24 x24Var = this.c;
        try {
            x24Var.b = p25Var;
            x24Var.c = p25Var.clone();
            ((ArrayList) x24Var.d).clear();
            ((k24) this.a.d).o("runtime.counter", new m35(Double.valueOf(0.0d)));
            this.d.d(this.b.m(), x24Var);
            if (((p25) x24Var.c).equals((p25) x24Var.b)) {
                return !((ArrayList) x24Var.d).isEmpty();
            }
            return true;
        } catch (Throwable th) {
            throw new k95(th);
        }
    }

    public final void b(ak5 ak5Var) throws k95 {
        p35 p35Var;
        try {
            k24 k24Var = this.a;
            this.b = ((k24) k24Var.c).m();
            if (k24Var.h(this.b, (fk5[]) ak5Var.o().toArray(new fk5[0])) instanceof i35) {
                throw new IllegalStateException("Program loading failed");
            }
            for (sj5 sj5Var : ak5Var.p().o()) {
                List listP = sj5Var.p();
                String strO = sj5Var.o();
                Iterator it = listP.iterator();
                while (it.hasNext()) {
                    c45 c45VarH = k24Var.h(this.b, (fk5) it.next());
                    if (!(c45VarH instanceof v35)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    k24 k24Var2 = this.b;
                    if (k24Var2.n(strO)) {
                        c45 c45VarQ = k24Var2.q(strO);
                        if (!(c45VarQ instanceof p35)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strO)));
                        }
                        p35Var = (p35) c45VarQ;
                    } else {
                        p35Var = null;
                    }
                    if (p35Var == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strO)));
                    }
                    p35Var.f(this.b, Collections.singletonList(c45VarH));
                }
            }
        } catch (Throwable th) {
            throw new k95(th);
        }
    }
}
