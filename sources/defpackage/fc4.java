package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioManager$AudioPlaybackCallback;
import android.os.Build;
import android.os.DeadObjectException;
import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fc4 {
    public static fc4 m;
    public final Context a;
    public final AudioManager b;
    public final LinkedHashMap c;
    public final CopyOnWriteArrayList d;
    public final CopyOnWriteArrayList e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final bh0 i;
    public int j;
    public final AudioManager$AudioPlaybackCallback k;
    public volatile boolean l;

    public fc4(Context context) {
        this.a = context;
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        AudioManager audioManager = (AudioManager) systemService;
        this.b = audioManager;
        this.c = new LinkedHashMap();
        this.d = new CopyOnWriteArrayList();
        this.e = new CopyOnWriteArrayList();
        this.i = new bh0(2, this);
        this.j = -1;
        if (Build.VERSION.SDK_INT >= 26) {
            dc4 dc4Var = new dc4(this);
            this.k = dc4Var;
            try {
                dc4Var.onPlaybackConfigChanged(audioManager.getActivePlaybackConfigurations());
            } catch (DeadObjectException e) {
                Log.e("VolumeStyles", "", e);
                FirebaseCrashlytics.getInstance().recordException(e);
            } catch (NullPointerException e2) {
                Log.e("VolumeStyles", "", e2);
                FirebaseCrashlytics.getInstance().recordException(e2);
            }
        }
        Iterator it = ei4.s(4, 3, 5, 2, 0, 1, 6).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int iD = d(iIntValue, false);
            boolean z = iIntValue == 6;
            int i = Build.VERSION.SDK_INT;
            this.c.put(Integer.valueOf(iIntValue), new ec4(iD, (i < 28 || z) ? (i >= 28 && z && iIntValue == 6) ? this.b.getStreamMinVolume(0) : 0 : this.b.getStreamMinVolume(iIntValue), this.b.getStreamMaxVolume(iIntValue)));
        }
    }

    public final void a(int i) {
        this.j = i;
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        if (i == -1) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                MyAccessibilityService myAccessibilityService = ((dd2) it.next()).a;
                if (myAccessibilityService.e) {
                    myAccessibilityService.h();
                }
            }
            return;
        }
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            MyAccessibilityService myAccessibilityService2 = ((dd2) it2.next()).a;
            if (myAccessibilityService2.e) {
                myAccessibilityService2.h();
            }
        }
    }

    public final void b(int i, int i2) {
        int i3;
        int i4;
        ec4 ec4Var = (ec4) this.c.get(Integer.valueOf(i));
        int i5 = ec4Var != null ? ec4Var.c : 0;
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            eo2 eo2Var = ((do2) it.next()).a;
            o44 o44VarZ = as4.z(Integer.valueOf(i));
            if (o44VarZ == null) {
                i3 = i;
                i4 = i2;
            } else {
                i3 = i;
                i4 = i2;
                eo2Var.g().e(new co2(i4, i5, o44VarZ, i3, eo2Var));
            }
            i2 = i4;
            i = i3;
        }
    }

    public final int c(int i) {
        Object obj = this.c.get(Integer.valueOf(i));
        obj.getClass();
        return ((ec4) obj).c;
    }

    public final int d(int i, boolean z) {
        Integer numValueOf;
        try {
            numValueOf = Integer.valueOf(this.b.getStreamVolume(i));
        } catch (NullPointerException e) {
            Log.e("VolumeStyles", "", e);
            FirebaseCrashlytics.getInstance().recordException(e);
            numValueOf = null;
        }
        if (numValueOf != null && z) {
            Object obj = this.c.get(Integer.valueOf(i));
            obj.getClass();
            ((ec4) obj).a = numValueOf.intValue();
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
