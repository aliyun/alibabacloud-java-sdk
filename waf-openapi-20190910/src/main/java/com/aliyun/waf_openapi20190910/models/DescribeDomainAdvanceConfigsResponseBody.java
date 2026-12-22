// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeDomainAdvanceConfigsResponseBody extends TeaModel {
    /**
     * <p>The detailed configuration information of the domain names.</p>
     */
    @NameInMap("DomainConfigs")
    public java.util.List<DescribeDomainAdvanceConfigsResponseBodyDomainConfigs> domainConfigs;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeDomainAdvanceConfigsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainAdvanceConfigsResponseBody self = new DescribeDomainAdvanceConfigsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDomainAdvanceConfigsResponseBody setDomainConfigs(java.util.List<DescribeDomainAdvanceConfigsResponseBodyDomainConfigs> domainConfigs) {
        this.domainConfigs = domainConfigs;
        return this;
    }
    public java.util.List<DescribeDomainAdvanceConfigsResponseBodyDomainConfigs> getDomainConfigs() {
        return this.domainConfigs;
    }

    public DescribeDomainAdvanceConfigsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile extends TeaModel {
        /**
         * <p>The certificate status, which indicates the HTTPS protocol status. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: abnormal, such as no certificate uploaded or the uploaded certificate is invalid</p>
         * </li>
         * <li><p><strong>1</strong>: normal, which indicates that a valid certificate is uploaded</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CertStatus")
        public Integer certStatus;

        /**
         * <p>The cluster type of the WAF instance. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong> (default): physical cluster</p>
         * </li>
         * <li><p><strong>1</strong>: virtual cluster, which refers to a WAF exclusive cluster</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ClusterType")
        public Integer clusterType;

        /**
         * <p>The CNAME address assigned by the WAF instance for the domain name configuration.</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong>dsbpkt75zeiok5mta2j5l7hggcrm.</strong></strong>.com</p>
         */
        @NameInMap("Cname")
        public String cname;

        /**
         * <p>Specifies whether an exclusive IP address is used. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: no</p>
         * </li>
         * <li><p><strong>1</strong>: yes</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ExclusiveVipStatus")
        public Integer exclusiveVipStatus;

        /**
         * <p>Specifies whether intelligent load balancing is enabled. Valid values:</p>
         * <ul>
         * <li><p><strong>off</strong>: no</p>
         * </li>
         * <li><p><strong>on</strong>: yes</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("GSLBStatus")
        public String GSLBStatus;

        /**
         * <p>The list of HTTP 2.0 ports.</p>
         */
        @NameInMap("Http2Port")
        public java.util.List<Integer> http2Port;

        /**
         * <p>The list of HTTP ports.</p>
         */
        @NameInMap("HttpPort")
        public java.util.List<Integer> httpPort;

        /**
         * <p>The list of HTTPS ports.</p>
         */
        @NameInMap("HttpsPort")
        public java.util.List<Integer> httpsPort;

        /**
         * <p>Specifies whether IPv6 security protection is started. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: shutdown</p>
         * </li>
         * <li><p><strong>1</strong>: started</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Ipv6Status")
        public Integer ipv6Status;

        /**
         * <p>The type of the CNAME parse record. Valid values:</p>
         * <ul>
         * <li><p><strong>-1</strong>: points to the origin server</p>
         * </li>
         * <li><p><strong>0</strong>: points to the IP address of the WAF instance</p>
         * </li>
         * <li><p><strong>1</strong>: points to the virtual cluster IP address of WAF</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ResolvedType")
        public Integer resolvedType;

        /**
         * <p>The list of origin server addresses.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;39.XX.XX.197&quot;]</p>
         */
        @NameInMap("Rs")
        public java.util.List<String> rs;

        /**
         * <p>The service status of the IP address of the WAF instance or the virtual cluster IP address of WAF that is currently in use. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: normal</p>
         * </li>
         * <li><p><strong>1</strong>: scrubs traffic</p>
         * </li>
         * <li><p><strong>2</strong>: blackhole filtering status</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("VipServiceStatus")
        public Integer vipServiceStatus;

        public static DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile self = new DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile();
            return TeaModel.build(map, self);
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setCertStatus(Integer certStatus) {
            this.certStatus = certStatus;
            return this;
        }
        public Integer getCertStatus() {
            return this.certStatus;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setClusterType(Integer clusterType) {
            this.clusterType = clusterType;
            return this;
        }
        public Integer getClusterType() {
            return this.clusterType;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setCname(String cname) {
            this.cname = cname;
            return this;
        }
        public String getCname() {
            return this.cname;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setExclusiveVipStatus(Integer exclusiveVipStatus) {
            this.exclusiveVipStatus = exclusiveVipStatus;
            return this;
        }
        public Integer getExclusiveVipStatus() {
            return this.exclusiveVipStatus;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setGSLBStatus(String GSLBStatus) {
            this.GSLBStatus = GSLBStatus;
            return this;
        }
        public String getGSLBStatus() {
            return this.GSLBStatus;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setHttp2Port(java.util.List<Integer> http2Port) {
            this.http2Port = http2Port;
            return this;
        }
        public java.util.List<Integer> getHttp2Port() {
            return this.http2Port;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setHttpPort(java.util.List<Integer> httpPort) {
            this.httpPort = httpPort;
            return this;
        }
        public java.util.List<Integer> getHttpPort() {
            return this.httpPort;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setHttpsPort(java.util.List<Integer> httpsPort) {
            this.httpsPort = httpsPort;
            return this;
        }
        public java.util.List<Integer> getHttpsPort() {
            return this.httpsPort;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setIpv6Status(Integer ipv6Status) {
            this.ipv6Status = ipv6Status;
            return this;
        }
        public Integer getIpv6Status() {
            return this.ipv6Status;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setResolvedType(Integer resolvedType) {
            this.resolvedType = resolvedType;
            return this;
        }
        public Integer getResolvedType() {
            return this.resolvedType;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setRs(java.util.List<String> rs) {
            this.rs = rs;
            return this;
        }
        public java.util.List<String> getRs() {
            return this.rs;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile setVipServiceStatus(Integer vipServiceStatus) {
            this.vipServiceStatus = vipServiceStatus;
            return this;
        }
        public Integer getVipServiceStatus() {
            return this.vipServiceStatus;
        }

    }

    public static class DescribeDomainAdvanceConfigsResponseBodyDomainConfigs extends TeaModel {
        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyundoc.com">www.aliyundoc.com</a></p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>The domain configuration.</p>
         */
        @NameInMap("Profile")
        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile profile;

        public static DescribeDomainAdvanceConfigsResponseBodyDomainConfigs build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainAdvanceConfigsResponseBodyDomainConfigs self = new DescribeDomainAdvanceConfigsResponseBodyDomainConfigs();
            return TeaModel.build(map, self);
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigs setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigs setProfile(DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile profile) {
            this.profile = profile;
            return this;
        }
        public DescribeDomainAdvanceConfigsResponseBodyDomainConfigsProfile getProfile() {
            return this.profile;
        }

    }

}
