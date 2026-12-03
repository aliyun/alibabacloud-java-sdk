// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateOriginPoolRequest extends TeaModel {
    /**
     * <p>Specifies whether the origin address pool is enabled. Valid values:</p>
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
     * <p>The ID of the origin address pool. You can obtain the ID by calling the <a href="~~ListOriginPools~~">ListOriginPools</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1038520525196928</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The information about the origin servers added to the origin address pool. Pass multiple origin servers as an array.</p>
     */
    @NameInMap("Origins")
    public java.util.List<UpdateOriginPoolRequestOrigins> origins;

    /**
     * <p>The ID of the site. You can obtain the ID by calling the <a href="~~ListSites~~">ListSites</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>216558609793952</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static UpdateOriginPoolRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateOriginPoolRequest self = new UpdateOriginPoolRequest();
        return TeaModel.build(map, self);
    }

    public UpdateOriginPoolRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public UpdateOriginPoolRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateOriginPoolRequest setOrigins(java.util.List<UpdateOriginPoolRequestOrigins> origins) {
        this.origins = origins;
        return this;
    }
    public java.util.List<UpdateOriginPoolRequestOrigins> getOrigins() {
        return this.origins;
    }

    public UpdateOriginPoolRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public static class UpdateOriginPoolRequestOriginsAuthConf extends TeaModel {
        /**
         * <p>The AccessKey required for private authentication.</p>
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
         * <li>private_same_account: private same-account. Used when the origin server is an OSS origin server and the authentication type is same-account private authentication.</li>
         * <li>private_cross_account: private cross-account. Used when the origin server is an OSS origin server and the authentication type is cross-account private authentication.</li>
         * <li>private: private. Used when the origin server is an S3 origin server and the authentication type is private.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>The region of the origin server required when the origin server is AWS S3.</p>
         * 
         * <strong>example:</strong>
         * <p>us-east-1</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The SecretKey required for private authentication.</p>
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

        public static UpdateOriginPoolRequestOriginsAuthConf build(java.util.Map<String, ?> map) throws Exception {
            UpdateOriginPoolRequestOriginsAuthConf self = new UpdateOriginPoolRequestOriginsAuthConf();
            return TeaModel.build(map, self);
        }

        public UpdateOriginPoolRequestOriginsAuthConf setAccessKey(String accessKey) {
            this.accessKey = accessKey;
            return this;
        }
        public String getAccessKey() {
            return this.accessKey;
        }

        public UpdateOriginPoolRequestOriginsAuthConf setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public UpdateOriginPoolRequestOriginsAuthConf setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public UpdateOriginPoolRequestOriginsAuthConf setSecretKey(String secretKey) {
            this.secretKey = secretKey;
            return this;
        }
        public String getSecretKey() {
            return this.secretKey;
        }

        public UpdateOriginPoolRequestOriginsAuthConf setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class UpdateOriginPoolRequestOrigins extends TeaModel {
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
        public UpdateOriginPoolRequestOriginsAuthConf authConf;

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
         * <p>The request header included in back-to-origin requests. Only Host is supported.</p>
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
         * <li>follow: follows the IP version used by the client.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>round_robin</p>
         */
        @NameInMap("IpVersionPolicy")
        public String ipVersionPolicy;

        /**
         * <p>The name of the origin server. The name must be unique within an origin address pool.</p>
         * 
         * <strong>example:</strong>
         * <p>origin1</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The type of the origin server. Valid values:</p>
         * <ul>
         * <li>ip_domain: IP address or domain name origin server.</li>
         * <li>OSS: OSS origin server.</li>
         * <li>S3: AWS S3 origin server.</li>
         * <li>tunnel_route: tunnel route origin server. Set Address to an existing tunnel route ID. You do not need to specify InnerType or SourceInfo.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The weight. Valid values: integers from 0 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("Weight")
        public Integer weight;

        public static UpdateOriginPoolRequestOrigins build(java.util.Map<String, ?> map) throws Exception {
            UpdateOriginPoolRequestOrigins self = new UpdateOriginPoolRequestOrigins();
            return TeaModel.build(map, self);
        }

        public UpdateOriginPoolRequestOrigins setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public UpdateOriginPoolRequestOrigins setAuthConf(UpdateOriginPoolRequestOriginsAuthConf authConf) {
            this.authConf = authConf;
            return this;
        }
        public UpdateOriginPoolRequestOriginsAuthConf getAuthConf() {
            return this.authConf;
        }

        public UpdateOriginPoolRequestOrigins setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateOriginPoolRequestOrigins setHeader(Object header) {
            this.header = header;
            return this;
        }
        public Object getHeader() {
            return this.header;
        }

        public UpdateOriginPoolRequestOrigins setIpVersionPolicy(String ipVersionPolicy) {
            this.ipVersionPolicy = ipVersionPolicy;
            return this;
        }
        public String getIpVersionPolicy() {
            return this.ipVersionPolicy;
        }

        public UpdateOriginPoolRequestOrigins setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateOriginPoolRequestOrigins setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public UpdateOriginPoolRequestOrigins setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

}
