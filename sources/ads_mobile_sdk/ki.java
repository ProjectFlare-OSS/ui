package ads_mobile_sdk;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import defpackage.mr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ki extends qo {
    public final Context l;
    public final ng m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki(Context context, cm0 cm0Var, ng ngVar, defpackage.kf0 kf0Var, mr4 mr4Var, kk2 kk2Var, x xVar) {
        super(mr4Var, kf0Var, kk2Var, cm0Var, xVar);
        context.getClass();
        cm0Var.getClass();
        ngVar.getClass();
        kf0Var.getClass();
        mr4Var.getClass();
        kk2Var.getClass();
        xVar.getClass();
        this.l = context;
        this.m = ngVar;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.AUDIO;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        defpackage.gm2 gm2Var;
        Double d;
        Double d2;
        AudioManager audioManager = (AudioManager) this.l.getSystemService(AudioManager.class);
        int streamVolume = audioManager.getStreamVolume(3);
        cm0 cm0Var = this.f;
        cm0Var.getClass();
        if (((Boolean) cm0Var.a("gads:normalized_device_volume:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
            int streamMinVolume = Build.VERSION.SDK_INT >= 28 ? audioManager.getStreamMinVolume(3) : 0;
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamMinVolume > streamVolume || streamVolume > streamMaxVolume) {
                d2 = new Double(-2.0d);
            } else {
                d2 = new Double(streamMinVolume == streamMaxVolume ? 1.0d : ((double) ((int) ((((double) (streamVolume - streamMinVolume)) / ((double) (streamMaxVolume - streamMinVolume))) * 100.0d))) / 100.0d);
            }
            gm2Var = new defpackage.gm2(new Integer(streamMinVolume), new Integer(streamMaxVolume));
            d = d2;
        } else {
            gm2Var = null;
            d = null;
        }
        int mode = audioManager.getMode();
        boolean zIsMusicActive = audioManager.isMusicActive();
        boolean zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
        int ringerMode = audioManager.getRingerMode();
        int streamVolume2 = audioManager.getStreamVolume(2);
        ng ngVar = this.m;
        return new op0(new ji(mode, zIsMusicActive, zIsSpeakerphoneOn, streamVolume, gm2Var, ringerMode, streamVolume2, ngVar.c, ngVar.d, d));
    }
}
