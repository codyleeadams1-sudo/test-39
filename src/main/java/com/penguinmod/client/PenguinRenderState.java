package com.penguinmod.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;

/** Render state for the penguin. */
public class PenguinRenderState extends LivingEntityRenderState {
    /** Tamed penguins use the tamed model and texture. */
    public boolean tamed;
    /** The item in a tamed penguin's mouth slot, ready to be drawn. */
    public final ItemStackRenderState mouthItem = new ItemStackRenderState();
    /** Blocks are drawn bigger than flat items and tools. */
    public boolean mouthIsBlock;
    /** True while the penguin carries a cod in its beak (just before it eats it). */
    public boolean holdingCod;
    /** Belly-sliding on ice. */
    public boolean sliding;
    /** Sitting (tamed penguin told to stay). */
    public boolean sitting;
    /** Swimming (deep enough in water): body lies flat and paddles. */
    public boolean swimming;
}
