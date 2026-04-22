package ads_mobile_sdk;

import ads_mobile_sdk.b92;
import ads_mobile_sdk.u82;
import ads_mobile_sdk.wh;
import android.content.Context;
import android.text.TextUtils;
import defpackage.ep0;
import defpackage.go4;
import defpackage.j41;
import defpackage.lz4;
import defpackage.mv4;
import defpackage.ou4;
import defpackage.qx4;
import defpackage.vj4;
import defpackage.wu4;
import defpackage.wx4;
import defpackage.xk4;
import defpackage.yy4;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u82 implements wu4 {
    public final Context a;
    public final xk4 b;
    public final go4 c;
    public final n33 d;
    public final ExecutorService e;
    public final h92 f;
    public final qx4 g;

    public u82(Context context, xk4 xk4Var, go4 go4Var, n33 n33Var, ExecutorService executorService, h92 h92Var, qx4 qx4Var) {
        this.a = context;
        this.b = xk4Var;
        this.c = go4Var;
        this.d = n33Var;
        this.e = executorService;
        this.f = h92Var;
        this.g = qx4Var;
    }

    /* JADX WARN: Finally extract failed */
    public final zh0 a(b92 b92Var) {
        f92 f92Var;
        boolean zA;
        String strR = b92Var.r().r();
        String strO = b92Var.r().o();
        n33 n33Var = this.d;
        o23 o23Var = new o23(zg0.EVENT_ID_DG_FETCHER_GASS_CLIENT_INVOCATION, n33Var.b, n33Var.a);
        try {
            o23Var.b();
            fo0 fo0Var = new fo0(this.a, (wh) this.b.get(), strR, strO, this.g);
            try {
                f92Var = (f92) fo0Var.f.poll(50000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                fo0Var.a(2009, fo0Var.i, e);
                f92Var = null;
            }
            fo0Var.a(3004, fo0Var.i, null);
            if (f92Var == null) {
                f92Var = new f92(null, 1, 1);
            }
            f92 f92Var2 = f92Var;
            o23Var.a();
            if (f92Var2.c == 2) {
                this.d.b(zg0.EVENT_ID_DG_FETCHER_PROGRAM_NO_UPDATE);
                fx2 fx2Var = fx2.STATUS_NO_UPDATE;
                yy4 yy4VarS = zh0.s();
                yy4VarS.e(fx2Var);
                return (zh0) yy4VarS.a();
            }
            byte[] bArr = f92Var2.b;
            if (bArr == null || bArr.length == 0) {
                this.d.b(zg0.EVENT_ID_GET_EMPTY_PROGRAM_FROM_GASS);
                fx2 fx2Var2 = fx2.STATUS_FAILURE_INVALID_RESPONSE_EMPTY_BYTECODE;
                yy4 yy4VarS2 = zh0.s();
                yy4VarS2.e(fx2Var2);
                return (zh0) yy4VarS2.a();
            }
            try {
                io0 io0VarA = io0.a(bArr, oh0.b());
                if (io0VarA.p().r().isEmpty() || io0VarA.p().o().isEmpty() || io0VarA.o().c().length == 0) {
                    this.d.b(zg0.EVENT_ID_DG_FETCHER_PROGRAM_EMPTY_BYTECODE);
                } else {
                    if (b92Var.equals(b92.q()) || !TextUtils.equals(b92Var.r().r(), io0VarA.p().r()) || !TextUtils.equals(b92Var.r().o(), io0VarA.p().o())) {
                        if (f92Var2.c == 4) {
                            h92 h92Var = this.f;
                            byte[] bArrC = io0VarA.q().c();
                            h92Var.getClass();
                            try {
                                defpackage.cf1.n(h92Var.a);
                                defpackage.cf1.R(h92Var.a, bArrC);
                                j93 j93Var = h92Var.b;
                                File file = h92Var.a;
                                j93Var.getClass();
                                zA = j93.a(file);
                            } catch (IOException | GeneralSecurityException e2) {
                                n33 n33Var2 = h92Var.c;
                                zg0 zg0Var = zg0.EVENT_ID_UNSPECIFIED;
                                ((fe1) n33Var2.a).a(2026, -1L, e2, null);
                                zA = false;
                            }
                            try {
                                h92Var.a.delete();
                            } catch (SecurityException unused) {
                            }
                            if (!zA) {
                                this.d.b(zg0.EVENT_ID_DG_FETCHER_PROGRAM_SIGNATURE_VERIFICATION_FAILURE);
                                fx2 fx2Var3 = fx2.STATUS_FAILURE_INVALID_RESPONSE_SIGNATURE_VALIDATION_FAILED;
                                yy4 yy4VarS3 = zh0.s();
                                yy4VarS3.e(fx2Var3);
                                return (zh0) yy4VarS3.a();
                            }
                        }
                        yy4 yy4VarS4 = zh0.s();
                        int i = f92Var2.c;
                        yy4VarS4.e(i != 2 ? i != 3 ? i != 4 ? i != 6 ? fx2.STATUS_UNKNOWN : fx2.STATUS_FAILURE_ARCHITECTURE_NOT_SUPPORTED : fx2.STATUS_UPDATE_VM_AND_PROGRAM_BYTECODE : fx2.STATUS_UPDATE_PROGRAM_BYTECODE : fx2.STATUS_NO_UPDATE);
                        lz4 lz4VarT = b92.t();
                        c92 c92VarP = io0VarA.p();
                        lz4VarT.b();
                        b92 b92Var2 = (b92) lz4VarT.b;
                        b92Var2.getClass();
                        c92VarP.getClass();
                        b92Var2.metadata_ = c92VarP;
                        b92Var2.metadataCase_ = 1;
                        wh whVar = (wh) this.b.get();
                        lz4VarT.b();
                        b92 b92Var3 = (b92) lz4VarT.b;
                        b92Var3.getClass();
                        b92Var3.architecture_ = whVar.a;
                        b92Var3.bitField0_ |= 1;
                        b92 b92Var4 = (b92) lz4VarT.a();
                        yy4VarS4.b();
                        zh0 zh0Var = (zh0) yy4VarS4.b;
                        zh0Var.getClass();
                        zh0Var.metadata_ = b92Var4;
                        zh0Var.bitField0_ |= 1;
                        go goVarQ = io0VarA.q();
                        yy4VarS4.b();
                        zh0 zh0Var2 = (zh0) yy4VarS4.b;
                        zh0Var2.getClass();
                        goVarQ.getClass();
                        zh0Var2.bitField0_ |= 4;
                        zh0Var2.vm_ = goVarQ;
                        go goVarO = io0VarA.o();
                        yy4VarS4.b();
                        zh0 zh0Var3 = (zh0) yy4VarS4.b;
                        zh0Var3.getClass();
                        goVarO.getClass();
                        zh0Var3.bitField0_ |= 2;
                        zh0Var3.bytecode_ = goVarO;
                        return (zh0) yy4VarS4.a();
                    }
                    this.d.b(zg0.EVENT_ID_DG_FETCHER_PROGRAM_SAME_CHECKSUM);
                }
                fx2 fx2Var4 = fx2.STATUS_FAILURE_INVALID_RESPONSE_PROGRAM_VALIDATION_FAILED;
                yy4 yy4VarS5 = zh0.s();
                yy4VarS5.e(fx2Var4);
                return (zh0) yy4VarS5.a();
            } catch (sa1 e3) {
                n33 n33Var3 = this.d;
                zg0 zg0Var2 = zg0.EVENT_ID_UNSPECIFIED;
                ((fe1) n33Var3.a).a(15204, -1L, e3, null);
                fx2 fx2Var5 = fx2.STATUS_FAILURE_INVALID_RESPONSE_PROTO_ERROR;
                yy4 yy4VarS6 = zh0.s();
                yy4VarS6.e(fx2Var5);
                return (zh0) yy4VarS6.a();
            } catch (NullPointerException unused2) {
                this.d.b(zg0.EVENT_ID_DG_FETCHER_NPE_PARSING_GASS_PROGRAM);
                fx2 fx2Var6 = fx2.STATUS_FAILURE_INVALID_RESPONSE_PROTO_ERROR_NPE;
                yy4 yy4VarS7 = zh0.s();
                yy4VarS7.e(fx2Var6);
                return (zh0) yy4VarS7.a();
            }
        } finally {
        }
    }

    @Override // defpackage.wu4
    public final defpackage.my1 a() {
        n33 n33Var = this.d;
        zg0 zg0Var = zg0.EVENT_ID_DG_FETCHER_FETCH_PROGRAM;
        xk4 xk4Var = this.b;
        Objects.requireNonNull(xk4Var);
        j41 j41VarS = j41.s(wx4.K(new defpackage.oa0(13, xk4Var), this.e));
        final int i = 0;
        defpackage.m91 m91Var = new defpackage.m91(this) { // from class: bw4
            public final /* synthetic */ u82 b;

            {
                this.b = this;
            }

            @Override // defpackage.m91
            public final Object apply(Object obj) {
                int i2 = i;
                u82 u82Var = this.b;
                switch (i2) {
                    case 0:
                        return Integer.valueOf(u82Var.a((wh) obj));
                    default:
                        return u82Var.a((b92) obj);
                }
            }
        };
        ep0 ep0Var = ep0.a;
        final int i2 = 1;
        return n33Var.a(zg0Var, (defpackage.my1) wx4.Q(wx4.R(wx4.Q(j41VarS, m91Var, ep0Var), new ou4(1, this), ep0Var), new defpackage.m91(this) { // from class: bw4
            public final /* synthetic */ u82 b;

            {
                this.b = this;
            }

            @Override // defpackage.m91
            public final Object apply(Object obj) {
                int i22 = i2;
                u82 u82Var = this.b;
                switch (i22) {
                    case 0:
                        return Integer.valueOf(u82Var.a((wh) obj));
                    default:
                        return u82Var.a((b92) obj);
                }
            }
        }, this.e).r(mv4.class, new vj4(10), ep0Var));
    }

    public final /* synthetic */ defpackage.my1 a(Integer num) {
        return this.c.a();
    }

    public final int a(wh whVar) {
        int iOrdinal = whVar.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
            return 0;
        }
        n33 n33Var = this.d;
        zg0 zg0Var = zg0.EVENT_ID_UNSPECIFIED;
        ((fe1) n33Var.a).a(15203, -1L, null, whVar.name());
        throw new mv4();
    }

    public static zh0 a(mv4 mv4Var) {
        fx2 fx2Var = fx2.STATUS_FAILURE_ARCHITECTURE_NOT_SUPPORTED;
        yy4 yy4VarS = zh0.s();
        yy4VarS.e(fx2Var);
        return (zh0) yy4VarS.a();
    }
}
