package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.util.Log;
import defpackage.fr5;
import defpackage.gc5;
import defpackage.if5;
import defpackage.la5;
import defpackage.n95;
import defpackage.p14;
import defpackage.rc0;
import defpackage.t91;
import defpackage.ut5;
import defpackage.x95;
import defpackage.yp5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements fr5 {
    public la5 a;

    @Override // defpackage.fr5
    public final boolean a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.fr5
    public final void b(Intent intent) {
    }

    @Override // defpackage.fr5
    public final void c(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final la5 d() {
        if (this.a == null) {
            this.a = new la5(this);
        }
        return this.a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.v("FA", ((Service) d().a).getClass().getSimpleName().concat(" is starting up."));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.v("FA", ((Service) d().a).getClass().getSimpleName().concat(" is shutting down."));
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        la5 la5VarD = d();
        Service service = (Service) la5VarD.a;
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            n95.j(string);
            ut5 ut5VarC = ut5.C(service);
            if5 if5VarA = ut5VarC.a();
            p14 p14Var = ut5VarC.l.c;
            if5VarA.o.c(string, "Local AppMeasurementJobService called. action");
            ut5VarC.b().y(new yp5(la5VarD, ut5VarC, new rc0(la5VarD, if5VarA, jobParameters, 24)));
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        n95.j(string);
        gc5 gc5VarE = gc5.e(service, null);
        t91 t91Var = new t91(29, la5VarD, jobParameters);
        gc5VarE.getClass();
        gc5VarE.c(new x95(gc5VarE, t91Var));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }
}
