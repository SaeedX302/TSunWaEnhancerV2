package com.waenhancer.licensing.customprops

import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

object CustomAbProps {
    const val ENABLED_KEY = "custom_ab_props_enabled"
    const val PREF_KEY = "custom_ab_props"

    enum class Type { BOOLEAN, INTEGER, FLOAT, STRING, JSON, LIST }
    enum class ListItemType { STRING, INTEGER, FLOAT, BOOLEAN }

    data class Entry(
        val id: Int,
        val type: Type,
        val value: String,
        val note: String,
        val listItemType: ListItemType
    )

    fun encode(entries: List<Entry>): String {
        val array = JSONArray()
        entries.forEach { entry ->
            array.put(JSONObject()
                .put("id", entry.id)
                .put("type", entry.type.name)
                .put("value", entry.value)
                .put("note", entry.note)
                .put("listItemType", entry.listItemType.name))
        }
        return array.toString()
    }

    fun decode(raw: String?): List<Entry> {
        if (raw.isNullOrBlank()) return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            List(array.length()) { index ->
                val o = array.getJSONObject(index)
                Entry(
                    id = o.getInt("id"),
                    type = Type.valueOf(o.optString("type", Type.STRING.name)),
                    value = o.optString("value", ""),
                    note = o.optString("note", ""),
                    listItemType = ListItemType.valueOf(o.optString("listItemType", ListItemType.STRING.name))
                )
            }
        }.getOrDefault(emptyList())
    }
}

object CustomAbPropsRuntime {
    @JvmStatic
    fun loadInto(
        prefs: SharedPreferences,
        booleans: MutableMap<Int, Boolean>,
        integers: MutableMap<Int, Int>,
        floats: MutableMap<Int, Float>,
        strings: MutableMap<Int, String>
    ): Boolean {
        if (!prefs.getBoolean(CustomAbProps.ENABLED_KEY, false)) return false
        val entries = CustomAbProps.decode(prefs.getString(CustomAbProps.PREF_KEY, ""))
        if (entries.isEmpty()) return false
        for (entry in entries) {
            when (entry.type) {
                CustomAbProps.Type.BOOLEAN -> entry.value.toBooleanStrictOrNull()?.let { booleans[entry.id] = it }
                CustomAbProps.Type.INTEGER -> entry.value.toIntOrNull()?.let { integers[entry.id] = it }
                CustomAbProps.Type.FLOAT -> entry.value.toFloatOrNull()?.let { floats[entry.id] = it }
                else -> strings[entry.id] = entry.value
            }
        }
        return true
    }
}
