// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth20190307.models;

import com.aliyun.tea.*;

public class DescribeMetaStatisticsPageListRequest extends TeaModel {
    /**
     * <p>The product API. Valid values:</p>
     * <ul>
     * <li><strong>ID_CARD_2_META</strong>: Two-element verification for ID cards.</li>
     * <li><strong>ID_PERIOD</strong>: Validity period verification for ID cards.</li>
     * <li><strong>MOBILE_ONLINE_LENGTH</strong>: Mobile number in-network duration.</li>
     * <li><strong>MOBILE_ONLINE_STATUS</strong>: Mobile number in-network status.</li>
     * <li><strong>MOBILE_3_META_SIMPLE</strong>: Simplified three-element verification for mobile numbers.</li>
     * <li><strong>MOBILE_3_META</strong>: Detailed three-element verification for mobile numbers.</li>
     * <li><strong>MOBILE_2_META</strong>: Two-element verification for mobile numbers.</li>
     * <li><strong>BANK_CARD_N_META</strong>: Detailed verification for bank cards.</li>
     * <li><strong>MOBILE_DETECT</strong>: Mobile number detection. </li>
     * <li><strong>VEHICLE_N_META</strong>: Enhanced element verification for vehicles.</li>
     * <li><strong>VEHICLE_PENTA_INFO</strong>: Five-element information recognition for vehicles.</li>
     * <li><strong>VEHICLE_LICENSE_INFO</strong>: Vehicle information recognition.</li>
     * <li><strong>VEHICLE_INSURE_DATE</strong>: Vehicle insurance date query.</li>
     * <li><strong>VEHICLE_CHECK</strong>: Element verification for vehicles.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ID_PERIOD</p>
     */
    @NameInMap("Api")
    public String api;

    /**
     * <p>The current page number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The end time of the query. The value is a UNIX timestamp.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1737561599999</p>
     */
    @NameInMap("EndDate")
    public Long endDate;

    /**
     * <p>The number of entries per page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The start time of the query. The timestamp is in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1760112000000</p>
     */
    @NameInMap("StartDate")
    public Long startDate;

    public static DescribeMetaStatisticsPageListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeMetaStatisticsPageListRequest self = new DescribeMetaStatisticsPageListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeMetaStatisticsPageListRequest setApi(String api) {
        this.api = api;
        return this;
    }
    public String getApi() {
        return this.api;
    }

    public DescribeMetaStatisticsPageListRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeMetaStatisticsPageListRequest setEndDate(Long endDate) {
        this.endDate = endDate;
        return this;
    }
    public Long getEndDate() {
        return this.endDate;
    }

    public DescribeMetaStatisticsPageListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeMetaStatisticsPageListRequest setStartDate(Long startDate) {
        this.startDate = startDate;
        return this;
    }
    public Long getStartDate() {
        return this.startDate;
    }

}
