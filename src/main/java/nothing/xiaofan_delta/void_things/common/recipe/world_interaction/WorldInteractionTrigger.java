package nothing.xiaofan_delta.void_things.common.recipe.world_interaction;

import com.google.gson.JsonSyntaxException;

/**
 * 世界交互的触发方式. 数据包中使用 {@link #getId()} 对应的字符串.
 */
public enum WorldInteractionTrigger {
	LEFT_CLICK("left_click"),
	RIGHT_CLICK("right_click");

	private final String id;

	WorldInteractionTrigger(String id) {
		this.id = id;
	}

	public String getId() {
		return id;
	}

	public static WorldInteractionTrigger fromId(String id) {
		for (WorldInteractionTrigger trigger : values()) {
			if (trigger.id.equals(id)) {
				return trigger;
			}
		}
		throw new JsonSyntaxException("Unknown world interaction trigger: " + id);
	}
}
