// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeNotificationStrategyListRequest extends TeaModel {
    /**
     * <p>The Policy Name of the notification policy to query.</p>
     * 
     * <strong>example:</strong>
     * <p>Production environment alert notification</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The page number to query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Page")
    public Integer page;

    /**
     * <p>The maximum number of notification policies to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The UUID of the notification policy to query.</p>
     * 
     * <strong>example:</strong>
     * <p>b1234c567d8941e2845f6a789bcdefab</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static DescribeNotificationStrategyListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeNotificationStrategyListRequest self = new DescribeNotificationStrategyListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeNotificationStrategyListRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeNotificationStrategyListRequest setPage(Integer page) {
        this.page = page;
        return this;
    }
    public Integer getPage() {
        return this.page;
    }

    public DescribeNotificationStrategyListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeNotificationStrategyListRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeNotificationStrategyListRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
