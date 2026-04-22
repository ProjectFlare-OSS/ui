package com.tombayley.volumepanel.service.ui.panels.extensions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tombayley.volumepanel.R;
import defpackage.ah3;
import defpackage.lb4;
import defpackage.p1;
import defpackage.um1;
import defpackage.un;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceTabLayout extends LinearLayout {
    public static final /* synthetic */ int h = 0;
    public final LayoutInflater a;
    public View b;
    public ViewGroup c;
    public ServiceTabLayoutTab d;
    public int e;
    public int f;
    public ah3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceTabLayout(Context context) {
        super(context);
        context.getClass();
        this.a = LayoutInflater.from(getContext());
        this.e = -16776961;
        this.f = -7829368;
        new un(3, this);
    }

    public final ah3 getTabClickListener() {
        return this.g;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.indicator);
        viewFindViewById.getClass();
        this.b = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tab_area);
        viewFindViewById2.getClass();
        this.c = (ViewGroup) viewFindViewById2;
    }

    public final void setPrimaryColor(int i) {
        this.e = i;
        ServiceTabLayoutTab serviceTabLayoutTab = this.d;
        if (serviceTabLayoutTab != null) {
            serviceTabLayoutTab.setColor(i);
        }
        View view = this.b;
        if (view != null) {
            view.setBackgroundColor(i);
        } else {
            um1.w("indicator");
            throw null;
        }
    }

    public final void setSecondaryColor(int i) {
        this.f = i;
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            um1.w("tabArea");
            throw null;
        }
        p1 p1Var = new p1(3, viewGroup);
        while (p1Var.hasNext()) {
            View view = (View) p1Var.next();
            if (!um1.d(view, this.d)) {
                view.getClass();
                ((ServiceTabLayoutTab) view).setColor(i);
            }
        }
    }

    public final void setSelectedTab(int i) {
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            um1.w("tabArea");
            throw null;
        }
        View childAt = viewGroup.getChildAt(i);
        childAt.getClass();
        this.d = (ServiceTabLayoutTab) childAt;
        setPrimaryColor(this.e);
        setSecondaryColor(this.f);
    }

    public final void setTabClickListener(ah3 ah3Var) {
        this.g = ah3Var;
    }

    public final void setupWithViewPager(lb4 lb4Var) {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.a = LayoutInflater.from(getContext());
        this.e = -16776961;
        this.f = -7829368;
        new un(3, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a = LayoutInflater.from(getContext());
        this.e = -16776961;
        this.f = -7829368;
        new un(3, this);
    }
}
