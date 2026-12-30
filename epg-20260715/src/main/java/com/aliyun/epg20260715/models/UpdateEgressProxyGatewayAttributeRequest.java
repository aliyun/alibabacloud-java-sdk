// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class UpdateEgressProxyGatewayAttributeRequest extends TeaModel {
    /**
     * <p>The listeners to add.</p>
     * <p>Listeners in the same gateway instance cannot use the same port.</p>
     */
    @NameInMap("AddListenerProperties")
    public java.util.List<UpdateEgressProxyGatewayAttributeRequestAddListenerProperties> addListenerProperties;

    /**
     * <p>The client token that is used to ensure the idempotence of the request.</p>
     * <p>You can use the client to generate the value, but you must ensure that it is unique among different requests. The client token can contain only ASCII characters.</p>
     * <blockquote>
     * <p>Note If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request is unique.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>5A2CFF0E-5718-45B5-9D4D-70B******</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The ID of the default egress IP pool.</p>
     * 
     * <strong>example:</strong>
     * <p>eppool-gw80d96a96ca0b00****</p>
     */
    @NameInMap("DefaultEgressProxyIpPoolId")
    public String defaultEgressProxyIpPoolId;

    /**
     * <p>The description of the egress proxy gateway instance.</p>
     * <p>The description must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, commas (,), periods (.), semicolons (;), forward slashes (/), at signs (@), underscores (_), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>testEpg</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Specifies whether to perform a dry run. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: performs a dry run without updating the gateway information. The system checks whether required parameters are specified, the request format is valid, and service limits are met. If the request fails the dry run, an error message is returned. If the request passes the dry run, the DryRunOperation error code is returned.</p>
     * </li>
     * <li><p><strong>false</strong> (default): performs a dry run and sends the actual request. If the request passes the dry run, an HTTP 2xx status code is returned and the operation is performed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the egress proxy gateway instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>epg-gw80bb6a94f835db****</p>
     */
    @NameInMap("EgressProxyGatewayId")
    public String egressProxyGatewayId;

    /**
     * <p>The name of the egress proxy gateway instance.</p>
     * <p>The name must be 2 to 128 characters in length. It must start with a letter or a Chinese character and can contain Chinese characters, letters, digits, periods (.), underscores (_), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>testEpg</p>
     */
    @NameInMap("EgressProxyGatewayName")
    public String egressProxyGatewayName;

    /**
     * <p>The listeners to remove.</p>
     */
    @NameInMap("RemoveListenerProperties")
    public java.util.List<UpdateEgressProxyGatewayAttributeRequestRemoveListenerProperties> removeListenerProperties;

    /**
     * <p>The TLS interception configuration of the egress proxy gateway instance.</p>
     */
    @NameInMap("TlsInterceptProperties")
    public UpdateEgressProxyGatewayAttributeRequestTlsInterceptProperties tlsInterceptProperties;

    public static UpdateEgressProxyGatewayAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateEgressProxyGatewayAttributeRequest self = new UpdateEgressProxyGatewayAttributeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateEgressProxyGatewayAttributeRequest setAddListenerProperties(java.util.List<UpdateEgressProxyGatewayAttributeRequestAddListenerProperties> addListenerProperties) {
        this.addListenerProperties = addListenerProperties;
        return this;
    }
    public java.util.List<UpdateEgressProxyGatewayAttributeRequestAddListenerProperties> getAddListenerProperties() {
        return this.addListenerProperties;
    }

    public UpdateEgressProxyGatewayAttributeRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateEgressProxyGatewayAttributeRequest setDefaultEgressProxyIpPoolId(String defaultEgressProxyIpPoolId) {
        this.defaultEgressProxyIpPoolId = defaultEgressProxyIpPoolId;
        return this;
    }
    public String getDefaultEgressProxyIpPoolId() {
        return this.defaultEgressProxyIpPoolId;
    }

    public UpdateEgressProxyGatewayAttributeRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateEgressProxyGatewayAttributeRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public UpdateEgressProxyGatewayAttributeRequest setEgressProxyGatewayId(String egressProxyGatewayId) {
        this.egressProxyGatewayId = egressProxyGatewayId;
        return this;
    }
    public String getEgressProxyGatewayId() {
        return this.egressProxyGatewayId;
    }

    public UpdateEgressProxyGatewayAttributeRequest setEgressProxyGatewayName(String egressProxyGatewayName) {
        this.egressProxyGatewayName = egressProxyGatewayName;
        return this;
    }
    public String getEgressProxyGatewayName() {
        return this.egressProxyGatewayName;
    }

    public UpdateEgressProxyGatewayAttributeRequest setRemoveListenerProperties(java.util.List<UpdateEgressProxyGatewayAttributeRequestRemoveListenerProperties> removeListenerProperties) {
        this.removeListenerProperties = removeListenerProperties;
        return this;
    }
    public java.util.List<UpdateEgressProxyGatewayAttributeRequestRemoveListenerProperties> getRemoveListenerProperties() {
        return this.removeListenerProperties;
    }

    public UpdateEgressProxyGatewayAttributeRequest setTlsInterceptProperties(UpdateEgressProxyGatewayAttributeRequestTlsInterceptProperties tlsInterceptProperties) {
        this.tlsInterceptProperties = tlsInterceptProperties;
        return this;
    }
    public UpdateEgressProxyGatewayAttributeRequestTlsInterceptProperties getTlsInterceptProperties() {
        return this.tlsInterceptProperties;
    }

    public static class UpdateEgressProxyGatewayAttributeRequestAddListenerProperties extends TeaModel {
        /**
         * <p>The listener port number.</p>
         * <p>Valid values: <strong>1</strong> to <strong>65535</strong>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("Port")
        public Integer port;

        /**
         * <p>The protocol type of the listener. Valid values:</p>
         * <ul>
         * <li><p><strong>HTTP</strong>: HTTP.</p>
         * </li>
         * <li><p><strong>HTTPS</strong>: HTTPS.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        public static UpdateEgressProxyGatewayAttributeRequestAddListenerProperties build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyGatewayAttributeRequestAddListenerProperties self = new UpdateEgressProxyGatewayAttributeRequestAddListenerProperties();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyGatewayAttributeRequestAddListenerProperties setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public UpdateEgressProxyGatewayAttributeRequestAddListenerProperties setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class UpdateEgressProxyGatewayAttributeRequestRemoveListenerProperties extends TeaModel {
        /**
         * <p>The listener port number.</p>
         * <p>Valid values: <strong>1</strong> to <strong>65535</strong>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8080</p>
         */
        @NameInMap("Port")
        public Integer port;

        /**
         * <p>The protocol type of the listener. Valid values:</p>
         * <ul>
         * <li><p><strong>HTTP</strong>: HTTP.</p>
         * </li>
         * <li><p><strong>HTTPS</strong>: HTTPS.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTPS</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        public static UpdateEgressProxyGatewayAttributeRequestRemoveListenerProperties build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyGatewayAttributeRequestRemoveListenerProperties self = new UpdateEgressProxyGatewayAttributeRequestRemoveListenerProperties();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyGatewayAttributeRequestRemoveListenerProperties setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public UpdateEgressProxyGatewayAttributeRequestRemoveListenerProperties setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class UpdateEgressProxyGatewayAttributeRequestTlsInterceptProperties extends TeaModel {
        /**
         * <p>The ID of the private CA certificate.</p>
         * <ul>
         * <li>This parameter is required when <strong>TlsInterceptMode</strong> is set to <strong>enable</strong>.</li>
         * <li>Do not specify this parameter when <strong>TlsInterceptMode</strong> is set to <strong>disable</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1f01a6f9-a0e7-64e5-9d3c-29c056****</p>
         */
        @NameInMap("PrivateCaCertificateId")
        public String privateCaCertificateId;

        /**
         * <p>Specifies whether to enable TLS interception. Valid values:</p>
         * <ul>
         * <li><p><strong>enable</strong>: enables TLS interception.</p>
         * </li>
         * <li><p><strong>disable</strong>: disables TLS interception.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        @NameInMap("TlsInterceptMode")
        public String tlsInterceptMode;

        public static UpdateEgressProxyGatewayAttributeRequestTlsInterceptProperties build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyGatewayAttributeRequestTlsInterceptProperties self = new UpdateEgressProxyGatewayAttributeRequestTlsInterceptProperties();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyGatewayAttributeRequestTlsInterceptProperties setPrivateCaCertificateId(String privateCaCertificateId) {
            this.privateCaCertificateId = privateCaCertificateId;
            return this;
        }
        public String getPrivateCaCertificateId() {
            return this.privateCaCertificateId;
        }

        public UpdateEgressProxyGatewayAttributeRequestTlsInterceptProperties setTlsInterceptMode(String tlsInterceptMode) {
            this.tlsInterceptMode = tlsInterceptMode;
            return this;
        }
        public String getTlsInterceptMode() {
            return this.tlsInterceptMode;
        }

    }

}
