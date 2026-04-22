package defpackage;

import ads_mobile_sdk.cc0;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;
import com.tombayley.volumepanel.app.ui.premium.PremiumActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String string;
        int i2 = this.a;
        int i3 = -1;
        Object obj = this.b;
        switch (i2) {
            case 0:
                q74.J((Context) obj, "https://tombayley.dev/translate/");
                dialogInterface.dismiss();
                break;
            case 1:
                Intent type = new Intent().addCategory("android.intent.category.OPENABLE").setAction("android.intent.action.GET_CONTENT").setType("*/*");
                type.getClass();
                Activity activity = (Activity) ((ly2) obj).b;
                activity.startActivityForResult(Intent.createChooser(type, activity.getString(R.string.restore)), 4);
                break;
            case 2:
                ((ma) obj).run();
                break;
            case 3:
                ((so1) obj).run();
                dialogInterface.dismiss();
                break;
            case 4:
                PermissionActivity permissionActivity = (PermissionActivity) obj;
                int i4 = PermissionActivity.D;
                Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                Bundle bundle = new Bundle();
                String strFlattenToString = new ComponentName("com.tombayley.volumepanel", MyAccessibilityService.class.getName()).flattenToString();
                strFlattenToString.getClass();
                bundle.putString(":settings:fragment_args_key", strFlattenToString);
                intent.putExtra(":settings:fragment_args_key", strFlattenToString);
                intent.putExtra(":settings:show_fragment_args", bundle);
                try {
                    try {
                        permissionActivity.startActivityForResult(intent, 1);
                    } catch (ActivityNotFoundException e) {
                        Log.e("VolumeStyles", "", e);
                        FirebaseCrashlytics.getInstance().recordException(e);
                        q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                    }
                } catch (ActivityNotFoundException unused) {
                    permissionActivity.startActivityForResult(new Intent("android.settings.ACCESSIBILITY_SETTINGS"), 1);
                }
                Intent intent2 = permissionActivity.getIntent();
                intent2.getClass();
                Intent intentPutExtra = new Intent(permissionActivity, (Class<?>) MainActivity.class).putExtra("extra_call_onactivityresult", true).putExtra("extra_call_onactivityresult_request_code", 1).putExtra("extra_call_onactivityresult_result", -1);
                intentPutExtra.getClass();
                um1.d = new xr2(true, System.currentTimeMillis(), new Intent[]{intent2, intentPutExtra});
                dialogInterface.dismiss();
                break;
            case 5:
                dialogInterface.dismiss();
                ((f62) obj).run();
                break;
            case 6:
                Activity activity2 = (Activity) obj;
                Intent intentPutExtra2 = new Intent("android.intent.action.SENDTO").setData(Uri.parse("mailto:")).putExtra("android.intent.extra.EMAIL", new String[]{"support@tombayley.dev"}).putExtra("android.intent.extra.SUBJECT", s82.y(activity2.getString(R.string.app_name), " - ", activity2.getString(R.string.purchase_invalid))).putExtra("android.intent.extra.TEXT", ll0.v(activity2).concat("\n\n"));
                intentPutExtra2.getClass();
                if (intentPutExtra2.resolveActivity(activity2.getPackageManager()) != null) {
                    activity2.startActivity(intentPutExtra2);
                }
                break;
            case 7:
                MainActivity mainActivity = (MainActivity) obj;
                String string2 = mainActivity.getString(R.string.app_name);
                string2.getClass();
                q74.J(mainActivity, "https://dontkillmyapp.com?app=".concat(is3.I(string2, " ", "%20")));
                dialogInterface.dismiss();
                break;
            case 8:
                it3 it3Var = (it3) obj;
                int i5 = tq.B;
                z34.P(it3Var.V(), new Intent(it3Var.o(), (Class<?>) PremiumActivity.class), 4321, 1);
                break;
            case 9:
                z61 z61Var = (z61) obj;
                bz3 bz3Var = i != 0 ? i != 1 ? bz3.c : bz3.b : bz3.a;
                if (ly2.g == null) {
                    Context applicationContext = z61Var.getApplicationContext();
                    applicationContext.getClass();
                    ly2.g = new ly2(applicationContext);
                }
                ly2 ly2Var = ly2.g;
                ly2Var.getClass();
                ly2Var.c = bz3Var;
                Context context = (Context) ly2Var.b;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                sharedPreferences.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                String string3 = context.getString(R.string.key_theme);
                int iOrdinal = bz3Var.ordinal();
                if (iOrdinal == 0) {
                    string = context.getString(R.string.key_theme_light);
                    string.getClass();
                } else if (iOrdinal == 1) {
                    string = context.getString(R.string.key_theme_dark);
                    string.getClass();
                } else if (iOrdinal != 2) {
                    ki4.a();
                } else {
                    string = context.getString(R.string.key_theme_system);
                    string.getClass();
                }
                editorEdit.putString(string3, string).apply();
                int iOrdinal2 = bz3Var.ordinal();
                if (iOrdinal2 == 0) {
                    i3 = 1;
                } else if (iOrdinal2 == 1) {
                    i3 = 2;
                } else if (iOrdinal2 != 2) {
                    ki4.a();
                }
                z51.B(i3);
                dialogInterface.dismiss();
                z61Var.recreate();
                break;
            default:
                cc0.a((AtomicInteger) obj, dialogInterface, i);
                break;
        }
    }
}
