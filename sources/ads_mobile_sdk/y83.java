package ads_mobile_sdk;

import defpackage.tu4;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y83 implements yi4 {
    public final tu4 a;
    public final defpackage.kf0 b;

    public y83(tu4 tu4Var, defpackage.kf0 kf0Var) {
        tu4Var.getClass();
        kf0Var.getClass();
        this.a = tu4Var;
        this.b = kf0Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        ts0 ts0Var;
        try {
            zs0 zs0VarD = bs0Var.d();
            String str = (String) map.get("duration");
            if (str == null) {
                r33.a("Invalid videoMeta gmsg with no duration.", null, 6);
                return y44.a;
            }
            float f = Float.parseFloat(str);
            if (zs0VarD == null) {
                boolean zEquals = "1".equals(map.get("customControlsAllowed"));
                "1".equals(map.get("clickToExpandAllowed"));
                zs0 zs0Var = new zs0(this.b, bs0Var, f, zEquals);
                synchronized (bs0Var) {
                    try {
                        if (bs0Var.d() != null) {
                            fp0.a("Attempt to create multiple GmaWebViewVideoController.", (Throwable) null);
                        } else {
                            bs0Var.p = zs0Var;
                        }
                    } finally {
                    }
                }
                zs0VarD = zs0Var;
            }
            boolean zEquals2 = "1".equals(map.get("muted"));
            String str2 = (String) map.get("playbackState");
            if (str2 == null) {
                r33.a("Invalid videoMeta gmsg with no playback state.", null, 6);
                return y44.a;
            }
            int i = Integer.parseInt(str2);
            ts0[] ts0VarArrValues = ts0.values();
            int length = ts0VarArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    ts0Var = null;
                    break;
                }
                ts0Var = ts0VarArrValues[i2];
                if (ts0Var.a != i) {
                    i2++;
                }
            }
            if (ts0Var == null) {
                ts0Var = ts0.UNKNOWN;
            }
            String str3 = (String) map.get("aspectRatio");
            if (str3 == null) {
                r33.a("Invalid videoMeta gmsg with no aspect ratio.", null, 6);
                return y44.a;
            }
            zs0VarD.a(f, ts0Var, zEquals2, Float.parseFloat(str3));
        } catch (NumberFormatException e) {
            r33.a("Exception handling video metadata", e, 4);
            ((w23) this.a).a("VideoMetadataGmsgHandler.onGmsg", e);
        }
        return y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_VIDEO_METADATA;
    }

    @Override // defpackage.yi4
    public final boolean c() {
        return true;
    }
}
