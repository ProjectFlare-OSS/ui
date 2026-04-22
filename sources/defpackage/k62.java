package defpackage;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k62 extends r62 {
    public static final /* synthetic */ int s = 0;
    public final MediaRouter2 i;
    public final te2 j;
    public final ArrayMap k;
    public final MediaRouter2$RouteCallback l;
    public final j62 m;
    public final e62 n;
    public final d62 o;
    public ArrayList p;
    public final ArrayMap q;
    public String r;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [d62] */
    public k62(Context context, te2 te2Var) {
        super(context, null);
        this.k = new ArrayMap();
        this.m = new j62(this);
        this.n = new e62(this);
        this.p = new ArrayList();
        this.q = new ArrayMap();
        this.i = MediaRouter2.getInstance(context);
        this.j = te2Var;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.o = new Executor() { // from class: d62
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
        if (Build.VERSION.SDK_INT >= 34) {
            this.l = new i62(this, 1);
        } else {
            this.l = new i62(this, 0);
        }
    }

    @Override // defpackage.r62
    public final o62 a(String str, q62 q62Var) {
        Iterator it = this.k.entrySet().iterator();
        while (it.hasNext()) {
            g62 g62Var = (g62) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, g62Var.f)) {
                return g62Var;
            }
        }
        return null;
    }

    @Override // defpackage.r62
    public final p62 b(String str) {
        return new h62((String) this.q.get(str), null);
    }

    @Override // defpackage.r62
    public final p62 d(String str, String str2) {
        String str3 = (String) this.q.get(str);
        for (g62 g62Var : this.k.values()) {
            l62 l62Var = g62Var.o;
            if (TextUtils.equals(str2, l62Var != null ? l62Var.d() : g62Var.g.getId())) {
                return new h62(str3, g62Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new h62(str3, null);
    }

    @Override // defpackage.r62
    public final void e(m62 m62Var) {
        ArrayList<String> arrayList;
        s62 s62Var;
        RouteDiscoveryPreference routeDiscoveryPreferenceBuild;
        String str;
        int i = y62.c == null ? 0 : y62.b().y;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.l;
        e62 e62Var = this.n;
        j62 j62Var = this.m;
        if (i <= 0) {
            this.i.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.i.unregisterTransferCallback(j62Var);
            this.i.unregisterControllerCallback(e62Var);
            return;
        }
        y62.b().getClass();
        if (m62Var == null) {
            m62Var = new m62(s62.c, false);
        }
        m62Var.a();
        ArrayList arrayListB = m62Var.b.b();
        arrayListB.remove("android.media.intent.category.LIVE_AUDIO");
        if (arrayListB.isEmpty()) {
            arrayList = null;
        } else {
            int size = arrayListB.size();
            int i2 = 0;
            arrayList = null;
            while (i2 < size) {
                Object obj = arrayListB.get(i2);
                i2++;
                String str2 = (String) obj;
                if (str2 == null) {
                    xw.l("category must not be null");
                    return;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        if (arrayList == null) {
            s62Var = s62.c;
        } else {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", arrayList);
            s62Var = new s62(bundle, arrayList);
        }
        boolean zB = m62Var.b();
        if (s62Var == null) {
            xw.l("selector must not be null");
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("selector", s62Var.a);
        bundle2.putBoolean("activeScan", zB);
        MediaRouter2 mediaRouter2 = this.i;
        s62Var.a();
        if (s62Var.b.contains(null)) {
            c62.o();
            routeDiscoveryPreferenceBuild = c62.e(new ArrayList()).build();
        } else {
            boolean z = bundle2.getBoolean("activeScan");
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayListB2 = s62Var.b();
            int size2 = arrayListB2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayListB2.get(i3);
                i3++;
                str = (String) obj2;
                str.getClass();
                switch (str) {
                    case "android.media.intent.category.REMOTE_PLAYBACK":
                        str = "android.media.route.feature.REMOTE_PLAYBACK";
                        break;
                    case "android.media.intent.category.LIVE_AUDIO":
                        str = "android.media.route.feature.LIVE_AUDIO";
                        break;
                    case "android.media.intent.category.LIVE_VIDEO":
                        str = "android.media.route.feature.LIVE_VIDEO";
                        break;
                    case "android.media.intent.category.REMOTE_AUDIO_PLAYBACK":
                        str = "android.media.route.feature.REMOTE_AUDIO_PLAYBACK";
                        break;
                    case "android.media.intent.category.REMOTE_VIDEO_PLAYBACK":
                        str = "android.media.route.feature.REMOTE_VIDEO_PLAYBACK";
                        break;
                }
                arrayList2.add(str);
            }
            routeDiscoveryPreferenceBuild = c62.f(arrayList2, z).build();
        }
        d62 d62Var = this.o;
        mediaRouter2.registerRouteCallback(d62Var, mediaRouter2$RouteCallback, routeDiscoveryPreferenceBuild);
        this.i.registerTransferCallback(d62Var, j62Var);
        this.i.registerControllerCallback(d62Var, e62Var);
    }

    public final void h() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Iterator it = this.i.getRoutes().iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoC = m3.c(it.next());
            if (mediaRoute2InfoC != null && !arraySet.contains(mediaRoute2InfoC) && !mediaRoute2InfoC.isSystemRoute()) {
                arraySet.add(mediaRoute2InfoC);
                arrayList.add(mediaRoute2InfoC);
            }
        }
        if (arrayList.equals(this.p)) {
            return;
        }
        this.p = arrayList;
        ArrayMap arrayMap = this.q;
        arrayMap.clear();
        ArrayList arrayList2 = this.p;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            MediaRoute2Info mediaRoute2InfoC2 = m3.c(obj);
            Bundle extras = mediaRoute2InfoC2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + mediaRoute2InfoC2);
            } else {
                arrayMap.put(mediaRoute2InfoC2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.p;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            l62 l62VarX = rd.x(m3.c(obj2));
            if (l62VarX != null) {
                arrayList3.add(l62VarX);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                l62 l62Var = (l62) obj3;
                if (l62Var == null) {
                    xw.l("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(l62Var)) {
                        xw.l("route descriptor already added");
                        return;
                    }
                    arrayList5.add(l62Var);
                }
            }
        }
        f(new gv(arrayList5, true));
    }

    public final void i(MediaRouter2.RoutingController routingController) {
        o14 o14Var;
        g62 g62Var = (g62) this.k.get(routingController);
        if (g62Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList arrayListQ = rd.q(selectedRoutes);
        l62 l62VarX = rd.x(m3.c(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        l62 l62Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    l62Var = new l62(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (l62Var == null) {
            o14Var = new o14(routingController.getId(), string);
            Bundle bundle2 = (Bundle) o14Var.b;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            o14Var = new o14(l62Var);
        }
        Bundle bundle3 = (Bundle) o14Var.b;
        bundle3.putInt("volume", routingController.getVolume());
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        ((ArrayList) o14Var.d).clear();
        o14Var.a(l62VarX.b());
        ((ArrayList) o14Var.c).clear();
        o14Var.d(arrayListQ);
        l62 l62VarM = o14Var.m();
        ArrayList arrayListQ2 = rd.q(routingController.getSelectableRoutes());
        ArrayList arrayListQ3 = rd.q(routingController.getDeselectableRoutes());
        gv gvVar = this.g;
        if (gvVar == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<l62> list = (List) gvVar.c;
        if (!list.isEmpty()) {
            for (l62 l62Var2 : list) {
                String strD = l62Var2.d();
                int i = arrayListQ.contains(strD) ? 3 : 1;
                arrayListQ2.contains(strD);
                arrayListQ3.contains(strD);
                arrayList.add(new n62(l62Var2, i));
            }
        }
        g62Var.o = l62VarM;
        g62Var.j(l62VarM, arrayList);
    }
}
