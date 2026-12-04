// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class UpdateDataIngestionTemplateRequest extends TeaModel {
    /**
     * <p>The data accessed state. Valid values:</p>
     * <ul>
     * <li>enabled: Enabled.</li>
     * <li>disabled: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>enabled</p>
     */
    @NameInMap("DataIngestionStatus")
    public String dataIngestionStatus;

    /**
     * <p>The ID of the data ingestion template.</p>
     * 
     * <strong>example:</strong>
     * <p>alibaba_cloud_actiontrail_event_ingestion_173326*******</p>
     */
    @NameInMap("DataIngestionTemplateId")
    public String dataIngestionTemplateId;

    /**
     * <p>The name of the data source template.</p>
     * 
     * <strong>example:</strong>
     * <p>alibaba_cloud_actiontrail_event_ingestion_173326*******</p>
     */
    @NameInMap("DataIngestionTemplateName")
    public String dataIngestionTemplateName;

    /**
     * <p>The language of the response message. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong> (default): Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The ID of the normalization rule.</p>
     * 
     * <strong>example:</strong>
     * <p>alibaba_cloud_actiontrail_event_rule</p>
     */
    @NameInMap("NormalizationRuleId")
    public String normalizationRuleId;

    /**
     * <p>The region where the data management center of Threat Analysis is located. You must select the region of the management center based on the region where your assets are located. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: The assets are located in the Chinese mainland.</li>
     * <li>ap-southeast-1: The assets are located outside the Chinese mainland.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the user whose perspective the administrator switches to.</p>
     * 
     * <strong>example:</strong>
     * <p>173326*******</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    public static UpdateDataIngestionTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDataIngestionTemplateRequest self = new UpdateDataIngestionTemplateRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDataIngestionTemplateRequest setDataIngestionStatus(String dataIngestionStatus) {
        this.dataIngestionStatus = dataIngestionStatus;
        return this;
    }
    public String getDataIngestionStatus() {
        return this.dataIngestionStatus;
    }

    public UpdateDataIngestionTemplateRequest setDataIngestionTemplateId(String dataIngestionTemplateId) {
        this.dataIngestionTemplateId = dataIngestionTemplateId;
        return this;
    }
    public String getDataIngestionTemplateId() {
        return this.dataIngestionTemplateId;
    }

    public UpdateDataIngestionTemplateRequest setDataIngestionTemplateName(String dataIngestionTemplateName) {
        this.dataIngestionTemplateName = dataIngestionTemplateName;
        return this;
    }
    public String getDataIngestionTemplateName() {
        return this.dataIngestionTemplateName;
    }

    public UpdateDataIngestionTemplateRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateDataIngestionTemplateRequest setNormalizationRuleId(String normalizationRuleId) {
        this.normalizationRuleId = normalizationRuleId;
        return this;
    }
    public String getNormalizationRuleId() {
        return this.normalizationRuleId;
    }

    public UpdateDataIngestionTemplateRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public UpdateDataIngestionTemplateRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

}
