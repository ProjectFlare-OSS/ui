package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ig4 extends hg4 {
    public static ig4 j;
    public static ig4 k;
    public static final Object l;
    public final Context a;
    public final li3 b;
    public final WorkDatabase c;
    public final x24 d;
    public final List e;
    public final qx2 f;
    public final vm2 g;
    public boolean h;
    public BroadcastReceiver.PendingResult i;

    static {
        g02.g("WorkManagerImpl");
        j = null;
        k = null;
        l = new Object();
    }

    public ig4(Context context, li3 li3Var, x24 x24Var) {
        p83 p83VarO;
        boolean z = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Context applicationContext = context.getApplicationContext();
        pg3 pg3Var = (pg3) x24Var.b;
        if (z) {
            applicationContext.getClass();
            p83VarO = new p83(applicationContext, WorkDatabase.class, null);
            p83VarO.i = true;
        } else {
            String str = dg4.a;
            p83VarO = n95.o(applicationContext, WorkDatabase.class, "androidx.work.workdb");
            p83VarO.h = new fv0(applicationContext, 1);
        }
        pg3Var.getClass();
        p83VarO.f = pg3Var;
        p83VarO.d.add(new ag4());
        p83VarO.a(yi1.c);
        p83VarO.a(new cg4(applicationContext, 2, 3));
        p83VarO.a(yi1.d);
        p83VarO.a(yi1.e);
        int i = 5;
        p83VarO.a(new cg4(applicationContext, 5, 6));
        p83VarO.a(yi1.f);
        p83VarO.a(yi1.g);
        p83VarO.a(yi1.h);
        p83VarO.a(new cg4(applicationContext));
        p83VarO.a(new cg4(applicationContext, 10, 11));
        p83VarO.a(yi1.i);
        p83VarO.p = false;
        p83VarO.q = true;
        WorkDatabase workDatabase = (WorkDatabase) p83VarO.b();
        Context applicationContext2 = context.getApplicationContext();
        g02 g02Var = new g02(li3Var.a);
        synchronized (g02.class) {
            g02.b = g02Var;
        }
        String str2 = kd3.a;
        mw3 mw3Var = new mw3(applicationContext2, this);
        am2.a(applicationContext2, SystemJobService.class, true);
        g02.e().b(kd3.a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        List listAsList = Arrays.asList(mw3Var, new wc1(applicationContext2, li3Var, x24Var, this));
        qx2 qx2Var = new qx2(context, li3Var, x24Var, workDatabase, listAsList);
        Context applicationContext3 = context.getApplicationContext();
        this.a = applicationContext3;
        this.b = li3Var;
        this.d = x24Var;
        this.c = workDatabase;
        this.e = listAsList;
        this.f = qx2Var;
        this.g = new vm2(i, workDatabase);
        this.h = false;
        if (applicationContext3.isDeviceProtectedStorage()) {
            xw.p("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        this.d.o(new g61(applicationContext3, this));
    }

    public static ig4 b(Context context) {
        ig4 ig4Var;
        Object obj = l;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    ig4Var = j;
                    if (ig4Var == null) {
                        ig4Var = k;
                    }
                }
                return ig4Var;
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
        if (ig4Var != null) {
            return ig4Var;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public static void c(Context context, li3 li3Var) {
        synchronized (l) {
            try {
                ig4 ig4Var = j;
                if (ig4Var != null && k != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (ig4Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (k == null) {
                        k = new ig4(applicationContext, li3Var, new x24((ExecutorService) li3Var.e));
                    }
                    j = k;
                }
            } finally {
            }
        }
    }

    public final void d() {
        synchronized (l) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        ArrayList arrayListD;
        String str = mw3.e;
        Context context = this.a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListD = mw3.d(context, jobScheduler)) != null && !arrayListD.isEmpty()) {
            int size = arrayListD.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListD.get(i);
                i++;
                mw3.b(jobScheduler, ((JobInfo) obj).getId());
            }
        }
        WorkDatabase workDatabase = this.c;
        l35 l35VarW = workDatabase.w();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) l35VarW.a;
        workDatabase_Impl.b();
        jw3 jw3Var = (jw3) l35VarW.i;
        l81 l81VarA = jw3Var.a();
        workDatabase_Impl.c();
        try {
            l81VarA.b();
            workDatabase_Impl.q();
            workDatabase_Impl.h();
            jw3Var.c(l81VarA);
            kd3.a(this.b, workDatabase, this.e);
        } catch (Throwable th) {
            workDatabase_Impl.h();
            jw3Var.c(l81VarA);
            throw th;
        }
    }

    public final void f(String str, p14 p14Var) {
        rc0 rc0Var = new rc0(6);
        rc0Var.b = this;
        rc0Var.c = str;
        rc0Var.d = p14Var;
        this.d.o(rc0Var);
    }
}
