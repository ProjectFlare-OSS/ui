package defpackage;

import com.google.firebase.crashlytics.internal.common.SessionReportingCoordinator;
import com.google.firebase.crashlytics.internal.metadata.EventMetadata;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.tombayley.bottomnav.BottomNav;
import com.tombayley.bottomnav.BottomNavTab;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bv implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bv(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        boolean z = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                BottomNav bottomNav = (BottomNav) obj3;
                dv dvVar = (dv) obj;
                int i2 = BottomNav.k;
                bottomNav.a((BottomNavTab) obj2);
                cv cvVar = bottomNav.j;
                if (cvVar != null) {
                    cvVar.a(dvVar, z);
                }
                break;
            default:
                ((SessionReportingCoordinator) obj3).lambda$persistEvent$0((CrashlyticsReport.Session.Event) obj2, (EventMetadata) obj, z);
                break;
        }
    }
}
