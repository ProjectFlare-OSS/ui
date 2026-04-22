package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import defpackage.vk5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s7 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashSet d = new HashSet();
    public final HashSet e = new HashSet();
    public final HashSet f = new HashSet();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();
    public final WeakHashMap i = new WeakHashMap();
    public boolean j;

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        String str;
        Activity activity;
        Boolean bool;
        s4 s4Var = s4.c;
        if (s4Var != null) {
            for (r4 r4Var : Collections.unmodifiableCollection(s4Var.b)) {
                View view = (View) r4Var.c.get();
                if (r4Var.e && !r4Var.f) {
                    String str2 = r4Var.g;
                    if (view != null) {
                        Context context = view.getContext();
                        while (true) {
                            str = null;
                            if (!(context instanceof ContextWrapper)) {
                                activity = null;
                                break;
                            } else {
                                if (context instanceof Activity) {
                                    activity = (Activity) context;
                                    break;
                                }
                                context = ((ContextWrapper) context).getBaseContext();
                            }
                        }
                        int i = 0;
                        boolean zIsInPictureInPictureMode = activity != null ? activity.isInPictureInPictureMode() : false;
                        if (zIsInPictureInPictureMode) {
                            this.h.add(str2);
                        }
                        if (view.isAttachedToWindow()) {
                            boolean zHasWindowFocus = view.hasWindowFocus();
                            WeakHashMap weakHashMap = this.i;
                            if (zHasWindowFocus) {
                                weakHashMap.remove(view);
                                bool = Boolean.FALSE;
                            } else {
                                boolean zContainsKey = weakHashMap.containsKey(view);
                                WeakHashMap weakHashMap2 = this.i;
                                if (zContainsKey) {
                                    bool = (Boolean) weakHashMap2.get(view);
                                } else {
                                    bool = Boolean.FALSE;
                                    weakHashMap2.put(view, bool);
                                }
                            }
                            if (!bool.booleanValue() || zIsInPictureInPictureMode) {
                                HashSet hashSet = new HashSet();
                                View view2 = view;
                                while (true) {
                                    if (view2 == null) {
                                        this.d.addAll(hashSet);
                                        break;
                                    }
                                    String strC = vk5.c(view2);
                                    if (strC != null) {
                                        str = strC;
                                        break;
                                    } else {
                                        hashSet.add(view2);
                                        Object parent = view2.getParent();
                                        view2 = parent instanceof View ? (View) parent : null;
                                    }
                                }
                            } else {
                                str = "noWindowFocus";
                            }
                        } else {
                            str = "notAttached";
                        }
                        if (str == null) {
                            this.e.add(str2);
                            this.a.put(view, str2);
                            ArrayList arrayList = r4Var.b.a;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                nm0 nm0Var = (nm0) obj;
                                View view3 = (View) nm0Var.a.get();
                                if (view3 != null) {
                                    r7 r7Var = (r7) this.b.get(view3);
                                    if (r7Var != null) {
                                        r7Var.b.add(r4Var.g);
                                    } else {
                                        this.b.put(view3, new r7(nm0Var, r4Var.g));
                                    }
                                }
                            }
                        } else if (str != "noWindowFocus") {
                            this.f.add(str2);
                            this.c.put(str2, view);
                            this.g.put(str2, str);
                        }
                    } else {
                        this.f.add(str2);
                        this.g.put(str2, "noAdView");
                    }
                }
            }
        }
    }
}
