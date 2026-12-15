// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class ListTlsInspectRulesResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>850A84D6-0DE4-4797-A1E8-******EEB1</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of TLS inspection rules.</p>
     */
    @NameInMap("TlsInspectRules")
    public java.util.List<ListTlsInspectRulesResponseBodyTlsInspectRules> tlsInspectRules;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListTlsInspectRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTlsInspectRulesResponseBody self = new ListTlsInspectRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTlsInspectRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListTlsInspectRulesResponseBody setTlsInspectRules(java.util.List<ListTlsInspectRulesResponseBodyTlsInspectRules> tlsInspectRules) {
        this.tlsInspectRules = tlsInspectRules;
        return this;
    }
    public java.util.List<ListTlsInspectRulesResponseBodyTlsInspectRules> getTlsInspectRules() {
        return this.tlsInspectRules;
    }

    public ListTlsInspectRulesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListTlsInspectRulesResponseBodyTlsInspectRulesAssociationFirewalls extends TeaModel {
        /**
         * <p>The ID of the asset. The asset ID is empty for the Internet Border firewall.</p>
         * 
         * <strong>example:</strong>
         * <p>Empty</p>
         */
        @NameInMap("AssetId")
        public String assetId;

        /**
         * <p>The type of the Cloud Firewall. Valid values:</p>
         * <ul>
         * <li><strong>internet</strong>: the Internet Border firewall.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>internet</p>
         */
        @NameInMap("FirewallType")
        public String firewallType;

        public static ListTlsInspectRulesResponseBodyTlsInspectRulesAssociationFirewalls build(java.util.Map<String, ?> map) throws Exception {
            ListTlsInspectRulesResponseBodyTlsInspectRulesAssociationFirewalls self = new ListTlsInspectRulesResponseBodyTlsInspectRulesAssociationFirewalls();
            return TeaModel.build(map, self);
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRulesAssociationFirewalls setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRulesAssociationFirewalls setFirewallType(String firewallType) {
            this.firewallType = firewallType;
            return this;
        }
        public String getFirewallType() {
            return this.firewallType;
        }

    }

    public static class ListTlsInspectRulesResponseBodyTlsInspectRules extends TeaModel {
        /**
         * <p>The AliUid of the Cloud Firewall account.</p>
         * 
         * <strong>example:</strong>
         * <p>1575311******</p>
         */
        @NameInMap("AliUid")
        public Long aliUid;

        /**
         * <p>The list of firewall instances associated with the policy.</p>
         */
        @NameInMap("AssociationFirewalls")
        public java.util.List<ListTlsInspectRulesResponseBodyTlsInspectRulesAssociationFirewalls> associationFirewalls;

        /**
         * <p>The ID of the CA certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>4734D988-2312-117D-8856-5*****CAB9</p>
         */
        @NameInMap("CaCertId")
        public String caCertId;

        /**
         * <p>The server certificate verification mode of the policy. Valid values: enable (enables verification) and disable (disables verification).</p>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        @NameInMap("CertVerifyMode")
        public String certVerifyMode;

        /**
         * <p>The matching mode for the custom domain name list. Valid values: exclusion (excludes the domain names in the list and performs TLS decryption only for the remaining domain names) and inclusion (performs TLS decryption only for the domain names in the list). An empty list does not exclude any custom domain names in exclusion mode, and does not decrypt any domain names in inclusion mode.</p>
         * 
         * <strong>example:</strong>
         * <p>exclusion</p>
         */
        @NameInMap("DomainMatchMode")
        public String domainMatchMode;

        /**
         * <p>The list of custom domain names configured for the policy, which are included or excluded based on DomainMatchMode. A maximum of 1,000 domain names can be configured. An empty list indicates that no custom domain names are configured.</p>
         */
        @NameInMap("Domains")
        public java.util.List<String> domains;

        /**
         * <p>Specifies whether to add built-in domain names to the TLS decryption exclusion list. Valid values: true (excludes built-in domain names) and false (does not automatically exclude built-in domain names). This parameter takes effect only when DomainMatchMode is set to exclusion.</p>
         */
        @NameInMap("ExcludeBuiltInDomains")
        public Boolean excludeBuiltInDomains;

        /**
         * <p>The bypass validity period after a TLS handshake failure, in seconds. Valid values: 0 to 3153600000. When HandshakeFailPolicy is set to businessFirst, this value must be greater than 0.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("HandshakeFailBypassTtl")
        public Long handshakeFailBypassTtl;

        /**
         * <p>The handling method for TLS handshake failures of the policy. Valid values: securityFirst (prioritizes security and disconnects the session) and businessFirst (prioritizes business and does not perform TLS decryption for subsequent requests within the bypass validity period).</p>
         * 
         * <strong>example:</strong>
         * <p>businessFirst</p>
         */
        @NameInMap("HandshakeFailPolicy")
        public String handshakeFailPolicy;

        /**
         * <p>The timestamp when the policy was modified.</p>
         * 
         * <strong>example:</strong>
         * <p>17550***59</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The firewall product to which the TLS inspection policy belongs. Valid values: cfw (Cloud Firewall) and afw (Agent firewall).</p>
         * 
         * <strong>example:</strong>
         * <p>cfw</p>
         */
        @NameInMap("Product")
        public String product;

        /**
         * <p>The verification mode for the consistency between the SNI and the server certificate of the policy. Valid values: disable (disables verification), enable (returns the SAN information in the certificate to the client when they are inconsistent), and strict (disconnects the session when they are inconsistent). The strict mode requires CertVerifyMode to be set to enable.</p>
         * 
         * <strong>example:</strong>
         * <p>strict</p>
         */
        @NameInMap("SniVerifyMode")
        public String sniVerifyMode;

        /**
         * <p>The list of source IP addresses for all TLS inspection scopes under the current policy.</p>
         */
        @NameInMap("Source")
        public java.util.List<String> source;

        /**
         * <p>The number of TLS inspection policy quotas consumed by the current policy, which is the sum of the quotas consumed by each scope in the policy. The number of quotas consumed by a single scope = Number of source addresses (IP addresses) × Number of destination addresses (CIDR blocks) × Number of source port ranges × Number of destination port ranges.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SpreadCnt")
        public Long spreadCnt;

        /**
         * <p>The description of the TLS inspection policy.</p>
         * 
         * <strong>example:</strong>
         * <p>Description1</p>
         */
        @NameInMap("TlsInspectRuleDescription")
        public String tlsInspectRuleDescription;

        /**
         * <p>The ID of the TLS inspection policy.</p>
         * 
         * <strong>example:</strong>
         * <p>tir-ed0db721f9******b262</p>
         */
        @NameInMap("TlsInspectRuleId")
        public String tlsInspectRuleId;

        /**
         * <p>The Policy Name of the TLS inspection policy.</p>
         * 
         * <strong>example:</strong>
         * <p>Name1</p>
         */
        @NameInMap("TlsInspectRuleName")
        public String tlsInspectRuleName;

        /**
         * <p>The status of the policy. Valid values:</p>
         * <ul>
         * <li><strong>enabled</strong>: Enabled.</li>
         * <li><strong>disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        @NameInMap("TlsInspectRuleStatus")
        public String tlsInspectRuleStatus;

        public static ListTlsInspectRulesResponseBodyTlsInspectRules build(java.util.Map<String, ?> map) throws Exception {
            ListTlsInspectRulesResponseBodyTlsInspectRules self = new ListTlsInspectRulesResponseBodyTlsInspectRules();
            return TeaModel.build(map, self);
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setAliUid(Long aliUid) {
            this.aliUid = aliUid;
            return this;
        }
        public Long getAliUid() {
            return this.aliUid;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setAssociationFirewalls(java.util.List<ListTlsInspectRulesResponseBodyTlsInspectRulesAssociationFirewalls> associationFirewalls) {
            this.associationFirewalls = associationFirewalls;
            return this;
        }
        public java.util.List<ListTlsInspectRulesResponseBodyTlsInspectRulesAssociationFirewalls> getAssociationFirewalls() {
            return this.associationFirewalls;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setCaCertId(String caCertId) {
            this.caCertId = caCertId;
            return this;
        }
        public String getCaCertId() {
            return this.caCertId;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setCertVerifyMode(String certVerifyMode) {
            this.certVerifyMode = certVerifyMode;
            return this;
        }
        public String getCertVerifyMode() {
            return this.certVerifyMode;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setDomainMatchMode(String domainMatchMode) {
            this.domainMatchMode = domainMatchMode;
            return this;
        }
        public String getDomainMatchMode() {
            return this.domainMatchMode;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setDomains(java.util.List<String> domains) {
            this.domains = domains;
            return this;
        }
        public java.util.List<String> getDomains() {
            return this.domains;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setExcludeBuiltInDomains(Boolean excludeBuiltInDomains) {
            this.excludeBuiltInDomains = excludeBuiltInDomains;
            return this;
        }
        public Boolean getExcludeBuiltInDomains() {
            return this.excludeBuiltInDomains;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setHandshakeFailBypassTtl(Long handshakeFailBypassTtl) {
            this.handshakeFailBypassTtl = handshakeFailBypassTtl;
            return this;
        }
        public Long getHandshakeFailBypassTtl() {
            return this.handshakeFailBypassTtl;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setHandshakeFailPolicy(String handshakeFailPolicy) {
            this.handshakeFailPolicy = handshakeFailPolicy;
            return this;
        }
        public String getHandshakeFailPolicy() {
            return this.handshakeFailPolicy;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setProduct(String product) {
            this.product = product;
            return this;
        }
        public String getProduct() {
            return this.product;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setSniVerifyMode(String sniVerifyMode) {
            this.sniVerifyMode = sniVerifyMode;
            return this;
        }
        public String getSniVerifyMode() {
            return this.sniVerifyMode;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setSource(java.util.List<String> source) {
            this.source = source;
            return this;
        }
        public java.util.List<String> getSource() {
            return this.source;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setSpreadCnt(Long spreadCnt) {
            this.spreadCnt = spreadCnt;
            return this;
        }
        public Long getSpreadCnt() {
            return this.spreadCnt;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setTlsInspectRuleDescription(String tlsInspectRuleDescription) {
            this.tlsInspectRuleDescription = tlsInspectRuleDescription;
            return this;
        }
        public String getTlsInspectRuleDescription() {
            return this.tlsInspectRuleDescription;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setTlsInspectRuleId(String tlsInspectRuleId) {
            this.tlsInspectRuleId = tlsInspectRuleId;
            return this;
        }
        public String getTlsInspectRuleId() {
            return this.tlsInspectRuleId;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setTlsInspectRuleName(String tlsInspectRuleName) {
            this.tlsInspectRuleName = tlsInspectRuleName;
            return this;
        }
        public String getTlsInspectRuleName() {
            return this.tlsInspectRuleName;
        }

        public ListTlsInspectRulesResponseBodyTlsInspectRules setTlsInspectRuleStatus(String tlsInspectRuleStatus) {
            this.tlsInspectRuleStatus = tlsInspectRuleStatus;
            return this;
        }
        public String getTlsInspectRuleStatus() {
            return this.tlsInspectRuleStatus;
        }

    }

}
