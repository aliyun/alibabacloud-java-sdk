// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class PreviewAiModelSourceModelEndpointsRequest extends TeaModel {
    /**
     * <p>The service address in the draft, excluding credentials.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://ark.cn-beijing.volces.com/api/v3">https://ark.cn-beijing.volces.com/api/v3</a></p>
     */
    @NameInMap("address")
    public String address;

    /**
     * <p>The ID of the gateway used by the wizard.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-d00000000000000000000</p>
     */
    @NameInMap("gatewayId")
    public String gatewayId;

    /**
     * <p>The model card IDs for proactive synchronization. Specify either this parameter or model names.</p>
     */
    @NameInMap("modelCardIds")
    public java.util.List<String> modelCardIds;

    /**
     * <p>The model names used when creating or appending models. Specify either this parameter or model card IDs.</p>
     */
    @NameInMap("modelNames")
    public java.util.List<String> modelNames;

    /**
     * <p>The ID of the bound model source.</p>
     * 
     * <strong>example:</strong>
     * <p>ms-d00000000000000000000</p>
     */
    @NameInMap("modelSourceId")
    public String modelSourceId;

    /**
     * <p>The provider in the draft.</p>
     * 
     * <strong>example:</strong>
     * <p>doubao</p>
     */
    @NameInMap("provider")
    public String provider;

    /**
     * <p>The ID of the existing service.</p>
     * 
     * <strong>example:</strong>
     * <p>svc-d00000000000000000000</p>
     */
    @NameInMap("serviceId")
    public String serviceId;

    public static PreviewAiModelSourceModelEndpointsRequest build(java.util.Map<String, ?> map) throws Exception {
        PreviewAiModelSourceModelEndpointsRequest self = new PreviewAiModelSourceModelEndpointsRequest();
        return TeaModel.build(map, self);
    }

    public PreviewAiModelSourceModelEndpointsRequest setAddress(String address) {
        this.address = address;
        return this;
    }
    public String getAddress() {
        return this.address;
    }

    public PreviewAiModelSourceModelEndpointsRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public PreviewAiModelSourceModelEndpointsRequest setModelCardIds(java.util.List<String> modelCardIds) {
        this.modelCardIds = modelCardIds;
        return this;
    }
    public java.util.List<String> getModelCardIds() {
        return this.modelCardIds;
    }

    public PreviewAiModelSourceModelEndpointsRequest setModelNames(java.util.List<String> modelNames) {
        this.modelNames = modelNames;
        return this;
    }
    public java.util.List<String> getModelNames() {
        return this.modelNames;
    }

    public PreviewAiModelSourceModelEndpointsRequest setModelSourceId(String modelSourceId) {
        this.modelSourceId = modelSourceId;
        return this;
    }
    public String getModelSourceId() {
        return this.modelSourceId;
    }

    public PreviewAiModelSourceModelEndpointsRequest setProvider(String provider) {
        this.provider = provider;
        return this;
    }
    public String getProvider() {
        return this.provider;
    }

    public PreviewAiModelSourceModelEndpointsRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

}
