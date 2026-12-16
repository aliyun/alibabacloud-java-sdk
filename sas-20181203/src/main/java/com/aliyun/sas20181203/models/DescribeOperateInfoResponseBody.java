// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeOperateInfoResponseBody extends TeaModel {
    @NameInMap("DateArray")
    public java.util.List<String> dateArray;

    @NameInMap("HealthCheckAaggregatValueArray")
    public java.util.List<String> healthCheckAaggregatValueArray;

    @NameInMap("HealthCheckDealedCount")
    public Integer healthCheckDealedCount;

    @NameInMap("HealthCheckValueArray")
    public java.util.List<String> healthCheckValueArray;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("SecurityEventDealedCount")
    public Integer securityEventDealedCount;

    @NameInMap("Success")
    public Boolean success;

    @NameInMap("SuspEventAaggregatValueArray")
    public java.util.List<String> suspEventAaggregatValueArray;

    @NameInMap("SuspEventValueArray")
    public java.util.List<String> suspEventValueArray;

    @NameInMap("VulAaggregatValueArray")
    public java.util.List<String> vulAaggregatValueArray;

    @NameInMap("VulValueArray")
    public java.util.List<String> vulValueArray;

    @NameInMap("VulnerabilityDealedCount")
    public Integer vulnerabilityDealedCount;

    public static DescribeOperateInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeOperateInfoResponseBody self = new DescribeOperateInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeOperateInfoResponseBody setDateArray(java.util.List<String> dateArray) {
        this.dateArray = dateArray;
        return this;
    }
    public java.util.List<String> getDateArray() {
        return this.dateArray;
    }

    public DescribeOperateInfoResponseBody setHealthCheckAaggregatValueArray(java.util.List<String> healthCheckAaggregatValueArray) {
        this.healthCheckAaggregatValueArray = healthCheckAaggregatValueArray;
        return this;
    }
    public java.util.List<String> getHealthCheckAaggregatValueArray() {
        return this.healthCheckAaggregatValueArray;
    }

    public DescribeOperateInfoResponseBody setHealthCheckDealedCount(Integer healthCheckDealedCount) {
        this.healthCheckDealedCount = healthCheckDealedCount;
        return this;
    }
    public Integer getHealthCheckDealedCount() {
        return this.healthCheckDealedCount;
    }

    public DescribeOperateInfoResponseBody setHealthCheckValueArray(java.util.List<String> healthCheckValueArray) {
        this.healthCheckValueArray = healthCheckValueArray;
        return this;
    }
    public java.util.List<String> getHealthCheckValueArray() {
        return this.healthCheckValueArray;
    }

    public DescribeOperateInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeOperateInfoResponseBody setSecurityEventDealedCount(Integer securityEventDealedCount) {
        this.securityEventDealedCount = securityEventDealedCount;
        return this;
    }
    public Integer getSecurityEventDealedCount() {
        return this.securityEventDealedCount;
    }

    public DescribeOperateInfoResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeOperateInfoResponseBody setSuspEventAaggregatValueArray(java.util.List<String> suspEventAaggregatValueArray) {
        this.suspEventAaggregatValueArray = suspEventAaggregatValueArray;
        return this;
    }
    public java.util.List<String> getSuspEventAaggregatValueArray() {
        return this.suspEventAaggregatValueArray;
    }

    public DescribeOperateInfoResponseBody setSuspEventValueArray(java.util.List<String> suspEventValueArray) {
        this.suspEventValueArray = suspEventValueArray;
        return this;
    }
    public java.util.List<String> getSuspEventValueArray() {
        return this.suspEventValueArray;
    }

    public DescribeOperateInfoResponseBody setVulAaggregatValueArray(java.util.List<String> vulAaggregatValueArray) {
        this.vulAaggregatValueArray = vulAaggregatValueArray;
        return this;
    }
    public java.util.List<String> getVulAaggregatValueArray() {
        return this.vulAaggregatValueArray;
    }

    public DescribeOperateInfoResponseBody setVulValueArray(java.util.List<String> vulValueArray) {
        this.vulValueArray = vulValueArray;
        return this;
    }
    public java.util.List<String> getVulValueArray() {
        return this.vulValueArray;
    }

    public DescribeOperateInfoResponseBody setVulnerabilityDealedCount(Integer vulnerabilityDealedCount) {
        this.vulnerabilityDealedCount = vulnerabilityDealedCount;
        return this;
    }
    public Integer getVulnerabilityDealedCount() {
        return this.vulnerabilityDealedCount;
    }

}
