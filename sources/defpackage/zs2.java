package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zs2 extends r62 {
    public static final ArrayList s;
    public static final ArrayList t;
    public final za1 i;
    public final MediaRouter j;
    public final a72 k;
    public final b72 l;
    public final MediaRouter.RouteCategory m;
    public int n;
    public boolean o;
    public boolean p;
    public final ArrayList q;
    public final ArrayList r;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        s = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        t = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public zs2(Context context, za1 za1Var) {
        super(context, new ye2(28, new ComponentName("android", zs2.class.getName())));
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.i = za1Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.j = mediaRouter;
        this.k = new a72(this);
        this.l = new b72(this);
        this.m = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        s();
    }

    public static ct2 m(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof ct2) {
            return (ct2) tag;
        }
        return null;
    }

    public static void t(ct2 ct2Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = ct2Var.b;
        x62 x62Var = ct2Var.a;
        userRouteInfo.setName(x62Var.d);
        userRouteInfo.setPlaybackType(x62Var.l);
        userRouteInfo.setPlaybackStream(x62Var.m);
        userRouteInfo.setVolume(x62Var.p);
        userRouteInfo.setVolumeMax(x62Var.q);
        if (x62Var.v.isEmpty()) {
            i = x62Var.o;
        } else if (y62.c == null) {
            i = 0;
        } else {
            y62.b().getClass();
            i = x62Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(x62Var.e);
    }

    @Override // defpackage.r62
    public final p62 b(String str) {
        int iJ = j(str);
        if (iJ >= 0) {
            return new at2(((bt2) this.q.get(iJ)).a);
        }
        return null;
    }

    @Override // defpackage.r62
    public final void e(m62 m62Var) {
        boolean zB;
        int i = 0;
        if (m62Var != null) {
            m62Var.a();
            ArrayList arrayListB = m62Var.b.b();
            int size = arrayListB.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) arrayListB.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | 8388608;
                i++;
            }
            zB = m62Var.b();
            i = i2;
        } else {
            zB = false;
        }
        if (this.n == i && this.o == zB) {
            return;
        }
        this.n = i;
        this.o = zB;
        s();
    }

    public final boolean h(MediaRouter.RouteInfo routeInfo) {
        String str;
        if (m(routeInfo) != null || i(routeInfo) >= 0) {
            return false;
        }
        String str2 = this.j.getDefaultRoute() == routeInfo ? "DEFAULT_ROUTE" : String.format(Locale.US, "ROUTE_%08x", Integer.valueOf(l(routeInfo).hashCode()));
        if (j(str2) >= 0) {
            int i = 2;
            while (true) {
                Locale locale = Locale.US;
                str = str2 + "_" + i;
                if (j(str) < 0) {
                    break;
                }
                i++;
            }
            str2 = str;
        }
        bt2 bt2Var = new bt2(routeInfo, str2);
        r(bt2Var);
        this.q.add(bt2Var);
        return true;
    }

    public final int i(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((bt2) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int j(String str) {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((bt2) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int k(x62 x62Var) {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ct2) arrayList.get(i)).a == x62Var) {
                return i;
            }
        }
        return -1;
    }

    public final String l(MediaRouter.RouteInfo routeInfo) {
        Context context = this.a;
        CharSequence name = routeInfo.getName(context);
        if (!TextUtils.isEmpty(name)) {
            return name.toString();
        }
        if ((routeInfo.getSupportedTypes() & 8388608) != 0) {
            return "";
        }
        int deviceType = routeInfo.getDeviceType();
        return context.getString(deviceType != 1 ? deviceType != 2 ? deviceType != 3 ? R.string.mr_route_name_unknown : R.string.mr_route_name_bluetooth : R.string.mr_route_name_speaker : R.string.mr_route_name_tv);
    }

    public final void n(x62 x62Var) {
        r62 r62VarA = x62Var.a();
        MediaRouter mediaRouter = this.j;
        if (r62VarA == this) {
            int i = i(mediaRouter.getSelectedRoute(8388611));
            if (i < 0 || !((bt2) this.q.get(i)).b.equals(x62Var.b)) {
                return;
            }
            y62.a();
            y62.b().g(x62Var, 3, false);
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfoCreateUserRoute = mediaRouter.createUserRoute(this.m);
        ct2 ct2Var = new ct2(x62Var, userRouteInfoCreateUserRoute);
        userRouteInfoCreateUserRoute.setTag(ct2Var);
        userRouteInfoCreateUserRoute.setVolumeCallback(this.l);
        t(ct2Var);
        this.r.add(ct2Var);
        mediaRouter.addUserRoute(userRouteInfoCreateUserRoute);
    }

    public final void o(x62 x62Var) {
        int iK;
        if (x62Var.a() == this || (iK = k(x62Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((ct2) this.r.remove(iK)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.j.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void p(x62 x62Var) {
        x62Var.getClass();
        y62.a();
        x62 x62Var2 = y62.b().c;
        if (x62Var2 == null) {
            xw.p("There is no currently selected route.  The media router has not yet been fully initialized.");
            return;
        }
        if (x62Var2 == x62Var) {
            r62 r62VarA = x62Var.a();
            MediaRouter mediaRouter = this.j;
            if (r62VarA != this) {
                int iK = k(x62Var);
                if (iK >= 0) {
                    mediaRouter.selectRoute(8388611, ((ct2) this.r.get(iK)).b);
                    return;
                }
                return;
            }
            int iJ = j(x62Var.b);
            if (iJ >= 0) {
                mediaRouter.selectRoute(8388611, ((bt2) this.q.get(iJ)).a);
            }
        }
    }

    public final void q() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.q;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            l62 l62Var = ((bt2) arrayList2.get(i)).c;
            if (l62Var == null) {
                xw.l("route must not be null");
                return;
            } else {
                if (arrayList.contains(l62Var)) {
                    xw.l("route descriptor already added");
                    return;
                }
                arrayList.add(l62Var);
            }
        }
        f(new gv(arrayList, false));
    }

    public final void r(bt2 bt2Var) {
        String str = bt2Var.b;
        MediaRouter.RouteInfo routeInfo = bt2Var.a;
        o14 o14Var = new o14(str, l(routeInfo));
        Bundle bundle = (Bundle) o14Var.b;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            o14Var.a(s);
        }
        if ((supportedTypes & 2) != 0) {
            o14Var.a(t);
        }
        bundle.putInt("playbackType", routeInfo.getPlaybackType());
        bundle.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle.putInt("volume", routeInfo.getVolume());
        bundle.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle.putBoolean("isSystemRoute", (supportedTypes & 8388608) == 0);
        if (!routeInfo.isEnabled()) {
            bundle.putBoolean("enabled", false);
        }
        if (routeInfo.isConnecting()) {
            bundle.putInt("connectionState", 1);
        }
        Display presentationDisplay = routeInfo.getPresentationDisplay();
        if (presentationDisplay != null) {
            bundle.putInt("presentationDisplayId", presentationDisplay.getDisplayId());
        }
        CharSequence description = routeInfo.getDescription();
        if (description != null) {
            bundle.putString("status", description.toString());
        }
        bundle.putInt("deviceType", routeInfo.getDeviceType());
        bt2Var.c = o14Var.m();
    }

    public final void s() {
        boolean z = this.p;
        a72 a72Var = this.k;
        MediaRouter mediaRouter = this.j;
        if (z) {
            mediaRouter.removeCallback(a72Var);
        }
        this.p = true;
        mediaRouter.addCallback(this.n, a72Var, (this.o ? 1 : 0) | 2);
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        boolean zH = false;
        for (int i = 0; i < routeCount; i++) {
            arrayList.add(mediaRouter.getRouteAt(i));
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zH |= h((MediaRouter.RouteInfo) obj);
        }
        if (zH) {
            q();
        }
    }
}
