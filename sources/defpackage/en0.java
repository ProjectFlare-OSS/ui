package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class en0 implements xf4, wx0 {
    public static final String j = g02.g("DelayMetCommandHandler");
    public final Context a;
    public final int b;
    public final String c;
    public final cw3 d;
    public final yf4 e;
    public PowerManager.WakeLock h;
    public boolean i = false;
    public int g = 0;
    public final Object f = new Object();

    public en0(Context context, int i, String str, cw3 cw3Var) {
        this.a = context;
        this.b = i;
        this.d = cw3Var;
        this.c = str;
        this.e = new yf4(context, cw3Var.b, this);
    }

    public final void a() {
        synchronized (this.f) {
            try {
                this.e.c();
                this.d.c.b(this.c);
                PowerManager.WakeLock wakeLock = this.h;
                if (wakeLock != null && wakeLock.isHeld()) {
                    g02.e().b(j, "Releasing wakelock " + this.h + " for WorkSpec " + this.c, new Throwable[0]);
                    this.h.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wx0
    public final void b(String str, boolean z) {
        g02.e().b(j, "onExecuted " + str + ", " + z, new Throwable[0]);
        a();
        int i = 3;
        int i2 = this.b;
        cw3 cw3Var = this.d;
        Context context = this.a;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            intent.putExtra("KEY_WORKSPEC_ID", this.c);
            cw3Var.e(new rj(cw3Var, i2, i, intent));
        }
        if (this.i) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            cw3Var.e(new rj(cw3Var, i2, i, intent2));
        }
    }

    public final void c() {
        StringBuilder sb = new StringBuilder();
        String str = this.c;
        sb.append(str);
        sb.append(" (");
        sb.append(this.b);
        sb.append(")");
        this.h = mc4.a(this.a, sb.toString());
        g02 g02VarE = g02.e();
        PowerManager.WakeLock wakeLock = this.h;
        String str2 = j;
        g02VarE.b(str2, "Acquiring wakelock " + wakeLock + " for WorkSpec " + str, new Throwable[0]);
        this.h.acquire();
        og4 og4VarL = this.d.e.c.w().l(str);
        if (og4VarL == null) {
            e();
            return;
        }
        boolean zB = og4VarL.b();
        this.i = zB;
        if (zB) {
            this.e.b(Collections.singletonList(og4VarL));
        } else {
            g02.e().b(str2, s82.p("No constraints for ", str), new Throwable[0]);
            f(Collections.singletonList(str));
        }
    }

    @Override // defpackage.xf4
    public final void d(ArrayList arrayList) {
        e();
    }

    public final void e() {
        synchronized (this.f) {
            try {
                if (this.g < 2) {
                    this.g = 2;
                    g02 g02VarE = g02.e();
                    String str = j;
                    g02VarE.b(str, "Stopping work for WorkSpec " + this.c, new Throwable[0]);
                    Context context = this.a;
                    String str2 = this.c;
                    Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
                    intent.setAction("ACTION_STOP_WORK");
                    intent.putExtra("KEY_WORKSPEC_ID", str2);
                    cw3 cw3Var = this.d;
                    int i = 3;
                    cw3Var.e(new rj(cw3Var, this.b, i, intent));
                    if (this.d.d.d(this.c)) {
                        g02.e().b(str, "WorkSpec " + this.c + " needs to be rescheduled", new Throwable[0]);
                        Context context2 = this.a;
                        String str3 = this.c;
                        Intent intent2 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent2.setAction("ACTION_SCHEDULE_WORK");
                        intent2.putExtra("KEY_WORKSPEC_ID", str3);
                        cw3 cw3Var2 = this.d;
                        cw3Var2.e(new rj(cw3Var2, this.b, i, intent2));
                    } else {
                        g02.e().b(str, "Processor does not have WorkSpec " + this.c + ". No need to reschedule ", new Throwable[0]);
                    }
                } else {
                    g02.e().b(j, "Already stopped work for " + this.c, new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xf4
    public final void f(List list) {
        if (list.contains(this.c)) {
            synchronized (this.f) {
                try {
                    if (this.g == 0) {
                        this.g = 1;
                        g02.e().b(j, "onAllConstraintsMet for " + this.c, new Throwable[0]);
                        if (this.d.d.g(this.c, null)) {
                            this.d.c.a(this.c, this);
                        } else {
                            a();
                        }
                    } else {
                        g02.e().b(j, "Already started work for " + this.c, new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
