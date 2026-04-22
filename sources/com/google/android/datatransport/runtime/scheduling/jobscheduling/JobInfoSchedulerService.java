package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.cp;
import defpackage.fx2;
import defpackage.l35;
import defpackage.ma;
import defpackage.r64;
import defpackage.s15;
import defpackage.w24;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        w24.b(getApplicationContext());
        s15 s15VarA = cp.a();
        s15VarA.y(string);
        s15VarA.d = fx2.b(i);
        if (string2 != null) {
            s15VarA.c = Base64.decode(string2, 0);
        }
        l35 l35Var = w24.a().d;
        ((Executor) l35Var.e).execute(new r64(l35Var, s15VarA.i(), i2, new ma(20, this, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
