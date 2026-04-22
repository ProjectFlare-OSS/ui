package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.Topic;
import android.content.Context;
import android.net.http.CallbackException;
import android.net.http.HttpEngine;
import android.net.http.HttpException;
import android.net.http.InlineExecutionProhibitedException;
import android.net.http.NetworkException;
import android.net.http.QuicException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class wf {
    public static /* bridge */ /* synthetic */ boolean B(Exception exc) {
        return exc instanceof NetworkException;
    }

    public static /* bridge */ /* synthetic */ boolean C(Exception exc) {
        return exc instanceof CallbackException;
    }

    public static /* bridge */ /* synthetic */ boolean D(Exception exc) {
        return exc instanceof HttpException;
    }

    public static /* synthetic */ GetTopicsRequest.Builder g() {
        return new GetTopicsRequest.Builder();
    }

    public static /* bridge */ /* synthetic */ Topic k(Object obj) {
        return (Topic) obj;
    }

    public static /* bridge */ /* synthetic */ CallbackException l(Exception exc) {
        return (CallbackException) exc;
    }

    public static /* synthetic */ HttpEngine.Builder n(Context context) {
        return new HttpEngine.Builder(context);
    }

    public static /* bridge */ /* synthetic */ HttpException o(Exception exc) {
        return (HttpException) exc;
    }

    public static /* bridge */ /* synthetic */ NetworkException p(Exception exc) {
        return (NetworkException) exc;
    }

    public static /* bridge */ /* synthetic */ QuicException q(Exception exc) {
        return (QuicException) exc;
    }

    public static /* bridge */ /* synthetic */ boolean v(Exception exc) {
        return exc instanceof InlineExecutionProhibitedException;
    }

    public static /* bridge */ /* synthetic */ boolean z(Exception exc) {
        return exc instanceof QuicException;
    }
}
