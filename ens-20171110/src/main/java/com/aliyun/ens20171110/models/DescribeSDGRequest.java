// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class DescribeSDGRequest extends TeaModel {
    /**
     * <p>The page number of the paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page for the paging query.</p>
     * <p>Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The IDs of the SDGs to query. By default, all SDGs are queried.</p>
     */
    @NameInMap("SDGIds")
    public java.util.List<String> SDGIds;

    /**
     * <p>Specifies whether to query SDGs that use the same base disk as the specified SDG.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Queries SDGs that use the same base disk. In this case, you must specify only one SDG ID in SDGIds.</li>
     * <li><strong>false</strong> (default): Does not filter by base disk and queries based on SDGIds.</li>
     * </ul>
     */
    @NameInMap("SameDiskId")
    public Boolean sameDiskId;

    public static DescribeSDGRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSDGRequest self = new DescribeSDGRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSDGRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeSDGRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeSDGRequest setSDGIds(java.util.List<String> SDGIds) {
        this.SDGIds = SDGIds;
        return this;
    }
    public java.util.List<String> getSDGIds() {
        return this.SDGIds;
    }

    public DescribeSDGRequest setSameDiskId(Boolean sameDiskId) {
        this.sameDiskId = sameDiskId;
        return this;
    }
    public Boolean getSameDiskId() {
        return this.sameDiskId;
    }

}
