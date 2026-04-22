package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sa {
    public static final String a = g02.g("Alarms");

    public static void a(int i, Context context, String str) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, f70.a(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        g02.e().b(a, "Cancelling existing alarm with (workSpecId, systemId) (" + str + ", " + i + ")", new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void b(Context context, ig4 ig4Var, String str, long j) {
        int iIntValue;
        WorkDatabase workDatabase = ig4Var.c;
        jo2 jo2VarT = workDatabase.t();
        iw3 iw3VarT = jo2VarT.t(str);
        if (iw3VarT != null) {
            a(iw3VarT.b, context, str);
            int i = iw3VarT.b;
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            PendingIntent service = PendingIntent.getService(context, i, f70.a(context, str), 201326592);
            if (alarmManager != null) {
                alarmManager.setExact(0, j, service);
                return;
            }
            return;
        }
        synchronized (yi1.class) {
            workDatabase.c();
            try {
                Long lN = workDatabase.s().n("next_alarm_manager_id");
                iIntValue = lN != null ? lN.intValue() : 0;
                workDatabase.s().q(new av2("next_alarm_manager_id", iIntValue == Integer.MAX_VALUE ? 0 : iIntValue + 1));
                workDatabase.q();
                workDatabase.h();
            } catch (Throwable th) {
                workDatabase.h();
                throw th;
            }
        }
        jo2VarT.u(new iw3(str, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, f70.a(context, str), 201326592);
        if (alarmManager2 != null) {
            alarmManager2.setExact(0, j, service2);
        }
    }
}
