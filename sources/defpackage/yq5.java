package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yq5 extends vd5 {
    public final tq5 d;
    public yd5 e;
    public volatile Boolean f;
    public final wp5 g;
    public ScheduledExecutorService h;
    public final r20 i;
    public final ArrayList j;
    public final wp5 k;

    public yq5(ji5 ji5Var) {
        super(ji5Var);
        this.j = new ArrayList();
        this.i = new r20(ji5Var.k);
        this.d = new tq5(this);
        this.g = new wp5(this, ji5Var, 0);
        this.k = new wp5(this, ji5Var, 1);
    }

    public final void A(ComponentName componentName) {
        p();
        if (this.e != null) {
            this.e = null;
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.o.c(componentName, "Disconnected from device MeasurementService");
            p();
            v();
        }
    }

    public final void B() {
        ((ji5) this.b).getClass();
    }

    public final void C() {
        p();
        r20 r20Var = this.i;
        ((ke1) r20Var.c).getClass();
        r20Var.b = SystemClock.elapsedRealtime();
        ((ji5) this.b).getClass();
        this.g.b(((Long) nd5.Y.a(null)).longValue());
    }

    public final void D(Runnable runnable) {
        p();
        if (G()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.j;
        long size = arrayList.size();
        ji5 ji5Var = (ji5) this.b;
        ji5Var.getClass();
        if (size >= 1000) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.b("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.k.b(60000L);
            v();
        }
    }

    public final void E() {
        p();
        ji5 ji5Var = (ji5) this.b;
        if5 if5Var = ji5Var.f;
        ji5.l(if5Var);
        sb0 sb0Var = if5Var.o;
        ArrayList arrayList = this.j;
        sb0Var.c(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                ((Runnable) obj).run();
            } catch (RuntimeException e) {
                if5 if5Var2 = ji5Var.f;
                ji5.l(if5Var2);
                if5Var2.g.c(e, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.k.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.aw5 F(boolean r10) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq5.F(boolean):aw5");
    }

    public final boolean G() {
        p();
        q();
        return this.e != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:258:0x043a A[Catch: all -> 0x0476, TRY_ENTER, TryCatch #54 {all -> 0x0476, blocks: (B:268:0x0466, B:258:0x043a, B:260:0x0440, B:261:0x0443, B:278:0x0487, B:207:0x0371, B:209:0x037b, B:214:0x038c), top: B:415:0x0466 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0472 A[PHI: r4 r5 r23 r24 r26 r36 r37
      0x0472: PHI (r4v15 android.database.sqlite.SQLiteDatabase) = 
      (r4v12 android.database.sqlite.SQLiteDatabase)
      (r4v13 android.database.sqlite.SQLiteDatabase)
      (r4v16 android.database.sqlite.SQLiteDatabase)
     binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x0472: PHI (r5v5 int) = (r5v3 int), (r5v3 int), (r5v6 int) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x0472: PHI (r23v9 int) = (r23v6 int), (r23v7 int), (r23v10 int) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x0472: PHI (r24v9 java.lang.String) = (r24v6 java.lang.String), (r24v7 java.lang.String), (r24v10 java.lang.String) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x0472: PHI (r26v9 java.lang.String) = (r26v6 java.lang.String), (r26v7 java.lang.String), (r26v10 java.lang.String) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x0472: PHI (r36v9 int) = (r36v6 int), (r36v7 int), (r36v10 int) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x0472: PHI (r37v9 java.lang.String) = (r37v6 java.lang.String), (r37v7 java.lang.String), (r37v10 java.lang.String) binds: [B:264:0x0455, B:281:0x0499, B:272:0x0470] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x049c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:475:0x049c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:477:0x049c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H(defpackage.yd5 r67, defpackage.o2 r68, defpackage.aw5 r69) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq5.H(yd5, o2, aw5):void");
    }

    public final void I(n35 n35Var) {
        boolean zW;
        p();
        q();
        ji5 ji5Var = (ji5) this.b;
        ji5Var.getClass();
        ue5 ue5VarN = ji5Var.n();
        ji5 ji5Var2 = (ji5) ue5VarN.b;
        ji5.j(ji5Var2.i);
        byte[] bArrT = iu5.T(n35Var);
        if (bArrT.length > 131072) {
            if5 if5Var = ji5Var2.f;
            ji5.l(if5Var);
            if5Var.h.b("Conditional user property too long for local database. Sending directly to service");
            zW = false;
        } else {
            zW = ue5VarN.w(2, bArrT);
        }
        D(new pp5(this, F(true), zW, new n35(n35Var)));
    }

    @Override // defpackage.vd5
    public final boolean s() {
        return false;
    }

    public final void t(AtomicReference atomicReference) {
        p();
        q();
        D(new rc0(this, atomicReference, F(false)));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(android.os.Bundle r8) {
        /*
            r7 = this;
            r7.p()
            r7.q()
            n55 r4 = new n55
            r4.<init>(r8)
            r7.B()
            java.lang.Object r0 = r7.b
            ji5 r0 = (defpackage.ji5) r0
            u35 r1 = r0.d
            r2 = 0
            ld5 r3 = defpackage.nd5.b1
            boolean r1 = r1.z(r2, r3)
            r2 = 0
            if (r1 == 0) goto L59
            ue5 r0 = r0.n()
            java.lang.Object r1 = r0.b
            ji5 r1 = (defpackage.ji5) r1
            iu5 r3 = r1.i
            if5 r1 = r1.f
            defpackage.ji5.j(r3)
            byte[] r3 = defpackage.iu5.T(r4)
            if (r3 != 0) goto L3f
            defpackage.ji5.l(r1)
            sb0 r0 = r1.h
            java.lang.String r1 = "Null default event parameters; not writing to database"
            r0.b(r1)
        L3d:
            r0 = r2
            goto L54
        L3f:
            int r5 = r3.length
            r6 = 131072(0x20000, float:1.83671E-40)
            if (r5 <= r6) goto L4f
            defpackage.ji5.l(r1)
            sb0 r0 = r1.h
            java.lang.String r1 = "Default event parameters too long for local database. Sending directly to service"
            r0.b(r1)
            goto L3d
        L4f:
            r1 = 4
            boolean r0 = r0.w(r1, r3)
        L54:
            if (r0 == 0) goto L59
            r0 = 1
            r3 = r0
            goto L5a
        L59:
            r3 = r2
        L5a:
            aw5 r2 = r7.F(r2)
            am5 r0 = new am5
            r1 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r1.D(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq5.u(android.os.Bundle):void");
    }

    public final void v() {
        p();
        q();
        if (G()) {
            return;
        }
        if (w()) {
            tq5 tq5Var = this.d;
            yq5 yq5Var = tq5Var.c;
            yq5Var.p();
            Context context = ((ji5) yq5Var.b).a;
            synchronized (tq5Var) {
                try {
                    if (tq5Var.a) {
                        if5 if5Var = ((ji5) tq5Var.c.b).f;
                        ji5.l(if5Var);
                        if5Var.o.b("Connection attempt already in progress");
                        return;
                    } else {
                        if (tq5Var.b != null && (tq5Var.b.isConnecting() || tq5Var.b.isConnected())) {
                            if5 if5Var2 = ((ji5) tq5Var.c.b).f;
                            ji5.l(if5Var2);
                            if5Var2.o.b("Already awaiting connection attempt");
                            return;
                        }
                        tq5Var.b = new xe5(context, Looper.getMainLooper(), tq5Var, tq5Var, 93);
                        if5 if5Var3 = ((ji5) tq5Var.c.b).f;
                        ji5.l(if5Var3);
                        if5Var3.o.b("Connecting to remote service");
                        tq5Var.a = true;
                        n95.j(tq5Var.b);
                        tq5Var.b.checkAvailabilityAndConnect();
                        return;
                    }
                } finally {
                }
            }
        }
        ji5 ji5Var = (ji5) this.b;
        if (ji5Var.d.s()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = ji5Var.a.getPackageManager().queryIntentServices(new Intent().setClassName(ji5Var.a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            if5 if5Var4 = ji5Var.f;
            ji5.l(if5Var4);
            if5Var4.g.b("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(ji5Var.a, "com.google.android.gms.measurement.AppMeasurementService"));
        tq5 tq5Var2 = this.d;
        yq5 yq5Var2 = tq5Var2.c;
        yq5Var2.p();
        Context context2 = ((ji5) yq5Var2.b).a;
        b93 b93VarR = b93.r();
        synchronized (tq5Var2) {
            try {
                boolean z = tq5Var2.a;
                yq5 yq5Var3 = tq5Var2.c;
                if (z) {
                    if5 if5Var5 = ((ji5) yq5Var3.b).f;
                    ji5.l(if5Var5);
                    if5Var5.o.b("Connection attempt already in progress");
                } else {
                    if5 if5Var6 = ((ji5) yq5Var3.b).f;
                    ji5.l(if5Var6);
                    if5Var6.o.b("Using local app measurement service");
                    tq5Var2.a = true;
                    b93VarR.x(context2, context2.getClass().getName(), intent, yq5Var3.d, 129, null);
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w() {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq5.w():boolean");
    }

    public final void x() {
        p();
        q();
        tq5 tq5Var = this.d;
        if (tq5Var.b != null && (tq5Var.b.isConnected() || tq5Var.b.isConnecting())) {
            tq5Var.b.disconnect();
        }
        tq5Var.b = null;
        try {
            b93.r().v(((ji5) this.b).a, tq5Var);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.e = null;
    }

    public final boolean y() {
        p();
        q();
        if (!w()) {
            return true;
        }
        iu5 iu5Var = ((ji5) this.b).i;
        ji5.j(iu5Var);
        return iu5Var.V() >= ((Integer) nd5.J0.a(null)).intValue();
    }

    public final boolean z() {
        p();
        q();
        if (!w()) {
            return true;
        }
        iu5 iu5Var = ((ji5) this.b).i;
        ji5.j(iu5Var);
        return iu5Var.V() >= 241200;
    }
}
