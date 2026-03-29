package com.calebragaven.developertoolkit3.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.calebragaven.developertoolkit3.model.DeviceInfo
import com.calebragaven.developertoolkit3.model.sampleGadgets

class DeviceInfoViewModel : ViewModel() {
    private val _gadgets = MutableStateFlow(sampleGadgets)
    val gadgets: StateFlow<List<DeviceInfo>> = _gadgets.asStateFlow()

    fun addGadget(gadget: DeviceInfo) {
        _gadgets.value = _gadgets.value + gadget
    }
}