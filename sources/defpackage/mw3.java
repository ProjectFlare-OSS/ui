package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mw3 implements id3 {
    public static final String e = g02.g("SystemJobScheduler");
    public final Context a;
    public final JobScheduler b;
    public final ig4 c;
    public final lw3 d;

    public mw3(Context context, ig4 ig4Var) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        lw3 lw3Var = new lw3(context);
        this.a = context;
        this.c = ig4Var;
        this.b = jobScheduler;
        this.d = lw3Var;
    }

    public static void b(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            g02.e().c(e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static ArrayList d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            g02.e().c(e, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    @Override // defpackage.id3
    public final boolean a() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    @Override // defpackage.id3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r12) {
        /*
            r11 = this;
            android.content.Context r0 = r11.a
            android.app.job.JobScheduler r1 = r11.b
            java.util.ArrayList r0 = d(r0, r1)
            r2 = 0
            r3 = 0
            if (r0 != 0) goto Ld
            goto L49
        Ld:
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 2
            r4.<init>(r5)
            int r5 = r0.size()
            r6 = r3
        L18:
            if (r6 >= r5) goto L48
            java.lang.Object r7 = r0.get(r6)
            int r6 = r6 + 1
            android.app.job.JobInfo r7 = (android.app.job.JobInfo) r7
            java.lang.String r8 = "EXTRA_WORK_SPEC_ID"
            android.os.PersistableBundle r9 = r7.getExtras()
            if (r9 == 0) goto L35
            boolean r10 = r9.containsKey(r8)     // Catch: java.lang.NullPointerException -> L35
            if (r10 == 0) goto L35
            java.lang.String r8 = r9.getString(r8)     // Catch: java.lang.NullPointerException -> L35
            goto L36
        L35:
            r8 = r2
        L36:
            boolean r8 = r12.equals(r8)
            if (r8 == 0) goto L18
            int r7 = r7.getId()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r4.add(r7)
            goto L18
        L48:
            r2 = r4
        L49:
            if (r2 == 0) goto L72
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L72
            int r0 = r2.size()
        L55:
            if (r3 >= r0) goto L67
            java.lang.Object r4 = r2.get(r3)
            int r3 = r3 + 1
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            b(r1, r4)
            goto L55
        L67:
            ig4 r11 = r11.c
            androidx.work.impl.WorkDatabase r11 = r11.c
            jo2 r11 = r11.t()
            r11.B(r12)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mw3.c(java.lang.String):void");
    }

    @Override // defpackage.id3
    public final void e(og4... og4VarArr) {
        int i;
        int i2;
        WorkDatabase workDatabase = this.c.c;
        int length = og4VarArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            og4 og4Var = og4VarArr[i4];
            workDatabase.c();
            try {
                og4 og4VarL = workDatabase.w().l(og4Var.a);
                if (og4VarL == null) {
                    g02.e().h(e, "Skipping scheduling " + og4Var.a + " because it's no longer in the DB", new Throwable[i3]);
                    workDatabase.q();
                } else if (og4VarL.b != 1) {
                    g02.e().h(e, "Skipping scheduling " + og4Var.a + " because it is no longer enqueued", new Throwable[i3]);
                    workDatabase.q();
                } else {
                    iw3 iw3VarT = workDatabase.t().t(og4Var.a);
                    if (iw3VarT != null) {
                        i2 = iw3VarT.b;
                        i = i4;
                    } else {
                        this.c.b.getClass();
                        int i5 = this.c.b.b;
                        synchronized (yi1.class) {
                            workDatabase.c();
                            try {
                                Long lN = workDatabase.s().n("next_job_scheduler_id");
                                int iIntValue = lN != null ? lN.intValue() : i3;
                                i = i4;
                                workDatabase.s().q(new av2("next_job_scheduler_id", iIntValue == Integer.MAX_VALUE ? i3 : iIntValue + 1));
                                workDatabase.q();
                                workDatabase.h();
                                if (iIntValue < 0 || iIntValue > i5) {
                                    workDatabase.s().q(new av2("next_job_scheduler_id", 1L));
                                    i2 = 0;
                                } else {
                                    i2 = iIntValue;
                                }
                            } finally {
                            }
                        }
                    }
                    if (iw3VarT == null) {
                        this.c.c.t().u(new iw3(og4Var.a, i2));
                    }
                    f(og4Var, i2);
                    workDatabase.q();
                    i4 = i + 1;
                    i3 = 0;
                }
                workDatabase.h();
                i = i4;
                i4 = i + 1;
                i3 = 0;
            } finally {
                workDatabase.h();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(og4 og4Var, int i) {
        int i2;
        JobScheduler jobScheduler = this.b;
        lw3 lw3Var = this.d;
        lw3Var.getClass();
        cd0 cd0Var = og4Var.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", og4Var.a);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", og4Var.c());
        JobInfo.Builder extras = new JobInfo.Builder(i, lw3Var.a).setRequiresCharging(cd0Var.b).setRequiresDeviceIdle(cd0Var.c).setExtras(persistableBundle);
        int i3 = cd0Var.a;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30 || i3 != 6) {
            int iQ = nm4.q(i3);
            if (iQ == 0) {
                i2 = 0;
            } else if (iQ == 1) {
                i2 = 1;
            } else if (iQ != 2) {
                i2 = 3;
                if (iQ != 3) {
                    i2 = 4;
                    if (iQ != 4 || i4 < 26) {
                        g02.e().b(lw3.b, "API version too low. Cannot convert network type value ".concat(s82.z(i3)), new Throwable[0]);
                        i2 = 1;
                    }
                }
            } else {
                i2 = 2;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!cd0Var.c) {
            extras.setBackoffCriteria(og4Var.m, og4Var.l == 2 ? 0 : 1);
        }
        long jMax = Math.max(og4Var.a() - System.currentTimeMillis(), 0L);
        if (i4 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!og4Var.q) {
            extras.setImportantWhileForeground(true);
        }
        if (cd0Var.h.a.size() > 0) {
            for (zd0 zd0Var : cd0Var.h.a) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(zd0Var.a, zd0Var.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(cd0Var.f);
            extras.setTriggerContentMaxDelay(cd0Var.g);
        }
        extras.setPersisted(false);
        if (Build.VERSION.SDK_INT >= 26) {
            extras.setRequiresBatteryNotLow(cd0Var.d);
            extras.setRequiresStorageNotLow(cd0Var.e);
        }
        Object[] objArr = og4Var.k > 0;
        if (qx.b() && og4Var.q && objArr == false) {
            extras.setExpedited(true);
        }
        JobInfo jobInfoBuild = extras.build();
        g02 g02VarE = g02.e();
        String str = og4Var.a;
        String str2 = e;
        g02VarE.b(str2, "Scheduling work ID " + str + " Job ID " + i, new Throwable[0]);
        try {
            if (jobScheduler.schedule(jobInfoBuild) == 0) {
                g02.e().h(str2, "Unable to schedule work ID " + og4Var.a, new Throwable[0]);
                if (og4Var.q && og4Var.r == 1) {
                    og4Var.q = false;
                    g02.e().b(str2, "Scheduling a non-expedited job (work ID " + og4Var.a + ")", new Throwable[0]);
                    f(og4Var, i);
                }
            }
        } catch (IllegalStateException e2) {
            ArrayList arrayListD = d(this.a, jobScheduler);
            int size = arrayListD != null ? arrayListD.size() : 0;
            Locale locale = Locale.getDefault();
            Integer numValueOf = Integer.valueOf(size);
            ig4 ig4Var = this.c;
            String str3 = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", numValueOf, Integer.valueOf(ig4Var.c.w().h().size()), Integer.valueOf(ig4Var.b.c));
            g02.e().c(str2, str3, new Throwable[0]);
            throw new IllegalStateException(str3, e2);
        } catch (Throwable th) {
            g02.e().c(str2, "Unable to schedule " + og4Var, th);
        }
    }
}
