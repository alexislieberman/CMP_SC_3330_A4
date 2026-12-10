package edu.oop.guild.notification;
import java.util.Objects;

import edu.oop.guild.model.DeliveryPlan;

public class OwlScrollNotificationAdapter implements NotificationChannel{
	private final LegacyOwlScroll legacyScroll;
	
	public OwlScrollNotificationAdapter(LegacyOwlScroll legacyScroll) {
		this.legacyScroll = Objects.requireNonNull(legacyScroll);
	}
	
	@Override
	public String send(DeliveryPlan plan) {
		plan = Objects.requireNonNull(plan);
	    String realm = plan.getRequest().getDestinationRealm().displayName();
	    return this.legacyScroll.dispatchScroll(realm, plan.summary());
	}
}
