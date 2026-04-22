package ads_mobile_sdk;

import android.util.Base64;
import defpackage.cw0;
import defpackage.ev4;
import defpackage.gm4;
import defpackage.i04;
import defpackage.ow;
import defpackage.tu4;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i00 extends lz0 {
    public final defpackage.kf0 c;
    public final kk2 d;
    public final tu4 e;
    public final cm0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i00(defpackage.kf0 kf0Var, kk2 kk2Var, tu4 tu4Var, cm0 cm0Var) {
        super((iq0) null, 3);
        kf0Var.getClass();
        kk2Var.getClass();
        tu4Var.getClass();
        cm0Var.getClass();
        this.c = kf0Var;
        this.d = kk2Var;
        this.e = tu4Var;
        this.f = cm0Var;
    }

    public final ev4 b() {
        try {
            try {
                cm0 cm0Var = this.f;
                cm0Var.getClass();
                if (!((Boolean) cm0Var.a("gads:block_init_on_crypto:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
                    try {
                        defpackage.u7.a();
                    } catch (GeneralSecurityException e) {
                        ((w23) this.e).a("CryptoUtil: AeadConfig.register()", e);
                    }
                }
                byte[] bArrEncode = Base64.encode(ow.F(defpackage.bk1.o(defpackage.tu2.a)), 11);
                bArrEncode.getClass();
                return new op0(new String(bArrEncode, defpackage.e20.a));
            } catch (GeneralSecurityException e2) {
                ((w23) this.e).a("CryptoUtils.generateKey", e2);
                return new jp0(e2, null, null, 6);
            }
        } catch (IOException e3) {
            ((w23) this.e).a("CryptoUtils.generateKey", e3);
            return new jp0(e3, null, null, 6);
        }
    }

    public final void c() {
        kk2 kk2Var = this.d;
        iq0 iq0Var = iq0.CUI_NAME_SDKINIT_INIT_CRYPTO;
        e33 e33Var = new e33(new qd2(), new e91(), new eg2(), new o6());
        p23 p23Var = c33.b().a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                try {
                    defpackage.u7.a();
                } catch (GeneralSecurityException e) {
                    ((w23) this.e).a("CryptoUtil: AeadConfig.register()", e);
                }
                defpackage.t83.g(o82VarA, null);
                return;
            } catch (Throwable th) {
                try {
                    o82VarA.b(th);
                    if (th instanceof gm4) {
                        throw th;
                    }
                    o82VarA.a(th);
                    if (th instanceof i04) {
                        throw new xq0(th);
                    }
                    if (th instanceof CancellationException) {
                        throw new vo0(th);
                    }
                    if (!(th instanceof tp0)) {
                        throw new bp0(th);
                    }
                    throw th;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        defpackage.t83.g(o82VarA, th2);
                        throw th3;
                    }
                }
            }
        }
        p23 p23VarA = c33.a(iq0Var, cw0Var, true);
        try {
            try {
                defpackage.u7.a();
            } catch (GeneralSecurityException e2) {
                ((w23) this.e).a("CryptoUtil: AeadConfig.register()", e2);
            }
            defpackage.t83.g(p23VarA, null);
        } catch (Throwable th4) {
            try {
                p23VarA.b(th4);
                if (th4 instanceof gm4) {
                    throw th4;
                }
                p23VarA.a(th4);
                if (th4 instanceof i04) {
                    throw new xq0(th4);
                }
                if (th4 instanceof CancellationException) {
                    throw new vo0(th4);
                }
                if (!(th4 instanceof tp0)) {
                    throw new bp0(th4);
                }
                throw th4;
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    defpackage.t83.g(p23VarA, th5);
                    throw th6;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.lz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.g00
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.g00 r0 = (ads_mobile_sdk.g00) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.g00 r0 = new ads_mobile_sdk.g00
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.b
            int r1 = r0.d
            y44 r2 = defpackage.y44.a
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L30
            if (r1 != r4) goto L2a
            ads_mobile_sdk.i00 r7 = r0.a
            defpackage.wx4.L(r8)
            goto L57
        L2a:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r3
        L30:
            defpackage.wx4.L(r8)
            ads_mobile_sdk.cm0 r8 = r7.f
            r8.getClass()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            ads_mobile_sdk.fl r5 = ads_mobile_sdk.vl.b
            java.lang.String r6 = "gads:block_init_on_crypto:enabled"
            java.lang.Object r8 = r8.a(r6, r1, r5)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L72
            r0.a = r7
            r0.d = r4
            java.lang.Object r8 = defpackage.w22.z(r0)
            lf0 r0 = defpackage.lf0.a
            if (r8 != r0) goto L57
            return r0
        L57:
            kf0 r8 = r7.c
            ads_mobile_sdk.h00 r0 = new ads_mobile_sdk.h00
            r0.<init>(r7, r3)
            r8.getClass()
            ads_mobile_sdk.q33 r7 = new ads_mobile_sdk.q33
            r7.<init>(r0, r3)
            r0 = 2
            zv0 r1 = defpackage.zv0.a
            defpackage.mk5.T(r8, r1, r7, r0)
            ads_mobile_sdk.op0 r7 = new ads_mobile_sdk.op0
            r7.<init>(r2)
            return r7
        L72:
            r7.c()
            ads_mobile_sdk.op0 r7 = new ads_mobile_sdk.op0
            r7.<init>(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.i00.e(ee0):java.lang.Object");
    }
}
