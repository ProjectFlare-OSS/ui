package ads_mobile_sdk;

import defpackage.jj4;
import defpackage.jp4;
import defpackage.ki4;
import defpackage.lk4;
import defpackage.un4;
import java.util.ArrayDeque;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pe3 {
    public final le3 a;
    public final ie3 b;
    public final de3 c;

    public pe3(jd3 jd3Var, le3 le3Var, de3 de3Var) {
        int[] iArr = {343945053, 300943123, 276960570, 1098387973, 1376531620, 1545514151, 271059426, 857490000, 454333378};
        int i = iArr[7] % iArr[8];
        this.a = le3Var;
        this.c = de3Var;
        this.b = new ie3();
    }

    public final Optional a() {
        try {
            ArrayDeque arrayDeque = this.b.a;
            if (arrayDeque.isEmpty()) {
                throw new un4();
            }
            fe3 fe3Var = (fe3) arrayDeque.pop();
            long j = fe3Var.a;
            long j2 = fe3Var.b;
            long j3 = fe3Var.c;
            le3 le3Var = this.a;
            if (le3Var.b < j2) {
                return Optional.of(r82.H);
            }
            this.c.a(j);
            if (j3 == 0) {
                while (le3Var.b > j2) {
                    le3Var.a();
                }
            }
            return Optional.empty();
        } catch (jj4 e) {
            e = e;
            ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e);
            return null;
        } catch (jp4 unused) {
            return Optional.of(r82.H);
        } catch (lk4 e2) {
            e = e2;
            ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e);
            return null;
        } catch (un4 unused2) {
            return Optional.of(r82.x);
        }
    }
}
