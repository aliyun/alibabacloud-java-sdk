// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeDomainBasicConfigsResponseBody extends TeaModel {
    /**
     * <p>The list of domain configuration details.</p>
     */
    @NameInMap("DomainConfigs")
    public java.util.List<DescribeDomainBasicConfigsResponseBodyDomainConfigs> domainConfigs;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of queried domain configurations.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeDomainBasicConfigsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainBasicConfigsResponseBody self = new DescribeDomainBasicConfigsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDomainBasicConfigsResponseBody setDomainConfigs(java.util.List<DescribeDomainBasicConfigsResponseBodyDomainConfigs> domainConfigs) {
        this.domainConfigs = domainConfigs;
        return this;
    }
    public java.util.List<DescribeDomainBasicConfigsResponseBodyDomainConfigs> getDomainConfigs() {
        return this.domainConfigs;
    }

    public DescribeDomainBasicConfigsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeDomainBasicConfigsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeDomainBasicConfigsResponseBodyDomainConfigs extends TeaModel {
        /**
         * <p>The access mode of the domain name. Valid values:</p>
         * <ul>
         * <li><strong>waf-cloud-dns</strong>: CNAME access.</li>
         * <li><strong>waf-cloud-native</strong>: transparent access.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>waf-cloud-dns</p>
         */
        @NameInMap("AccessType")
        public String accessType;

        /**
         * <p>The status of the custom mitigation policy feature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled.</li>
         * <li><strong>1</strong>: enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AclStatus")
        public Integer aclStatus;

        /**
         * <p>The mode of the HTTP flood protection feature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: <strong>Protection</strong> mode.</li>
         * <li><strong>1</strong>: <strong>Protection-Emergency</strong> mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("CcMode")
        public Integer ccMode;

        /**
         * <p>The status of the HTTP flood protection feature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled.</li>
         * <li><strong>1</strong>: enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CcStatus")
        public Integer ccStatus;

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyundoc.com">www.aliyundoc.com</a></p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>The source of the domain configuration. The value is fixed as <strong>WAF</strong>, which indicates that the domain is added through the Web Application Firewall (WAF) service.</p>
         * 
         * <strong>example:</strong>
         * <p>WAF</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The status of the domain configuration. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: invalid (deleted).</li>
         * <li><strong>1</strong>: valid (created).</li>
         * <li><strong>10</strong>: creating.</li>
         * <li><strong>11</strong>: creation failed.</li>
         * <li><strong>20</strong>: deleting.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The version number of the current configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Version")
        public Long version;

        /**
         * <p>The mode of the rule protection engine feature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: <strong>Block</strong> mode.</li>
         * <li><strong>1</strong>: <strong>Alert</strong> mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("WafMode")
        public Integer wafMode;

        /**
         * <p>The status of the rule protection engine feature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled.</li>
         * <li><strong>1</strong>: enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("WafStatus")
        public Integer wafStatus;

        public static DescribeDomainBasicConfigsResponseBodyDomainConfigs build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainBasicConfigsResponseBodyDomainConfigs self = new DescribeDomainBasicConfigsResponseBodyDomainConfigs();
            return TeaModel.build(map, self);
        }

        public DescribeDomainBasicConfigsResponseBodyDomainConfigs setAccessType(String accessType) {
            this.accessType = accessType;
            return this;
        }
        public String getAccessType() {
            return this.accessType;
        }

        public DescribeDomainBasicConfigsResponseBodyDomainConfigs setAclStatus(Integer aclStatus) {
            this.aclStatus = aclStatus;
            return this;
        }
        public Integer getAclStatus() {
            return this.aclStatus;
        }

        public DescribeDomainBasicConfigsResponseBodyDomainConfigs setCcMode(Integer ccMode) {
            this.ccMode = ccMode;
            return this;
        }
        public Integer getCcMode() {
            return this.ccMode;
        }

        public DescribeDomainBasicConfigsResponseBodyDomainConfigs setCcStatus(Integer ccStatus) {
            this.ccStatus = ccStatus;
            return this;
        }
        public Integer getCcStatus() {
            return this.ccStatus;
        }

        public DescribeDomainBasicConfigsResponseBodyDomainConfigs setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public DescribeDomainBasicConfigsResponseBodyDomainConfigs setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public DescribeDomainBasicConfigsResponseBodyDomainConfigs setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public DescribeDomainBasicConfigsResponseBodyDomainConfigs setVersion(Long version) {
            this.version = version;
            return this;
        }
        public Long getVersion() {
            return this.version;
        }

        public DescribeDomainBasicConfigsResponseBodyDomainConfigs setWafMode(Integer wafMode) {
            this.wafMode = wafMode;
            return this;
        }
        public Integer getWafMode() {
            return this.wafMode;
        }

        public DescribeDomainBasicConfigsResponseBodyDomainConfigs setWafStatus(Integer wafStatus) {
            this.wafStatus = wafStatus;
            return this;
        }
        public Integer getWafStatus() {
            return this.wafStatus;
        }

    }

}
