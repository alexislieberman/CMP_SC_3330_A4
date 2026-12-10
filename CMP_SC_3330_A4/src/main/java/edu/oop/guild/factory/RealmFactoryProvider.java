package edu.oop.guild.factory;

import edu.oop.guild.model.RealmType;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * Chooses the correct realm factory for a destination realm.
 * Adding a new realm only requires registering its factory here.
 */
public class RealmFactoryProvider {
    private static final Map<RealmType, Supplier<RealmFactory>> FACTORIES = new EnumMap<>(RealmType.class);

    static {
        FACTORIES.put(RealmType.SKY, SkyRealmFactory::new);
        FACTORIES.put(RealmType.UNDERGROUND, UndergroundRealmFactory::new);
    }

    public RealmFactory forRealm(RealmType realm) {
        Objects.requireNonNull(realm, "realm must not be null");
        return FACTORIES.get(realm).get();
    }
}
