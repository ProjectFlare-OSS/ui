package defpackage;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class an5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ do5 c;

    public an5(do5 do5Var, AtomicReference atomicReference, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = atomicReference;
                Objects.requireNonNull(do5Var);
                this.c = do5Var;
                break;
            default:
                this.b = atomicReference;
                Objects.requireNonNull(do5Var);
                this.c = do5Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AtomicReference atomicReference = this.b;
                synchronized (atomicReference) {
                    try {
                        try {
                            ji5 ji5Var = (ji5) this.c.b;
                            atomicReference.set(Long.valueOf(ji5Var.d.w(ji5Var.q().v(), nd5.c0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference2 = this.b;
                synchronized (atomicReference2) {
                    try {
                        try {
                            ji5 ji5Var2 = (ji5) this.c.b;
                            atomicReference2.set(Double.valueOf(ji5Var2.d.y(ji5Var2.q().v(), nd5.e0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case 2:
                do5 do5Var = this.c;
                ug5 ug5Var = ((ji5) do5Var.b).e;
                ji5.j(ug5Var);
                Bundle bundleE = ug5Var.o.e();
                yq5 yq5VarO = ((ji5) do5Var.b).o();
                AtomicReference atomicReference3 = this.b;
                yq5VarO.p();
                yq5VarO.q();
                yq5VarO.D(new g00(yq5VarO, atomicReference3, yq5VarO.F(false), bundleE, 8, false));
                return;
            default:
                yq5 yq5VarO2 = ((ji5) this.c.b).o();
                ts5 ts5VarA = ts5.a(qo5.SGTM_CLIENT);
                AtomicReference atomicReference4 = this.b;
                yq5VarO2.p();
                yq5VarO2.q();
                yq5VarO2.D(new g00(yq5VarO2, atomicReference4, yq5VarO2.F(false), ts5VarA, 9, false));
                return;
        }
    }

    public /* synthetic */ an5(do5 do5Var, AtomicReference atomicReference, int i, boolean z) {
        this.a = i;
        this.c = do5Var;
        this.b = atomicReference;
    }
}
