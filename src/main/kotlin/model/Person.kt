package model

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class RangeRegulator(
    initialValue: Int?,
    private val minValue: Int,
    private val maxValue: Int,
): ReadWriteProperty<Any?, Int?> {
    private var fieldData = initialValue

    override fun getValue(thisRef: Any?, property: KProperty<*>): Int? {
        return fieldData
    }

    override fun setValue(thisRef: Any?, property: KProperty<*>, value: Int?) {
        if (value in minValue..maxValue) {
            fieldData = value
            return
        }
        throw Error("invalid: $value, min: $minValue, max: $maxValue")
    }
}

open class Person(private val name: String) {
    var age: Int? by RangeRegulator(initialValue = null, minValue = 0, maxValue = 100)

    open var city: String? = null
        get() = field
        set(value) { field = "CITY: $value" }

    override fun toString(): String {
        return "$name, $age, $city"
    }
}

class Manager(managerName: String) : Person(managerName) {
    override var city: String? = null
        get() = field
        set(value) { field = "CITY MANAGER: $value" }
}