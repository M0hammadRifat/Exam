import { defineSchema, defineTable } from "convex/server";
import { v } from "convex/values";

export default defineSchema({
  user_state: defineTable({
    deviceId: v.string(),
    key: v.string(),
    valueJson: v.string(),
    updatedAt: v.number(),
  }).index("by_device_key", ["deviceId", "key"]),
});
