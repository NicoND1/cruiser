package net.skydiverlabs.cruiser.controller;

import io.micronaut.core.bind.annotation.Bindable;
import org.jetbrains.annotations.NotNull;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author Nico_ND1
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.PARAMETER)
@Bindable
public @interface Resolved {
    @NotNull Class<? extends FindService<?>> value();
}
