package defpackage;

import ads_mobile_sdk.ib;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e05 implements ki2 {
    public final qb1 a;
    public final int b;
    public final oh c;
    public final long d;
    public final long e;

    public e05(qb1 qb1Var, int i, oh ohVar, long j, long j2) {
        this.a = qb1Var;
        this.b = i;
        this.c = ohVar;
        this.d = j;
        this.e = j2;
    }

    public static tb0 a(xz4 xz4Var, ir irVar, int i) {
        tb0 telemetryConfiguration = irVar.getTelemetryConfiguration();
        if (telemetryConfiguration == null || !telemetryConfiguration.g) {
            return null;
        }
        int[] iArr = telemetryConfiguration.i;
        if (iArr == null) {
            int[] iArr2 = telemetryConfiguration.k;
            if (iArr2 != null && yi1.i(iArr2, i)) {
                return null;
            }
        } else if (!yi1.i(iArr, i)) {
            return null;
        }
        if (xz4Var.l < telemetryConfiguration.j) {
            return telemetryConfiguration;
        }
        return null;
    }

    @Override // defpackage.ki2
    public final void onComplete(gx3 gx3Var) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        long j2;
        if (this.a.b()) {
            c93 c93Var = (c93) b93.q().b;
            if (c93Var == null || c93Var.g) {
                xz4 xz4Var = (xz4) this.a.j.get(this.c);
                if (xz4Var != null) {
                    Object obj = xz4Var.b;
                    if (obj instanceof ir) {
                        ir irVar = (ir) obj;
                        int i5 = 0;
                        boolean z = this.d > 0;
                        int gCoreServiceId = irVar.getGCoreServiceId();
                        int i6 = 100;
                        if (c93Var != null) {
                            z &= c93Var.h;
                            int i7 = c93Var.i;
                            int i8 = c93Var.j;
                            i = c93Var.f;
                            if (irVar.hasConnectionInfo() && !irVar.isConnecting()) {
                                tb0 tb0VarA = a(xz4Var, irVar, this.b);
                                if (tb0VarA == null) {
                                    return;
                                }
                                boolean z2 = tb0VarA.h && this.d > 0;
                                i8 = tb0VarA.j;
                                z = z2;
                            }
                            i3 = i7;
                            i2 = i8;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        qb1 qb1Var = this.a;
                        int iElapsedRealtime = -1;
                        if (gx3Var.i()) {
                            i4 = 0;
                        } else if (((ey5) gx3Var).d) {
                            i5 = i6;
                            i4 = -1;
                        } else {
                            Exception excF = gx3Var.f();
                            if (excF instanceof kh) {
                                Status status = ((kh) excF).a;
                                i6 = status.f;
                                pb0 pb0Var = status.i;
                                if (pb0Var != null) {
                                    i4 = pb0Var.g;
                                    i5 = i6;
                                }
                                i5 = i6;
                                i4 = -1;
                            } else {
                                i5 = ib.T0;
                                i4 = -1;
                            }
                        }
                        if (z) {
                            long j3 = this.d;
                            long j4 = this.e;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = jCurrentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        int i9 = iElapsedRealtime;
                        qb1Var.getClass();
                        f05 f05Var = new f05(new p92(this.b, i5, i4, j, j2, null, null, gCoreServiceId, i9), i, i3, i2);
                        i43 i43Var = qb1Var.n;
                        i43Var.sendMessage(i43Var.obtainMessage(18, f05Var));
                    }
                }
            }
        }
    }
}
