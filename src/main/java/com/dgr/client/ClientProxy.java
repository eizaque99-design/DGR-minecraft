package com.dgr.client;

import com.dgr.CommonProxy;
import com.dgr.EntityBartender;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

public class ClientProxy extends CommonProxy {
    @Override
    public void preInit() {
        RenderingRegistry.registerEntityRenderingHandler(EntityBartender.class, RenderBartender::new);
    }
}
