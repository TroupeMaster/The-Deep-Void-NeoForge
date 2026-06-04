
package net.mcreator.thedeepvoid.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;

import net.mcreator.thedeepvoid.procedures.WingsDownOnKeyReleasedProcedure;
import net.mcreator.thedeepvoid.procedures.WingsDownOnKeyPressedProcedure;
import net.mcreator.thedeepvoid.TheDeepVoidMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record WingsDownMessage(int eventType, int pressedms) implements CustomPacketPayload {
	public static final Type<WingsDownMessage> TYPE = new Type<>(new ResourceLocation(TheDeepVoidMod.MODID, "key_wings_down"));
	public static final StreamCodec<RegistryFriendlyByteBuf, WingsDownMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, WingsDownMessage message) -> {
		buffer.writeInt(message.eventType);
		buffer.writeInt(message.pressedms);
	}, (RegistryFriendlyByteBuf buffer) -> new WingsDownMessage(buffer.readInt(), buffer.readInt()));

	@Override
	public Type<WingsDownMessage> type() {
		return TYPE;
	}

	public static void handleData(final WingsDownMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> {
				pressAction(context.player(), message.eventType, message.pressedms);
			}).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void pressAction(Player entity, int type, int pressedms) {
		Level world = entity.level();
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(entity.blockPosition()))
			return;
		if (type == 0) {

			WingsDownOnKeyPressedProcedure.execute(entity);
		}
		if (type == 1) {

			WingsDownOnKeyReleasedProcedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		TheDeepVoidMod.addNetworkMessage(WingsDownMessage.TYPE, WingsDownMessage.STREAM_CODEC, WingsDownMessage::handleData);
	}
}
