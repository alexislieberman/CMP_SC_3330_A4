package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;

/**
 * Abstract Factory pattern: each realm factory creates a matching family of
 * objects (a courier and a seal) for that realm.
 */
public interface RealmFactory {
    Creature createCourier();

    PackageSeal createSeal();
}
