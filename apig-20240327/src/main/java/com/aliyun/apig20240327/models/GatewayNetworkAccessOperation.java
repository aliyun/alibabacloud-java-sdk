// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class GatewayNetworkAccessOperation extends TeaModel {
    /**
     * <p>The currently effective mode, distinguished from the target mode being implemented.</p>
     * 
     * <strong>example:</strong>
     * <p>Internet</p>
     */
    @NameInMap("effectiveNetworkAccessType")
    public String effectiveNetworkAccessType;

    /**
     * <p>The private network security group ID fixed for this operation. The original value must be used for recovery operations.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-bp1abc1234567890****</p>
     */
    @NameInMap("endpointSecurityGroupId")
    public String endpointSecurityGroupId;

    /**
     * <p>The error code of the most recent operation.</p>
     * 
     * <strong>example:</strong>
     * <p>NetworkAccessNotConverged</p>
     */
    @NameInMap("lastErrorCode")
    public String lastErrorCode;

    /**
     * <p>The error details of the most recent operation.</p>
     * 
     * <strong>example:</strong>
     * <p>The network endpoint switchover is not complete. Check the dependencies and retry the original operation</p>
     */
    @NameInMap("lastErrorMessage")
    public String lastErrorMessage;

    /**
     * <p>The most recent observation time in RFC3339 format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-17T07:15:30.123Z</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>The ID of the network change operation. Explicit retries must include the original ID.</p>
     * 
     * <strong>example:</strong>
     * <p>b6324124-9abd-4166-845a-332e7730a141</p>
     */
    @NameInMap("operationId")
    public String operationId;

    /**
     * <p>Indicates whether uncleared endpoint resources remain, which may continue to incur charges.</p>
     */
    @NameInMap("resourceMayBeCharged")
    public Boolean resourceMayBeCharged;

    /**
     * <p>Specifies whether a retry with the original operation ID and parameters is allowed after a failure.</p>
     */
    @NameInMap("retryable")
    public Boolean retryable;

    /**
     * <p>The effective mode at the start of the operation: Internet, Intranet, or InternetAndIntranet.</p>
     * 
     * <strong>example:</strong>
     * <p>Internet</p>
     */
    @NameInMap("sourceNetworkAccessType")
    public String sourceNetworkAccessType;

    /**
     * <p>The most recently persisted execution stage.</p>
     * 
     * <strong>example:</strong>
     * <p>Pending</p>
     */
    @NameInMap("stage")
    public String stage;

    /**
     * <p>The operation status: Processing, Failed, or Succeeded. Only Succeeded indicates that the change is complete.</p>
     * 
     * <strong>example:</strong>
     * <p>Failed</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The target mode for this operation: Internet, Intranet, or InternetAndIntranet.</p>
     * 
     * <strong>example:</strong>
     * <p>InternetAndIntranet</p>
     */
    @NameInMap("targetNetworkAccessType")
    public String targetNetworkAccessType;

    public static GatewayNetworkAccessOperation build(java.util.Map<String, ?> map) throws Exception {
        GatewayNetworkAccessOperation self = new GatewayNetworkAccessOperation();
        return TeaModel.build(map, self);
    }

    public GatewayNetworkAccessOperation setEffectiveNetworkAccessType(String effectiveNetworkAccessType) {
        this.effectiveNetworkAccessType = effectiveNetworkAccessType;
        return this;
    }
    public String getEffectiveNetworkAccessType() {
        return this.effectiveNetworkAccessType;
    }

    public GatewayNetworkAccessOperation setEndpointSecurityGroupId(String endpointSecurityGroupId) {
        this.endpointSecurityGroupId = endpointSecurityGroupId;
        return this;
    }
    public String getEndpointSecurityGroupId() {
        return this.endpointSecurityGroupId;
    }

    public GatewayNetworkAccessOperation setLastErrorCode(String lastErrorCode) {
        this.lastErrorCode = lastErrorCode;
        return this;
    }
    public String getLastErrorCode() {
        return this.lastErrorCode;
    }

    public GatewayNetworkAccessOperation setLastErrorMessage(String lastErrorMessage) {
        this.lastErrorMessage = lastErrorMessage;
        return this;
    }
    public String getLastErrorMessage() {
        return this.lastErrorMessage;
    }

    public GatewayNetworkAccessOperation setObservedAt(String observedAt) {
        this.observedAt = observedAt;
        return this;
    }
    public String getObservedAt() {
        return this.observedAt;
    }

    public GatewayNetworkAccessOperation setOperationId(String operationId) {
        this.operationId = operationId;
        return this;
    }
    public String getOperationId() {
        return this.operationId;
    }

    public GatewayNetworkAccessOperation setResourceMayBeCharged(Boolean resourceMayBeCharged) {
        this.resourceMayBeCharged = resourceMayBeCharged;
        return this;
    }
    public Boolean getResourceMayBeCharged() {
        return this.resourceMayBeCharged;
    }

    public GatewayNetworkAccessOperation setRetryable(Boolean retryable) {
        this.retryable = retryable;
        return this;
    }
    public Boolean getRetryable() {
        return this.retryable;
    }

    public GatewayNetworkAccessOperation setSourceNetworkAccessType(String sourceNetworkAccessType) {
        this.sourceNetworkAccessType = sourceNetworkAccessType;
        return this;
    }
    public String getSourceNetworkAccessType() {
        return this.sourceNetworkAccessType;
    }

    public GatewayNetworkAccessOperation setStage(String stage) {
        this.stage = stage;
        return this;
    }
    public String getStage() {
        return this.stage;
    }

    public GatewayNetworkAccessOperation setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GatewayNetworkAccessOperation setTargetNetworkAccessType(String targetNetworkAccessType) {
        this.targetNetworkAccessType = targetNetworkAccessType;
        return this;
    }
    public String getTargetNetworkAccessType() {
        return this.targetNetworkAccessType;
    }

}
