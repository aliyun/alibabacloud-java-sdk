// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class DescribeDomainResourceResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>39499F01-19D9-4EA4-A0E9-C6014BA5CDBE</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of forwarding rules for website services returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    /**
     * <p>The configurations of the forwarding rules for website services.</p>
     */
    @NameInMap("WebRules")
    public java.util.List<DescribeDomainResourceResponseBodyWebRules> webRules;

    public static DescribeDomainResourceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainResourceResponseBody self = new DescribeDomainResourceResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDomainResourceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeDomainResourceResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public DescribeDomainResourceResponseBody setWebRules(java.util.List<DescribeDomainResourceResponseBodyWebRules> webRules) {
        this.webRules = webRules;
        return this;
    }
    public java.util.List<DescribeDomainResourceResponseBodyWebRules> getWebRules() {
        return this.webRules;
    }

    public static class DescribeDomainResourceResponseBodyWebRulesProxyTypes extends TeaModel {
        /**
         * <p>The ports used by the website to provide external services.</p>
         */
        @NameInMap("ProxyPorts")
        public java.util.List<String> proxyPorts;

        /**
         * <p>The protocol type used by the website to provide external services. Valid values:</p>
         * <ul>
         * <li><strong>http</strong>: HTTP.</li>
         * <li><strong>https</strong>: HTTPS.</li>
         * <li><strong>websocket</strong>: WebSocket.</li>
         * <li><strong>websockets</strong>: WebSockets.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>http</p>
         */
        @NameInMap("ProxyType")
        public String proxyType;

        public static DescribeDomainResourceResponseBodyWebRulesProxyTypes build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainResourceResponseBodyWebRulesProxyTypes self = new DescribeDomainResourceResponseBodyWebRulesProxyTypes();
            return TeaModel.build(map, self);
        }

        public DescribeDomainResourceResponseBodyWebRulesProxyTypes setProxyPorts(java.util.List<String> proxyPorts) {
            this.proxyPorts = proxyPorts;
            return this;
        }
        public java.util.List<String> getProxyPorts() {
            return this.proxyPorts;
        }

        public DescribeDomainResourceResponseBodyWebRulesProxyTypes setProxyType(String proxyType) {
            this.proxyType = proxyType;
            return this;
        }
        public String getProxyType() {
            return this.proxyType;
        }

    }

    public static class DescribeDomainResourceResponseBodyWebRules extends TeaModel {
        /**
         * <p>The IP addresses in the blacklist for the domain name.</p>
         */
        @NameInMap("BlackList")
        public java.util.List<String> blackList;

        /**
         * <p>Indicates whether Frequency Control protection is enabled. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enabled.</li>
         * <li><strong>false</strong>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CcEnabled")
        public Boolean ccEnabled;

        /**
         * <p>Indicates whether custom Frequency Control protection is enabled. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enabled.</li>
         * <li><strong>false</strong>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CcRuleEnabled")
        public Boolean ccRuleEnabled;

        /**
         * <p>The mode of Frequency Control protection. Valid values:</p>
         * <ul>
         * <li><strong>default</strong>: Normal mode.</li>
         * <li><strong>gf_under_attack</strong>: Emergency mode.</li>
         * <li><strong>gf_sos_verify</strong>: Strict mode.</li>
         * <li><strong>gf_sos_enhance</strong>: Super Strict mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("CcTemplate")
        public String ccTemplate;

        /**
         * <p>The name of the SSL certificate used by the domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>49944XX.pem</p>
         */
        @NameInMap("CertName")
        public String certName;

        /**
         * <p>The CNAME record assigned by Anti-DDoS Pro or Anti-DDoS Premium to the domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>0ekb69x3j9wvXXXX.aliyunddosXXXX.com</p>
         */
        @NameInMap("Cname")
        public String cname;

        /**
         * <p>The custom cipher suites.</p>
         */
        @NameInMap("CustomCiphers")
        public java.util.List<String> customCiphers;

        /**
         * <p>The domain name of the website service.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>Indicates whether HTTP/2 is enabled. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enabled.</li>
         * <li><strong>false</strong>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Http2Enable")
        public Boolean http2Enable;

        /**
         * <p>Indicates whether HTTPS force redirect is enabled. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enabled.</li>
         * <li><strong>false</strong>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Http2HttpsEnable")
        public Boolean http2HttpsEnable;

        /**
         * <p>Indicates whether HTTP back-to-origin is enabled. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enabled.</li>
         * <li><strong>false</strong>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Https2HttpEnable")
        public Boolean https2HttpEnable;

        /**
         * <p>The advanced HTTPS settings. These settings take effect only when the website protocol type supports HTTPS (the value of <strong>ProxyType</strong> includes <strong>https</strong>). The value is a JSON string that contains the following fields:</p>
         * <ul>
         * <li><strong>Http2https</strong>: Integer type | Indicates whether HTTPS force redirect is enabled. Valid values: <strong>0</strong> (disabled) and <strong>1</strong> (enabled).</li>
         * <li><strong>Https2http</strong>: Integer type | Indicates whether HTTP back-to-origin is enabled. Valid values: <strong>0</strong> (disabled) and <strong>1</strong> (enabled).</li>
         * <li><strong>Http2</strong>: Integer type | Indicates whether HTTP/2 is enabled. Valid values: <strong>0</strong> (disabled) and <strong>1</strong> (enabled).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Https2http&quot;:0,&quot;Http2&quot;:0,&quot;Http2https&quot;:0}</p>
         */
        @NameInMap("HttpsExt")
        public String httpsExt;

        /**
         * <p>The IDs of the Anti-DDoS Pro or Anti-DDoS Premium instances associated with the domain name.</p>
         */
        @NameInMap("InstanceIds")
        public java.util.List<String> instanceIds;

        /**
         * <p>Indicates whether Online Certificate Status Protocol (OCSP) is enabled. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enabled.</li>
         * <li><strong>false</strong>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("OcspEnabled")
        public Boolean ocspEnabled;

        /**
         * <p>The type of the back-to-origin load balancing algorithm. Valid values:</p>
         * <ul>
         * <li><strong>ip_hash</strong>: IP hash algorithm. This algorithm maps requests based on the source IP addresses and directs all requests from the same IP address to the same origin server.</li>
         * <li><strong>rr</strong>: Round-robin algorithm. This algorithm is used to allocate requests to different origin servers in turn.</li>
         * <li><strong>least_time</strong>: Least-time algorithm. This algorithm uses intelligent DNS resolution capability to ensure the shortest latency for service traffic across the entire link from the protection node to the origin server when you forward the traffic back.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ip_hash</p>
         */
        @NameInMap("PolicyMode")
        public String policyMode;

        /**
         * <p>Indicates whether Anti-DDoS Pro or Anti-DDoS Premium forwards traffic for the website service. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Traffic is forwarded.</li>
         * <li><strong>false</strong>: Traffic forwarding is stopped.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ProxyEnabled")
        public Boolean proxyEnabled;

        /**
         * <p>The protocol and port configurations of the website.</p>
         */
        @NameInMap("ProxyTypes")
        public java.util.List<DescribeDomainResourceResponseBodyWebRulesProxyTypes> proxyTypes;

        /**
         * <p>The reason why the domain name is penalized for violations. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: The domain name does not have an ICP filing.</li>
         * <li><strong>2</strong>: The business operated by the domain name does not meet regulatory requirements.</li>
         * </ul>
         * <p>If both reasons <strong>1</strong> and <strong>2</strong> apply, this parameter returns <strong>2</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PunishReason")
        public Integer punishReason;

        /**
         * <p>Indicates whether the domain name is penalized for violations. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The domain name is penalized. You can check the <strong>PunishReason</strong> parameter for the specific reason.</li>
         * <li><strong>false</strong>: The domain name is not penalized.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("PunishStatus")
        public Boolean punishStatus;

        /**
         * <p>The addresses of the origin servers.</p>
         */
        @NameInMap("RealServers")
        public java.util.List<String> realServers;

        /**
         * <p>The address type of the origin server. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: IP address.</li>
         * <li><strong>1</strong>: domain name.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("RsType")
        public Integer rsType;

        /**
         * <p>Indicates whether TLS 1.3 is enabled. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enabled.</li>
         * <li><strong>false</strong>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Ssl13Enabled")
        public Boolean ssl13Enabled;

        /**
         * <p>The type of the cipher suite. Valid values:</p>
         * <ul>
         * <li><strong>default</strong>: custom cipher suite.</li>
         * <li><strong>all</strong>: all cipher suites.</li>
         * <li><strong>strong</strong>: strong cipher suite.</li>
         * <li><strong>improved</strong>: enhanced cipher suite.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("SslCiphers")
        public String sslCiphers;

        /**
         * <p>The TLS version. Valid values:</p>
         * <ul>
         * <li><strong>tls1.0</strong>: TLS 1.0 and later.</li>
         * <li><strong>tls1.1</strong>: TLS 1.1 and later.</li>
         * <li><strong>tls1.2</strong>: TLS 1.2 and later.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>tls1.0</p>
         */
        @NameInMap("SslProtocols")
        public String sslProtocols;

        /**
         * <p>The IP addresses in the whitelist for the domain name.</p>
         */
        @NameInMap("WhiteList")
        public java.util.List<String> whiteList;

        public static DescribeDomainResourceResponseBodyWebRules build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainResourceResponseBodyWebRules self = new DescribeDomainResourceResponseBodyWebRules();
            return TeaModel.build(map, self);
        }

        public DescribeDomainResourceResponseBodyWebRules setBlackList(java.util.List<String> blackList) {
            this.blackList = blackList;
            return this;
        }
        public java.util.List<String> getBlackList() {
            return this.blackList;
        }

        public DescribeDomainResourceResponseBodyWebRules setCcEnabled(Boolean ccEnabled) {
            this.ccEnabled = ccEnabled;
            return this;
        }
        public Boolean getCcEnabled() {
            return this.ccEnabled;
        }

        public DescribeDomainResourceResponseBodyWebRules setCcRuleEnabled(Boolean ccRuleEnabled) {
            this.ccRuleEnabled = ccRuleEnabled;
            return this;
        }
        public Boolean getCcRuleEnabled() {
            return this.ccRuleEnabled;
        }

        public DescribeDomainResourceResponseBodyWebRules setCcTemplate(String ccTemplate) {
            this.ccTemplate = ccTemplate;
            return this;
        }
        public String getCcTemplate() {
            return this.ccTemplate;
        }

        public DescribeDomainResourceResponseBodyWebRules setCertName(String certName) {
            this.certName = certName;
            return this;
        }
        public String getCertName() {
            return this.certName;
        }

        public DescribeDomainResourceResponseBodyWebRules setCname(String cname) {
            this.cname = cname;
            return this;
        }
        public String getCname() {
            return this.cname;
        }

        public DescribeDomainResourceResponseBodyWebRules setCustomCiphers(java.util.List<String> customCiphers) {
            this.customCiphers = customCiphers;
            return this;
        }
        public java.util.List<String> getCustomCiphers() {
            return this.customCiphers;
        }

        public DescribeDomainResourceResponseBodyWebRules setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public DescribeDomainResourceResponseBodyWebRules setHttp2Enable(Boolean http2Enable) {
            this.http2Enable = http2Enable;
            return this;
        }
        public Boolean getHttp2Enable() {
            return this.http2Enable;
        }

        public DescribeDomainResourceResponseBodyWebRules setHttp2HttpsEnable(Boolean http2HttpsEnable) {
            this.http2HttpsEnable = http2HttpsEnable;
            return this;
        }
        public Boolean getHttp2HttpsEnable() {
            return this.http2HttpsEnable;
        }

        public DescribeDomainResourceResponseBodyWebRules setHttps2HttpEnable(Boolean https2HttpEnable) {
            this.https2HttpEnable = https2HttpEnable;
            return this;
        }
        public Boolean getHttps2HttpEnable() {
            return this.https2HttpEnable;
        }

        public DescribeDomainResourceResponseBodyWebRules setHttpsExt(String httpsExt) {
            this.httpsExt = httpsExt;
            return this;
        }
        public String getHttpsExt() {
            return this.httpsExt;
        }

        public DescribeDomainResourceResponseBodyWebRules setInstanceIds(java.util.List<String> instanceIds) {
            this.instanceIds = instanceIds;
            return this;
        }
        public java.util.List<String> getInstanceIds() {
            return this.instanceIds;
        }

        public DescribeDomainResourceResponseBodyWebRules setOcspEnabled(Boolean ocspEnabled) {
            this.ocspEnabled = ocspEnabled;
            return this;
        }
        public Boolean getOcspEnabled() {
            return this.ocspEnabled;
        }

        public DescribeDomainResourceResponseBodyWebRules setPolicyMode(String policyMode) {
            this.policyMode = policyMode;
            return this;
        }
        public String getPolicyMode() {
            return this.policyMode;
        }

        public DescribeDomainResourceResponseBodyWebRules setProxyEnabled(Boolean proxyEnabled) {
            this.proxyEnabled = proxyEnabled;
            return this;
        }
        public Boolean getProxyEnabled() {
            return this.proxyEnabled;
        }

        public DescribeDomainResourceResponseBodyWebRules setProxyTypes(java.util.List<DescribeDomainResourceResponseBodyWebRulesProxyTypes> proxyTypes) {
            this.proxyTypes = proxyTypes;
            return this;
        }
        public java.util.List<DescribeDomainResourceResponseBodyWebRulesProxyTypes> getProxyTypes() {
            return this.proxyTypes;
        }

        public DescribeDomainResourceResponseBodyWebRules setPunishReason(Integer punishReason) {
            this.punishReason = punishReason;
            return this;
        }
        public Integer getPunishReason() {
            return this.punishReason;
        }

        public DescribeDomainResourceResponseBodyWebRules setPunishStatus(Boolean punishStatus) {
            this.punishStatus = punishStatus;
            return this;
        }
        public Boolean getPunishStatus() {
            return this.punishStatus;
        }

        public DescribeDomainResourceResponseBodyWebRules setRealServers(java.util.List<String> realServers) {
            this.realServers = realServers;
            return this;
        }
        public java.util.List<String> getRealServers() {
            return this.realServers;
        }

        public DescribeDomainResourceResponseBodyWebRules setRsType(Integer rsType) {
            this.rsType = rsType;
            return this;
        }
        public Integer getRsType() {
            return this.rsType;
        }

        public DescribeDomainResourceResponseBodyWebRules setSsl13Enabled(Boolean ssl13Enabled) {
            this.ssl13Enabled = ssl13Enabled;
            return this;
        }
        public Boolean getSsl13Enabled() {
            return this.ssl13Enabled;
        }

        public DescribeDomainResourceResponseBodyWebRules setSslCiphers(String sslCiphers) {
            this.sslCiphers = sslCiphers;
            return this;
        }
        public String getSslCiphers() {
            return this.sslCiphers;
        }

        public DescribeDomainResourceResponseBodyWebRules setSslProtocols(String sslProtocols) {
            this.sslProtocols = sslProtocols;
            return this;
        }
        public String getSslProtocols() {
            return this.sslProtocols;
        }

        public DescribeDomainResourceResponseBodyWebRules setWhiteList(java.util.List<String> whiteList) {
            this.whiteList = whiteList;
            return this;
        }
        public java.util.List<String> getWhiteList() {
            return this.whiteList;
        }

    }

}
