package ads_mobile_sdk;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.dw0;
import defpackage.mk5;
import defpackage.yc4;
import defpackage.yx4;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xn1 implements yx4 {
    public FrameLayout b;
    public FrameLayout c;
    public final AtomicBoolean d;
    public View e;
    public ImageView.ScaleType f;
    public GestureDetector g;
    public final LinkedHashMap h;
    public InternalNativeAd i;

    public xn1(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.b = frameLayout;
        this.c = frameLayout2;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(this);
        }
        FrameLayout frameLayout3 = this.b;
        if (frameLayout3 != null) {
            frameLayout3.setOnTouchListener(this);
        }
        this.d = new AtomicBoolean(false);
        this.h = new LinkedHashMap();
    }

    public final void a(InternalNativeAd internalNativeAd) {
        Context context;
        internalNativeAd.getClass();
        synchronized (this) {
            try {
                if (this.d.get()) {
                    return;
                }
                InternalNativeAd internalNativeAd2 = this.i;
                if (internalNativeAd2 != null) {
                    c(internalNativeAd2);
                }
                a();
                b(internalNativeAd);
                String str = internalNativeAd.p.v;
                if (str != null) {
                    if (str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        a(str);
                    }
                }
                FrameLayout frameLayout = this.b;
                if (frameLayout != null && (context = frameLayout.getContext()) != null) {
                    this.g = internalNativeAd.q.e() != 0 ? new GestureDetector(context, new pp1(internalNativeAd.q, new WeakReference(this.b))) : null;
                }
                this.i = internalNativeAd;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(InternalNativeAd internalNativeAd) throws Throwable {
        xn1 xn1Var;
        synchronized (this) {
            try {
                if (!this.d.get()) {
                    internalNativeAd.s.a(this);
                    bo1 bo1Var = internalNativeAd.r;
                    bo1Var.getClass();
                    mk5.T(bo1Var.a, null, new ao1(bo1Var, this, null), 3);
                    xn1Var = this;
                    try {
                        internalNativeAd.q.a(new WeakReference(this), this.b, this.h, xn1Var, this);
                        return;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                xn1Var = this;
            }
            Throwable th3 = th;
            throw th3;
        }
    }

    public final void c(InternalNativeAd internalNativeAd) {
        synchronized (this) {
            try {
                FrameLayout frameLayout = this.c;
                if (frameLayout != null) {
                    frameLayout.setClickable(false);
                }
                FrameLayout frameLayout2 = this.c;
                if (frameLayout2 != null) {
                    frameLayout2.removeAllViews();
                }
                internalNativeAd.s.a.a();
                internalNativeAd.q.a(this.b, this.h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final FrameLayout d() {
        synchronized (this) {
            if (this.d.get()) {
                return null;
            }
            return this.c;
        }
    }

    public final ImageView.ScaleType e() {
        synchronized (this) {
            if (this.d.get()) {
                return null;
            }
            return this.f;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tl1 tl1Var;
        view.getClass();
        synchronized (this) {
            try {
                if (!this.d.get() && this.g == null) {
                    InternalNativeAd internalNativeAd = this.i;
                    if (internalNativeAd != null && (tl1Var = internalNativeAd.q) != null) {
                        FrameLayout frameLayout = this.b;
                        LinkedHashMap linkedHashMap = this.h;
                        ImageView.ScaleType scaleType = this.f;
                        if (scaleType == null) {
                            scaleType = bo1.i;
                        }
                        tl1Var.a(view, frameLayout, linkedHashMap, scaleType);
                    }
                }
            } finally {
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        tl1 tl1Var;
        tl1 tl1Var2;
        motionEvent.getClass();
        synchronized (this) {
            try {
                if (this.d.get()) {
                    return false;
                }
                InternalNativeAd internalNativeAd = this.i;
                if (internalNativeAd != null && (tl1Var2 = internalNativeAd.q) != null) {
                    tl1Var2.a(this.b, motionEvent);
                }
                InternalNativeAd internalNativeAd2 = this.i;
                if (internalNativeAd2 == null || (tl1Var = internalNativeAd2.q) == null || tl1Var.e() != 0) {
                    InternalNativeAd internalNativeAd3 = this.i;
                    tl1 tl1Var3 = internalNativeAd3 != null ? internalNativeAd3.q : null;
                    if (tl1Var3 != null) {
                        tl1Var3.f = new WeakReference(view);
                    }
                    GestureDetector gestureDetector = this.g;
                    if (gestureDetector != null) {
                        gestureDetector.onTouchEvent(motionEvent);
                    }
                }
                return false;
            } finally {
            }
        }
    }

    public final FrameLayout c() {
        synchronized (this) {
            if (this.d.get()) {
                return null;
            }
            return this.b;
        }
    }

    public final Map b() {
        synchronized (this) {
            if (this.d.get()) {
                return dw0.a;
            }
            return defpackage.y32.P(this.h);
        }
    }

    public final View b(String str) {
        str.getClass();
        synchronized (this) {
            if (this.d.get()) {
                return null;
            }
            WeakReference weakReference = (WeakReference) this.h.get(str);
            return weakReference != null ? (View) weakReference.get() : null;
        }
    }

    public static final void a(xn1 xn1Var) {
        Context context;
        FrameLayout frameLayout;
        xn1Var.getClass();
        synchronized (xn1Var) {
            try {
                if (xn1Var.d.get()) {
                    return;
                }
                FrameLayout frameLayout2 = xn1Var.b;
                if (frameLayout2 != null && (context = frameLayout2.getContext()) != null) {
                    if (xn1Var.e == null) {
                        View view = new View(context);
                        view.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
                        xn1Var.e = view;
                    }
                    FrameLayout frameLayout3 = xn1Var.b;
                    View view2 = xn1Var.e;
                    if (!defpackage.um1.d(frameLayout3, view2 != null ? view2.getParent() : null) && (frameLayout = xn1Var.b) != null) {
                        frameLayout.addView(xn1Var.e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void a(xn1 xn1Var, String str) {
        Context context;
        xn1Var.getClass();
        str.getClass();
        synchronized (xn1Var) {
            if (xn1Var.d.get()) {
                return;
            }
            FrameLayout frameLayout = xn1Var.c;
            if (frameLayout != null && (context = frameLayout.getContext()) != null) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                defpackage.jw.d(context, frameLayout2, str);
                frameLayout.addView(frameLayout2);
            }
        }
    }

    public final void a(View view, String str) {
        str.getClass();
        synchronized (this) {
            try {
                if (this.d.get()) {
                    return;
                }
                LinkedHashMap linkedHashMap = this.h;
                if (view != null) {
                    linkedHashMap.put(str, new WeakReference(view));
                } else {
                    linkedHashMap.remove(str);
                }
                if ("3011".equals(str)) {
                    return;
                }
                if (view != null) {
                    view.setOnTouchListener(this);
                }
                if (view != null) {
                    view.setClickable(true);
                }
                if (view != null) {
                    view.setOnClickListener(this);
                }
            } finally {
            }
        }
    }

    public final void a() {
        yx4.oo.getClass();
        vn1.b.post(new yc4(17, this));
    }

    public final void a(String str) {
        yx4.oo.getClass();
        vn1.b.post(new defpackage.z73(8, this, str));
    }
}
