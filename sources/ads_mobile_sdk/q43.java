package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import defpackage.fr;
import defpackage.is4;
import defpackage.mk5;
import defpackage.pk4;
import defpackage.qs4;
import defpackage.tu4;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q43 extends qs4 implements defpackage.er, fr {
    public static final /* synthetic */ int i = 0;
    public final defpackage.kf0 a;
    public final Context b;
    public final tu4 c;
    public final is4 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final defpackage.p70 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q43(defpackage.kf0 kf0Var, Context context, tu4 tu4Var) {
        super("com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
        kf0Var.getClass();
        context.getClass();
        tu4Var.getClass();
        this.a = kf0Var;
        this.b = context;
        this.c = tu4Var;
        this.d = new is4(context, Looper.getMainLooper(), this, this, 8);
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new defpackage.q70();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r6 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ads_mobile_sdk.m43
            if (r0 == 0) goto L13
            r0 = r6
            ads_mobile_sdk.m43 r0 = (ads_mobile_sdk.m43) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.m43 r0 = new ads_mobile_sdk.m43
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            ads_mobile_sdk.q43 r5 = r0.a
            defpackage.wx4.L(r6)
            goto L60
        L2b:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r2
        L31:
            defpackage.wx4.L(r6)
            return r6
        L35:
            defpackage.wx4.L(r6)
            java.util.concurrent.atomic.AtomicBoolean r6 = r5.e
            boolean r6 = r6.getAndSet(r4)
            lf0 r1 = defpackage.lf0.a
            if (r6 == 0) goto L4e
            p70 r5 = r5.h
            r0.d = r4
            java.lang.Object r5 = r5.d(r0)
            if (r5 != r1) goto L4d
            goto L5f
        L4d:
            return r5
        L4e:
            is4 r6 = r5.d
            r6.checkAvailabilityAndConnect()
            p70 r6 = r5.h
            r0.a = r5
            r0.d = r3
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L60
        L5f:
            return r1
        L60:
            ev4 r6 = (defpackage.ev4) r6
            kf0 r0 = r5.a
            ads_mobile_sdk.n43 r1 = new ads_mobile_sdk.n43
            r1.<init>(r5, r2)
            r5 = 3
            defpackage.mk5.T(r0, r2, r1, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.q43.a(ee0):java.lang.Object");
    }

    @Override // defpackage.er
    public final void onConnected(Bundle bundle) {
        if (this.g.getAndSet(true)) {
            return;
        }
        mk5.T(this.a, null, new p43(this, null), 3);
    }

    @Override // defpackage.fr
    public final void onConnectionFailed(defpackage.pb0 pb0Var) {
        pb0Var.getClass();
        mp0 mp0Var = new mp0("Failed to connect to GMSCore. Code: " + pb0Var.g + ", message: " + pb0Var.i);
        if (this.f.getAndSet(true)) {
            return;
        }
        ((defpackage.q70) this.h).N(mp0Var);
    }

    @Override // defpackage.er
    public final void onConnectionSuspended(int i2) {
        mp0 mp0Var = new mp0(pk4.k(i2, "GMSCore connection suspended. Code: "));
        if (this.f.getAndSet(true)) {
            return;
        }
        ((defpackage.q70) this.h).N(mp0Var);
    }

    public final void a(bh0 bh0Var) {
        bh0Var.getClass();
        mp0 mp0Var = new mp0(bh0Var.b() + ". Error code: " + bh0Var.a());
        if (this.f.getAndSet(true)) {
            return;
        }
        ((defpackage.q70) this.h).N(mp0Var);
    }
}
