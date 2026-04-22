package defpackage;

import ads_mobile_sdk.ib;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.ScreenshotService;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3Expanded;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ni extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final Object b;

    public ni(ji5 ji5Var) {
        this.a = 9;
        this.b = ji5Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        float x;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((f3) obj).k();
                return;
            case 1:
                context.getClass();
                intent.getClass();
                String action = intent.getAction();
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                nu nuVar = (nu) ((HashMap) ((l35) obj).g).get(action);
                Log.d("BluetoothEventManager", "BluetoothBroadcastReceiver handler : " + nuVar);
                if (nuVar != null) {
                    nuVar.a(context, intent, bluetoothDevice);
                    return;
                }
                return;
            case 2:
                if (intent != null) {
                    ((ax) obj).g(intent);
                    return;
                }
                return;
            case 3:
                context.getClass();
                intent.getClass();
                String action2 = intent.getAction();
                if (action2 != null && action2.hashCode() == -1966500440 && action2.equals("vs_service_changed")) {
                    boolean booleanExtra = intent.getBooleanExtra("extra_boolean", false);
                    MainActivity mainActivity = (MainActivity) obj;
                    if (booleanExtra != mainActivity.H) {
                        mainActivity.B(booleanExtra);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                MyAccessibilityService myAccessibilityService = (MyAccessibilityService) obj;
                if (um1.d(intent != null ? intent.getAction() : null, "android.intent.action.CONFIGURATION_CHANGED")) {
                    bd2 bd2Var = new bd2();
                    Configuration configuration = myAccessibilityService.getApplicationContext().getResources().getConfiguration();
                    configuration.getClass();
                    MyAccessibilityService.e(bd2Var, configuration);
                    myAccessibilityService.c(bd2Var);
                    return;
                }
                return;
            case 5:
                mj2 mj2Var = (mj2) obj;
                context.getClass();
                intent.getClass();
                String action3 = intent.getAction();
                if (action3 != null) {
                    int iHashCode = action3.hashCode();
                    if (iHashCode != -1676458352) {
                        if (iHashCode != -1315844839) {
                            if (iHashCode == -403228793 && action3.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                                mj2Var.a(false);
                                return;
                            }
                            return;
                        }
                        if (!action3.equals("android.media.STREAM_DEVICES_CHANGED_ACTION")) {
                            return;
                        }
                    } else if (!action3.equals("android.intent.action.HEADSET_PLUG")) {
                        return;
                    }
                    mj2Var.g(false);
                    return;
                }
                return;
            case 6:
                String action4 = intent != null ? intent.getAction() : null;
                if (action4 != null) {
                    int iHashCode2 = action4.hashCode();
                    if (iHashCode2 != -2128145023) {
                        if (iHashCode2 != -403228793 || !action4.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                            return;
                        }
                    } else if (!action4.equals("android.intent.action.SCREEN_OFF")) {
                        return;
                    }
                    ((eo2) obj).e(null);
                    return;
                }
                return;
            case 7:
                ((m00) obj).s();
                return;
            case 8:
                context.getClass();
                intent.getClass();
                String action5 = intent.getAction();
                if (action5 != null && action5.hashCode() == -1970514816 && action5.equals("screenshot_service_ready")) {
                    ScreenshotService screenshotService = ScreenshotService.b;
                    Bitmap bitmap = screenshotService != null ? screenshotService.a : null;
                    context.stopService(new Intent(context, (Class<?>) ScreenshotService.class));
                    ScreenshotService.b = null;
                    gj2 gj2Var = (gj2) ((jo2) obj).b;
                    if (gj2Var != null) {
                        PanelOneUi3Expanded panelOneUi3Expanded = (PanelOneUi3Expanded) gj2Var.a;
                        int i2 = PanelOneUi3Expanded.o0;
                        if (bitmap == null) {
                            return;
                        }
                        Context context2 = panelOneUi3Expanded.getContext();
                        int i3 = k85.i;
                        new View(context2).setTag("k85");
                        ru ruVar = new ru();
                        ruVar.e = 0;
                        ruVar.d = panelOneUi3Expanded.h0;
                        int i4 = panelOneUi3Expanded.j0;
                        ruVar.e = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.4f, Color.red(i4) / 255.0f, Color.green(i4) / 255.0f, Color.blue(i4) / 255.0f) : Color.argb(ib.U0, Color.red(i4), Color.green(i4), Color.blue(i4));
                        tu tuVar = new tu();
                        tuVar.a = context2;
                        AppCompatImageView appCompatImageView = panelOneUi3Expanded.W;
                        if (appCompatImageView == null) {
                            um1.w("cardBackgroundImage");
                            throw null;
                        }
                        ruVar.b = bitmap.getWidth();
                        ruVar.c = bitmap.getHeight();
                        su.e.execute(new cd(2, new su(appCompatImageView.getContext(), bitmap, ruVar, new ly2(19, tuVar, appCompatImageView))));
                        Context context3 = panelOneUi3Expanded.getContext();
                        context3.getClass();
                        int iS = d55.s(context3);
                        Context context4 = panelOneUi3Expanded.getContext();
                        context4.getClass();
                        int iU = d55.u(context4);
                        boolean z = panelOneUi3Expanded.getContext().getResources().getConfiguration().orientation == 1;
                        Context context5 = panelOneUi3Expanded.getContext();
                        context5.getClass();
                        boolean z2 = context5.getResources().getConfiguration().getLayoutDirection() == 1;
                        Context context6 = panelOneUi3Expanded.getContext();
                        context6.getClass();
                        int iO = d55.o(context6, Integer.valueOf(context6.getResources().getConfiguration().screenHeightDp)) + (z ? iS : 0);
                        Context context7 = panelOneUi3Expanded.getContext();
                        context7.getClass();
                        int iO2 = d55.o(context7, Integer.valueOf(context7.getResources().getConfiguration().screenWidthDp)) + (z ? 0 : iS);
                        ViewParent parent = panelOneUi3Expanded.getParent();
                        parent.getClass();
                        ViewGroup.LayoutParams layoutParams = ((FrameLayout) parent).getLayoutParams();
                        layoutParams.getClass();
                        int i5 = ((WindowManager.LayoutParams) layoutParams).y + iU;
                        MyCardView myCardView = panelOneUi3Expanded.V;
                        if (myCardView == null) {
                            um1.w("panelCard");
                            throw null;
                        }
                        int height = myCardView.getHeight();
                        MyCardView myCardView2 = panelOneUi3Expanded.V;
                        if (myCardView2 == null) {
                            um1.w("panelCard");
                            throw null;
                        }
                        ViewGroup.LayoutParams layoutParams2 = myCardView2.getLayoutParams();
                        MyCardView myCardView3 = panelOneUi3Expanded.V;
                        if (myCardView3 == null) {
                            um1.w("panelCard");
                            throw null;
                        }
                        layoutParams2.width = myCardView3.getWidth();
                        MyCardView myCardView4 = panelOneUi3Expanded.V;
                        if (myCardView4 == null) {
                            um1.w("panelCard");
                            throw null;
                        }
                        myCardView4.getLayoutParams().height = height;
                        MyCardView myCardView5 = panelOneUi3Expanded.V;
                        if (myCardView5 == null) {
                            um1.w("panelCard");
                            throw null;
                        }
                        myCardView5.requestLayout();
                        AppCompatImageView appCompatImageView2 = panelOneUi3Expanded.W;
                        if (appCompatImageView2 == null) {
                            um1.w("cardBackgroundImage");
                            throw null;
                        }
                        appCompatImageView2.getLayoutParams().width = iO2;
                        AppCompatImageView appCompatImageView3 = panelOneUi3Expanded.W;
                        if (appCompatImageView3 == null) {
                            um1.w("cardBackgroundImage");
                            throw null;
                        }
                        appCompatImageView3.getLayoutParams().height = iO;
                        AppCompatImageView appCompatImageView4 = panelOneUi3Expanded.W;
                        if (appCompatImageView4 == null) {
                            um1.w("cardBackgroundImage");
                            throw null;
                        }
                        appCompatImageView4.requestLayout();
                        AppCompatImageView appCompatImageView5 = panelOneUi3Expanded.W;
                        if (appCompatImageView5 == null) {
                            um1.w("cardBackgroundImage");
                            throw null;
                        }
                        MyCardView myCardView6 = panelOneUi3Expanded.V;
                        if (z2) {
                            if (myCardView6 == null) {
                                um1.w("panelCard");
                                throw null;
                            }
                            x = myCardView6.getX() + (z ? 0 : iS);
                        } else {
                            if (myCardView6 == null) {
                                um1.w("panelCard");
                                throw null;
                            }
                            x = -myCardView6.getX();
                        }
                        appCompatImageView5.setTranslationX(x);
                        AppCompatImageView appCompatImageView6 = panelOneUi3Expanded.W;
                        if (appCompatImageView6 == null) {
                            um1.w("cardBackgroundImage");
                            throw null;
                        }
                        float f = -i5;
                        MyCardView myCardView7 = panelOneUi3Expanded.V;
                        if (myCardView7 == null) {
                            um1.w("panelCard");
                            throw null;
                        }
                        appCompatImageView6.setTranslationY(f - myCardView7.getY());
                        AppCompatImageView appCompatImageView7 = panelOneUi3Expanded.W;
                        if (appCompatImageView7 != null) {
                            appCompatImageView7.animate().alpha(1.0f).setDuration(500L).start();
                            return;
                        } else {
                            um1.w("cardBackgroundImage");
                            throw null;
                        }
                    }
                    return;
                }
                return;
            default:
                ji5 ji5Var = (ji5) obj;
                if (intent == null) {
                    if5 if5Var = ji5Var.f;
                    ji5.l(if5Var);
                    if5Var.j.b("App receiver called with null intent");
                    return;
                }
                String action6 = intent.getAction();
                if (action6 == null) {
                    if5 if5Var2 = ji5Var.f;
                    ji5.l(if5Var2);
                    if5Var2.j.b("App receiver called with null action");
                    return;
                }
                int iHashCode3 = action6.hashCode();
                if (iHashCode3 != -1928239649) {
                    if (iHashCode3 == 1279883384 && action6.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                        if5 if5Var3 = ji5Var.f;
                        ji5.l(if5Var3);
                        if5Var3.o.b("[sgtm] App Receiver notified batches are available");
                        ci5 ci5Var = ji5Var.g;
                        ji5.l(ci5Var);
                        ci5Var.y(new wz4(16, this));
                        return;
                    }
                } else if (action6.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
                    ov5.a();
                    if (ji5Var.d.z(null, nd5.Q0)) {
                        if5 if5Var4 = ji5Var.f;
                        ji5.l(if5Var4);
                        if5Var4.o.b("App receiver notified triggers are available");
                        ci5 ci5Var2 = ji5Var.g;
                        ji5.l(ci5Var2);
                        ci5Var2.y(new wz4(17, ji5Var));
                        return;
                    }
                    return;
                }
                if5 if5Var5 = ji5Var.f;
                ji5.l(if5Var5);
                if5Var5.j.b("App receiver called with unknown action");
                return;
        }
    }

    public /* synthetic */ ni(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
