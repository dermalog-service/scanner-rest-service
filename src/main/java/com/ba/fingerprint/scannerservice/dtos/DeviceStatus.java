package com.ba.fingerprint.scannerservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
@AllArgsConstructor
@Data
public class DeviceStatus implements IRequestBodyDTO{
    private Boolean isActive;
}
