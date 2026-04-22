package ads_mobile_sdk;

import defpackage.ar4;
import defpackage.ep0;
import defpackage.go4;
import defpackage.j41;
import defpackage.ks4;
import defpackage.ns4;
import defpackage.pk4;
import defpackage.pt4;
import defpackage.rj2;
import defpackage.ur4;
import defpackage.vj4;
import defpackage.vr4;
import defpackage.wu4;
import defpackage.wx4;
import defpackage.xj4;
import defpackage.xw;
import defpackage.yc4;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q73 {
    public final vr4 a;
    public final wu4 b;
    public final go4 c;
    public final n33 d;
    public final ns4 e;
    public final boolean f;
    public final long g;
    public final long h;

    public q73(vr4 vr4Var, wu4 wu4Var, go4 go4Var, n33 n33Var, ns4 ns4Var, boolean z, long j, long j2) {
        this.a = vr4Var;
        this.b = wu4Var;
        this.c = go4Var;
        this.d = n33Var;
        this.e = ns4Var;
        this.f = z;
        this.g = j;
        this.h = j2;
    }

    public final zh0 a(zh0 zh0Var) {
        switch (zh0Var.q()) {
            case STATUS_UNKNOWN:
            case STATUS_FAILURE_ARCHITECTURE_NOT_SUPPORTED:
            case STATUS_FAILURE_INVALID_RESPONSE_DECODE_FAILURE:
            case STATUS_FAILURE_INVALID_RESPONSE_HTTP_ERROR:
            case STATUS_FAILURE_INVALID_RESPONSE_EMPTY_BYTECODE:
            case STATUS_FAILURE_INVALID_RESPONSE_PROTO_ERROR:
            case STATUS_FAILURE_INVALID_RESPONSE_PROTO_ERROR_NPE:
            case STATUS_FAILURE_INVALID_RESPONSE_PROGRAM_VALIDATION_FAILED:
            case STATUS_FAILURE_INVALID_RESPONSE_SIGNATURE_VALIDATION_FAILED:
                n33 n33Var = this.d;
                zg0 zg0Var = zg0.EVENT_ID_UNSPECIFIED;
                ((fe1) n33Var.a).a(1004, -1L, null, pk4.n(new StringBuilder(), zh0Var.q().a, ""));
                throw new ur4(rj2.c(zh0Var.q().a, "r: "));
            case STATUS_UPDATE_PROGRAM_BYTECODE:
            case STATUS_UPDATE_VM_AND_PROGRAM_BYTECODE:
                return zh0Var;
            case STATUS_NO_UPDATE:
                n33 n33Var2 = this.d;
                zg0 zg0Var2 = zg0.EVENT_ID_UNSPECIFIED;
                ((fe1) n33Var2.a).a(1003, -1L, null, pk4.n(new StringBuilder(), zh0Var.q().a, ""));
                throw new ks4(rj2.c(zh0Var.q().a, "r: "));
            case STATUS_FAILURE_INVALID_RESPONSE_HTTP_RUNTIME_EXCEPTION:
                n33 n33Var3 = this.d;
                zg0 zg0Var3 = zg0.EVENT_ID_UNSPECIFIED;
                ((fe1) n33Var3.a).a(1004, -1L, null, pk4.n(new StringBuilder(), zh0Var.q().a, ""));
                throw new ar4(rj2.c(zh0Var.q().a, "r: "));
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    public final defpackage.my1 b(zh0 zh0Var) {
        if (zh0Var.q() == fx2.STATUS_UPDATE_PROGRAM_BYTECODE) {
            return this.c.a(zh0Var.p(), zh0Var.o().c());
        }
        if (zh0Var.q() == fx2.STATUS_UPDATE_VM_AND_PROGRAM_BYTECODE) {
            return this.c.a(zh0Var.p(), zh0Var.r().c(), zh0Var.o().c());
        }
        xw.i("Unreachable");
        return null;
    }

    public final defpackage.my1 c(final int i) {
        n33 n33Var = this.d;
        zg0 zg0Var = zg0.EVENT_ID_PRIMARY_UPDATE_PROGRAM;
        j41 j41VarS = j41.s(this.b.a());
        int i2 = 5;
        xj4 xj4Var = new xj4(i2, this);
        ep0 ep0Var = ep0.a;
        return n33Var.a(zg0Var, (defpackage.my1) wx4.Q(wx4.R(wx4.Q(j41VarS, xj4Var, ep0Var), new pt4(this, 1), ep0Var), new vj4(i2), ep0Var).r(ur4.class, new vj4(6), ep0Var).r(ks4.class, new vj4(7), ep0Var).r(ar4.class, new defpackage.m91() { // from class: ot4
            @Override // defpackage.m91
            public final Object apply(Object obj) {
                return this.a.a(i, (ar4) obj);
            }
        }, ep0Var));
    }

    public final void b(int i) {
        if (!this.f || i >= this.g) {
            return;
        }
        this.e.a(new defpackage.so1(i, 8, this), this.h * ((long) Math.pow(2.0d, i)));
    }

    public static /* synthetic */ b92 a(Throwable th) {
        return null;
    }

    public final /* synthetic */ void a(int i) {
        c(i + 1);
    }

    public final defpackage.my1 a(Boolean bool) {
        if (!bool.booleanValue()) {
            this.d.b(zg0.EVENT_ID_PRIMARY_UPDATE_PROGRAM_NOOP_LOCAL_PROGRAM_STILL_VALID);
            return wx4.G(p73.RESULT_NOOP_LOCAL_PROGRAM_STILL_VALID);
        }
        return c(0);
    }

    public final /* synthetic */ p73 a(int i, ar4 ar4Var) {
        b(i);
        return p73.RESULT_FAILURE_FETCHER_HTTP_RUNTIME_EXCEPTION;
    }

    public final defpackage.my1 a() {
        j41 j41VarS = j41.s(this.c.a());
        int i = 4;
        vj4 vj4Var = new vj4(i);
        ep0 ep0Var = ep0.a;
        defpackage.e0 e0VarR = j41VarS.r(Throwable.class, vj4Var, ep0Var);
        vr4 vr4Var = this.a;
        Objects.requireNonNull(vr4Var);
        return wx4.R(wx4.Q(e0VarR, new xj4(i, vr4Var), ep0Var), new pt4(this, 0), ep0Var);
    }

    public final void a(long j) {
        if (j > 0) {
            this.e.a(new yc4(14, this), j);
        } else {
            a();
        }
    }
}
