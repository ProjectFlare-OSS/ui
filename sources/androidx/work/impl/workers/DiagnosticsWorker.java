package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import defpackage.ak0;
import defpackage.cd0;
import defpackage.g02;
import defpackage.ig4;
import defpackage.iw3;
import defpackage.jo2;
import defpackage.l35;
import defpackage.n95;
import defpackage.og4;
import defpackage.pk4;
import defpackage.ps3;
import defpackage.py1;
import defpackage.qy1;
import defpackage.vl5;
import defpackage.w22;
import defpackage.x83;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {
    public static final String g = g02.g("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static String h(ps3 ps3Var, ps3 ps3Var2, jo2 jo2Var, ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            og4 og4Var = (og4) obj;
            iw3 iw3VarT = jo2Var.t(og4Var.a);
            Integer numValueOf = iw3VarT != null ? Integer.valueOf(iw3VarT.b) : null;
            String str2 = og4Var.a;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) ps3Var.b;
            x83 x83VarB = x83.b(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str2 == null) {
                x83VarB.G(1);
            } else {
                x83VarB.g(1, str2);
            }
            workDatabase_Impl.b();
            Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
            try {
                ArrayList arrayList2 = new ArrayList(cursorT.getCount());
                while (cursorT.moveToNext()) {
                    arrayList2.add(cursorT.getString(0));
                }
                cursorT.close();
                x83VarB.c();
                ArrayList arrayListL = ps3Var2.l(og4Var.a);
                String strJoin = TextUtils.join(",", arrayList2);
                String strJoin2 = TextUtils.join(",", arrayListL);
                String str3 = og4Var.a;
                String str4 = og4Var.c;
                switch (og4Var.b) {
                    case 1:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                StringBuilder sbT = pk4.t("\n", str3, "\t ", str4, "\t ");
                sbT.append(numValueOf);
                sbT.append("\t ");
                sbT.append(str);
                sbT.append("\t ");
                sbT.append(strJoin);
                sbT.append("\t ");
                sbT.append(strJoin2);
                sbT.append("\t");
                sb.append(sbT.toString());
            } catch (Throwable th) {
                cursorT.close();
                x83VarB.c();
                throw th;
            }
        }
        return sb.toString();
    }

    @Override // androidx.work.Worker
    public final qy1 g() throws Throwable {
        x83 x83Var;
        jo2 jo2Var;
        ps3 ps3Var;
        ps3 ps3Var2;
        int i;
        WorkDatabase workDatabase = ig4.b(this.a).c;
        l35 l35VarW = workDatabase.w();
        ps3 ps3VarU = workDatabase.u();
        ps3 ps3VarX = workDatabase.x();
        jo2 jo2VarT = workDatabase.t();
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        l35VarW.getClass();
        x83 x83VarB = x83.b(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC");
        x83VarB.a(1, jCurrentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) l35VarW.a;
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            int iS = n95.s(cursorT, "required_network_type");
            int iS2 = n95.s(cursorT, "requires_charging");
            int iS3 = n95.s(cursorT, "requires_device_idle");
            int iS4 = n95.s(cursorT, "requires_battery_not_low");
            int iS5 = n95.s(cursorT, "requires_storage_not_low");
            int iS6 = n95.s(cursorT, "trigger_content_update_delay");
            int iS7 = n95.s(cursorT, "trigger_max_content_delay");
            int iS8 = n95.s(cursorT, "content_uri_triggers");
            int iS9 = n95.s(cursorT, "id");
            int iS10 = n95.s(cursorT, "state");
            int iS11 = n95.s(cursorT, "worker_class_name");
            x83Var = x83VarB;
            try {
                int iS12 = n95.s(cursorT, "input_merger_class_name");
                int iS13 = n95.s(cursorT, "input");
                int iS14 = n95.s(cursorT, "output");
                int iS15 = n95.s(cursorT, "initial_delay");
                int iS16 = n95.s(cursorT, "interval_duration");
                int iS17 = n95.s(cursorT, "flex_duration");
                int iS18 = n95.s(cursorT, "run_attempt_count");
                int iS19 = n95.s(cursorT, "backoff_policy");
                int iS20 = n95.s(cursorT, "backoff_delay_duration");
                int iS21 = n95.s(cursorT, "period_start_time");
                int iS22 = n95.s(cursorT, "minimum_retention_duration");
                int iS23 = n95.s(cursorT, "schedule_requested_at");
                int iS24 = n95.s(cursorT, "run_in_foreground");
                int iS25 = n95.s(cursorT, "out_of_quota_policy");
                int i2 = iS14;
                ArrayList arrayList = new ArrayList(cursorT.getCount());
                while (cursorT.moveToNext()) {
                    String string = cursorT.getString(iS9);
                    int i3 = iS9;
                    String string2 = cursorT.getString(iS11);
                    int i4 = iS11;
                    cd0 cd0Var = new cd0();
                    int i5 = iS;
                    cd0Var.a = vl5.v(cursorT.getInt(iS));
                    cd0Var.b = cursorT.getInt(iS2) != 0;
                    cd0Var.c = cursorT.getInt(iS3) != 0;
                    cd0Var.d = cursorT.getInt(iS4) != 0;
                    cd0Var.e = cursorT.getInt(iS5) != 0;
                    int i6 = iS2;
                    int i7 = iS3;
                    cd0Var.f = cursorT.getLong(iS6);
                    cd0Var.g = cursorT.getLong(iS7);
                    cd0Var.h = vl5.j(cursorT.getBlob(iS8));
                    og4 og4Var = new og4(string, string2);
                    og4Var.b = vl5.x(cursorT.getInt(iS10));
                    og4Var.d = cursorT.getString(iS12);
                    og4Var.e = ak0.a(cursorT.getBlob(iS13));
                    int i8 = i2;
                    og4Var.f = ak0.a(cursorT.getBlob(i8));
                    int i9 = iS10;
                    int i10 = iS15;
                    og4Var.g = cursorT.getLong(i10);
                    int i11 = iS16;
                    int i12 = iS12;
                    og4Var.h = cursorT.getLong(i11);
                    int i13 = iS4;
                    int i14 = iS17;
                    og4Var.i = cursorT.getLong(i14);
                    int i15 = iS18;
                    og4Var.k = cursorT.getInt(i15);
                    int i16 = iS19;
                    int i17 = iS13;
                    og4Var.l = vl5.u(cursorT.getInt(i16));
                    int i18 = iS20;
                    og4Var.m = cursorT.getLong(i18);
                    int i19 = iS21;
                    og4Var.n = cursorT.getLong(i19);
                    int i20 = iS22;
                    og4Var.o = cursorT.getLong(i20);
                    int i21 = iS23;
                    og4Var.p = cursorT.getLong(i21);
                    int i22 = iS24;
                    og4Var.q = cursorT.getInt(i22) != 0;
                    int i23 = iS25;
                    og4Var.r = vl5.w(cursorT.getInt(i23));
                    og4Var.j = cd0Var;
                    arrayList.add(og4Var);
                    iS18 = i15;
                    iS12 = i12;
                    iS16 = i11;
                    iS21 = i19;
                    iS4 = i13;
                    i2 = i8;
                    iS24 = i22;
                    iS2 = i6;
                    iS15 = i10;
                    iS13 = i17;
                    iS17 = i14;
                    iS19 = i16;
                    iS22 = i20;
                    iS20 = i18;
                    iS11 = i4;
                    iS = i5;
                    iS25 = i23;
                    iS23 = i21;
                    iS10 = i9;
                    iS9 = i3;
                    iS3 = i7;
                }
                cursorT.close();
                x83Var.c();
                ArrayList arrayListG = l35VarW.g();
                ArrayList arrayListE = l35VarW.e();
                boolean zIsEmpty = arrayList.isEmpty();
                String str = g;
                if (zIsEmpty) {
                    jo2Var = jo2VarT;
                    ps3Var = ps3VarU;
                    ps3Var2 = ps3VarX;
                    i = 0;
                } else {
                    i = 0;
                    g02.e().f(str, "Recently completed work:\n\n", new Throwable[0]);
                    jo2Var = jo2VarT;
                    ps3Var = ps3VarU;
                    ps3Var2 = ps3VarX;
                    g02.e().f(str, h(ps3Var, ps3Var2, jo2Var, arrayList), new Throwable[0]);
                }
                if (!arrayListG.isEmpty()) {
                    g02.e().f(str, "Running work:\n\n", new Throwable[i]);
                    g02.e().f(str, h(ps3Var, ps3Var2, jo2Var, arrayListG), new Throwable[i]);
                }
                if (!arrayListE.isEmpty()) {
                    g02.e().f(str, "Enqueued work:\n\n", new Throwable[i]);
                    g02.e().f(str, h(ps3Var, ps3Var2, jo2Var, arrayListE), new Throwable[i]);
                }
                return new py1(ak0.c);
            } catch (Throwable th) {
                th = th;
                cursorT.close();
                x83Var.c();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            x83Var = x83VarB;
        }
    }
}
