package defpackage;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class di3 extends BroadcastReceiver {
    public final /* synthetic */ int a;

    public /* synthetic */ di3(int i) {
        this.a = i;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        l92 l92Var;
        xg0 xg0Var;
        switch (this.a) {
            case 0:
                context.getClass();
                intent.getClass();
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1940635523) {
                        if (iHashCode != 2070024785) {
                            if (iHashCode == 2106958107 && action.equals("android.app.action.INTERRUPTION_FILTER_CHANGED") && (xg0Var = xg0.d) != null) {
                                for (mn2 mn2Var : (CopyOnWriteArrayList) xg0Var.b) {
                                    mn2Var.getClass();
                                    dq0 dq0Var = new dq0(Integer.valueOf(((NotificationManager) xg0Var.c).getCurrentInterruptionFilter()));
                                    switch (mn2Var.a) {
                                        case 0:
                                            PanelMIUI panelMIUI = (PanelMIUI) mn2Var.b;
                                            panelMIUI.d0 = dq0Var.b;
                                            if (panelMIUI.n) {
                                                panelMIUI.U();
                                            }
                                            break;
                                        default:
                                            eo2 eo2Var = (eo2) mn2Var.b;
                                            eo2Var.g().e(new qn2(eo2Var, 2));
                                            break;
                                    }
                                }
                            }
                        } else if (action.equals("android.media.RINGER_MODE_CHANGED") && (l92Var = l92.d) != null) {
                            for (nm2 nm2Var : (CopyOnWriteArrayList) l92Var.b) {
                                nm2Var.getClass();
                                nm2Var.a(new zo3(((AudioManager) l92Var.c).getRingerMode()));
                            }
                        }
                        break;
                    } else if (action.equals("android.media.VOLUME_CHANGED_ACTION")) {
                        try {
                            int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
                            int intExtra2 = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0);
                            fc4 fc4Var = fc4.m;
                            if (fc4Var != null) {
                                fc4Var.b(intExtra, intExtra2);
                            }
                        } catch (Exception e) {
                            nm4.n("VolumeStyles", "", e, e);
                            return;
                        }
                        break;
                    }
                }
                break;
            default:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra3 = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra3 == 0) {
                        vk5.f = 1;
                    } else if (intExtra3 == 1) {
                        vk5.f = 2;
                    }
                }
                break;
        }
    }
}
