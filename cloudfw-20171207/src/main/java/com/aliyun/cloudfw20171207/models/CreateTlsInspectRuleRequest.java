// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class CreateTlsInspectRuleRequest extends TeaModel {
    /**
     * <p>The ID of the CA certificate.</p>
     * <blockquote>
     * <p>You can call the ListTlsInspectCACertificates operation to query existing PCA certificates. If you do not have a PCA certificate, you can purchase one from Certificate Management Service.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>C3E91391-16CD-1BFC-A133-******D429</p>
     */
    @NameInMap("CaCertId")
    public String caCertId;

    /**
     * <p>The verification mode for the server certificate. Valid values: enable (enables verification) and disable (disables verification). Default value: disable. If SniVerifyMode is set to strict, this parameter must be set to enable.</p>
     * 
     * <strong>example:</strong>
     * <p>enable</p>
     */
    @NameInMap("CertVerifyMode")
    public String certVerifyMode;

    /**
     * <p>The matching mode for Domains. Valid values: exclusion (excludes the domain names in the list and performs TLS offloading only for the remaining domain names) and inclusion (performs TLS offloading only for the domain names in the list). Default value: exclusion. An empty list does not exclude any custom domain names in exclusion mode and does not offload any domain names in inclusion mode. Built-in excluded domain names are controlled by ExcludeBuiltInDomains.</p>
     * 
     * <strong>example:</strong>
     * <p>exclusion</p>
     */
    @NameInMap("DomainMatchMode")
    public String domainMatchMode;

    /**
     * <p>The list of custom domain names for TLS inspection. The domain names are included or excluded based on DomainMatchMode. Default value: an empty list. You can specify up to 1,000 domain names. Exact duplicates are not allowed. Regular domain names, wildcard domain names prefixed with *., and a single * to match all domain names are supported.</p>
     */
    @NameInMap("Domains")
    public java.util.List<String> domains;

    /**
     * <p>The action that the policy takes on TLS connections that use Encrypted Client Hello (ECH). Valid values:</p>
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
     * <p>Specifies whether to add built-in domain names to the TLS offloading exclusion list. Valid values: true (excludes built-in domain names) and false (does not automatically exclude built-in domain names). Default value: true. This parameter takes effect only when DomainMatchMode is set to exclusion.</p>
     */
    @NameInMap("ExcludeBuiltInDomains")
    public Boolean excludeBuiltInDomains;

    /**
     * <p>The bypass validity period after a TLS handshake failure. Unit: seconds. Valid values: 0 to 3153600000. Default value: 0. If HandshakeFailPolicy is set to businessFirst, this value must be greater than 0.</p>
     * 
     * <strong>example:</strong>
     * <p>3600</p>
     */
    @NameInMap("HandshakeFailBypassTtl")
    public String handshakeFailBypassTtl;

    /**
     * <p>The processing policy after a TLS handshake failure. Valid values: securityFirst (prioritizes security and disconnects the session) and businessFirst (prioritizes business and does not perform TLS offloading for subsequent requests within the bypass validity period). Default value: securityFirst. If this parameter is set to businessFirst, HandshakeFailBypassTtl must be greater than 0.</p>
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
     * <li><strong>certOnly</strong>: Inspects only certificates without decrypting service traffic.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>offload</p>
     */
    @NameInMap("InspectMode")
    public String inspectMode;

    /**
     * <p>The consistency verification mode between the SNI and the server certificate. Valid values: disable (disables verification), enable (returns the SAN information in the certificate to the client when they are inconsistent), and strict (disconnects the session when they are inconsistent). Default value: disable. If this parameter is set to strict, CertVerifyMode must be set to enable.</p>
     * 
     * <strong>example:</strong>
     * <p>strict</p>
     */
    @NameInMap("SniVerifyMode")
    public String sniVerifyMode;

    /**
     * <p>The description of the policy. The description can be up to 256 bytes in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Description1</p>
     */
    @NameInMap("TlsInspectRuleDescription")
    public String tlsInspectRuleDescription;

    /**
     * <p>Policy Name of the policy. Policy Name can be up to 256 bytes in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Policy1</p>
     */
    @NameInMap("TlsInspectRuleName")
    public String tlsInspectRuleName;

    public static CreateTlsInspectRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateTlsInspectRuleRequest self = new CreateTlsInspectRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateTlsInspectRuleRequest setCaCertId(String caCertId) {
        this.caCertId = caCertId;
        return this;
    }
    public String getCaCertId() {
        return this.caCertId;
    }

    public CreateTlsInspectRuleRequest setCertVerifyMode(String certVerifyMode) {
        this.certVerifyMode = certVerifyMode;
        return this;
    }
    public String getCertVerifyMode() {
        return this.certVerifyMode;
    }

    public CreateTlsInspectRuleRequest setDomainMatchMode(String domainMatchMode) {
        this.domainMatchMode = domainMatchMode;
        return this;
    }
    public String getDomainMatchMode() {
        return this.domainMatchMode;
    }

    public CreateTlsInspectRuleRequest setDomains(java.util.List<String> domains) {
        this.domains = domains;
        return this;
    }
    public java.util.List<String> getDomains() {
        return this.domains;
    }

    public CreateTlsInspectRuleRequest setEchAction(String echAction) {
        this.echAction = echAction;
        return this;
    }
    public String getEchAction() {
        return this.echAction;
    }

    public CreateTlsInspectRuleRequest setExcludeBuiltInDomains(Boolean excludeBuiltInDomains) {
        this.excludeBuiltInDomains = excludeBuiltInDomains;
        return this;
    }
    public Boolean getExcludeBuiltInDomains() {
        return this.excludeBuiltInDomains;
    }

    public CreateTlsInspectRuleRequest setHandshakeFailBypassTtl(String handshakeFailBypassTtl) {
        this.handshakeFailBypassTtl = handshakeFailBypassTtl;
        return this;
    }
    public String getHandshakeFailBypassTtl() {
        return this.handshakeFailBypassTtl;
    }

    public CreateTlsInspectRuleRequest setHandshakeFailPolicy(String handshakeFailPolicy) {
        this.handshakeFailPolicy = handshakeFailPolicy;
        return this;
    }
    public String getHandshakeFailPolicy() {
        return this.handshakeFailPolicy;
    }

    public CreateTlsInspectRuleRequest setInspectMode(String inspectMode) {
        this.inspectMode = inspectMode;
        return this;
    }
    public String getInspectMode() {
        return this.inspectMode;
    }

    public CreateTlsInspectRuleRequest setSniVerifyMode(String sniVerifyMode) {
        this.sniVerifyMode = sniVerifyMode;
        return this;
    }
    public String getSniVerifyMode() {
        return this.sniVerifyMode;
    }

    public CreateTlsInspectRuleRequest setTlsInspectRuleDescription(String tlsInspectRuleDescription) {
        this.tlsInspectRuleDescription = tlsInspectRuleDescription;
        return this;
    }
    public String getTlsInspectRuleDescription() {
        return this.tlsInspectRuleDescription;
    }

    public CreateTlsInspectRuleRequest setTlsInspectRuleName(String tlsInspectRuleName) {
        this.tlsInspectRuleName = tlsInspectRuleName;
        return this;
    }
    public String getTlsInspectRuleName() {
        return this.tlsInspectRuleName;
    }

}
