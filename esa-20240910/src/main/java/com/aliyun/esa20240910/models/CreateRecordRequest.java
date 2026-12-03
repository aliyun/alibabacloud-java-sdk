// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateRecordRequest extends TeaModel {
    /**
     * <p>The origin server authentication information for a CNAME record.</p>
     */
    @NameInMap("AuthConf")
    public CreateRecordRequestAuthConf authConf;

    /**
     * <p>The business scenario used to tag the DNS record. This parameter is required when proxy acceleration is enabled for the DNS record, which means the Proxied parameter is set to true. This parameter is not required when proxy acceleration is disabled, which means the Proxied parameter is set to false. Valid values:</p>
     * <ul>
     * <li><strong>image_video</strong>: video and image</li>
     * <li><strong>api</strong>: API</li>
     * <li><strong>web</strong>: web page</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>web</p>
     */
    @NameInMap("BizName")
    public String bizName;

    /**
     * <p>The description of the record. The description can be up to 100 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a remark.</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The DNS information of the record. The required content for this field varies based on the record type. For more information, see 
     * &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/2708761.html">Documentation</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/doc-detail/2708761.html">Documentation</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;value&quot;:&quot;2.2.2.2&quot;
     * }</p>
     */
    @NameInMap("Data")
    public CreateRecordRequestData data;

    /**
     * <p>The back-to-origin host policy. This policy takes effect when the record type is CNAME. Settings for the host header included in back-to-origin requests. There are two patterns:</p>
     * <ul>
     * <li><strong>follow_hostname</strong>: follows the host header of the request.</li>
     * <li><strong>follow_origin_domain</strong>: follows the Origin Domain Name.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>follow_origin_domain</p>
     */
    @NameInMap("HostPolicy")
    public String hostPolicy;

    /**
     * <p>The HTTP port. By default, port 80 is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>80,2052,2082,2086,2095,8080,8880</p>
     */
    @NameInMap("HttpPorts")
    public String httpPorts;

    /**
     * <p>The HTTPS port. By default, port 443 is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>443,2053,2083,2087,2096,8443</p>
     */
    @NameInMap("HttpsPorts")
    public String httpsPorts;

    /**
     * <p>Specifies whether to enable proxy acceleration for the record. You can enable proxy acceleration only for CNAME, A, or AAAA records. This means the Type parameter must be set to CNAME, A, or AAAA. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Enables proxy acceleration.</li>
     * <li><strong>false</strong>: Disables proxy acceleration.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Proxied")
    public Boolean proxied;

    /**
     * <p>The name of the record.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("RecordName")
    public String recordName;

    /**
     * <p>The site ID. You can obtain the site ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    /**
     * <p>The origin server type for a CNAME record. This parameter is required when you add a CNAME record, which means the Type parameter is set to CNAME. Valid values:</p>
     * <ul>
     * <li><strong>OSS</strong>: OSS origin server</li>
     * <li><strong>S3</strong>: S3 origin server</li>
     * <li><strong>LB</strong>: load balancing origin server</li>
     * <li><strong>OP</strong>: source IPAM pool origin server</li>
     * <li><strong>Domain</strong>: regular domain name origin server</li>
     * <li><strong>tunnel_route</strong>: tunnel routing origin server. In this case, the Type parameter must be set to CNAME, the Proxied parameter must be set to true, and you must specify an existing tunnel routing by using the Data.TunnelRouteId parameter.</li>
     * </ul>
     * <p>If this parameter is not specified or is left empty, the default value is Domain, which indicates a regular domain name origin server.</p>
     * 
     * <strong>example:</strong>
     * <p>OSS</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The time-to-live (TTL) of the record, in seconds. A value of 1 indicates that the TTL is automatic.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("Ttl")
    public Integer ttl;

    /**
     * <p>The DNS record type, such as <strong>A/AAAA</strong>, <strong>CNAME</strong>, or <strong>TXT</strong>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>A/AAAA</p>
     */
    @NameInMap("Type")
    public String type;

    public static CreateRecordRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateRecordRequest self = new CreateRecordRequest();
        return TeaModel.build(map, self);
    }

    public CreateRecordRequest setAuthConf(CreateRecordRequestAuthConf authConf) {
        this.authConf = authConf;
        return this;
    }
    public CreateRecordRequestAuthConf getAuthConf() {
        return this.authConf;
    }

    public CreateRecordRequest setBizName(String bizName) {
        this.bizName = bizName;
        return this;
    }
    public String getBizName() {
        return this.bizName;
    }

    public CreateRecordRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public CreateRecordRequest setData(CreateRecordRequestData data) {
        this.data = data;
        return this;
    }
    public CreateRecordRequestData getData() {
        return this.data;
    }

    public CreateRecordRequest setHostPolicy(String hostPolicy) {
        this.hostPolicy = hostPolicy;
        return this;
    }
    public String getHostPolicy() {
        return this.hostPolicy;
    }

    public CreateRecordRequest setHttpPorts(String httpPorts) {
        this.httpPorts = httpPorts;
        return this;
    }
    public String getHttpPorts() {
        return this.httpPorts;
    }

    public CreateRecordRequest setHttpsPorts(String httpsPorts) {
        this.httpsPorts = httpsPorts;
        return this;
    }
    public String getHttpsPorts() {
        return this.httpsPorts;
    }

    public CreateRecordRequest setProxied(Boolean proxied) {
        this.proxied = proxied;
        return this;
    }
    public Boolean getProxied() {
        return this.proxied;
    }

    public CreateRecordRequest setRecordName(String recordName) {
        this.recordName = recordName;
        return this;
    }
    public String getRecordName() {
        return this.recordName;
    }

    public CreateRecordRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public CreateRecordRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public CreateRecordRequest setTtl(Integer ttl) {
        this.ttl = ttl;
        return this;
    }
    public Integer getTtl() {
        return this.ttl;
    }

    public CreateRecordRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public static class CreateRecordRequestAuthConf extends TeaModel {
        /**
         * <p>The AccessKey ID of the account to which the origin server belongs. This parameter is required when the origin server type is OSS and the authentication type is private read across accounts, or when the origin server type is S3 and the authentication type is private read.</p>
         * 
         * <strong>example:</strong>
         * <p>u0Nkg5gBK*******QF5wvKMM504JUHt</p>
         */
        @NameInMap("AccessKey")
        public String accessKey;

        /**
         * <p>The origin server authentication type. Different origin server types support different authentication types. The origin server type refers to the SourceType parameter in this operation. This parameter is required when the origin server type is OSS or S3. Valid values:</p>
         * <ul>
         * <li><strong>public</strong>: public read. Select this value when the origin server type is OSS or S3 and the origin server allows public read access.</li>
         * <li><strong>private</strong>: private read. Select this value when the origin server type is S3 and the origin server allows private read access.</li>
         * <li><strong>private_same_account</strong>: private read within the same account. Select this value when the origin server type is OSS, the origin server belongs to the same Alibaba Cloud account, and the origin server allows private read access.</li>
         * <li><strong>private_cross_account</strong>: private read across accounts. Select this value when the origin server type is OSS, the origin server belongs to a different Alibaba Cloud account, and the origin server allows private read access.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>private</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>The region to which the origin server belongs. This parameter is required when the origin server type is S3. You can obtain the region information from the official website of S3.</p>
         * 
         * <strong>example:</strong>
         * <p>us-east-1</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The AccessKey secret of the account to which the origin server belongs. This parameter is required when the origin server type is OSS and the authentication type is private read across accounts, or when the origin server type is S3 and the authentication type is private read.</p>
         * 
         * <strong>example:</strong>
         * <p>VIxuvJSA2S03f******kp208dy5w7</p>
         */
        @NameInMap("SecretKey")
        public String secretKey;

        /**
         * <p>The signature algorithm version. This parameter is required when the origin server type is S3 and the authentication type is private read. Valid values:</p>
         * <ul>
         * <li><strong>v2</strong></li>
         * <li><strong>v4</strong></li>
         * </ul>
         * <p>If this parameter is not specified, the default value is v4.</p>
         * 
         * <strong>example:</strong>
         * <p>v4</p>
         */
        @NameInMap("Version")
        public String version;

        public static CreateRecordRequestAuthConf build(java.util.Map<String, ?> map) throws Exception {
            CreateRecordRequestAuthConf self = new CreateRecordRequestAuthConf();
            return TeaModel.build(map, self);
        }

        public CreateRecordRequestAuthConf setAccessKey(String accessKey) {
            this.accessKey = accessKey;
            return this;
        }
        public String getAccessKey() {
            return this.accessKey;
        }

        public CreateRecordRequestAuthConf setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public CreateRecordRequestAuthConf setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public CreateRecordRequestAuthConf setSecretKey(String secretKey) {
            this.secretKey = secretKey;
            return this;
        }
        public String getSecretKey() {
            return this.secretKey;
        }

        public CreateRecordRequestAuthConf setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class CreateRecordRequestData extends TeaModel {
        /**
         * <p>The encryption algorithm used by the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter is required when you add a CERT or SSHFP record.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Algorithm")
        public Integer algorithm;

        /**
         * <p>The public key certificate information of the record. This parameter is required when you add a CERT, SMIMEA, or TLSA record.</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdGFkYWxrcw==</p>
         */
        @NameInMap("Certificate")
        public String certificate;

        /**
         * <p>The public key fingerprint value of the record. This parameter is required when you add an SSHFP record.</p>
         * 
         * <strong>example:</strong>
         * <p>abcdef1234567890</p>
         */
        @NameInMap("Fingerprint")
        public String fingerprint;

        /**
         * <p>The flag of the record. For a CAA record, the flag indicates its priority and processing method. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter is required when you add a CAA record.</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("Flag")
        public Integer flag;

        /**
         * <p>The key tag of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter is required when you add a CERT record.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("KeyTag")
        public Integer keyTag;

        /**
         * <p>The algorithm policy used to match or verify the certificate for the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter is required when you add an SMIMEA or TLSA record.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MatchingType")
        public Integer matchingType;

        /**
         * <p>The port of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter is required when you add an SRV record.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Port")
        public Integer port;

        /**
         * <p>The priority of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. A smaller value indicates a higher priority. This parameter is required when you add an MX, SRV, or URI record.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        /**
         * <p>The type of the certificate or public key used by the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter is required when you add an SMIMEA or TLSA record.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Selector")
        public Integer selector;

        /**
         * <p>The tag of the record. For a CAA record, the tag indicates its specific type and purpose. This parameter is required when you add a CAA record. Valid values:</p>
         * <ul>
         * <li><strong>issue</strong>: authorizes a specific CA to issue certificates for the domain name. This is typically followed by the domain name of the CA.</li>
         * <li><strong>issuewild</strong>: authorizes a specific CA to issue wildcard certificates for the domain name, such as *.example.com.</li>
         * <li><strong>iodef</strong>: specifies a URI to receive reports about CAA record violations.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>issue</p>
         */
        @NameInMap("Tag")
        public String tag;

        /**
         * <p>The ID of the referenced tunnel route. This parameter is required when the SourceType parameter is set to tunnel_route. In this case, the Type parameter must be set to CNAME and the Proxied parameter must be set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567891</p>
         */
        @NameInMap("TunnelRouteId")
        public Long tunnelRouteId;

        /**
         * <p>The certificate type for a CERT record, or the public key type for an SSHFP record. This parameter is required when you add a CERT or SSHFP record.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Type")
        public Integer type;

        /**
         * <p>The usage identifier of the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter is required when you add an SMIMEA or TLSA record.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Usage")
        public Integer usage;

        /**
         * <p>The value or partial content of the record. This parameter is required when the record type is A/AAAA, CNAME, NS, MX, TXT, CAA, SRV, or URI. This parameter has different meanings for different record types:</p>
         * <ul>
         * <li><strong>A/AAAA</strong>: the destination IP address. If multiple IP addresses are specified, separate them with commas (,). At least one IPv4 address is required.</li>
         * <li><strong>CNAME</strong>: the destination domain name.</li>
         * <li><strong>NS</strong>: the name server of the specified domain name.</li>
         * <li><strong>MX</strong>: the valid domain name of the destination mail server.</li>
         * <li><strong>TXT</strong>: a valid text string.</li>
         * <li><strong>CAA</strong>: the valid domain name of the certification authority (CA).</li>
         * <li><strong>SRV</strong>: the valid domain name of the destination host.</li>
         * <li><strong>URI</strong>: a valid URI string.</li>
         * </ul>
         * <p>This parameter is not required when the SourceType parameter is set to tunnel_route. The server automatically populates this parameter with the CNAME of the referenced VPC tunnel.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        @NameInMap("Value")
        public String value;

        /**
         * <p>The weight of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter is required when you add an SRV or URI record.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Weight")
        public Integer weight;

        public static CreateRecordRequestData build(java.util.Map<String, ?> map) throws Exception {
            CreateRecordRequestData self = new CreateRecordRequestData();
            return TeaModel.build(map, self);
        }

        public CreateRecordRequestData setAlgorithm(Integer algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        public Integer getAlgorithm() {
            return this.algorithm;
        }

        public CreateRecordRequestData setCertificate(String certificate) {
            this.certificate = certificate;
            return this;
        }
        public String getCertificate() {
            return this.certificate;
        }

        public CreateRecordRequestData setFingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
            return this;
        }
        public String getFingerprint() {
            return this.fingerprint;
        }

        public CreateRecordRequestData setFlag(Integer flag) {
            this.flag = flag;
            return this;
        }
        public Integer getFlag() {
            return this.flag;
        }

        public CreateRecordRequestData setKeyTag(Integer keyTag) {
            this.keyTag = keyTag;
            return this;
        }
        public Integer getKeyTag() {
            return this.keyTag;
        }

        public CreateRecordRequestData setMatchingType(Integer matchingType) {
            this.matchingType = matchingType;
            return this;
        }
        public Integer getMatchingType() {
            return this.matchingType;
        }

        public CreateRecordRequestData setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public CreateRecordRequestData setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public CreateRecordRequestData setSelector(Integer selector) {
            this.selector = selector;
            return this;
        }
        public Integer getSelector() {
            return this.selector;
        }

        public CreateRecordRequestData setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public CreateRecordRequestData setTunnelRouteId(Long tunnelRouteId) {
            this.tunnelRouteId = tunnelRouteId;
            return this;
        }
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        public CreateRecordRequestData setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

        public CreateRecordRequestData setUsage(Integer usage) {
            this.usage = usage;
            return this;
        }
        public Integer getUsage() {
            return this.usage;
        }

        public CreateRecordRequestData setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public CreateRecordRequestData setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

}
