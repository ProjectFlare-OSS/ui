package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oi5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ aw5 b;
    public final /* synthetic */ dk5 c;

    public /* synthetic */ oi5(dk5 dk5Var, aw5 aw5Var, int i) {
        this.a = i;
        this.b = aw5Var;
        this.c = dk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = this.a;
        aw5 aw5Var = this.b;
        dk5 dk5Var = this.c;
        switch (i) {
            case 0:
                dk5Var.a.B();
                dk5Var.a.X(aw5Var);
                break;
            case 1:
                dk5Var.a.B();
                ut5 ut5Var = dk5Var.a;
                if (ut5Var.y != null) {
                    ArrayList arrayList = new ArrayList();
                    ut5Var.z = arrayList;
                    arrayList.addAll(ut5Var.y);
                }
                s45 s45Var = ut5Var.c;
                ut5.T(s45Var);
                ji5 ji5Var = (ji5) s45Var.b;
                String str = aw5Var.f;
                n95.j(str);
                n95.g(str);
                s45Var.p();
                s45Var.q();
                try {
                    SQLiteDatabase sQLiteDatabaseE0 = s45Var.e0();
                    String[] strArr = {str};
                    int iDelete = sQLiteDatabaseE0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseE0.delete("events", "app_id=?", strArr) + sQLiteDatabaseE0.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseE0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseE0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseE0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseE0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseE0.delete("queue", "app_id=?", strArr) + sQLiteDatabaseE0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseE0.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseE0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseE0.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseE0.delete("upload_queue", "app_id=?", strArr);
                    if (ji5Var.d.z(null, nd5.h1)) {
                        iDelete += sQLiteDatabaseE0.delete("no_data_mode_events", "app_id=?", strArr);
                    }
                    if (iDelete > 0) {
                        if5 if5Var = ji5Var.f;
                        ji5.l(if5Var);
                        if5Var.o.d(str, Integer.valueOf(iDelete), "Reset analytics data. app, records");
                    }
                } catch (SQLiteException e) {
                    if5 if5Var2 = ji5Var.f;
                    ji5.l(if5Var2);
                    if5Var2.g.d(if5.x(str), e, "Error resetting analytics data. appId, error");
                }
                if (aw5Var.m) {
                    ut5Var.X(aw5Var);
                }
                break;
            default:
                ut5 ut5Var2 = dk5Var.a;
                ut5Var2.B();
                ut5Var2.m0(aw5Var);
                break;
        }
    }
}
