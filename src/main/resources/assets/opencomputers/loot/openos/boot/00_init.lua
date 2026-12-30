-- OpenOS Init Script
-- Bootstraps the OpenComputers environment

local event = require("event")
local component = require("component")
local computer = require("computer")

local bootAddress = computer.getBootAddress()
if not bootAddress then
    error("No boot device found")
end

-- Mount boot filesystem
local bootfs = component.invoke(bootAddress, "mount", "/boot")

-- Load and run init
local ok, err = pcall(function()
    if bootfs then
        local init = bootfs.open("/init.lua")
        if init then
            local code = bootfs.read(init)
            bootfs.close(init)
            assert(load(code, "=init"))()
        else
            error("No /init.lua on boot device")
        end
    else
        error("Failed to mount boot device")
    end
end)

if not ok then
    computer.pushSignal("boot_failed", err)
end