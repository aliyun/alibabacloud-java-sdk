// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class CreateDomainRequest extends TeaModel {
    /**
     * <p>The access type of the WAF instance. Valid values:</p>
     * <ul>
     * <li><p><strong>share</strong> (default): CNAME access.</p>
     * </li>
     * <li><p><strong>hybrid_cloud_cname</strong>: hybrid cloud CNAME access.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>If the value is <strong>share</strong>, or the value is <strong>hybrid_cloud_cname</strong> and public cloud disaster recovery is enabled, you must first invoke the <a href="https://help.aliyun.com/document_detail/2985193.html">DescribeVerifyContent</a> and <a href="https://help.aliyun.com/document_detail/2985192.html">VerifyDomainOwner</a> operations to authenticate the domain name ownership. If the website config is added to a region in the Chinese mainland, it must also have an ICP filing.</p>
     * <p>If the value is <strong>hybrid_cloud_cname</strong> and public cloud disaster recovery is disabled, you do not need to authenticate the domain name ownership and can directly invoke this operation.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>share</p>
     */
    @NameInMap("AccessType")
    public String accessType;

    /**
     * <p>The domain name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.aliyundoc.com">www.aliyundoc.com</a></p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>Specifies whether to enable the dry run mode. If this parameter is not specified, a regular request is sent. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Sends a dry run request to check whether the request meets the execution conditions without performing the specified operation. If the dry run fails, the corresponding error code is returned. If the dry run succeeds, the error code Waf.Pullin.DryRunOperation is returned.</li>
     * <li><strong>false</strong>: Sends a regular request and performs the specified operation after the check succeeds.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the WAF instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/433756.html">DescribeInstance</a> operation to query the ID of the current WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf_cdnsdf3****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The listener configuration.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Listen")
    public CreateDomainRequestListen listen;

    /**
     * <p>The forwarding configuration.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Redirect")
    public CreateDomainRequestRedirect redirect;

    /**
     * <p>The region where the WAF instance resides. Valid values:</p>
     * <ul>
     * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
     * </li>
     * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the Alibaba Cloud resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm***q</p>
     */
    @NameInMap("ResourceManagerResourceGroupId")
    public String resourceManagerResourceGroupId;

    /**
     * <p>The list of tags. You can specify up to 20 tags.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateDomainRequestTag> tag;

    public static CreateDomainRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDomainRequest self = new CreateDomainRequest();
        return TeaModel.build(map, self);
    }

    public CreateDomainRequest setAccessType(String accessType) {
        this.accessType = accessType;
        return this;
    }
    public String getAccessType() {
        return this.accessType;
    }

    public CreateDomainRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public CreateDomainRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public CreateDomainRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public CreateDomainRequest setListen(CreateDomainRequestListen listen) {
        this.listen = listen;
        return this;
    }
    public CreateDomainRequestListen getListen() {
        return this.listen;
    }

    public CreateDomainRequest setRedirect(CreateDomainRequestRedirect redirect) {
        this.redirect = redirect;
        return this;
    }
    public CreateDomainRequestRedirect getRedirect() {
        return this.redirect;
    }

    public CreateDomainRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateDomainRequest setResourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
        this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
        return this;
    }
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    public CreateDomainRequest setTag(java.util.List<CreateDomainRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateDomainRequestTag> getTag() {
        return this.tag;
    }

    public static class CreateDomainRequestListen extends TeaModel {
        /**
         * <p>The ID of the certificate to be added. This parameter is used only when <strong>HttpsPorts</strong> is not empty, which indicates that the domain name uses the HTTPS protocol.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("CertId")
        public String certId;

        /**
         * <p>The type of cipher suite to be added. This parameter is used only when <strong>HttpsPorts</strong> is not empty, which indicates that the domain name uses the HTTPS protocol. Valid values:</p>
         * <ul>
         * <li><p><strong>1</strong>: adds all cipher suites.</p>
         * </li>
         * <li><p><strong>2</strong>: adds strong cipher suites. This value is available only when <strong>TLSVersion</strong> is set to <strong>tlsv1.2</strong>.</p>
         * </li>
         * <li><p><strong>99</strong>: adds custom cipher suites. This value is available only when <strong>TLSVersion</strong> is not set to <strong>tlsv1.3</strong>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("CipherSuite")
        public Integer cipherSuite;

        /**
         * <p>The custom cipher suites to be added.</p>
         */
        @NameInMap("CustomCiphers")
        public java.util.List<String> customCiphers;

        /**
         * <p>Specifies whether to support TLS 1.3. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: supports TLS 1.3.</p>
         * </li>
         * <li><p><strong>false</strong>: does not support TLS 1.3.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>This parameter is used only when HttpsPorts is not empty, which indicates that the domain name uses the HTTPS protocol. When TLSVersion is set to tlsv1.3, this value must be set to true.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableTLSv3")
        public Boolean enableTLSv3;

        /**
         * <p>Specifies whether to enable an exclusive IP address. This parameter is used only when <strong>IPv6Enabled</strong> is set to <strong>false</strong>, which indicates that IPv6 is disabled, and <strong>ProtectionResource</strong> is set to <strong>share</strong>, which indicates that a shared cluster is used. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enables an exclusive IP address.</p>
         * </li>
         * <li><p><strong>false</strong> (default): disables an exclusive IP address.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ExclusiveIp")
        public Boolean exclusiveIp;

        /**
         * <p>Specifies whether to enable force redirect to HTTPS. This parameter is used only when HttpsPorts is not empty, which indicates that the domain name uses the HTTPS protocol, and HttpPorts is empty, which indicates that the domain name does not use the HTTP protocol. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enables force redirect to HTTPS.</p>
         * </li>
         * <li><p><strong>false</strong>: disables force redirect to HTTPS.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("FocusHttps")
        public Boolean focusHttps;

        /**
         * <p>Specifies whether HTTP Strict Transport Security (HSTS) includes subdomains. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enabled.</p>
         * </li>
         * <li><p><strong>false</strong>: disabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HstsIncludeSubDomain")
        public Boolean hstsIncludeSubDomain;

        /**
         * <p>The expiration time of HSTS, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>365000</p>
         */
        @NameInMap("HstsMaxAge")
        public Long hstsMaxAge;

        /**
         * <p>Specifies whether to enable HSTS preload. Default value: disabled. Valid values:</p>
         * <ul>
         * <li>true: enabled.</li>
         * <li>false: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("HstsPreload")
        public Boolean hstsPreload;

        /**
         * <p>Specifies whether to enable HTTP/2. This parameter is used only when <strong>HttpsPorts</strong> is not empty, which indicates that the domain name uses the HTTPS protocol. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enables HTTP/2.</p>
         * </li>
         * <li><p><strong>false</strong> (default): disables HTTP/2.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Http2Enabled")
        public Boolean http2Enabled;

        /**
         * <p>The HTTP listening ports.</p>
         */
        @NameInMap("HttpPorts")
        public java.util.List<Integer> httpPorts;

        /**
         * <p>The HTTPS listening ports.</p>
         */
        @NameInMap("HttpsPorts")
        public java.util.List<Integer> httpsPorts;

        /**
         * <p>Specifies whether to enable IPv6. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enables IPv6.</p>
         * </li>
         * <li><p><strong>false</strong> (default): disables IPv6.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IPv6Enabled")
        public Boolean IPv6Enabled;

        /**
         * <p>The type of protection resource to use. Valid values:</p>
         * <ul>
         * <li><p><strong>share</strong> (default): uses a shared cluster.</p>
         * </li>
         * <li><p><strong>gslb</strong>: uses intelligent load balancing of a shared cluster.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>share</p>
         */
        @NameInMap("ProtectionResource")
        public String protectionResource;

        /**
         * <p>Specifies whether to allow access only from SM2 clients. This parameter is used only when SM2Enabled is set to true. Valid values:</p>
         * <ul>
         * <li><p>true: allows access only from SM2 clients.</p>
         * </li>
         * <li><p>false: allows access from both SM2 and non-SM2 clients.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("SM2AccessOnly")
        public Boolean SM2AccessOnly;

        /**
         * <p>The ID of the SM2 certificate to be added. This parameter is used only when SM2Enabled is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>123-cn-hangzhou</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("SM2CertId")
        public String SM2CertId;

        /**
         * <p>Specifies whether to enable the SM2 certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("SM2Enabled")
        public Boolean SM2Enabled;

        /**
         * <p>The TLS version to be added. This parameter is used only when <strong>HttpsPorts</strong> is not empty, which indicates that the domain name uses the HTTPS protocol. Valid values:</p>
         * <ul>
         * <li><strong>tlsv1</strong>: supports TLS 1.0 and later versions. This value provides the highest compatibility but lower security.</li>
         * <li><strong>tlsv1.1</strong>: supports TLS 1.1 and later versions. This value provides good compatibility and security.</li>
         * <li><strong>tlsv1.2</strong>: supports TLS 1.2 and later versions. This value provides good compatibility and the highest security.</li>
         * <li><strong>tlsv1.3</strong>: supports only TLS 1.3. This value provides the highest security but lower compatibility.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>tlsv1</p>
         */
        @NameInMap("TLSVersion")
        public String TLSVersion;

        /**
         * <p>The method that WAF uses to obtain the actual IP address of the client. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong> (default): The client access traffic is not forwarded by other Layer 7 proxies before it reaches WAF.</p>
         * </li>
         * <li><p><strong>1</strong>: WAF reads the first value of the X-Forwarded-For (XFF) field in the request header as the client IP address.</p>
         * </li>
         * <li><p><strong>2</strong>: WAF reads the value of a custom field that you specified in the request header as the client IP address.</p>
         * </li>
         * <li><p><strong>3</strong>: WAF reads the Client IP address in the Proxy Protocol header as the client IP address.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("XffHeaderMode")
        public Integer xffHeaderMode;

        /**
         * <p>The list of custom fields used to obtain the client IP address.</p>
         */
        @NameInMap("XffHeaders")
        public java.util.List<String> xffHeaders;

        public static CreateDomainRequestListen build(java.util.Map<String, ?> map) throws Exception {
            CreateDomainRequestListen self = new CreateDomainRequestListen();
            return TeaModel.build(map, self);
        }

        public CreateDomainRequestListen setCertId(String certId) {
            this.certId = certId;
            return this;
        }
        public String getCertId() {
            return this.certId;
        }

        public CreateDomainRequestListen setCipherSuite(Integer cipherSuite) {
            this.cipherSuite = cipherSuite;
            return this;
        }
        public Integer getCipherSuite() {
            return this.cipherSuite;
        }

        public CreateDomainRequestListen setCustomCiphers(java.util.List<String> customCiphers) {
            this.customCiphers = customCiphers;
            return this;
        }
        public java.util.List<String> getCustomCiphers() {
            return this.customCiphers;
        }

        public CreateDomainRequestListen setEnableTLSv3(Boolean enableTLSv3) {
            this.enableTLSv3 = enableTLSv3;
            return this;
        }
        public Boolean getEnableTLSv3() {
            return this.enableTLSv3;
        }

        public CreateDomainRequestListen setExclusiveIp(Boolean exclusiveIp) {
            this.exclusiveIp = exclusiveIp;
            return this;
        }
        public Boolean getExclusiveIp() {
            return this.exclusiveIp;
        }

        public CreateDomainRequestListen setFocusHttps(Boolean focusHttps) {
            this.focusHttps = focusHttps;
            return this;
        }
        public Boolean getFocusHttps() {
            return this.focusHttps;
        }

        public CreateDomainRequestListen setHstsIncludeSubDomain(Boolean hstsIncludeSubDomain) {
            this.hstsIncludeSubDomain = hstsIncludeSubDomain;
            return this;
        }
        public Boolean getHstsIncludeSubDomain() {
            return this.hstsIncludeSubDomain;
        }

        public CreateDomainRequestListen setHstsMaxAge(Long hstsMaxAge) {
            this.hstsMaxAge = hstsMaxAge;
            return this;
        }
        public Long getHstsMaxAge() {
            return this.hstsMaxAge;
        }

        public CreateDomainRequestListen setHstsPreload(Boolean hstsPreload) {
            this.hstsPreload = hstsPreload;
            return this;
        }
        public Boolean getHstsPreload() {
            return this.hstsPreload;
        }

        public CreateDomainRequestListen setHttp2Enabled(Boolean http2Enabled) {
            this.http2Enabled = http2Enabled;
            return this;
        }
        public Boolean getHttp2Enabled() {
            return this.http2Enabled;
        }

        public CreateDomainRequestListen setHttpPorts(java.util.List<Integer> httpPorts) {
            this.httpPorts = httpPorts;
            return this;
        }
        public java.util.List<Integer> getHttpPorts() {
            return this.httpPorts;
        }

        public CreateDomainRequestListen setHttpsPorts(java.util.List<Integer> httpsPorts) {
            this.httpsPorts = httpsPorts;
            return this;
        }
        public java.util.List<Integer> getHttpsPorts() {
            return this.httpsPorts;
        }

        public CreateDomainRequestListen setIPv6Enabled(Boolean IPv6Enabled) {
            this.IPv6Enabled = IPv6Enabled;
            return this;
        }
        public Boolean getIPv6Enabled() {
            return this.IPv6Enabled;
        }

        public CreateDomainRequestListen setProtectionResource(String protectionResource) {
            this.protectionResource = protectionResource;
            return this;
        }
        public String getProtectionResource() {
            return this.protectionResource;
        }

        public CreateDomainRequestListen setSM2AccessOnly(Boolean SM2AccessOnly) {
            this.SM2AccessOnly = SM2AccessOnly;
            return this;
        }
        public Boolean getSM2AccessOnly() {
            return this.SM2AccessOnly;
        }

        public CreateDomainRequestListen setSM2CertId(String SM2CertId) {
            this.SM2CertId = SM2CertId;
            return this;
        }
        public String getSM2CertId() {
            return this.SM2CertId;
        }

        public CreateDomainRequestListen setSM2Enabled(Boolean SM2Enabled) {
            this.SM2Enabled = SM2Enabled;
            return this;
        }
        public Boolean getSM2Enabled() {
            return this.SM2Enabled;
        }

        public CreateDomainRequestListen setTLSVersion(String TLSVersion) {
            this.TLSVersion = TLSVersion;
            return this;
        }
        public String getTLSVersion() {
            return this.TLSVersion;
        }

        public CreateDomainRequestListen setXffHeaderMode(Integer xffHeaderMode) {
            this.xffHeaderMode = xffHeaderMode;
            return this;
        }
        public Integer getXffHeaderMode() {
            return this.xffHeaderMode;
        }

        public CreateDomainRequestListen setXffHeaders(java.util.List<String> xffHeaders) {
            this.xffHeaders = xffHeaders;
            return this;
        }
        public java.util.List<String> getXffHeaders() {
            return this.xffHeaders;
        }

    }

    public static class CreateDomainRequestRedirectBackendConfig extends TeaModel {
        /**
         * <p>The origin server.</p>
         * 
         * <strong>example:</strong>
         * <p>1.1.XX.XX</p>
         */
        @NameInMap("Backend")
        public String backend;

        /**
         * <p>The weight.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Weight")
        public Integer weight;

        public static CreateDomainRequestRedirectBackendConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateDomainRequestRedirectBackendConfig self = new CreateDomainRequestRedirectBackendConfig();
            return TeaModel.build(map, self);
        }

        public CreateDomainRequestRedirectBackendConfig setBackend(String backend) {
            this.backend = backend;
            return this;
        }
        public String getBackend() {
            return this.backend;
        }

        public CreateDomainRequestRedirectBackendConfig setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

    public static class CreateDomainRequestRedirectBackendPorts extends TeaModel {
        /**
         * <p>The back-to-origin port.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("BackendPort")
        public Integer backendPort;

        /**
         * <p>The listening port.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("ListenPort")
        public Integer listenPort;

        /**
         * <p>The protocol of the listening port. Valid values:</p>
         * <ul>
         * <li><p><strong>http</strong>: The protocol of the listening port is HTTP.</p>
         * </li>
         * <li><p><strong>https</strong>: The protocol of the listening port is HTTPS.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>http</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        public static CreateDomainRequestRedirectBackendPorts build(java.util.Map<String, ?> map) throws Exception {
            CreateDomainRequestRedirectBackendPorts self = new CreateDomainRequestRedirectBackendPorts();
            return TeaModel.build(map, self);
        }

        public CreateDomainRequestRedirectBackendPorts setBackendPort(Integer backendPort) {
            this.backendPort = backendPort;
            return this;
        }
        public Integer getBackendPort() {
            return this.backendPort;
        }

        public CreateDomainRequestRedirectBackendPorts setListenPort(Integer listenPort) {
            this.listenPort = listenPort;
            return this;
        }
        public Integer getListenPort() {
            return this.listenPort;
        }

        public CreateDomainRequestRedirectBackendPorts setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class CreateDomainRequestRedirectRequestHeaders extends TeaModel {
        /**
         * <p>The specified custom request header field.</p>
         * 
         * <strong>example:</strong>
         * <p>aaa</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value set for the custom request header field.</p>
         * 
         * <strong>example:</strong>
         * <p>bbb</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateDomainRequestRedirectRequestHeaders build(java.util.Map<String, ?> map) throws Exception {
            CreateDomainRequestRedirectRequestHeaders self = new CreateDomainRequestRedirectRequestHeaders();
            return TeaModel.build(map, self);
        }

        public CreateDomainRequestRedirectRequestHeaders setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateDomainRequestRedirectRequestHeaders setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateDomainRequestRedirect extends TeaModel {
        /**
         * <p>The custom back-to-origin configuration.</p>
         */
        @NameInMap("BackendConfig")
        public java.util.List<CreateDomainRequestRedirectBackendConfig> backendConfig;

        /**
         * <p>The custom port configuration.</p>
         */
        @NameInMap("BackendPorts")
        public java.util.List<CreateDomainRequestRedirectBackendPorts> backendPorts;

        /**
         * <p>The IP addresses of the origin servers or the back-to-origin domain names for the domain name.</p>
         */
        @NameInMap("Backends")
        public java.util.List<String> backends;

        /**
         * <p>The IP addresses of the secondary origin servers or the secondary back-to-origin domain names for the domain name.</p>
         */
        @NameInMap("BackupBackends")
        public java.util.List<String> backupBackends;

        /**
         * <p>Specifies whether to enable public cloud disaster recovery. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enables public cloud disaster recovery.</p>
         * </li>
         * <li><p><strong>false</strong> (default): disables public cloud disaster recovery.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CnameEnabled")
        public Boolean cnameEnabled;

        /**
         * <p>The connection timeout period. Unit: seconds.
         * Valid values: 1 to 3600.
         * Default value: 5.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("ConnectTimeout")
        public Integer connectTimeout;

        /**
         * <p>Specifies whether to enable force back-to-origin over HTTP. This parameter is used only when <strong>HttpsPorts</strong> is not empty, which indicates that the domain name uses the HTTPS protocol. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enables force back-to-origin over HTTP.</p>
         * </li>
         * <li><p><strong>false</strong>: disables force back-to-origin over HTTP.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("FocusHttpBackend")
        public Boolean focusHttpBackend;

        /**
         * <p>Specifies whether to enable back-to-origin over HTTP/2. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enables back-to-origin over HTTP/2.</p>
         * </li>
         * <li><p><strong>false</strong>: disables back-to-origin over HTTP/2.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Http2Origin")
        public Boolean http2Origin;

        /**
         * <p>The maximum number of concurrent connections for back-to-origin over HTTP/2. Valid values: 1 to 512. Default value: 128. Unit: connections.</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("Http2OriginMaxConcurrency")
        public Integer http2OriginMaxConcurrency;

        /**
         * <p>Specifies whether to keep persistent connections alive. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong> (default): keeps persistent connections alive.</p>
         * </li>
         * <li><p><strong>false</strong>: does not keep persistent connections alive.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Keepalive")
        public Boolean keepalive;

        /**
         * <p>The number of requests that reuse a persistent connection. Valid values: 60 to 1000. Default value: 1000. Unit: requests.</p>
         * <blockquote>
         * <p>The number of requests that can reuse a persistent connection after persistent connections are enabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("KeepaliveRequests")
        public Integer keepaliveRequests;

        /**
         * <p>The timeout period for idle persistent connections. Valid values: 1 to 60. Default value: 15. Unit: seconds.</p>
         * <blockquote>
         * <p>The duration after which an idle reused persistent connection is released.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("KeepaliveTimeout")
        public Integer keepaliveTimeout;

        /**
         * <p>The load balancing algorithm used for back-to-origin requests. Valid values:</p>
         * <ul>
         * <li><p><strong>iphash</strong>: the IP hash algorithm.</p>
         * </li>
         * <li><p><strong>roundRobin</strong>: the round-robin algorithm.</p>
         * </li>
         * <li><p><strong>leastTime</strong>: the least time algorithm. This value is available only when <strong>ProtectionResource</strong> is set to <strong>gslb</strong>, which indicates that intelligent load balancing of a shared cluster is used.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>roundRobin</p>
         */
        @NameInMap("Loadbalance")
        public String loadbalance;

        /**
         * <p>The maximum request body size. Valid values: 2 to 10. Default value: 2. Unit: GB.</p>
         * <blockquote>
         * <p>This parameter is supported only by the Ultimate Edition.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("MaxBodySize")
        public Integer maxBodySize;

        /**
         * <p>Specifies whether the feature to preserve the originating IP address of the client is enabled.</p>
         * <ul>
         * <li><strong>true</strong>: The feature is enabled. After it is enabled, backend services can view the originating IP address of the client.</li>
         * <li><strong>false</strong>: The feature is disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ProxyProtocol")
        public Boolean proxyProtocol;

        /**
         * <p>The read timeout period. Unit: seconds.
         * Valid values: 1 to 3600.
         * Default value: 120.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("ReadTimeout")
        public Integer readTimeout;

        /**
         * <p>The traffic marking fields and values for the domain name, which are used to mark the traffic processed by WAF.</p>
         * <p>By specifying custom request header fields and their corresponding values, WAF automatically adds the specified custom field values to the request headers as traffic marks when the access traffic of the domain name passes through WAF. This facilitates the collection of related information by backend services.</p>
         */
        @NameInMap("RequestHeaders")
        public java.util.List<CreateDomainRequestRedirectRequestHeaders> requestHeaders;

        /**
         * <p>Specifies whether to retry when WAF fails to forward requests to the origin server. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong> (default): retries.</p>
         * </li>
         * <li><p><strong>false</strong>: does not retry.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Retry")
        public Boolean retry;

        /**
         * <p>The hybrid cloud forwarding rules. The value is a string transformed from a JSON array. Each element in the JSON array is a struct that contains the following fields:</p>
         * <ul>
         * <li><p><strong>rs</strong>: Array | The list of back-to-origin IP addresses or back-to-origin CNAMEs.</p>
         * </li>
         * <li><p><strong>backupRs</strong>: Array | The list of secondary back-to-origin IP addresses or secondary back-to-origin CNAMEs. This field is required. An empty array [] indicates that no secondary addresses are configured.</p>
         * </li>
         * <li><p><strong>location</strong>: String | The name of the protection node.</p>
         * </li>
         * <li><p><strong>locationId</strong>: Long | The ID of the protection node.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[
         *     {
         *         &quot;rs&quot;:
         *         [
         *             &quot;1.1.XX.XX&quot;
         *         ],
         *         &quot;backupRs&quot;:
         *         [
         *             &quot;2.2.XX.XX&quot;
         *         ],
         *         &quot;locationId&quot;: 535,
         *         &quot;location&quot;: &quot;test1111&quot;
         *     }
         * ]</p>
         */
        @NameInMap("RoutingRules")
        public String routingRules;

        /**
         * <p>Specifies whether to enable back-to-origin Server Name Indication (SNI). This parameter is used only when <strong>HttpsPorts</strong> is not empty, which indicates that the domain name uses the HTTPS protocol. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enables back-to-origin SNI.</p>
         * </li>
         * <li><p><strong>false</strong> (default): disables back-to-origin SNI.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SniEnabled")
        public Boolean sniEnabled;

        /**
         * <p>The value of the custom SNI extension field. If you do not specify this parameter, the value of the <strong>Host</strong> field in the request header is used as the value of the SNI extension field by default.
         * In most cases, you do not need to customize the SNI unless your business has special configuration requirements and you want WAF to use an SNI that is different from the actual request Host in back-to-origin requests, which is the custom SNI specified here.</p>
         * <blockquote>
         * <p>This parameter is required only when <strong>SniEnabled</strong> is set to <strong>true</strong>, which indicates that back-to-origin SNI is enabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyundoc.com">www.aliyundoc.com</a></p>
         */
        @NameInMap("SniHost")
        public String sniHost;

        /**
         * <p>Specifies whether to allow WAF to overwrite the WL-Proxy-Client-IP header. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong> (default): allows WAF to overwrite the header.</p>
         * </li>
         * <li><p><strong>false</strong>: does not allow WAF to overwrite the header.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("WLProxyClientIp")
        public Boolean WLProxyClientIp;

        /**
         * <p>Specifies whether to allow WAF to overwrite the Web-Server-Type header. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong> (default): allows WAF to overwrite the header.</p>
         * </li>
         * <li><p><strong>false</strong>: does not allow WAF to overwrite the header.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("WebServerType")
        public Boolean webServerType;

        /**
         * <p>The write timeout period. Unit: seconds.
         * Valid values: 1 to 3600.
         * Default value: 120.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("WriteTimeout")
        public Integer writeTimeout;

        /**
         * <p>Specifies whether to allow WAF to overwrite the X-Client-IP header. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong> (default): allows WAF to overwrite the header.</p>
         * </li>
         * <li><p><strong>false</strong>: does not allow WAF to overwrite the header.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("XClientIp")
        public Boolean XClientIp;

        /**
         * <p>Specifies whether to allow WAF to overwrite the X-True-IP header. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong> (default): allows WAF to overwrite the header.</p>
         * </li>
         * <li><p><strong>false</strong>: does not allow WAF to overwrite the header.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("XTrueIp")
        public Boolean XTrueIp;

        /**
         * <p>Specifies whether to pass the WAF protocol by using the X-Forwarded-Proto header. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong> (default): passes the WAF protocol.</p>
         * </li>
         * <li><p><strong>false</strong>: does not pass the WAF protocol.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("XffProto")
        public Boolean xffProto;

        public static CreateDomainRequestRedirect build(java.util.Map<String, ?> map) throws Exception {
            CreateDomainRequestRedirect self = new CreateDomainRequestRedirect();
            return TeaModel.build(map, self);
        }

        public CreateDomainRequestRedirect setBackendConfig(java.util.List<CreateDomainRequestRedirectBackendConfig> backendConfig) {
            this.backendConfig = backendConfig;
            return this;
        }
        public java.util.List<CreateDomainRequestRedirectBackendConfig> getBackendConfig() {
            return this.backendConfig;
        }

        public CreateDomainRequestRedirect setBackendPorts(java.util.List<CreateDomainRequestRedirectBackendPorts> backendPorts) {
            this.backendPorts = backendPorts;
            return this;
        }
        public java.util.List<CreateDomainRequestRedirectBackendPorts> getBackendPorts() {
            return this.backendPorts;
        }

        public CreateDomainRequestRedirect setBackends(java.util.List<String> backends) {
            this.backends = backends;
            return this;
        }
        public java.util.List<String> getBackends() {
            return this.backends;
        }

        public CreateDomainRequestRedirect setBackupBackends(java.util.List<String> backupBackends) {
            this.backupBackends = backupBackends;
            return this;
        }
        public java.util.List<String> getBackupBackends() {
            return this.backupBackends;
        }

        public CreateDomainRequestRedirect setCnameEnabled(Boolean cnameEnabled) {
            this.cnameEnabled = cnameEnabled;
            return this;
        }
        public Boolean getCnameEnabled() {
            return this.cnameEnabled;
        }

        public CreateDomainRequestRedirect setConnectTimeout(Integer connectTimeout) {
            this.connectTimeout = connectTimeout;
            return this;
        }
        public Integer getConnectTimeout() {
            return this.connectTimeout;
        }

        public CreateDomainRequestRedirect setFocusHttpBackend(Boolean focusHttpBackend) {
            this.focusHttpBackend = focusHttpBackend;
            return this;
        }
        public Boolean getFocusHttpBackend() {
            return this.focusHttpBackend;
        }

        public CreateDomainRequestRedirect setHttp2Origin(Boolean http2Origin) {
            this.http2Origin = http2Origin;
            return this;
        }
        public Boolean getHttp2Origin() {
            return this.http2Origin;
        }

        public CreateDomainRequestRedirect setHttp2OriginMaxConcurrency(Integer http2OriginMaxConcurrency) {
            this.http2OriginMaxConcurrency = http2OriginMaxConcurrency;
            return this;
        }
        public Integer getHttp2OriginMaxConcurrency() {
            return this.http2OriginMaxConcurrency;
        }

        public CreateDomainRequestRedirect setKeepalive(Boolean keepalive) {
            this.keepalive = keepalive;
            return this;
        }
        public Boolean getKeepalive() {
            return this.keepalive;
        }

        public CreateDomainRequestRedirect setKeepaliveRequests(Integer keepaliveRequests) {
            this.keepaliveRequests = keepaliveRequests;
            return this;
        }
        public Integer getKeepaliveRequests() {
            return this.keepaliveRequests;
        }

        public CreateDomainRequestRedirect setKeepaliveTimeout(Integer keepaliveTimeout) {
            this.keepaliveTimeout = keepaliveTimeout;
            return this;
        }
        public Integer getKeepaliveTimeout() {
            return this.keepaliveTimeout;
        }

        public CreateDomainRequestRedirect setLoadbalance(String loadbalance) {
            this.loadbalance = loadbalance;
            return this;
        }
        public String getLoadbalance() {
            return this.loadbalance;
        }

        public CreateDomainRequestRedirect setMaxBodySize(Integer maxBodySize) {
            this.maxBodySize = maxBodySize;
            return this;
        }
        public Integer getMaxBodySize() {
            return this.maxBodySize;
        }

        public CreateDomainRequestRedirect setProxyProtocol(Boolean proxyProtocol) {
            this.proxyProtocol = proxyProtocol;
            return this;
        }
        public Boolean getProxyProtocol() {
            return this.proxyProtocol;
        }

        public CreateDomainRequestRedirect setReadTimeout(Integer readTimeout) {
            this.readTimeout = readTimeout;
            return this;
        }
        public Integer getReadTimeout() {
            return this.readTimeout;
        }

        public CreateDomainRequestRedirect setRequestHeaders(java.util.List<CreateDomainRequestRedirectRequestHeaders> requestHeaders) {
            this.requestHeaders = requestHeaders;
            return this;
        }
        public java.util.List<CreateDomainRequestRedirectRequestHeaders> getRequestHeaders() {
            return this.requestHeaders;
        }

        public CreateDomainRequestRedirect setRetry(Boolean retry) {
            this.retry = retry;
            return this;
        }
        public Boolean getRetry() {
            return this.retry;
        }

        public CreateDomainRequestRedirect setRoutingRules(String routingRules) {
            this.routingRules = routingRules;
            return this;
        }
        public String getRoutingRules() {
            return this.routingRules;
        }

        public CreateDomainRequestRedirect setSniEnabled(Boolean sniEnabled) {
            this.sniEnabled = sniEnabled;
            return this;
        }
        public Boolean getSniEnabled() {
            return this.sniEnabled;
        }

        public CreateDomainRequestRedirect setSniHost(String sniHost) {
            this.sniHost = sniHost;
            return this;
        }
        public String getSniHost() {
            return this.sniHost;
        }

        public CreateDomainRequestRedirect setWLProxyClientIp(Boolean WLProxyClientIp) {
            this.WLProxyClientIp = WLProxyClientIp;
            return this;
        }
        public Boolean getWLProxyClientIp() {
            return this.WLProxyClientIp;
        }

        public CreateDomainRequestRedirect setWebServerType(Boolean webServerType) {
            this.webServerType = webServerType;
            return this;
        }
        public Boolean getWebServerType() {
            return this.webServerType;
        }

        public CreateDomainRequestRedirect setWriteTimeout(Integer writeTimeout) {
            this.writeTimeout = writeTimeout;
            return this;
        }
        public Integer getWriteTimeout() {
            return this.writeTimeout;
        }

        public CreateDomainRequestRedirect setXClientIp(Boolean XClientIp) {
            this.XClientIp = XClientIp;
            return this;
        }
        public Boolean getXClientIp() {
            return this.XClientIp;
        }

        public CreateDomainRequestRedirect setXTrueIp(Boolean XTrueIp) {
            this.XTrueIp = XTrueIp;
            return this;
        }
        public Boolean getXTrueIp() {
            return this.XTrueIp;
        }

        public CreateDomainRequestRedirect setXffProto(Boolean xffProto) {
            this.xffProto = xffProto;
            return this;
        }
        public Boolean getXffProto() {
            return this.xffProto;
        }

    }

    public static class CreateDomainRequestTag extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>Tagkey1</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>TagValue1</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateDomainRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateDomainRequestTag self = new CreateDomainRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateDomainRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateDomainRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
