package data.scripts;

import com.fs.starfarer.api.BaseModPlugin;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.CampaignEventListener;
import com.fs.starfarer.api.campaign.SectorAPI;

import data.scripts.plugins.DynamicAsteroidsCombatPlugin;

import java.util.ArrayList;
import java.util.List;

/**
 * Mod plugin Dynamic Asteroids.
 *
 * Задачи:
 * 1) Язык: прочитать "language" из data/config/dynamic_asteroids_settings.json до первого боя.
 * 2) Миграция сейвов: убрать из сектора персистентные экземпляры
 *    DynamicAsteroidsCombatPlugin$DerelictRecoveryCampaignListener, которые старые версии мода
 *    (до 2.1.0-fix2) писали в campaign.xml. После этой очистки мод можно выключать в середине игры
 *    без "CannotResolveClassException".
 *
 * Класс обязан лежать внутри jars/DynamicAsteroids.jar и быть указан в mod_info.json ("modPlugin").
 */
public class DynamicAsteroidsModPlugin extends BaseModPlugin {

    private static final String LISTENER_CLASS = "data.scripts.plugins.DynamicAsteroidsCombatPlugin$DerelictRecoveryCampaignListener";

    @Override
    public void onApplicationLoad() {
        try {
            DynamicAsteroidsCombatPlugin.applyLanguageSetting();
        } catch (Throwable t) {
            // не даём сбою статической инициализации уронить запуск игры
        }
    }

    @Override
    public void onGameLoad(boolean newGame) {
        try {
            DynamicAsteroidsCombatPlugin.applyLanguageSetting();
        } catch (Throwable t) {
        }
        removeLegacyListeners();
    }

    /**
     * Удаляет из текущего сектора все персистентные копии нашего слушателя (и его transient-копии).
     * Безопасно: снимается только подписка на события, данные мода в сейве отсутствуют,
     * очередь доставки остовов хранится в MemoryAPI обычными строками.
     */
    private void removeLegacyListeners() {
        try {
            SectorAPI sector = Global.getSector();
            if (sector == null) return;

            int removed = 0;
            List<CampaignEventListener> all = new ArrayList<CampaignEventListener>(sector.getAllListeners());
            for (CampaignEventListener listener : all) {
                if (listener == null) continue;
                if (LISTENER_CLASS.equals(listener.getClass().getName())) {
                    try {
                        sector.removeListener(listener);
                        removed++;
                    } catch (Throwable ignored) {
                    }
                }
            }

            try {
                sector.removeTransientScriptsOfClass(Class.forName(LISTENER_CLASS));
            } catch (Throwable ignored) {
            }

            if (removed > 0) {
                Global.getLogger(DynamicAsteroidsModPlugin.class).info(
                        "Dynamic Asteroids: removed " + removed + " legacy persisted listener(s) from the save (save is now mod-removable).");
            }
        } catch (Throwable t) {
            Global.getLogger(DynamicAsteroidsModPlugin.class).warn(
                    "Dynamic Asteroids: legacy listener cleanup failed (non-fatal): " + t.getMessage());
        }
    }
}
