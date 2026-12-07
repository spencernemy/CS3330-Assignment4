package edu.oop.guild.factory;

import edu.oop.guild.model.RealmType;

public class RealmFactoryProvider {

    public RealmFactory forRealm(RealmType realmType) {
        if (realmType == null) {
            throw new NullPointerException();
        }

        if (realmType == RealmType.SKY) {
            return new SkyRealmFactory();
        }

        return new UndergroundRealmFactory();
    }
}