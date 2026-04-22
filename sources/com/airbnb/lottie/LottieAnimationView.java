package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.tombayley.volumepanel.R;
import defpackage.a12;
import defpackage.a22;
import defpackage.a51;
import defpackage.c12;
import defpackage.c22;
import defpackage.cj1;
import defpackage.d12;
import defpackage.d5;
import defpackage.da0;
import defpackage.e12;
import defpackage.e22;
import defpackage.f12;
import defpackage.h12;
import defpackage.j53;
import defpackage.jg;
import defpackage.k12;
import defpackage.nr2;
import defpackage.oa0;
import defpackage.om;
import defpackage.p12;
import defpackage.pa0;
import defpackage.pk4;
import defpackage.r92;
import defpackage.s15;
import defpackage.s82;
import defpackage.sz2;
import defpackage.t12;
import defpackage.u12;
import defpackage.ur1;
import defpackage.v12;
import defpackage.vl3;
import defpackage.wx3;
import defpackage.xg0;
import defpackage.xw;
import defpackage.y12;
import defpackage.yi1;
import defpackage.z12;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final a12 q = new a12();
    public final e12 d;
    public final e12 e;
    public y12 f;
    public int g;
    public final u12 h;
    public String i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public final HashSet n;
    public final HashSet o;
    public c22 p;

    public LottieAnimationView(Context context) {
        super(context);
        this.d = new e12(this, 1);
        this.e = new e12(this, 0);
        this.g = 0;
        this.h = new u12();
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = new HashSet();
        this.o = new HashSet();
        d(null, R.attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(c22 c22Var) {
        a22 a22Var = c22Var.d;
        u12 u12Var = this.h;
        if (a22Var != null && u12Var == getDrawable() && u12Var.a == a22Var.a) {
            return;
        }
        this.n.add(d12.a);
        this.h.d();
        a();
        c22Var.b(this.d);
        c22Var.a(this.e);
        this.p = c22Var;
    }

    public final void a() {
        c22 c22Var = this.p;
        if (c22Var != null) {
            e12 e12Var = this.d;
            synchronized (c22Var) {
                c22Var.a.remove(e12Var);
            }
            c22 c22Var2 = this.p;
            e12 e12Var2 = this.e;
            synchronized (c22Var2) {
                c22Var2.b.remove(e12Var2);
            }
        }
    }

    public final void d(AttributeSet attributeSet, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, sz2.a, i, 0);
        this.m = typedArrayObtainStyledAttributes.getBoolean(4, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(16);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(21);
        if (zHasValue && zHasValue2) {
            xw.l("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            return;
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(16, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(11);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(21)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            this.l = true;
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(14, false);
        u12 u12Var = this.h;
        if (z) {
            u12Var.b.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(19)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(19, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(18, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(20, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(6, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(5, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(8));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(13));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(15);
        float f = typedArrayObtainStyledAttributes.getFloat(15, 0.0f);
        if (zHasValue4) {
            this.n.add(d12.b);
        }
        u12Var.u(f);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(9, false);
        HashSet hashSet = (HashSet) u12Var.l.b;
        v12 v12Var = v12.a;
        boolean zAdd = z2 ? hashSet.add(v12Var) : hashSet.remove(v12Var);
        if (u12Var.a != null && zAdd) {
            u12Var.c();
        }
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(0, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(1, true));
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            u12Var.a(new ur1("**"), z12.I, new xg0(new vl3(yi1.o(getContext(), typedArrayObtainStyledAttributes.getResourceId(7, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            int i2 = typedArrayObtainStyledAttributes.getInt(17, 0);
            if (i2 >= j53.values().length) {
                i2 = 0;
            }
            setRenderMode(j53.values()[i2]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int i3 = typedArrayObtainStyledAttributes.getInt(2, 0);
            if (i3 >= j53.values().length) {
                i3 = 0;
            }
            setAsyncUpdates(om.values()[i3]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(12, false));
        if (typedArrayObtainStyledAttributes.hasValue(22)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(22, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void e() {
        this.n.add(d12.f);
        this.h.l();
    }

    public om getAsyncUpdates() {
        om omVar = this.h.L;
        return omVar != null ? omVar : om.a;
    }

    public boolean getAsyncUpdatesEnabled() {
        om omVar = this.h.L;
        if (omVar == null) {
            omVar = om.a;
        }
        return omVar == om.b;
    }

    public boolean getClipTextToBoundingBox() {
        return this.h.u;
    }

    public boolean getClipToCompositionBounds() {
        return this.h.n;
    }

    public f12 getComposition() {
        Drawable drawable = getDrawable();
        u12 u12Var = this.h;
        if (drawable == u12Var) {
            return u12Var.a;
        }
        return null;
    }

    public long getDuration() {
        f12 composition = getComposition();
        if (composition != null) {
            return (long) composition.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.h.b.h;
    }

    public String getImageAssetsFolder() {
        return this.h.h;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.h.m;
    }

    public float getMaxFrame() {
        return this.h.b.c();
    }

    public float getMinFrame() {
        return this.h.b.e();
    }

    public nr2 getPerformanceTracker() {
        f12 f12Var = this.h.a;
        if (f12Var != null) {
            return f12Var.a;
        }
        return null;
    }

    public float getProgress() {
        return this.h.b.a();
    }

    public j53 getRenderMode() {
        return this.h.w ? j53.c : j53.b;
    }

    public int getRepeatCount() {
        return this.h.b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.h.b.getRepeatMode();
    }

    public float getSpeed() {
        return this.h.b.d;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof u12) {
            boolean z = ((u12) drawable).w;
            j53 j53Var = j53.c;
            if ((z ? j53Var : j53.b) == j53Var) {
                this.h.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        u12 u12Var = this.h;
        if (drawable2 == u12Var) {
            super.invalidateDrawable(u12Var);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.l) {
            return;
        }
        this.h.l();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof c12)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c12 c12Var = (c12) parcelable;
        super.onRestoreInstanceState(c12Var.getSuperState());
        this.i = c12Var.a;
        HashSet hashSet = this.n;
        d12 d12Var = d12.a;
        if (!hashSet.contains(d12Var) && !TextUtils.isEmpty(this.i)) {
            setAnimation(this.i);
        }
        this.j = c12Var.b;
        if (!hashSet.contains(d12Var) && (i = this.j) != 0) {
            setAnimation(i);
        }
        if (!hashSet.contains(d12.b)) {
            this.h.u(c12Var.c);
        }
        if (!hashSet.contains(d12.f) && c12Var.d) {
            e();
        }
        if (!hashSet.contains(d12.e)) {
            setImageAssetsFolder(c12Var.e);
        }
        if (!hashSet.contains(d12.c)) {
            setRepeatMode(c12Var.f);
        }
        if (hashSet.contains(d12.d)) {
            return;
        }
        setRepeatCount(c12Var.g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        c12 c12Var = new c12(super.onSaveInstanceState());
        c12Var.a = this.i;
        c12Var.b = this.j;
        u12 u12Var = this.h;
        e22 e22Var = u12Var.b;
        e22 e22Var2 = u12Var.b;
        c12Var.c = e22Var.a();
        if (u12Var.isVisible()) {
            z = e22Var2.m;
        } else {
            int i = u12Var.R;
            z = i == 2 || i == 3;
        }
        c12Var.d = z;
        c12Var.e = u12Var.h;
        c12Var.f = e22Var2.getRepeatMode();
        c12Var.g = e22Var2.getRepeatCount();
        return c12Var;
    }

    public void setAnimation(final int i) {
        c22 c22VarA;
        this.j = i;
        final String str = null;
        this.i = null;
        if (isInEditMode()) {
            c22VarA = new c22(new Callable() { // from class: b12
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    LottieAnimationView lottieAnimationView = this.a;
                    boolean z = lottieAnimationView.m;
                    int i2 = i;
                    if (!z) {
                        return k12.f(i2, lottieAnimationView.getContext(), null);
                    }
                    Context context = lottieAnimationView.getContext();
                    return k12.f(i2, context, k12.k(context, i2));
                }
            }, true);
        } else if (this.m) {
            Context context = getContext();
            final String strK = k12.k(context, i);
            final WeakReference weakReference = new WeakReference(context);
            final Context applicationContext = context.getApplicationContext();
            c22VarA = k12.a(strK, new Callable() { // from class: j12
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        context2 = applicationContext;
                    }
                    return k12.f(i, context2, strK);
                }
            }, null);
        } else {
            Context context2 = getContext();
            HashMap map = k12.a;
            final WeakReference weakReference2 = new WeakReference(context2);
            final Context applicationContext2 = context2.getApplicationContext();
            c22VarA = k12.a(null, new Callable() { // from class: j12
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context22 = (Context) weakReference2.get();
                    if (context22 == null) {
                        context22 = applicationContext2;
                    }
                    return k12.f(i, context22, str);
                }
            }, null);
        }
        setCompositionTask(c22VarA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        setCompositionTask(k12.a(null, new oa0(3, byteArrayInputStream), new d5(26, byteArrayInputStream)));
    }

    public void setAnimationFromUrl(String str) {
        c22 c22VarA;
        int i = 0;
        String str2 = null;
        if (this.m) {
            Context context = getContext();
            HashMap map = k12.a;
            String strP = s82.p("url_", str);
            c22VarA = k12.a(strP, new h12(context, str, strP, i), null);
        } else {
            c22VarA = k12.a(null, new h12(getContext(), str, str2, i), null);
        }
        setCompositionTask(c22VarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.h.s = z;
    }

    public void setApplyingShadowToLayersEnabled(boolean z) {
        this.h.t = z;
    }

    public void setAsyncUpdates(om omVar) {
        this.h.L = omVar;
    }

    public void setCacheComposition(boolean z) {
        this.m = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        u12 u12Var = this.h;
        if (z != u12Var.u) {
            u12Var.u = z;
            u12Var.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z) {
        u12 u12Var = this.h;
        if (z != u12Var.n) {
            u12Var.n = z;
            da0 da0Var = u12Var.o;
            if (da0Var != null) {
                da0Var.L = z;
            }
            u12Var.invalidateSelf();
        }
    }

    public void setComposition(f12 f12Var) {
        u12 u12Var = this.h;
        u12Var.setCallback(this);
        boolean z = true;
        this.k = true;
        ArrayList arrayList = u12Var.f;
        e22 e22Var = u12Var.b;
        if (u12Var.a == f12Var) {
            z = false;
        } else {
            u12Var.K = true;
            u12Var.d();
            u12Var.a = f12Var;
            u12Var.c();
            boolean z2 = e22Var.l == null;
            e22Var.l = f12Var;
            if (z2) {
                e22Var.k(Math.max(e22Var.j, f12Var.l), Math.min(e22Var.k, f12Var.m));
            } else {
                e22Var.k((int) f12Var.l, (int) f12Var.m);
            }
            float f = e22Var.h;
            e22Var.h = 0.0f;
            e22Var.g = 0.0f;
            e22Var.j((int) f);
            e22Var.h();
            u12Var.u(e22Var.getAnimatedFraction());
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                t12 t12Var = (t12) it.next();
                if (t12Var != null) {
                    t12Var.run();
                }
                it.remove();
            }
            arrayList.clear();
            f12Var.a.a = u12Var.q;
            u12Var.e();
            Drawable.Callback callback = u12Var.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(u12Var);
            }
        }
        if (this.l) {
            u12Var.l();
        }
        this.k = false;
        if (getDrawable() != u12Var || z) {
            if (!z) {
                boolean z3 = e22Var != null ? e22Var.m : false;
                setImageDrawable(null);
                setImageDrawable(u12Var);
                if (z3) {
                    u12Var.n();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.o.iterator();
            if (it2.hasNext()) {
                throw pk4.i(it2);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        u12 u12Var = this.h;
        u12Var.k = str;
        jg jgVarI = u12Var.i();
        if (jgVarI != null) {
            jgVarI.f = str;
        }
    }

    public void setFailureListener(y12 y12Var) {
        this.f = y12Var;
    }

    public void setFallbackResource(int i) {
        this.g = i;
    }

    public void setFontAssetDelegate(a51 a51Var) {
        jg jgVar = this.h.i;
    }

    public void setFontMap(Map<String, Typeface> map) {
        u12 u12Var = this.h;
        if (map == u12Var.j) {
            return;
        }
        u12Var.j = map;
        u12Var.invalidateSelf();
    }

    public void setFrame(int i) {
        this.h.o(i);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.h.d = z;
    }

    public void setImageAssetDelegate(cj1 cj1Var) {
        s15 s15Var = this.h.g;
    }

    public void setImageAssetsFolder(String str) {
        this.h.h = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.j = 0;
        this.i = null;
        a();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.j = 0;
        this.i = null;
        a();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        this.j = 0;
        this.i = null;
        a();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.h.m = z;
    }

    public void setMaxFrame(int i) {
        this.h.p(i);
    }

    public void setMaxProgress(float f) {
        u12 u12Var = this.h;
        f12 f12Var = u12Var.a;
        if (f12Var == null) {
            u12Var.f.add(new p12(u12Var, f, 0));
            return;
        }
        e22 e22Var = u12Var.b;
        e22Var.k(e22Var.j, r92.f(f12Var.l, f12Var.m, f));
    }

    public void setMinAndMaxFrame(String str) {
        this.h.r(str);
    }

    public void setMinFrame(int i) {
        this.h.s(i);
    }

    public void setMinProgress(float f) {
        u12 u12Var = this.h;
        f12 f12Var = u12Var.a;
        if (f12Var == null) {
            u12Var.f.add(new p12(u12Var, f, 1));
        } else {
            u12Var.s((int) r92.f(f12Var.l, f12Var.m, f));
        }
    }

    public void setOutlineMasksAndMattes(boolean z) {
        u12 u12Var = this.h;
        if (u12Var.r == z) {
            return;
        }
        u12Var.r = z;
        da0 da0Var = u12Var.o;
        if (da0Var != null) {
            da0Var.q(z);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        u12 u12Var = this.h;
        u12Var.q = z;
        f12 f12Var = u12Var.a;
        if (f12Var != null) {
            f12Var.a.a = z;
        }
    }

    public void setProgress(float f) {
        this.n.add(d12.b);
        this.h.u(f);
    }

    public void setRenderMode(j53 j53Var) {
        u12 u12Var = this.h;
        u12Var.v = j53Var;
        u12Var.e();
    }

    public void setRepeatCount(int i) {
        this.n.add(d12.d);
        this.h.b.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.n.add(d12.c);
        this.h.b.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.h.e = z;
    }

    public void setSpeed(float f) {
        this.h.b.d = f;
    }

    public void setTextDelegate(wx3 wx3Var) {
        this.h.getClass();
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.h.b.n = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void unscheduleDrawable(android.graphics.drawable.Drawable r5) {
        /*
            r4 = this;
            boolean r0 = r4.k
            r1 = 0
            if (r0 != 0) goto L19
            u12 r2 = r4.h
            if (r5 != r2) goto L19
            e22 r3 = r2.b
            if (r3 != 0) goto Lf
            r3 = r1
            goto L11
        Lf:
            boolean r3 = r3.m
        L11:
            if (r3 == 0) goto L19
            r4.l = r1
            r2.k()
            goto L2e
        L19:
            if (r0 != 0) goto L2e
            boolean r0 = r5 instanceof defpackage.u12
            if (r0 == 0) goto L2e
            r0 = r5
            u12 r0 = (defpackage.u12) r0
            e22 r2 = r0.b
            if (r2 != 0) goto L27
            goto L29
        L27:
            boolean r1 = r2.m
        L29:
            if (r1 == 0) goto L2e
            r0.k()
        L2e:
            super.unscheduleDrawable(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieAnimationView.unscheduleDrawable(android.graphics.drawable.Drawable):void");
    }

    public void setMaxFrame(String str) {
        this.h.q(str);
    }

    public void setMinFrame(String str) {
        this.h.t(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new e12(this, 1);
        this.e = new e12(this, 0);
        this.g = 0;
        this.h = new u12();
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = new HashSet();
        this.o = new HashSet();
        d(attributeSet, R.attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new e12(this, 1);
        this.e = new e12(this, 0);
        this.g = 0;
        this.h = new u12();
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = new HashSet();
        this.o = new HashSet();
        d(attributeSet, i);
    }

    public void setAnimation(String str) {
        c22 c22VarA;
        this.i = str;
        this.j = 0;
        int i = 1;
        if (isInEditMode()) {
            c22VarA = new c22(new pa0(2, this, str), true);
        } else {
            String str2 = null;
            if (this.m) {
                Context context = getContext();
                HashMap map = k12.a;
                String strP = s82.p("asset_", str);
                c22VarA = k12.a(strP, new h12(context.getApplicationContext(), str, strP, i), null);
            } else {
                Context context2 = getContext();
                HashMap map2 = k12.a;
                c22VarA = k12.a(null, new h12(context2.getApplicationContext(), str, str2, i), null);
            }
        }
        setCompositionTask(c22VarA);
    }
}
