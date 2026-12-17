// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsListRequest extends TeaModel {
    /**
     * <p>The ID of the assigned employee. Only exact match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>234322</p>
     */
    @NameInMap("AssignedEmpId")
    public String assignedEmpId;

    /**
     * <p>The account association type. Valid values:</p>
     * <ul>
     * <li>1: Cloud lead</li>
     * <li>2: MaaS lead</li>
     * </ul>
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
     * <p>XXXX有限公司</p>
     */
    @NameInMap("CustomerName")
    public String customerName;

    /**
     * <p>The end of the creation time range. The value is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796731012000</p>
     */
    @NameInMap("GmtCreateEnd")
    public Long gmtCreateEnd;

    /**
     * <p>The start of the creation time range. The value is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796731012000</p>
     */
    @NameInMap("GmtCreateStart")
    public Long gmtCreateStart;

    /**
     * <p>The end of the protection period expiration time range. The value is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796731012000</p>
     */
    @NameInMap("GmtProtectionEndEnd")
    public Long gmtProtectionEndEnd;

    /**
     * <p>The start of the protection period expiration time range. The value is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796731012000</p>
     */
    @NameInMap("GmtProtectionEndStart")
    public Long gmtProtectionEndStart;

    /**
     * <p>The lead name. Fuzzy match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>MaaS-近30天在百炼有较多调用次数-企业</p>
     */
    @NameInMap("LeadsName")
    public String leadsName;

    /**
     * <p>The lead status. Valid values:</p>
     * <ul>
     * <li>1: Pending</li>
     * <li>2: Following up</li>
     * <li>3: Not interested</li>
     * <li>4: Interested</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("LeadsStatus")
    public Integer leadsStatus;

    /**
     * <p>The lead tag. Only exact match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>Maas</p>
     */
    @NameInMap("LeadsTag")
    public String leadsTag;

    /**
     * <p>The sort order. Valid values: ASC and DESC.</p>
     * 
     * <strong>example:</strong>
     * <p>DESC</p>
     */
    @NameInMap("OrderDirection")
    public String orderDirection;

    /**
     * <p>The field used for sorting. Supported fields: gmtCreate, gmtProtectionEnd, and gmtLastOperate.</p>
     * 
     * <strong>example:</strong>
     * <p>GmtCreate</p>
     */
    @NameInMap("OrderField")
    public String orderField;

    /**
     * <p>The page number. Pages start from 1.</p>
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

    public static LeadsListRequest build(java.util.Map<String, ?> map) throws Exception {
        LeadsListRequest self = new LeadsListRequest();
        return TeaModel.build(map, self);
    }

    public LeadsListRequest setAssignedEmpId(String assignedEmpId) {
        this.assignedEmpId = assignedEmpId;
        return this;
    }
    public String getAssignedEmpId() {
        return this.assignedEmpId;
    }

    public LeadsListRequest setBusinessRelationType(Integer businessRelationType) {
        this.businessRelationType = businessRelationType;
        return this;
    }
    public Integer getBusinessRelationType() {
        return this.businessRelationType;
    }

    public LeadsListRequest setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }
    public String getCustomerName() {
        return this.customerName;
    }

    public LeadsListRequest setGmtCreateEnd(Long gmtCreateEnd) {
        this.gmtCreateEnd = gmtCreateEnd;
        return this;
    }
    public Long getGmtCreateEnd() {
        return this.gmtCreateEnd;
    }

    public LeadsListRequest setGmtCreateStart(Long gmtCreateStart) {
        this.gmtCreateStart = gmtCreateStart;
        return this;
    }
    public Long getGmtCreateStart() {
        return this.gmtCreateStart;
    }

    public LeadsListRequest setGmtProtectionEndEnd(Long gmtProtectionEndEnd) {
        this.gmtProtectionEndEnd = gmtProtectionEndEnd;
        return this;
    }
    public Long getGmtProtectionEndEnd() {
        return this.gmtProtectionEndEnd;
    }

    public LeadsListRequest setGmtProtectionEndStart(Long gmtProtectionEndStart) {
        this.gmtProtectionEndStart = gmtProtectionEndStart;
        return this;
    }
    public Long getGmtProtectionEndStart() {
        return this.gmtProtectionEndStart;
    }

    public LeadsListRequest setLeadsName(String leadsName) {
        this.leadsName = leadsName;
        return this;
    }
    public String getLeadsName() {
        return this.leadsName;
    }

    public LeadsListRequest setLeadsStatus(Integer leadsStatus) {
        this.leadsStatus = leadsStatus;
        return this;
    }
    public Integer getLeadsStatus() {
        return this.leadsStatus;
    }

    public LeadsListRequest setLeadsTag(String leadsTag) {
        this.leadsTag = leadsTag;
        return this;
    }
    public String getLeadsTag() {
        return this.leadsTag;
    }

    public LeadsListRequest setOrderDirection(String orderDirection) {
        this.orderDirection = orderDirection;
        return this;
    }
    public String getOrderDirection() {
        return this.orderDirection;
    }

    public LeadsListRequest setOrderField(String orderField) {
        this.orderField = orderField;
        return this;
    }
    public String getOrderField() {
        return this.orderField;
    }

    public LeadsListRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Integer getPageNo() {
        return this.pageNo;
    }

    public LeadsListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
