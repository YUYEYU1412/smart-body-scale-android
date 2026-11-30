package com.example.dianzicheng.domain

/**
 * 体脂秤/体重秤支持的型号与协议分类枚举。
 *
 * 允许用户在界面上显式手动选择自己的秤型号，同时支持默认的“自动识别 (全品牌兼容)”。
 *
 * @property id             唯一标识符，用于持久化存储到 DataStore
 * @property displayName    在界面上呈现的友好型号全称
 * @property brand          品牌厂商名称
 * @property category       分类标签（如 "推荐", "热门品牌", "主流方案", "专有协议/Wi-Fi", "通用标准"）
 * @property description    型号与协议特性简述
 * @property wakeGuidance   针对该型号的具体唤醒与称重指引
 * @property protocolName   对应的协议名称
 */
enum class ScaleModel(
    val id: String,
    val displayName: String,
    val brand: String,
    val category: String,
    val description: String,
    val wakeGuidance: String,
    val protocolName: String
) {
    AUTO(
        id = "AUTO",
        displayName = "自动识别",
        brand = "阿福",
        category = "推荐",
        description = "自动探测并匹配阿福体脂秤协议",
        wakeGuidance = "请将秤放置于平整地面上，轻踩秤面唤醒屏幕即可",
        protocolName = "Auto-Detect"
    ),
    AFU_PROTOCOL(
        id = "AFU_PROTOCOL",
        displayName = "阿福体脂秤 (AFU 协议)",
        brand = "AFU / 沃莱",
        category = "专有协议",
        description = "AFU 0xAC 协议帧（含 0x68 基准偏移），0xFFB0 服务，需发送 0xFD 握手指令激活",
        wakeGuidance = "站上秤面唤醒，设备广播名称通常包含 AFU、WL-TZ 或 TZ-A1",
        protocolName = "AFU"
    );

    companion object {
        /**
         * 根据持久化存储的 ID 还原对应的枚举项；若为 null 或未匹配则回退到 [AUTO]。
         */
        fun fromId(id: String?): ScaleModel {
            return entries.firstOrNull { it.id.equals(id, ignoreCase = true) } ?: AUTO
        }

        /**
         * 获取所有可用的分类列表（用于 UI 分类选项卡或分组展示）。
         */
        fun categories(): List<String> {
            return listOf("推荐", "专有协议")
        }

        /**
         * 按分类分组的所有型号映射表（保持预定义分类顺序）。
         */
        fun grouped(): Map<String, List<ScaleModel>> {
            val order = categories()
            val groups = entries.groupBy { it.category }
            val sortedMap = LinkedHashMap<String, List<ScaleModel>>()
            for (cat in order) {
                groups[cat]?.let { sortedMap[cat] = it }
            }
            groups.forEach { (k, v) ->
                if (!sortedMap.containsKey(k)) sortedMap[k] = v
            }
            return sortedMap
        }
    }
}
