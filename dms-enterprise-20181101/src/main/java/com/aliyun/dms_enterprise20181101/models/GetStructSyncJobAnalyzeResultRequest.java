// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetStructSyncJobAnalyzeResultRequest extends TeaModel {
    /**
     * <p>The comparison type. Valid values:</p>
     * <ul>
     * <li><strong>CREATE_TABLE</strong>: Create a table.</li>
     * <li><strong>ALTER_TABLE</strong>: Modify a table.</li>
     * <li><strong>EQUAL_TABLE</strong>: Identical tables.</li>
     * <li><strong>PASS_TABLE</strong>: Skipped tables.</li>
     * <li><strong>NOT_COMPARE</strong>: Tables to be analyzed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CREATE_TABLE</p>
     */
    @NameInMap("CompareType")
    public String compareType;

    /**
     * <p>The ticket ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1342355</p>
     */
    @NameInMap("OrderId")
    public Long orderId;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static GetStructSyncJobAnalyzeResultRequest build(java.util.Map<String, ?> map) throws Exception {
        GetStructSyncJobAnalyzeResultRequest self = new GetStructSyncJobAnalyzeResultRequest();
        return TeaModel.build(map, self);
    }

    public GetStructSyncJobAnalyzeResultRequest setCompareType(String compareType) {
        this.compareType = compareType;
        return this;
    }
    public String getCompareType() {
        return this.compareType;
    }

    public GetStructSyncJobAnalyzeResultRequest setOrderId(Long orderId) {
        this.orderId = orderId;
        return this;
    }
    public Long getOrderId() {
        return this.orderId;
    }

    public GetStructSyncJobAnalyzeResultRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public GetStructSyncJobAnalyzeResultRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public GetStructSyncJobAnalyzeResultRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
