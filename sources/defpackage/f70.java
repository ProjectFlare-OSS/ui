package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f70 implements wx0 {
    public static final String d = g02.g("CommandHandler");
    public final Context a;
    public final HashMap b = new HashMap();
    public final Object c = new Object();

    public f70(Context context) {
        this.a = context;
    }

    public static Intent a(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // defpackage.wx0
    public final void b(String str, boolean z) {
        synchronized (this.c) {
            try {
                wx0 wx0Var = (wx0) this.b.remove(str);
                if (wx0Var != null) {
                    wx0Var.b(str, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Intent intent, int i, cw3 cw3Var) {
        String action = intent.getAction();
        int i2 = 3;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            g02.e().b(d, String.format("Handling constraints changed %s", intent), new Throwable[0]);
            Context context = this.a;
            fd0 fd0Var = new fd0(context, i, cw3Var);
            yf4 yf4Var = fd0Var.b;
            ArrayList arrayListH = cw3Var.e.c.w().h();
            String str = qc0.a;
            int size = arrayListH.size();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListH.get(i3);
                i3++;
                cd0 cd0Var = ((og4) obj).j;
                z |= cd0Var.d;
                z2 |= cd0Var.b;
                z3 |= cd0Var.e;
                z4 |= cd0Var.a != 1;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            yf4Var.b(arrayListH);
            ArrayList arrayList = new ArrayList(arrayListH.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            int size2 = arrayListH.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayListH.get(i4);
                i4++;
                og4 og4Var = (og4) obj2;
                String str3 = og4Var.a;
                if (jCurrentTimeMillis >= og4Var.a() && (!og4Var.b() || yf4Var.a(str3))) {
                    arrayList.add(og4Var);
                }
            }
            int size3 = arrayList.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList.get(i5);
                i5++;
                String str4 = ((og4) obj3).a;
                Intent intentA = a(context, str4);
                g02.e().b(fd0.c, s82.q("Creating a delay_met command for workSpec with id (", str4, ")"), new Throwable[0]);
                cw3Var.e(new rj(cw3Var, fd0Var.a, i2, intentA));
            }
            yf4Var.c();
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            g02.e().b(d, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
            cw3Var.e.e();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            g02.e().c(d, s82.q("Invalid request for ", action, ", requires KEY_WORKSPEC_ID."), new Throwable[0]);
            return;
        }
        if (!"ACTION_SCHEDULE_WORK".equals(action)) {
            if ("ACTION_DELAY_MET".equals(action)) {
                Bundle extras2 = intent.getExtras();
                synchronized (this.c) {
                    try {
                        String string = extras2.getString("KEY_WORKSPEC_ID");
                        g02 g02VarE = g02.e();
                        String str5 = d;
                        g02VarE.b(str5, "Handing delay met for " + string, new Throwable[0]);
                        if (this.b.containsKey(string)) {
                            g02.e().b(str5, "WorkSpec " + string + " is already being handled for ACTION_DELAY_MET", new Throwable[0]);
                        } else {
                            en0 en0Var = new en0(this.a, i, string, cw3Var);
                            this.b.put(string, en0Var);
                            en0Var.c();
                        }
                    } finally {
                    }
                }
                return;
            }
            if (!"ACTION_STOP_WORK".equals(action)) {
                if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                    g02.e().h(d, String.format("Ignoring intent %s", intent), new Throwable[0]);
                    return;
                }
                Bundle extras3 = intent.getExtras();
                String string2 = extras3.getString("KEY_WORKSPEC_ID");
                boolean z5 = extras3.getBoolean("KEY_NEEDS_RESCHEDULE");
                g02.e().b(d, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
                b(string2, z5);
                return;
            }
            String string3 = intent.getExtras().getString("KEY_WORKSPEC_ID");
            g02.e().b(d, s82.p("Handing stopWork work for ", string3), new Throwable[0]);
            ig4 ig4Var = cw3Var.e;
            ig4Var.d.o(new pr3(ig4Var, string3, false));
            Context context2 = this.a;
            ig4 ig4Var2 = cw3Var.e;
            String str6 = sa.a;
            jo2 jo2VarT = ig4Var2.c.t();
            iw3 iw3VarT = jo2VarT.t(string3);
            if (iw3VarT != null) {
                sa.a(iw3VarT.b, context2, string3);
                g02.e().b(sa.a, s82.q("Removing SystemIdInfo for workSpecId (", string3, ")"), new Throwable[0]);
                jo2VarT.B(string3);
            }
            cw3Var.b(string3, false);
            return;
        }
        Context context3 = this.a;
        String string4 = intent.getExtras().getString("KEY_WORKSPEC_ID");
        g02 g02VarE2 = g02.e();
        String str7 = d;
        g02VarE2.b(str7, s82.p("Handling schedule work for ", string4), new Throwable[0]);
        ig4 ig4Var3 = cw3Var.e;
        WorkDatabase workDatabase = ig4Var3.c;
        workDatabase.c();
        try {
            og4 og4VarL = workDatabase.w().l(string4);
            if (og4VarL == null) {
                g02.e().h(str7, "Skipping scheduling " + string4 + " because it's no longer in the DB", new Throwable[0]);
                return;
            }
            if (s82.h(og4VarL.b)) {
                g02.e().h(str7, "Skipping scheduling " + string4 + "because it is finished.", new Throwable[0]);
                return;
            }
            long jA = og4VarL.a();
            if (og4VarL.b()) {
                g02.e().b(str7, "Opportunistically setting an alarm for " + string4 + " at " + jA, new Throwable[0]);
                sa.b(context3, ig4Var3, string4, jA);
                Intent intent3 = new Intent(context3, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_CONSTRAINTS_CHANGED");
                cw3Var.e(new rj(cw3Var, i, i2, intent3));
            } else {
                g02.e().b(str7, "Setting up Alarms for " + string4 + " at " + jA, new Throwable[0]);
                sa.b(context3, ig4Var3, string4, jA);
            }
            workDatabase.q();
        } finally {
            workDatabase.h();
        }
    }
}
