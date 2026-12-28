// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class ListTlsInspectRulesRequest extends TeaModel {
    /**
     * <p>The association status of the firewall for the TLS inspection policy. Valid values:</p>
     * <ul>
     * <li><strong>associated</strong>: Associated.</li>
     * <li><strong>unassociated</strong>: Unassociated.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>associated</p>
     */
    @NameInMap("AssociationStatus")
    public String associationStatus;

    /**
     * <p>The page number for the paging query. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The TLS inspection mode. Valid values:</p>
     * <ul>
     * <li><strong>offload</strong>: TLS offload decryption inspection (default).</li>
     * <li><strong>certOnly</strong>: Certificate inspection only. Service traffic is not decrypted.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>offload</p>
     */
    @NameInMap("InspectMode")
    public String inspectMode;

    /**
     * <p>The settings for the number of entries to return per page in a paging query.</p>
     * <p>Default value: 20, which indicates 20 entries per page. Maximum value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The source address for TLS inspection.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.3.*</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The description of the TLS inspection policy. The description can be up to 256 characters in length.</p>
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
     * <p>tir-ed0db721f*****ab262</p>
     */
    @NameInMap("TlsInspectRuleId")
    public String tlsInspectRuleId;

    /**
     * <p>Policy Name of the TLS inspection policy. Policy Name can be up to 256 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Name1</p>
     */
    @NameInMap("TlsInspectRuleName")
    public String tlsInspectRuleName;

    /**
     * <p>The status of the TLS inspection policy. Valid values:</p>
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

    /**
     * <p>The ID of the TLS inspection scope.</p>
     * 
     * <strong>example:</strong>
     * <p>tis-861a86c******82d4</p>
     */
    @NameInMap("TlsInspectScopeId")
    public String tlsInspectScopeId;

    public static ListTlsInspectRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTlsInspectRulesRequest self = new ListTlsInspectRulesRequest();
        return TeaModel.build(map, self);
    }

    public ListTlsInspectRulesRequest setAssociationStatus(String associationStatus) {
        this.associationStatus = associationStatus;
        return this;
    }
    public String getAssociationStatus() {
        return this.associationStatus;
    }

    public ListTlsInspectRulesRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListTlsInspectRulesRequest setInspectMode(String inspectMode) {
        this.inspectMode = inspectMode;
        return this;
    }
    public String getInspectMode() {
        return this.inspectMode;
    }

    public ListTlsInspectRulesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListTlsInspectRulesRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public ListTlsInspectRulesRequest setTlsInspectRuleDescription(String tlsInspectRuleDescription) {
        this.tlsInspectRuleDescription = tlsInspectRuleDescription;
        return this;
    }
    public String getTlsInspectRuleDescription() {
        return this.tlsInspectRuleDescription;
    }

    public ListTlsInspectRulesRequest setTlsInspectRuleId(String tlsInspectRuleId) {
        this.tlsInspectRuleId = tlsInspectRuleId;
        return this;
    }
    public String getTlsInspectRuleId() {
        return this.tlsInspectRuleId;
    }

    public ListTlsInspectRulesRequest setTlsInspectRuleName(String tlsInspectRuleName) {
        this.tlsInspectRuleName = tlsInspectRuleName;
        return this;
    }
    public String getTlsInspectRuleName() {
        return this.tlsInspectRuleName;
    }

    public ListTlsInspectRulesRequest setTlsInspectRuleStatus(String tlsInspectRuleStatus) {
        this.tlsInspectRuleStatus = tlsInspectRuleStatus;
        return this;
    }
    public String getTlsInspectRuleStatus() {
        return this.tlsInspectRuleStatus;
    }

    public ListTlsInspectRulesRequest setTlsInspectScopeId(String tlsInspectScopeId) {
        this.tlsInspectScopeId = tlsInspectScopeId;
        return this;
    }
    public String getTlsInspectScopeId() {
        return this.tlsInspectScopeId;
    }

}
