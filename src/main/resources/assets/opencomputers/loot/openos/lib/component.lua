-- OpenOS Component API

local component = {}

local function createProxy(address, method)
    return function(...)
        return component.invoke(address, method, ...)
    end
end

function component.invoke(address, method, ...)
    return _ENV._COMPONENT_INVOKE(address, method, ...)
end

function component.doc(address, method)
    return _ENV._COMPONENT_DOC(address, method)
end

function component.docAddress(address)
    return _ENV._COMPONENT_DOC_ADDRESS(address)
end

function component.list(filter, exact)
    return _ENV._COMPONENT_LIST(filter, exact)
end

function component.type(address)
    return _ENV._COMPONENT_TYPE(address)
end

function component.methods(address)
    return _ENV._COMPONENT_METHODS(address)
end

function component.fields(address)
    return _ENV._COMPONENT_FIELDS(address)
end

function component.fields(address)
    return _ENV._COMPONENT_FIELDS(address)
end

function component.slot(address)
    return _ENV._COMPONENT_SLOT(address)
end

function component.slotAddress(address)
    return _ENV._COMPONENT_SLOT_ADDRESS(address)
end

function component.primary(typename)
    return _ENV._COMPONENT_PRIMARY(typename)
end

function component.getPrimary(typename)
    return component.primary(typename)
end

return component