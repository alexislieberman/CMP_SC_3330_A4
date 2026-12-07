package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;

/** A small digging courier that serves the Underground Market. */
public class TunnelMole extends Creature {
    public TunnelMole() {
        super("Grumble the Tunnel Mole", 30, RealmType.UNDERGROUND);
    }
}
