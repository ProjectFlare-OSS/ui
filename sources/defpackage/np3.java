package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class np3 extends or {
    public final PointF i;
    public final PointF j;
    public final w21 k;
    public final w21 l;
    public xg0 m;
    public xg0 n;

    public np3(w21 w21Var, w21 w21Var2) {
        super(Collections.EMPTY_LIST);
        this.i = new PointF();
        this.j = new PointF();
        this.k = w21Var;
        this.l = w21Var2;
        i(this.d);
    }

    @Override // defpackage.or
    public final Object e() {
        return l();
    }

    @Override // defpackage.or
    public final /* bridge */ /* synthetic */ Object f(ds1 ds1Var, float f) {
        return l();
    }

    @Override // defpackage.or
    public final void i(float f) {
        w21 w21Var = this.k;
        w21Var.i(f);
        w21 w21Var2 = this.l;
        w21Var2.i(f);
        this.i.set(((Float) w21Var.e()).floatValue(), ((Float) w21Var2.e()).floatValue());
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            ((kr) arrayList.get(i)).a();
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.PointF l() {
        /*
            r12 = this;
            xg0 r0 = r12.m
            r1 = 0
            if (r0 == 0) goto L39
            w21 r0 = r12.k
            lr r2 = r0.c
            ds1 r2 = r2.f()
            if (r2 == 0) goto L39
            java.lang.Float r3 = r2.h
            xg0 r4 = r12.m
            float r5 = r2.g
            if (r3 != 0) goto L19
            r6 = r5
            goto L1e
        L19:
            float r3 = r3.floatValue()
            r6 = r3
        L1e:
            java.lang.Object r3 = r2.b
            r7 = r3
            java.lang.Float r7 = (java.lang.Float) r7
            java.lang.Object r2 = r2.c
            r8 = r2
            java.lang.Float r8 = (java.lang.Float) r8
            float r9 = r0.c()
            float r10 = r0.d()
            float r11 = r0.d
            java.lang.Object r0 = r4.J(r5, r6, r7, r8, r9, r10, r11)
            java.lang.Float r0 = (java.lang.Float) r0
            goto L3a
        L39:
            r0 = r1
        L3a:
            xg0 r2 = r12.n
            if (r2 == 0) goto L71
            w21 r2 = r12.l
            lr r3 = r2.c
            ds1 r3 = r3.f()
            if (r3 == 0) goto L71
            java.lang.Float r1 = r3.h
            xg0 r4 = r12.n
            float r5 = r3.g
            if (r1 != 0) goto L52
            r6 = r5
            goto L57
        L52:
            float r1 = r1.floatValue()
            r6 = r1
        L57:
            java.lang.Object r1 = r3.b
            r7 = r1
            java.lang.Float r7 = (java.lang.Float) r7
            java.lang.Object r1 = r3.c
            r8 = r1
            java.lang.Float r8 = (java.lang.Float) r8
            float r9 = r2.c()
            float r10 = r2.d()
            float r11 = r2.d
            java.lang.Object r1 = r4.J(r5, r6, r7, r8, r9, r10, r11)
            java.lang.Float r1 = (java.lang.Float) r1
        L71:
            r2 = 0
            android.graphics.PointF r3 = r12.i
            android.graphics.PointF r12 = r12.j
            if (r0 != 0) goto L7e
            float r0 = r3.x
            r12.set(r0, r2)
            goto L85
        L7e:
            float r0 = r0.floatValue()
            r12.set(r0, r2)
        L85:
            if (r1 != 0) goto L8f
            float r0 = r12.x
            float r1 = r3.y
            r12.set(r0, r1)
            return r12
        L8f:
            float r0 = r12.x
            float r1 = r1.floatValue()
            r12.set(r0, r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np3.l():android.graphics.PointF");
    }
}
