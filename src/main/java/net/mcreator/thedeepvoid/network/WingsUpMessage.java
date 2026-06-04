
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

import net.mcreator.thedeepvoid.procedures.WingsUpOnKeyReleasedProcedure;
import net.mcreator.thedeepvoid.procedures.WingsUpOnKeyPressedProcedure;
import net.mcreator.thedeepvoid.TheDeepVoidMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record WingsUpMessage(int eventType, int pressedms) implements CustomPacketPayload {
	public static final Type<WingsUpMessage> TYPE = new Type<>(new ResourceLocation(TheDeepVoidMod.MODID, "key_wings_up"));
	public static final StreamCodec<RegistryFriendlyByteBuf, WingsUpMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, WingsUpMessage message) -> {
		buffer.writeInt(message.eventType);
		buffer.writeInt(message.pressedms);
	}, (RegistryFriendlyByteBuf buffer) -> new WingsUpMessage(buffer.readInt(), buffer.readInt()));

	@Override
	public Type<WingsUpMessage> type() {
		return TYPE;
	}

	public static void handleData(final WingsUpMessage message, final IPayloadContext context) {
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

			WingsUpOnKeyPressedProcedure.execute(entity);
		}
		if (type == 1) {

			WingsUpOnKeyReleasedProcedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		TheDeepVoidMod.addNetworkMessage(WingsUpMessage.TYPE, WingsUpMessage.STREAM_CODEC, WingsUpMessage::handleData);
	}
}
