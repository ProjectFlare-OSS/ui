package defpackage;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import android.webkit.WebSettings;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l35 {
    public static l35 j;
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public l35(Application application) {
        this.a = this;
        ml1 ml1Var = new ml1(application);
        this.b = ml1Var;
        yx5 yx5VarA = yx5.a(new vm2(29, ml1Var));
        this.c = yx5VarA;
        yx5 yx5VarA2 = yx5.a(vk5.e);
        this.d = yx5VarA2;
        int i = 0;
        yx5 yx5VarA3 = yx5.a(new c65(i, new vm2(28, this)));
        this.e = yx5VarA3;
        dp5 dp5Var = new dp5(ml1Var, yx5VarA, 1);
        yx5 yx5VarA4 = yx5.a(new y95(15));
        this.f = yx5VarA4;
        h45 h45Var = new h45(ml1Var, yx5VarA, yx5.a(new dp5(ml1Var, yx5.a(new z35(ml1Var, 0)), i)));
        this.i = h45Var;
        yx5 yx5VarA5 = yx5.a(new x24(yx5VarA2, ml1Var, yx5.a(new z35(ml1Var, 1)), 11));
        this.g = yx5VarA5;
        this.h = yx5.a(new k24(yx5VarA, new xa0(ml1Var, yx5VarA2, yx5VarA, yx5VarA3, dp5Var, new k24(yx5VarA4, h45Var, yx5VarA, yx5VarA5, 6), yx5VarA4, yx5VarA5), yx5VarA3, yx5VarA5, 12));
    }

    public static l35 t(Context context) {
        l35 l35Var;
        synchronized (l35.class) {
            try {
                if (j == null) {
                    Application application = (Application) context.getApplicationContext();
                    application.getClass();
                    j = new l35(application);
                }
                l35Var = j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return l35Var;
    }

    public void a(String str, nu nuVar) {
        ((HashMap) this.g).put(str, nuVar);
        ((IntentFilter) this.c).addAction(str);
    }

    public void b(String str, hz1 hz1Var) {
        ((HashMap) this.g).put(str, hz1Var);
        ((IntentFilter) this.i).addAction(str);
    }

    public void c(qy qyVar) {
        synchronized (((ArrayList) this.e)) {
            ArrayList arrayList = (ArrayList) this.e;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                iu iuVar = (iu) obj;
                iuVar.getClass();
                iuVar.b(qyVar);
            }
        }
    }

    public void d(qy qyVar) {
        synchronized (((ArrayList) this.e)) {
            ArrayList arrayList = (ArrayList) this.e;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                iu iuVar = (iu) obj;
                iuVar.getClass();
                iuVar.a(qyVar);
            }
        }
    }

    public ArrayList e() throws Throwable {
        x83 x83Var;
        int iS;
        int iS2;
        int iS3;
        int iS4;
        int iS5;
        int iS6;
        int iS7;
        int iS8;
        int iS9;
        int iS10;
        int iS11;
        int iS12;
        int iS13;
        int iS14;
        x83 x83VarB = x83.b(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?");
        x83VarB.a(1, 200L);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            iS = n95.s(cursorT, "required_network_type");
            iS2 = n95.s(cursorT, "requires_charging");
            iS3 = n95.s(cursorT, "requires_device_idle");
            iS4 = n95.s(cursorT, "requires_battery_not_low");
            iS5 = n95.s(cursorT, "requires_storage_not_low");
            iS6 = n95.s(cursorT, "trigger_content_update_delay");
            iS7 = n95.s(cursorT, "trigger_max_content_delay");
            iS8 = n95.s(cursorT, "content_uri_triggers");
            iS9 = n95.s(cursorT, "id");
            iS10 = n95.s(cursorT, "state");
            iS11 = n95.s(cursorT, "worker_class_name");
            iS12 = n95.s(cursorT, "input_merger_class_name");
            iS13 = n95.s(cursorT, "input");
            iS14 = n95.s(cursorT, "output");
            x83Var = x83VarB;
        } catch (Throwable th) {
            th = th;
            x83Var = x83VarB;
        }
        try {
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
            int i = iS14;
            ArrayList arrayList = new ArrayList(cursorT.getCount());
            while (cursorT.moveToNext()) {
                String string = cursorT.getString(iS9);
                int i2 = iS9;
                String string2 = cursorT.getString(iS11);
                int i3 = iS11;
                cd0 cd0Var = new cd0();
                int i4 = iS;
                cd0Var.a = vl5.v(cursorT.getInt(iS));
                cd0Var.b = cursorT.getInt(iS2) != 0;
                cd0Var.c = cursorT.getInt(iS3) != 0;
                cd0Var.d = cursorT.getInt(iS4) != 0;
                cd0Var.e = cursorT.getInt(iS5) != 0;
                int i5 = iS2;
                cd0Var.f = cursorT.getLong(iS6);
                cd0Var.g = cursorT.getLong(iS7);
                cd0Var.h = vl5.j(cursorT.getBlob(iS8));
                og4 og4Var = new og4(string, string2);
                og4Var.b = vl5.x(cursorT.getInt(iS10));
                og4Var.d = cursorT.getString(iS12);
                og4Var.e = ak0.a(cursorT.getBlob(iS13));
                int i6 = i;
                og4Var.f = ak0.a(cursorT.getBlob(i6));
                int i7 = iS15;
                int i8 = iS3;
                int i9 = iS4;
                og4Var.g = cursorT.getLong(i7);
                int i10 = iS16;
                int i11 = iS5;
                og4Var.h = cursorT.getLong(i10);
                int i12 = iS17;
                og4Var.i = cursorT.getLong(i12);
                int i13 = iS18;
                og4Var.k = cursorT.getInt(i13);
                int i14 = iS19;
                i = i6;
                og4Var.l = vl5.u(cursorT.getInt(i14));
                iS18 = i13;
                iS19 = i14;
                int i15 = iS20;
                og4Var.m = cursorT.getLong(i15);
                int i16 = iS21;
                og4Var.n = cursorT.getLong(i16);
                int i17 = iS22;
                og4Var.o = cursorT.getLong(i17);
                iS22 = i17;
                int i18 = iS23;
                og4Var.p = cursorT.getLong(i18);
                int i19 = iS24;
                og4Var.q = cursorT.getInt(i19) != 0;
                int i20 = iS25;
                og4Var.r = vl5.w(cursorT.getInt(i20));
                og4Var.j = cd0Var;
                arrayList.add(og4Var);
                iS25 = i20;
                iS23 = i18;
                iS4 = i9;
                iS9 = i2;
                iS11 = i3;
                iS = i4;
                iS3 = i8;
                iS15 = i7;
                iS21 = i16;
                iS5 = i11;
                iS16 = i10;
                iS17 = i12;
                iS20 = i15;
                iS24 = i19;
                iS2 = i5;
            }
            cursorT.close();
            x83Var.c();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorT.close();
            x83Var.c();
            throw th;
        }
    }

    public ArrayList f(int i) throws Throwable {
        x83 x83Var;
        int iS;
        int iS2;
        int iS3;
        int iS4;
        int iS5;
        int iS6;
        int iS7;
        int iS8;
        int iS9;
        int iS10;
        int iS11;
        int iS12;
        int iS13;
        int iS14;
        x83 x83VarB = x83.b(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))");
        x83VarB.a(1, i);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            iS = n95.s(cursorT, "required_network_type");
            iS2 = n95.s(cursorT, "requires_charging");
            iS3 = n95.s(cursorT, "requires_device_idle");
            iS4 = n95.s(cursorT, "requires_battery_not_low");
            iS5 = n95.s(cursorT, "requires_storage_not_low");
            iS6 = n95.s(cursorT, "trigger_content_update_delay");
            iS7 = n95.s(cursorT, "trigger_max_content_delay");
            iS8 = n95.s(cursorT, "content_uri_triggers");
            iS9 = n95.s(cursorT, "id");
            iS10 = n95.s(cursorT, "state");
            iS11 = n95.s(cursorT, "worker_class_name");
            iS12 = n95.s(cursorT, "input_merger_class_name");
            iS13 = n95.s(cursorT, "input");
            iS14 = n95.s(cursorT, "output");
            x83Var = x83VarB;
        } catch (Throwable th) {
            th = th;
            x83Var = x83VarB;
        }
        try {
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
                cd0Var.f = cursorT.getLong(iS6);
                cd0Var.g = cursorT.getLong(iS7);
                cd0Var.h = vl5.j(cursorT.getBlob(iS8));
                og4 og4Var = new og4(string, string2);
                og4Var.b = vl5.x(cursorT.getInt(iS10));
                og4Var.d = cursorT.getString(iS12);
                og4Var.e = ak0.a(cursorT.getBlob(iS13));
                int i7 = i2;
                og4Var.f = ak0.a(cursorT.getBlob(i7));
                int i8 = iS15;
                int i9 = iS3;
                int i10 = iS4;
                og4Var.g = cursorT.getLong(i8);
                int i11 = iS16;
                int i12 = iS5;
                og4Var.h = cursorT.getLong(i11);
                int i13 = iS17;
                og4Var.i = cursorT.getLong(i13);
                int i14 = iS18;
                og4Var.k = cursorT.getInt(i14);
                int i15 = iS19;
                i2 = i7;
                og4Var.l = vl5.u(cursorT.getInt(i15));
                iS18 = i14;
                iS19 = i15;
                int i16 = iS20;
                og4Var.m = cursorT.getLong(i16);
                int i17 = iS21;
                og4Var.n = cursorT.getLong(i17);
                int i18 = iS22;
                og4Var.o = cursorT.getLong(i18);
                iS22 = i18;
                int i19 = iS23;
                og4Var.p = cursorT.getLong(i19);
                int i20 = iS24;
                og4Var.q = cursorT.getInt(i20) != 0;
                int i21 = iS25;
                og4Var.r = vl5.w(cursorT.getInt(i21));
                og4Var.j = cd0Var;
                arrayList.add(og4Var);
                iS25 = i21;
                iS23 = i19;
                iS4 = i10;
                iS9 = i3;
                iS11 = i4;
                iS = i5;
                iS3 = i9;
                iS15 = i8;
                iS21 = i17;
                iS5 = i12;
                iS16 = i11;
                iS17 = i13;
                iS20 = i16;
                iS24 = i20;
                iS2 = i6;
            }
            cursorT.close();
            x83Var.c();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorT.close();
            x83Var.c();
            throw th;
        }
    }

    public ArrayList g() throws Throwable {
        x83 x83Var;
        x83 x83VarB = x83.b(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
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
            int iS12 = n95.s(cursorT, "input_merger_class_name");
            int iS13 = n95.s(cursorT, "input");
            int iS14 = n95.s(cursorT, "output");
            x83Var = x83VarB;
            try {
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
                int i = iS14;
                ArrayList arrayList = new ArrayList(cursorT.getCount());
                while (cursorT.moveToNext()) {
                    String string = cursorT.getString(iS9);
                    int i2 = iS9;
                    String string2 = cursorT.getString(iS11);
                    int i3 = iS11;
                    cd0 cd0Var = new cd0();
                    int i4 = iS;
                    cd0Var.a = vl5.v(cursorT.getInt(iS));
                    cd0Var.b = cursorT.getInt(iS2) != 0;
                    cd0Var.c = cursorT.getInt(iS3) != 0;
                    cd0Var.d = cursorT.getInt(iS4) != 0;
                    cd0Var.e = cursorT.getInt(iS5) != 0;
                    int i5 = iS2;
                    cd0Var.f = cursorT.getLong(iS6);
                    cd0Var.g = cursorT.getLong(iS7);
                    cd0Var.h = vl5.j(cursorT.getBlob(iS8));
                    og4 og4Var = new og4(string, string2);
                    og4Var.b = vl5.x(cursorT.getInt(iS10));
                    og4Var.d = cursorT.getString(iS12);
                    og4Var.e = ak0.a(cursorT.getBlob(iS13));
                    int i6 = i;
                    og4Var.f = ak0.a(cursorT.getBlob(i6));
                    int i7 = iS15;
                    int i8 = iS3;
                    int i9 = iS4;
                    og4Var.g = cursorT.getLong(i7);
                    int i10 = iS16;
                    int i11 = iS5;
                    og4Var.h = cursorT.getLong(i10);
                    int i12 = iS17;
                    og4Var.i = cursorT.getLong(i12);
                    int i13 = iS18;
                    og4Var.k = cursorT.getInt(i13);
                    int i14 = iS19;
                    i = i6;
                    og4Var.l = vl5.u(cursorT.getInt(i14));
                    iS18 = i13;
                    iS19 = i14;
                    int i15 = iS20;
                    og4Var.m = cursorT.getLong(i15);
                    int i16 = iS21;
                    og4Var.n = cursorT.getLong(i16);
                    int i17 = iS22;
                    og4Var.o = cursorT.getLong(i17);
                    iS22 = i17;
                    int i18 = iS23;
                    og4Var.p = cursorT.getLong(i18);
                    int i19 = iS24;
                    og4Var.q = cursorT.getInt(i19) != 0;
                    int i20 = iS25;
                    og4Var.r = vl5.w(cursorT.getInt(i20));
                    og4Var.j = cd0Var;
                    arrayList.add(og4Var);
                    iS25 = i20;
                    iS23 = i18;
                    iS4 = i9;
                    iS9 = i2;
                    iS11 = i3;
                    iS = i4;
                    iS3 = i8;
                    iS15 = i7;
                    iS21 = i16;
                    iS5 = i11;
                    iS16 = i10;
                    iS17 = i12;
                    iS20 = i15;
                    iS24 = i19;
                    iS2 = i5;
                }
                cursorT.close();
                x83Var.c();
                return arrayList;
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

    public ArrayList h() {
        x83 x83Var;
        x83 x83VarB = x83.b(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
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
            int iS12 = n95.s(cursorT, "input_merger_class_name");
            int iS13 = n95.s(cursorT, "input");
            int iS14 = n95.s(cursorT, "output");
            x83Var = x83VarB;
            try {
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
                int i = iS14;
                ArrayList arrayList = new ArrayList(cursorT.getCount());
                while (cursorT.moveToNext()) {
                    String string = cursorT.getString(iS9);
                    int i2 = iS9;
                    String string2 = cursorT.getString(iS11);
                    int i3 = iS11;
                    cd0 cd0Var = new cd0();
                    int i4 = iS;
                    cd0Var.a = vl5.v(cursorT.getInt(iS));
                    cd0Var.b = cursorT.getInt(iS2) != 0;
                    cd0Var.c = cursorT.getInt(iS3) != 0;
                    cd0Var.d = cursorT.getInt(iS4) != 0;
                    cd0Var.e = cursorT.getInt(iS5) != 0;
                    int i5 = iS2;
                    cd0Var.f = cursorT.getLong(iS6);
                    cd0Var.g = cursorT.getLong(iS7);
                    cd0Var.h = vl5.j(cursorT.getBlob(iS8));
                    og4 og4Var = new og4(string, string2);
                    og4Var.b = vl5.x(cursorT.getInt(iS10));
                    og4Var.d = cursorT.getString(iS12);
                    og4Var.e = ak0.a(cursorT.getBlob(iS13));
                    int i6 = i;
                    og4Var.f = ak0.a(cursorT.getBlob(i6));
                    int i7 = iS15;
                    int i8 = iS3;
                    int i9 = iS4;
                    og4Var.g = cursorT.getLong(i7);
                    int i10 = iS16;
                    int i11 = iS5;
                    og4Var.h = cursorT.getLong(i10);
                    int i12 = iS17;
                    og4Var.i = cursorT.getLong(i12);
                    int i13 = iS18;
                    og4Var.k = cursorT.getInt(i13);
                    int i14 = iS19;
                    i = i6;
                    og4Var.l = vl5.u(cursorT.getInt(i14));
                    iS18 = i13;
                    iS19 = i14;
                    int i15 = iS20;
                    og4Var.m = cursorT.getLong(i15);
                    int i16 = iS21;
                    og4Var.n = cursorT.getLong(i16);
                    int i17 = iS22;
                    og4Var.o = cursorT.getLong(i17);
                    iS22 = i17;
                    int i18 = iS23;
                    og4Var.p = cursorT.getLong(i18);
                    int i19 = iS24;
                    og4Var.q = cursorT.getInt(i19) != 0;
                    int i20 = iS25;
                    og4Var.r = vl5.w(cursorT.getInt(i20));
                    og4Var.j = cd0Var;
                    arrayList.add(og4Var);
                    iS25 = i20;
                    iS23 = i18;
                    iS4 = i9;
                    iS9 = i2;
                    iS11 = i3;
                    iS = i4;
                    iS3 = i8;
                    iS15 = i7;
                    iS21 = i16;
                    iS5 = i11;
                    iS16 = i10;
                    iS17 = i12;
                    iS20 = i15;
                    iS24 = i19;
                    iS2 = i5;
                }
                cursorT.close();
                x83Var.c();
                return arrayList;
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

    public int i(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        x83 x83VarB = x83.b(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            x83VarB.G(1);
        } else {
            x83VarB.g(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            return cursorT.moveToFirst() ? vl5.x(cursorT.getInt(0)) : 0;
        } finally {
            cursorT.close();
            x83VarB.c();
        }
    }

    public ArrayList j() {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        x83 x83VarB = x83.b(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        x83VarB.G(1);
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            ArrayList arrayList = new ArrayList(cursorT.getCount());
            while (cursorT.moveToNext()) {
                arrayList.add(cursorT.getString(0));
            }
            return arrayList;
        } finally {
            cursorT.close();
            x83VarB.c();
        }
    }

    public ArrayList k() {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        x83 x83VarB = x83.b(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        x83VarB.g(1, "offline_ping_sender_work");
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            ArrayList arrayList = new ArrayList(cursorT.getCount());
            while (cursorT.moveToNext()) {
                arrayList.add(cursorT.getString(0));
            }
            return arrayList;
        } finally {
            cursorT.close();
            x83VarB.c();
        }
    }

    public og4 l(String str) {
        x83 x83Var;
        int iS;
        int iS2;
        int iS3;
        int iS4;
        int iS5;
        int iS6;
        int iS7;
        int iS8;
        int iS9;
        int iS10;
        int iS11;
        int iS12;
        int iS13;
        int iS14;
        og4 og4Var;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        x83 x83VarB = x83.b(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?");
        if (str == null) {
            x83VarB.G(1);
        } else {
            x83VarB.g(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            iS = n95.s(cursorT, "required_network_type");
            iS2 = n95.s(cursorT, "requires_charging");
            iS3 = n95.s(cursorT, "requires_device_idle");
            iS4 = n95.s(cursorT, "requires_battery_not_low");
            iS5 = n95.s(cursorT, "requires_storage_not_low");
            iS6 = n95.s(cursorT, "trigger_content_update_delay");
            iS7 = n95.s(cursorT, "trigger_max_content_delay");
            iS8 = n95.s(cursorT, "content_uri_triggers");
            iS9 = n95.s(cursorT, "id");
            iS10 = n95.s(cursorT, "state");
            iS11 = n95.s(cursorT, "worker_class_name");
            iS12 = n95.s(cursorT, "input_merger_class_name");
            iS13 = n95.s(cursorT, "input");
            iS14 = n95.s(cursorT, "output");
            x83Var = x83VarB;
        } catch (Throwable th) {
            th = th;
            x83Var = x83VarB;
        }
        try {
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
            if (cursorT.moveToFirst()) {
                String string = cursorT.getString(iS9);
                String string2 = cursorT.getString(iS11);
                cd0 cd0Var = new cd0();
                cd0Var.a = vl5.v(cursorT.getInt(iS));
                cd0Var.b = cursorT.getInt(iS2) != 0;
                cd0Var.c = cursorT.getInt(iS3) != 0;
                cd0Var.d = cursorT.getInt(iS4) != 0;
                cd0Var.e = cursorT.getInt(iS5) != 0;
                cd0Var.f = cursorT.getLong(iS6);
                cd0Var.g = cursorT.getLong(iS7);
                cd0Var.h = vl5.j(cursorT.getBlob(iS8));
                og4Var = new og4(string, string2);
                og4Var.b = vl5.x(cursorT.getInt(iS10));
                og4Var.d = cursorT.getString(iS12);
                og4Var.e = ak0.a(cursorT.getBlob(iS13));
                og4Var.f = ak0.a(cursorT.getBlob(iS14));
                og4Var.g = cursorT.getLong(iS15);
                og4Var.h = cursorT.getLong(iS16);
                og4Var.i = cursorT.getLong(iS17);
                og4Var.k = cursorT.getInt(iS18);
                og4Var.l = vl5.u(cursorT.getInt(iS19));
                og4Var.m = cursorT.getLong(iS20);
                og4Var.n = cursorT.getLong(iS21);
                og4Var.o = cursorT.getLong(iS22);
                og4Var.p = cursorT.getLong(iS23);
                og4Var.q = cursorT.getInt(iS24) != 0;
                og4Var.r = vl5.w(cursorT.getInt(iS25));
                og4Var.j = cd0Var;
            } else {
                og4Var = null;
            }
            cursorT.close();
            x83Var.c();
            return og4Var;
        } catch (Throwable th2) {
            th = th2;
            cursorT.close();
            x83Var.c();
            throw th;
        }
    }

    public void m(cp cpVar, int i) {
        byte[] bArr;
        long j2;
        xn xnVar;
        String str;
        xn xnVar2;
        int i2;
        n00 n00VarF;
        String str2;
        Integer numValueOf;
        l35 l35Var;
        final l35 l35Var2 = this;
        final cp cpVar2 = cpVar;
        byte[] bArr2 = cpVar2.b;
        qb3 qb3Var = (qb3) l35Var2.f;
        s24 s24VarA = ((k92) l35Var2.b).a(cpVar2.a);
        long jMax = 0;
        while (true) {
            final int i3 = 0;
            if (!((Boolean) qb3Var.n(new zv3(l35Var2) { // from class: p64
                public final /* synthetic */ l35 b;

                {
                    this.b = l35Var2;
                }

                @Override // defpackage.zv3
                public final Object c() {
                    Boolean bool;
                    int i4 = i3;
                    cp cpVar3 = cpVar2;
                    l35 l35Var3 = this.b;
                    switch (i4) {
                        case 0:
                            qb3 qb3Var2 = (qb3) l35Var3.c;
                            SQLiteDatabase sQLiteDatabaseB = qb3Var2.b();
                            sQLiteDatabaseB.beginTransaction();
                            try {
                                Long lC = qb3.c(sQLiteDatabaseB, cpVar3);
                                if (lC == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = qb3Var2.b().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lC.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseB.setTransactionSuccessful();
                                return bool;
                            } finally {
                                sQLiteDatabaseB.endTransaction();
                            }
                        default:
                            qb3 qb3Var3 = (qb3) l35Var3.c;
                            qb3Var3.getClass();
                            return (Iterable) qb3Var3.d(new h7(18, qb3Var3, cpVar3));
                    }
                }
            })).booleanValue()) {
                qb3Var.n(new ua0(jMax, l35Var2, cpVar2));
                return;
            }
            final int i4 = 1;
            Iterable iterable = (Iterable) qb3Var.n(new zv3(l35Var2) { // from class: p64
                public final /* synthetic */ l35 b;

                {
                    this.b = l35Var2;
                }

                @Override // defpackage.zv3
                public final Object c() {
                    Boolean bool;
                    int i42 = i4;
                    cp cpVar3 = cpVar2;
                    l35 l35Var3 = this.b;
                    switch (i42) {
                        case 0:
                            qb3 qb3Var2 = (qb3) l35Var3.c;
                            SQLiteDatabase sQLiteDatabaseB = qb3Var2.b();
                            sQLiteDatabaseB.beginTransaction();
                            try {
                                Long lC = qb3.c(sQLiteDatabaseB, cpVar3);
                                if (lC == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = qb3Var2.b().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lC.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseB.setTransactionSuccessful();
                                return bool;
                            } finally {
                                sQLiteDatabaseB.endTransaction();
                            }
                        default:
                            qb3 qb3Var3 = (qb3) l35Var3.c;
                            qb3Var3.getClass();
                            return (Iterable) qb3Var3.d(new h7(18, qb3Var3, cpVar3));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (s24VarA == null) {
                wx4.w("Uploader", "Unknown backend for %s, deleting event batch for it...", cpVar2);
                xnVar2 = new xn(3, -1L);
                bArr = bArr2;
                j2 = jMax;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((so) it.next()).c);
                }
                if (bArr2 != null) {
                    qb3 qb3Var2 = (qb3) l35Var2.i;
                    Objects.requireNonNull(qb3Var2);
                    f40 f40Var = (f40) qb3Var.n(new s64(qb3Var2, i3));
                    eo eoVar = new eo(i3);
                    eoVar.i = new HashMap();
                    eoVar.g = Long.valueOf(((j40) l35Var2.g).b());
                    eoVar.h = Long.valueOf(((j40) l35Var2.h).b());
                    eoVar.b = "GDT_CLIENT_METRICS";
                    kw0 kw0Var = new kw0("proto");
                    f40Var.getClass();
                    jo2 jo2Var = jy2.a;
                    jo2Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        jo2Var.n(f40Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    eoVar.f = new hw0(kw0Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((o00) s24VarA).a(eoVar.c()));
                }
                o00 o00Var = (o00) s24VarA;
                HashMap map = new HashMap();
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    fo foVar = (fo) obj;
                    String str3 = foVar.a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(foVar);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(foVar);
                        map.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    fo foVar2 = (fo) ((List) entry.getValue()).get(0);
                    iz2 iz2Var = iz2.a;
                    long jB = o00Var.f.b();
                    long jB2 = o00Var.e.b();
                    zn znVar = new zn(new wn(Integer.valueOf(foVar2.b("sdk-version")), foVar2.a("model"), foVar2.a("hardware"), foVar2.a("device"), foVar2.a("product"), foVar2.a("os-uild"), foVar2.a("manufacturer"), foVar2.a("fingerprint"), foVar2.a("locale"), foVar2.a("country"), foVar2.a("mcc_mnc"), foVar2.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (fo foVar3 : (List) entry.getValue()) {
                        byte[] bArr3 = bArr2;
                        hw0 hw0Var = foVar3.c;
                        byte[] bArr4 = foVar3.j;
                        kw0 kw0Var2 = hw0Var.a;
                        byte[] bArr5 = hw0Var.b;
                        long j3 = jMax;
                        if (kw0Var2.equals(new kw0("proto"))) {
                            l35Var = new l35();
                            l35Var.e = bArr5;
                        } else if (kw0Var2.equals(new kw0("json"))) {
                            String str4 = new String(bArr5, Charset.forName("UTF-8"));
                            l35 l35Var3 = new l35();
                            l35Var3.f = str4;
                            l35Var = l35Var3;
                        } else {
                            String strE = wx4.E("CctTransportBackend");
                            if (Log.isLoggable(strE, 5)) {
                                Log.w(strE, "Received event of unsupported encoding " + kw0Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            jMax = j3;
                        }
                        l35Var.a = Long.valueOf(foVar3.d);
                        l35Var.d = Long.valueOf(foVar3.e);
                        String str5 = (String) foVar3.f.get("tz-offset");
                        l35Var.g = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        l35Var.h = new ro((ve2) ve2.a.get(foVar3.b("net-type")), (ue2) ue2.a.get(foVar3.b("mobile-subtype")));
                        Integer num = foVar3.b;
                        if (num != null) {
                            l35Var.b = num;
                        }
                        Integer num2 = foVar3.g;
                        if (num2 != null) {
                            jo joVar = new jo(new io(num2));
                            y70 y70Var = y70.a;
                            l35Var.c = new ao(joVar);
                        }
                        byte[] bArr6 = foVar3.i;
                        if (bArr6 != null || bArr4 != null) {
                            if (bArr6 == null) {
                                bArr6 = null;
                            }
                            l35Var.i = new ho(bArr6, bArr4 != null ? bArr4 : null);
                        }
                        String strConcat = ((Long) l35Var.a) == null ? " eventTimeMs" : "";
                        if (((Long) l35Var.d) == null) {
                            strConcat = strConcat.concat(" eventUptimeMs");
                        }
                        if (((Long) l35Var.g) == null) {
                            strConcat = strConcat.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat.isEmpty()) {
                            xw.p("Missing required properties:".concat(strConcat));
                            return;
                        } else {
                            arrayList4.add(new oo(((Long) l35Var.a).longValue(), (Integer) l35Var.b, (ao) l35Var.c, ((Long) l35Var.d).longValue(), (byte[]) l35Var.e, (String) l35Var.f, ((Long) l35Var.g).longValue(), (ro) l35Var.h, (ho) l35Var.i));
                            bArr2 = bArr3;
                            jMax = j3;
                        }
                    }
                    arrayList3.add(new po(jB, jB2, znVar, numValueOf, str2, arrayList4));
                    bArr2 = bArr2;
                }
                bArr = bArr2;
                j2 = jMax;
                yn ynVar = new yn(arrayList3);
                URL urlB = o00Var.d;
                if (bArr != null) {
                    try {
                        ny nyVarA = ny.a(bArr);
                        str = nyVarA.b;
                        if (str == null) {
                            str = null;
                        }
                        String str6 = nyVarA.a;
                        if (str6 != null) {
                            urlB = o00.b(str6);
                        }
                    } catch (IllegalArgumentException unused3) {
                        xnVar = new xn(3, -1L);
                    }
                } else {
                    str = null;
                }
                int i6 = 3;
                try {
                    int i7 = 15;
                    s15 s15Var = new s15(urlB, ynVar, str, i7);
                    g7 g7Var = new g7(i6, o00Var);
                    int i8 = 5;
                    do {
                        n00VarF = g7Var.f(s15Var);
                        URL url = (URL) n00VarF.c;
                        if (url != null) {
                            wx4.w("CctTransportBackend", "Following redirect to: %s", url);
                            s15Var = new s15(url, (yn) s15Var.c, (String) s15Var.d, i7);
                        } else {
                            s15Var = null;
                        }
                        if (s15Var == null) {
                            break;
                        } else {
                            i8--;
                        }
                    } while (i8 >= 1);
                    int i9 = n00VarF.a;
                    if (i9 == 200) {
                        xnVar2 = new xn(1, n00VarF.b);
                    } else {
                        if (i9 >= 500 || i9 == 404) {
                            xnVar = new xn(2, -1L);
                        } else if (i9 == 400) {
                            try {
                                xnVar = new xn(4, -1L);
                            } catch (IOException e) {
                                e = e;
                                wx4.x("CctTransportBackend", "Could not make request to the backend", e);
                                i2 = 2;
                                xnVar2 = new xn(2, -1L);
                            }
                        } else {
                            xnVar = new xn(3, -1L);
                        }
                        xnVar2 = xnVar;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            }
            i2 = 2;
            int i10 = xnVar2.a;
            if (i10 == i2) {
                qb3Var.n(new vf0(this, iterable, cpVar, j2));
                ((bk1) this.d).y(cpVar, i + 1, true);
                return;
            }
            l35Var2 = this;
            cpVar2 = cpVar;
            jMax = j2;
            qb3Var.n(new h7(20, l35Var2, iterable));
            if (i10 == 1) {
                jMax = Math.max(jMax, xnVar2.b);
                if (bArr != null) {
                    qb3Var.n(new qs3(6, l35Var2));
                }
            } else if (i10 == 4) {
                HashMap map2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str7 = ((so) it2.next()).c.a;
                    if (map2.containsKey(str7)) {
                        map2.put(str7, Integer.valueOf(((Integer) map2.get(str7)).intValue() + 1));
                    } else {
                        map2.put(str7, 1);
                    }
                }
                qb3Var.n(new h7(21, l35Var2, map2));
            }
            bArr2 = bArr;
        }
    }

    public void n(long j2, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        jw3 jw3Var = (jw3) this.h;
        l81 l81VarA = jw3Var.a();
        l81VarA.a(1, j2);
        if (str == null) {
            l81VarA.G(2);
        } else {
            l81VarA.g(2, str);
        }
        workDatabase_Impl.c();
        try {
            l81VarA.b();
            workDatabase_Impl.q();
        } finally {
            workDatabase_Impl.h();
            jw3Var.c(l81VarA);
        }
    }

    public void o() {
        o14 o14Var = (o14) this.b;
        Set<BluetoothDevice> bondedDevices = ((dz1) this.a).a.getBondedDevices();
        if (bondedDevices == null) {
            return;
        }
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            if (o14Var.t(bluetoothDevice) == null) {
                o14Var.b(bluetoothDevice);
            }
        }
    }

    public void p(ni niVar, IntentFilter intentFilter) {
        Log.d("BluetoothEventManager", "registerIntentReceiver mReceiverHandler : null filter : " + intentFilter);
        int i = Build.VERSION.SDK_INT;
        Context context = (Context) this.f;
        if (i >= 33) {
            context.registerReceiver(niVar, intentFilter, null, null, 2);
        } else {
            context.registerReceiver(niVar, intentFilter, null, null);
        }
    }

    public void q(String str, ak0 ak0Var) throws Throwable {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        jw3 jw3Var = (jw3) this.d;
        l81 l81VarA = jw3Var.a();
        byte[] bArrB = ak0.b(ak0Var);
        if (bArrB == null) {
            l81VarA.G(1);
        } else {
            l81VarA.v(1, bArrB);
        }
        if (str == null) {
            l81VarA.G(2);
        } else {
            l81VarA.g(2, str);
        }
        workDatabase_Impl.c();
        try {
            l81VarA.b();
            workDatabase_Impl.q();
        } finally {
            workDatabase_Impl.h();
            jw3Var.c(l81VarA);
        }
    }

    public void r(long j2, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        jw3 jw3Var = (jw3) this.e;
        l81 l81VarA = jw3Var.a();
        l81VarA.a(1, j2);
        if (str == null) {
            l81VarA.G(2);
        } else {
            l81VarA.g(2, str);
        }
        workDatabase_Impl.c();
        try {
            l81VarA.b();
            workDatabase_Impl.q();
        } finally {
            workDatabase_Impl.h();
            jw3Var.c(l81VarA);
        }
    }

    public void s(int i, String... strArr) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        StringBuilder sb = new StringBuilder("UPDATE workspec SET state=? WHERE id IN (");
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append("?");
            if (i2 < length - 1) {
                sb.append(",");
            }
        }
        sb.append(")");
        String string = sb.toString();
        workDatabase_Impl.a();
        workDatabase_Impl.b();
        l81 l81VarD = workDatabase_Impl.j().y().d(string);
        l81VarD.a(1, vl5.G(i));
        int i3 = 2;
        for (String str : strArr) {
            if (str == null) {
                l81VarD.G(i3);
            } else {
                l81VarD.g(i3, str);
            }
            i3++;
        }
        workDatabase_Impl.c();
        try {
            l81VarD.b();
            workDatabase_Impl.q();
        } finally {
            workDatabase_Impl.h();
        }
    }

    public f33 u(l35 l35Var) throws td5 {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://fundingchoicesmessages.google.com/a/consent").openConnection();
            httpURLConnection.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent((Application) this.a));
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            try {
                JsonWriter jsonWriter = new JsonWriter(outputStreamWriter);
                try {
                    jsonWriter.beginObject();
                    String str = (String) l35Var.a;
                    if (str != null) {
                        jsonWriter.name("admob_app_id");
                        jsonWriter.value(str);
                    }
                    ve veVar = (ve) l35Var.b;
                    if (veVar != null) {
                        jsonWriter.name("device_info");
                        jsonWriter.beginObject();
                        int i = veVar.b;
                        if (i != 1) {
                            jsonWriter.name("os_type");
                            int i2 = i - 1;
                            if (i2 == 0) {
                                jsonWriter.value("UNKNOWN");
                            } else if (i2 == 1) {
                                jsonWriter.value("ANDROID");
                            }
                        }
                        String str2 = (String) veVar.c;
                        if (str2 != null) {
                            jsonWriter.name("model");
                            jsonWriter.value(str2);
                        }
                        Integer num = (Integer) veVar.d;
                        if (num != null) {
                            jsonWriter.name("android_api_level");
                            jsonWriter.value(num);
                        }
                        jsonWriter.endObject();
                    }
                    String str3 = (String) l35Var.c;
                    if (str3 != null) {
                        jsonWriter.name("language_code");
                        jsonWriter.value(str3);
                    }
                    Boolean bool = (Boolean) l35Var.d;
                    if (bool != null) {
                        jsonWriter.name("tag_for_under_age_of_consent");
                        jsonWriter.value(bool.booleanValue());
                    }
                    Map map = (Map) l35Var.e;
                    if (!map.isEmpty()) {
                        jsonWriter.name("stored_infos_map");
                        jsonWriter.beginObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value((String) entry.getValue());
                        }
                        jsonWriter.endObject();
                    }
                    k24 k24Var = (k24) l35Var.f;
                    if (k24Var != null) {
                        jsonWriter.name("screen_info");
                        jsonWriter.beginObject();
                        Integer num2 = (Integer) k24Var.b;
                        if (num2 != null) {
                            jsonWriter.name("width");
                            jsonWriter.value(num2);
                        }
                        Integer num3 = (Integer) k24Var.c;
                        if (num3 != null) {
                            jsonWriter.name("height");
                            jsonWriter.value(num3);
                        }
                        Double d = (Double) k24Var.d;
                        if (d != null) {
                            jsonWriter.name("density");
                            jsonWriter.value(d);
                        }
                        List<l75> list = (List) k24Var.e;
                        if (!list.isEmpty()) {
                            jsonWriter.name("screen_insets");
                            jsonWriter.beginArray();
                            for (l75 l75Var : list) {
                                jsonWriter.beginObject();
                                Integer num4 = l75Var.a;
                                if (num4 != null) {
                                    jsonWriter.name("top");
                                    jsonWriter.value(num4);
                                }
                                Integer num5 = l75Var.b;
                                if (num5 != null) {
                                    jsonWriter.name("left");
                                    jsonWriter.value(num5);
                                }
                                Integer num6 = l75Var.c;
                                if (num6 != null) {
                                    jsonWriter.name("right");
                                    jsonWriter.value(num6);
                                }
                                Integer num7 = l75Var.d;
                                if (num7 != null) {
                                    jsonWriter.name("bottom");
                                    jsonWriter.value(num7);
                                }
                                jsonWriter.endObject();
                            }
                            jsonWriter.endArray();
                        }
                        jsonWriter.endObject();
                    }
                    x24 x24Var = (x24) l35Var.g;
                    if (x24Var != null) {
                        jsonWriter.name("app_info");
                        jsonWriter.beginObject();
                        String str4 = (String) x24Var.b;
                        if (str4 != null) {
                            jsonWriter.name("package_name");
                            jsonWriter.value(str4);
                        }
                        String str5 = (String) x24Var.c;
                        if (str5 != null) {
                            jsonWriter.name("publisher_display_name");
                            jsonWriter.value(str5);
                        }
                        String str6 = (String) x24Var.d;
                        if (str6 != null) {
                            jsonWriter.name("version");
                            jsonWriter.value(str6);
                        }
                        jsonWriter.endObject();
                    }
                    if (((k14) l35Var.h) != null) {
                        jsonWriter.name("sdk_info");
                        jsonWriter.beginObject();
                        jsonWriter.name("version");
                        jsonWriter.value("4.0.0");
                        jsonWriter.endObject();
                    }
                    List list2 = (List) l35Var.i;
                    if (!list2.isEmpty()) {
                        jsonWriter.name("debug_params");
                        jsonWriter.beginArray();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            switch (((f75) it.next()).ordinal()) {
                                case 0:
                                    jsonWriter.value("DEBUG_PARAM_UNKNOWN");
                                    break;
                                case 1:
                                    jsonWriter.value("ALWAYS_SHOW");
                                    break;
                                case 2:
                                    jsonWriter.value("GEO_OVERRIDE_EEA");
                                    break;
                                case 3:
                                    jsonWriter.value("GEO_OVERRIDE_REGULATED_US_STATE");
                                    break;
                                case 4:
                                    jsonWriter.value("GEO_OVERRIDE_OTHER");
                                    break;
                                case 5:
                                    jsonWriter.value("GEO_OVERRIDE_NON_EEA");
                                    break;
                                case 6:
                                    jsonWriter.value("PREVIEWING_DEBUG_MESSAGES");
                                    break;
                                case 7:
                                    jsonWriter.value("GEO_OVERRIDE_USFL");
                                    break;
                            }
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.endObject();
                    jsonWriter.close();
                    outputStreamWriter.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        throw new IOException("Http error code - " + responseCode + ".\n" + new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next());
                    }
                    String headerField = httpURLConnection.getHeaderField("x-ump-using-header");
                    if (headerField != null) {
                        f33 f33VarO = f33.o(new JsonReader(new StringReader(headerField)));
                        f33VarO.d = new Scanner(httpURLConnection.getInputStream()).useDelimiter("\\A").next();
                        return f33VarO;
                    }
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                    try {
                        bufferedReader.readLine();
                        JsonReader jsonReader = new JsonReader(bufferedReader);
                        try {
                            f33 f33VarO2 = f33.o(jsonReader);
                            jsonReader.close();
                            bufferedReader.close();
                            return f33VarO2;
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    outputStreamWriter.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (SocketTimeoutException e) {
            throw new td5(4, "The server timed out.", e);
        } catch (IOException e2) {
            throw new td5(2, "Error making request.", e2);
        }
    }

    public /* synthetic */ l35(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
        this.g = obj7;
        this.h = obj8;
        this.i = obj9;
    }

    public l35(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        int i = 5;
        this.b = new bo0(workDatabase_Impl, i);
        this.c = new jw3(workDatabase_Impl, 3);
        this.d = new jw3(workDatabase_Impl, 4);
        this.e = new jw3(workDatabase_Impl, i);
        this.f = new jw3(workDatabase_Impl, 6);
        this.g = new jw3(workDatabase_Impl, 7);
        this.h = new jw3(workDatabase_Impl, 8);
        this.i = new jw3(workDatabase_Impl, 9);
        new jw3(workDatabase_Impl, 10);
    }
}
