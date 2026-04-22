package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mm5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ do5 c;

    public mm5(do5 do5Var, AtomicReference atomicReference, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = atomicReference;
                Objects.requireNonNull(do5Var);
                this.c = do5Var;
                break;
            case 2:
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
                            atomicReference.set(Boolean.valueOf(ji5Var.d.z(ji5Var.q().v(), nd5.a0)));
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
                            atomicReference2.set(ji5Var2.d.v(ji5Var2.q().v(), nd5.b0));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            default:
                AtomicReference atomicReference3 = this.b;
                synchronized (atomicReference3) {
                    try {
                        try {
                            ji5 ji5Var3 = (ji5) this.c.b;
                            atomicReference3.set(Integer.valueOf(ji5Var3.d.x(ji5Var3.q().v(), nd5.d0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
        }
    }
}
