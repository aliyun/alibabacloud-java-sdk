// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateOriginPoolRequest extends TeaModel {
    /**
     * <p>Specifies whether the origin pool is enabled. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Enabled")
    public Boolean enabled;

    /**
     * <p>The name of the origin pool. The name must be unique within a site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pool1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The origin servers added to the origin pool. Specify multiple origin servers as an array.</p>
     */
    @NameInMap("Origins")
    public java.util.List<CreateOriginPoolRequestOrigins> origins;

    /**
     * <p>The site ID. You can call the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation to obtain the site ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>21655860979****</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static CreateOriginPoolRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateOriginPoolRequest self = new CreateOriginPoolRequest();
        return TeaModel.build(map, self);
    }

    public CreateOriginPoolRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public CreateOriginPoolRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateOriginPoolRequest setOrigins(java.util.List<CreateOriginPoolRequestOrigins> origins) {
        this.origins = origins;
        return this;
    }
    public java.util.List<CreateOriginPoolRequestOrigins> getOrigins() {
        return this.origins;
    }

    public CreateOriginPoolRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public static class CreateOriginPoolRequestOriginsAuthConf extends TeaModel {
        /**
         * <p>The access key required for private authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>yourAccessKeyID</p>
         */
        @NameInMap("AccessKey")
        public String accessKey;

        /**
         * <p>The authentication type. Valid values:</p>
         * <ul>
         * <li>public: public read/write. Used when the origin server is an OSS or S3 origin server with public read/write access.</li>
         * <li>private_same_account: private access within the same account. Used when the origin server is an OSS origin server and the authentication type is private access within the same account.</li>
         * <li>private_cross_account: private access across accounts. Used when the origin server is an OSS origin server and the authentication type is private access across accounts.</li>
         * <li>private: private access. Used when the origin server is an S3 origin server and the authentication type is private access.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>The origin server region required when the origin server is AWS S3.</p>
         * 
         * <strong>example:</strong>
         * <p>us-east-1</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The secret key required for private authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>yourAccessKeySecret</p>
         */
        @NameInMap("SecretKey")
        public String secretKey;

        /**
         * <p>The signature version required when the origin server is AWS S3.</p>
         * 
         * <strong>example:</strong>
         * <p>v2</p>
         */
        @NameInMap("Version")
        public String version;

        public static CreateOriginPoolRequestOriginsAuthConf build(java.util.Map<String, ?> map) throws Exception {
            CreateOriginPoolRequestOriginsAuthConf self = new CreateOriginPoolRequestOriginsAuthConf();
            return TeaModel.build(map, self);
        }

        public CreateOriginPoolRequestOriginsAuthConf setAccessKey(String accessKey) {
            this.accessKey = accessKey;
            return this;
        }
        public String getAccessKey() {
            return this.accessKey;
        }

        public CreateOriginPoolRequestOriginsAuthConf setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public CreateOriginPoolRequestOriginsAuthConf setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public CreateOriginPoolRequestOriginsAuthConf setSecretKey(String secretKey) {
            this.secretKey = secretKey;
            return this;
        }
        public String getSecretKey() {
            return this.secretKey;
        }

        public CreateOriginPoolRequestOriginsAuthConf setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class CreateOriginPoolRequestOrigins extends TeaModel {
        /**
         * <p>The addresses of the origin server, such as <a href="http://www.example.com">www.example.com</a>. If Type is set to tunnel_route, enter the decimal character string of an existing tunnel routing ID.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        @NameInMap("Address")
        public String address;

        /**
         * <p>The authentication information. If the origin server is an OSS or S3 origin server that requires authentication, you must specify the authentication configuration.</p>
         */
        @NameInMap("AuthConf")
        public CreateOriginPoolRequestOriginsAuthConf authConf;

        /**
         * <p>Specifies whether the origin server is enabled. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>The request header included in back-to-origin requests. Only the Host header is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *         &quot;Host&quot;: [
         *           &quot;example.com&quot;
         *         ]
         *       }</p>
         */
        @NameInMap("Header")
        public Object header;

        /**
         * <p>The IP protocol version used for back-to-origin requests. Valid values:</p>
         * <ul>
         * <li>round_robin: the default policy. Randomly polls IPv4 or IPv6 origin servers.</li>
         * <li>ipv4_first: prioritizes IPv4 origin servers.</li>
         * <li>ipv6_first: prioritizes IPv6 origin servers.</li>
         * <li>follow: prioritizes the IP version used by the client.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>round_robin</p>
         */
        @NameInMap("IpVersionPolicy")
        public String ipVersionPolicy;

        /**
         * <p>The name of the origin server. The name must be unique within an origin pool.</p>
         * 
         * <strong>example:</strong>
         * <p>origin1</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The type of the origin server. Valid values:</p>
         * <ul>
         * <li>ip_domain: an origin server specified by an IP address or a domain name.</li>
         * <li>OSS: an OSS origin server.</li>
         * <li>S3: an AWS S3 origin server.</li>
         * <li>tunnel_route: a tunnel route origin server. Set Address to an existing tunnel route ID. You do not need to specify InnerType and SourceInfo.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ip_domain</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The weight of the origin server. Valid values: integers from 0 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("Weight")
        public Integer weight;

        public static CreateOriginPoolRequestOrigins build(java.util.Map<String, ?> map) throws Exception {
            CreateOriginPoolRequestOrigins self = new CreateOriginPoolRequestOrigins();
            return TeaModel.build(map, self);
        }

        public CreateOriginPoolRequestOrigins setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public CreateOriginPoolRequestOrigins setAuthConf(CreateOriginPoolRequestOriginsAuthConf authConf) {
            this.authConf = authConf;
            return this;
        }
        public CreateOriginPoolRequestOriginsAuthConf getAuthConf() {
            return this.authConf;
        }

        public CreateOriginPoolRequestOrigins setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateOriginPoolRequestOrigins setHeader(Object header) {
            this.header = header;
            return this;
        }
        public Object getHeader() {
            return this.header;
        }

        public CreateOriginPoolRequestOrigins setIpVersionPolicy(String ipVersionPolicy) {
            this.ipVersionPolicy = ipVersionPolicy;
            return this;
        }
        public String getIpVersionPolicy() {
            return this.ipVersionPolicy;
        }

        public CreateOriginPoolRequestOrigins setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateOriginPoolRequestOrigins setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateOriginPoolRequestOrigins setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

}
