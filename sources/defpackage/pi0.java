package defpackage;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pi0 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Parcelable d;
    public final /* synthetic */ Object e;

    public pi0(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.e = systemForegroundService;
        this.b = i;
        this.d = notification;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        int i2 = this.c;
        Object obj = this.e;
        int i3 = this.b;
        Parcelable parcelable = this.d;
        switch (i) {
            case 0:
                ((ri0) obj).b.onActivityResized(i3, i2, (Bundle) parcelable);
                break;
            default:
                Notification notification = (Notification) parcelable;
                SystemForegroundService systemForegroundService = (SystemForegroundService) obj;
                if (Build.VERSION.SDK_INT < 29) {
                    systemForegroundService.startForeground(i3, notification);
                } else {
                    systemForegroundService.startForeground(i3, notification, i2);
                }
                break;
        }
    }

    public pi0(ri0 ri0Var, int i, int i2, Bundle bundle) {
        this.e = ri0Var;
        this.b = i;
        this.c = i2;
        this.d = bundle;
    }
}
