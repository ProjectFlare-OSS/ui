package defpackage;

import android.os.Trace;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q90 {
    public int A;
    public int B;
    public boolean C;
    public final p90 D;
    public final ArrayList E;
    public boolean F;
    public nn3 G;
    public on3 H;
    public rn3 I;
    public boolean J;
    public zr2 K;
    public h10 L;
    public final m90 M;
    public pb N;
    public a21 O;
    public final aa0 P;
    public final ye0 Q;
    public boolean R;
    public long S;
    public y90 T;
    public final x24 a;
    public final v90 b;
    public final on3 c;
    public final pc2 d;
    public final h10 e;
    public final h10 f;
    public final ye2 g;
    public final ca0 h;
    public ir2 j;
    public int k;
    public int l;
    public int m;
    public int[] o;
    public qb2 p;
    public boolean q;
    public boolean r;
    public sb2 v;
    public boolean w;
    public boolean y;
    public final ArrayList i = new ArrayList();
    public final dm1 n = new dm1();
    public final ArrayList s = new ArrayList();
    public final dm1 t = new dm1();
    public zr2 u = zr2.d;
    public final dm1 x = new dm1();
    public int z = -1;

    public q90(x24 x24Var, v90 v90Var, on3 on3Var, pc2 pc2Var, h10 h10Var, h10 h10Var2, ye2 ye2Var, ca0 ca0Var) {
        this.a = x24Var;
        this.b = v90Var;
        this.c = on3Var;
        this.d = pc2Var;
        this.e = h10Var;
        this.f = h10Var2;
        this.g = ye2Var;
        this.h = ca0Var;
        this.C = v90Var.e() || v90Var.c();
        this.D = new p90(0, this);
        this.E = new ArrayList();
        nn3 nn3VarC = on3Var.c();
        nn3VarC.c();
        this.G = nn3VarC;
        on3 on3Var2 = new on3();
        if (v90Var.e()) {
            on3Var2.b();
        }
        if (v90Var.c()) {
            on3Var2.k = new sb2();
        }
        this.H = on3Var2;
        rn3 rn3VarD = on3Var2.d();
        rn3VarD.e(true);
        this.I = rn3VarD;
        this.M = new m90(this, h10Var);
        nn3 nn3VarC2 = this.H.c();
        try {
            pb pbVarA = nn3VarC2.a(0);
            nn3VarC2.c();
            this.N = pbVarA;
            this.O = new a21();
            this.P = new aa0(this);
            ye0 ye0VarH = v90Var.h();
            ye0 ye0VarS = s();
            this.Q = ye0VarH.plus(ye0VarS == null ? zv0.a : ye0VarS);
        } catch (Throwable th) {
            nn3VarC2.c();
            throw th;
        }
    }

    public static final int F(q90 q90Var, int i, boolean z, int i2) {
        nn3 nn3Var = q90Var.G;
        if (nn3Var.j(i)) {
            int i3 = nn3Var.i(i);
            Object objP = nn3Var.p(nn3Var.b, i);
            if (i3 == 206 && um1.d(objP, s90.e)) {
                Object objH = nn3Var.h(i, 0);
                z43 z43Var = objH instanceof z43 ? (z43) objH : null;
                if (z43Var != null) {
                    y43 y43Var = z43Var.a;
                }
                return nn3Var.o(i);
            }
            if (!nn3Var.l(i)) {
                return nn3Var.o(i);
            }
        } else if (nn3Var.d(i)) {
            int i4 = nn3Var.b[(i * 5) + 3] + i;
            int iF = 0;
            for (int i5 = i + 1; i5 < i4; i5 += nn3Var.b[(i5 * 5) + 3]) {
                boolean zL = nn3Var.l(i5);
                if (zL) {
                    q90Var.M.c();
                    m90 m90Var = q90Var.M;
                    Object objN = nn3Var.n(i5);
                    m90Var.c();
                    m90Var.h.add(objN);
                }
                iF += F(q90Var, i5, zL || z, zL ? 0 : i2 + iF);
                if (zL) {
                    q90Var.M.c();
                    q90Var.M.a();
                }
            }
            if (!nn3Var.l(i)) {
                return iF;
            }
        } else if (!nn3Var.l(i)) {
            return nn3Var.o(i);
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q90.A():void");
    }

    public final void B() {
        int i;
        int i2 = this.G.g;
        boolean zL = this.G.l(i2);
        m90 m90Var = this.M;
        if (zL) {
            m90Var.c();
            Object objN = this.G.n(i2);
            m90Var.c();
            m90Var.h.add(objN);
        }
        F(this, i2, zL, 0);
        m90Var.c();
        if (zL) {
            m90Var.a();
        }
        m90Var.d(false);
        dm1 dm1Var = m90Var.d;
        q90 q90Var = m90Var.a;
        nn3 nn3Var = q90Var.G;
        if (nn3Var.c > 0 && dm1Var.a(-2) != (i = nn3Var.i)) {
            if (!m90Var.c && m90Var.e) {
                m90Var.d(false);
                m90Var.b.o.K(fk2.c);
                m90Var.c = true;
            }
            if (i > 0) {
                pb pbVarA = nn3Var.a(i);
                dm1Var.c(i);
                m90Var.d(false);
                bl2 bl2Var = m90Var.b.o;
                bl2Var.K(ek2.c);
                rd.u(bl2Var, 0, pbVarA);
                m90Var.c = true;
            }
        }
        m90Var.b.o.K(mk2.c);
        int i3 = m90Var.f;
        nn3 nn3Var2 = q90Var.G;
        m90Var.f = nn3Var2.b[(nn3Var2.g * 5) + 3] + i3;
    }

    public final void C(zr2 zr2Var) {
        sb2 sb2Var = this.v;
        if (sb2Var == null) {
            sb2Var = new sb2();
            this.v = sb2Var;
        }
        sb2Var.g(this.G.g, zr2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(int r7, int r8, int r9) {
        /*
            r6 = this;
            nn3 r0 = r6.G
            if (r7 != r8) goto L5
            goto L1a
        L5:
            if (r7 == r9) goto L6b
            if (r8 != r9) goto Lb
            goto L6b
        Lb:
            int r1 = r0.q(r7)
            if (r1 != r8) goto L14
            r9 = r8
            goto L6b
        L14:
            int r1 = r0.q(r8)
            if (r1 != r7) goto L1c
        L1a:
            r9 = r7
            goto L6b
        L1c:
            int r1 = r0.q(r7)
            int r2 = r0.q(r8)
            if (r1 != r2) goto L2b
            int r9 = r0.q(r7)
            goto L6b
        L2b:
            r1 = 0
            r2 = r7
            r3 = r1
        L2e:
            if (r2 <= 0) goto L39
            if (r2 == r9) goto L39
            int r2 = r0.q(r2)
            int r3 = r3 + 1
            goto L2e
        L39:
            r2 = r8
            r4 = r1
        L3b:
            if (r2 <= 0) goto L46
            if (r2 == r9) goto L46
            int r2 = r0.q(r2)
            int r4 = r4 + 1
            goto L3b
        L46:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L4a:
            if (r2 >= r9) goto L53
            int r5 = r0.q(r5)
            int r2 = r2 + 1
            goto L4a
        L53:
            int r4 = r4 - r3
            r9 = r8
        L55:
            if (r1 >= r4) goto L5e
            int r9 = r0.q(r9)
            int r1 = r1 + 1
            goto L55
        L5e:
            r1 = r9
            r9 = r5
        L60:
            if (r9 == r1) goto L6b
            int r9 = r0.q(r9)
            int r1 = r0.q(r1)
            goto L60
        L6b:
            if (r7 <= 0) goto L7f
            if (r7 == r9) goto L7f
            boolean r1 = r0.l(r7)
            if (r1 == 0) goto L7a
            m90 r1 = r6.M
            r1.a()
        L7a:
            int r7 = r0.q(r7)
            goto L6b
        L7f:
            r6.k(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q90.D(int, int, int):void");
    }

    public final Object E() {
        boolean z = this.R;
        uk5 uk5Var = l90.a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof u73)) {
                return objM instanceof z43 ? ((z43) objM).a : objM;
            }
        } else if (this.r) {
            s90.a("A call to createNode(), emitNode() or useNode() expected");
            return uk5Var;
        }
        return uk5Var;
    }

    public final boolean G(int i, boolean z) {
        return ((i & 1) == 0 && (this.R || this.y)) || z || !t();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q90.H():void");
    }

    public final void I() {
        nn3 nn3Var = this.G;
        int i = nn3Var.i;
        this.l = i >= 0 ? nn3Var.b[(i * 5) + 1] & 67108863 : 0;
        nn3Var.t();
    }

    public final void J() {
        if (this.l != 0) {
            s90.a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.R) {
            return;
        }
        x13 x13VarR = r();
        if (x13VarR != null) {
            int i = x13VarR.b;
            if ((i & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) == 0) {
                x13VarR.b = i | 16;
            }
        }
        if (this.s.isEmpty()) {
            I();
        } else {
            A();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K(int r27, defpackage.qj2 r28, int r29, java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q90.K(int, qj2, int, java.lang.Object):void");
    }

    public final void L(int i, qj2 qj2Var) {
        K(i, qj2Var, 0, null);
    }

    public final void M(Object obj, boolean z) {
        if (z) {
            nn3 nn3Var = this.G;
            if (nn3Var.k <= 0) {
                if ((nn3Var.b[(nn3Var.g * 5) + 1] & 1073741824) == 0) {
                    su2.a("Expected a node group");
                }
                nn3Var.u();
                return;
            }
            return;
        }
        if (obj != null && this.G.f() != obj) {
            m90 m90Var = this.M;
            m90Var.getClass();
            m90Var.d(false);
            bl2 bl2Var = m90Var.b.o;
            bl2Var.K(vk2.c);
            rd.u(bl2Var, 0, obj);
        }
        this.G.u();
    }

    public final void N(int i) {
        int i2;
        int i3;
        if (this.j != null) {
            K(i, null, 0, null);
            return;
        }
        if (this.r) {
            s90.a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.S = Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) i), 3) ^ ((long) this.m);
        this.m++;
        nn3 nn3Var = this.G;
        boolean z = this.R;
        uk5 uk5Var = l90.a;
        if (z) {
            nn3Var.k++;
            this.I.P(i, uk5Var, uk5Var, false);
            o(false, null);
            return;
        }
        if (nn3Var.g() == i && ((i3 = nn3Var.g) >= nn3Var.h || (nn3Var.b[(i3 * 5) + 1] & 536870912) == 0)) {
            nn3Var.u();
            o(false, null);
            return;
        }
        if (nn3Var.k <= 0 && (i2 = nn3Var.g) != nn3Var.h) {
            int i4 = this.k;
            B();
            this.M.e(i4, nn3Var.s());
            dk0.f(this.s, i2, nn3Var.g);
        }
        nn3Var.k++;
        this.R = true;
        this.K = null;
        if (this.I.w) {
            rn3 rn3VarD = this.H.d();
            this.I = rn3VarD;
            rn3VarD.L();
            this.J = false;
            this.K = null;
        }
        rn3 rn3Var = this.I;
        rn3Var.d();
        int i5 = rn3Var.t;
        rn3Var.P(i, uk5Var, uk5Var, false);
        this.N = rn3Var.b(i5);
        o(false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.q90 O(int r7) {
        /*
            r6 = this;
            r6.N(r7)
            boolean r7 = r6.R
            ye2 r0 = r6.g
            java.util.ArrayList r1 = r6.E
            ca0 r2 = r6.h
            if (r7 == 0) goto L26
            x13 r7 = new x13
            r7.<init>(r2)
            r1.add(r7)
            r6.X(r7)
            int r1 = r6.B
            r7.e = r1
            int r1 = r7.b
            r1 = r1 & (-17)
            r7.b = r1
            r0.h()
            return r6
        L26:
            nn3 r7 = r6.G
            int r7 = r7.i
            java.util.ArrayList r3 = r6.s
            int r7 = defpackage.dk0.x(r7, r3)
            if (r7 < 0) goto L39
            java.lang.Object r7 = r3.remove(r7)
            hn1 r7 = (defpackage.hn1) r7
            goto L3a
        L39:
            r7 = 0
        L3a:
            nn3 r3 = r6.G
            java.lang.Object r3 = r3.m()
            uk5 r4 = defpackage.l90.a
            boolean r4 = defpackage.um1.d(r3, r4)
            if (r4 == 0) goto L51
            x13 r3 = new x13
            r3.<init>(r2)
            r6.X(r3)
            goto L56
        L51:
            r3.getClass()
            x13 r3 = (defpackage.x13) r3
        L56:
            r2 = 0
            r4 = 1
            if (r7 != 0) goto L6e
            int r7 = r3.b
            r5 = r7 & 64
            if (r5 == 0) goto L62
            r5 = r4
            goto L63
        L62:
            r5 = r2
        L63:
            if (r5 == 0) goto L69
            r7 = r7 & (-65)
            r3.b = r7
        L69:
            if (r5 == 0) goto L6c
            goto L6e
        L6c:
            r7 = r2
            goto L6f
        L6e:
            r7 = r4
        L6f:
            int r5 = r3.b
            if (r7 == 0) goto L76
            r7 = r5 | 8
            goto L78
        L76:
            r7 = r5 & (-9)
        L78:
            r3.b = r7
            r1.add(r3)
            int r7 = r6.B
            r3.e = r7
            int r7 = r3.b
            r7 = r7 & (-17)
            r3.b = r7
            r0.h()
            int r7 = r3.b
            r0 = r7 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto Lb4
            r7 = r7 & (-257(0xfffffffffffffeff, float:NaN))
            r7 = r7 | 512(0x200, float:7.17E-43)
            r3.b = r7
            m90 r7 = r6.M
            h10 r7 = r7.b
            bl2 r7 = r7.o
            qk2 r0 = defpackage.qk2.c
            r7.K(r0)
            defpackage.rd.u(r7, r2, r3)
            boolean r7 = r6.y
            if (r7 != 0) goto Lb4
            int r7 = r3.b
            r0 = r7 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto Lb4
            r6.y = r4
            r7 = r7 | 1024(0x400, float:1.435E-42)
            r3.b = r7
        Lb4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q90.O(int):q90");
    }

    public final void P() {
        K(125, null, 2, null);
        this.r = true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void Q() {
        this.m = 0;
        this.G = this.c.c();
        K(100, null, 0, null);
        v90 v90Var = this.b;
        v90Var.getClass();
        zr2 zr2VarB = w90.a;
        this.x.c(this.w ? 1 : 0);
        this.w = c(zr2VarB);
        this.K = null;
        if (!this.q) {
            this.q = v90Var.d();
        }
        if (!this.C) {
            this.C = v90Var.e();
        }
        if (this.C) {
            mr3 mr3Var = ba0.a;
            mr3Var.getClass();
            zr2VarB = zr2VarB.b(mr3Var, new nr3(s()));
        }
        this.u = zr2VarB;
        Set set = (Set) jg0.s(zr2VarB, il1.a);
        if (set != null) {
            set.add(q());
        }
        K(Long.hashCode(v90Var.f()), null, 0, null);
    }

    public final boolean R(x13 x13Var, Object obj) {
        pb pbVar = x13Var.c;
        if (pbVar == null) {
            return false;
        }
        int iA = this.G.a.a(pbVar);
        if (!this.F || iA < this.G.g) {
            return false;
        }
        ArrayList arrayList = this.s;
        int iX = dk0.x(iA, arrayList);
        if (iX < 0) {
            int i = -(iX + 1);
            if (!(obj instanceof ho0)) {
                obj = null;
            }
            arrayList.add(i, new hn1(x13Var, iA, obj));
            return true;
        }
        hn1 hn1Var = (hn1) arrayList.get(iX);
        if (!(obj instanceof ho0)) {
            hn1Var.c = null;
            return true;
        }
        Object obj2 = hn1Var.c;
        if (obj2 == null) {
            hn1Var.c = obj;
            return true;
        }
        if (obj2 instanceof mc2) {
            ((mc2) obj2).a(obj);
            return true;
        }
        int i2 = gd3.a;
        mc2 mc2Var = new mc2(2);
        mc2Var.j(obj2);
        mc2Var.j(obj);
        hn1Var.c = mc2Var;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void S(defpackage.lc2 r15) {
        /*
            r14 = this;
            java.util.ArrayList r14 = r14.s
            int r0 = defpackage.ei4.m(r14)
        L6:
            r1 = -1
            if (r1 >= r0) goto L2a
            java.lang.Object r1 = r14.get(r0)
            hn1 r1 = (defpackage.hn1) r1
            x13 r2 = r1.a
            pb r2 = r2.c
            if (r2 == 0) goto L24
            boolean r3 = r2.a()
            if (r3 == 0) goto L24
            int r3 = r1.b
            int r2 = r2.a
            if (r3 == r2) goto L27
            r1.b = r2
            goto L27
        L24:
            r14.remove(r0)
        L27:
            int r0 = r0 + (-1)
            goto L6
        L2a:
            java.lang.Object[] r0 = r15.b
            java.lang.Object[] r1 = r15.c
            long[] r15 = r15.a
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L86
            r3 = 0
            r4 = r3
        L37:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L81
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L51:
            if (r9 >= r7) goto L7f
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L7b
            int r10 = r4 << 3
            int r10 = r10 + r9
            r11 = r0[r10]
            r10 = r1[r10]
            r11.getClass()
            x13 r11 = (defpackage.x13) r11
            pb r12 = r11.c
            if (r12 == 0) goto L7b
            int r12 = r12.a
            tx r13 = defpackage.tx.D
            if (r10 != r13) goto L73
            r10 = 0
        L73:
            hn1 r13 = new hn1
            r13.<init>(r11, r12, r10)
            r14.add(r13)
        L7b:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L51
        L7f:
            if (r7 != r8) goto L86
        L81:
            if (r4 == r2) goto L86
            int r4 = r4 + 1
            goto L37
        L86:
            h5 r15 = defpackage.dk0.a
            defpackage.p50.F(r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q90.S(lc2):void");
    }

    public final void T(int i, int i2) {
        if (Y(i) != i2) {
            if (i < 0) {
                qb2 qb2Var = this.p;
                if (qb2Var == null) {
                    qb2Var = new qb2();
                    this.p = qb2Var;
                }
                qb2Var.f(i, i2);
                return;
            }
            int[] iArr = this.o;
            if (iArr == null) {
                int i3 = this.G.c;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.o = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final void U(int i, int i2) {
        int iY = Y(i);
        if (iY != i2) {
            int i3 = i2 - iY;
            ArrayList arrayList = this.i;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iY2 = Y(i) + i3;
                T(i, iY2);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        ir2 ir2Var = (ir2) arrayList.get(i4);
                        if (ir2Var != null && ir2Var.a(i, iY2)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                nn3 nn3Var = this.G;
                if (i < 0) {
                    i = nn3Var.i;
                } else if (nn3Var.l(i)) {
                    return;
                } else {
                    i = this.G.q(i);
                }
            }
        }
    }

    public final zr2 V(zr2 zr2Var, zr2 zr2Var2) {
        zr2Var.getClass();
        yr2 yr2Var = new yr2(zr2Var);
        yr2Var.putAll(zr2Var2);
        zr2 zr2VarA = yr2Var.a();
        L(204, s90.d);
        w();
        X(zr2VarA);
        w();
        X(zr2Var2);
        l(false);
        return zr2VarA;
    }

    public final void W(Object obj) {
        if (obj instanceof y43) {
            z43 z43Var = new z43((y43) obj, this.m - 1);
            if (this.R) {
                bl2 bl2Var = this.M.b.o;
                bl2Var.K(lk2.c);
                rd.u(bl2Var, 0, z43Var);
            }
            this.d.add(obj);
            obj = z43Var;
        }
        X(obj);
    }

    public final void X(Object obj) {
        if (this.R) {
            rn3 rn3Var = this.I;
            if (rn3Var.n <= 0 || rn3Var.i == rn3Var.k) {
                rn3Var.E(obj);
                return;
            }
            sb2 sb2Var = rn3Var.s;
            if (sb2Var == null) {
                sb2Var = new sb2();
            }
            rn3Var.s = sb2Var;
            int i = rn3Var.v;
            Object objB = sb2Var.b(i);
            if (objB == null) {
                objB = new ec2();
                sb2Var.g(i, objB);
            }
            ((ec2) objB).a(obj);
            return;
        }
        nn3 nn3Var = this.G;
        boolean z = nn3Var.n;
        m90 m90Var = this.M;
        if (!z) {
            pb pbVarA = nn3Var.a(nn3Var.i);
            bl2 bl2Var = m90Var.b.o;
            bl2Var.K(uj2.c);
            rd.v(bl2Var, 0, pbVarA, 1, obj);
            return;
        }
        int iB = (nn3Var.l - qn3.b(nn3Var.b, nn3Var.i)) - 1;
        if (m90Var.a.G.i - m90Var.f >= 0) {
            m90Var.d(true);
            bl2 bl2Var2 = m90Var.b.o;
            bl2Var2.K(gk2.g);
            rd.u(bl2Var2, 0, obj);
            bl2Var2.q[bl2Var2.r - bl2Var2.o[bl2Var2.p - 1].a] = iB;
            return;
        }
        nn3 nn3Var2 = this.G;
        pb pbVarA2 = nn3Var2.a(nn3Var2.i);
        bl2 bl2Var3 = m90Var.b.o;
        bl2Var3.K(gk2.f);
        rd.v(bl2Var3, 0, obj, 1, pbVarA2);
        bl2Var3.q[bl2Var3.r - bl2Var3.o[bl2Var3.p - 1].a] = iB;
    }

    public final int Y(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.G.o(i) : i2;
        }
        qb2 qb2Var = this.p;
        if (qb2Var == null || qb2Var.c(i) < 0) {
            return 0;
        }
        int iC = qb2Var.c(i);
        if (iC >= 0) {
            return qb2Var.c[iC];
        }
        throw new NoSuchElementException(pk4.k(i, "Cannot find value for key "));
    }

    public final void Z() {
        if (!this.r) {
            s90.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (this.R) {
            s90.a("useNode() called while inserting");
        }
        nn3 nn3Var = this.G;
        Object objN = nn3Var.n(nn3Var.i);
        m90 m90Var = this.M;
        m90Var.c();
        m90Var.h.add(objN);
        if (this.y && (objN instanceof d90)) {
            m90Var.b();
            m90Var.b.o.K(yk2.c);
        }
    }

    public final void a() {
        e();
        this.i.clear();
        this.n.b = 0;
        this.t.b = 0;
        this.x.b = 0;
        this.v = null;
        a21 a21Var = this.O;
        a21Var.p.G();
        a21Var.o.G();
        this.S = 0L;
        this.A = 0;
        this.r = false;
        this.R = false;
        this.y = false;
        this.F = false;
        this.z = -1;
        nn3 nn3Var = this.G;
        if (!nn3Var.f) {
            nn3Var.c();
        }
        if (this.I.w) {
            return;
        }
        p();
    }

    public final void b(Object obj, e91 e91Var) {
        if (this.R) {
            bl2 bl2Var = this.O.o;
            bl2Var.K(wk2.c);
            rd.u(bl2Var, 0, obj);
            e91Var.getClass();
            z34.g(2, e91Var);
            rd.u(bl2Var, 1, e91Var);
            return;
        }
        m90 m90Var = this.M;
        m90Var.b();
        bl2 bl2Var2 = m90Var.b.o;
        bl2Var2.K(wk2.c);
        e91Var.getClass();
        z34.g(2, e91Var);
        rd.v(bl2Var2, 0, obj, 1, e91Var);
    }

    public final boolean c(Object obj) {
        if (um1.d(w(), obj)) {
            return false;
        }
        X(obj);
        return true;
    }

    public final boolean d(Object obj) {
        if (w() == obj) {
            return false;
        }
        X(obj);
        return true;
    }

    public final void e() {
        this.j = null;
        this.k = 0;
        this.l = 0;
        this.S = 0L;
        this.r = false;
        m90 m90Var = this.M;
        m90Var.c = false;
        m90Var.d.b = 0;
        m90Var.f = 0;
        m90Var.e = true;
        m90Var.g = 0;
        m90Var.h.clear();
        m90Var.i = -1;
        m90Var.j = -1;
        m90Var.k = -1;
        m90Var.l = 0;
        this.E.clear();
        this.o = null;
        this.p = null;
    }

    public final Object f(xy2 xy2Var) {
        return jg0.s(h(), xy2Var);
    }

    public final void g(o81 o81Var) {
        if (!this.r) {
            s90.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (!this.R) {
            s90.a("createNode() can only be called when inserting");
        }
        dm1 dm1Var = this.n;
        int i = dm1Var.a[dm1Var.b - 1];
        rn3 rn3Var = this.I;
        pb pbVarB = rn3Var.b(rn3Var.v);
        this.l++;
        a21 a21Var = this.O;
        bl2 bl2Var = a21Var.o;
        bl2Var.K(gk2.d);
        rd.u(bl2Var, 0, o81Var);
        bl2Var.q[bl2Var.r - bl2Var.o[bl2Var.p - 1].a] = i;
        rd.u(bl2Var, 1, pbVarB);
        bl2 bl2Var2 = a21Var.p;
        bl2Var2.K(gk2.e);
        bl2Var2.q[bl2Var2.r - bl2Var2.o[bl2Var2.p - 1].a] = i;
        rd.u(bl2Var2, 0, pbVarB);
    }

    public final zr2 h() {
        zr2 zr2Var;
        zr2 zr2Var2 = this.K;
        if (zr2Var2 != null) {
            return zr2Var2;
        }
        int iQ = this.G.i;
        boolean z = this.R;
        qj2 qj2Var = s90.c;
        if (z && this.J) {
            int iD = this.I.v;
            while (iD > 0) {
                if (this.I.s(iD) == 202 && um1.d(this.I.t(iD), qj2Var)) {
                    Object objQ = this.I.q(iD);
                    objQ.getClass();
                    zr2 zr2Var3 = (zr2) objQ;
                    this.K = zr2Var3;
                    return zr2Var3;
                }
                rn3 rn3Var = this.I;
                iD = rn3Var.D(rn3Var.b, iD);
            }
        }
        if (this.G.c > 0) {
            while (iQ > 0) {
                if (this.G.i(iQ) == 202) {
                    nn3 nn3Var = this.G;
                    if (um1.d(nn3Var.p(nn3Var.b, iQ), qj2Var)) {
                        sb2 sb2Var = this.v;
                        if (sb2Var == null || (zr2Var = (zr2) sb2Var.b(iQ)) == null) {
                            nn3 nn3Var2 = this.G;
                            Object objB = nn3Var2.b(nn3Var2.b, iQ);
                            objB.getClass();
                            zr2Var = (zr2) objB;
                        }
                        this.K = zr2Var;
                        return zr2Var;
                    }
                }
                iQ = this.G.q(iQ);
            }
        }
        zr2 zr2Var4 = this.u;
        this.K = zr2Var4;
        return zr2Var4;
    }

    public final f90 i() {
        Collection collection;
        if (!this.b.i()) {
            return null;
        }
        mx1 mx1VarI = ei4.i();
        rn3 rn3Var = this.I;
        mx1VarI.addAll(cf1.i(rn3Var, null, rn3Var.t, null));
        nn3 nn3Var = this.G;
        boolean z = nn3Var.f;
        int[] iArr = nn3Var.b;
        if (z || nn3Var.c == 0) {
            collection = cw0.a;
        } else {
            h13 h13Var = new h13(nn3Var);
            int iQ = nn3Var.i;
            Object objValueOf = Integer.valueOf(nn3Var.l - qn3.b(iArr, iQ));
            while (iQ >= 0) {
                h13Var.o(nn3Var.i(iQ), nn3Var.k(iQ) ? nn3Var.p(iArr, iQ) : l90.a, nn3Var.a.o(iQ), objValueOf);
                objValueOf = nn3Var.a(iQ);
                iQ = nn3Var.q(iQ);
            }
            collection = (ArrayList) h13Var.b;
        }
        mx1VarI.addAll(collection);
        mx1VarI.addAll(x());
        return new f90(ei4.f(mx1VarI));
    }

    public final void j(lc2 lc2Var, e91 e91Var) {
        ArrayList arrayList = this.s;
        if (this.F) {
            s90.a("Reentrant composition is not supported");
        }
        this.g.h();
        Trace.beginSection("Compose:recompose");
        try {
            this.B = Long.hashCode(fo3.j().g());
            this.v = null;
            S(lc2Var);
            this.k = 0;
            this.F = true;
            try {
                Q();
                Object objW = w();
                if (objW != e91Var && e91Var != null) {
                    X(e91Var);
                }
                p90 p90Var = this.D;
                wc2 wc2VarS = sg0.s();
                try {
                    wc2VarS.b(p90Var);
                    qj2 qj2Var = s90.a;
                    if (e91Var != null) {
                        L(200, qj2Var);
                        z34.g(2, e91Var);
                        e91Var.invoke(this, 1);
                        l(false);
                    } else if (!this.w || objW == null || objW.equals(l90.a)) {
                        H();
                    } else {
                        L(200, qj2Var);
                        z34.g(2, objW);
                        e91 e91Var2 = (e91) objW;
                        z34.g(2, e91Var2);
                        e91Var2.invoke(this, 1);
                        l(false);
                    }
                    wc2VarS.l(wc2VarS.c - 1);
                    n();
                    this.F = false;
                    arrayList.clear();
                    if (!this.I.w) {
                        s90.a("Check failed");
                    }
                    p();
                } catch (Throwable th) {
                    wc2VarS.l(wc2VarS.c - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void k(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        k(this.G.q(i), i2);
        if (this.G.l(i)) {
            Object objN = this.G.n(i);
            m90 m90Var = this.M;
            m90Var.c();
            m90Var.h.add(objN);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x050b  */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(boolean r43) {
        /*
            Method dump skipped, instruction units count: 1603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q90.l(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[EDGE_INSN: B:59:0x0082->B:28:0x0082 BREAK  A[LOOP:0: B:15:0x003e->B:27:0x007f], EDGE_INSN: B:60:0x0082->B:28:0x0082 BREAK  A[LOOP:0: B:15:0x003e->B:27:0x007f]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.x13 m() {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q90.m():x13");
    }

    public final void n() {
        l(false);
        this.b.getClass();
        l(false);
        m90 m90Var = this.M;
        if (m90Var.c) {
            m90Var.d(false);
            m90Var.d(false);
            m90Var.b.o.K(bk2.c);
            m90Var.c = false;
        }
        m90Var.b();
        if (m90Var.d.b != 0) {
            s90.a("Missed recording an endGroup()");
        }
        if (!this.i.isEmpty()) {
            s90.a("Start/end imbalance");
        }
        e();
        this.G.c();
        this.w = this.x.b() != 0;
    }

    public final void o(boolean z, ir2 ir2Var) {
        this.i.add(this.j);
        this.j = ir2Var;
        int i = this.l;
        dm1 dm1Var = this.n;
        dm1Var.c(i);
        dm1Var.c(this.m);
        dm1Var.c(this.k);
        if (z) {
            this.k = 0;
        }
        this.l = 0;
        this.m = 0;
    }

    public final void p() {
        on3 on3Var = new on3();
        if (this.C) {
            on3Var.b();
        }
        if (this.b.c()) {
            on3Var.k = new sb2();
        }
        this.H = on3Var;
        rn3 rn3VarD = on3Var.d();
        rn3VarD.e(true);
        this.I = rn3VarD;
    }

    public final x90 q() {
        y90 y90Var = this.T;
        if (y90Var != null) {
            return y90Var;
        }
        y90 y90Var2 = new y90(this.h);
        this.T = y90Var2;
        return y90Var2;
    }

    public final x13 r() {
        if (this.A != 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (x13) arrayList.get(arrayList.size() - 1);
    }

    public final aa0 s() {
        if (this.b.i()) {
            return this.P;
        }
        return null;
    }

    public final boolean t() {
        x13 x13VarR;
        return (this.R || this.y || this.w || (x13VarR = r()) == null || (x13VarR.b & 8) != 0) ? false : true;
    }

    public final void u(ArrayList arrayList) {
        h10 h10Var = this.f;
        m90 m90Var = this.M;
        h10 h10Var2 = m90Var.b;
        try {
            m90Var.b = h10Var;
            h10Var.o.K(ok2.c);
            if (arrayList.size() <= 0) {
                m90Var.b();
                m90Var.b.o.K(ck2.c);
                m90Var.f = 0;
            } else {
                gm2 gm2Var = (gm2) arrayList.get(0);
                pa2 pa2Var = (pa2) gm2Var.a;
                pa2Var.getClass();
                throw null;
            }
        } finally {
            m90Var.b = h10Var2;
        }
    }

    public final void v(zr2 zr2Var, Object obj) {
        K(126665345, null, 0, null);
        w();
        X(obj);
        long j = this.S;
        try {
            this.S = 126665345L;
            if (this.R) {
                rn3 rn3Var = this.I;
                int i = rn3Var.v;
                int iR = rn3Var.r(i);
                int[] iArr = rn3Var.b;
                int i2 = (iR * 5) + 1;
                int i3 = iArr[i2];
                if ((i3 & 134217728) == 0) {
                    int i4 = (i3 & (-134217729)) | 134217728;
                    iArr[i2] = i4;
                    if ((67108864 & i4) == 0) {
                        rn3Var.S(rn3Var.D(iArr, i));
                    }
                }
            }
            boolean z = (this.R || um1.d(this.G.f(), zr2Var)) ? false : true;
            if (z) {
                C(zr2Var);
            }
            K(202, s90.c, 0, zr2Var);
            this.K = null;
            this.w = z;
            throw null;
        } finally {
        }
    }

    public final Object w() {
        boolean z = this.R;
        uk5 uk5Var = l90.a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof u73)) {
                return objM;
            }
        } else if (this.r) {
            s90.a("A call to createNode(), emitNode() or useNode() expected");
            return uk5Var;
        }
        return uk5Var;
    }

    public final List x() {
        v90 v90Var = this.b;
        u90 u90VarG = v90Var.g();
        ca0 ca0Var = u90VarG != null ? (ca0) u90VarG : null;
        if (ca0Var != null) {
            on3 on3Var = ca0Var.f;
            nn3 nn3VarC = on3Var.c();
            try {
                Integer numT = cf1.t(nn3VarC, v90Var, 0, nn3VarC.c);
                if (numT != null) {
                    nn3VarC = on3Var.c();
                    try {
                        ArrayList arrayListP = cf1.P(nn3VarC, numT.intValue(), 0);
                        nn3VarC.c();
                        return l50.X(arrayListP, ca0Var.t.x());
                    } finally {
                    }
                }
            } finally {
            }
        }
        return cw0.a;
    }

    public final int y(int i) {
        int iQ = this.G.q(i) + 1;
        int i2 = 0;
        while (iQ < i) {
            if (!this.G.k(iQ)) {
                i2++;
            }
            iQ += this.G.b[(iQ * 5) + 3];
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0058 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0005, B:6:0x0015, B:8:0x0023, B:12:0x002c, B:11:0x0029, B:15:0x0033, B:20:0x003f, B:22:0x0047, B:24:0x004d, B:25:0x0051, B:26:0x0052, B:28:0x0058, B:21:0x0043), top: B:33:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z(defpackage.ca0 r9, defpackage.ca0 r10, java.lang.Integer r11, java.util.List r12, defpackage.o81 r13) {
        /*
            r8 = this;
            boolean r0 = r8.F
            int r1 = r8.k
            r2 = 1
            r8.F = r2     // Catch: java.lang.Throwable -> L27
            r2 = 0
            r8.k = r2     // Catch: java.lang.Throwable -> L27
            r3 = r12
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Throwable -> L27
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L27
            r4 = r2
        L12:
            r5 = 0
            if (r4 >= r3) goto L2f
            java.lang.Object r6 = r12.get(r4)     // Catch: java.lang.Throwable -> L27
            gm2 r6 = (defpackage.gm2) r6     // Catch: java.lang.Throwable -> L27
            java.lang.Object r7 = r6.a     // Catch: java.lang.Throwable -> L27
            x13 r7 = (defpackage.x13) r7     // Catch: java.lang.Throwable -> L27
            java.lang.Object r6 = r6.b     // Catch: java.lang.Throwable -> L27
            if (r6 == 0) goto L29
            r8.R(r7, r6)     // Catch: java.lang.Throwable -> L27
            goto L2c
        L27:
            r9 = move-exception
            goto L61
        L29:
            r8.R(r7, r5)     // Catch: java.lang.Throwable -> L27
        L2c:
            int r4 = r4 + 1
            goto L12
        L2f:
            if (r9 == 0) goto L58
            if (r11 == 0) goto L38
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L27
            goto L39
        L38:
            r11 = -1
        L39:
            if (r10 == 0) goto L52
            if (r10 == r9) goto L52
            if (r11 < 0) goto L52
            r9.p = r10     // Catch: java.lang.Throwable -> L27
            r9.q = r11     // Catch: java.lang.Throwable -> L27
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L4c
            r9.p = r5     // Catch: java.lang.Throwable -> L27
            r9.q = r2     // Catch: java.lang.Throwable -> L27
            goto L56
        L4c:
            r10 = move-exception
            r9.p = r5     // Catch: java.lang.Throwable -> L27
            r9.q = r2     // Catch: java.lang.Throwable -> L27
            throw r10     // Catch: java.lang.Throwable -> L27
        L52:
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L27
        L56:
            if (r10 != 0) goto L5c
        L58:
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L27
        L5c:
            r8.F = r0
            r8.k = r1
            return r10
        L61:
            r8.F = r0
            r8.k = r1
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q90.z(ca0, ca0, java.lang.Integer, java.util.List, o81):java.lang.Object");
    }
}
