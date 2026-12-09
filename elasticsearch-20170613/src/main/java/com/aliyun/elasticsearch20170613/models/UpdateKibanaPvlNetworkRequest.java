// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.elasticsearch20170613.models;

import com.aliyun.tea.*;

public class UpdateKibanaPvlNetworkRequest extends TeaModel {
    /**
     * <p>The endpoint name.</p>
     * 
     * <strong>example:</strong>
     * <p>es-cn-text-kibana</p>
     */
    @NameInMap("endpointName")
    public String endpointName;

    /**
     * <p>The list of security groups.</p>
     */
    @NameInMap("securityGroups")
    public java.util.List<String> securityGroups;

    /**
     * <p>The client token that is used to ensure the idempotence of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-4321-8765-123456789abc</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>The Kibana private link ID.</p>
     * 
     * <strong>example:</strong>
     * <p>es-cn-vo93ngti8000a****-kibana-internal-internal</p>
     */
    @NameInMap("pvlId")
    public String pvlId;

    public static UpdateKibanaPvlNetworkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateKibanaPvlNetworkRequest self = new UpdateKibanaPvlNetworkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateKibanaPvlNetworkRequest setEndpointName(String endpointName) {
        this.endpointName = endpointName;
        return this;
    }
    public String getEndpointName() {
        return this.endpointName;
    }

    public UpdateKibanaPvlNetworkRequest setSecurityGroups(java.util.List<String> securityGroups) {
        this.securityGroups = securityGroups;
        return this;
    }
    public java.util.List<String> getSecurityGroups() {
        return this.securityGroups;
    }

    public UpdateKibanaPvlNetworkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateKibanaPvlNetworkRequest setPvlId(String pvlId) {
        this.pvlId = pvlId;
        return this;
    }
    public String getPvlId() {
        return this.pvlId;
    }

}
