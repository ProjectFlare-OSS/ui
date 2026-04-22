package defpackage;

import android.os.Build;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalIOSAlt;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalOneUi;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalWindowsPhone;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ra implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ ra(int i) {
        this.a = i;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                ec2 ec2Var = ed.J0;
                synchronized (ec2Var) {
                    try {
                        int i2 = Build.VERSION.SDK_INT;
                        Object[] objArr = ec2Var.a;
                        int i3 = ec2Var.b;
                        int i4 = 0;
                        if (i2 < 30) {
                            while (i4 < i3) {
                                ed edVar = (ed) objArr[i4];
                                boolean showLayoutBounds = edVar.getShowLayoutBounds();
                                Class cls = ed.G0;
                                edVar.setShowLayoutBounds(as4.v());
                                if (showLayoutBounds != edVar.getShowLayoutBounds()) {
                                    ed.o(edVar.getRoot());
                                }
                                i4++;
                            }
                        } else {
                            while (i4 < i3) {
                                ed.o(((ed) objArr[i4]).getRoot());
                                i4++;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 2:
                CrashlyticsWorker.lambda$await$6();
                return;
            case 3:
                return;
            case 4:
                int i5 = PanelHorizontalIOSAlt.e0;
                eo2 eo2Var = eo2.O;
                if (eo2Var != null) {
                    eo2Var.q();
                    return;
                }
                return;
            case 5:
                int i6 = PanelHorizontalOneUi.f0;
                eo2 eo2Var2 = eo2.O;
                if (eo2Var2 != null) {
                    eo2Var2.q();
                    return;
                }
                return;
            case 6:
                int i7 = PanelHorizontalWindowsPhone.m0;
                eo2 eo2Var3 = eo2.O;
                if (eo2Var3 != null) {
                    eo2Var3.q();
                    return;
                }
                return;
            case 7:
                eo2 eo2Var4 = eo2.O;
                if (eo2Var4 != null) {
                    eo2Var4.q();
                    return;
                }
                return;
            case 8:
                eo2 eo2Var5 = eo2.O;
                if (eo2Var5 != null) {
                    eo2Var5.q();
                    return;
                }
                return;
            default:
                int i8 = TransparentActivity.A;
                eo2 eo2Var6 = eo2.O;
                if (eo2Var6 != null) {
                    eo2Var6.g().j();
                    return;
                }
                return;
        }
    }
}
