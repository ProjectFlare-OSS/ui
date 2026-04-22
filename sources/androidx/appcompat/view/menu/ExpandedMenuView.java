package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.b82;
import defpackage.jo2;
import defpackage.q82;
import defpackage.x72;
import defpackage.y72;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements x72, q82, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public y72 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        jo2 jo2VarV = jo2.v(i, 0, context, attributeSet, b);
        TypedArray typedArray = (TypedArray) jo2VarV.b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(jo2VarV.q(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(jo2VarV.q(1));
        }
        jo2VarV.A();
    }

    @Override // defpackage.x72
    public final boolean a(b82 b82Var) {
        return this.a.q(b82Var, null, 0);
    }

    @Override // defpackage.q82
    public final void b(y72 y72Var) {
        this.a = y72Var;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((b82) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }
}
