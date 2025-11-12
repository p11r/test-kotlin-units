package de.binaerraum

import eu.sirotin.kotunil.base.A
import eu.sirotin.kotunil.base.K
import eu.sirotin.kotunil.base.cm
import eu.sirotin.kotunil.base.kg
import eu.sirotin.kotunil.base.km
import eu.sirotin.kotunil.base.m
import eu.sirotin.kotunil.base.ms
import eu.sirotin.kotunil.base.s
import eu.sirotin.kotunil.derived.F
import eu.sirotin.kotunil.derived.Hz
import eu.sirotin.kotunil.derived.N
import eu.sirotin.kotunil.derived.kiloohm
import eu.sirotin.kotunil.specialunits.celsius
import eu.sirotin.kotunil.specialunits.g
import eu.sirotin.kotunil.specialunits.h
import eu.sirotin.kotunil.specialunits.min

private fun section(title: String) {
    println("\n=== $title ===")
}

fun main() {
    section("Länge")
    demoLength()
    section("Fläche & Volumen")
    demoAreaVolume()
    section("Masse & Zeit")
    demoMassTime()
    section("Geschwindigkeit & Beschleunigung")
    demoSpeedAcceleration()
    section("Kraft & Druck")
    demoForcePressure()
    section("Energie & Leistung")
    demoEnergyPower()
    section("Elektrizität: Ladung, Strom, Spannung, Widerstand")
    demoElectric()
    section("Temperatur")
    demoTemperature()
    section("Frequenz")
    demoFrequency()
}

private fun demoLength() {
    val trip = 3.km.plus(750.m).plus(1200.cm)
    println("Strecke: $trip")
    val marathon = 42.km.plus(195.m)
    println("Marathon: $marathon")
}

private fun demoAreaVolume() {
    val area = 12.m.times(8.m)
    println("Fläche: $area")
    val volume = 2.m.times(3.m).times(4.m)
    println("Volumen: $volume")
    val pool = 25.m.times(10.m).times(2.m)
    println("Pool-Volumen: $pool")
}

private fun demoMassTime() {
    val mass = 80.kg.plus(500.g)
    println("Masse: $mass")
    val duration = 1.h.plus(30.min).plus(45.s).plus(1200.ms)
    println("Dauer: $duration")
}

private fun demoSpeedAcceleration() {
    val distance = 100.km
    val time = 2.h
    val speed = distance.div(time)
    println("Geschwindigkeit: $speed")
    val accel = 10.m.div(1.s.times(1.s))
    println("Beschleunigung: $accel")
}

private fun demoForcePressure() {
    val mass = 70.kg
    val g = 9.80665.m.div(1.s.times(1.s))
    val force = mass.times(g)
    println("Kraft (Gewicht): $force")
    val area = 0.01.m.times(0.01.m)
    val pressure = force.div(area)
    println("Druck: $pressure")
}

private fun demoEnergyPower() {
    try {
        val force = 10.N
        val distance = 5.m
        val work = force.div(distance)
        println("Arbeit/Energie: $work")
        val time = 10.s
        val power = work.div(time)
        println("Leistung: $power")
    } catch (t: Throwable) {
        println("[WARN] Energy/Power demo skipped: ${t.message}")
    }
}

private fun demoElectric() {
    try {
        val current = 2.A
        val time = 30.s
        val charge = current.times(time)
        println("Ladung: $charge")
        val resistance = 10.kiloohm
        val voltage = current.times(resistance)
        println("Spannung: $voltage")
        val power = voltage.times(current)
        println("Leistung: $power")
    } catch (t: Throwable) {
        println("[WARN] Electric demo skipped: ${t.message}")
    }
}

private fun demoTemperature() {
    try {
        val tK = 293.15.K
        println("Temperatur K: $tK")
        val tC = 20.0.celsius
        println("Temperatur °C: $tC")
        val tF = 68.0.F
        println("Temperatur °F: $tF")
    } catch (t: Throwable) {
        println("[WARN] Temperature demo skipped: ${t.message}")
    }
}

private fun demoFrequency() {
    try {
        val f = 440.Hz
        println("Kammerton A: $f")
        val period = 1.s.div(f)
        println("Periode: $period")
    } catch (t: Throwable) {
        println("[WARN] Frequency demo skipped: ${t.message}")
    }
}
