package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tombayley.outputchooser.OpOutputChooserLayout;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nj2 extends BaseAdapter {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public nj2(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                pj2[] mItems = ((OpOutputChooserLayout) obj).getMItems();
                if (mItems != null) {
                    return mItems.length;
                }
                return 0;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                pj2[] mItems = ((OpOutputChooserLayout) obj).getMItems();
                mItems.getClass();
                return mItems[i];
            default:
                Object obj2 = ((ArrayList) obj).get(i);
                obj2.getClass();
                return (lp3) obj2;
        }
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        switch (this.a) {
            case 0:
                return 0L;
            default:
                return i;
        }
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        int i2 = this.a;
        Object obj = this.b;
        viewGroup.getClass();
        switch (i2) {
            case 0:
                OpOutputChooserLayout opOutputChooserLayout = (OpOutputChooserLayout) obj;
                pj2[] mItems = opOutputChooserLayout.getMItems();
                mItems.getClass();
                pj2 pj2Var = mItems[i];
                if (view == null) {
                    view = LayoutInflater.from(opOutputChooserLayout.getContext()).inflate(R.layout.output_chooser_item, viewGroup, false);
                }
                view.getClass();
                view.setVisibility(opOutputChooserLayout.getMItemsVisible() ? 0 : 4);
                view.setOnClickListener(new o4(12, opOutputChooserLayout, pj2Var));
                AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(android.R.id.icon);
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(android.R.id.icon2);
                TextView textView = (TextView) view.findViewById(android.R.id.title);
                TextView textView2 = (TextView) view.findViewById(android.R.id.summary);
                Drawable drawable = pj2Var.c;
                if (drawable != null) {
                    appCompatImageView.setImageDrawable(drawable);
                } else {
                    appCompatImageView.setImageResource(pj2Var.d);
                }
                boolean zIsEmpty = TextUtils.isEmpty(pj2Var.f);
                int i3 = zIsEmpty ? 2 : 1;
                textView.setText(pj2Var.e);
                textView.setMaxLines(i3);
                textView2.setVisibility(!zIsEmpty ? 0 : 8);
                textView2.setText(zIsEmpty ? null : pj2Var.f);
                if (opOutputChooserLayout.getMCallback() != null) {
                    oj2 mCallback = opOutputChooserLayout.getMCallback();
                    mCallback.getClass();
                    appCompatImageView.setImageTintList(ColorStateList.valueOf(((mj2) mCallback).x));
                    appCompatImageView2.setImageTintList(ColorStateList.valueOf(opOutputChooserLayout.l));
                    oj2 mCallback2 = opOutputChooserLayout.getMCallback();
                    mCallback2.getClass();
                    textView.setTextColor(((mj2) mCallback2).y);
                    oj2 mCallback3 = opOutputChooserLayout.getMCallback();
                    mCallback3.getClass();
                    textView2.setTextColor(((mj2) mCallback3).z);
                }
                if (pj2Var.g) {
                    appCompatImageView2.setImageResource(R.drawable.ic_output_chooser_check);
                    appCompatImageView2.setVisibility(0);
                    appCompatImageView2.setClickable(false);
                } else {
                    appCompatImageView2.setVisibility(4);
                }
                return view;
            default:
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.spinner_item, (ViewGroup) null, false);
                int i4 = R.id.icon;
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) jg0.l(viewInflate, R.id.icon);
                if (appCompatImageView3 != null) {
                    i4 = R.id.text;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate, R.id.text);
                    if (appCompatTextView != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                        Object obj2 = ((ArrayList) obj).get(i);
                        obj2.getClass();
                        lp3 lp3Var = (lp3) obj2;
                        appCompatTextView.setText(lp3Var.a);
                        appCompatImageView3.setImageDrawable(lp3Var.b);
                        constraintLayout.getClass();
                        return constraintLayout;
                    }
                }
                ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i4)));
                return null;
        }
    }

    public nj2(OpOutputChooserLayout opOutputChooserLayout) {
        this.b = opOutputChooserLayout;
    }
}
