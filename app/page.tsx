"use client"

import { useState, useEffect } from "react"
import { Button } from "@/components/ui/button"
import { Card } from "@/components/ui/card"
import { Badge } from "@/components/ui/badge"
import { Lightbulb, Thermometer, Camera, Power, PowerOff, Shield, Home } from "lucide-react"

interface Device {
  id: string
  type: string
  manufacturer: string
  status: string
}

const API_URL = "http://localhost:8080/api/devices"

export default function SmartHomeDashboard() {
  const [devices, setDevices] = useState<Device[]>([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    fetchDevices()
  }, [])

  const fetchDevices = async () => {
    try {
      const response = await fetch(API_URL)
      const data = await response.json()
      setDevices(data)
      setLoading(false)
    } catch (error) {
      console.error("[v0] Error fetching devices:", error)
      setLoading(false)
    }
  }

  const handleDeviceAction = async (deviceId: string, action: "on" | "off") => {
    try {
      await fetch(`${API_URL}/${deviceId}/${action}`, { method: "POST" })
      fetchDevices()
    } catch (error) {
      console.error("[v0] Error controlling device:", error)
    }
  }

  const handleModeChange = async (mode: "security" | "comfort" | "all-on" | "all-off") => {
    try {
      if (mode === "all-on") {
        await fetch(`${API_URL}/all/on`, { method: "POST" })
      } else if (mode === "all-off") {
        await fetch(`${API_URL}/all/off`, { method: "POST" })
      } else {
        await fetch(`${API_URL}/mode/${mode}`, { method: "POST" })
      }
      fetchDevices()
    } catch (error) {
      console.error("[v0] Error changing mode:", error)
    }
  }

  const getDeviceIcon = (type: string) => {
    switch (type) {
      case "Light":
        return <Lightbulb className="w-6 h-6" />
      case "Thermostat":
        return <Thermometer className="w-6 h-6" />
      case "Camera":
        return <Camera className="w-6 h-6" />
      default:
        return <Power className="w-6 h-6" />
    }
  }

  const isDeviceOn = (status: string) => status.includes("ON")

  const getManufacturerColor = (manufacturer: string) => {
    switch (manufacturer) {
      case "Philips":
        return "bg-blue-500/20 text-blue-300 border-blue-500/30"
      case "Xiaomi":
        return "bg-orange-500/20 text-orange-300 border-orange-500/30"
      case "Samsung":
        return "bg-cyan-500/20 text-cyan-300 border-cyan-500/30"
      default:
        return "bg-gray-500/20 text-gray-300 border-gray-500/30"
    }
  }

  return (
    <div className="min-h-screen bg-background">
      <div className="border-b border-border/40 bg-card/50 backdrop-blur-sm">
        <div className="container mx-auto px-6 py-6">
          <div className="flex items-center justify-between">
            <div>
              <h1 className="text-3xl font-bold tracking-tight">SmartHome Control System</h1>
              <p className="text-muted-foreground mt-1">Manage your smart devices with design patterns</p>
            </div>
            <Badge variant="outline" className="px-3 py-1.5 text-sm">
              {devices.length} Devices
            </Badge>
          </div>
        </div>
      </div>

      <div className="container mx-auto px-6 py-8">
        <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-4 mb-8">
          <Card className="p-6 bg-card/80 backdrop-blur border-border/40 hover:border-border transition-colors">
            <Button
              onClick={() => handleModeChange("all-on")}
              className="w-full h-full flex flex-col items-center gap-3 bg-primary/10 hover:bg-primary/20 text-foreground border border-primary/20"
              variant="outline"
            >
              <Power className="w-8 h-8 text-primary" />
              <span className="font-semibold">Turn All On</span>
            </Button>
          </Card>

          <Card className="p-6 bg-card/80 backdrop-blur border-border/40 hover:border-border transition-colors">
            <Button
              onClick={() => handleModeChange("all-off")}
              className="w-full h-full flex flex-col items-center gap-3 bg-muted hover:bg-muted/80 text-foreground"
              variant="outline"
            >
              <PowerOff className="w-8 h-8" />
              <span className="font-semibold">Turn All Off</span>
            </Button>
          </Card>

          <Card className="p-6 bg-card/80 backdrop-blur border-border/40 hover:border-border transition-colors">
            <Button
              onClick={() => handleModeChange("security")}
              className="w-full h-full flex flex-col items-center gap-3 bg-destructive/10 hover:bg-destructive/20 text-foreground border border-destructive/20"
              variant="outline"
            >
              <Shield className="w-8 h-8 text-destructive" />
              <span className="font-semibold">Security Mode</span>
            </Button>
          </Card>

          <Card className="p-6 bg-card/80 backdrop-blur border-border/40 hover:border-border transition-colors">
            <Button
              onClick={() => handleModeChange("comfort")}
              className="w-full h-full flex flex-col items-center gap-3 bg-chart-2/20 hover:bg-chart-2/30 text-foreground border border-chart-2/30"
              variant="outline"
            >
              <Home className="w-8 h-8 text-chart-2" />
              <span className="font-semibold">Comfort Mode</span>
            </Button>
          </Card>
        </div>

        <div className="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
          {loading ? (
            <div className="col-span-full text-center py-12 text-muted-foreground">Loading devices...</div>
          ) : devices.length === 0 ? (
            <div className="col-span-full text-center py-12 text-muted-foreground">
              No devices found. Make sure the backend is running on port 8080.
            </div>
          ) : (
            devices.map((device) => (
              <Card
                key={device.id}
                className={`p-6 bg-card/60 backdrop-blur border transition-all hover:border-border ${
                  isDeviceOn(device.status) ? "border-primary/40" : "border-border/40"
                }`}
              >
                <div className="flex items-start justify-between mb-4">
                  <div
                    className={`p-3 rounded-lg ${
                      isDeviceOn(device.status) ? "bg-primary/20 text-primary" : "bg-muted text-muted-foreground"
                    }`}
                  >
                    {getDeviceIcon(device.type)}
                  </div>
                  <Badge variant="outline" className={getManufacturerColor(device.manufacturer)}>
                    {device.manufacturer}
                  </Badge>
                </div>

                <h3 className="font-semibold text-lg mb-1">{device.id}</h3>
                <p className="text-sm text-muted-foreground mb-4">{device.type}</p>

                <div className="flex items-center justify-between mb-4">
                  <span className="text-sm font-medium">Status:</span>
                  <Badge
                    variant={isDeviceOn(device.status) ? "default" : "secondary"}
                    className={isDeviceOn(device.status) ? "bg-primary/20 text-primary border-primary/40" : ""}
                  >
                    {device.status}
                  </Badge>
                </div>

                <div className="flex gap-2">
                  <Button
                    onClick={() => handleDeviceAction(device.id, "on")}
                    disabled={isDeviceOn(device.status)}
                    className="flex-1"
                    size="sm"
                  >
                    <Power className="w-4 h-4 mr-1" />
                    On
                  </Button>
                  <Button
                    onClick={() => handleDeviceAction(device.id, "off")}
                    disabled={!isDeviceOn(device.status)}
                    variant="outline"
                    className="flex-1"
                    size="sm"
                  >
                    <PowerOff className="w-4 h-4 mr-1" />
                    Off
                  </Button>
                </div>
              </Card>
            ))
          )}
        </div>
      </div>
    </div>
  )
}
