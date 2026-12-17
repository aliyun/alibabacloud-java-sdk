// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsReportRecordsRequest extends TeaModel {
    /**
     * <p>The primary key ID of the lead. This parameter is required.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12321</p>
     */
    @NameInMap("LeadsId")
    public Long leadsId;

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

    public static LeadsReportRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        LeadsReportRecordsRequest self = new LeadsReportRecordsRequest();
        return TeaModel.build(map, self);
    }

    public LeadsReportRecordsRequest setLeadsId(Long leadsId) {
        this.leadsId = leadsId;
        return this;
    }
    public Long getLeadsId() {
        return this.leadsId;
    }

    public LeadsReportRecordsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Integer getPageNo() {
        return this.pageNo;
    }

    public LeadsReportRecordsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
