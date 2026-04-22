package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v80 implements az2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v80(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.az2
    public final Object get() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        int i = this.a;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                w80 w80Var = (w80) obj2;
                c80 c80Var = (c80) obj;
                t80 t80Var = c80Var.f;
                q7 q7Var = new q7();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                Set<yn0> set = c80Var.c;
                Set set2 = c80Var.g;
                for (yn0 yn0Var : set) {
                    int i2 = yn0Var.c;
                    int i3 = yn0Var.b;
                    boolean z2 = i2 == 0 ? z : false;
                    kz2 kz2Var = yn0Var.a;
                    if (z2) {
                        if (i3 == 2) {
                            hashSet4.add(kz2Var);
                        } else {
                            hashSet.add(kz2Var);
                        }
                    } else if (i2 == 2) {
                        hashSet3.add(kz2Var);
                    } else if (i3 == 2) {
                        hashSet5.add(kz2Var);
                    } else {
                        hashSet2.add(kz2Var);
                    }
                    z = true;
                }
                if (!set2.isEmpty()) {
                    hashSet.add(kz2.a(fz2.class));
                }
                q7Var.a = Collections.unmodifiableSet(hashSet);
                q7Var.b = Collections.unmodifiableSet(hashSet2);
                q7Var.c = Collections.unmodifiableSet(hashSet3);
                q7Var.d = Collections.unmodifiableSet(hashSet4);
                q7Var.e = Collections.unmodifiableSet(hashSet5);
                q7Var.f = w80Var;
                return t80Var.x(q7Var);
            case 1:
                return new ne1((Context) obj2, (String) obj);
            default:
                a11 a11Var = (a11) obj2;
                String strC = a11Var.c();
                ck0 ck0Var = new ck0();
                Context contextCreateDeviceProtectedStorageContext = ((Context) obj).createDeviceProtectedStorageContext();
                SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:".concat(strC), 0);
                if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
                    z = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
                } else {
                    try {
                        PackageManager packageManager = contextCreateDeviceProtectedStorageContext.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextCreateDeviceProtectedStorageContext.getPackageName(), UserMetadata.MAX_ROLLOUT_ASSIGNMENTS)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                            z = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                        }
                        break;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                ck0Var.a = z;
                return ck0Var;
        }
    }
}
