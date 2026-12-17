// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class IntelligenceListShrinkRequest extends TeaModel {
    /**
     * <p>The customer logon name. Exact match is supported. The system first queries the corresponding UID based on the logon name and then filters the list based on the UID.</p>
     * 
     * <strong>example:</strong>
     * <p>tradesecond</p>
     */
    @NameInMap("AccountName")
    public String accountName;

    /**
     * <p>The account relation type filter. Valid values: 1 (Cloud relation) and 2 (MaaS relation).</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BusinessRelationType")
    public Integer businessRelationType;

    /**
     * <p>The customer name. Fuzzy match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>XXXX Co., Ltd</p>
     */
    @NameInMap("CustomerName")
    public String customerName;

    /**
     * <p>The account name of the follow-up employee. Exact match is supported. Returns customers directly followed up by this employee and that the caller has permission to view.</p>
     * 
     * <strong>example:</strong>
     * <p>abc</p>
     */
    @NameInMap("EmployeeAccountName")
    public String employeeAccountName;

    /**
     * <p>The maximum follow-up duration in business days. This parameter takes effect only for groups that are being followed up. Only groups with a follow-up duration less than or equal to this value are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("FollowDaysMax")
    public Integer followDaysMax;

    /**
     * <p>The minimum follow-up duration in business days. This parameter takes effect only for groups that are being followed up. Only groups with a follow-up duration greater than or equal to this value are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("FollowDaysMin")
    public Integer followDaysMin;

    /**
     * <p>The end time of the group creation time range. The value is inclusive. Format: yyyy-MM-dd.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-01</p>
     */
    @NameInMap("GmtCreateEnd")
    public String gmtCreateEnd;

    /**
     * <p>The start time of the group creation time range. The value is inclusive. Format: yyyy-MM-dd.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-01</p>
     */
    @NameInMap("GmtCreateStart")
    public String gmtCreateStart;

    /**
     * <p>The intelligence name. Fuzzy match is supported. If any intelligence name in a group matches, the group is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>Customers with insufficient MaaS-Qoder seats - Enterprise</p>
     */
    @NameInMap("IntelligenceName")
    public String intelligenceName;

    /**
     * <p>The group status filter. Multiple values are supported and evaluated as a union. Valid values: 1 (Unprocessed), 2 (Following up), 3 (No intention), 4 (Interested), and 5 (Invalid).</p>
     * 
     * <strong>example:</strong>
     * <p>[1,2]</p>
     */
    @NameInMap("IntelligenceStatusList")
    public String intelligenceStatusListShrink;

    /**
     * <p>The sort direction. This parameter takes effect only when OrderField is set to followDays. Valid value: asc (ascending order of follow-up duration, with the shortest duration first).</p>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("OrderDirection")
    public String orderDirection;

    /**
     * <p>The sort field. Default value: latest (descending order of the latest intelligence time). You can also sort by follow-up duration by setting this parameter to followDays.</p>
     * 
     * <strong>example:</strong>
     * <p>followDays</p>
     */
    @NameInMap("OrderField")
    public String orderField;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNo")
    public Integer pageNo;

    /**
     * <p>The number of entries per page. Default value: 20.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static IntelligenceListShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        IntelligenceListShrinkRequest self = new IntelligenceListShrinkRequest();
        return TeaModel.build(map, self);
    }

    public IntelligenceListShrinkRequest setAccountName(String accountName) {
        this.accountName = accountName;
        return this;
    }
    public String getAccountName() {
        return this.accountName;
    }

    public IntelligenceListShrinkRequest setBusinessRelationType(Integer businessRelationType) {
        this.businessRelationType = businessRelationType;
        return this;
    }
    public Integer getBusinessRelationType() {
        return this.businessRelationType;
    }

    public IntelligenceListShrinkRequest setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }
    public String getCustomerName() {
        return this.customerName;
    }

    public IntelligenceListShrinkRequest setEmployeeAccountName(String employeeAccountName) {
        this.employeeAccountName = employeeAccountName;
        return this;
    }
    public String getEmployeeAccountName() {
        return this.employeeAccountName;
    }

    public IntelligenceListShrinkRequest setFollowDaysMax(Integer followDaysMax) {
        this.followDaysMax = followDaysMax;
        return this;
    }
    public Integer getFollowDaysMax() {
        return this.followDaysMax;
    }

    public IntelligenceListShrinkRequest setFollowDaysMin(Integer followDaysMin) {
        this.followDaysMin = followDaysMin;
        return this;
    }
    public Integer getFollowDaysMin() {
        return this.followDaysMin;
    }

    public IntelligenceListShrinkRequest setGmtCreateEnd(String gmtCreateEnd) {
        this.gmtCreateEnd = gmtCreateEnd;
        return this;
    }
    public String getGmtCreateEnd() {
        return this.gmtCreateEnd;
    }

    public IntelligenceListShrinkRequest setGmtCreateStart(String gmtCreateStart) {
        this.gmtCreateStart = gmtCreateStart;
        return this;
    }
    public String getGmtCreateStart() {
        return this.gmtCreateStart;
    }

    public IntelligenceListShrinkRequest setIntelligenceName(String intelligenceName) {
        this.intelligenceName = intelligenceName;
        return this;
    }
    public String getIntelligenceName() {
        return this.intelligenceName;
    }

    public IntelligenceListShrinkRequest setIntelligenceStatusListShrink(String intelligenceStatusListShrink) {
        this.intelligenceStatusListShrink = intelligenceStatusListShrink;
        return this;
    }
    public String getIntelligenceStatusListShrink() {
        return this.intelligenceStatusListShrink;
    }

    public IntelligenceListShrinkRequest setOrderDirection(String orderDirection) {
        this.orderDirection = orderDirection;
        return this;
    }
    public String getOrderDirection() {
        return this.orderDirection;
    }

    public IntelligenceListShrinkRequest setOrderField(String orderField) {
        this.orderField = orderField;
        return this;
    }
    public String getOrderField() {
        return this.orderField;
    }

    public IntelligenceListShrinkRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Integer getPageNo() {
        return this.pageNo;
    }

    public IntelligenceListShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
