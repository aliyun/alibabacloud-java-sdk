// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateServiceSourceShrinkRequest extends TeaModel {
    /**
     * <p>The language of the returned information. Valid values:</p>
     * <ul>
     * <li>zh: Chinese.</li>
     * <li>en: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("AcceptLanguage")
    public String acceptLanguage;

    /**
     * <p>The address.</p>
     * 
     * <strong>example:</strong>
     * <p>c9ad2a0717032427e920754e25b49e3b5</p>
     */
    @NameInMap("Address")
    public String address;

    /**
     * <p>The gateway ID.</p>
     * 
     * <strong>example:</strong>
     * <p>429</p>
     */
    @NameInMap("GatewayId")
    public Long gatewayId;

    /**
     * <p>The unique ID of the gateway. Note: This parameter is actually required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-cdd1bb9bfb8341e9805f931a3ba1f4c6</p>
     */
    @NameInMap("GatewayUniqueId")
    public String gatewayUniqueId;

    /**
     * <p>The service source ID.</p>
     * 
     * <strong>example:</strong>
     * <p>63</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The Ingress configurations.</p>
     */
    @NameInMap("IngressOptionsRequest")
    public String ingressOptionsRequestShrink;

    /**
     * <p>The name.</p>
     * 
     * <strong>example:</strong>
     * <p>istio</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The array of service root paths.</p>
     */
    @NameInMap("PathList")
    public String pathListShrink;

    /**
     * <p>The source. Valid values:</p>
     * <ul>
     * <li>K8s: container service.</li>
     * <li>MSE: Nacos.
     * Note: This parameter is actually required.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>K8s</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The type. Valid values:</p>
     * <ul>
     * <li>K8s: container service.</li>
     * <li>NACOS: Nacos.
     * Note: This parameter is not used in the current version. Use the Source parameter to specify the service source type.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>K8s</p>
     */
    @NameInMap("Type")
    public String type;

    public static UpdateServiceSourceShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateServiceSourceShrinkRequest self = new UpdateServiceSourceShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateServiceSourceShrinkRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public UpdateServiceSourceShrinkRequest setAddress(String address) {
        this.address = address;
        return this;
    }
    public String getAddress() {
        return this.address;
    }

    public UpdateServiceSourceShrinkRequest setGatewayId(Long gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public Long getGatewayId() {
        return this.gatewayId;
    }

    public UpdateServiceSourceShrinkRequest setGatewayUniqueId(String gatewayUniqueId) {
        this.gatewayUniqueId = gatewayUniqueId;
        return this;
    }
    public String getGatewayUniqueId() {
        return this.gatewayUniqueId;
    }

    public UpdateServiceSourceShrinkRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateServiceSourceShrinkRequest setIngressOptionsRequestShrink(String ingressOptionsRequestShrink) {
        this.ingressOptionsRequestShrink = ingressOptionsRequestShrink;
        return this;
    }
    public String getIngressOptionsRequestShrink() {
        return this.ingressOptionsRequestShrink;
    }

    public UpdateServiceSourceShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateServiceSourceShrinkRequest setPathListShrink(String pathListShrink) {
        this.pathListShrink = pathListShrink;
        return this;
    }
    public String getPathListShrink() {
        return this.pathListShrink;
    }

    public UpdateServiceSourceShrinkRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public UpdateServiceSourceShrinkRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
