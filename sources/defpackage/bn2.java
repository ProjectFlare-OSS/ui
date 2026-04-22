package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.util.Log;
import android.view.View;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalWindowsPhone;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bn2 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ PanelHorizontalWindowsPhone b;

    public /* synthetic */ bn2(PanelHorizontalWindowsPhone panelHorizontalWindowsPhone, int i) {
        this.a = i;
        this.b = panelHorizontalWindowsPhone;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        int i2 = 0;
        PanelHorizontalWindowsPhone panelHorizontalWindowsPhone = this.b;
        switch (i) {
            case 0:
                int i3 = PanelHorizontalWindowsPhone.m0;
                panelHorizontalWindowsPhone.z();
                break;
            case 1:
                l92 l92Var = panelHorizontalWindowsPhone.j0;
                Integer numValueOf = l92Var != null ? Integer.valueOf(((AudioManager) l92Var.c).getRingerMode()) : null;
                boolean z = true;
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    i2 = 1;
                } else if ((numValueOf != null && numValueOf.intValue() == 1) || numValueOf == null || numValueOf.intValue() != 2) {
                    i2 = 2;
                } else {
                    z = false;
                }
                if (l92Var != null) {
                    try {
                        ((AudioManager) l92Var.c).setRingerMode(i2);
                    } catch (SecurityException unused) {
                        rn2 panelActions = panelHorizontalWindowsPhone.getPanelActions();
                        if (panelActions != null) {
                            ((vm2) panelActions).j();
                        }
                        int i4 = TransparentActivity.A;
                        Context context = panelHorizontalWindowsPhone.getContext();
                        context.getClass();
                        nl1.N(context);
                        return;
                    }
                }
                if (z) {
                    view.performHapticFeedback(6);
                }
                break;
            default:
                int i5 = PanelHorizontalWindowsPhone.m0;
                rn2 panelActions2 = panelHorizontalWindowsPhone.getPanelActions();
                if (panelActions2 != null) {
                    ((vm2) panelActions2).j();
                }
                if (panelHorizontalWindowsPhone.n) {
                    Intent intent = new Intent("android.settings.SOUND_SETTINGS");
                    Context context2 = panelHorizontalWindowsPhone.getContext();
                    context2.getClass();
                    intent.addFlags(268435456);
                    try {
                        context2.startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        Log.e("VolumeStyles", "", e);
                        FirebaseCrashlytics.getInstance().recordException(e);
                        q04.b(context2, R.string.error_message, 0).show();
                    } catch (SecurityException e2) {
                        Log.e("VolumeStyles", "", e2);
                        FirebaseCrashlytics.getInstance().recordException(e2);
                        q04.b(context2, R.string.error_message, 0).show();
                        return;
                    }
                }
                break;
        }
    }
}
