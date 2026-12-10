package edu.oop.guild.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.strategy.DeliveryCostStrategy;

public class DeliveryPlanner {
	private final RealmFactory factory;
	private final DeliveryCostStrategy strategy;
	private final GuildLog log;
	private static List<DeliveryPlan> plans = new ArrayList<>();
	
	
	public DeliveryPlanner(RealmFactory factory, DeliveryCostStrategy strategy, GuildLog log) {
		this.factory = Objects.requireNonNull(factory, "factory cannot be null");
		this.strategy = Objects.requireNonNull(strategy, "strategy cannot be null");
		this.log = Objects.requireNonNull(log, "log cannot be null");
	}
	
	public DeliveryPlan plan(DeliveryRequest request) {
		Objects.requireNonNull(request, "request must not be null");

	    Creature courier = factory.createCourier(); 
	    if (!courier.canCarry(request))  //check that courier can carry the weight of package
            throw new IllegalStateException(courier.name() + " cannot carry " + request.getWeightKg() + " kg");
        
	    int price = this.strategy.estimateCoins(request);
	    
	    // this will result in: "type of package to destination with seal surrounding"
	    PackageSeal seal = factory.createSeal();
		String label = seal.apply(request.getPackageType().label()
		        + " to " + request.getDestinationRealm().displayName()); 
		
		
	    DeliveryPlan plan = new DeliveryPlan(request, courier, label, price);
	    plans.add(plan);
	    log.record(plan.summary());
	    
	    return plan;
	}
}
