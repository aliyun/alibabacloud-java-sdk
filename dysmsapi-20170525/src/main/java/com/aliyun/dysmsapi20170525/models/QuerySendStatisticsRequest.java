// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QuerySendStatisticsRequest extends TeaModel {
    /**
     * <p>The end date. Format: yyyyMMdd.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20201003</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>The scope of SMS sending. Valid values:</p>
     * <ul>
     * <li><p><strong>1</strong>: Domestic SMS sending records.</p>
     * </li>
     * <li><p><strong>2</strong>: International/Hong Kong, Macao, and Taiwan SMS sending records.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("IsGlobe")
    public Integer isGlobe;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The current page number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageIndex")
    public Integer pageIndex;

    /**
     * <p>The number of entries to return on each page. Valid values: <strong>1</strong> to <strong>50</strong>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The signature name.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Platform</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The specification code of Short Message Service.</p>
     */
    @NameInMap("SkuCode")
    public String skuCode;

    /**
     * <p>The start date. Format: yyyyMMdd.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20201002</p>
     */
    @NameInMap("StartDate")
    public String startDate;

    /**
     * <p>The templatetype. Valid values:</p>
     * <ul>
     * <li><p><strong>0</strong>: Authenticate code.</p>
     * </li>
     * <li><p><strong>1</strong>: Notification message.</p>
     * </li>
     * <li><p><strong>2</strong>: Promotional message. Supported only for enterprise customers.</p>
     * </li>
     * <li><p><strong>3</strong>: International/Hong Kong, Macao, and Taiwan message. Supported only for enterprise customers.</p>
     * </li>
     * <li><p><strong>7</strong>: Digital message.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("TemplateType")
    public Integer templateType;

    public static QuerySendStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        QuerySendStatisticsRequest self = new QuerySendStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public QuerySendStatisticsRequest setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public QuerySendStatisticsRequest setIsGlobe(Integer isGlobe) {
        this.isGlobe = isGlobe;
        return this;
    }
    public Integer getIsGlobe() {
        return this.isGlobe;
    }

    public QuerySendStatisticsRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public QuerySendStatisticsRequest setPageIndex(Integer pageIndex) {
        this.pageIndex = pageIndex;
        return this;
    }
    public Integer getPageIndex() {
        return this.pageIndex;
    }

    public QuerySendStatisticsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public QuerySendStatisticsRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public QuerySendStatisticsRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public QuerySendStatisticsRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public QuerySendStatisticsRequest setSkuCode(String skuCode) {
        this.skuCode = skuCode;
        return this;
    }
    public String getSkuCode() {
        return this.skuCode;
    }

    public QuerySendStatisticsRequest setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

    public QuerySendStatisticsRequest setTemplateType(Integer templateType) {
        this.templateType = templateType;
        return this;
    }
    public Integer getTemplateType() {
        return this.templateType;
    }

}
