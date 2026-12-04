import { mutation, query } from "./_generated/server";
import { v } from "convex/values";

export const upsertState = mutation({
  args: {
    deviceId: v.string(),
    key: v.string(),
    valueJson: v.string(),
  },
  handler: async (ctx, args) => {
    const existing = await ctx.db
      .query("user_state")
      .withIndex("by_device_key", (q) =>
        q.eq("deviceId", args.deviceId).eq("key", args.key)
      )
      .first();

    const now = Date.now();
    if (existing) {
      await ctx.db.patch(existing._id, {
        valueJson: args.valueJson,
        updatedAt: now,
      });
      return existing._id;
    } else {
      return await ctx.db.insert("user_state", {
        deviceId: args.deviceId,
        key: args.key,
        valueJson: args.valueJson,
        updatedAt: now,
      });
    }
  },
});

export const getState = query({
  args: {
    deviceId: v.string(),
    key: v.string(),
  },
  handler: async (ctx, args) => {
    return await ctx.db
      .query("user_state")
      .withIndex("by_device_key", (q) =>
        q.eq("deviceId", args.deviceId).eq("key", args.key)
      )
      .first();
  },
});
