package defpackage;

import android.animation.LayoutTransition;
import android.app.Activity;
import android.app.job.JobParameters;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Process;
import android.os.StrictMode;
import android.os.Trace;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.room.AppDatabase;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ma implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ma(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xm0 xm0Var;
        ee0 ee0Var = null;
        switch (this.a) {
            case 0:
                ((na) this.b).t((lj1) this.c);
                return;
            case 1:
                xb xbVar = (xb) this.b;
                AppCompatImageView appCompatImageView = (AppCompatImageView) this.c;
                bc1 bc1Var = xbVar.a;
                if (bc1Var != null) {
                    bc1Var.b(appCompatImageView.getWidth() / 2.0f);
                    return;
                }
                return;
            case 2:
                d55.n((de) this.b, (LongSparseArray) this.c);
                return;
            case 3:
                try {
                    ((q84) this.b).onRequestFinished((gf) this.c);
                    return;
                } catch (Exception e) {
                    Log.e("HttpEngineWrapper", "Exception thrown from observation task", e);
                    return;
                }
            case 4:
                di diVar = (di) this.b;
                try {
                    ((Runnable) this.c).run();
                    return;
                } finally {
                    diVar.a();
                }
            case 5:
                n80 n80Var = (n80) this.b;
                n80Var.a.a(new f80((ii2) this.c, n80Var));
                return;
            case 6:
                fl2 fl2Var = (fl2) this.b;
                az2 az2Var = (az2) this.c;
                if (fl2Var.b != fl2.d) {
                    xw.p("provide() can be called only once.");
                    return;
                }
                synchronized (fl2Var) {
                    xm0Var = fl2Var.a;
                    fl2Var.a = null;
                    fl2Var.b = az2Var;
                    break;
                }
                xm0Var.e(az2Var);
                return;
            case 7:
                mu1 mu1Var = (mu1) this.b;
                az2 az2Var2 = (az2) this.c;
                synchronized (mu1Var) {
                    try {
                        if (mu1Var.b == null) {
                            mu1Var.a.add(az2Var2);
                        } else {
                            mu1Var.b.add(az2Var2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 8:
                ((CrashlyticsCore) this.b).lambda$setCustomKeys$6((Map) this.c);
                return;
            case 9:
                ((CrashlyticsCore) this.b).lambda$logFatalException$8((Throwable) this.c);
                return;
            case 10:
                ((CrashlyticsCore) this.b).lambda$setUserId$4((String) this.c);
                return;
            case 11:
                zi0 zi0Var = (zi0) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(zi0Var.c);
                StrictMode.ThreadPolicy threadPolicy = zi0Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 12:
                mj0 mj0Var = (mj0) this.b;
                r33 r33Var = (r33) this.c;
                mj0Var.g0 = false;
                if (r33Var.a) {
                    return;
                }
                r33Var.a = true;
                rd1 rd1Var = mj0Var.f0;
                if (rd1Var != null) {
                    rd1Var.a(false);
                    MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
                    if (myAccessibilityService != null) {
                        pd1 pd1Var = rd1Var.k;
                        pd1Var.getClass();
                        myAccessibilityService.t.remove(pd1Var);
                    }
                    View view = rd1Var.d;
                    if (view != null) {
                        view.removeOnLayoutChangeListener(rd1Var.j);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                Callable callable = (Callable) this.b;
                pn0 pn0Var = (pn0) ((b93) this.c).b;
                try {
                    pn0Var.k(callable.call());
                    return;
                } catch (Exception e2) {
                    pn0Var.l(e2);
                    return;
                }
            case 14:
                ((rz) this.b).C((td1) this.c);
                return;
            case 15:
                uf1 uf1Var = (uf1) this.b;
                List list = (List) this.c;
                AppDatabase appDatabase = uf1Var.f;
                if (appDatabase != null) {
                    appDatabase.r().b(list);
                    return;
                } else {
                    um1.w("db");
                    throw null;
                }
            case 16:
                li1 li1Var = (li1) this.b;
                sl2 sl2Var = (sl2) this.c;
                jg jgVarB = li1Var.b();
                ki1 ki1Var = (ki1) li1Var.b().e;
                if (ki1Var == null) {
                    um1.w("originalLockType");
                    throw null;
                }
                jgVarB.getClass();
                jgVarB.d = ki1Var;
                sl2Var.setIsLocked(true);
                return;
            case 17:
                String str = (String) this.b;
                no1 no1Var = (no1) this.c;
                ud3.b("JavaUploadDataSinkBase#executeOnExecutor " + str + " running callback");
                try {
                    no1Var.run();
                    Trace.endSection();
                    return;
                } catch (Throwable th2) {
                    try {
                        Trace.endSection();
                        break;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            case 18:
                xo1 xo1Var = (xo1) this.b;
                x64 x64Var = (x64) this.c;
                uo1 uo1Var = xo1Var.a;
                String str2 = xo1Var.p;
                uo1Var.getClass();
                uo1Var.b(new j(uo1Var, x64Var, str2, 10), "onRedirectReceived");
                return;
            case 19:
                xo1 xo1Var2 = (xo1) this.b;
                xo1Var2.d(new no1(xo1Var2, (h7) this.c, 2), "read");
                return;
            case 20:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.b;
                JobParameters jobParameters = (JobParameters) this.c;
                int i = JobInfoSchedulerService.a;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 21:
                MainActivity mainActivity = (MainActivity) this.b;
                Uri uri = (Uri) this.c;
                int i2 = MainActivity.S;
                mainActivity.D();
                ly2 ly2Var = new ly2((Activity) mainActivity);
                if (uri == null) {
                    q04.b(mainActivity, R.string.error_message, 0).show();
                } else {
                    try {
                        InputStream inputStreamOpenInputStream = mainActivity.getContentResolver().openInputStream(uri);
                        inputStreamOpenInputStream.getClass();
                        ly2Var.v(inputStreamOpenInputStream);
                    } catch (IOException unused) {
                        ly2Var.A();
                    }
                }
                mainActivity.z();
                return;
            case 22:
                MainActivity mainActivity2 = (MainActivity) this.b;
                oh0 oh0Var = (oh0) this.c;
                uf1 uf1Var2 = mainActivity2.C;
                if (uf1Var2 == null) {
                    um1.w("viewModel");
                    throw null;
                }
                String str3 = oh0Var.a;
                str3.getClass();
                cb1 cb1Var = cb1.a;
                nm0 nm0Var = pp0.a;
                mk5.T(cb1Var, v22.a, new i5(uf1Var2, str3, ee0Var, 15), 2);
                return;
            case 23:
                MaterialButton materialButton = (MaterialButton) this.b;
                Runnable runnable2 = (Runnable) this.c;
                int[] iArr = MaterialButton.N;
                runnable2.run();
                LinearLayout.LayoutParams layoutParams = materialButton.C;
                if (layoutParams != null) {
                    materialButton.setLayoutParams(layoutParams);
                    materialButton.C = null;
                    materialButton.z = -2.1474836E9f;
                }
                materialButton.requestLayout();
                return;
            case 24:
                ((hf3) this.b).g((wi2) this.c, y44.a);
                return;
            case 25:
                vo2 vo2Var = (vo2) this.b;
                Runnable runnable3 = (Runnable) this.c;
                vo2Var.m(false);
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 26:
                vo2 vo2Var2 = (vo2) this.b;
                LayoutTransition layoutTransition = (LayoutTransition) this.c;
                vo2Var2.requestLayout();
                vo2Var2.setLayoutTransition(layoutTransition);
                return;
            case 27:
                ((vo2) this.b).getPanelShortcuts().y0(22, ((eo2) this.c).f());
                return;
            case 28:
                vo2 vo2Var3 = (vo2) this.b;
                ArrowAnim arrowAnim = (ArrowAnim) this.c;
                int iOrdinal = vo2Var3.j.ordinal();
                if (iOrdinal == 0) {
                    if (vo2Var3.e) {
                        arrowAnim.b();
                        return;
                    } else {
                        arrowAnim.c();
                        return;
                    }
                }
                if (iOrdinal == 1) {
                    if (vo2Var3.e) {
                        arrowAnim.c();
                        return;
                    } else {
                        arrowAnim.b();
                        return;
                    }
                }
                if (iOrdinal == 2) {
                    if (vo2Var3.e) {
                        arrowAnim.d();
                        return;
                    } else {
                        arrowAnim.a();
                        return;
                    }
                }
                if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        return;
                    }
                    ki4.a();
                    return;
                } else if (vo2Var3.e) {
                    arrowAnim.a();
                    return;
                } else {
                    arrowAnim.d();
                    return;
                }
            default:
                ((ei4) this.b).w((Typeface) this.c);
                return;
        }
    }
}
