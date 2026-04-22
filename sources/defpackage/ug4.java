package defpackage;

import android.content.Context;
import android.database.Cursor;
import androidx.work.ListenableWorker;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ug4 implements Runnable {
    public static final String s = g02.g("WorkerWrapper");
    public Context a;
    public String b;
    public List c;
    public og4 d;
    public ListenableWorker e;
    public x24 f;
    public qy1 g;
    public li3 h;
    public qx2 i;
    public WorkDatabase j;
    public l35 k;
    public xg0 l;
    public ps3 m;
    public ArrayList n;
    public String o;
    public bi3 p;
    public my1 q;
    public volatile boolean r;

    public final void a(qy1 qy1Var) {
        boolean z = qy1Var instanceof py1;
        String str = s;
        if (!z) {
            if (qy1Var instanceof oy1) {
                g02.e().f(str, s82.p("Worker result RETRY for ", this.o), new Throwable[0]);
                c();
                return;
            }
            g02.e().f(str, s82.p("Worker result FAILURE for ", this.o), new Throwable[0]);
            if (this.d.c()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        g02.e().f(str, s82.p("Worker result SUCCESS for ", this.o), new Throwable[0]);
        if (this.d.c()) {
            d();
            return;
        }
        xg0 xg0Var = this.l;
        String str2 = this.b;
        l35 l35Var = this.k;
        WorkDatabase workDatabase = this.j;
        workDatabase.c();
        try {
            l35Var.s(3, str2);
            l35Var.q(str2, ((py1) this.g).a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayListF = xg0Var.F(str2);
            int size = arrayListF.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListF.get(i);
                i++;
                String str3 = (String) obj;
                if (l35Var.i(str3) == 5) {
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) xg0Var.b;
                    x83 x83VarB = x83.b(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                    if (str3 == null) {
                        x83VarB.G(1);
                    } else {
                        x83VarB.g(1, str3);
                    }
                    workDatabase_Impl.b();
                    Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
                    try {
                        if (cursorT.moveToFirst() && cursorT.getInt(0) != 0) {
                            g02.e().f(str, "Setting status to enqueued for " + str3, new Throwable[0]);
                            l35Var.s(1, str3);
                            l35Var.r(jCurrentTimeMillis, str3);
                        }
                    } finally {
                        cursorT.close();
                        x83VarB.c();
                    }
                }
            }
            workDatabase.q();
            workDatabase.h();
            e(false);
        } catch (Throwable th) {
            workDatabase.h();
            e(false);
            throw th;
        }
    }

    public final void b() {
        List list = this.c;
        String str = this.b;
        WorkDatabase workDatabase = this.j;
        if (!h()) {
            workDatabase.c();
            try {
                int i = this.k.i(str);
                x24 x24VarV = workDatabase.v();
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) x24VarV.b;
                workDatabase_Impl.b();
                jw3 jw3Var = (jw3) x24VarV.c;
                l81 l81VarA = jw3Var.a();
                if (str == null) {
                    l81VarA.G(1);
                } else {
                    l81VarA.g(1, str);
                }
                workDatabase_Impl.c();
                try {
                    l81VarA.b();
                    workDatabase_Impl.q();
                    if (i == 0) {
                        e(false);
                    } else if (i == 2) {
                        a(this.g);
                    } else if (!s82.h(i)) {
                        c();
                    }
                    workDatabase.q();
                    workDatabase.h();
                } finally {
                    workDatabase_Impl.h();
                    jw3Var.c(l81VarA);
                }
            } catch (Throwable th) {
                workDatabase.h();
                throw th;
            }
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((id3) it.next()).c(str);
            }
            kd3.a(this.h, workDatabase, list);
        }
    }

    public final void c() {
        String str = this.b;
        l35 l35Var = this.k;
        WorkDatabase workDatabase = this.j;
        workDatabase.c();
        try {
            l35Var.s(1, str);
            l35Var.r(System.currentTimeMillis(), str);
            l35Var.n(-1L, str);
            workDatabase.q();
        } finally {
            workDatabase.h();
            e(true);
        }
    }

    public final void d() {
        String str = this.b;
        l35 l35Var = this.k;
        WorkDatabase workDatabase = this.j;
        workDatabase.c();
        try {
            l35Var.r(System.currentTimeMillis(), str);
            l35Var.s(1, str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) l35Var.a;
            workDatabase_Impl.b();
            jw3 jw3Var = (jw3) l35Var.g;
            l81 l81VarA = jw3Var.a();
            if (str == null) {
                l81VarA.G(1);
            } else {
                l81VarA.g(1, str);
            }
            workDatabase_Impl.c();
            try {
                l81VarA.b();
                workDatabase_Impl.q();
                workDatabase_Impl.h();
                jw3Var.c(l81VarA);
                l35Var.n(-1L, str);
                workDatabase.q();
            } catch (Throwable th) {
                workDatabase_Impl.h();
                jw3Var.c(l81VarA);
                throw th;
            }
        } finally {
            workDatabase.h();
            e(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(boolean r6) {
        /*
            r5 = this;
            androidx.work.impl.WorkDatabase r0 = r5.j
            r0.c()
            androidx.work.impl.WorkDatabase r0 = r5.j     // Catch: java.lang.Throwable -> L42
            l35 r0 = r0.w()     // Catch: java.lang.Throwable -> L42
            r0.getClass()     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"
            r2 = 0
            x83 r1 = defpackage.x83.b(r2, r1)     // Catch: java.lang.Throwable -> L42
            java.lang.Object r0 = r0.a     // Catch: java.lang.Throwable -> L42
            androidx.work.impl.WorkDatabase_Impl r0 = (androidx.work.impl.WorkDatabase_Impl) r0     // Catch: java.lang.Throwable -> L42
            r0.b()     // Catch: java.lang.Throwable -> L42
            android.database.Cursor r0 = defpackage.w22.t(r0, r1)     // Catch: java.lang.Throwable -> L42
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L2f
            r4 = 1
            if (r3 == 0) goto L31
            int r3 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L31
            r3 = r4
            goto L32
        L2f:
            r6 = move-exception
            goto L90
        L31:
            r3 = r2
        L32:
            r0.close()     // Catch: java.lang.Throwable -> L42
            r1.c()     // Catch: java.lang.Throwable -> L42
            if (r3 != 0) goto L44
            android.content.Context r0 = r5.a     // Catch: java.lang.Throwable -> L42
            java.lang.Class<androidx.work.impl.background.systemalarm.RescheduleReceiver> r1 = androidx.work.impl.background.systemalarm.RescheduleReceiver.class
            defpackage.am2.a(r0, r1, r2)     // Catch: java.lang.Throwable -> L42
            goto L44
        L42:
            r6 = move-exception
            goto L97
        L44:
            if (r6 == 0) goto L5a
            l35 r0 = r5.k     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r5.b     // Catch: java.lang.Throwable -> L42
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L42
            r0.s(r4, r1)     // Catch: java.lang.Throwable -> L42
            l35 r0 = r5.k     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r5.b     // Catch: java.lang.Throwable -> L42
            r2 = -1
            r0.n(r2, r1)     // Catch: java.lang.Throwable -> L42
        L5a:
            og4 r0 = r5.d     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L7c
            androidx.work.ListenableWorker r0 = r5.e     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L7c
            boolean r0 = r0.a()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L7c
            qx2 r0 = r5.i     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r5.b     // Catch: java.lang.Throwable -> L42
            java.lang.Object r2 = r0.k     // Catch: java.lang.Throwable -> L42
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L42
            java.util.HashMap r3 = r0.f     // Catch: java.lang.Throwable -> L79
            r3.remove(r1)     // Catch: java.lang.Throwable -> L79
            r0.h()     // Catch: java.lang.Throwable -> L79
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            goto L7c
        L79:
            r6 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            throw r6     // Catch: java.lang.Throwable -> L42
        L7c:
            androidx.work.impl.WorkDatabase r0 = r5.j     // Catch: java.lang.Throwable -> L42
            r0.q()     // Catch: java.lang.Throwable -> L42
            androidx.work.impl.WorkDatabase r0 = r5.j
            r0.h()
            bi3 r5 = r5.p
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r5.j(r6)
            return
        L90:
            r0.close()     // Catch: java.lang.Throwable -> L42
            r1.c()     // Catch: java.lang.Throwable -> L42
            throw r6     // Catch: java.lang.Throwable -> L42
        L97:
            androidx.work.impl.WorkDatabase r5 = r5.j
            r5.h()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug4.e(boolean):void");
    }

    public final void f() {
        l35 l35Var = this.k;
        String str = this.b;
        int i = l35Var.i(str);
        String str2 = s;
        if (i == 2) {
            g02.e().b(str2, s82.q("Status for ", str, " is RUNNING;not doing any work and rescheduling for later execution"), new Throwable[0]);
            e(true);
            return;
        }
        g02 g02VarE = g02.e();
        StringBuilder sbS = pk4.s("Status for ", str, " is ");
        sbS.append(s82.C(i));
        sbS.append("; not doing any work");
        g02VarE.b(str2, sbS.toString(), new Throwable[0]);
        e(false);
    }

    public final void g() {
        l35 l35Var = this.k;
        String str = this.b;
        WorkDatabase workDatabase = this.j;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (!linkedList.isEmpty()) {
                String str2 = (String) linkedList.remove();
                if (l35Var.i(str2) != 6) {
                    l35Var.s(4, str2);
                }
                linkedList.addAll(this.l.F(str2));
            }
            l35Var.q(str, ((ny1) this.g).a);
            workDatabase.q();
        } finally {
            workDatabase.h();
            e(false);
        }
    }

    public final boolean h() {
        if (!this.r) {
            return false;
        }
        g02.e().b(s, s82.p("Work interrupted for ", this.o), new Throwable[0]);
        if (this.k.i(this.b) == 0) {
            e(false);
            return true;
        }
        e(!s82.h(r0));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2 A[Catch: all -> 0x007e, TryCatch #4 {all -> 0x007e, blocks: (B:13:0x0055, B:16:0x005f, B:21:0x0081, B:23:0x0085, B:26:0x00ad, B:28:0x00b3, B:30:0x00b9, B:43:0x0101, B:35:0x00c2, B:38:0x00d1, B:40:0x00d9), top: B:113:0x0055 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 733
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug4.run():void");
    }
}
