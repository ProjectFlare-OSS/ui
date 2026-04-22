package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ls5 extends ys5 {
    public final AlarmManager e;
    public tr5 f;
    public Integer g;

    public ls5(ut5 ut5Var) {
        super(ut5Var);
        this.e = (AlarmManager) ((ji5) this.b).a.getSystemService("alarm");
    }

    @Override // defpackage.ys5
    public final void s() {
        AlarmManager alarmManager = this.e;
        if (alarmManager != null) {
            Context context = ((ji5) this.b).a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), g75.a));
        }
        v();
    }

    public final void t() {
        q();
        ji5 ji5Var = (ji5) this.b;
        if5 if5Var = ji5Var.f;
        ji5.l(if5Var);
        if5Var.o.b("Unscheduling upload");
        AlarmManager alarmManager = this.e;
        if (alarmManager != null) {
            Context context = ji5Var.a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), g75.a));
        }
        u().c();
        v();
    }

    public final w45 u() {
        if (this.f == null) {
            this.f = new tr5(this, this.c.l, 1);
        }
        return this.f;
    }

    public final void v() {
        JobScheduler jobScheduler = (JobScheduler) ((ji5) this.b).a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(w());
        }
    }

    public final int w() {
        if (this.g == null) {
            this.g = Integer.valueOf("measurement".concat(String.valueOf(((ji5) this.b).a.getPackageName())).hashCode());
        }
        return this.g.intValue();
    }
}
