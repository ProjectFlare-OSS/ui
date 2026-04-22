package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rj implements Runnable {
    public final /* synthetic */ int a;
    public final int b;
    public final Object c;
    public final Object d;

    public rj(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.a = 1;
        this.d = bottomSheetBehavior;
        this.c = view;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.c;
        int i2 = this.b;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                ((TextView) obj).setTypeface((Typeface) obj2, i2);
                break;
            case 1:
                ((BottomSheetBehavior) obj2).P((View) obj, i2, false);
                break;
            case 2:
                ((ri0) obj2).b.onNavigationEvent(i2, (Bundle) obj);
                break;
            case 3:
                ((cw3) obj).a((Intent) obj2, i2);
                break;
            default:
                ((SystemForegroundService) obj2).e.notify(i2, (Notification) obj);
                break;
        }
    }

    public /* synthetic */ rj(Object obj, int i, Parcelable parcelable, int i2) {
        this.a = i2;
        this.d = obj;
        this.b = i;
        this.c = parcelable;
    }

    public /* synthetic */ rj(Object obj, int i, int i2, Object obj2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
