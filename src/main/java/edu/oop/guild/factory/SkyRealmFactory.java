package edu.oop.guild.factory;

import edu.oop.guild.creature.CloudDragon;
import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.seal.SkyRibbonSeal;

/** Creates the Sky Kingdom family: a Cloud Dragon and a Sky Ribbon Seal. */
public class SkyRealmFactory implements RealmFactory {
    @Override
    public Creature createCourier() {
        return new CloudDragon();
    }

    @Override
    public PackageSeal createSeal() {
        return new SkyRibbonSeal();
    }
}
