package ads_mobile_sdk;

import defpackage.bx4;
import defpackage.cw4;
import defpackage.ki4;
import defpackage.yi1;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r90 {
    public e41 A;
    public cw4 B;
    public u32 C;
    public rs1 D;
    public cw4 E;
    public us1 F;
    public ts1 G;
    public ss1 H;
    public xs1 I;
    public ws1 J;
    public cw4 K;
    public final b80 a;
    public e41 b;
    public e41 c;
    public li2 d;
    public e41 e;
    public cw4 f;
    public yp1 g;
    public e41 h;
    public cw4 i;
    public br1 j;
    public ar1 k;
    public xq1 l;
    public cr1 m;
    public zq1 n;
    public wq1 o;
    public yq1 p;
    public cw4 q;
    public p52 r;
    public o52 s;
    public q52 t;
    public r52 u;
    public u90 v;
    public cw4 w;
    public e41 x;
    public e41 y;
    public e41 z;

    public r90(b80 b80Var, qs qsVar, h1 h1Var, co2 co2Var, Long l, Integer num, defpackage.rr rrVar, rh2 rh2Var, qd2 qd2Var, e91 e91Var, Integer num2, defpackage.xd2 xd2Var) {
        this.a = b80Var;
        a(qsVar, h1Var, rh2Var, xd2Var);
        a(co2Var, l, num, rrVar, qd2Var, e91Var, num2);
        a();
    }

    public final void a(qs qsVar, h1 h1Var, rh2 rh2Var, defpackage.xd2 xd2Var) {
        this.b = e41.a(h1Var);
        e41 e41VarA = e41.a(qsVar);
        this.c = e41VarA;
        b80 b80Var = this.a;
        this.d = new li2(this.b, e41VarA, new mi2(b80Var.p, b80Var.v2, b80Var.g, b80Var.q, b80Var.D, b80Var.I0, b80Var.u0, b80Var.B, b80Var.A));
        e41 e41VarA2 = e41.a(rh2Var);
        this.e = e41VarA2;
        b80 b80Var2 = this.a;
        this.f = new jf0(new o40(b80Var2.q, b80Var2.e, b80Var2.p, b80Var2.g, this.d, e41VarA2, b80Var2.H, this.c));
        b80 b80Var3 = this.a;
        this.g = new yp1(b80Var3.t, b80Var3.q, b80Var3.p, b80Var3.X, b80Var3.B, b80Var3.k3, b80Var3.j3);
        this.h = e41.a(xd2Var);
        b80 b80Var4 = this.a;
        this.i = rv2.a(new tm(b80Var4.D, b80Var4.p, b80Var4.A));
        b80 b80Var5 = this.a;
        this.j = new br1(b80Var5.S3);
        this.k = new ar1(b80Var5.T3);
        this.l = new xq1(b80Var5.U3);
        this.m = new cr1(b80Var5.V3);
        this.n = new zq1(b80Var5.Z);
        this.o = new wq1(b80Var5.W3);
        e41 e41Var = we1.b;
        bx4 bx4Var = new bx4(6);
        bx4Var.a("/videoMeta", this.j);
        bx4Var.a("/video", this.k);
        bx4Var.a("/delayPageLoaded", this.l);
        bx4Var.a("/getLocationInfo", this.m);
        bx4Var.a("/log", this.n);
        bx4Var.a("/instrument", this.o);
        this.p = new yq1(new we1(bx4Var.a));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        yq1 yq1Var = this.p;
        if (yq1Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("GmsgHandlerInstaller", yq1Var);
        dr1 dr1Var = new dr1(new we1(linkedHashMapC));
        b80 b80Var6 = this.a;
        jf0 jf0Var = new jf0(new oq1(b80Var6.e, b80Var6.t, b80Var6.X, dr1Var, b80Var6.p, this.h));
        e41 e41Var2 = this.h;
        cw4 cw4Var = this.i;
        b80 b80Var7 = this.a;
        jf0 jf0Var2 = new jf0(new dp1(e41Var2, cw4Var, b80Var7.A, jf0Var, b80Var7.X, b80Var7.s, b80Var7.t, b80Var7.B));
        op1 op1Var = new op1(jf0Var2);
        b80 b80Var8 = this.a;
        this.q = new jf0(new rl1(b80Var8.e, b80Var8.K, jf0Var2, op1Var, this.h, b80Var8.p));
        e41 e41Var3 = this.b;
        this.r = new p52(e41Var3);
        this.s = new o52(e41Var3, this.a.X3);
    }

    public final void a(co2 co2Var, Long l, Integer num, defpackage.rr rrVar, qd2 qd2Var, e91 e91Var, Integer num2) {
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(2);
        p52 p52Var = this.r;
        if (p52Var != null) {
            linkedHashMapC.put("/canOpenURLs", p52Var);
            o52 o52Var = this.s;
            if (o52Var != null) {
                linkedHashMapC.put("/canOpenIntents", o52Var);
                this.t = new q52(new we1(linkedHashMapC));
                LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(1);
                q52 q52Var = this.t;
                if (q52Var != null) {
                    linkedHashMapC2.put("GmsgHandlerInstaller", q52Var);
                    this.u = new r52(new we1(linkedHashMapC2));
                    this.v = new u90(e41.a(qd2Var));
                    this.w = new jf0(new ss(this.v, new u90(e41.a(e91Var))));
                    this.x = e41.a(rrVar);
                    this.y = e41.a(l);
                    this.z = e41.a(num);
                    this.A = e41.a(co2Var);
                    this.B = new jf0(new rs(this.a.r0));
                    e41 e41VarA = e41.a(num2);
                    e41 e41Var2 = this.x;
                    u32 u32Var = new u32(e41Var2);
                    this.C = u32Var;
                    cw4 cw4Var = this.f;
                    b80 b80Var = this.a;
                    this.D = new rs1(new jf0(new mm1(cw4Var, b80Var.Q3, b80Var.R3, this.g, this.q, this.h, this.u, b80Var.B, this.w, e41Var2, this.e, this.y, this.z, this.b, this.c, this.A, this.B, b80Var.q, e41VarA, u32Var)));
                    jf0 jf0Var = new jf0(yi1.j);
                    this.E = jf0Var;
                    e41 e41Var3 = this.x;
                    e41 e41Var4 = this.h;
                    b80 b80Var2 = this.a;
                    this.F = new us1(new jf0(new mo1(e41Var3, e41Var4, b80Var2.Q0, b80Var2.e, b80Var2.z, jf0Var, b80Var2.Y3)));
                    e41 e41Var5 = this.x;
                    e41 e41Var6 = this.h;
                    b80 b80Var3 = this.a;
                    this.G = new ts1(new jf0(new bt1(e41Var5, e41Var6, b80Var3.Q0, b80Var3.e, b80Var3.z, this.E, b80Var3.Y3)));
                    e41 e41Var7 = this.x;
                    e41 e41Var8 = this.h;
                    b80 b80Var4 = this.a;
                    this.H = new ss1(new jf0(new gr1(e41Var7, e41Var8, b80Var4.Q0, b80Var4.e, b80Var4.z, this.E, b80Var4.Y3)));
                    return;
                }
                ki4.q("provider");
                return;
            }
            ki4.q("provider");
            return;
        }
        ki4.q("provider");
    }

    public final void a() {
        u90 u90Var = new u90(this.H);
        us1 us1Var = this.F;
        ts1 ts1Var = this.G;
        b80 b80Var = this.a;
        jf0 jf0Var = new jf0(new dz2(us1Var, ts1Var, u90Var, b80Var.v0, this.E, b80Var.t, this.w, this.x, this.e, this.y, this.z, this.b, this.c, this.A, this.B, this.C));
        this.I = new xs1(jf0Var);
        this.J = new ws1(new jf0(new sk2(jf0Var, this.w, this.x, this.e, this.y, this.z, this.b, this.c, this.A, this.B, this.C)));
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(3);
        rs1 rs1Var = this.D;
        if (rs1Var != null) {
            linkedHashMapC.put("FirstPartyRenderer", rs1Var);
            xs1 xs1Var = this.I;
            if (xs1Var != null) {
                linkedHashMapC.put("ThirdPartyRenderer", xs1Var);
                ws1 ws1Var = this.J;
                if (ws1Var != null) {
                    linkedHashMapC.put("RtbRendererNative", ws1Var);
                    this.K = new jf0(new a4(new we1(linkedHashMapC)));
                    return;
                } else {
                    ki4.q("provider");
                    return;
                }
            }
            ki4.q("provider");
            return;
        }
        ki4.q("provider");
    }
}
