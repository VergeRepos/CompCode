-- OpenOS Component API
local computer = {}

function computer.address()
    return _ENV._HOST_ADDRESS
end

function computer.tmpAddress()
    return _ENV._TMP_ADDRESS
end

function computer.pullSignal(timeout)
    return _ENV._PULL_SIGNAL(timeout)
end

function computer.pushSignal(name, ...)
    return _ENV._PUSH_SIGNAL(name, ...)
end

function computer.getBootAddress()
    return _ENV._BOOT_ADDRESS
end

function computer.setBootAddress(address)
    _ENV._BOOT_ADDRESS = address
end

function computer.users()
    return _ENV._USERS
end

function computer.addUser(name)
    table.insert(_ENV._USERS, name)
end

function computer.removeUser(name)
    for i, v in ipairs(_ENV._USERS) do
        if v == name then
            table.remove(_ENV._USERS, i)
            return
        end
    end
end

function computer.getDeviceInfo()
    return _ENV._DEVICE_INFO
end

function computer.setDeviceInfo(info)
    _ENV._DEVICE_INFO = info
end

return computer