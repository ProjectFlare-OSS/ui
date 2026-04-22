package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import defpackage.g02;
import defpackage.ig4;
import defpackage.p14;
import defpackage.pr3;
import defpackage.qx2;
import defpackage.s82;
import defpackage.wx0;
import defpackage.xw;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements wx0 {
    public static final String c = g02.g("SystemJobService");
    public ig4 a;
    public final HashMap b = new HashMap();

    @Override // defpackage.wx0
    public final void b(String str, boolean z) {
        JobParameters jobParameters;
        g02.e().b(c, str + " executed on JobScheduler", new Throwable[0]);
        synchronized (this.b) {
            jobParameters = (JobParameters) this.b.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            ig4 ig4VarB = ig4.b(getApplicationContext());
            this.a = ig4VarB;
            ig4VarB.f.a(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                xw.p("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            } else {
                g02.e().h(c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ig4 ig4Var = this.a;
        if (ig4Var != null) {
            ig4Var.f.e(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        PersistableBundle extras;
        if (this.a == null) {
            g02.e().b(c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        try {
            extras = jobParameters.getExtras();
        } catch (NullPointerException unused) {
        }
        String string = (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) ? null : extras.getString("EXTRA_WORK_SPEC_ID");
        if (TextUtils.isEmpty(string)) {
            g02.e().c(c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.b) {
            try {
                if (this.b.containsKey(string)) {
                    g02.e().b(c, "Job is already being executed by SystemJobService: " + string, new Throwable[0]);
                    return false;
                }
                g02.e().b(c, "onStartJob for " + string, new Throwable[0]);
                this.b.put(string, jobParameters);
                p14 p14Var = new p14(4);
                if (jobParameters.getTriggeredContentUris() != null) {
                    Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    jobParameters.getNetwork();
                }
                this.a.f(string, p14Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        PersistableBundle extras;
        if (this.a == null) {
            g02.e().b(c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        try {
            extras = jobParameters.getExtras();
        } catch (NullPointerException unused) {
        }
        String string = (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) ? null : extras.getString("EXTRA_WORK_SPEC_ID");
        if (TextUtils.isEmpty(string)) {
            g02.e().c(c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        g02.e().b(c, s82.p("onStopJob for ", string), new Throwable[0]);
        synchronized (this.b) {
            this.b.remove(string);
        }
        ig4 ig4Var = this.a;
        ig4Var.d.o(new pr3(ig4Var, string, false));
        qx2 qx2Var = this.a.f;
        synchronized (qx2Var.k) {
            zContains = qx2Var.i.contains(string);
        }
        return !zContains;
    }
}
