package ads_mobile_sdk;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import defpackage.eq4;
import defpackage.mk5;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hc0 implements eq4 {
    public final defpackage.kf0 a;
    public final cc0 b;
    public final cm0 c;
    public final String d;
    public final String e;
    public final defpackage.fq1 f;
    public final e33 g;
    public PointF h;
    public PointF i;
    public ec0 j;
    public final int k;
    public defpackage.ep1 l;

    public hc0(Context context, defpackage.kf0 kf0Var, cc0 cc0Var, cm0 cm0Var, String str, String str2, defpackage.fq1 fq1Var, e33 e33Var) {
        context.getClass();
        kf0Var.getClass();
        cc0Var.getClass();
        cm0Var.getClass();
        e33Var.getClass();
        this.a = kf0Var;
        this.b = cc0Var;
        this.c = cm0Var;
        this.d = str;
        this.e = str2;
        this.f = fq1Var;
        this.g = e33Var;
        this.h = new PointF(-1.0f, -1.0f);
        this.i = new PointF(-1.0f, -1.0f);
        this.j = ec0.NOT_DEBUG_GESTURE;
        this.k = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public final void a(MotionEvent motionEvent) {
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.j = ec0.START;
            this.h = new PointF(motionEvent.getX(), motionEvent.getY());
            return;
        }
        ec0 ec0Var = this.j;
        if (ec0Var == ec0.NOT_DEBUG_GESTURE) {
            return;
        }
        if (ec0Var == ec0.START && actionMasked == 5) {
            this.j = ec0.HOLDING;
            this.i = new PointF(motionEvent.getX(1), motionEvent.getY(1));
            defpackage.kf0 kf0Var = this.a;
            fc0 fc0Var = new fc0(this, null);
            kf0Var.getClass();
            this.l = mk5.T(kf0Var, defpackage.zv0.a, new q33(fc0Var, null), 2);
            return;
        }
        if (ec0Var == ec0.HOLDING) {
            if (pointerCount == 2) {
                if (actionMasked != 2) {
                    return;
                }
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= historySize) {
                        break;
                    }
                    if (!a(motionEvent.getHistoricalX(0, i), motionEvent.getHistoricalY(0, i), motionEvent.getHistoricalX(1, i), motionEvent.getHistoricalY(1, i))) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (a(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !z) {
                    return;
                }
            }
            defpackage.ep1 ep1Var = this.l;
            if (ep1Var != null) {
                ep1Var.c(null);
            }
            this.j = ec0.NOT_DEBUG_GESTURE;
        }
    }

    public final boolean a(float f, float f2, float f3, float f4) {
        return Math.abs(this.h.x - f) < ((float) this.k) && Math.abs(this.h.y - f2) < ((float) this.k) && Math.abs(this.i.x - f3) < ((float) this.k) && Math.abs(this.i.y - f4) < ((float) this.k);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0083, code lost:
    
        if (ads_mobile_sdk.cc0.a(r1, r2, r3, r4, r5, r6) == r7) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.hc0 r8, defpackage.ee0 r9) {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof ads_mobile_sdk.gc0
            if (r0 == 0) goto L17
            r0 = r9
            ads_mobile_sdk.gc0 r0 = (ads_mobile_sdk.gc0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L17
            int r1 = r1 - r2
            r0.d = r1
        L15:
            r6 = r0
            goto L1d
        L17:
            ads_mobile_sdk.gc0 r0 = new ads_mobile_sdk.gc0
            r0.<init>(r8, r9)
            goto L15
        L1d:
            java.lang.Object r9 = r6.b
            int r0 = r6.d
            r1 = 0
            r2 = 1
            r3 = 2
            lf0 r7 = defpackage.lf0.a
            if (r0 == 0) goto L3c
            if (r0 == r2) goto L36
            if (r0 != r3) goto L30
            defpackage.wx4.L(r9)
            goto L86
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r1
        L36:
            ads_mobile_sdk.hc0 r8 = r6.a
            defpackage.wx4.L(r9)
            goto L68
        L3c:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.cm0 r9 = r8.c
            r9.getClass()
            int r0 = defpackage.es0.d
            gs0 r0 = defpackage.gs0.SECONDS
            long r4 = defpackage.as4.G(r3, r0)
            es0 r0 = new es0
            r0.<init>(r4)
            ads_mobile_sdk.pl r4 = ads_mobile_sdk.vl.j
            java.lang.String r5 = "gads:debug_hold_gesture:time_millis"
            java.lang.Object r9 = r9.a(r5, r0, r4)
            es0 r9 = (defpackage.es0) r9
            long r4 = r9.a
            r6.a = r8
            r6.d = r2
            java.lang.Object r9 = defpackage.rx.t(r4, r6)
            if (r9 != r7) goto L68
            goto L85
        L68:
            ads_mobile_sdk.ec0 r9 = ads_mobile_sdk.ec0.COMPLETE
            r8.j = r9
            r9 = r1
            ads_mobile_sdk.cc0 r1 = r8.b
            java.lang.String r2 = r8.d
            r0 = r3
            java.lang.String r3 = r8.e
            fq1 r4 = r8.f
            ads_mobile_sdk.e33 r5 = r8.g
            r6.a = r9
            r6.d = r0
            r1.getClass()
            java.lang.Object r8 = ads_mobile_sdk.cc0.a(r1, r2, r3, r4, r5, r6)
            if (r8 != r7) goto L86
        L85:
            return r7
        L86:
            y44 r8 = defpackage.y44.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.hc0.a(ads_mobile_sdk.hc0, ee0):java.lang.Object");
    }
}
