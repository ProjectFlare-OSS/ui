package defpackage;

import android.app.Application;
import android.content.Context;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x24 implements xy0, il, zx5, ho5, nf5 {
    public static x24 e;
    public static x24 f;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public x24(int i) {
        this.a = i;
        switch (i) {
            case 7:
                this.b = new p25("", 0L, null);
                this.c = new p25("", 0L, null);
                this.d = new ArrayList();
                break;
            case 10:
                break;
            default:
                this.b = new WeakHashMap();
                this.c = new WeakHashMap();
                this.d = new WeakHashMap();
                break;
        }
    }

    @Override // defpackage.il
    public void a(int i, Object obj) {
        ((du1) this.d).w(i, (du1) obj);
    }

    @Override // defpackage.il
    public void b(Object obj) {
        ((ArrayList) this.c).add(this.d);
        this.d = obj;
    }

    @Override // defpackage.il
    public void c() {
        h23 rectManager;
        ec ecVar;
        h23 rectManager2;
        du1 du1Var = (du1) this.d;
        eo eoVar = du1Var.F;
        if (!du1Var.C()) {
            mk1.a("onReuse is only expected on attached node");
        }
        du1Var.u = false;
        if (du1Var.N) {
            du1Var.N = false;
        } else {
            w92 w92Var = (dx3) du1Var.F.f;
            for (w92 w92Var2 = w92Var; w92Var2 != null; w92Var2 = w92Var2.f) {
                if (w92Var2.o) {
                    w92Var2.V();
                }
            }
            for (w92 w92Var3 = w92Var; w92Var3 != null; w92Var3 = w92Var3.f) {
                if (w92Var3.o) {
                    w92Var3.X();
                }
            }
            while (w92Var != null) {
                if (w92Var.o) {
                    w92Var.R();
                }
                w92Var = w92Var.f;
            }
        }
        int i = du1Var.c;
        ed edVar = du1Var.p;
        if (edVar != null && (rectManager2 = edVar.getRectManager()) != null) {
            rectManager2.h(du1Var);
        }
        du1Var.c = lf3.a.addAndGet(1);
        ed edVar2 = du1Var.p;
        if (edVar2 != null) {
            edVar2.m18getLayoutNodes().f(i);
            edVar2.m18getLayoutNodes().g(du1Var.c, du1Var);
        }
        for (w92 w92Var4 = (w92) eoVar.g; w92Var4 != null; w92Var4 = w92Var4.g) {
            w92Var4.Q();
        }
        eoVar.g();
        if (eoVar.f(8)) {
            du1Var.A();
        }
        du1.O(du1Var);
        ed edVar3 = du1Var.p;
        if (edVar3 != null && ed.i() && (ecVar = edVar3.I) != null) {
            ed edVar4 = ecVar.c;
            gj2 gj2Var = ecVar.a;
            tb2 tb2Var = ecVar.g;
            if (tb2Var.e(i)) {
                gj2Var.s(edVar4, i, false);
            }
            kf3 kf3VarS = du1Var.s();
            if (kf3VarS != null && kf3VarS.a.b(sf3.p)) {
                tb2Var.a(du1Var.c);
                gj2Var.s(edVar4, du1Var.c, true);
            }
        }
        ed edVar5 = du1Var.p;
        if (edVar5 == null || (rectManager = edVar5.getRectManager()) == null) {
            return;
        }
        rectManager.f(du1Var, true);
    }

    public /* bridge */ /* synthetic */ Object clone() {
        switch (this.a) {
            case 7:
                x24 x24Var = new x24(((p25) this.b).clone());
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ArrayList) x24Var.d).add(((p25) obj).clone());
                }
                return x24Var;
            default:
                return super.clone();
        }
    }

    @Override // defpackage.il
    public void d(int i, int i2, int i3) {
        du1 du1Var = (du1) this.d;
        l92 l92Var = du1Var.l;
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            wc2 wc2Var = (wc2) l92Var.b;
            q qVar = (q) l92Var.c;
            Object objL = wc2Var.l(i5);
            qVar.invoke();
            ((wc2) l92Var.b).a(i6, (du1) objL);
            qVar.invoke();
        }
        du1Var.H();
        du1Var.B();
        du1Var.z();
    }

    @Override // defpackage.il
    public void f(int i, int i2) {
        du1 du1Var = (du1) this.d;
        l92 l92Var = du1Var.l;
        if (i2 < 0) {
            mk1.a("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            du1Var.F((du1) ((wc2) l92Var.b).a[i3]);
            Object objL = ((wc2) l92Var.b).l(i3);
            ((q) l92Var.c).invoke();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    @Override // defpackage.ay5
    public Object g() {
        Application application = (Application) ((ml1) this.c).a;
        t85 t85Var = w85.b;
        rd.K(t85Var);
        return new h85(application, t85Var, (z75) ((yx5) this.d).g(), false);
    }

    @Override // defpackage.zy2
    public Object get() {
        return new w24(new p14(3), new k14(2), (om0) ((jg) this.b).get(), (l35) ((w80) this.c).get(), (k24) ((k24) this.d).get());
    }

    @Override // defpackage.il
    public void h() {
        this.d = ((ArrayList) this.c).remove(r0.size() - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    @Override // defpackage.ho5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i(int r8, java.lang.Throwable r9, byte[] r10) {
        /*
            r7 = this;
            java.lang.Object r10 = r7.b
            do5 r10 = (defpackage.do5) r10
            r10.p()
            java.lang.Object r0 = r7.d
            rs5 r0 = (defpackage.rs5) r0
            r1 = 200(0xc8, float:2.8E-43)
            if (r8 == r1) goto L18
            r1 = 204(0xcc, float:2.86E-43)
            if (r8 == r1) goto L18
            r1 = 304(0x130, float:4.26E-43)
            if (r8 != r1) goto L33
            r8 = r1
        L18:
            if (r9 != 0) goto L33
            java.lang.Object r8 = r10.b
            ji5 r8 = (defpackage.ji5) r8
            if5 r8 = r8.f
            defpackage.ji5.l(r8)
            sb0 r8 = r8.o
            long r1 = r0.f
            java.lang.Long r9 = java.lang.Long.valueOf(r1)
            java.lang.String r1 = "[sgtm] Upload succeeded for row_id"
            r8.c(r9, r1)
            po5 r8 = defpackage.po5.SUCCESS
            goto L6f
        L33:
            java.lang.Object r1 = r10.b
            ji5 r1 = (defpackage.ji5) r1
            if5 r1 = r1.f
            defpackage.ji5.l(r1)
            sb0 r1 = r1.j
            long r2 = r0.f
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            java.lang.String r4 = "[sgtm] Upload failed for row_id. response, exception"
            r1.e(r4, r2, r3, r9)
            ld5 r9 = defpackage.nd5.u
            r1 = 0
            java.lang.Object r9 = r9.a(r1)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r1 = ","
            java.lang.String[] r9 = r9.split(r1)
            java.util.List r9 = java.util.Arrays.asList(r9)
            java.lang.String r8 = java.lang.String.valueOf(r8)
            boolean r8 = r9.contains(r8)
            if (r8 == 0) goto L6d
            po5 r8 = defpackage.po5.BACKOFF
            goto L6f
        L6d:
            po5 r8 = defpackage.po5.FAILURE
        L6f:
            java.lang.Object r7 = r7.c
            java.util.concurrent.atomic.AtomicReference r7 = (java.util.concurrent.atomic.AtomicReference) r7
            java.lang.Object r9 = r10.b
            ji5 r9 = (defpackage.ji5) r9
            yq5 r9 = r9.o()
            f35 r1 = new f35
            long r3 = r0.f
            int r2 = r8.a
            long r5 = r0.k
            r1.<init>(r2, r3, r5)
            r9.p()
            r9.q()
            r0 = 1
            aw5 r0 = r9.F(r0)
            rc0 r2 = new rc0
            r5 = 23
            r2.<init>(r9, r0, r1, r5)
            r9.D(r2)
            java.lang.Object r9 = r10.b
            ji5 r9 = (defpackage.ji5) r9
            if5 r9 = r9.f
            defpackage.ji5.l(r9)
            sb0 r9 = r9.o
            java.lang.Long r10 = java.lang.Long.valueOf(r3)
            java.lang.String r0 = "[sgtm] Updated status for row_id"
            r9.d(r10, r8, r0)
            monitor-enter(r7)
            r7.set(r8)     // Catch: java.lang.Throwable -> Lb8
            r7.notifyAll()     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lb8
            return
        Lb8:
            r0 = move-exception
            r8 = r0
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lb8
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x24.i(int, java.lang.Throwable, byte[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:6:0x0020, B:21:0x006b, B:24:0x008f, B:15:0x0032, B:17:0x0058, B:19:0x0063, B:20:0x0067), top: B:31:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:6:0x0020, B:21:0x006b, B:24:0x008f, B:15:0x0032, B:17:0x0058, B:19:0x0063, B:20:0x0067), top: B:31:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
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
    @Override // defpackage.nf5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(java.lang.String r8, int r9, java.lang.Throwable r10, byte[] r11, java.util.Map r12) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x24.j(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    @Override // defpackage.il
    public /* bridge */ /* synthetic */ void k(int i, Object obj) {
    }

    @Override // defpackage.il
    public void l() {
        ed edVar = ((du1) this.b).p;
        if (edVar != null) {
            edVar.v();
        }
    }

    @Override // defpackage.il
    public Object m() {
        return this.d;
    }

    public void n() {
        ((ArrayList) this.c).clear();
        this.d = this.b;
        du1 du1Var = (du1) this.b;
        l92 l92Var = du1Var.l;
        int i = ((wc2) l92Var.b).c;
        while (true) {
            i--;
            wc2 wc2Var = (wc2) l92Var.b;
            if (-1 >= i) {
                wc2Var.g();
                ((q) l92Var.c).invoke();
                return;
            }
            du1Var.F((du1) wc2Var.a[i]);
        }
    }

    public void o(Runnable runnable) {
        ((pg3) this.b).execute(runnable);
    }

    public synchronized void p(int i, int i2, long j, long j2) {
        ((ji5) this.b).k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = (AtomicLong) this.d;
        if (atomicLong.get() != -1 && jElapsedRealtime - atomicLong.get() <= 1800000) {
            return;
        }
        ey5 ey5VarE = ((ub1) this.c).e(new nx3(0, Arrays.asList(new p92(36301, i, 0, j, j2, null, null, 0, i2))));
        r20 r20Var = new r20(this, jElapsedRealtime);
        ey5VarE.getClass();
        ey5VarE.b(ix3.a, r20Var);
    }

    public String toString() {
        switch (this.a) {
            case 9:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                ps3 ps3Var = (ps3) ((ps3) this.c).c;
                String str = "";
                while (ps3Var != null) {
                    Object obj = ps3Var.b;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r1.length() - 1);
                    }
                    ps3Var = (ps3) ps3Var.c;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ x24(ut5 ut5Var, String str, Object obj, int i) {
        this.a = i;
        this.b = str;
        this.c = obj;
        this.d = ut5Var;
    }

    public x24(Context context, ji5 ji5Var) {
        this.a = 12;
        this.d = new AtomicLong(-1L);
        this.c = new ub1(context, null, ub1.m, new ox3("measurement:api"), jb1.c);
        this.b = ji5Var;
    }

    public x24(String str) {
        this.a = 9;
        ps3 ps3Var = new ps3(21, false);
        this.c = ps3Var;
        this.d = ps3Var;
        this.b = str;
    }

    public x24(p25 p25Var) {
        this.a = 7;
        this.b = p25Var;
        this.c = p25Var.clone();
        this.d = new ArrayList();
    }

    public x24(WorkDatabase_Impl workDatabase_Impl) {
        this.a = 6;
        this.b = workDatabase_Impl;
        new bo0(workDatabase_Impl, 4);
        this.c = new jw3(workDatabase_Impl, 1);
        this.d = new jw3(workDatabase_Impl, 2);
    }

    public x24(ExecutorService executorService) {
        this.a = 5;
        this.c = new Handler(Looper.getMainLooper());
        this.d = new jg4(0, this);
        this.b = new pg3(executorService);
    }

    public /* synthetic */ x24(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public x24(Context context, LocationManager locationManager) {
        this.a = 1;
        this.d = new v34();
        this.b = context;
        this.c = locationManager;
    }

    public x24(du1 du1Var) {
        this.a = 3;
        this.b = du1Var;
        this.c = new ArrayList();
        this.d = du1Var;
    }
}
