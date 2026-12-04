// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class ListDataIngestionsShrinkRequest extends TeaModel {
    /**
     * <p>The list of data ingestion policy IDs.</p>
     */
    @NameInMap("DataIngestionIds")
    public String dataIngestionIdsShrink;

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
     * <p>The list of data ingestion template IDs.</p>
     */
    @NameInMap("DataIngestionTemplateIds")
    public String dataIngestionTemplateIdsShrink;

    /**
     * <p>The language of the response message. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong> (default): Chinese.</li>
     * <li><strong>en</strong>: English.
     * Note: This parameter is actually required. If it is not provided, the API returns a 400 error: &quot;The specified Lang can not be empty.&quot;.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The list of normalization schema IDs.</p>
     */
    @NameInMap("NormalizationSchemaIds")
    public String normalizationSchemaIdsShrink;

    /**
     * <p>The product ID.</p>
     * 
     * <strong>example:</strong>
     * <p>alibaba_cloud_sas</p>
     */
    @NameInMap("ProductId")
    public String productId;

    /**
     * <p>The region where the data management center for threat analysis is located. You must select the region of the management center based on the region where your assets are located. Valid values:</p>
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

    public static ListDataIngestionsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDataIngestionsShrinkRequest self = new ListDataIngestionsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListDataIngestionsShrinkRequest setDataIngestionIdsShrink(String dataIngestionIdsShrink) {
        this.dataIngestionIdsShrink = dataIngestionIdsShrink;
        return this;
    }
    public String getDataIngestionIdsShrink() {
        return this.dataIngestionIdsShrink;
    }

    public ListDataIngestionsShrinkRequest setDataIngestionStatus(String dataIngestionStatus) {
        this.dataIngestionStatus = dataIngestionStatus;
        return this;
    }
    public String getDataIngestionStatus() {
        return this.dataIngestionStatus;
    }

    public ListDataIngestionsShrinkRequest setDataIngestionTemplateIdsShrink(String dataIngestionTemplateIdsShrink) {
        this.dataIngestionTemplateIdsShrink = dataIngestionTemplateIdsShrink;
        return this;
    }
    public String getDataIngestionTemplateIdsShrink() {
        return this.dataIngestionTemplateIdsShrink;
    }

    public ListDataIngestionsShrinkRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListDataIngestionsShrinkRequest setNormalizationSchemaIdsShrink(String normalizationSchemaIdsShrink) {
        this.normalizationSchemaIdsShrink = normalizationSchemaIdsShrink;
        return this;
    }
    public String getNormalizationSchemaIdsShrink() {
        return this.normalizationSchemaIdsShrink;
    }

    public ListDataIngestionsShrinkRequest setProductId(String productId) {
        this.productId = productId;
        return this;
    }
    public String getProductId() {
        return this.productId;
    }

    public ListDataIngestionsShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListDataIngestionsShrinkRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

}
