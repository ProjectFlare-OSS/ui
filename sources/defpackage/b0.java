package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.media.ToneGenerator;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.VolumeApp;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import com.tombayley.volumepanel.app.ui.shortcutpicker.ActivityListActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(Object obj, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.u = obj;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        Object obj2 = this.u;
        switch (i) {
            case 0:
                return new b0((tk) obj2, ee0Var, 0);
            case 1:
                return new b0((ActivityListActivity) obj2, ee0Var, 1);
            case 2:
                return new b0((ly2) obj2, ee0Var, 2);
            case 3:
                return new b0((eo2) obj2, ee0Var, 3);
            case 4:
                return new b0((oe) obj2, ee0Var, 4);
            case 5:
                return new b0((dh3) obj2, ee0Var, 5);
            case 6:
                return new b0((VolumeApp) obj2, ee0Var, 6);
            case 7:
                return new b0((fc4) obj2, ee0Var, 7);
            default:
                return new b0((kv) obj2, ee0Var, 8);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                ((b0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                break;
            case 4:
                ((b0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                break;
            case 5:
                break;
            case 6:
                ((b0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                break;
            case 7:
                ((b0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                break;
            default:
                ((b0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                break;
        }
        return y44Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<ResolveInfo> listQueryIntentActivities;
        Drawable applicationIcon;
        String string;
        int i = 0;
        switch (this.t) {
            case 0:
                wx4.L(obj);
                tk tkVar = (tk) this.u;
                switch (tkVar.e) {
                    case 0:
                        PackageManager packageManager = tkVar.b;
                        List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                        installedApplications.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : installedApplications) {
                            if (packageManager.getLaunchIntentForPackage(((ApplicationInfo) obj2).packageName) != null) {
                                arrayList.add(obj2);
                            }
                        }
                        Collections.sort(arrayList, new ApplicationInfo.DisplayNameComparator(packageManager));
                        listQueryIntentActivities = arrayList;
                        break;
                    default:
                        PackageManager packageManager2 = tkVar.b;
                        listQueryIntentActivities = packageManager2.queryIntentActivities(new Intent("android.intent.action.CREATE_SHORTCUT"), 0);
                        listQueryIntentActivities.getClass();
                        Collections.sort(listQueryIntentActivities, new ResolveInfo.DisplayNameComparator(packageManager2));
                        break;
                }
                LinkedList linkedList = new LinkedList();
                for (Object obj3 : listQueryIntentActivities) {
                    int i2 = tkVar.e;
                    obj3.getClass();
                    switch (i2) {
                        case 0:
                            try {
                                applicationIcon = tkVar.b.getApplicationIcon(tkVar.a(obj3));
                            } catch (PackageManager.NameNotFoundException e) {
                                e.printStackTrace();
                                applicationIcon = null;
                            }
                            break;
                        default:
                            applicationIcon = ((ResolveInfo) obj3).loadIcon(tkVar.b);
                            applicationIcon.getClass();
                            break;
                    }
                    Drawable drawable = applicationIcon;
                    if (drawable != null) {
                        String strA = tkVar.a(obj3);
                        int i3 = tkVar.e;
                        obj3.getClass();
                        switch (i3) {
                            case 0:
                                string = tkVar.b.getApplicationLabel((ApplicationInfo) obj3).toString();
                                break;
                            default:
                                CharSequence charSequenceLoadLabel = ((ResolveInfo) obj3).loadLabel(tkVar.b);
                                charSequenceLoadLabel.getClass();
                                string = (String) charSequenceLoadLabel;
                                break;
                        }
                        linkedList.add(new y(strA, string, drawable, tkVar.a, obj3));
                    }
                }
                break;
            case 1:
                wx4.L(obj);
                ActivityListActivity activityListActivity = (ActivityListActivity) this.u;
                int i4 = ActivityListActivity.E;
                PackageManager packageManager3 = activityListActivity.getPackageManager();
                List<PackageInfo> installedPackages = activityListActivity.getPackageManager().getInstalledPackages(1);
                installedPackages.getClass();
                LinkedList linkedList2 = new LinkedList();
                for (PackageInfo packageInfo : installedPackages) {
                    ActivityInfo[] activityInfoArr = packageInfo.activities;
                    if (activityInfoArr != null) {
                        String str = packageInfo.packageName;
                        str.getClass();
                        try {
                            ApplicationInfo applicationInfo = packageManager3.getApplicationInfo(str, 0);
                            applicationInfo.getClass();
                            Drawable applicationIcon2 = packageManager3.getApplicationIcon(str);
                            applicationIcon2.getClass();
                            CharSequence applicationLabel = packageManager3.getApplicationLabel(applicationInfo);
                            applicationLabel.getClass();
                            String str2 = (String) applicationLabel;
                            LinkedList linkedList3 = new LinkedList();
                            for (ActivityInfo activityInfo : activityInfoArr) {
                                if (activityInfo.exported) {
                                    String str3 = activityInfo.name;
                                    str3.getClass();
                                    linkedList3.add(new o20(str, str3, applicationIcon2));
                                }
                            }
                            if (linkedList3.size() != 0) {
                                linkedList2.add(new fq2(str, str2, applicationIcon2, linkedList3, false));
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                    }
                }
                Collections.sort(linkedList2, new h5(i));
                break;
            case 2:
                wx4.L(obj);
                break;
            case 3:
                wx4.L(obj);
                eo2 eo2Var = (eo2) this.u;
                eo2Var.G.j();
                int i5 = TransparentActivity.A;
                nl1.N(eo2Var.a);
                break;
            case 4:
                wx4.L(obj);
                oe oeVar = (oe) this.u;
                oeVar.f();
                for (zn2 zn2Var : (CopyOnWriteArrayList) oeVar.c) {
                    zn2Var.getClass();
                    eo2 eo2Var2 = zn2Var.a;
                    eo2Var2.g().e(new qn2(eo2Var2, 3));
                }
                break;
            case 5:
                wx4.L(obj);
                break;
            case 6:
                wx4.L(obj);
                VolumeApp volumeApp = (VolumeApp) this.u;
                Context applicationContext = volumeApp.getApplicationContext();
                applicationContext.getClass();
                applicationContext.getSharedPreferences(lv2.b(applicationContext), 0).getClass();
                Context applicationContext2 = volumeApp.getApplicationContext();
                applicationContext2.getClass();
                applicationContext2.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0).getClass();
                break;
            case 7:
                wx4.L(obj);
                fc4 fc4Var = (fc4) this.u;
                fc4Var.l = fc4Var.b.isBluetoothA2dpOn();
                break;
            default:
                wx4.L(obj);
                kv kvVar = (kv) this.u;
                ToneGenerator toneGenerator = (ToneGenerator) kvVar.e;
                if (toneGenerator != null) {
                    toneGenerator.release();
                }
                kvVar.e = null;
                kvVar.b = -1;
                break;
        }
        return y44.a;
    }
}
