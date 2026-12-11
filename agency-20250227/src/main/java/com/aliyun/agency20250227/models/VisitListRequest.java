// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class VisitListRequest extends TeaModel {
    /**
     * <p>The name of the visitor.</p>
     * 
     * <strong>example:</strong>
     * <p>abc</p>
     */
    @NameInMap("CreatorName")
    public String creatorName;

    /**
     * <p>The customer name. Fuzzy match is supported. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>XXXX Co., Ltd</p>
     */
    @NameInMap("CustomerName")
    public String customerName;

    /**
     * <p>The customer UID. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>5625862916391497</p>
     */
    @NameInMap("CustomerUid")
    public Long customerUid;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNum")
    public Integer pageNum;

    /**
     * <p>The number of entries per page. Default value: 20. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The status of the visit note.</p>
     * <ul>
     * <li>2: No note recorded.</li>
     * <li>3: Note recorded.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Status")
    public Integer status;

    /**
     * <p>The lower limit of the visit plan start date. Format: yyyy-MM-dd. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-01-01</p>
     */
    @NameInMap("VisitBeginDate")
    public String visitBeginDate;

    /**
     * <p>The upper limit of the visit plan start date. Format: yyyy-MM-dd. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-01</p>
     */
    @NameInMap("VisitEndDate")
    public String visitEndDate;

    /**
     * <p>The visit ID. Exact match is supported. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("VisitId")
    public Long visitId;

    public static VisitListRequest build(java.util.Map<String, ?> map) throws Exception {
        VisitListRequest self = new VisitListRequest();
        return TeaModel.build(map, self);
    }

    public VisitListRequest setCreatorName(String creatorName) {
        this.creatorName = creatorName;
        return this;
    }
    public String getCreatorName() {
        return this.creatorName;
    }

    public VisitListRequest setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }
    public String getCustomerName() {
        return this.customerName;
    }

    public VisitListRequest setCustomerUid(Long customerUid) {
        this.customerUid = customerUid;
        return this;
    }
    public Long getCustomerUid() {
        return this.customerUid;
    }

    public VisitListRequest setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
        return this;
    }
    public Integer getPageNum() {
        return this.pageNum;
    }

    public VisitListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public VisitListRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

    public VisitListRequest setVisitBeginDate(String visitBeginDate) {
        this.visitBeginDate = visitBeginDate;
        return this;
    }
    public String getVisitBeginDate() {
        return this.visitBeginDate;
    }

    public VisitListRequest setVisitEndDate(String visitEndDate) {
        this.visitEndDate = visitEndDate;
        return this;
    }
    public String getVisitEndDate() {
        return this.visitEndDate;
    }

    public VisitListRequest setVisitId(Long visitId) {
        this.visitId = visitId;
        return this;
    }
    public Long getVisitId() {
        return this.visitId;
    }

}
