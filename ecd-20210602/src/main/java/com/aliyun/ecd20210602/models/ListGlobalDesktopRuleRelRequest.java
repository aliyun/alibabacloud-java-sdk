// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20210602.models;

import com.aliyun.tea.*;

public class ListGlobalDesktopRuleRelRequest extends TeaModel {
    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("BizRegionId")
    public String bizRegionId;

    /**
     * <p>Specifies whether the cloud desktop is bound.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Bound")
    public Boolean bound;

    /**
     * <p>The business channel of WUYING Workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>Enterprise</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The ID of the cloud desktop.</p>
     * 
     * <strong>example:</strong>
     * <p>ecd-asd194dajw1****</p>
     */
    @NameInMap("DesktopId")
    public String desktopId;

    /**
     * <p>The name of the cloud desktop.</p>
     * 
     * <strong>example:</strong>
     * <p>desktop</p>
     */
    @NameInMap("DesktopName")
    public String desktopName;

    /**
     * <p>The status of the cloud desktop.</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("DesktopStatus")
    public String desktopStatus;

    /**
     * <p>The page number of the current page in a paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The maximum number of entries to return per page in a paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The rule ID.</p>
     * 
     * <strong>example:</strong>
     * <p>bwr-de8e12dd9cc64f60966b6cba****</p>
     */
    @NameInMap("RuleId")
    public String ruleId;

    /**
     * <p>The rule type.</p>
     * 
     * <strong>example:</strong>
     * <p>ACTION_CONTROL</p>
     */
    @NameInMap("RuleType")
    public String ruleType;

    public static ListGlobalDesktopRuleRelRequest build(java.util.Map<String, ?> map) throws Exception {
        ListGlobalDesktopRuleRelRequest self = new ListGlobalDesktopRuleRelRequest();
        return TeaModel.build(map, self);
    }

    public ListGlobalDesktopRuleRelRequest setBizRegionId(String bizRegionId) {
        this.bizRegionId = bizRegionId;
        return this;
    }
    public String getBizRegionId() {
        return this.bizRegionId;
    }

    public ListGlobalDesktopRuleRelRequest setBound(Boolean bound) {
        this.bound = bound;
        return this;
    }
    public Boolean getBound() {
        return this.bound;
    }

    public ListGlobalDesktopRuleRelRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public ListGlobalDesktopRuleRelRequest setDesktopId(String desktopId) {
        this.desktopId = desktopId;
        return this;
    }
    public String getDesktopId() {
        return this.desktopId;
    }

    public ListGlobalDesktopRuleRelRequest setDesktopName(String desktopName) {
        this.desktopName = desktopName;
        return this;
    }
    public String getDesktopName() {
        return this.desktopName;
    }

    public ListGlobalDesktopRuleRelRequest setDesktopStatus(String desktopStatus) {
        this.desktopStatus = desktopStatus;
        return this;
    }
    public String getDesktopStatus() {
        return this.desktopStatus;
    }

    public ListGlobalDesktopRuleRelRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListGlobalDesktopRuleRelRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListGlobalDesktopRuleRelRequest setRuleId(String ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public String getRuleId() {
        return this.ruleId;
    }

    public ListGlobalDesktopRuleRelRequest setRuleType(String ruleType) {
        this.ruleType = ruleType;
        return this;
    }
    public String getRuleType() {
        return this.ruleType;
    }

}
