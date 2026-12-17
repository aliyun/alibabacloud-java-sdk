// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerReportListRequest extends TeaModel {
    /**
     * <p>The application type. Valid values:</p>
     * <ul>
     * <li>1: Customer registration.</li>
     * <li>2: Multi-account association.</li>
     * <li>3: QR code registration.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ApplyType")
    public Integer applyType;

    /**
     * <p>The account association type. Valid values:</p>
     * <ul>
     * <li>1: Cloud association.</li>
     * <li>2: MaaS association.</li>
     * <li>3: Cloud and MaaS association.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BusinessRelationType")
    public Integer businessRelationType;

    /**
     * <p>The customer account.</p>
     * 
     * <strong>example:</strong>
     * <p>test_123</p>
     */
    @NameInMap("CustomerAccount")
    public String customerAccount;

    /**
     * <p>The account ID (customer UID).</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("CustomerPk")
    public Long customerPk;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNum")
    public Integer pageNum;

    /**
     * <p>The number of entries per page. Default value: 10. Maximum value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The end time of the registration invalidation. The value is a millisecond timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1741008566000</p>
     */
    @NameInMap("ReportInvalidTimeEnd")
    public Long reportInvalidTimeEnd;

    /**
     * <p>The start time of the registration invalidation. The value is a millisecond timestamp and cannot be later than the end time.</p>
     * 
     * <strong>example:</strong>
     * <p>1727789348000</p>
     */
    @NameInMap("ReportInvalidTimeStart")
    public Long reportInvalidTimeStart;

    /**
     * <p>The name of the registration.</p>
     * 
     * <strong>example:</strong>
     * <p>Zhang San customer registration</p>
     */
    @NameInMap("ReportName")
    public String reportName;

    /**
     * <p>The registration status. Valid values:</p>
     * <ul>
     * <li>1: Applied.</li>
     * <li>2: Invalidated.</li>
     * <li>3: Associated.</li>
     * <li>4: Registered.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ReportStatus")
    public Integer reportStatus;

    /**
     * <p>The end time of the registration. The value is a millisecond timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1741008566000</p>
     */
    @NameInMap("ReportTimeEnd")
    public Long reportTimeEnd;

    /**
     * <p>The start time of the registration. The value is a millisecond timestamp and cannot be later than the end time.</p>
     * 
     * <strong>example:</strong>
     * <p>1727789348000</p>
     */
    @NameInMap("ReportTimeStart")
    public Long reportTimeStart;

    /**
     * <p>The registration type. Valid values:</p>
     * <ul>
     * <li>1: Purely new (for cloud association or MaaS association).</li>
     * <li>2: Public pool without consumption (for cloud association) or customer with an existing account (for MaaS association).</li>
     * <li>3: Public pool with consumption (for cloud association).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SceneType")
    public Integer sceneType;

    /**
     * <p>The account of the submitter. Exact match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>test_123</p>
     */
    @NameInMap("SubmittedByAccount")
    public String submittedByAccount;

    /**
     * <p>The name of the submitter. Fuzzy match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>Zhang San</p>
     */
    @NameInMap("SubmittedByName")
    public String submittedByName;

    public static GetCustomerReportListRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerReportListRequest self = new GetCustomerReportListRequest();
        return TeaModel.build(map, self);
    }

    public GetCustomerReportListRequest setApplyType(Integer applyType) {
        this.applyType = applyType;
        return this;
    }
    public Integer getApplyType() {
        return this.applyType;
    }

    public GetCustomerReportListRequest setBusinessRelationType(Integer businessRelationType) {
        this.businessRelationType = businessRelationType;
        return this;
    }
    public Integer getBusinessRelationType() {
        return this.businessRelationType;
    }

    public GetCustomerReportListRequest setCustomerAccount(String customerAccount) {
        this.customerAccount = customerAccount;
        return this;
    }
    public String getCustomerAccount() {
        return this.customerAccount;
    }

    public GetCustomerReportListRequest setCustomerPk(Long customerPk) {
        this.customerPk = customerPk;
        return this;
    }
    public Long getCustomerPk() {
        return this.customerPk;
    }

    public GetCustomerReportListRequest setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
        return this;
    }
    public Integer getPageNum() {
        return this.pageNum;
    }

    public GetCustomerReportListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public GetCustomerReportListRequest setReportInvalidTimeEnd(Long reportInvalidTimeEnd) {
        this.reportInvalidTimeEnd = reportInvalidTimeEnd;
        return this;
    }
    public Long getReportInvalidTimeEnd() {
        return this.reportInvalidTimeEnd;
    }

    public GetCustomerReportListRequest setReportInvalidTimeStart(Long reportInvalidTimeStart) {
        this.reportInvalidTimeStart = reportInvalidTimeStart;
        return this;
    }
    public Long getReportInvalidTimeStart() {
        return this.reportInvalidTimeStart;
    }

    public GetCustomerReportListRequest setReportName(String reportName) {
        this.reportName = reportName;
        return this;
    }
    public String getReportName() {
        return this.reportName;
    }

    public GetCustomerReportListRequest setReportStatus(Integer reportStatus) {
        this.reportStatus = reportStatus;
        return this;
    }
    public Integer getReportStatus() {
        return this.reportStatus;
    }

    public GetCustomerReportListRequest setReportTimeEnd(Long reportTimeEnd) {
        this.reportTimeEnd = reportTimeEnd;
        return this;
    }
    public Long getReportTimeEnd() {
        return this.reportTimeEnd;
    }

    public GetCustomerReportListRequest setReportTimeStart(Long reportTimeStart) {
        this.reportTimeStart = reportTimeStart;
        return this;
    }
    public Long getReportTimeStart() {
        return this.reportTimeStart;
    }

    public GetCustomerReportListRequest setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
        return this;
    }
    public Integer getSceneType() {
        return this.sceneType;
    }

    public GetCustomerReportListRequest setSubmittedByAccount(String submittedByAccount) {
        this.submittedByAccount = submittedByAccount;
        return this;
    }
    public String getSubmittedByAccount() {
        return this.submittedByAccount;
    }

    public GetCustomerReportListRequest setSubmittedByName(String submittedByName) {
        this.submittedByName = submittedByName;
        return this;
    }
    public String getSubmittedByName() {
        return this.submittedByName;
    }

}
