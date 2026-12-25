package com.waenhancer.hooking;

import android.app.Activity;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/** Installs deferred hooks when a matching WhatsApp screen is shown. */
public final class LazyHookCoordinator {
    public enum Screen { HOME, CONVERSATION, MEDIA }

    private final Map<Screen, List<Runnable>> installers = new EnumMap<>(Screen.class);
    private final Map<Screen, List<Consumer<Activity>>> disposers = new EnumMap<>(Screen.class);
    private final Map<Screen, Boolean> installed = new EnumMap<>(Screen.class);

    public LazyHookCoordinator() {
        for (Screen screen : Screen.values()) {
            installers.put(screen, new ArrayList<>());
            disposers.put(screen, new ArrayList<>());
            installed.put(screen, false);
        }
    }

    public void register(@NonNull Screen screen, @NonNull Runnable install) {
        installers.get(screen).add(install);
    }

    public void registerDisposer(@NonNull Screen screen, @NonNull Consumer<Activity> disposer) {
        disposers.get(screen).add(disposer);
    }

    public void onActivityCreated(@NonNull Activity activity) {}

    public void onActivityResumed(@NonNull Activity activity) {
        Screen screen = screenOf(activity);
        if (Boolean.TRUE.equals(installed.get(screen))) return;
        List<Runnable> pending = installers.get(screen);
        if (pending == null || pending.isEmpty()) return;
        for (Runnable runnable : new ArrayList<>(pending)) {
            try { runnable.run(); } catch (Throwable ignored) {}
        }
        installed.put(screen, true);
    }

    public void onActivityDestroyed(@NonNull Activity activity) {
        Screen screen = screenOf(activity);
        List<Consumer<Activity>> list = disposers.get(screen);
        if (list == null) return;
        for (Consumer<Activity> disposer : list) {
            try { disposer.accept(activity); } catch (Throwable ignored) {}
        }
        installed.put(screen, false);
    }

    private static Screen screenOf(@NonNull Activity activity) {
        String name = activity.getClass().getName();
        if (name.contains("Conversation") || name.contains("Chat")) return Screen.CONVERSATION;
        if (name.contains("Status") || name.contains("Media") || name.contains("Camera")) return Screen.MEDIA;
        return Screen.HOME;
    }
}
