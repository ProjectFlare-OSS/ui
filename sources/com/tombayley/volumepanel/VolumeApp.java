package com.tombayley.volumepanel;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import bin.mt.signature.pokie;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.room.AppDatabase;
import defpackage.af1;
import defpackage.am0;
import defpackage.b0;
import defpackage.cb1;
import defpackage.ee0;
import defpackage.ei4;
import defpackage.gw0;
import defpackage.i5;
import defpackage.ki4;
import defpackage.l50;
import defpackage.lv2;
import defpackage.mk5;
import defpackage.n95;
import defpackage.nl1;
import defpackage.nm0;
import defpackage.nx2;
import defpackage.ol;
import defpackage.pp0;
import defpackage.ps3;
import defpackage.q70;
import defpackage.s82;
import defpackage.st;
import defpackage.ue1;
import defpackage.ut3;
import defpackage.v22;
import defpackage.wx4;
import defpackage.xt3;
import defpackage.z51;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class VolumeApp extends pokie {
    public static volatile q70 b;
    public ps3 a;

    @Override // android.app.Application
    public final void onCreate() {
        AppDatabase appDatabase;
        int i;
        super.onCreate();
        ee0 ee0Var = null;
        ei4.q(this, null);
        nm0 nm0Var = pp0.a;
        mk5.T(wx4.e(am0.c), null, new b0(this, ee0Var, 6), 3);
        if (Build.VERSION.SDK_INT >= 28) {
            Unsafe unsafe = af1.a;
            HashSet hashSet = ue1.a;
            hashSet.addAll(Arrays.asList(""));
            String[] strArr = new String[hashSet.size()];
            hashSet.toArray(strArr);
            af1.b(strArr);
        }
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        int i2 = sharedPreferences.getInt("app_prev_version_code", 157);
        if (i2 < 70) {
            SharedPreferences sharedPreferencesM = s82.m(applicationContext, 0);
            String string = applicationContext.getString(R.string.key_panel_timeout);
            string.getClass();
            try {
                i = (int) (sharedPreferencesM.getFloat(string, 3.0f) * 1000.0f);
            } catch (ClassCastException e) {
                Log.e("VolumeStyles", "", e);
                FirebaseCrashlytics.getInstance().recordException(e);
                i = 3000;
            }
            sharedPreferencesM.edit().remove(string).putInt(string, i).commit();
        }
        int i3 = 2;
        int i4 = 1;
        if (i2 < 117) {
            SharedPreferences sharedPreferences2 = applicationContext.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
            sharedPreferences2.getClass();
            AppDatabase appDatabase2 = AppDatabase.k;
            if (appDatabase2 == null) {
                synchronized (AppDatabase.l) {
                    appDatabase = AppDatabase.k;
                    if (appDatabase == null) {
                        appDatabase = (AppDatabase) n95.o(applicationContext, AppDatabase.class, "app-database.db").b();
                        AppDatabase.k = appDatabase;
                    }
                }
                appDatabase2 = appDatabase;
            }
            cb1 cb1Var = cb1.a;
            nm0 nm0Var2 = pp0.a;
            mk5.T(cb1Var, v22.a, new i5(appDatabase2, sharedPreferences2, ee0Var, i4), 2);
        }
        if (i2 < 136) {
            SharedPreferences sharedPreferencesM2 = s82.m(applicationContext, 0);
            Set<String> stringSet = s82.m(applicationContext, 0).getStringSet("app_blacklist", gw0.a);
            stringSet.getClass();
            String[] strArr2 = (String[]) stringSet.toArray(new String[0]);
            strArr2.getClass();
            ArrayList arrayList = new ArrayList(new ol(strArr2, false));
            String[] strArr3 = {"com.zhiliaoapp.musically", "com.zhiliaoapp.musically.go", "com.ss.android.ugc.trill", "com.ss.android.ugc.trill.go", "com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.lite"};
            for (int i5 = 0; i5 < 6; i5++) {
                String str = strArr3[i5];
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
            sharedPreferencesM2.edit().putStringSet("app_blacklist", l50.h0(arrayList)).apply();
        }
        if (i2 < 149 && nl1.y(applicationContext) == xt3.a) {
            ut3 ut3Var = ut3.a;
            SharedPreferences sharedPreferences3 = applicationContext.getSharedPreferences(lv2.b(applicationContext), 0);
            sharedPreferences3.getClass();
            sharedPreferences3.edit().putString("slider_style", xt3.y(ut3Var, "slider_style")).apply();
        }
        if (i2 < 137) {
            sharedPreferences.edit().putBoolean("user_used_old_backup_location_136", true).apply();
        }
        if (Build.VERSION.SDK_INT > 33) {
            SharedPreferences sharedPreferences4 = applicationContext.getSharedPreferences(lv2.b(applicationContext), 0);
            sharedPreferences4.getClass();
            sharedPreferences4.edit().putBoolean(applicationContext.getString(R.string.key_one_ui_3_blur_panel), false).apply();
        }
        sharedPreferences.edit().putInt("app_prev_version_code", 157).apply();
        Context applicationContext2 = getApplicationContext();
        applicationContext2.getClass();
        int iOrdinal = z51.w(applicationContext2).ordinal();
        if (iOrdinal == 0) {
            i3 = 1;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                ki4.a();
                return;
            }
            i3 = -1;
        }
        z51.B(i3);
        ps3 ps3Var = new ps3(this);
        this.a = ps3Var;
        nx2.i.f.a((st) ps3Var.b);
    }
}
