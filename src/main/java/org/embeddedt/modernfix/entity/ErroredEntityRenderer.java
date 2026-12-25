package org.embeddedt.modernfix.entity;

import com.mojang.blaze3d.vertex.PoseStack;
//? if <26.1 {
/*import net.minecraft.client.renderer.MultiBufferSource;
*///?} elif >=26.1 {
import net.minecraft.client.renderer.SubmitNodeCollector;
//?}
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
//? if <26.1 {
/*import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
*///?} elif >=26.1 {
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
//?}
import net.minecraft.world.entity.Entity;

//? if <26.1 {
/*public class ErroredEntityRenderer<T extends Entity> extends EntityRenderer<T> {
*///?} elif >=26.1 {
public class ErroredEntityRenderer<T extends Entity> extends EntityRenderer<T, EntityRenderState> {
//?}
    public ErroredEntityRenderer(EntityRendererProvider.Context arg) {
        super(arg);
    //? if <26.1 {
    /*}

    @Override
    public Identifier getTextureLocation(T entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    *///?}
    }

    @Override
    //? if <26.3 {
    public boolean shouldRender(T livingEntity, Frustum camera, double camX, double camY, double camZ) {
    //?} elif >=26.3 {
    /*public boolean shouldRender(T livingEntity, Frustum camera, double camX, double camY, double camZ, float partialTick) {
    *///?}
        return false;
    }

    @Override
    //? if <26.1 {
    /*public void render(T entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
    *///?} elif >=26.1 {
    public EntityRenderState createRenderState() {
        return null;
    }

    @Override
    public void submit(EntityRenderState renderState, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState cameraRenderState) {
    //?}
    }
}
