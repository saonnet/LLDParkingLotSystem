package com.saonnet.lld.model;

/**
 * Order in which enum constants are declared matter
 * as we're using Size.values() to find most fitting
 * parking spot for a vehicle.
 *
 * Additionally, ordinal values should follow this logic:
 * SMALL < MEDIUM < LARGE
 */
public enum Size {
    SMALL,
    MEDIUM,
    LARGE
}
