package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mb1 extends nb1 {
    public static final Object c = new Object();
    public static final mb1 d = new mb1();

    public static AlertDialog e(Activity activity, int i, i05 i05Var, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(c05.b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        String string = i != 1 ? i != 2 ? i != 3 ? resources.getString(R.string.ok) : resources.getString(com.tombayley.volumepanel.R.string.common_google_play_services_enable_button) : resources.getString(com.tombayley.volumepanel.R.string.common_google_play_services_update_button) : resources.getString(com.tombayley.volumepanel.R.string.common_google_play_services_install_button);
        if (string != null) {
            builder.setPositiveButton(string, i05Var);
        }
        String strC = c05.c(activity, i);
        if (strC != null) {
            builder.setTitle(strC);
        }
        Log.w("GoogleApiAvailability", pk4.k(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof z61) {
                n71 n71VarM = ((z61) activity).m();
                pu3 pu3Var = new pu3();
                n95.k(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                pu3Var.l0 = alertDialog;
                if (onCancelListener != null) {
                    pu3Var.m0 = onCancelListener;
                }
                pu3Var.g0(n71VarM, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        fx0 fx0Var = new fx0();
        n95.k(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        fx0Var.a = alertDialog;
        if (onCancelListener != null) {
            fx0Var.b = onCancelListener;
        }
        fx0Var.show(fragmentManager, str);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogE = e(googleApiActivity, i, new i05(super.a(i, googleApiActivity, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogE == null) {
            return;
        }
        f(googleApiActivity, alertDialogE, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", pk4.l(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new k05(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = i == 6 ? c05.e(context, "common_google_play_services_resolution_required_title") : c05.c(context, i);
        if (strE == null) {
            strE = context.getResources().getString(com.tombayley.volumepanel.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i == 6 || i == 19) ? c05.d(context, "common_google_play_services_resolution_required_text", c05.a(context)) : c05.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        n95.j(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        lg2 lg2Var = new lg2(context, null);
        lg2Var.k = true;
        lg2Var.o.flags |= 16;
        lg2Var.e = lg2.b(strE);
        l92 l92Var = new l92(4, false);
        l92Var.c = lg2.b(strD);
        lg2Var.c(l92Var);
        if (dk0.E(context)) {
            lg2Var.o.icon = context.getApplicationInfo().icon;
            lg2Var.h = 2;
            if (dk0.F(context)) {
                lg2Var.b.add(new kg2(resources.getString(com.tombayley.volumepanel.R.string.common_open_on_phone), pendingIntent));
            } else {
                lg2Var.g = pendingIntent;
            }
        } else {
            lg2Var.o.icon = R.drawable.stat_sys_warning;
            lg2Var.o.tickerText = lg2.b(resources.getString(com.tombayley.volumepanel.R.string.common_google_play_services_notification_ticker));
            lg2Var.o.when = System.currentTimeMillis();
            lg2Var.g = pendingIntent;
            lg2Var.f = lg2.b(strD);
        }
        if (z34.B()) {
            if (!z34.B()) {
                ki4.i();
                return;
            }
            synchronized (c) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(com.tombayley.volumepanel.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(lb1.a(string));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            lg2Var.m = "com.google.android.gms.availability";
        }
        Notification notificationA = lg2Var.a();
        if (i == 1 || i == 2 || i == 3) {
            tb1.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationA);
    }

    public final void h(Activity activity, zv1 zv1Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogE = e(activity, i, new i05(super.a(i, activity, "d"), zv1Var, 1), onCancelListener);
        if (alertDialogE == null) {
            return;
        }
        f(activity, alertDialogE, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
