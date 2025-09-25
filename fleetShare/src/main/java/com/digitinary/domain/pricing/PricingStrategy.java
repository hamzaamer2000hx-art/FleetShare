package com.digitinary.domain.pricing;

import com.digitinary.domain.common.Distance;
import com.digitinary.domain.common.Money;
import com.digitinary.domain.trip.Trip;
import com.digitinary.domain.user.MembershipTier;

import java.time.Duration;

public interface PricingStrategy {
    Money price(Duration duration, Distance distance, MembershipTier tier);

}
