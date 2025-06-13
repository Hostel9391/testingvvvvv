package com.bliss.www.service;

import java.util.Map;

public interface RechargeService {
    Map<String, Object> recharge(String userId);
    Map<String, Object> getStatus(String userId);
}
