package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kb1 {
    public final Context a;
    public final String b;
    public final ly2 c;
    public final fh d;
    public final oh e;
    public final Looper f;
    public final int g;
    public final zz4 h;
    public final ul5 i;
    public final qb1 j;

    public kb1(Context context, StyleCreatorActivity styleCreatorActivity, ly2 ly2Var, fh fhVar, jb1 jb1Var) {
        n95.k(context, "Null context is not permitted.");
        n95.k(ly2Var, "Api must not be null.");
        n95.k(jb1Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        n95.k(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.b = attributionTag;
        this.c = ly2Var;
        this.d = fhVar;
        this.f = jb1Var.b;
        oh ohVar = new oh(ly2Var, fhVar, attributionTag);
        this.e = ohVar;
        this.h = new zz4(this);
        qb1 qb1VarF = qb1.f(applicationContext);
        this.j = qb1VarF;
        this.g = qb1VarF.h.getAndIncrement();
        this.i = jb1Var.a;
        if (styleCreatorActivity != null && Looper.myLooper() == Looper.getMainLooper()) {
            zv1 zv1VarB = uv1.b(styleCreatorActivity);
            tz4 tz4Var = (tz4) zv1VarB.e(tz4.class, "ConnectionlessLifecycleHelper");
            if (tz4Var == null) {
                Object obj = mb1.c;
                tz4Var = new tz4(zv1VarB, qb1VarF);
            }
            tz4Var.f.add(ohVar);
            qb1VarF.a(tz4Var);
        }
        i43 i43Var = qb1VarF.n;
        i43Var.sendMessage(i43Var.obtainMessage(7, this));
    }

    public final s15 b() {
        s15 s15Var = new s15(16, false);
        Set set = Collections.EMPTY_SET;
        if (((am) s15Var.b) == null) {
            s15Var.b = new am(0);
        }
        ((am) s15Var.b).addAll(set);
        Context context = this.a;
        s15Var.d = context.getClass().getName();
        s15Var.c = context.getPackageName();
        return s15Var;
    }

    public final void c(int i, q15 q15Var) {
        boolean z = true;
        if (!q15Var.p && !((Boolean) BasePendingResult.q.get()).booleanValue()) {
            z = false;
        }
        q15Var.p = z;
        qb1 qb1Var = this.j;
        qb1Var.getClass();
        g05 g05Var = new g05(new l05(i, q15Var), qb1Var.i.get(), this);
        i43 i43Var = qb1Var.n;
        i43Var.sendMessage(i43Var.obtainMessage(4, g05Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ey5 d(int r14, defpackage.kv r15) {
        /*
            r13 = this;
            hx3 r0 = new hx3
            r0.<init>()
            qb1 r2 = r13.j
            i43 r9 = r2.n
            int r3 = r15.b
            ey5 r10 = r0.a
            if (r3 == 0) goto L8b
            boolean r1 = r2.b()
            if (r1 != 0) goto L16
            goto L57
        L16:
            b93 r1 = defpackage.b93.q()
            java.lang.Object r1 = r1.b
            c93 r1 = (defpackage.c93) r1
            oh r4 = r13.e
            r5 = 1
            if (r1 == 0) goto L59
            boolean r6 = r1.g
            if (r6 == 0) goto L57
            boolean r1 = r1.h
            java.util.concurrent.ConcurrentHashMap r6 = r2.j
            java.lang.Object r6 = r6.get(r4)
            xz4 r6 = (defpackage.xz4) r6
            if (r6 == 0) goto L55
            gh r7 = r6.b
            boolean r8 = r7 instanceof defpackage.ir
            if (r8 == 0) goto L57
            ir r7 = (defpackage.ir) r7
            boolean r8 = r7.hasConnectionInfo()
            if (r8 == 0) goto L55
            boolean r8 = r7.isConnecting()
            if (r8 != 0) goto L55
            tb0 r1 = defpackage.e05.a(r6, r7, r3)
            if (r1 == 0) goto L57
            int r7 = r6.l
            int r7 = r7 + r5
            r6.l = r7
            boolean r5 = r1.h
            goto L59
        L55:
            r5 = r1
            goto L59
        L57:
            r1 = 0
            goto L70
        L59:
            e05 r1 = new e05
            r6 = 0
            if (r5 == 0) goto L64
            long r11 = java.lang.System.currentTimeMillis()
            goto L65
        L64:
            r11 = r6
        L65:
            if (r5 == 0) goto L6b
            long r6 = android.os.SystemClock.elapsedRealtime()
        L6b:
            r7 = r6
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r7)
        L70:
            if (r1 == 0) goto L8b
            r9.getClass()
            ye r3 = new ye
            r4 = 3
            r3.<init>(r9, r4)
            r10.getClass()
            bg5 r4 = new bg5
            r4.<init>(r3, r1)
            rl5 r1 = r10.b
            r1.e(r4)
            r10.r()
        L8b:
            n05 r1 = new n05
            ul5 r3 = r13.i
            r1.<init>(r14, r15, r0, r3)
            java.util.concurrent.atomic.AtomicInteger r14 = r2.i
            g05 r15 = new g05
            int r14 = r14.get()
            r15.<init>(r1, r14, r13)
            r13 = 4
            android.os.Message r13 = r9.obtainMessage(r13, r15)
            r9.sendMessage(r13)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kb1.d(int, kv):ey5");
    }
}
