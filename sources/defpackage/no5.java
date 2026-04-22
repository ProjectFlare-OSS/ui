package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class no5 extends vd5 {
    public JobScheduler d;

    @Override // defpackage.vd5
    public final boolean s() {
        return true;
    }

    public final void t(long j) {
        ji5 ji5Var = (ji5) this.b;
        q();
        p();
        JobScheduler jobScheduler = this.d;
        if (jobScheduler != null && jobScheduler.getPendingJob("measurement-client".concat(String.valueOf(ji5Var.a.getPackageName())).hashCode()) != null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.o.b("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        int iU = u();
        if (iU != 2) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.o.c(pk4.B(iU), "[sgtm] Not eligible for Scion upload");
            return;
        }
        if5 if5Var3 = ji5Var.f;
        ji5.l(if5Var3);
        if5Var3.o.c(Long.valueOf(j), "[sgtm] Scheduling Scion upload, millis");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        JobInfo jobInfoBuild = new JobInfo.Builder("measurement-client".concat(String.valueOf(ji5Var.a.getPackageName())).hashCode(), new ComponentName(ji5Var.a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build();
        JobScheduler jobScheduler2 = this.d;
        n95.j(jobScheduler2);
        int iSchedule = jobScheduler2.schedule(jobInfoBuild);
        if5 if5Var4 = ji5Var.f;
        ji5.l(if5Var4);
        if5Var4.o.c(iSchedule == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
    }

    public final int u() {
        ji5 ji5Var = (ji5) this.b;
        q();
        p();
        if (this.d == null) {
            return 7;
        }
        Boolean boolB = ji5Var.d.B("google_analytics_sgtm_upload_enabled");
        if (!(boolB == null ? false : boolB.booleanValue())) {
            return 8;
        }
        if (ji5Var.q().k < 119000) {
            return 6;
        }
        if (iu5.I(ji5Var.a)) {
            return !ji5Var.o().w() ? 5 : 2;
        }
        return 3;
    }
}
