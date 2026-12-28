// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class UpdateTlsInspectRuleRequest extends TeaModel {
    /**
     * <p>The ID of the CA certificate.</p>
     * <blockquote>
     * <p>You can call the ListTlsInspectCACertificates operation to query existing CA certificates.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>C3E91391-16CD-1BFC-A133-******D429</p>
     */
    @NameInMap("CaCertId")
    public String caCertId;

    /**
     * <p>The server certificate verification mode. Valid values: enable (enables verification) and disable (disables verification). If this parameter is not specified, the original value is retained. If an empty string is explicitly passed, the value is reset to disable. If SniVerifyMode is set to strict, this parameter must be set to enable.</p>
     * 
     * <strong>example:</strong>
     * <p>enable</p>
     */
    @NameInMap("CertVerifyMode")
    public String certVerifyMode;

    /**
     * <p>Specifies whether to clear the custom domain name list. Valid values: true (clears the list) and false (does not actively clear the list, and updates the list based on the Domains parameter). Default value: false. If this parameter is set to true, a non-empty Domains list must not be passed at the same time. This parameter does not modify DomainMatchMode or the built-in domain name exclusion settings.</p>
     */
    @NameInMap("ClearDomains")
    public Boolean clearDomains;

    /**
     * <p>The matching mode for Domains. Valid values: exclusion (excludes the domain names in the list and performs TLS offloading only for the remaining domain names) and inclusion (performs TLS offloading only for the domain names in the list). If this parameter is not specified, the original value is retained. If an empty string is explicitly passed, the value is reset to exclusion. An empty list does not exclude any custom domain names in exclusion mode, and does not offload any domain names in inclusion mode.</p>
     * 
     * <strong>example:</strong>
     * <p>exclusion</p>
     */
    @NameInMap("DomainMatchMode")
    public String domainMatchMode;

    /**
     * <p>The list of custom domain names for TLS inspection. The domain names are included or excluded based on DomainMatchMode. If this parameter is not specified, the original list is retained. If an empty list is passed, the list is cleared. A maximum of 1,000 domain names are supported, and exact duplicates are not allowed. If ClearDomains is set to true, a non-empty list must not be passed.</p>
     */
    @NameInMap("Domains")
    public java.util.List<String> domains;

    /**
     * <p>The processing method of the policy for TLS connections that use Encrypted Client Hello (ECH). Valid values:</p>
     * <ul>
     * <li><strong>block</strong>: Blocks the connection (default).</li>
     * <li><strong>bypass</strong>: Allows the connection and skips TLS inspection.</li>
     * </ul>
     * <p>When InspectMode is set to offload, the only valid value is block.</p>
     * 
     * <strong>example:</strong>
     * <p>block</p>
     */
    @NameInMap("EchAction")
    public String echAction;

    /**
     * <p>Specifies whether to add built-in domain names to the TLS offloading exclusion list. Valid values: true (excludes built-in domain names) and false (does not automatically exclude built-in domain names). If this parameter is not specified, the original value is retained. This parameter takes effect only when DomainMatchMode is set to exclusion.</p>
     */
    @NameInMap("ExcludeBuiltInDomains")
    public Boolean excludeBuiltInDomains;

    /**
     * <p>The bypass validity period after a TLS handshake failure, in seconds. Valid values: 0 to 3153600000. If this parameter is not specified, the original value is retained. If an empty string is explicitly passed, the value is processed as 0. If HandshakeFailPolicy is set to businessFirst, this value must be greater than 0.</p>
     * 
     * <strong>example:</strong>
     * <p>3600</p>
     */
    @NameInMap("HandshakeFailBypassTtl")
    public String handshakeFailBypassTtl;

    /**
     * <p>The processing policy after a TLS handshake failure. Valid values: securityFirst (prioritizes security and disconnects the session) and businessFirst (prioritizes business and does not perform TLS offloading for subsequent requests within the bypass validity period). If this parameter is not specified, the original value is retained. If an empty string is explicitly passed, the value is reset to securityFirst. If this parameter is set to businessFirst, HandshakeFailBypassTtl must be greater than 0.</p>
     * 
     * <strong>example:</strong>
     * <p>businessFirst</p>
     */
    @NameInMap("HandshakeFailPolicy")
    public String handshakeFailPolicy;

    /**
     * <p>The TLS inspection pattern. Valid values: </p>
     * <ul>
     * <li><strong>offload</strong>: TLS uninstall and decryption inspection (default).</li>
     * <li><strong>certOnly</strong>: Inspects only the certificate and does not decrypt service traffic.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>offload</p>
     */
    @NameInMap("InspectMode")
    public String inspectMode;

    /**
     * <p>The consistency verification mode between the Server Name Indication (SNI) and the server certificate. Valid values: disable (disables verification), enable (returns the Subject Alternative Name (SAN) information in the certificate to the client if they are inconsistent), and strict (disconnects the session if they are inconsistent). If this parameter is not specified, the original value is retained. If an empty string is explicitly passed, the value is reset to disable. If this parameter is set to strict, CertVerifyMode must be set to enable.</p>
     * 
     * <strong>example:</strong>
     * <p>strict</p>
     */
    @NameInMap("SniVerifyMode")
    public String sniVerifyMode;

    /**
     * <p>The description of the policy. The maximum length is 256 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>Description1</p>
     */
    @NameInMap("TlsInspectRuleDescription")
    public String tlsInspectRuleDescription;

    /**
     * <p>The ID of the TLS inspection policy.</p>
     * <blockquote>
     * <p>You can call the ListTlsInspectRules operation to query TLS inspection policies.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>tir-ed0db721f*****ab262</p>
     */
    @NameInMap("TlsInspectRuleId")
    public String tlsInspectRuleId;

    /**
     * <p>The Policy Name. The maximum length is 256 bytes.</p>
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

    public static UpdateTlsInspectRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTlsInspectRuleRequest self = new UpdateTlsInspectRuleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTlsInspectRuleRequest setCaCertId(String caCertId) {
        this.caCertId = caCertId;
        return this;
    }
    public String getCaCertId() {
        return this.caCertId;
    }

    public UpdateTlsInspectRuleRequest setCertVerifyMode(String certVerifyMode) {
        this.certVerifyMode = certVerifyMode;
        return this;
    }
    public String getCertVerifyMode() {
        return this.certVerifyMode;
    }

    public UpdateTlsInspectRuleRequest setClearDomains(Boolean clearDomains) {
        this.clearDomains = clearDomains;
        return this;
    }
    public Boolean getClearDomains() {
        return this.clearDomains;
    }

    public UpdateTlsInspectRuleRequest setDomainMatchMode(String domainMatchMode) {
        this.domainMatchMode = domainMatchMode;
        return this;
    }
    public String getDomainMatchMode() {
        return this.domainMatchMode;
    }

    public UpdateTlsInspectRuleRequest setDomains(java.util.List<String> domains) {
        this.domains = domains;
        return this;
    }
    public java.util.List<String> getDomains() {
        return this.domains;
    }

    public UpdateTlsInspectRuleRequest setEchAction(String echAction) {
        this.echAction = echAction;
        return this;
    }
    public String getEchAction() {
        return this.echAction;
    }

    public UpdateTlsInspectRuleRequest setExcludeBuiltInDomains(Boolean excludeBuiltInDomains) {
        this.excludeBuiltInDomains = excludeBuiltInDomains;
        return this;
    }
    public Boolean getExcludeBuiltInDomains() {
        return this.excludeBuiltInDomains;
    }

    public UpdateTlsInspectRuleRequest setHandshakeFailBypassTtl(String handshakeFailBypassTtl) {
        this.handshakeFailBypassTtl = handshakeFailBypassTtl;
        return this;
    }
    public String getHandshakeFailBypassTtl() {
        return this.handshakeFailBypassTtl;
    }

    public UpdateTlsInspectRuleRequest setHandshakeFailPolicy(String handshakeFailPolicy) {
        this.handshakeFailPolicy = handshakeFailPolicy;
        return this;
    }
    public String getHandshakeFailPolicy() {
        return this.handshakeFailPolicy;
    }

    public UpdateTlsInspectRuleRequest setInspectMode(String inspectMode) {
        this.inspectMode = inspectMode;
        return this;
    }
    public String getInspectMode() {
        return this.inspectMode;
    }

    public UpdateTlsInspectRuleRequest setSniVerifyMode(String sniVerifyMode) {
        this.sniVerifyMode = sniVerifyMode;
        return this;
    }
    public String getSniVerifyMode() {
        return this.sniVerifyMode;
    }

    public UpdateTlsInspectRuleRequest setTlsInspectRuleDescription(String tlsInspectRuleDescription) {
        this.tlsInspectRuleDescription = tlsInspectRuleDescription;
        return this;
    }
    public String getTlsInspectRuleDescription() {
        return this.tlsInspectRuleDescription;
    }

    public UpdateTlsInspectRuleRequest setTlsInspectRuleId(String tlsInspectRuleId) {
        this.tlsInspectRuleId = tlsInspectRuleId;
        return this;
    }
    public String getTlsInspectRuleId() {
        return this.tlsInspectRuleId;
    }

    public UpdateTlsInspectRuleRequest setTlsInspectRuleName(String tlsInspectRuleName) {
        this.tlsInspectRuleName = tlsInspectRuleName;
        return this;
    }
    public String getTlsInspectRuleName() {
        return this.tlsInspectRuleName;
    }

    public UpdateTlsInspectRuleRequest setTlsInspectRuleStatus(String tlsInspectRuleStatus) {
        this.tlsInspectRuleStatus = tlsInspectRuleStatus;
        return this;
    }
    public String getTlsInspectRuleStatus() {
        return this.tlsInspectRuleStatus;
    }

}
