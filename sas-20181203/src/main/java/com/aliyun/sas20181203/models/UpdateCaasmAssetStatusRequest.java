// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateCaasmAssetStatusRequest extends TeaModel {
    /**
     * <p>The name of the business system to which the asset belongs. This parameter takes effect only for domain names (Category=0). Maximum length: 256 characters. If you do not specify this parameter, the value is not modified. If you specify an empty string, the value is cleared.</p>
     * 
     * <strong>example:</strong>
     * <p>E-commerce business system</p>
     */
    @NameInMap("BusinessSystem")
    public String businessSystem;

    /**
     * <p>The asset category. This parameter is required. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: domain name.</li>
     * <li><strong>1</strong>: IP address.</li>
     * <li><strong>2</strong>: certificate.
     * If you specify other values, an invalid parameter error is returned.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Category")
    public Integer category;

    /**
     * <p>The filter condition. The value is a JSON array string in the format of [{&quot;name&quot;:&quot;filter key&quot;,&quot;logicalExp&quot;:&quot;AND or OR&quot;,&quot;value&quot;:&quot;filter value&quot;}]. Filter keys include rootDomain, subDomain, relatedIp, ip, port, status, license, createTime, expireTime, and tagIdList. The default value of logicalExp is OR. An empty array <strong>[]</strong> indicates that all matching assets of the current tenant are selected. This parameter is ignored if IdList is specified. Batch status changes filtered by tag (tagIdList) are not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("Criteria")
    public String criteria;

    /**
     * <p>The description of the exclusion reason. This parameter takes effect only for domain names (Category=0) and is required when you set the asset to an excluded status such as IGNORED or NOT_OWNED. Maximum length: 256 characters. If you do not specify this parameter, the value is not modified. If you specify an empty string, the value is cleared.</p>
     * 
     * <strong>example:</strong>
     * <p>Third-party hosted domain name, not owned by the company</p>
     */
    @NameInMap("ExclusionReason")
    public String exclusionReason;

    /**
     * <p>Specifies whether to handle associated assets in a coordinated manner. Default value: false. Domain names are handled along with their associated IP addresses. IP addresses are handled along with their associated domain names. Certificates are handled along with their associated domain names. Coordinated handling is not performed for domain names whose Status is IGNORED or NOT_OWNED. If RelatedIpAssetIdList is explicitly specified, the coordinated handling is performed based on the exact selection.</p>
     */
    @NameInMap("HandleRelated")
    public Boolean handleRelated;

    /**
     * <p>The list of asset record IDs to be processed. A maximum of 100 IDs are supported. If IdList is specified, the Criteria filter condition is ignored. If IdList is not specified, assets are selected based on Criteria. Batch processing automatically skips assets from cloud synchronization sources.</p>
     */
    @NameInMap("IdList")
    public java.util.List<Long> idList;

    /**
     * <p>The language of the asset profile report that is asynchronously generated after the ownership is submitted. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.
     * If you do not specify this parameter, the user&quot;s preferred language is used.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The name of the department to which the asset belongs. This parameter takes effect only for domain names (Category=0). Maximum length: 256 characters. If you do not specify this parameter, the value is not modified. If you specify an empty string, the value is cleared.</p>
     * 
     * <strong>example:</strong>
     * <p>Security O&amp;M Department</p>
     */
    @NameInMap("OwnerDepartment")
    public String ownerDepartment;

    /**
     * <p>The list of associated IP asset IDs whose ownership needs to be synchronously updated. A maximum of 100 IDs are supported. This parameter is supported only for single domain name operations. You must specify Status and exactly one domain name in IdList. You can only select IP assets that are directly resolved from the domain name. An empty array indicates that no associated assets are synchronously processed. If you do not specify this parameter and HandleRelated is set to true, all recommended IP addresses are synchronously processed.</p>
     */
    @NameInMap("RelatedIpAssetIdList")
    public java.util.List<Long> relatedIpAssetIdList;

    /**
     * <p>The target asset status. Valid values:</p>
     * <ul>
     * <li><strong>ASSIGNED</strong>: assigned. The Attack Surface Management feature must be enabled. Otherwise, an unsupported operation error is returned.</li>
     * <li><strong>UNCONFIRMED</strong>: unconfirmed.</li>
     * <li><strong>UNDER_INVESTIGATION</strong>: under investigation.</li>
     * <li><strong>IGNORED</strong>: ignored.</li>
     * <li><strong>NOT_OWNED</strong>: not owned by the company. This value is supported only for domain names (Category=0).
     * When the status is IGNORED or NOT_OWNED, the ownership of associated IP addresses is not synchronously modified. For domain names, you can leave Status empty to update only the ownership information.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ASSIGNED</p>
     */
    @NameInMap("Status")
    public String status;

    public static UpdateCaasmAssetStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCaasmAssetStatusRequest self = new UpdateCaasmAssetStatusRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCaasmAssetStatusRequest setBusinessSystem(String businessSystem) {
        this.businessSystem = businessSystem;
        return this;
    }
    public String getBusinessSystem() {
        return this.businessSystem;
    }

    public UpdateCaasmAssetStatusRequest setCategory(Integer category) {
        this.category = category;
        return this;
    }
    public Integer getCategory() {
        return this.category;
    }

    public UpdateCaasmAssetStatusRequest setCriteria(String criteria) {
        this.criteria = criteria;
        return this;
    }
    public String getCriteria() {
        return this.criteria;
    }

    public UpdateCaasmAssetStatusRequest setExclusionReason(String exclusionReason) {
        this.exclusionReason = exclusionReason;
        return this;
    }
    public String getExclusionReason() {
        return this.exclusionReason;
    }

    public UpdateCaasmAssetStatusRequest setHandleRelated(Boolean handleRelated) {
        this.handleRelated = handleRelated;
        return this;
    }
    public Boolean getHandleRelated() {
        return this.handleRelated;
    }

    public UpdateCaasmAssetStatusRequest setIdList(java.util.List<Long> idList) {
        this.idList = idList;
        return this;
    }
    public java.util.List<Long> getIdList() {
        return this.idList;
    }

    public UpdateCaasmAssetStatusRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateCaasmAssetStatusRequest setOwnerDepartment(String ownerDepartment) {
        this.ownerDepartment = ownerDepartment;
        return this;
    }
    public String getOwnerDepartment() {
        return this.ownerDepartment;
    }

    public UpdateCaasmAssetStatusRequest setRelatedIpAssetIdList(java.util.List<Long> relatedIpAssetIdList) {
        this.relatedIpAssetIdList = relatedIpAssetIdList;
        return this;
    }
    public java.util.List<Long> getRelatedIpAssetIdList() {
        return this.relatedIpAssetIdList;
    }

    public UpdateCaasmAssetStatusRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
